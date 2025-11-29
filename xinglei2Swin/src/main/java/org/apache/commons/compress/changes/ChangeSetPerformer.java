package org.apache.commons.compress.changes;

import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.Set;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.ArchiveInputStream;
import org.apache.commons.compress.archivers.ArchiveOutputStream;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import org.apache.commons.compress.archivers.zip.ZipFile;
import org.apache.commons.compress.utils.IOUtils;

public class ChangeSetPerformer {
    private final Set<Change> changes;

    interface ArchiveEntryIterator {
        InputStream getInputStream() throws IOException;

        boolean hasNext() throws IOException;

        ArchiveEntry next();
    }

    private static class ArchiveInputStreamIterator implements ArchiveEntryIterator {
        private final ArchiveInputStream in;
        private ArchiveEntry next;

        ArchiveInputStreamIterator(ArchiveInputStream archiveInputStream) {
            this.in = archiveInputStream;
        }

        public boolean hasNext() throws IOException {
            ArchiveEntry nextEntry = this.in.getNextEntry();
            this.next = nextEntry;
            return nextEntry != null;
        }

        public ArchiveEntry next() {
            return this.next;
        }

        public InputStream getInputStream() {
            return this.in;
        }
    }

    private static class ZipFileIterator implements ArchiveEntryIterator {
        private ZipArchiveEntry current;
        private final ZipFile in;
        private final Enumeration<ZipArchiveEntry> nestedEnum;

        ZipFileIterator(ZipFile zipFile) {
            this.in = zipFile;
            this.nestedEnum = zipFile.getEntriesInPhysicalOrder();
        }

        public boolean hasNext() {
            return this.nestedEnum.hasMoreElements();
        }

        public ArchiveEntry next() {
            ZipArchiveEntry zipArchiveEntry = (ZipArchiveEntry) this.nestedEnum.nextElement();
            this.current = zipArchiveEntry;
            return zipArchiveEntry;
        }

        public InputStream getInputStream() throws IOException {
            return this.in.getInputStream(this.current);
        }
    }

    public ChangeSetPerformer(ChangeSet changeSet) {
        this.changes = changeSet.getChanges();
    }

    public ChangeSetResults perform(ArchiveInputStream archiveInputStream, ArchiveOutputStream archiveOutputStream) throws IOException {
        return perform(new ArchiveInputStreamIterator(archiveInputStream), archiveOutputStream);
    }

