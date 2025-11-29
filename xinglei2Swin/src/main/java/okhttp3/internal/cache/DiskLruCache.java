package okhttp3.internal.cache;

import com.facebook.cache.disk.DefaultDiskStorage$FileType;
import com.slzhibo.library.websocket.nvwebsocket.ConnectSocketParams;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin._Assertions;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.Typography;
import okhttp3.internal.Util;
import okhttp3.internal.io.FileSystem;
import okhttp3.internal.platform.Platform;
import okio.BufferedSink;
import okio.Okio;
import okio.Sink;
import okio.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010)\n\u0002\b\u0007\u0018\u0000 V2\u00020\u00012\u00020\u0002:\u0004VWXYB7\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\b\u00104\u001a\u000205H\u0002J\b\u00106\u001a\u000205H\u0016J!\u00107\u001a\u0002052\n\u00108\u001a\u000609R\u00020\u00002\u0006\u0010:\u001a\u00020\u0012H\u0000¢\u0006\u0002\b;J\u0006\u0010<\u001a\u000205J \u0010=\u001a\b\u0018\u000109R\u00020\u00002\u0006\u0010>\u001a\u00020$2\b\b\u0002\u0010?\u001a\u00020\u000bH\u0007J\u0006\u0010@\u001a\u000205J\b\u0010A\u001a\u000205H\u0016J\u0017\u0010B\u001a\b\u0018\u00010CR\u00020\u00002\u0006\u0010>\u001a\u00020$H\u0002J\u0006\u0010D\u001a\u000205J\u0006\u0010E\u001a\u00020\u0012J\b\u0010F\u001a\u00020\u0012H\u0002J\b\u0010G\u001a\u00020!H\u0002J\b\u0010H\u001a\u000205H\u0002J\b\u0010I\u001a\u000205H\u0002J\u0010\u0010J\u001a\u0002052\u0006\u0010K\u001a\u00020$H\u0002J\r\u0010L\u001a\u000205H\u0000¢\u0006\u0002\bMJ\u000e\u0010N\u001a\u00020\u00122\u0006\u0010>\u001a\u00020$J\u0019\u0010O\u001a\u00020\u00122\n\u0010P\u001a\u00060%R\u00020\u0000H\u0000¢\u0006\u0002\bQJ\u0006\u00101\u001a\u00020\u000bJ\u0010\u0010R\u001a\f\u0012\b\u0012\u00060CR\u00020\u00000SJ\u0006\u0010T\u001a\u000205J\u0010\u0010U\u001a\u0002052\u0006\u0010>\u001a\u00020$H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\f\u001a\u00020\rX\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u000e¢\u0006\u0002\n\u0000R$\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020$\u0012\b\u0012\u00060%R\u00020\u00000#X\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R&\u0010\n\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000b8F@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u000e\u0010-\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\bX\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103¨\u0006Z"}, d2 = {"Lokhttp3/internal/cache/DiskLruCache;", "Ljava/io/Closeable;", "Ljava/io/Flushable;", "fileSystem", "Lokhttp3/internal/io/FileSystem;", "directory", "Ljava/io/File;", "appVersion", "", "valueCount", "maxSize", "", "executor", "Ljava/util/concurrent/Executor;", "(Lokhttp3/internal/io/FileSystem;Ljava/io/File;IIJLjava/util/concurrent/Executor;)V", "cleanupRunnable", "Ljava/lang/Runnable;", "closed", "", "getClosed$okhttp", "()Z", "setClosed$okhttp", "(Z)V", "getDirectory", "()Ljava/io/File;", "getFileSystem$okhttp", "()Lokhttp3/internal/io/FileSystem;", "hasJournalErrors", "initialized", "journalFile", "journalFileBackup", "journalFileTmp", "journalWriter", "Lokio/BufferedSink;", "lruEntries", "Ljava/util/LinkedHashMap;", "", "Lokhttp3/internal/cache/DiskLruCache$Entry;", "getLruEntries$okhttp", "()Ljava/util/LinkedHashMap;", "value", "getMaxSize", "()J", "setMaxSize", "(J)V", "mostRecentRebuildFailed", "mostRecentTrimFailed", "nextSequenceNumber", "redundantOpCount", "size", "getValueCount$okhttp", "()I", "checkNotClosed", "", "close", "completeEdit", "editor", "Lokhttp3/internal/cache/DiskLruCache$Editor;", "success", "completeEdit$okhttp", "delete", "edit", "key", "expectedSequenceNumber", "evictAll", "flush", "get", "Lokhttp3/internal/cache/DiskLruCache$Snapshot;", "initialize", "isClosed", "journalRebuildRequired", "newJournalWriter", "processJournal", "readJournal", "readJournalLine", "line", "rebuildJournal", "rebuildJournal$okhttp", "remove", "removeEntry", "entry", "removeEntry$okhttp", "snapshots", "", "trimToSize", "validateKey", "Companion", "Editor", "Entry", "Snapshot", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class DiskLruCache implements Closeable, Flushable {
    @JvmField
    public static final long ANY_SEQUENCE_NUMBER = -1;
    @NotNull
    @JvmField
    public static final String CLEAN = CLEAN;
    public static final Companion Companion = new Companion();
    @NotNull
    @JvmField
    public static final String DIRTY = DIRTY;
    @NotNull
    @JvmField
    public static final String JOURNAL_FILE = JOURNAL_FILE;
    @NotNull
    @JvmField
    public static final String JOURNAL_FILE_BACKUP = JOURNAL_FILE_BACKUP;
    @NotNull
    @JvmField
    public static final String JOURNAL_FILE_TEMP = JOURNAL_FILE_TEMP;
    @NotNull
    @JvmField
    public static final Regex LEGAL_KEY_PATTERN = new Regex("[a-z0-9_-]{1,120}");
    @NotNull
    @JvmField
    public static final String MAGIC = MAGIC;
    @NotNull
    @JvmField
    public static final String READ = READ;
    @NotNull
    @JvmField
    public static final String REMOVE = REMOVE;
    @NotNull
    @JvmField
    public static final String VERSION_1 = "1";
    private final int appVersion;
    private final Runnable cleanupRunnable = new DiskLruCache$cleanupRunnable$1(this);
    private boolean closed;
    @NotNull
    private final File directory;
    private final Executor executor;
    @NotNull
    private final FileSystem fileSystem;
    private boolean hasJournalErrors;
    private boolean initialized;
    private final File journalFile = new File(this.directory, JOURNAL_FILE);
    private final File journalFileBackup = new File(this.directory, JOURNAL_FILE_BACKUP);
    private final File journalFileTmp = new File(this.directory, JOURNAL_FILE_TEMP);
    private BufferedSink journalWriter;
    @NotNull
    private final LinkedHashMap<String, Entry> lruEntries = new LinkedHashMap(null, 1061158912, 1);
    private long maxSize;
    private boolean mostRecentRebuildFailed;
    private boolean mostRecentTrimFailed;
    private long nextSequenceNumber;
    private int redundantOpCount;
    private long size;
    private final int valueCount;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u00020\u00048\u0006XD¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00068\u0006XD¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00068\u0006XD¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00068\u0006XD¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00068\u0006XD¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u00068\u0006XD¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\f8\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u00068\u0006XD¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u00068\u0006XD¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u00068\u0006XD¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u00020\u00068\u0006XD¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lokhttp3/internal/cache/DiskLruCache$Companion;", "", "()V", "ANY_SEQUENCE_NUMBER", "", "CLEAN", "", "DIRTY", "JOURNAL_FILE", "JOURNAL_FILE_BACKUP", "JOURNAL_FILE_TEMP", "LEGAL_KEY_PATTERN", "Lkotlin/text/Regex;", "MAGIC", "READ", "REMOVE", "VERSION_1", "create", "Lokhttp3/internal/cache/DiskLruCache;", "fileSystem", "Lokhttp3/internal/io/FileSystem;", "directory", "Ljava/io/File;", "appVersion", "", "valueCount", "maxSize", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final DiskLruCache create(@NotNull FileSystem fileSystem, @NotNull File file, int i, int i2, long j) {
            FileSystem fileSystem2 = fileSystem;
            Intrinsics.checkParameterIsNotNull(fileSystem, "fileSystem");
            File file2 = file;
            Intrinsics.checkParameterIsNotNull(file, "directory");
            Object obj = null;
            if ((j > 0 ? 1 : null) != null) {
                if (i2 > 0) {
                    obj = 1;
                }
                if (obj != null) {
                    return new DiskLruCache(fileSystem, file, i, i2, j, new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), Util.threadFactory("OkHttp DiskLruCache", true)));
                }
                throw new IllegalArgumentException("valueCount <= 0".toString());
            }
            throw new IllegalArgumentException("maxSize <= 0".toString());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0013\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003R\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\r\u0010\u0011\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0002\u001a\u00060\u0003R\u00020\u0004X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lokhttp3/internal/cache/DiskLruCache$Editor;", "", "entry", "Lokhttp3/internal/cache/DiskLruCache$Entry;", "Lokhttp3/internal/cache/DiskLruCache;", "(Lokhttp3/internal/cache/DiskLruCache;Lokhttp3/internal/cache/DiskLruCache$Entry;)V", "done", "", "getEntry$okhttp", "()Lokhttp3/internal/cache/DiskLruCache$Entry;", "written", "", "getWritten$okhttp", "()[Z", "abort", "", "commit", "detach", "detach$okhttp", "newSink", "Lokio/Sink;", "index", "", "newSource", "Lokio/Source;", "okhttp"}, k = 1, mv = {1, 1, 15})
    public final class Editor {
        private boolean done;
        @NotNull
        private final Entry entry;
        final /* synthetic */ DiskLruCache this$0;
        @Nullable
        private final boolean[] written;

        public Editor(@NotNull DiskLruCache diskLruCache, Entry entry) {
            Intrinsics.checkParameterIsNotNull(entry, ConnectSocketParams.MESSAGE_ENTER_TYPE);
            this.this$0 = diskLruCache;
            this.entry = entry;
            this.written = this.entry.getReadable$okhttp() != null ? null : new boolean[diskLruCache.getValueCount$okhttp()];
        }

        @NotNull
        public final Entry getEntry$okhttp() {
            return this.entry;
        }

        @Nullable
        public final boolean[] getWritten$okhttp() {
            return this.written;
        }

        public final void detach$okhttp() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r4 = this;
            r0 = r4.entry;
            r0 = r0.getCurrentEditor$okhttp();
            r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4);
            if (r0 == 0) goto L_0x0033;
        L_0x000c:
            r0 = 0;
            r1 = r4.this$0;
            r1 = r1.getValueCount$okhttp();
        L_0x0013:
            if (r0 >= r1) goto L_0x002d;
        L_0x0015:
            r2 = r4.this$0;	 Catch:{ IOException -> 0x002a }
            r2 = r2.getFileSystem$okhttp();	 Catch:{ IOException -> 0x002a }
            r3 = r4.entry;	 Catch:{ IOException -> 0x002a }
            r3 = r3.getDirtyFiles$okhttp();	 Catch:{ IOException -> 0x002a }
            r3 = r3.get(r0);	 Catch:{ IOException -> 0x002a }
            r3 = (java.io.File) r3;	 Catch:{ IOException -> 0x002a }
            r2.delete(r3);	 Catch:{ IOException -> 0x002a }
        L_0x002a:
            r0 = r0 + 1;
            goto L_0x0013;
        L_0x002d:
            r0 = r4.entry;
            r1 = 0;
            r0.setCurrentEditor$okhttp(r1);
        L_0x0033:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Editor.detach$okhttp():void");
        }

        @org.jetbrains.annotations.Nullable
        public final okio.Source newSource(int r5) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r4 = this;
            r0 = r4.this$0;
            monitor-enter(r0);
            r1 = r4.done;	 Catch:{ all -> 0x0047 }
            r1 = r1 ^ 1;	 Catch:{ all -> 0x0047 }
            if (r1 == 0) goto L_0x003b;	 Catch:{ all -> 0x0047 }
        L_0x0009:
            r1 = r4.entry;	 Catch:{ all -> 0x0047 }
            r1 = r1.getReadable$okhttp();	 Catch:{ all -> 0x0047 }
            r2 = 0;	 Catch:{ all -> 0x0047 }
            if (r1 == 0) goto L_0x0039;	 Catch:{ all -> 0x0047 }
        L_0x0012:
            r1 = r4.entry;	 Catch:{ all -> 0x0047 }
            r1 = r1.getCurrentEditor$okhttp();	 Catch:{ all -> 0x0047 }
            r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4);	 Catch:{ all -> 0x0047 }
            r1 = r1 ^ 1;
            if (r1 == 0) goto L_0x0021;
        L_0x0020:
            goto L_0x0039;
        L_0x0021:
            r1 = r4.this$0;	 Catch:{ FileNotFoundException -> 0x0037 }
            r1 = r1.getFileSystem$okhttp();	 Catch:{ FileNotFoundException -> 0x0037 }
            r3 = r4.entry;	 Catch:{ FileNotFoundException -> 0x0037 }
            r3 = r3.getCleanFiles$okhttp();	 Catch:{ FileNotFoundException -> 0x0037 }
            r5 = r3.get(r5);	 Catch:{ FileNotFoundException -> 0x0037 }
            r5 = (java.io.File) r5;	 Catch:{ FileNotFoundException -> 0x0037 }
            r2 = r1.source(r5);	 Catch:{ FileNotFoundException -> 0x0037 }
        L_0x0037:
            monitor-exit(r0);
            return r2;
        L_0x0039:
            monitor-exit(r0);
            return r2;
        L_0x003b:
            r5 = "Check failed.";	 Catch:{ all -> 0x0047 }
            r1 = new java.lang.IllegalStateException;	 Catch:{ all -> 0x0047 }
            r5 = r5.toString();	 Catch:{ all -> 0x0047 }
            r1.<init>(r5);	 Catch:{ all -> 0x0047 }
            throw r1;	 Catch:{ all -> 0x0047 }
        L_0x0047:
            r5 = move-exception;
            monitor-exit(r0);
            throw r5;
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Editor.newSource(int):okio.Source");
        }

        @org.jetbrains.annotations.NotNull
        public final okio.Sink newSink(int r5) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r4 = this;
            r0 = r4.this$0;
            monitor-enter(r0);
            r1 = r4.done;	 Catch:{ all -> 0x0061 }
            r2 = 1;	 Catch:{ all -> 0x0061 }
            r1 = r1 ^ r2;	 Catch:{ all -> 0x0061 }
            if (r1 == 0) goto L_0x0055;	 Catch:{ all -> 0x0061 }
        L_0x0009:
            r1 = r4.entry;	 Catch:{ all -> 0x0061 }
            r1 = r1.getCurrentEditor$okhttp();	 Catch:{ all -> 0x0061 }
            r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4);	 Catch:{ all -> 0x0061 }
            r1 = r1 ^ r2;	 Catch:{ all -> 0x0061 }
            if (r1 == 0) goto L_0x001c;	 Catch:{ all -> 0x0061 }
        L_0x0016:
            r5 = okio.Okio.blackhole();	 Catch:{ all -> 0x0061 }
            monitor-exit(r0);
            return r5;
        L_0x001c:
            r1 = r4.entry;	 Catch:{ all -> 0x0061 }
            r1 = r1.getReadable$okhttp();	 Catch:{ all -> 0x0061 }
            if (r1 != 0) goto L_0x002d;	 Catch:{ all -> 0x0061 }
        L_0x0024:
            r1 = r4.written;	 Catch:{ all -> 0x0061 }
            if (r1 != 0) goto L_0x002b;	 Catch:{ all -> 0x0061 }
        L_0x0028:
            kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x0061 }
        L_0x002b:
            r1[r5] = r2;	 Catch:{ all -> 0x0061 }
        L_0x002d:
            r1 = r4.entry;	 Catch:{ all -> 0x0061 }
            r1 = r1.getDirtyFiles$okhttp();	 Catch:{ all -> 0x0061 }
            r1 = r1.get(r5);	 Catch:{ all -> 0x0061 }
            r1 = (java.io.File) r1;	 Catch:{ all -> 0x0061 }
            r2 = r4.this$0;	 Catch:{ FileNotFoundException -> 0x004f }
            r2 = r2.getFileSystem$okhttp();	 Catch:{ FileNotFoundException -> 0x004f }
            r1 = r2.sink(r1);	 Catch:{ FileNotFoundException -> 0x004f }
            r2 = new okhttp3.internal.cache.FaultHidingSink;	 Catch:{ all -> 0x0061 }
            r3 = new okhttp3.internal.cache.DiskLruCache$Editor$newSink$$inlined$synchronized$lambda$1;	 Catch:{ all -> 0x0061 }
            r3.<init>(r4, r5);	 Catch:{ all -> 0x0061 }
            r2.<init>(r1, r3);	 Catch:{ all -> 0x0061 }
            monitor-exit(r0);
            return r2;
        L_0x004f:
            r5 = okio.Okio.blackhole();	 Catch:{ all -> 0x0061 }
            monitor-exit(r0);
            return r5;
        L_0x0055:
            r5 = "Check failed.";	 Catch:{ all -> 0x0061 }
            r1 = new java.lang.IllegalStateException;	 Catch:{ all -> 0x0061 }
            r5 = r5.toString();	 Catch:{ all -> 0x0061 }
            r1.<init>(r5);	 Catch:{ all -> 0x0061 }
            throw r1;	 Catch:{ all -> 0x0061 }
        L_0x0061:
            r5 = move-exception;
            monitor-exit(r0);
            throw r5;
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Editor.newSink(int):okio.Sink");
        }

        public final void commit() throws IOException {
            synchronized (this.this$0) {
                if ((this.done ^ 1) != 0) {
                    if (Intrinsics.areEqual(this.entry.getCurrentEditor$okhttp(), (Object) this)) {
                        this.this$0.completeEdit$okhttp(this, true);
                    }
                    this.done = true;
                    Unit unit = Unit.INSTANCE;
                } else {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
        }

        public final void abort() throws IOException {
            synchronized (this.this$0) {
                if ((this.done ^ 1) != 0) {
                    if (Intrinsics.areEqual(this.entry.getCurrentEditor$okhttp(), (Object) this)) {
                        this.this$0.completeEdit$okhttp(this, false);
                    }
                    this.done = true;
                    Unit unit = Unit.INSTANCE;
                } else {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030(H\u0002J\u001b\u0010)\u001a\u00020*2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030(H\u0000¢\u0006\u0002\b+J\u0013\u0010,\u001a\b\u0018\u00010-R\u00020\fH\u0000¢\u0006\u0002\b.J\u0015\u0010/\u001a\u00020*2\u0006\u00100\u001a\u000201H\u0000¢\u0006\u0002\b2R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR \u0010\n\u001a\b\u0018\u00010\u000bR\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0016X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020 X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00063"}, d2 = {"Lokhttp3/internal/cache/DiskLruCache$Entry;", "", "key", "", "(Lokhttp3/internal/cache/DiskLruCache;Ljava/lang/String;)V", "cleanFiles", "", "Ljava/io/File;", "getCleanFiles$okhttp", "()Ljava/util/List;", "currentEditor", "Lokhttp3/internal/cache/DiskLruCache$Editor;", "Lokhttp3/internal/cache/DiskLruCache;", "getCurrentEditor$okhttp", "()Lokhttp3/internal/cache/DiskLruCache$Editor;", "setCurrentEditor$okhttp", "(Lokhttp3/internal/cache/DiskLruCache$Editor;)V", "dirtyFiles", "getDirtyFiles$okhttp", "getKey$okhttp", "()Ljava/lang/String;", "lengths", "", "getLengths$okhttp", "()[J", "readable", "", "getReadable$okhttp", "()Z", "setReadable$okhttp", "(Z)V", "sequenceNumber", "", "getSequenceNumber$okhttp", "()J", "setSequenceNumber$okhttp", "(J)V", "invalidLengths", "Ljava/io/IOException;", "strings", "", "setLengths", "", "setLengths$okhttp", "snapshot", "Lokhttp3/internal/cache/DiskLruCache$Snapshot;", "snapshot$okhttp", "writeLengths", "writer", "Lokio/BufferedSink;", "writeLengths$okhttp", "okhttp"}, k = 1, mv = {1, 1, 15})
    public final class Entry {
        @NotNull
        private final List<File> cleanFiles = new ArrayList();
        @Nullable
        private Editor currentEditor;
        @NotNull
        private final List<File> dirtyFiles = new ArrayList();
        @NotNull
        private final String key;
        @NotNull
        private final long[] lengths;
        private boolean readable;
        private long sequenceNumber;
        final /* synthetic */ DiskLruCache this$0;

        public Entry(@NotNull DiskLruCache diskLruCache, String str) {
            Intrinsics.checkParameterIsNotNull(str, "key");
            this.this$0 = diskLruCache;
            this.key = str;
            this.lengths = new long[diskLruCache.getValueCount$okhttp()];
            str = new StringBuilder(this.key);
            str.append('.');
            int length = str.length();
            int valueCount$okhttp = diskLruCache.getValueCount$okhttp();
            for (int i = 0; i < valueCount$okhttp; i++) {
                str.append(i);
                this.cleanFiles.add(new File(diskLruCache.getDirectory(), str.toString()));
                str.append(DefaultDiskStorage$FileType.TEMP);
                this.dirtyFiles.add(new File(diskLruCache.getDirectory(), str.toString()));
                str.setLength(length);
            }
        }

        @NotNull
        public final String getKey$okhttp() {
            return this.key;
        }

        @NotNull
        public final long[] getLengths$okhttp() {
            return this.lengths;
        }

        @NotNull
        public final List<File> getCleanFiles$okhttp() {
            return this.cleanFiles;
        }

        @NotNull
        public final List<File> getDirtyFiles$okhttp() {
            return this.dirtyFiles;
        }

        public final boolean getReadable$okhttp() {
            return this.readable;
        }

        public final void setReadable$okhttp(boolean z) {
            this.readable = z;
        }

        @Nullable
        public final Editor getCurrentEditor$okhttp() {
            return this.currentEditor;
        }

        public final void setCurrentEditor$okhttp(@Nullable Editor editor) {
            this.currentEditor = editor;
        }

        public final long getSequenceNumber$okhttp() {
            return this.sequenceNumber;
        }

        public final void setSequenceNumber$okhttp(long j) {
            this.sequenceNumber = j;
        }

        public final void setLengths$okhttp(@org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r6) throws java.io.IOException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r5 = this;
            r0 = "strings";
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r6, r0);
            r0 = r6.size();
            r1 = r5.this$0;
            r1 = r1.getValueCount$okhttp();
            if (r0 != r1) goto L_0x002f;
        L_0x0011:
            r0 = 0;
            r1 = r6.size();	 Catch:{ NumberFormatException -> 0x002a }
        L_0x0016:
            if (r0 >= r1) goto L_0x0029;	 Catch:{ NumberFormatException -> 0x002a }
        L_0x0018:
            r2 = r5.lengths;	 Catch:{ NumberFormatException -> 0x002a }
            r3 = r6.get(r0);	 Catch:{ NumberFormatException -> 0x002a }
            r3 = (java.lang.String) r3;	 Catch:{ NumberFormatException -> 0x002a }
            r3 = java.lang.Long.parseLong(r3);	 Catch:{ NumberFormatException -> 0x002a }
            r2[r0] = r3;	 Catch:{ NumberFormatException -> 0x002a }
            r0 = r0 + 1;
            goto L_0x0016;
        L_0x0029:
            return;
        L_0x002a:
            r6 = r5.invalidLengths(r6);
            throw r6;
        L_0x002f:
            r6 = r5.invalidLengths(r6);
            goto L_0x0035;
        L_0x0034:
            throw r6;
        L_0x0035:
            goto L_0x0034;
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Entry.setLengths$okhttp(java.util.List):void");
        }

        public final void writeLengths$okhttp(@NotNull BufferedSink bufferedSink) throws IOException {
            Intrinsics.checkParameterIsNotNull(bufferedSink, "writer");
            for (long writeDecimalLong : this.lengths) {
                bufferedSink.writeByte(32).writeDecimalLong(writeDecimalLong);
            }
        }

        private final IOException invalidLengths(List<String> list) throws IOException {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unexpected journal line: ");
            stringBuilder.append(list);
            throw new IOException(stringBuilder.toString());
        }

        @org.jetbrains.annotations.Nullable
        public final okhttp3.internal.cache.DiskLruCache.Snapshot snapshot$okhttp() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r9 = this;
            r0 = r9.this$0;
            r0 = java.lang.Thread.holdsLock(r0);
            r1 = kotlin._Assertions.ENABLED;
            if (r1 == 0) goto L_0x0015;
        L_0x000a:
            if (r0 == 0) goto L_0x000d;
        L_0x000c:
            goto L_0x0015;
        L_0x000d:
            r0 = new java.lang.AssertionError;
            r1 = "Assertion failed";
            r0.<init>(r1);
            throw r0;
        L_0x0015:
            r0 = new java.util.ArrayList;
            r0.<init>();
            r1 = r9.lengths;
            r1 = r1.clone();
            r8 = r1;
            r8 = (long[]) r8;
            r1 = 0;
            r2 = r9.this$0;	 Catch:{ FileNotFoundException -> 0x0052 }
            r2 = r2.getValueCount$okhttp();	 Catch:{ FileNotFoundException -> 0x0052 }
        L_0x002a:
            if (r1 >= r2) goto L_0x0044;	 Catch:{ FileNotFoundException -> 0x0052 }
        L_0x002c:
            r3 = r9.this$0;	 Catch:{ FileNotFoundException -> 0x0052 }
            r3 = r3.getFileSystem$okhttp();	 Catch:{ FileNotFoundException -> 0x0052 }
            r4 = r9.cleanFiles;	 Catch:{ FileNotFoundException -> 0x0052 }
            r4 = r4.get(r1);	 Catch:{ FileNotFoundException -> 0x0052 }
            r4 = (java.io.File) r4;	 Catch:{ FileNotFoundException -> 0x0052 }
            r3 = r3.source(r4);	 Catch:{ FileNotFoundException -> 0x0052 }
            r0.add(r3);	 Catch:{ FileNotFoundException -> 0x0052 }
            r1 = r1 + 1;	 Catch:{ FileNotFoundException -> 0x0052 }
            goto L_0x002a;	 Catch:{ FileNotFoundException -> 0x0052 }
        L_0x0044:
            r1 = new okhttp3.internal.cache.DiskLruCache$Snapshot;	 Catch:{ FileNotFoundException -> 0x0052 }
            r3 = r9.this$0;	 Catch:{ FileNotFoundException -> 0x0052 }
            r4 = r9.key;	 Catch:{ FileNotFoundException -> 0x0052 }
            r5 = r9.sequenceNumber;	 Catch:{ FileNotFoundException -> 0x0052 }
            r2 = r1;	 Catch:{ FileNotFoundException -> 0x0052 }
            r7 = r0;	 Catch:{ FileNotFoundException -> 0x0052 }
            r2.<init>(r3, r4, r5, r7, r8);	 Catch:{ FileNotFoundException -> 0x0052 }
            return r1;
        L_0x0052:
            r0 = r0.iterator();
        L_0x0056:
            r1 = r0.hasNext();
            if (r1 == 0) goto L_0x0066;
        L_0x005c:
            r1 = r0.next();
            r1 = (okio.Source) r1;
            okhttp3.internal.Util.closeQuietly(r1);
            goto L_0x0056;
        L_0x0066:
            r0 = r9.this$0;	 Catch:{ IOException -> 0x006b }
            r0.removeEntry$okhttp(r9);	 Catch:{ IOException -> 0x006b }
        L_0x006b:
            r0 = 0;
            return r0;
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Entry.snapshot$okhttp():okhttp3.internal.cache.DiskLruCache$Snapshot");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0004\u0018\u00002\u00020\u0001B-\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016J\f\u0010\u000e\u001a\b\u0018\u00010\u000fR\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0002\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lokhttp3/internal/cache/DiskLruCache$Snapshot;", "Ljava/io/Closeable;", "key", "", "sequenceNumber", "", "sources", "", "Lokio/Source;", "lengths", "", "(Lokhttp3/internal/cache/DiskLruCache;Ljava/lang/String;JLjava/util/List;[J)V", "close", "", "edit", "Lokhttp3/internal/cache/DiskLruCache$Editor;", "Lokhttp3/internal/cache/DiskLruCache;", "getLength", "index", "", "getSource", "okhttp"}, k = 1, mv = {1, 1, 15})
    public final class Snapshot implements Closeable {
        private final String key;
        private final long[] lengths;
        private final long sequenceNumber;
        private final List<Source> sources;
        final /* synthetic */ DiskLruCache this$0;

        public Snapshot(@NotNull DiskLruCache diskLruCache, String str, @NotNull long j, @NotNull List<? extends Source> list, long[] jArr) {
            Intrinsics.checkParameterIsNotNull(str, "key");
            Intrinsics.checkParameterIsNotNull(list, "sources");
            Intrinsics.checkParameterIsNotNull(jArr, "lengths");
            this.this$0 = diskLruCache;
            this.key = str;
            this.sequenceNumber = j;
            this.sources = list;
            this.lengths = jArr;
        }

        @NotNull
        public final String key() {
            return this.key;
        }

        @Nullable
        public final Editor edit() throws IOException {
            return this.this$0.edit(this.key, this.sequenceNumber);
        }

        @NotNull
        public final Source getSource(int i) {
            return (Source) this.sources.get(i);
        }

        public final long getLength(int i) {
            return this.lengths[i];
        }

        public void close() {
            for (Closeable closeQuietly : this.sources) {
                Util.closeQuietly(closeQuietly);
            }
        }
    }

    @Nullable
    @JvmOverloads
    public final Editor edit(@NotNull String str) throws IOException {
        return edit$default(this, str, 0, 2, null);
    }

    public DiskLruCache(@NotNull FileSystem fileSystem, @NotNull File file, int i, int i2, long j, @NotNull Executor executor) {
        Intrinsics.checkParameterIsNotNull(fileSystem, "fileSystem");
        Intrinsics.checkParameterIsNotNull(file, "directory");
        Intrinsics.checkParameterIsNotNull(executor, "executor");
        this.fileSystem = fileSystem;
        this.directory = file;
        this.appVersion = i;
        this.valueCount = i2;
        this.executor = executor;
        this.maxSize = j;
    }

    @NotNull
    public final FileSystem getFileSystem$okhttp() {
        return this.fileSystem;
    }

    @NotNull
    public final File getDirectory() {
        return this.directory;
    }

    public final int getValueCount$okhttp() {
        return this.valueCount;
    }

    public final synchronized long getMaxSize() {
        return this.maxSize;
    }

    public final synchronized void setMaxSize(long j) {
        this.maxSize = j;
        if (this.initialized != null) {
            this.executor.execute(this.cleanupRunnable);
        }
    }

    @NotNull
    public final LinkedHashMap<String, Entry> getLruEntries$okhttp() {
        return this.lruEntries;
    }

    public final boolean getClosed$okhttp() {
        return this.closed;
    }

    public final void setClosed$okhttp(boolean z) {
        this.closed = z;
    }

    public final synchronized void initialize() throws IOException {
        boolean holdsLock = Thread.holdsLock(this);
        if (_Assertions.ENABLED) {
            if (!holdsLock) {
                throw new AssertionError("Assertion failed");
            }
        }
        if (!this.initialized) {
            if (this.fileSystem.exists(this.journalFileBackup)) {
                if (this.fileSystem.exists(this.journalFile)) {
                    this.fileSystem.delete(this.journalFileBackup);
                } else {
                    this.fileSystem.rename(this.journalFileBackup, this.journalFile);
                }
            }
            if (this.fileSystem.exists(this.journalFile)) {
                try {
                    readJournal();
                    processJournal();
                    this.initialized = true;
                    return;
                } catch (Throwable e) {
                    Platform platform = Platform.Companion.get();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("DiskLruCache ");
                    stringBuilder.append(this.directory);
                    stringBuilder.append(" is corrupt: ");
                    stringBuilder.append(e.getMessage());
                    stringBuilder.append(", removing");
                    platform.log(5, stringBuilder.toString(), e);
                    delete();
                } finally {
                    this.closed = false;
                }
            }
            rebuildJournal$okhttp();
            this.initialized = true;
        }
    }

    private final void readJournal() throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = ", ";
        r1 = r9.fileSystem;
        r2 = r9.journalFile;
        r1 = r1.source(r2);
        r1 = okio.Okio.buffer(r1);
        r2 = r1.readUtf8LineStrict();	 Catch:{ all -> 0x00b2 }
        r3 = r1.readUtf8LineStrict();	 Catch:{ all -> 0x00b2 }
        r4 = r1.readUtf8LineStrict();	 Catch:{ all -> 0x00b2 }
        r5 = r1.readUtf8LineStrict();	 Catch:{ all -> 0x00b2 }
        r6 = r1.readUtf8LineStrict();	 Catch:{ all -> 0x00b2 }
        r7 = MAGIC;	 Catch:{ all -> 0x00b2 }
        r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2);	 Catch:{ all -> 0x00b2 }
        r8 = 1;	 Catch:{ all -> 0x00b2 }
        r7 = r7 ^ r8;	 Catch:{ all -> 0x00b2 }
        if (r7 != 0) goto L_0x0084;	 Catch:{ all -> 0x00b2 }
    L_0x002c:
        r7 = VERSION_1;	 Catch:{ all -> 0x00b2 }
        r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r3);	 Catch:{ all -> 0x00b2 }
        r7 = r7 ^ r8;	 Catch:{ all -> 0x00b2 }
        if (r7 != 0) goto L_0x0084;	 Catch:{ all -> 0x00b2 }
    L_0x0035:
        r7 = r9.appVersion;	 Catch:{ all -> 0x00b2 }
        r7 = java.lang.String.valueOf(r7);	 Catch:{ all -> 0x00b2 }
        r4 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r4);	 Catch:{ all -> 0x00b2 }
        r4 = r4 ^ r8;	 Catch:{ all -> 0x00b2 }
        if (r4 != 0) goto L_0x0084;	 Catch:{ all -> 0x00b2 }
    L_0x0042:
        r4 = r9.valueCount;	 Catch:{ all -> 0x00b2 }
        r4 = java.lang.String.valueOf(r4);	 Catch:{ all -> 0x00b2 }
        r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5);	 Catch:{ all -> 0x00b2 }
        r4 = r4 ^ r8;	 Catch:{ all -> 0x00b2 }
        if (r4 != 0) goto L_0x0084;	 Catch:{ all -> 0x00b2 }
    L_0x004f:
        r4 = r6.length();	 Catch:{ all -> 0x00b2 }
        r7 = 0;
        if (r4 <= 0) goto L_0x0057;
    L_0x0056:
        goto L_0x0058;
    L_0x0057:
        r8 = 0;
    L_0x0058:
        if (r8 != 0) goto L_0x0084;
    L_0x005a:
        r0 = r1.readUtf8LineStrict();	 Catch:{ EOFException -> 0x0064 }
        r9.readJournalLine(r0);	 Catch:{ EOFException -> 0x0064 }
        r7 = r7 + 1;
        goto L_0x005a;
    L_0x0064:
        r0 = r9.lruEntries;	 Catch:{ all -> 0x00b2 }
        r0 = r0.size();	 Catch:{ all -> 0x00b2 }
        r7 = r7 - r0;	 Catch:{ all -> 0x00b2 }
        r9.redundantOpCount = r7;	 Catch:{ all -> 0x00b2 }
        r0 = r1.exhausted();	 Catch:{ all -> 0x00b2 }
        if (r0 != 0) goto L_0x0077;	 Catch:{ all -> 0x00b2 }
    L_0x0073:
        r9.rebuildJournal$okhttp();	 Catch:{ all -> 0x00b2 }
        goto L_0x007d;	 Catch:{ all -> 0x00b2 }
    L_0x0077:
        r0 = r9.newJournalWriter();	 Catch:{ all -> 0x00b2 }
        r9.journalWriter = r0;	 Catch:{ all -> 0x00b2 }
    L_0x007d:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00b2 }
        r0 = 0;
        kotlin.io.CloseableKt.closeFinally(r1, r0);
        return;
    L_0x0084:
        r4 = new java.io.IOException;	 Catch:{ all -> 0x00b2 }
        r7 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00b2 }
        r7.<init>();	 Catch:{ all -> 0x00b2 }
        r8 = "unexpected journal header: [";	 Catch:{ all -> 0x00b2 }
        r7.append(r8);	 Catch:{ all -> 0x00b2 }
        r7.append(r2);	 Catch:{ all -> 0x00b2 }
        r7.append(r0);	 Catch:{ all -> 0x00b2 }
        r7.append(r3);	 Catch:{ all -> 0x00b2 }
        r7.append(r0);	 Catch:{ all -> 0x00b2 }
        r7.append(r5);	 Catch:{ all -> 0x00b2 }
        r7.append(r0);	 Catch:{ all -> 0x00b2 }
        r7.append(r6);	 Catch:{ all -> 0x00b2 }
        r0 = 93;	 Catch:{ all -> 0x00b2 }
        r7.append(r0);	 Catch:{ all -> 0x00b2 }
        r0 = r7.toString();	 Catch:{ all -> 0x00b2 }
        r4.<init>(r0);	 Catch:{ all -> 0x00b2 }
        throw r4;	 Catch:{ all -> 0x00b2 }
    L_0x00b2:
        r0 = move-exception;
        throw r0;	 Catch:{ all -> 0x00b4 }
    L_0x00b4:
        r2 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r1, r0);
        goto L_0x00ba;
    L_0x00b9:
        throw r2;
    L_0x00ba:
        goto L_0x00b9;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.readJournal():void");
    }

    private final BufferedSink newJournalWriter() throws FileNotFoundException {
        return Okio.buffer(new FaultHidingSink(this.fileSystem.appendingSink(this.journalFile), new DiskLruCache$newJournalWriter$faultHidingSink$1(this)));
    }

    private final void readJournalLine(String str) throws IOException {
        DiskLruCache diskLruCache = this;
        String str2 = str;
        int indexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, ' ', 0, false, 6, null);
        String str3 = "unexpected journal line: ";
        if (indexOf$default != -1) {
            String substring;
            int i = indexOf$default + 1;
            int indexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str, ' ', i, false, 4, null);
            String str4 = "(this as java.lang.String).substring(startIndex)";
            String str5 = "null cannot be cast to non-null type java.lang.String";
            if (indexOf$default2 == -1) {
                if (str2 != null) {
                    substring = str2.substring(i);
                    Intrinsics.checkExpressionValueIsNotNull(substring, str4);
                    if (indexOf$default == REMOVE.length() && StringsKt__StringsJVMKt.startsWith$default(str2, REMOVE, false, 2, null)) {
                        diskLruCache.lruEntries.remove(substring);
                        return;
                    }
                }
                throw new TypeCastException(str5);
            } else if (str2 != null) {
                substring = str2.substring(i, indexOf$default2);
                Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            } else {
                throw new TypeCastException(str5);
            }
            Entry entry = (Entry) diskLruCache.lruEntries.get(substring);
            if (entry == null) {
                entry = new Entry(diskLruCache, substring);
                diskLruCache.lruEntries.put(substring, entry);
            }
            if (indexOf$default2 != -1 && indexOf$default == CLEAN.length() && StringsKt__StringsJVMKt.startsWith$default(str2, CLEAN, false, 2, null)) {
                indexOf$default2++;
                if (str2 != null) {
                    CharSequence substring2 = str2.substring(indexOf$default2);
                    Intrinsics.checkExpressionValueIsNotNull(substring2, str4);
                    List split$default = StringsKt__StringsKt.split$default(substring2, new char[]{' '}, false, 0, 6, null);
                    entry.setReadable$okhttp(true);
                    entry.setCurrentEditor$okhttp(null);
                    entry.setLengths$okhttp(split$default);
                } else {
                    throw new TypeCastException(str5);
                }
            } else if (indexOf$default2 == -1 && indexOf$default == DIRTY.length() && StringsKt__StringsJVMKt.startsWith$default(str2, DIRTY, false, 2, null)) {
                entry.setCurrentEditor$okhttp(new Editor(diskLruCache, entry));
            } else if (!(indexOf$default2 == -1 && indexOf$default == READ.length() && StringsKt__StringsJVMKt.startsWith$default(str2, READ, false, 2, null))) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str3);
                stringBuilder.append(str2);
                throw new IOException(stringBuilder.toString());
            }
            return;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str3);
        stringBuilder.append(str2);
        throw new IOException(stringBuilder.toString());
    }

    private final void processJournal() throws IOException {
        this.fileSystem.delete(this.journalFileTmp);
        Iterator it = this.lruEntries.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkExpressionValueIsNotNull(next, "i.next()");
            Entry entry = (Entry) next;
            int i = 0;
            int i2;
            if (entry.getCurrentEditor$okhttp() == null) {
                i2 = this.valueCount;
                while (i < i2) {
                    this.size += entry.getLengths$okhttp()[i];
                    i++;
                }
            } else {
                entry.setCurrentEditor$okhttp(null);
                i2 = this.valueCount;
                while (i < i2) {
                    this.fileSystem.delete((File) entry.getCleanFiles$okhttp().get(i));
                    this.fileSystem.delete((File) entry.getDirtyFiles$okhttp().get(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void rebuildJournal$okhttp() throws java.io.IOException {
        /*
        r7 = this;
        monitor-enter(r7);
        r0 = r7.journalWriter;	 Catch:{ all -> 0x00c5 }
        if (r0 == 0) goto L_0x0008;
    L_0x0005:
        r0.close();	 Catch:{ all -> 0x00c5 }
    L_0x0008:
        r0 = r7.fileSystem;	 Catch:{ all -> 0x00c5 }
        r1 = r7.journalFileTmp;	 Catch:{ all -> 0x00c5 }
        r0 = r0.sink(r1);	 Catch:{ all -> 0x00c5 }
        r0 = okio.Okio.buffer(r0);	 Catch:{ all -> 0x00c5 }
        r1 = 0;
        r2 = MAGIC;	 Catch:{ all -> 0x00be }
        r2 = r0.writeUtf8(r2);	 Catch:{ all -> 0x00be }
        r3 = 10;
        r2.writeByte(r3);	 Catch:{ all -> 0x00be }
        r2 = VERSION_1;	 Catch:{ all -> 0x00be }
        r2 = r0.writeUtf8(r2);	 Catch:{ all -> 0x00be }
        r2.writeByte(r3);	 Catch:{ all -> 0x00be }
        r2 = r7.appVersion;	 Catch:{ all -> 0x00be }
        r4 = (long) r2;	 Catch:{ all -> 0x00be }
        r2 = r0.writeDecimalLong(r4);	 Catch:{ all -> 0x00be }
        r2.writeByte(r3);	 Catch:{ all -> 0x00be }
        r2 = r7.valueCount;	 Catch:{ all -> 0x00be }
        r4 = (long) r2;	 Catch:{ all -> 0x00be }
        r2 = r0.writeDecimalLong(r4);	 Catch:{ all -> 0x00be }
        r2.writeByte(r3);	 Catch:{ all -> 0x00be }
        r0.writeByte(r3);	 Catch:{ all -> 0x00be }
        r2 = r7.lruEntries;	 Catch:{ all -> 0x00be }
        r2 = r2.values();	 Catch:{ all -> 0x00be }
        r2 = r2.iterator();	 Catch:{ all -> 0x00be }
    L_0x004a:
        r4 = r2.hasNext();	 Catch:{ all -> 0x00be }
        if (r4 == 0) goto L_0x0089;
    L_0x0050:
        r4 = r2.next();	 Catch:{ all -> 0x00be }
        r4 = (okhttp3.internal.cache.DiskLruCache.Entry) r4;	 Catch:{ all -> 0x00be }
        r5 = r4.getCurrentEditor$okhttp();	 Catch:{ all -> 0x00be }
        r6 = 32;
        if (r5 == 0) goto L_0x0072;
    L_0x005e:
        r5 = DIRTY;	 Catch:{ all -> 0x00be }
        r5 = r0.writeUtf8(r5);	 Catch:{ all -> 0x00be }
        r5.writeByte(r6);	 Catch:{ all -> 0x00be }
        r4 = r4.getKey$okhttp();	 Catch:{ all -> 0x00be }
        r0.writeUtf8(r4);	 Catch:{ all -> 0x00be }
        r0.writeByte(r3);	 Catch:{ all -> 0x00be }
        goto L_0x004a;
    L_0x0072:
        r5 = CLEAN;	 Catch:{ all -> 0x00be }
        r5 = r0.writeUtf8(r5);	 Catch:{ all -> 0x00be }
        r5.writeByte(r6);	 Catch:{ all -> 0x00be }
        r5 = r4.getKey$okhttp();	 Catch:{ all -> 0x00be }
        r0.writeUtf8(r5);	 Catch:{ all -> 0x00be }
        r4.writeLengths$okhttp(r0);	 Catch:{ all -> 0x00be }
        r0.writeByte(r3);	 Catch:{ all -> 0x00be }
        goto L_0x004a;
    L_0x0089:
        r2 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00be }
        kotlin.io.CloseableKt.closeFinally(r0, r1);	 Catch:{ all -> 0x00c5 }
        r0 = r7.fileSystem;	 Catch:{ all -> 0x00c5 }
        r1 = r7.journalFile;	 Catch:{ all -> 0x00c5 }
        r0 = r0.exists(r1);	 Catch:{ all -> 0x00c5 }
        if (r0 == 0) goto L_0x00a1;
    L_0x0098:
        r0 = r7.fileSystem;	 Catch:{ all -> 0x00c5 }
        r1 = r7.journalFile;	 Catch:{ all -> 0x00c5 }
        r2 = r7.journalFileBackup;	 Catch:{ all -> 0x00c5 }
        r0.rename(r1, r2);	 Catch:{ all -> 0x00c5 }
    L_0x00a1:
        r0 = r7.fileSystem;	 Catch:{ all -> 0x00c5 }
        r1 = r7.journalFileTmp;	 Catch:{ all -> 0x00c5 }
        r2 = r7.journalFile;	 Catch:{ all -> 0x00c5 }
        r0.rename(r1, r2);	 Catch:{ all -> 0x00c5 }
        r0 = r7.fileSystem;	 Catch:{ all -> 0x00c5 }
        r1 = r7.journalFileBackup;	 Catch:{ all -> 0x00c5 }
        r0.delete(r1);	 Catch:{ all -> 0x00c5 }
        r0 = r7.newJournalWriter();	 Catch:{ all -> 0x00c5 }
        r7.journalWriter = r0;	 Catch:{ all -> 0x00c5 }
        r0 = 0;
        r7.hasJournalErrors = r0;	 Catch:{ all -> 0x00c5 }
        r7.mostRecentRebuildFailed = r0;	 Catch:{ all -> 0x00c5 }
        monitor-exit(r7);
        return;
    L_0x00be:
        r1 = move-exception;
        throw r1;	 Catch:{ all -> 0x00c0 }
    L_0x00c0:
        r2 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r0, r1);	 Catch:{ all -> 0x00c5 }
        throw r2;	 Catch:{ all -> 0x00c5 }
    L_0x00c5:
        r0 = move-exception;
        monitor-exit(r7);
        goto L_0x00c9;
    L_0x00c8:
        throw r0;
    L_0x00c9:
        goto L_0x00c8;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.rebuildJournal$okhttp():void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.Nullable
    public final synchronized okhttp3.internal.cache.DiskLruCache.Snapshot get(@org.jetbrains.annotations.NotNull java.lang.String r4) throws java.io.IOException {
        /*
        r3 = this;
        monitor-enter(r3);
        r0 = "key";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r4, r0);	 Catch:{ all -> 0x0062 }
        r3.initialize();	 Catch:{ all -> 0x0062 }
        r3.checkNotClosed();	 Catch:{ all -> 0x0062 }
        r3.validateKey(r4);	 Catch:{ all -> 0x0062 }
        r0 = r3.lruEntries;	 Catch:{ all -> 0x0062 }
        r0 = r0.get(r4);	 Catch:{ all -> 0x0062 }
        r0 = (okhttp3.internal.cache.DiskLruCache.Entry) r0;	 Catch:{ all -> 0x0062 }
        r1 = 0;
        if (r0 == 0) goto L_0x0060;
    L_0x001a:
        r2 = "lruEntries[key] ?: return null";
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r2);	 Catch:{ all -> 0x0062 }
        r2 = r0.getReadable$okhttp();	 Catch:{ all -> 0x0062 }
        if (r2 != 0) goto L_0x0027;
    L_0x0025:
        monitor-exit(r3);
        return r1;
    L_0x0027:
        r0 = r0.snapshot$okhttp();	 Catch:{ all -> 0x0062 }
        if (r0 == 0) goto L_0x005e;
    L_0x002d:
        r1 = r3.redundantOpCount;	 Catch:{ all -> 0x0062 }
        r1 = r1 + 1;
        r3.redundantOpCount = r1;	 Catch:{ all -> 0x0062 }
        r1 = r3.journalWriter;	 Catch:{ all -> 0x0062 }
        if (r1 != 0) goto L_0x003a;
    L_0x0037:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x0062 }
    L_0x003a:
        r2 = READ;	 Catch:{ all -> 0x0062 }
        r1 = r1.writeUtf8(r2);	 Catch:{ all -> 0x0062 }
        r2 = 32;
        r1 = r1.writeByte(r2);	 Catch:{ all -> 0x0062 }
        r4 = r1.writeUtf8(r4);	 Catch:{ all -> 0x0062 }
        r1 = 10;
        r4.writeByte(r1);	 Catch:{ all -> 0x0062 }
        r4 = r3.journalRebuildRequired();	 Catch:{ all -> 0x0062 }
        if (r4 == 0) goto L_0x005c;
    L_0x0055:
        r4 = r3.executor;	 Catch:{ all -> 0x0062 }
        r1 = r3.cleanupRunnable;	 Catch:{ all -> 0x0062 }
        r4.execute(r1);	 Catch:{ all -> 0x0062 }
    L_0x005c:
        monitor-exit(r3);
        return r0;
    L_0x005e:
        monitor-exit(r3);
        return r1;
    L_0x0060:
        monitor-exit(r3);
        return r1;
    L_0x0062:
        r4 = move-exception;
        monitor-exit(r3);
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.get(java.lang.String):okhttp3.internal.cache.DiskLruCache$Snapshot");
    }

    public static /* synthetic */ Editor edit$default(DiskLruCache diskLruCache, String str, long j, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            j = ANY_SEQUENCE_NUMBER;
        }
        return diskLruCache.edit(str, j);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.Nullable
    @kotlin.jvm.JvmOverloads
    public final synchronized okhttp3.internal.cache.DiskLruCache.Editor edit(@org.jetbrains.annotations.NotNull java.lang.String r6, long r7) throws java.io.IOException {
        /*
        r5 = this;
        monitor-enter(r5);
        r0 = "key";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r6, r0);	 Catch:{ all -> 0x0083 }
        r5.initialize();	 Catch:{ all -> 0x0083 }
        r5.checkNotClosed();	 Catch:{ all -> 0x0083 }
        r5.validateKey(r6);	 Catch:{ all -> 0x0083 }
        r0 = r5.lruEntries;	 Catch:{ all -> 0x0083 }
        r0 = r0.get(r6);	 Catch:{ all -> 0x0083 }
        r0 = (okhttp3.internal.cache.DiskLruCache.Entry) r0;	 Catch:{ all -> 0x0083 }
        r1 = ANY_SEQUENCE_NUMBER;	 Catch:{ all -> 0x0083 }
        r3 = 0;
        r4 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1));
        if (r4 == 0) goto L_0x002a;
    L_0x001e:
        if (r0 == 0) goto L_0x0028;
    L_0x0020:
        r1 = r0.getSequenceNumber$okhttp();	 Catch:{ all -> 0x0083 }
        r4 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1));
        if (r4 == 0) goto L_0x002a;
    L_0x0028:
        monitor-exit(r5);
        return r3;
    L_0x002a:
        if (r0 == 0) goto L_0x0031;
    L_0x002c:
        r7 = r0.getCurrentEditor$okhttp();	 Catch:{ all -> 0x0083 }
        goto L_0x0032;
    L_0x0031:
        r7 = r3;
    L_0x0032:
        if (r7 == 0) goto L_0x0036;
    L_0x0034:
        monitor-exit(r5);
        return r3;
    L_0x0036:
        r7 = r5.mostRecentTrimFailed;	 Catch:{ all -> 0x0083 }
        if (r7 != 0) goto L_0x007a;
    L_0x003a:
        r7 = r5.mostRecentRebuildFailed;	 Catch:{ all -> 0x0083 }
        if (r7 == 0) goto L_0x003f;
    L_0x003e:
        goto L_0x007a;
    L_0x003f:
        r7 = r5.journalWriter;	 Catch:{ all -> 0x0083 }
        if (r7 != 0) goto L_0x0046;
    L_0x0043:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x0083 }
    L_0x0046:
        r8 = DIRTY;	 Catch:{ all -> 0x0083 }
        r8 = r7.writeUtf8(r8);	 Catch:{ all -> 0x0083 }
        r1 = 32;
        r8 = r8.writeByte(r1);	 Catch:{ all -> 0x0083 }
        r8 = r8.writeUtf8(r6);	 Catch:{ all -> 0x0083 }
        r1 = 10;
        r8.writeByte(r1);	 Catch:{ all -> 0x0083 }
        r7.flush();	 Catch:{ all -> 0x0083 }
        r7 = r5.hasJournalErrors;	 Catch:{ all -> 0x0083 }
        if (r7 == 0) goto L_0x0064;
    L_0x0062:
        monitor-exit(r5);
        return r3;
    L_0x0064:
        if (r0 != 0) goto L_0x0070;
    L_0x0066:
        r0 = new okhttp3.internal.cache.DiskLruCache$Entry;	 Catch:{ all -> 0x0083 }
        r0.<init>(r5, r6);	 Catch:{ all -> 0x0083 }
        r7 = r5.lruEntries;	 Catch:{ all -> 0x0083 }
        r7.put(r6, r0);	 Catch:{ all -> 0x0083 }
    L_0x0070:
        r6 = new okhttp3.internal.cache.DiskLruCache$Editor;	 Catch:{ all -> 0x0083 }
        r6.<init>(r5, r0);	 Catch:{ all -> 0x0083 }
        r0.setCurrentEditor$okhttp(r6);	 Catch:{ all -> 0x0083 }
        monitor-exit(r5);
        return r6;
    L_0x007a:
        r6 = r5.executor;	 Catch:{ all -> 0x0083 }
        r7 = r5.cleanupRunnable;	 Catch:{ all -> 0x0083 }
        r6.execute(r7);	 Catch:{ all -> 0x0083 }
        monitor-exit(r5);
        return r3;
    L_0x0083:
        r6 = move-exception;
        monitor-exit(r5);
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.edit(java.lang.String, long):okhttp3.internal.cache.DiskLruCache$Editor");
    }

    public final synchronized long size() throws IOException {
        initialize();
        return this.size;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void completeEdit$okhttp(@org.jetbrains.annotations.NotNull okhttp3.internal.cache.DiskLruCache.Editor r9, boolean r10) throws java.io.IOException {
        /*
        r8 = this;
        monitor-enter(r8);
        r0 = "editor";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r9, r0);	 Catch:{ all -> 0x0131 }
        r0 = r9.getEntry$okhttp();	 Catch:{ all -> 0x0131 }
        r1 = r0.getCurrentEditor$okhttp();	 Catch:{ all -> 0x0131 }
        r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r9);	 Catch:{ all -> 0x0131 }
        if (r1 == 0) goto L_0x0125;
    L_0x0014:
        r1 = 0;
        if (r10 == 0) goto L_0x0063;
    L_0x0017:
        r2 = r0.getReadable$okhttp();	 Catch:{ all -> 0x0131 }
        if (r2 != 0) goto L_0x0063;
    L_0x001d:
        r2 = r8.valueCount;	 Catch:{ all -> 0x0131 }
        r3 = 0;
    L_0x0020:
        if (r3 >= r2) goto L_0x0063;
    L_0x0022:
        r4 = r9.getWritten$okhttp();	 Catch:{ all -> 0x0131 }
        if (r4 != 0) goto L_0x002b;
    L_0x0028:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x0131 }
    L_0x002b:
        r4 = r4[r3];	 Catch:{ all -> 0x0131 }
        if (r4 == 0) goto L_0x0049;
    L_0x002f:
        r4 = r8.fileSystem;	 Catch:{ all -> 0x0131 }
        r5 = r0.getDirtyFiles$okhttp();	 Catch:{ all -> 0x0131 }
        r5 = r5.get(r3);	 Catch:{ all -> 0x0131 }
        r5 = (java.io.File) r5;	 Catch:{ all -> 0x0131 }
        r4 = r4.exists(r5);	 Catch:{ all -> 0x0131 }
        if (r4 != 0) goto L_0x0046;
    L_0x0041:
        r9.abort();	 Catch:{ all -> 0x0131 }
        monitor-exit(r8);
        return;
    L_0x0046:
        r3 = r3 + 1;
        goto L_0x0020;
    L_0x0049:
        r9.abort();	 Catch:{ all -> 0x0131 }
        r9 = new java.lang.IllegalStateException;	 Catch:{ all -> 0x0131 }
        r10 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0131 }
        r10.<init>();	 Catch:{ all -> 0x0131 }
        r0 = "Newly created entry didn't create value for index ";
        r10.append(r0);	 Catch:{ all -> 0x0131 }
        r10.append(r3);	 Catch:{ all -> 0x0131 }
        r10 = r10.toString();	 Catch:{ all -> 0x0131 }
        r9.<init>(r10);	 Catch:{ all -> 0x0131 }
        throw r9;	 Catch:{ all -> 0x0131 }
    L_0x0063:
        r9 = r8.valueCount;	 Catch:{ all -> 0x0131 }
    L_0x0065:
        if (r1 >= r9) goto L_0x00ab;
    L_0x0067:
        r2 = r0.getDirtyFiles$okhttp();	 Catch:{ all -> 0x0131 }
        r2 = r2.get(r1);	 Catch:{ all -> 0x0131 }
        r2 = (java.io.File) r2;	 Catch:{ all -> 0x0131 }
        if (r10 == 0) goto L_0x00a3;
    L_0x0073:
        r3 = r8.fileSystem;	 Catch:{ all -> 0x0131 }
        r3 = r3.exists(r2);	 Catch:{ all -> 0x0131 }
        if (r3 == 0) goto L_0x00a8;
    L_0x007b:
        r3 = r0.getCleanFiles$okhttp();	 Catch:{ all -> 0x0131 }
        r3 = r3.get(r1);	 Catch:{ all -> 0x0131 }
        r3 = (java.io.File) r3;	 Catch:{ all -> 0x0131 }
        r4 = r8.fileSystem;	 Catch:{ all -> 0x0131 }
        r4.rename(r2, r3);	 Catch:{ all -> 0x0131 }
        r2 = r0.getLengths$okhttp();	 Catch:{ all -> 0x0131 }
        r4 = r2[r1];	 Catch:{ all -> 0x0131 }
        r2 = r8.fileSystem;	 Catch:{ all -> 0x0131 }
        r2 = r2.size(r3);	 Catch:{ all -> 0x0131 }
        r6 = r0.getLengths$okhttp();	 Catch:{ all -> 0x0131 }
        r6[r1] = r2;	 Catch:{ all -> 0x0131 }
        r6 = r8.size;	 Catch:{ all -> 0x0131 }
        r6 = r6 - r4;
        r6 = r6 + r2;
        r8.size = r6;	 Catch:{ all -> 0x0131 }
        goto L_0x00a8;
    L_0x00a3:
        r3 = r8.fileSystem;	 Catch:{ all -> 0x0131 }
        r3.delete(r2);	 Catch:{ all -> 0x0131 }
    L_0x00a8:
        r1 = r1 + 1;
        goto L_0x0065;
    L_0x00ab:
        r9 = r8.redundantOpCount;	 Catch:{ all -> 0x0131 }
        r1 = 1;
        r9 = r9 + r1;
        r8.redundantOpCount = r9;	 Catch:{ all -> 0x0131 }
        r9 = 0;
        r0.setCurrentEditor$okhttp(r9);	 Catch:{ all -> 0x0131 }
        r9 = r8.journalWriter;	 Catch:{ all -> 0x0131 }
        if (r9 != 0) goto L_0x00bc;
    L_0x00b9:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x0131 }
    L_0x00bc:
        r2 = r0.getReadable$okhttp();	 Catch:{ all -> 0x0131 }
        r3 = 10;
        r4 = 32;
        if (r2 != 0) goto L_0x00e6;
    L_0x00c6:
        if (r10 == 0) goto L_0x00c9;
    L_0x00c8:
        goto L_0x00e6;
    L_0x00c9:
        r10 = r8.lruEntries;	 Catch:{ all -> 0x0131 }
        r1 = r0.getKey$okhttp();	 Catch:{ all -> 0x0131 }
        r10.remove(r1);	 Catch:{ all -> 0x0131 }
        r10 = REMOVE;	 Catch:{ all -> 0x0131 }
        r10 = r9.writeUtf8(r10);	 Catch:{ all -> 0x0131 }
        r10.writeByte(r4);	 Catch:{ all -> 0x0131 }
        r10 = r0.getKey$okhttp();	 Catch:{ all -> 0x0131 }
        r9.writeUtf8(r10);	 Catch:{ all -> 0x0131 }
        r9.writeByte(r3);	 Catch:{ all -> 0x0131 }
        goto L_0x010b;
    L_0x00e6:
        r0.setReadable$okhttp(r1);	 Catch:{ all -> 0x0131 }
        r1 = CLEAN;	 Catch:{ all -> 0x0131 }
        r1 = r9.writeUtf8(r1);	 Catch:{ all -> 0x0131 }
        r1.writeByte(r4);	 Catch:{ all -> 0x0131 }
        r1 = r0.getKey$okhttp();	 Catch:{ all -> 0x0131 }
        r9.writeUtf8(r1);	 Catch:{ all -> 0x0131 }
        r0.writeLengths$okhttp(r9);	 Catch:{ all -> 0x0131 }
        r9.writeByte(r3);	 Catch:{ all -> 0x0131 }
        if (r10 == 0) goto L_0x010b;
    L_0x0101:
        r1 = r8.nextSequenceNumber;	 Catch:{ all -> 0x0131 }
        r3 = 1;
        r3 = r3 + r1;
        r8.nextSequenceNumber = r3;	 Catch:{ all -> 0x0131 }
        r0.setSequenceNumber$okhttp(r1);	 Catch:{ all -> 0x0131 }
    L_0x010b:
        r9.flush();	 Catch:{ all -> 0x0131 }
        r9 = r8.size;	 Catch:{ all -> 0x0131 }
        r0 = r8.maxSize;	 Catch:{ all -> 0x0131 }
        r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1));
        if (r2 > 0) goto L_0x011c;
    L_0x0116:
        r9 = r8.journalRebuildRequired();	 Catch:{ all -> 0x0131 }
        if (r9 == 0) goto L_0x0123;
    L_0x011c:
        r9 = r8.executor;	 Catch:{ all -> 0x0131 }
        r10 = r8.cleanupRunnable;	 Catch:{ all -> 0x0131 }
        r9.execute(r10);	 Catch:{ all -> 0x0131 }
    L_0x0123:
        monitor-exit(r8);
        return;
    L_0x0125:
        r9 = "Check failed.";
        r10 = new java.lang.IllegalStateException;	 Catch:{ all -> 0x0131 }
        r9 = r9.toString();	 Catch:{ all -> 0x0131 }
        r10.<init>(r9);	 Catch:{ all -> 0x0131 }
        throw r10;	 Catch:{ all -> 0x0131 }
    L_0x0131:
        r9 = move-exception;
        monitor-exit(r8);
        goto L_0x0135;
    L_0x0134:
        throw r9;
    L_0x0135:
        goto L_0x0134;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.completeEdit$okhttp(okhttp3.internal.cache.DiskLruCache$Editor, boolean):void");
    }

    private final boolean journalRebuildRequired() {
        int i = this.redundantOpCount;
        return i >= 2000 && i >= this.lruEntries.size();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean remove(@org.jetbrains.annotations.NotNull java.lang.String r7) throws java.io.IOException {
        /*
        r6 = this;
        monitor-enter(r6);
        r0 = "key";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r7, r0);	 Catch:{ all -> 0x0033 }
        r6.initialize();	 Catch:{ all -> 0x0033 }
        r6.checkNotClosed();	 Catch:{ all -> 0x0033 }
        r6.validateKey(r7);	 Catch:{ all -> 0x0033 }
        r0 = r6.lruEntries;	 Catch:{ all -> 0x0033 }
        r7 = r0.get(r7);	 Catch:{ all -> 0x0033 }
        r7 = (okhttp3.internal.cache.DiskLruCache.Entry) r7;	 Catch:{ all -> 0x0033 }
        r0 = 0;
        if (r7 == 0) goto L_0x0031;
    L_0x001a:
        r1 = "lruEntries[key] ?: return false";
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r7, r1);	 Catch:{ all -> 0x0033 }
        r7 = r6.removeEntry$okhttp(r7);	 Catch:{ all -> 0x0033 }
        if (r7 == 0) goto L_0x002f;
    L_0x0025:
        r1 = r6.size;	 Catch:{ all -> 0x0033 }
        r3 = r6.maxSize;	 Catch:{ all -> 0x0033 }
        r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));
        if (r5 > 0) goto L_0x002f;
    L_0x002d:
        r6.mostRecentTrimFailed = r0;	 Catch:{ all -> 0x0033 }
    L_0x002f:
        monitor-exit(r6);
        return r7;
    L_0x0031:
        monitor-exit(r6);
        return r0;
    L_0x0033:
        r7 = move-exception;
        monitor-exit(r6);
        throw r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.remove(java.lang.String):boolean");
    }

    public final boolean removeEntry$okhttp(@NotNull Entry entry) throws IOException {
        Intrinsics.checkParameterIsNotNull(entry, ConnectSocketParams.MESSAGE_ENTER_TYPE);
        Editor currentEditor$okhttp = entry.getCurrentEditor$okhttp();
        if (currentEditor$okhttp != null) {
            currentEditor$okhttp.detach$okhttp();
        }
        int i = this.valueCount;
        for (int i2 = 0; i2 < i; i2++) {
            this.fileSystem.delete((File) entry.getCleanFiles$okhttp().get(i2));
            this.size -= entry.getLengths$okhttp()[i2];
            entry.getLengths$okhttp()[i2] = 0;
        }
        this.redundantOpCount++;
        BufferedSink bufferedSink = this.journalWriter;
        if (bufferedSink == null) {
            Intrinsics.throwNpe();
        }
        bufferedSink.writeUtf8(REMOVE).writeByte(32).writeUtf8(entry.getKey$okhttp()).writeByte(10);
        this.lruEntries.remove(entry.getKey$okhttp());
        if (journalRebuildRequired() != null) {
            this.executor.execute(this.cleanupRunnable);
        }
        return true;
    }

    private final synchronized void checkNotClosed() {
        if ((this.closed ^ 1) == 0) {
            throw new IllegalStateException("cache is closed".toString());
        }
    }

    public synchronized void flush() throws IOException {
        if (this.initialized) {
            checkNotClosed();
            trimToSize();
            BufferedSink bufferedSink = this.journalWriter;
            if (bufferedSink == null) {
                Intrinsics.throwNpe();
            }
            bufferedSink.flush();
        }
    }

    public final synchronized boolean isClosed() {
        return this.closed;
    }

    public synchronized void close() throws IOException {
        if (this.initialized) {
            if (!this.closed) {
                Collection values = this.lruEntries.values();
                Intrinsics.checkExpressionValueIsNotNull(values, "lruEntries.values");
                int i = 0;
                Object[] toArray = values.toArray(new Entry[0]);
                if (toArray != null) {
                    Entry[] entryArr = (Entry[]) toArray;
                    int length = entryArr.length;
                    while (i < length) {
                        Entry entry = entryArr[i];
                        if (entry.getCurrentEditor$okhttp() != null) {
                            Editor currentEditor$okhttp = entry.getCurrentEditor$okhttp();
                            if (currentEditor$okhttp == null) {
                                Intrinsics.throwNpe();
                            }
                            currentEditor$okhttp.abort();
                        }
                        i++;
                    }
                    trimToSize();
                    Sink sink = this.journalWriter;
                    if (sink == null) {
                        Intrinsics.throwNpe();
                    }
                    sink.close();
                    this.journalWriter = null;
                    this.closed = true;
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
        }
        this.closed = true;
    }

    public final void trimToSize() throws IOException {
        while (this.size > this.maxSize) {
            Object next = this.lruEntries.values().iterator().next();
            Intrinsics.checkExpressionValueIsNotNull(next, "lruEntries.values.iterator().next()");
            removeEntry$okhttp((Entry) next);
        }
        this.mostRecentTrimFailed = false;
    }

    public final void delete() throws IOException {
        close();
        this.fileSystem.deleteContents(this.directory);
    }

    public final synchronized void evictAll() throws IOException {
        initialize();
        Collection values = this.lruEntries.values();
        Intrinsics.checkExpressionValueIsNotNull(values, "lruEntries.values");
        Object[] toArray = values.toArray(new Entry[0]);
        if (toArray != null) {
            for (Entry entry : (Entry[]) toArray) {
                Intrinsics.checkExpressionValueIsNotNull(entry, ConnectSocketParams.MESSAGE_ENTER_TYPE);
                removeEntry$okhttp(entry);
            }
            this.mostRecentTrimFailed = false;
        } else {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
    }

    private final void validateKey(String str) {
        if (!LEGAL_KEY_PATTERN.matches(str)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("keys must match regex [a-z0-9_-]{1,120}: \"");
            stringBuilder.append(str);
            stringBuilder.append(Typography.quote);
            throw new IllegalArgumentException(stringBuilder.toString().toString());
        }
    }

    @NotNull
    public final synchronized Iterator<Snapshot> snapshots() throws IOException {
        initialize();
        return new DiskLruCache$snapshots$1(this);
    }
}
