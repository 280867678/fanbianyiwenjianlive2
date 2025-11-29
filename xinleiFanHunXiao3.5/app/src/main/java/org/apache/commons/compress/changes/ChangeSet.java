package org.apache.commons.compress.changes;

import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.apache.commons.compress.archivers.ArchiveEntry;

/* loaded from: classes12.dex */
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
        if (2 == change.type() && change.getInput() != null) {
            if (!this.changes.isEmpty()) {
                Iterator<Change> it2 = this.changes.iterator();
                while (it2.hasNext()) {
                    Change next = it2.next();
                    if (next.type() == 2 && next.getEntry() != null && next.getEntry().equals(change.getEntry())) {
                        if (change.isReplaceMode()) {
                            it2.remove();
                            this.changes.add(change);
                            return;
                        }
                        return;
                    }
                }
            }
            this.changes.add(change);
        }
    }

    private void addDeletion(Change change) {
        String name;
        if ((1 == change.type() || 4 == change.type()) && change.targetFile() != null) {
            String targetFile = change.targetFile();
            if (targetFile != null && !this.changes.isEmpty()) {
                Iterator<Change> it2 = this.changes.iterator();
                while (it2.hasNext()) {
                    Change next = it2.next();
                    if (!(next.type() != 2 || next.getEntry() == null || (name = next.getEntry().getName()) == null)) {
                        if (1 == change.type() && targetFile.equals(name)) {
                            it2.remove();
                        } else if (4 == change.type()) {
                            if (name.matches(targetFile + "/.*")) {
                                it2.remove();
                            }
                        }
                    }
                }
            }
            this.changes.add(change);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Set<Change> getChanges() {
        return new LinkedHashSet(this.changes);
    }
}
