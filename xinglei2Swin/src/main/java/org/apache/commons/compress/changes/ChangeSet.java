package org.apache.commons.compress.changes;

import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.apache.commons.compress.archivers.ArchiveEntry;

public final class ChangeSet {
    private final Set<Change> changes = new LinkedHashSet();

    public void delete(String str) {
        addDeletion(new Change(str, 1));
    }

    public void deleteDir(String str) {
        addDeletion(new Change(str, 4));
    }

    public void add(ArchiveEntry archiveEntry, InputStream inputStream) {
        add(archiveEntry, inputStream, true);
    }

    public void add(ArchiveEntry archiveEntry, InputStream inputStream, boolean z) {
        addAddition(new Change(archiveEntry, inputStream, z));
    }

    private void addAddition(Change change) {
        if (2 == change.type()) {
            if (change.getInput() != null) {
                if (!this.changes.isEmpty()) {
                    Iterator it = this.changes.iterator();
                    while (it.hasNext()) {
                        Change change2 = (Change) it.next();
                        if (change2.type() == 2 && change2.getEntry() != null && change2.getEntry().equals(change.getEntry())) {
                            if (change.isReplaceMode()) {
                                it.remove();
                                this.changes.add(change);
                            }
                            return;
                        }
                    }
                }
                this.changes.add(change);
            }
        }
    }

    private void addDeletion(Change change) {
        if ((1 == change.type() || 4 == change.type()) && change.targetFile() != null) {
            String targetFile = change.targetFile();
            if (!(targetFile == null || this.changes.isEmpty())) {
                Iterator it = this.changes.iterator();
                while (it.hasNext()) {
                    Change change2 = (Change) it.next();
                    if (change2.type() == 2 && change2.getEntry() != null) {
                        String name = change2.getEntry().getName();
                        if (name != null) {
                            if (1 == change.type() && targetFile.equals(name)) {
                                it.remove();
                            } else if (4 == change.type()) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append(targetFile);
                                stringBuilder.append("/.*");
                                if (name.matches(stringBuilder.toString())) {
                                    it.remove();
                                }
                            }
                        }
                    }
                }
            }
            this.changes.add(change);
        }
    }

    Set<Change> getChanges() {
        return new LinkedHashSet(this.changes);
    }
}
