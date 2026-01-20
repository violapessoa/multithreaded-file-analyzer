package largestfilelocator;

import java.io.File;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;

public class DirectoryVisitor extends SimpleFileVisitor<Path> {

    private File largestFile;

    public DirectoryVisitor() {
        largestFile = null;
    }

    @Override
    public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
        if (largestFile == null || file.toFile().length() > largestFile.length()) {
            largestFile = file.toFile();
        }
        return FileVisitResult.CONTINUE;
    }//visitFile

    @Override
    public FileVisitResult visitFileFailed(
            Path file,
            IOException exc
    ) throws IOException {

        return FileVisitResult.CONTINUE;
    }//visitFileFailed

    public void visitDirectoryItems(Path directoryPath, FileInfo fileInfo) throws IOException {

        Files.walkFileTree(
                directoryPath,
                this
        );
        if (largestFile != null) {
            fileInfo.setAttributes(largestFile);
            //System.out.println("Updated largest file to " + largestFile);
        }
    }//visitDirectoryItems

    public boolean isEmpty(Path path) throws IOException {
        if (Files.isDirectory(path)) {
            try (DirectoryStream<Path> directory = Files.newDirectoryStream(path)) {
                return !directory.iterator().hasNext();
            }
        }//isEmpty

        return false;
    }

    public File getLargestFile() {
        return largestFile;
    }

    public void clearFile() {
        this.largestFile = null;
    }

}//class DirectoryVisitor
