package com.liulishuo.okdownload;

import android.net.Uri;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.core.IdentifiedTask;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.download.DownloadStrategy.FilenameHolder;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class DownloadTask extends IdentifiedTask implements Comparable<DownloadTask> {
    private final boolean autoCallbackToUIThread;
    @Nullable
    private final Integer connectionCount;
    @NonNull
    private final File directoryFile;
    private final boolean filenameFromResponse;
    @NonNull
    private final FilenameHolder filenameHolder;
    private final int flushBufferSize;
    private final Map<String, List<String>> headerMapFields;
    private final int id;
    @Nullable
    private BreakpointInfo info;
    @Nullable
    private final Boolean isPreAllocateLength;
    private volatile SparseArray<Object> keyTagMap;
    private final AtomicLong lastCallbackProcessTimestamp = new AtomicLong();
    private volatile DownloadListener listener;
    private final int minIntervalMillisCallbackProcess;
    private final boolean passIfAlreadyCompleted;
    private final int priority;
    @NonNull
    private final File providedPathFile;
    private final int readBufferSize;
    @Nullable
    private String redirectLocation;
    private final int syncBufferIntervalMills;
    private final int syncBufferSize;
    private Object tag;
    @Nullable
    private File targetFile;
    private final Uri uri;
    @NonNull
    private String url;
    private boolean wifiRequired;

    public static class MockTaskForCompare extends IdentifiedTask {
        @Nullable
        final String filename;
        final int id;
        @NonNull
        final File parentFile;
        @NonNull
        final File providedPathFile;
        @NonNull
        final String url;

        public MockTaskForCompare(int i) {
            this.id = i;
            this.url = "";
            i = IdentifiedTask.EMPTY_FILE;
            this.providedPathFile = i;
            this.filename = null;
            this.parentFile = i;
        }

        public MockTaskForCompare(int i, @NonNull DownloadTask downloadTask) {
            this.id = i;
            this.url = downloadTask.url;
            this.parentFile = downloadTask.getParentFile();
            this.providedPathFile = downloadTask.providedPathFile;
            this.filename = downloadTask.getFilename();
        }

        public int getId() {
            return this.id;
        }

        @NonNull
        public String getUrl() {
            return this.url;
        }

        @NonNull
        protected File getProvidedPathFile() {
            return this.providedPathFile;
        }

        @NonNull
        public File getParentFile() {
            return this.parentFile;
        }

        @Nullable
        public String getFilename() {
            return this.filename;
        }
    }

    public DownloadTask(String str, Uri uri, int i, int i2, int i3, int i4, int i5, boolean z, int i6, Map<String, List<String>> map, @Nullable String str2, boolean z2, boolean z3, Boolean bool, @Nullable Integer num, @Nullable Boolean bool2) {
        String str3 = str2;
        this.url = str;
        this.uri = uri;
        this.priority = i;
        this.readBufferSize = i2;
        this.flushBufferSize = i3;
        this.syncBufferSize = i4;
        this.syncBufferIntervalMills = i5;
        this.autoCallbackToUIThread = z;
        this.minIntervalMillisCallbackProcess = i6;
        this.headerMapFields = map;
        this.passIfAlreadyCompleted = z2;
        this.wifiRequired = z3;
        this.connectionCount = num;
        this.isPreAllocateLength = bool2;
        if (Util.isUriFileScheme(uri)) {
            Boolean bool3;
            File file = new File(uri.getPath());
            if (bool != null) {
                StringBuilder stringBuilder;
                if (bool.booleanValue()) {
                    if (file.exists()) {
                        if (file.isFile()) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("If you want filename from response please make sure you provide path is directory ");
                            stringBuilder.append(file.getPath());
                            throw new IllegalArgumentException(stringBuilder.toString());
                        }
                    }
                    if (!Util.isEmpty(str2)) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Discard filename[");
                        stringBuilder.append(str3);
                        stringBuilder.append("] because you set filenameFromResponse=true");
                        Util.w("DownloadTask", stringBuilder.toString());
                        str3 = null;
                    }
                    r0.directoryFile = file;
                } else {
                    if (file.exists() && file.isDirectory()) {
                        if (Util.isEmpty(str2)) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("If you don't want filename from response please make sure you have already provided valid filename or not directory path ");
                            stringBuilder.append(file.getPath());
                            throw new IllegalArgumentException(stringBuilder.toString());
                        }
                    }
                    if (Util.isEmpty(str2)) {
                        str3 = file.getName();
                        r0.directoryFile = Util.getParentFile(file);
                    } else {
                        r0.directoryFile = file;
                    }
                }
                bool3 = bool;
            } else if (file.exists() && file.isDirectory()) {
                bool3 = Boolean.valueOf(true);
                r0.directoryFile = file;
            } else {
                bool3 = Boolean.valueOf(false);
                if (file.exists()) {
                    if (!Util.isEmpty(str2)) {
                        if (!file.getName().equals(str3)) {
                            throw new IllegalArgumentException("Uri already provided filename!");
                        }
                    }
                    str3 = file.getName();
                    r0.directoryFile = Util.getParentFile(file);
                } else if (Util.isEmpty(str2)) {
                    str3 = file.getName();
                    r0.directoryFile = Util.getParentFile(file);
                } else {
                    r0.directoryFile = file;
                }
            }
            r0.filenameFromResponse = bool3.booleanValue();
        } else {
            r0.filenameFromResponse = false;
            r0.directoryFile = new File(uri.getPath());
        }
        if (Util.isEmpty(str3)) {
            r0.filenameHolder = new FilenameHolder();
            r0.providedPathFile = r0.directoryFile;
        } else {
            r0.filenameHolder = new FilenameHolder(str3);
            r0.targetFile = new File(r0.directoryFile, str3);
            r0.providedPathFile = r0.targetFile;
        }
        r0.id = OkDownload.with().breakpointStore().findOrCreateId(this);
    }

    public boolean isFilenameFromResponse() {
        return this.filenameFromResponse;
    }

    @Nullable
    public Map<String, List<String>> getHeaderMapFields() {
        return this.headerMapFields;
    }

    public int getId() {
        return this.id;
    }

    @Nullable
    public String getFilename() {
        return this.filenameHolder.get();
    }

    public boolean isPassIfAlreadyCompleted() {
        return this.passIfAlreadyCompleted;
    }

    public synchronized boolean isWifiRequired() {
        return this.wifiRequired;
    }

    public synchronized void setWifiRequired(boolean z) {
        this.wifiRequired = z;
    }

    public FilenameHolder getFilenameHolder() {
        return this.filenameHolder;
    }

    public Uri getUri() {
        return this.uri;
    }

    @NonNull
    public String getUrl() {
        return this.url;
    }

    public void setUrl(@NonNull String str) {
        this.url = str;
    }

    public void setRedirectLocation(@Nullable String str) {
        this.redirectLocation = str;
    }

    @Nullable
    public String getRedirectLocation() {
        return this.redirectLocation;
    }

    @NonNull
    protected File getProvidedPathFile() {
        return this.providedPathFile;
    }

    @NonNull
    public File getParentFile() {
        return this.directoryFile;
    }

    @Nullable
    public File getFile() {
        String str = this.filenameHolder.get();
        if (str == null) {
            return null;
        }
        if (this.targetFile == null) {
            this.targetFile = new File(this.directoryFile, str);
        }
        return this.targetFile;
    }

    public int getReadBufferSize() {
        return this.readBufferSize;
    }

    public int getFlushBufferSize() {
        return this.flushBufferSize;
    }

    public int getSyncBufferSize() {
        return this.syncBufferSize;
    }

    public int getSyncBufferIntervalMills() {
        return this.syncBufferIntervalMills;
    }

    public boolean isAutoCallbackToUIThread() {
        return this.autoCallbackToUIThread;
    }

    public int getMinIntervalMillisCallbackProcess() {
        return this.minIntervalMillisCallbackProcess;
    }

    @Nullable
    public Integer getSetConnectionCount() {
        return this.connectionCount;
    }

    @Nullable
    public Boolean getSetPreAllocateLength() {
        return this.isPreAllocateLength;
    }

    public int getConnectionCount() {
        BreakpointInfo breakpointInfo = this.info;
        if (breakpointInfo == null) {
            return 0;
        }
        return breakpointInfo.getBlockCount();
    }

    public Object getTag(int i) {
        return this.keyTagMap == null ? 0 : this.keyTagMap.get(i);
    }

    public Object getTag() {
        return this.tag;
    }

    @Nullable
    public BreakpointInfo getInfo() {
        if (this.info == null) {
            this.info = OkDownload.with().breakpointStore().get(this.id);
        }
        return this.info;
    }

    long getLastCallbackProcessTs() {
        return this.lastCallbackProcessTimestamp.get();
    }

    void setLastCallbackProcessTs(long j) {
        this.lastCallbackProcessTimestamp.set(j);
    }

    void setBreakpointInfo(@NonNull BreakpointInfo breakpointInfo) {
        this.info = breakpointInfo;
    }

    public synchronized DownloadTask addTag(int i, Object obj) {
        if (this.keyTagMap == null) {
            synchronized (this) {
                if (this.keyTagMap == null) {
                    this.keyTagMap = new SparseArray();
                }
            }
        }
        this.keyTagMap.put(i, obj);
        return this;
    }

    public synchronized void removeTag(int i) {
        if (this.keyTagMap != null) {
            this.keyTagMap.remove(i);
        }
    }

    public synchronized void removeTag() {
        this.tag = null;
    }

    public void setTag(Object obj) {
        this.tag = obj;
    }

    public void replaceListener(@NonNull DownloadListener downloadListener) {
        this.listener = downloadListener;
    }

    public static void enqueue(DownloadTask[] downloadTaskArr, DownloadListener downloadListener) {
        for (DownloadTask downloadTask : downloadTaskArr) {
            downloadTask.listener = downloadListener;
        }
        OkDownload.with().downloadDispatcher().enqueue(downloadTaskArr);
    }

    public void enqueue(DownloadListener downloadListener) {
        this.listener = downloadListener;
        OkDownload.with().downloadDispatcher().enqueue(this);
    }

    public void execute(DownloadListener downloadListener) {
        this.listener = downloadListener;
        OkDownload.with().downloadDispatcher().execute(this);
    }

    public void reExecute() {
        OkDownload.with().downloadDispatcher().execute(this);
    }

    public void cancel() {
        OkDownload.with().downloadDispatcher().cancel(this);
    }

    public static void cancel(DownloadTask[] downloadTaskArr) {
        OkDownload.with().downloadDispatcher().cancel(downloadTaskArr);
    }

    public DownloadListener getListener() {
        return this.listener;
    }

    public int getPriority() {
        return this.priority;
    }

    public DownloadTask$Builder toBuilder(String str, Uri uri) {
        str = new DownloadTask$Builder(str, uri).setPriority(this.priority).setReadBufferSize(this.readBufferSize).setFlushBufferSize(this.flushBufferSize).setSyncBufferSize(this.syncBufferSize).setSyncBufferIntervalMillis(this.syncBufferIntervalMills).setAutoCallbackToUIThread(this.autoCallbackToUIThread).setMinIntervalMillisCallbackProcess(this.minIntervalMillisCallbackProcess).setHeaderMapFields(this.headerMapFields).setPassIfAlreadyCompleted(this.passIfAlreadyCompleted);
        if (Util.isUriFileScheme(uri) && new File(uri.getPath()).isFile() == null && Util.isUriFileScheme(this.uri) != null && this.filenameHolder.get() != null && new File(this.uri.getPath()).getName().equals(this.filenameHolder.get()) == null) {
            str.setFilename(this.filenameHolder.get());
        }
        return str;
    }

    public DownloadTask$Builder toBuilder() {
        return toBuilder(this.url, this.uri);
    }

    public void setTags(DownloadTask downloadTask) {
        this.tag = downloadTask.tag;
        this.keyTagMap = downloadTask.keyTagMap;
    }

    public int compareTo(@NonNull DownloadTask downloadTask) {
        return downloadTask.getPriority() - getPriority();
    }

    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        if (!(obj instanceof DownloadTask)) {
            return null;
        }
        DownloadTask downloadTask = (DownloadTask) obj;
        if (downloadTask.id == this.id) {
            return true;
        }
        return compareIgnoreId(downloadTask);
    }

    public int hashCode() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.url);
        stringBuilder.append(this.providedPathFile.toString());
        stringBuilder.append(this.filenameHolder.get());
        return stringBuilder.toString().hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        String str = "@";
        stringBuilder.append(str);
        stringBuilder.append(this.id);
        stringBuilder.append(str);
        stringBuilder.append(this.url);
        stringBuilder.append(str);
        stringBuilder.append(this.directoryFile.toString());
        stringBuilder.append("/");
        stringBuilder.append(this.filenameHolder.get());
        return stringBuilder.toString();
    }

    public static MockTaskForCompare mockTaskForCompare(int i) {
        return new MockTaskForCompare(i);
    }

    @NonNull
    public MockTaskForCompare mock(int i) {
        return new MockTaskForCompare(i, this);
    }
}