    public ChangeSetResults perform(ZipFile zipFile, ArchiveOutputStream archiveOutputStream) throws IOException {
        return perform(new ZipFileIterator(zipFile), archiveOutputStream);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private org.apache.commons.compress.changes.ChangeSetResults perform(org.apache.commons.compress.changes.ChangeSetPerformer.ArchiveEntryIterator r11, org.apache.commons.compress.archivers.ArchiveOutputStream r12) throws java.io.IOException {
        /*
        r10 = this;
        r0 = new org.apache.commons.compress.changes.ChangeSetResults;
        r0.<init>();
        r1 = new java.util.LinkedHashSet;
        r2 = r10.changes;
        r1.<init>(r2);
        r2 = r1.iterator();
    L_0x0010:
        r3 = r2.hasNext();
        r4 = 2;
        if (r3 == 0) goto L_0x0043;
    L_0x0017:
        r3 = r2.next();
        r3 = (org.apache.commons.compress.changes.Change) r3;
        r5 = r3.type();
        if (r5 != r4) goto L_0x0010;
    L_0x0023:
        r4 = r3.isReplaceMode();
        if (r4 == 0) goto L_0x0010;
    L_0x0029:
        r4 = r3.getInput();
        r5 = r3.getEntry();
        r10.copyStream(r4, r12, r5);
        r2.remove();
        r3 = r3.getEntry();
        r3 = r3.getName();
        r0.addedFromChangeSet(r3);
        goto L_0x0010;
    L_0x0043:
        r2 = r11.hasNext();
        if (r2 == 0) goto L_0x00c2;
    L_0x0049:
        r2 = r11.next();
        r3 = r1.iterator();
    L_0x0051:
        r5 = r3.hasNext();
        r6 = 0;
        r7 = 1;
        if (r5 == 0) goto L_0x00a0;
    L_0x0059:
        r5 = r3.next();
        r5 = (org.apache.commons.compress.changes.Change) r5;
        r8 = r5.type();
        r9 = r2.getName();
        if (r8 != r7) goto L_0x007c;
    L_0x0069:
        if (r9 == 0) goto L_0x007c;
    L_0x006b:
        r5 = r5.targetFile();
        r5 = r9.equals(r5);
        if (r5 == 0) goto L_0x0051;
    L_0x0075:
        r3.remove();
        r0.deleted(r9);
        goto L_0x00a1;
    L_0x007c:
        r7 = 4;
        if (r8 != r7) goto L_0x0051;
    L_0x007f:
        if (r9 == 0) goto L_0x0051;
    L_0x0081:
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r5 = r5.targetFile();
        r7.append(r5);
        r5 = "/";
        r7.append(r5);
        r5 = r7.toString();
        r5 = r9.startsWith(r5);
        if (r5 == 0) goto L_0x0051;
    L_0x009c:
        r0.deleted(r9);
        goto L_0x00a1;
    L_0x00a0:
        r6 = 1;
    L_0x00a1:
        if (r6 == 0) goto L_0x0043;
    L_0x00a3:
        r3 = r10.isDeletedLater(r1, r2);
        if (r3 != 0) goto L_0x0043;
    L_0x00a9:
        r3 = r2.getName();
        r3 = r0.hasBeenAdded(r3);
        if (r3 != 0) goto L_0x0043;
    L_0x00b3:
        r3 = r11.getInputStream();
        r10.copyStream(r3, r12, r2);
        r2 = r2.getName();
        r0.addedFromStream(r2);
        goto L_0x0043;
    L_0x00c2:
        r11 = r1.iterator();
    L_0x00c6:
        r1 = r11.hasNext();
        if (r1 == 0) goto L_0x0106;
    L_0x00cc:
        r1 = r11.next();
        r1 = (org.apache.commons.compress.changes.Change) r1;
        r2 = r1.type();
        if (r2 != r4) goto L_0x00c6;
    L_0x00d8:
        r2 = r1.isReplaceMode();
        if (r2 != 0) goto L_0x00c6;
    L_0x00de:
        r2 = r1.getEntry();
        r2 = r2.getName();
        r2 = r0.hasBeenAdded(r2);
        if (r2 != 0) goto L_0x00c6;
    L_0x00ec:
        r2 = r1.getInput();
        r3 = r1.getEntry();
        r10.copyStream(r2, r12, r3);
        r11.remove();
        r1 = r1.getEntry();
        r1 = r1.getName();
        r0.addedFromChangeSet(r1);
        goto L_0x00c6;
    L_0x0106:
        r12.finish();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.compress.changes.ChangeSetPerformer.perform(org.apache.commons.compress.changes.ChangeSetPerformer$ArchiveEntryIterator, org.apache.commons.compress.archivers.ArchiveOutputStream):org.apache.commons.compress.changes.ChangeSetResults");
    }

    private boolean isDeletedLater(Set<Change> set, ArchiveEntry archiveEntry) {
        archiveEntry = archiveEntry.getName();
        if (!set.isEmpty()) {
            for (Change change : set) {
                int type = change.type();
                String targetFile = change.targetFile();
                if (type == 1 && archiveEntry.equals(targetFile)) {
                    return true;
                }
                if (type == 4) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(targetFile);
                    stringBuilder.append("/");
                    if (archiveEntry.startsWith(stringBuilder.toString())) {
                        return true;
                    }
                }
            }
        }
        return null;
    }

    private void copyStream(InputStream inputStream, ArchiveOutputStream archiveOutputStream, ArchiveEntry archiveEntry) throws IOException {
        archiveOutputStream.putArchiveEntry(archiveEntry);
        IOUtils.copy(inputStream, archiveOutputStream);
        archiveOutputStream.closeArchiveEntry();
    }
}
