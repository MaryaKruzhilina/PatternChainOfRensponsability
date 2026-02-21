package entityEmail;

import java.util.ArrayList;
import java.util.List;

public class ProcessingResult {
    Folder folder;
    List<String> tags =  new ArrayList<>();
    List<String> actionsLog = new ArrayList<>();

    public ProcessingResult() {
    }

    public ProcessingResult(Folder folder, List<String> results, List<String> actionsLog) {
        this.folder = folder;
        this.tags = results;
        this.actionsLog = actionsLog;
    }

    public Folder getFolder() {
        return folder;
    }

    public void setFolder(Folder folder) {
        this.folder = folder;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public List<String> getActionsLog() {
        return actionsLog;
    }

    public void setActionsLog(List<String> actionsLog) {
        this.actionsLog = actionsLog;
    }

    @Override
    public String toString() {
        return "ProcessingResult{" +
                "folder=" + folder +
                ", tags=" + tags +
                ", actionsLog=" + actionsLog +
                '}';
    }
}
