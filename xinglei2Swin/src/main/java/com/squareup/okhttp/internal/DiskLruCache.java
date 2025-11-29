package com.squareup.okhttp.internal;

import com.facebook.cache.disk.DefaultDiskStorage$FileType;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import okio.Buffer;
import okio.BufferedSink;
import okio.Okio;
import okio.Sink;

public final class DiskLruCache implements Closeable {
    static final long ANY_SEQUENCE_NUMBER = -1;
    private static final String CLEAN = "CLEAN";
    private static final String DIRTY = "DIRTY";
    static final String JOURNAL_FILE = "journal";
    static final String JOURNAL_FILE_BACKUP = "journal.bkp";
    static final String JOURNAL_FILE_TEMP = "journal.tmp";
    static final Pattern LEGAL_KEY_PATTERN = Pattern.compile("[a-z0-9_-]{1,64}");
    static final String MAGIC = "libcore.io.DiskLruCache";
    private static final OutputStream NULL_OUTPUT_STREAM = new OutputStream() {
        public void write(int i) throws IOException {
        }
    };
    private static final String READ = "READ";
    private static final String REMOVE = "REMOVE";
    static final String VERSION_1 = "1";
    private final int appVersion;
    private final Runnable cleanupRunnable = new Runnable() {
        public void run() {
            synchronized (DiskLruCache.this) {
                if (DiskLruCache.this.journalWriter == null) {
                    return;
                }
                try {
                    DiskLruCache.this.trimToSize();
                    if (DiskLruCache.this.journalRebuildRequired()) {
                        DiskLruCache.this.rebuildJournal();
                        DiskLruCache.this.redundantOpCount = 0;
                    }
                } catch (Throwable e) {
                    throw new RuntimeException(e);
                }
            }
        }
    };
    private final File directory;
    final ThreadPoolExecutor executorService = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), Util.threadFactory("OkHttp DiskLruCache", true));
    private final File journalFile;
    private final File journalFileBackup;
    private final File journalFileTmp;
    private BufferedSink journalWriter;
    private final LinkedHashMap<String, Entry> lruEntries = new LinkedHashMap(0, 0.75f, true);
    private long maxSize;
    private long nextSequenceNumber = 0;
    private int redundantOpCount;
    private long size = 0;
    private final int valueCount;

    public final class Editor {
        private boolean committed;
        private final Entry entry;
        private boolean hasErrors;
        private final boolean[] written;

        private class FaultHidingOutputStream extends FilterOutputStream {
            private FaultHidingOutputStream(OutputStream outputStream) {
                super(outputStream);
            }

            public void write(int r2) {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                /*
                r1 = this;
                r0 = r1.out;	 Catch:{ IOException -> 0x0006 }
                r0.write(r2);	 Catch:{ IOException -> 0x0006 }
                goto L_0x000c;
            L_0x0006:
                r2 = com.squareup.okhttp.internal.DiskLruCache.Editor.this;
                r0 = 1;
                r2.hasErrors = r0;
            L_0x000c:
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.DiskLruCache.Editor.FaultHidingOutputStream.write(int):void");
            }

            public void write(byte[] r2, int r3, int r4) {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                /*
                r1 = this;
                r0 = r1.out;	 Catch:{ IOException -> 0x0006 }
                r0.write(r2, r3, r4);	 Catch:{ IOException -> 0x0006 }
                goto L_0x000c;
            L_0x0006:
                r2 = com.squareup.okhttp.internal.DiskLruCache.Editor.this;
                r3 = 1;
                r2.hasErrors = r3;
            L_0x000c:
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.DiskLruCache.Editor.FaultHidingOutputStream.write(byte[], int, int):void");
            }

            public void close() {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                /*
                r2 = this;
                r0 = r2.out;	 Catch:{ IOException -> 0x0006 }
                r0.close();	 Catch:{ IOException -> 0x0006 }
                goto L_0x000c;
            L_0x0006:
                r0 = com.squareup.okhttp.internal.DiskLruCache.Editor.this;
                r1 = 1;
                r0.hasErrors = r1;
            L_0x000c:
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.DiskLruCache.Editor.FaultHidingOutputStream.close():void");
            }

            public void flush() {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                /*
                r2 = this;
                r0 = r2.out;	 Catch:{ IOException -> 0x0006 }
                r0.flush();	 Catch:{ IOException -> 0x0006 }
                goto L_0x000c;
            L_0x0006:
                r0 = com.squareup.okhttp.internal.DiskLruCache.Editor.this;
                r1 = 1;
                r0.hasErrors = r1;
            L_0x000c:
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.DiskLruCache.Editor.FaultHidingOutputStream.flush():void");
            }
        }

        private Editor(Entry entry) {
            this.entry = entry;
            this.written = entry.readable != null ? null : new boolean[DiskLruCache.this.valueCount];
        }

        public java.io.InputStream newInputStream(int r5) throws java.io.IOException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r4 = this;
            r0 = com.squareup.okhttp.internal.DiskLruCache.this;
            monitor-enter(r0);
            r1 = r4.entry;	 Catch:{ all -> 0x002b }
            r1 = r1.currentEditor;	 Catch:{ all -> 0x002b }
            if (r1 != r4) goto L_0x0025;	 Catch:{ all -> 0x002b }
        L_0x000b:
            r1 = r4.entry;	 Catch:{ all -> 0x002b }
            r1 = r1.readable;	 Catch:{ all -> 0x002b }
            r2 = 0;	 Catch:{ all -> 0x002b }
            if (r1 != 0) goto L_0x0016;	 Catch:{ all -> 0x002b }
        L_0x0014:
            monitor-exit(r0);	 Catch:{ all -> 0x002b }
            return r2;
        L_0x0016:
            r1 = new java.io.FileInputStream;	 Catch:{ FileNotFoundException -> 0x0023 }
            r3 = r4.entry;	 Catch:{ FileNotFoundException -> 0x0023 }
            r5 = r3.getCleanFile(r5);	 Catch:{ FileNotFoundException -> 0x0023 }
            r1.<init>(r5);	 Catch:{ FileNotFoundException -> 0x0023 }
            monitor-exit(r0);	 Catch:{ all -> 0x002b }
            return r1;	 Catch:{ all -> 0x002b }
        L_0x0023:
            monitor-exit(r0);	 Catch:{ all -> 0x002b }
            return r2;	 Catch:{ all -> 0x002b }
        L_0x0025:
            r5 = new java.lang.IllegalStateException;	 Catch:{ all -> 0x002b }
            r5.<init>();	 Catch:{ all -> 0x002b }
            throw r5;	 Catch:{ all -> 0x002b }
        L_0x002b:
            r5 = move-exception;	 Catch:{ all -> 0x002b }
            monitor-exit(r0);	 Catch:{ all -> 0x002b }
            throw r5;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.DiskLruCache.Editor.newInputStream(int):java.io.InputStream");
        }

        public String getString(int i) throws IOException {
            i = newInputStream(i);
            return i != 0 ? DiskLruCache.inputStreamToString(i) : 0;
        }

        public java.io.OutputStream newOutputStream(int r4) throws java.io.IOException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r3 = this;
            r0 = com.squareup.okhttp.internal.DiskLruCache.this;
            monitor-enter(r0);
            r1 = r3.entry;	 Catch:{ all -> 0x0046 }
            r1 = r1.currentEditor;	 Catch:{ all -> 0x0046 }
            if (r1 != r3) goto L_0x0040;	 Catch:{ all -> 0x0046 }
        L_0x000b:
            r1 = r3.entry;	 Catch:{ all -> 0x0046 }
            r1 = r1.readable;	 Catch:{ all -> 0x0046 }
            if (r1 != 0) goto L_0x0018;	 Catch:{ all -> 0x0046 }
        L_0x0013:
            r1 = r3.written;	 Catch:{ all -> 0x0046 }
            r2 = 1;	 Catch:{ all -> 0x0046 }
            r1[r4] = r2;	 Catch:{ all -> 0x0046 }
        L_0x0018:
            r1 = r3.entry;	 Catch:{ all -> 0x0046 }
            r4 = r1.getDirtyFile(r4);	 Catch:{ all -> 0x0046 }
            r1 = new java.io.FileOutputStream;	 Catch:{ FileNotFoundException -> 0x0024 }
            r1.<init>(r4);	 Catch:{ FileNotFoundException -> 0x0024 }
            goto L_0x0032;
        L_0x0024:
            r1 = com.squareup.okhttp.internal.DiskLruCache.this;	 Catch:{ all -> 0x0046 }
            r1 = r1.directory;	 Catch:{ all -> 0x0046 }
            r1.mkdirs();	 Catch:{ all -> 0x0046 }
            r1 = new java.io.FileOutputStream;	 Catch:{ FileNotFoundException -> 0x003a }
            r1.<init>(r4);	 Catch:{ FileNotFoundException -> 0x003a }
        L_0x0032:
            r4 = new com.squareup.okhttp.internal.DiskLruCache$Editor$FaultHidingOutputStream;	 Catch:{ all -> 0x0046 }
            r2 = 0;	 Catch:{ all -> 0x0046 }
            r4.<init>(r1);	 Catch:{ all -> 0x0046 }
            monitor-exit(r0);	 Catch:{ all -> 0x0046 }
            return r4;	 Catch:{ all -> 0x0046 }
        L_0x003a:
            r4 = com.squareup.okhttp.internal.DiskLruCache.NULL_OUTPUT_STREAM;	 Catch:{ all -> 0x0046 }
            monitor-exit(r0);	 Catch:{ all -> 0x0046 }
            return r4;	 Catch:{ all -> 0x0046 }
        L_0x0040:
            r4 = new java.lang.IllegalStateException;	 Catch:{ all -> 0x0046 }
            r4.<init>();	 Catch:{ all -> 0x0046 }
            throw r4;	 Catch:{ all -> 0x0046 }
        L_0x0046:
            r4 = move-exception;	 Catch:{ all -> 0x0046 }
            monitor-exit(r0);	 Catch:{ all -> 0x0046 }
            throw r4;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.DiskLruCache.Editor.newOutputStream(int):java.io.OutputStream");
        }

        public void set(int i, String str) throws IOException {
            i = Okio.buffer(Okio.sink(newOutputStream(i)));
            i.writeUtf8(str);
            i.close();
        }

        public void commit() throws IOException {
            if (this.hasErrors) {
                DiskLruCache.this.completeEdit(this, false);
                DiskLruCache.this.remove(this.entry.key);
            } else {
                DiskLruCache.this.completeEdit(this, true);
            }
            this.committed = true;
        }

        public void abort() throws IOException {
            DiskLruCache.this.completeEdit(this, false);
        }

        public void abortUnlessCommitted() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r1 = this;
            r0 = r1.committed;
            if (r0 != 0) goto L_0x0007;
        L_0x0004:
            r1.abort();	 Catch:{ IOException -> 0x0007 }
        L_0x0007:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.DiskLruCache.Editor.abortUnlessCommitted():void");
        }
    }

    private final class Entry {
        private Editor currentEditor;
        private final String key;
        private final long[] lengths;
        private boolean readable;
        private long sequenceNumber;

        private Entry(String str) {
            this.key = str;
            this.lengths = new long[DiskLruCache.this.valueCount];
        }

        public String getLengths() throws IOException {
            StringBuilder stringBuilder = new StringBuilder();
            for (long j : this.lengths) {
                stringBuilder.append(' ');
                stringBuilder.append(j);
            }
            return stringBuilder.toString();
        }

        private void setLengths(java.lang.String[] r5) throws java.io.IOException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r4 = this;
            r0 = r5.length;
            r1 = com.squareup.okhttp.internal.DiskLruCache.this;
            r1 = r1.valueCount;
            if (r0 != r1) goto L_0x0020;
        L_0x0009:
            r0 = 0;
        L_0x000a:
            r1 = r5.length;	 Catch:{ NumberFormatException -> 0x001b }
            if (r0 >= r1) goto L_0x001a;	 Catch:{ NumberFormatException -> 0x001b }
        L_0x000d:
            r1 = r4.lengths;	 Catch:{ NumberFormatException -> 0x001b }
            r2 = r5[r0];	 Catch:{ NumberFormatException -> 0x001b }
            r2 = java.lang.Long.parseLong(r2);	 Catch:{ NumberFormatException -> 0x001b }
            r1[r0] = r2;	 Catch:{ NumberFormatException -> 0x001b }
            r0 = r0 + 1;
            goto L_0x000a;
        L_0x001a:
            return;
        L_0x001b:
            r5 = r4.invalidLengths(r5);
            throw r5;
        L_0x0020:
            r5 = r4.invalidLengths(r5);
            goto L_0x0026;
        L_0x0025:
            throw r5;
        L_0x0026:
            goto L_0x0025;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.DiskLruCache.Entry.setLengths(java.lang.String[]):void");
        }

        private IOException invalidLengths(String[] strArr) throws IOException {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unexpected journal line: ");
            stringBuilder.append(Arrays.toString(strArr));
            throw new IOException(stringBuilder.toString());
        }

        public File getCleanFile(int i) {
            File access$1900 = DiskLruCache.this.directory;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.key);
            stringBuilder.append(".");
            stringBuilder.append(i);
            return new File(access$1900, stringBuilder.toString());
        }

        public File getDirtyFile(int i) {
            File access$1900 = DiskLruCache.this.directory;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.key);
            stringBuilder.append(".");
            stringBuilder.append(i);
            stringBuilder.append(DefaultDiskStorage$FileType.TEMP);
            return new File(access$1900, stringBuilder.toString());
        }
    }

    public final class Snapshot implements Closeable {
        private final InputStream[] ins;
        private final String key;
        private final long[] lengths;
        private final long sequenceNumber;

        private Snapshot(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.key = str;
            this.sequenceNumber = j;
            this.ins = inputStreamArr;
            this.lengths = jArr;
        }

        public Editor edit() throws IOException {
            return DiskLruCache.this.edit(this.key, this.sequenceNumber);
        }

        public InputStream getInputStream(int i) {
            return this.ins[i];
        }

        public String getString(int i) throws IOException {
            return DiskLruCache.inputStreamToString(getInputStream(i));
        }

        public long getLength(int i) {
            return this.lengths[i];
        }

        public void close() {
            for (Closeable closeQuietly : this.ins) {
                Util.closeQuietly(closeQuietly);
            }
        }
    }

    private DiskLruCache(File file, int i, int i2, long j) {
        File file2 = file;
        this.directory = file2;
        this.appVersion = i;
        this.journalFile = new File(file2, "journal");
        this.journalFileTmp = new File(file2, "journal.tmp");
        this.journalFileBackup = new File(file2, "journal.bkp");
        this.valueCount = i2;
        this.maxSize = j;
    }

    public static DiskLruCache open(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    renameTo(file2, file3, false);
                }
            }
            DiskLruCache diskLruCache = new DiskLruCache(file, i, i2, j);
            if (diskLruCache.journalFile.exists()) {
                try {
                    diskLruCache.readJournal();
                    diskLruCache.processJournal();
                    diskLruCache.journalWriter = Okio.buffer(Okio.sink(new FileOutputStream(diskLruCache.journalFile, true)));
                    return diskLruCache;
                } catch (IOException e) {
                    Platform platform = Platform.get();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("DiskLruCache ");
                    stringBuilder.append(file);
                    stringBuilder.append(" is corrupt: ");
                    stringBuilder.append(e.getMessage());
                    stringBuilder.append(", removing");
                    platform.logW(stringBuilder.toString());
                    diskLruCache.delete();
                }
            }
            file.mkdirs();
            diskLruCache = new DiskLruCache(file, i, i2, j);
            diskLruCache.rebuildJournal();
            return diskLruCache;
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    private void readJournal() throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = ", ";
        r1 = r9.journalFile;
        r1 = okio.Okio.source(r1);
        r1 = okio.Okio.buffer(r1);
        r2 = r1.readUtf8LineStrict();	 Catch:{ all -> 0x0096 }
        r3 = r1.readUtf8LineStrict();	 Catch:{ all -> 0x0096 }
        r4 = r1.readUtf8LineStrict();	 Catch:{ all -> 0x0096 }
        r5 = r1.readUtf8LineStrict();	 Catch:{ all -> 0x0096 }
        r6 = r1.readUtf8LineStrict();	 Catch:{ all -> 0x0096 }
        r7 = "libcore.io.DiskLruCache";	 Catch:{ all -> 0x0096 }
        r7 = r7.equals(r2);	 Catch:{ all -> 0x0096 }
        if (r7 == 0) goto L_0x0068;	 Catch:{ all -> 0x0096 }
    L_0x0028:
        r7 = "1";	 Catch:{ all -> 0x0096 }
        r7 = r7.equals(r3);	 Catch:{ all -> 0x0096 }
        if (r7 == 0) goto L_0x0068;	 Catch:{ all -> 0x0096 }
    L_0x0030:
        r7 = r9.appVersion;	 Catch:{ all -> 0x0096 }
        r7 = java.lang.Integer.toString(r7);	 Catch:{ all -> 0x0096 }
        r4 = r7.equals(r4);	 Catch:{ all -> 0x0096 }
        if (r4 == 0) goto L_0x0068;	 Catch:{ all -> 0x0096 }
    L_0x003c:
        r4 = r9.valueCount;	 Catch:{ all -> 0x0096 }
        r4 = java.lang.Integer.toString(r4);	 Catch:{ all -> 0x0096 }
        r4 = r4.equals(r5);	 Catch:{ all -> 0x0096 }
        if (r4 == 0) goto L_0x0068;	 Catch:{ all -> 0x0096 }
    L_0x0048:
        r4 = "";	 Catch:{ all -> 0x0096 }
        r4 = r4.equals(r6);	 Catch:{ all -> 0x0096 }
        if (r4 == 0) goto L_0x0068;
    L_0x0050:
        r0 = 0;
    L_0x0051:
        r2 = r1.readUtf8LineStrict();	 Catch:{ EOFException -> 0x005b }
        r9.readJournalLine(r2);	 Catch:{ EOFException -> 0x005b }
        r0 = r0 + 1;
        goto L_0x0051;
    L_0x005b:
        r2 = r9.lruEntries;	 Catch:{ all -> 0x0096 }
        r2 = r2.size();	 Catch:{ all -> 0x0096 }
        r0 = r0 - r2;	 Catch:{ all -> 0x0096 }
        r9.redundantOpCount = r0;	 Catch:{ all -> 0x0096 }
        com.squareup.okhttp.internal.Util.closeQuietly(r1);
        return;
    L_0x0068:
        r4 = new java.io.IOException;	 Catch:{ all -> 0x0096 }
        r7 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0096 }
        r7.<init>();	 Catch:{ all -> 0x0096 }
        r8 = "unexpected journal header: [";	 Catch:{ all -> 0x0096 }
        r7.append(r8);	 Catch:{ all -> 0x0096 }
        r7.append(r2);	 Catch:{ all -> 0x0096 }
        r7.append(r0);	 Catch:{ all -> 0x0096 }
        r7.append(r3);	 Catch:{ all -> 0x0096 }
        r7.append(r0);	 Catch:{ all -> 0x0096 }
        r7.append(r5);	 Catch:{ all -> 0x0096 }
        r7.append(r0);	 Catch:{ all -> 0x0096 }
        r7.append(r6);	 Catch:{ all -> 0x0096 }
        r0 = "]";	 Catch:{ all -> 0x0096 }
        r7.append(r0);	 Catch:{ all -> 0x0096 }
        r0 = r7.toString();	 Catch:{ all -> 0x0096 }
        r4.<init>(r0);	 Catch:{ all -> 0x0096 }
        throw r4;	 Catch:{ all -> 0x0096 }
    L_0x0096:
        r0 = move-exception;
        com.squareup.okhttp.internal.Util.closeQuietly(r1);
        goto L_0x009c;
    L_0x009b:
        throw r0;
    L_0x009c:
        goto L_0x009b;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.DiskLruCache.readJournal():void");
    }

    private void readJournalLine(String str) throws IOException {
        int indexOf = str.indexOf(32);
        String str2 = "unexpected journal line: ";
        if (indexOf != -1) {
            String substring;
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                substring = str.substring(i);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.lruEntries.remove(substring);
                    return;
                }
            }
            substring = str.substring(i, indexOf2);
            Entry entry = (Entry) this.lruEntries.get(substring);
            if (entry == null) {
                entry = new Entry(substring);
                this.lruEntries.put(substring, entry);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                str = str.substring(indexOf2 + 1).split(ConstantUtils.PLACEHOLDER_STR_ONE);
                entry.readable = true;
                entry.currentEditor = null;
                entry.setLengths(str);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                entry.currentEditor = new Editor(entry);
            } else if (!(indexOf2 == -1 && indexOf == 4 && str.startsWith("READ"))) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(str);
                throw new IOException(stringBuilder.toString());
            }
            return;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append(str);
        throw new IOException(stringBuilder.toString());
    }

    private void processJournal() throws IOException {
        deleteIfExists(this.journalFileTmp);
        Iterator it = this.lruEntries.values().iterator();
        while (it.hasNext()) {
            Entry entry = (Entry) it.next();
            int i = 0;
            if (entry.currentEditor == null) {
                while (i < this.valueCount) {
                    this.size += entry.lengths[i];
                    i++;
                }
            } else {
                entry.currentEditor = null;
                while (i < this.valueCount) {
                    deleteIfExists(entry.getCleanFile(i));
                    deleteIfExists(entry.getDirtyFile(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    private synchronized void rebuildJournal() throws IOException {
        if (this.journalWriter != null) {
            this.journalWriter.close();
        }
        Sink buffer = Okio.buffer(Okio.sink(new FileOutputStream(this.journalFileTmp)));
        try {
            buffer.writeUtf8("libcore.io.DiskLruCache").writeByte(10);
            buffer.writeUtf8("1").writeByte(10);
            buffer.writeUtf8(Integer.toString(this.appVersion)).writeByte(10);
            buffer.writeUtf8(Integer.toString(this.valueCount)).writeByte(10);
            buffer.writeByte(10);
            for (Entry entry : this.lruEntries.values()) {
                if (entry.currentEditor != null) {
                    buffer.writeUtf8("DIRTY").writeByte(32);
                    buffer.writeUtf8(entry.key);
                    buffer.writeByte(10);
                } else {
                    buffer.writeUtf8("CLEAN").writeByte(32);
                    buffer.writeUtf8(entry.key);
                    buffer.writeUtf8(entry.getLengths());
                    buffer.writeByte(10);
                }
            }
            if (this.journalFile.exists()) {
                renameTo(this.journalFile, this.journalFileBackup, true);
            }
            renameTo(this.journalFileTmp, this.journalFile, false);
            this.journalFileBackup.delete();
            this.journalWriter = Okio.buffer(Okio.sink(new FileOutputStream(this.journalFile, true)));
        } finally {
            buffer.close();
        }
    }

    private static void deleteIfExists(File file) throws IOException {
        if (!file.delete()) {
            if (file.exists()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("failed to delete ");
                stringBuilder.append(file);
                throw new IOException(stringBuilder.toString());
            }
        }
    }

    private static void renameTo(File file, File file2, boolean z) throws IOException {
        if (z) {
            deleteIfExists(file2);
        }
        if (file.renameTo(file2) == null) {
            throw new IOException();
        }
    }

    public synchronized com.squareup.okhttp.internal.DiskLruCache.Snapshot get(java.lang.String r12) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r11 = this;
        monitor-enter(r11);
        r11.checkNotClosed();	 Catch:{ all -> 0x0083 }
        r11.validateKey(r12);	 Catch:{ all -> 0x0083 }
        r0 = r11.lruEntries;	 Catch:{ all -> 0x0083 }
        r0 = r0.get(r12);	 Catch:{ all -> 0x0083 }
        r0 = (com.squareup.okhttp.internal.DiskLruCache.Entry) r0;	 Catch:{ all -> 0x0083 }
        r1 = 0;
        if (r0 != 0) goto L_0x0014;
    L_0x0012:
        monitor-exit(r11);
        return r1;
    L_0x0014:
        r2 = r0.readable;	 Catch:{ all -> 0x0083 }
        if (r2 != 0) goto L_0x001c;
    L_0x001a:
        monitor-exit(r11);
        return r1;
    L_0x001c:
        r2 = r11.valueCount;	 Catch:{ all -> 0x0083 }
        r8 = new java.io.InputStream[r2];	 Catch:{ all -> 0x0083 }
        r2 = 0;
        r3 = 0;
    L_0x0022:
        r4 = r11.valueCount;	 Catch:{ FileNotFoundException -> 0x0071 }
        if (r3 >= r4) goto L_0x0034;	 Catch:{ FileNotFoundException -> 0x0071 }
    L_0x0026:
        r4 = new java.io.FileInputStream;	 Catch:{ FileNotFoundException -> 0x0071 }
        r5 = r0.getCleanFile(r3);	 Catch:{ FileNotFoundException -> 0x0071 }
        r4.<init>(r5);	 Catch:{ FileNotFoundException -> 0x0071 }
        r8[r3] = r4;	 Catch:{ FileNotFoundException -> 0x0071 }
        r3 = r3 + 1;
        goto L_0x0022;
    L_0x0034:
        r1 = r11.redundantOpCount;	 Catch:{ all -> 0x0083 }
        r1 = r1 + 1;	 Catch:{ all -> 0x0083 }
        r11.redundantOpCount = r1;	 Catch:{ all -> 0x0083 }
        r1 = r11.journalWriter;	 Catch:{ all -> 0x0083 }
        r2 = "READ";	 Catch:{ all -> 0x0083 }
        r1 = r1.writeUtf8(r2);	 Catch:{ all -> 0x0083 }
        r2 = 32;	 Catch:{ all -> 0x0083 }
        r1 = r1.writeByte(r2);	 Catch:{ all -> 0x0083 }
        r1 = r1.writeUtf8(r12);	 Catch:{ all -> 0x0083 }
        r2 = 10;	 Catch:{ all -> 0x0083 }
        r1.writeByte(r2);	 Catch:{ all -> 0x0083 }
        r1 = r11.journalRebuildRequired();	 Catch:{ all -> 0x0083 }
        if (r1 == 0) goto L_0x005e;	 Catch:{ all -> 0x0083 }
    L_0x0057:
        r1 = r11.executorService;	 Catch:{ all -> 0x0083 }
        r2 = r11.cleanupRunnable;	 Catch:{ all -> 0x0083 }
        r1.execute(r2);	 Catch:{ all -> 0x0083 }
    L_0x005e:
        r1 = new com.squareup.okhttp.internal.DiskLruCache$Snapshot;	 Catch:{ all -> 0x0083 }
        r6 = r0.sequenceNumber;	 Catch:{ all -> 0x0083 }
        r9 = r0.lengths;	 Catch:{ all -> 0x0083 }
        r10 = 0;	 Catch:{ all -> 0x0083 }
        r3 = r1;	 Catch:{ all -> 0x0083 }
        r4 = r11;	 Catch:{ all -> 0x0083 }
        r5 = r12;	 Catch:{ all -> 0x0083 }
        r3.<init>(r5, r6, r8, r9);	 Catch:{ all -> 0x0083 }
        monitor-exit(r11);
        return r1;
    L_0x0071:
        r12 = r11.valueCount;	 Catch:{ all -> 0x0083 }
        if (r2 >= r12) goto L_0x0081;	 Catch:{ all -> 0x0083 }
    L_0x0075:
        r12 = r8[r2];	 Catch:{ all -> 0x0083 }
        if (r12 == 0) goto L_0x0081;	 Catch:{ all -> 0x0083 }
    L_0x0079:
        r12 = r8[r2];	 Catch:{ all -> 0x0083 }
        com.squareup.okhttp.internal.Util.closeQuietly(r12);	 Catch:{ all -> 0x0083 }
        r2 = r2 + 1;
        goto L_0x0071;
    L_0x0081:
        monitor-exit(r11);
        return r1;
    L_0x0083:
        r12 = move-exception;
        monitor-exit(r11);
        goto L_0x0087;
    L_0x0086:
        throw r12;
    L_0x0087:
        goto L_0x0086;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.DiskLruCache.get(java.lang.String):com.squareup.okhttp.internal.DiskLruCache$Snapshot");
    }

    public Editor edit(String str) throws IOException {
        return edit(str, -1);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized com.squareup.okhttp.internal.DiskLruCache.Editor edit(java.lang.String r6, long r7) throws java.io.IOException {
        /*
        r5 = this;
        monitor-enter(r5);
        r5.checkNotClosed();	 Catch:{ all -> 0x005d }
        r5.validateKey(r6);	 Catch:{ all -> 0x005d }
        r0 = r5.lruEntries;	 Catch:{ all -> 0x005d }
        r0 = r0.get(r6);	 Catch:{ all -> 0x005d }
        r0 = (com.squareup.okhttp.internal.DiskLruCache.Entry) r0;	 Catch:{ all -> 0x005d }
        r1 = -1;
        r3 = 0;
        r4 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1));
        if (r4 == 0) goto L_0x0022;
    L_0x0016:
        if (r0 == 0) goto L_0x0020;
    L_0x0018:
        r1 = r0.sequenceNumber;	 Catch:{ all -> 0x005d }
        r4 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1));
        if (r4 == 0) goto L_0x0022;
    L_0x0020:
        monitor-exit(r5);
        return r3;
    L_0x0022:
        if (r0 != 0) goto L_0x002f;
    L_0x0024:
        r0 = new com.squareup.okhttp.internal.DiskLruCache$Entry;	 Catch:{ all -> 0x005d }
        r0.<init>(r6);	 Catch:{ all -> 0x005d }
        r7 = r5.lruEntries;	 Catch:{ all -> 0x005d }
        r7.put(r6, r0);	 Catch:{ all -> 0x005d }
        goto L_0x0037;
    L_0x002f:
        r7 = r0.currentEditor;	 Catch:{ all -> 0x005d }
        if (r7 == 0) goto L_0x0037;
    L_0x0035:
        monitor-exit(r5);
        return r3;
    L_0x0037:
        r7 = new com.squareup.okhttp.internal.DiskLruCache$Editor;	 Catch:{ all -> 0x005d }
        r7.<init>(r0);	 Catch:{ all -> 0x005d }
        r0.currentEditor = r7;	 Catch:{ all -> 0x005d }
        r8 = r5.journalWriter;	 Catch:{ all -> 0x005d }
        r0 = "DIRTY";
        r8 = r8.writeUtf8(r0);	 Catch:{ all -> 0x005d }
        r0 = 32;
        r8 = r8.writeByte(r0);	 Catch:{ all -> 0x005d }
        r6 = r8.writeUtf8(r6);	 Catch:{ all -> 0x005d }
        r8 = 10;
        r6.writeByte(r8);	 Catch:{ all -> 0x005d }
        r6 = r5.journalWriter;	 Catch:{ all -> 0x005d }
        r6.flush();	 Catch:{ all -> 0x005d }
        monitor-exit(r5);
        return r7;
    L_0x005d:
        r6 = move-exception;
        monitor-exit(r5);
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.DiskLruCache.edit(java.lang.String, long):com.squareup.okhttp.internal.DiskLruCache$Editor");
    }

    public File getDirectory() {
        return this.directory;
    }

    public synchronized long getMaxSize() {
        return this.maxSize;
    }

    public synchronized void setMaxSize(long j) {
        this.maxSize = j;
        this.executorService.execute(this.cleanupRunnable);
    }

    public synchronized long size() {
        return this.size;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized void completeEdit(com.squareup.okhttp.internal.DiskLruCache.Editor r10, boolean r11) throws java.io.IOException {
        /*
        r9 = this;
        monitor-enter(r9);
        r0 = r10.entry;	 Catch:{ all -> 0x010c }
        r1 = r0.currentEditor;	 Catch:{ all -> 0x010c }
        if (r1 != r10) goto L_0x0106;
    L_0x000b:
        r1 = 0;
        if (r11 == 0) goto L_0x004d;
    L_0x000e:
        r2 = r0.readable;	 Catch:{ all -> 0x010c }
        if (r2 != 0) goto L_0x004d;
    L_0x0014:
        r2 = 0;
    L_0x0015:
        r3 = r9.valueCount;	 Catch:{ all -> 0x010c }
        if (r2 >= r3) goto L_0x004d;
    L_0x0019:
        r3 = r10.written;	 Catch:{ all -> 0x010c }
        r3 = r3[r2];	 Catch:{ all -> 0x010c }
        if (r3 == 0) goto L_0x0033;
    L_0x0021:
        r3 = r0.getDirtyFile(r2);	 Catch:{ all -> 0x010c }
        r3 = r3.exists();	 Catch:{ all -> 0x010c }
        if (r3 != 0) goto L_0x0030;
    L_0x002b:
        r10.abort();	 Catch:{ all -> 0x010c }
        monitor-exit(r9);
        return;
    L_0x0030:
        r2 = r2 + 1;
        goto L_0x0015;
    L_0x0033:
        r10.abort();	 Catch:{ all -> 0x010c }
        r10 = new java.lang.IllegalStateException;	 Catch:{ all -> 0x010c }
        r11 = new java.lang.StringBuilder;	 Catch:{ all -> 0x010c }
        r11.<init>();	 Catch:{ all -> 0x010c }
        r0 = "Newly created entry didn't create value for index ";
        r11.append(r0);	 Catch:{ all -> 0x010c }
        r11.append(r2);	 Catch:{ all -> 0x010c }
        r11 = r11.toString();	 Catch:{ all -> 0x010c }
        r10.<init>(r11);	 Catch:{ all -> 0x010c }
        throw r10;	 Catch:{ all -> 0x010c }
    L_0x004d:
        r10 = r9.valueCount;	 Catch:{ all -> 0x010c }
        if (r1 >= r10) goto L_0x0081;
    L_0x0051:
        r10 = r0.getDirtyFile(r1);	 Catch:{ all -> 0x010c }
        if (r11 == 0) goto L_0x007b;
    L_0x0057:
        r2 = r10.exists();	 Catch:{ all -> 0x010c }
        if (r2 == 0) goto L_0x007e;
    L_0x005d:
        r2 = r0.getCleanFile(r1);	 Catch:{ all -> 0x010c }
        r10.renameTo(r2);	 Catch:{ all -> 0x010c }
        r10 = r0.lengths;	 Catch:{ all -> 0x010c }
        r3 = r10[r1];	 Catch:{ all -> 0x010c }
        r5 = r2.length();	 Catch:{ all -> 0x010c }
        r10 = r0.lengths;	 Catch:{ all -> 0x010c }
        r10[r1] = r5;	 Catch:{ all -> 0x010c }
        r7 = r9.size;	 Catch:{ all -> 0x010c }
        r7 = r7 - r3;
        r7 = r7 + r5;
        r9.size = r7;	 Catch:{ all -> 0x010c }
        goto L_0x007e;
    L_0x007b:
        deleteIfExists(r10);	 Catch:{ all -> 0x010c }
    L_0x007e:
        r1 = r1 + 1;
        goto L_0x004d;
    L_0x0081:
        r10 = r9.redundantOpCount;	 Catch:{ all -> 0x010c }
        r1 = 1;
        r10 = r10 + r1;
        r9.redundantOpCount = r10;	 Catch:{ all -> 0x010c }
        r10 = 0;
        r0.currentEditor = r10;	 Catch:{ all -> 0x010c }
        r10 = r0.readable;	 Catch:{ all -> 0x010c }
        r10 = r10 | r11;
        r2 = 10;
        r3 = 32;
        if (r10 == 0) goto L_0x00c8;
    L_0x0096:
        r0.readable = r1;	 Catch:{ all -> 0x010c }
        r10 = r9.journalWriter;	 Catch:{ all -> 0x010c }
        r1 = "CLEAN";
        r10 = r10.writeUtf8(r1);	 Catch:{ all -> 0x010c }
        r10.writeByte(r3);	 Catch:{ all -> 0x010c }
        r10 = r9.journalWriter;	 Catch:{ all -> 0x010c }
        r1 = r0.key;	 Catch:{ all -> 0x010c }
        r10.writeUtf8(r1);	 Catch:{ all -> 0x010c }
        r10 = r9.journalWriter;	 Catch:{ all -> 0x010c }
        r1 = r0.getLengths();	 Catch:{ all -> 0x010c }
        r10.writeUtf8(r1);	 Catch:{ all -> 0x010c }
        r10 = r9.journalWriter;	 Catch:{ all -> 0x010c }
        r10.writeByte(r2);	 Catch:{ all -> 0x010c }
        if (r11 == 0) goto L_0x00ea;
    L_0x00bd:
        r10 = r9.nextSequenceNumber;	 Catch:{ all -> 0x010c }
        r1 = 1;
        r1 = r1 + r10;
        r9.nextSequenceNumber = r1;	 Catch:{ all -> 0x010c }
        r0.sequenceNumber = r10;	 Catch:{ all -> 0x010c }
        goto L_0x00ea;
    L_0x00c8:
        r10 = r9.lruEntries;	 Catch:{ all -> 0x010c }
        r11 = r0.key;	 Catch:{ all -> 0x010c }
        r10.remove(r11);	 Catch:{ all -> 0x010c }
        r10 = r9.journalWriter;	 Catch:{ all -> 0x010c }
        r11 = "REMOVE";
        r10 = r10.writeUtf8(r11);	 Catch:{ all -> 0x010c }
        r10.writeByte(r3);	 Catch:{ all -> 0x010c }
        r10 = r9.journalWriter;	 Catch:{ all -> 0x010c }
        r11 = r0.key;	 Catch:{ all -> 0x010c }
        r10.writeUtf8(r11);	 Catch:{ all -> 0x010c }
        r10 = r9.journalWriter;	 Catch:{ all -> 0x010c }
        r10.writeByte(r2);	 Catch:{ all -> 0x010c }
    L_0x00ea:
        r10 = r9.journalWriter;	 Catch:{ all -> 0x010c }
        r10.flush();	 Catch:{ all -> 0x010c }
        r10 = r9.size;	 Catch:{ all -> 0x010c }
        r0 = r9.maxSize;	 Catch:{ all -> 0x010c }
        r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1));
        if (r2 > 0) goto L_0x00fd;
    L_0x00f7:
        r10 = r9.journalRebuildRequired();	 Catch:{ all -> 0x010c }
        if (r10 == 0) goto L_0x0104;
    L_0x00fd:
        r10 = r9.executorService;	 Catch:{ all -> 0x010c }
        r11 = r9.cleanupRunnable;	 Catch:{ all -> 0x010c }
        r10.execute(r11);	 Catch:{ all -> 0x010c }
    L_0x0104:
        monitor-exit(r9);
        return;
    L_0x0106:
        r10 = new java.lang.IllegalStateException;	 Catch:{ all -> 0x010c }
        r10.<init>();	 Catch:{ all -> 0x010c }
        throw r10;	 Catch:{ all -> 0x010c }
    L_0x010c:
        r10 = move-exception;
        monitor-exit(r9);
        goto L_0x0110;
    L_0x010f:
        throw r10;
    L_0x0110:
        goto L_0x010f;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.DiskLruCache.completeEdit(com.squareup.okhttp.internal.DiskLruCache$Editor, boolean):void");
    }

    private boolean journalRebuildRequired() {
        int i = this.redundantOpCount;
        return i >= 2000 && i >= this.lruEntries.size();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean remove(java.lang.String r8) throws java.io.IOException {
        /*
        r7 = this;
        monitor-enter(r7);
        r7.checkNotClosed();	 Catch:{ all -> 0x006d }
        r7.validateKey(r8);	 Catch:{ all -> 0x006d }
        r0 = r7.lruEntries;	 Catch:{ all -> 0x006d }
        r0 = r0.get(r8);	 Catch:{ all -> 0x006d }
        r0 = (com.squareup.okhttp.internal.DiskLruCache.Entry) r0;	 Catch:{ all -> 0x006d }
        r1 = 0;
        if (r0 == 0) goto L_0x006b;
    L_0x0012:
        r2 = r0.currentEditor;	 Catch:{ all -> 0x006d }
        if (r2 == 0) goto L_0x0019;
    L_0x0018:
        goto L_0x006b;
    L_0x0019:
        r2 = r7.valueCount;	 Catch:{ all -> 0x006d }
        if (r1 >= r2) goto L_0x003a;
    L_0x001d:
        r2 = r0.getCleanFile(r1);	 Catch:{ all -> 0x006d }
        deleteIfExists(r2);	 Catch:{ all -> 0x006d }
        r2 = r7.size;	 Catch:{ all -> 0x006d }
        r4 = r0.lengths;	 Catch:{ all -> 0x006d }
        r5 = r4[r1];	 Catch:{ all -> 0x006d }
        r2 = r2 - r5;
        r7.size = r2;	 Catch:{ all -> 0x006d }
        r2 = r0.lengths;	 Catch:{ all -> 0x006d }
        r3 = 0;
        r2[r1] = r3;	 Catch:{ all -> 0x006d }
        r1 = r1 + 1;
        goto L_0x0019;
    L_0x003a:
        r0 = r7.redundantOpCount;	 Catch:{ all -> 0x006d }
        r1 = 1;
        r0 = r0 + r1;
        r7.redundantOpCount = r0;	 Catch:{ all -> 0x006d }
        r0 = r7.journalWriter;	 Catch:{ all -> 0x006d }
        r2 = "REMOVE";
        r0 = r0.writeUtf8(r2);	 Catch:{ all -> 0x006d }
        r2 = 32;
        r0 = r0.writeByte(r2);	 Catch:{ all -> 0x006d }
        r0 = r0.writeUtf8(r8);	 Catch:{ all -> 0x006d }
        r2 = 10;
        r0.writeByte(r2);	 Catch:{ all -> 0x006d }
        r0 = r7.lruEntries;	 Catch:{ all -> 0x006d }
        r0.remove(r8);	 Catch:{ all -> 0x006d }
        r8 = r7.journalRebuildRequired();	 Catch:{ all -> 0x006d }
        if (r8 == 0) goto L_0x0069;
    L_0x0062:
        r8 = r7.executorService;	 Catch:{ all -> 0x006d }
        r0 = r7.cleanupRunnable;	 Catch:{ all -> 0x006d }
        r8.execute(r0);	 Catch:{ all -> 0x006d }
    L_0x0069:
        monitor-exit(r7);
        return r1;
    L_0x006b:
        monitor-exit(r7);
        return r1;
    L_0x006d:
        r8 = move-exception;
        monitor-exit(r7);
        goto L_0x0071;
    L_0x0070:
        throw r8;
    L_0x0071:
        goto L_0x0070;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.DiskLruCache.remove(java.lang.String):boolean");
    }

    public boolean isClosed() {
        return this.journalWriter == null;
    }

    private void checkNotClosed() {
        if (this.journalWriter == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public synchronized void flush() throws IOException {
        checkNotClosed();
        trimToSize();
        this.journalWriter.flush();
    }

    public synchronized void close() throws IOException {
        if (this.journalWriter != null) {
            for (Object obj : this.lruEntries.values().toArray()) {
                Entry entry = (Entry) obj;
                if (entry.currentEditor != null) {
                    entry.currentEditor.abort();
                }
            }
            trimToSize();
            this.journalWriter.close();
            this.journalWriter = null;
        }
    }

    private void trimToSize() throws IOException {
        while (this.size > this.maxSize) {
            remove((String) ((java.util.Map.Entry) this.lruEntries.entrySet().iterator().next()).getKey());
        }
    }

    public void delete() throws IOException {
        close();
        Util.deleteContents(this.directory);
    }

    private void validateKey(String str) {
        if (!LEGAL_KEY_PATTERN.matcher(str).matches()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("keys must match regex [a-z0-9_-]{1,64}: \"");
            stringBuilder.append(str);
            stringBuilder.append("\"");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    private static String inputStreamToString(InputStream inputStream) throws IOException {
        try {
            Buffer buffer = new Buffer();
            buffer.writeAll(Okio.source(inputStream));
            String readUtf8 = buffer.readUtf8();
            return readUtf8;
        } finally {
            Util.closeQuietly((Closeable) inputStream);
        }
    }
}
