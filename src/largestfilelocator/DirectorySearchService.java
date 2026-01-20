package largestfilelocator;

import javafx.concurrent.Service;
import javafx.concurrent.Task;
import javafx.concurrent.WorkerStateEvent;
import javafx.event.EventHandler;

import java.io.IOException;
import java.nio.file.Path;

public class DirectorySearchService extends Service<FileInfo> {

    private final DirectoryVisitor dirVisitor;
    private final Path directoryPath;
    private final FileInfo fileInfo;

    public DirectorySearchService(DirectoryVisitor dirVisitor, Path directoryPath, FileInfo fileInfo) {
        this.dirVisitor = dirVisitor;
        this.directoryPath = directoryPath;
        this.fileInfo = fileInfo;
        configService();
    }

    private void configService() {
        setOnSucceeded(new EventHandler<WorkerStateEvent>() {
            @Override
            public void handle(WorkerStateEvent event) {
                fileInfo.notifyObservers();
            }
        });
    }

    @Override
    protected Task<FileInfo> createTask() {
        return new Task<FileInfo>() {
            @Override
            protected FileInfo call() throws InterruptedException, IOException {

                dirVisitor.visitDirectoryItems(directoryPath, fileInfo);
                return fileInfo;
            }
        };
    }//createTask

}//DirectorySearchService
