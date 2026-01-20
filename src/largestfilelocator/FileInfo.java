package largestfilelocator;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class FileInfo extends FileListener<FileInfo>{


    private String fileName;
    private String containerDir;
    private long fileSize;
    private String modifiedDate;
    

    public String formatModifiedDate(long fileTime) {

        LocalDateTime dateTime = LocalDateTime.ofInstant(
                Instant.ofEpochMilli(fileTime), ZoneId.systemDefault());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a");

        return dateTime.format(formatter);
    }//formatModifiedDate

    public void setAttributes(File largestFile) {
        this.fileName = largestFile.getName();
        this.containerDir = largestFile.getParent();
        this.fileSize = largestFile.length();
        this.modifiedDate = formatModifiedDate(largestFile.lastModified());
    }//setAttributes

    public Path stringToPath(String path) {
        return Paths.get(path);
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getContainerDir() {
        return containerDir;
    }

    public void setContainerDir(String containerDir) {
        this.containerDir = containerDir;
    }

    public long getFileSize() {
        return fileSize;
    }

    public void setFileSize(long fileSize) {
        this.fileSize = fileSize;
    }

    public String getModifiedDate() {
        return modifiedDate;
    }

    public void setModifiedDate(String modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

}//class FileInfo
