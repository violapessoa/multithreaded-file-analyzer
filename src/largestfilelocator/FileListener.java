package largestfilelocator;

import java.util.ArrayList;
import java.util.List;
import javafx.application.Platform;

public class FileListener<FileInfoT> {

    public interface Listener<FileInfoT> {

        void onChange(FileInfoT model);
    }//interface Listener

    protected List<Listener<FileInfoT>> listeners = new ArrayList<>();

    public void addListener(Listener<FileInfoT> listener) {
        listeners.add(listener);
    }

    public void notifyObservers() {
        Platform.runLater(
                () -> {
                    listeners.stream().forEach(ls -> ls.onChange((FileInfoT) this));
                }
        );
    }

}//FileListener
