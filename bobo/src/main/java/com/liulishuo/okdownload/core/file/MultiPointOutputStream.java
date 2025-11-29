package com.liulishuo.okdownload.core.file;

import android.net.Uri;
import android.os.StatFs;
import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.SparseArray;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.breakpoint.BlockInfo;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.breakpoint.DownloadStore;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.exception.PreAllocateException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;

public class MultiPointOutputStream {
    private static final ExecutorService FILE_IO_EXECUTOR = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("OkDownload file io", false));
    private static final String TAG = "MultiPointOutputStream";
    final AtomicLong allNoSyncLength;
    final StreamsState doneState;
    private volatile boolean firstOutputStream;
    private final int flushBufferSize;
    private final BreakpointInfo info;
    private final boolean isPreAllocateLength;
    final AtomicLong lastSyncTimestamp;
    @NonNull
    List<Integer> noMoreStreamList;
    final SparseArray<AtomicLong> noSyncLengthMap;
    final SparseArray<DownloadOutputStream> outputStreamMap;
    final SparseArray<Thread> parkedRunBlockThreadMap;
    private String path;
    volatile Thread runSyncThread;
    StreamsState state;
    private final DownloadStore store;
    private final boolean supportSeek;
    private final int syncBufferIntervalMills;
    private final int syncBufferSize;
    IOException syncException;
    volatile Future syncFuture;
    @NonNull
    private final Runnable syncRunnable;
    private final DownloadTask task;

    MultiPointOutputStream(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo, @NonNull DownloadStore downloadStore, @Nullable Runnable runnable) {
        this.outputStreamMap = new SparseArray<>();
        this.noSyncLengthMap = new SparseArray<>();
        this.allNoSyncLength = new AtomicLong();
        this.lastSyncTimestamp = new AtomicLong();
        this.parkedRunBlockThreadMap = new SparseArray<>();
        this.doneState = new StreamsState();
        this.state = new StreamsState();
        this.firstOutputStream = true;
        this.task = downloadTask;
        this.flushBufferSize = downloadTask.getFlushBufferSize();
        this.syncBufferSize = downloadTask.getSyncBufferSize();
        this.syncBufferIntervalMills = downloadTask.getSyncBufferIntervalMills();
        this.info = breakpointInfo;
        this.store = downloadStore;
        this.supportSeek = OkDownload.with().outputStreamFactory().supportSeek();
        this.isPreAllocateLength = OkDownload.with().processFileStrategy().isPreAllocateLength(downloadTask);
        this.noMoreStreamList = new ArrayList();
        if (runnable == null) {
            this.syncRunnable = new Runnable() {
                /* class com.liulishuo.okdownload.core.file.MultiPointOutputStream.AnonymousClass1 */

                public void run() {
                    MultiPointOutputStream.this.runSyncDelayException();
                }
            };
        } else {
            this.syncRunnable = runnable;
        }
        File file = downloadTask.getFile();
        if (file != null) {
            this.path = file.getAbsolutePath();
        }
    }

    public MultiPointOutputStream(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo, @NonNull DownloadStore downloadStore) {
        this(downloadTask, breakpointInfo, downloadStore, null);
    }

    public void write(int i, byte[] bArr, int i2) throws IOException {
        outputStream(i).write(bArr, 0, i2);
        long j = (long) i2;
        this.allNoSyncLength.addAndGet(j);
        this.noSyncLengthMap.get(i).addAndGet(j);
        inspectAndPersist();
    }

    public void cancelAsync() {
        FILE_IO_EXECUTOR.execute(new Runnable() {
            /* class com.liulishuo.okdownload.core.file.MultiPointOutputStream.AnonymousClass2 */

            public void run() {
                MultiPointOutputStream.this.cancel();
            }
        });
    }

    public void cancel() {
        SparseArray<DownloadOutputStream> clone;
        SparseArray<DownloadOutputStream> clone2;
        int i = 0;
        try {
            if (this.allNoSyncLength.get() <= 0) {
                synchronized (this) {
                    clone2 = this.outputStreamMap.clone();
                }
                int size = clone2.size();
                while (i < size) {
                    try {
                        close(clone2.keyAt(i));
                    } catch (IOException e) {
                        Util.d(TAG, "OutputStream close failed task[" + this.task.getId() + "] block[" + i + "]" + e);
                    }
                    i++;
                }
                this.store.onTaskEnd(this.task.getId(), EndCause.CANCELED, null);
                return;
            }
            SparseArray<DownloadOutputStream> clone3 = this.outputStreamMap.clone();
            int size2 = clone3.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.noMoreStreamList.add(Integer.valueOf(clone3.keyAt(i2)));
            }
            if (this.syncFuture != null && !this.syncFuture.isDone()) {
                inspectValidPath();
                OkDownload.with().processFileStrategy().getFileLock().increaseLock(this.path);
                try {
                    ensureSync(true, -1);
                } finally {
                    OkDownload.with().processFileStrategy().getFileLock().decreaseLock(this.path);
                }
            }
            synchronized (this) {
                clone = this.outputStreamMap.clone();
            }
            int size3 = clone.size();
            while (i < size3) {
                try {
                    close(clone.keyAt(i));
                } catch (IOException e2) {
                    Util.d(TAG, "OutputStream close failed task[" + this.task.getId() + "] block[" + i + "]" + e2);
                }
                i++;
            }
            this.store.onTaskEnd(this.task.getId(), EndCause.CANCELED, null);
        } catch (Throwable th) {
            synchronized (this) {
                SparseArray<DownloadOutputStream> clone4 = this.outputStreamMap.clone();
                int size4 = clone4.size();
                while (i < size4) {
                    try {
                        close(clone4.keyAt(i));
                    } catch (IOException e3) {
                        Util.d(TAG, "OutputStream close failed task[" + this.task.getId() + "] block[" + i + "]" + e3);
                    }
                    i++;
                }
                this.store.onTaskEnd(this.task.getId(), EndCause.CANCELED, null);
                throw th;
            }
        }
    }

    public void done(int i) throws IOException {
        this.noMoreStreamList.add(Integer.valueOf(i));
        try {
            if (this.syncException == null) {
                if (this.syncFuture != null && !this.syncFuture.isDone()) {
                    AtomicLong atomicLong = this.noSyncLengthMap.get(i);
                    if (atomicLong != null && atomicLong.get() > 0) {
                        inspectStreamState(this.doneState);
                        ensureSync(this.doneState.isNoMoreStream, i);
                    }
                } else if (this.syncFuture == null) {
                    Util.d(TAG, "OutputStream done but no need to ensure sync, because the sync job not run yet. task[" + this.task.getId() + "] block[" + i + "]");
                } else {
                    Util.d(TAG, "OutputStream done but no need to ensure sync, because the syncFuture.isDone[" + this.syncFuture.isDone() + "] task[" + this.task.getId() + "] block[" + i + "]");
                }
                return;
            }
            throw this.syncException;
        } finally {
            close(i);
        }
    }

    /* access modifiers changed from: package-private */
    public void ensureSync(boolean z, int i) {
        if (this.syncFuture != null && !this.syncFuture.isDone()) {
            if (!z) {
                this.parkedRunBlockThreadMap.put(i, Thread.currentThread());
            }
            if (this.runSyncThread != null) {
                unparkThread(this.runSyncThread);
            } else {
                while (!isRunSyncThreadValid()) {
                    parkThread(25);
                }
                unparkThread(this.runSyncThread);
            }
            if (z) {
                unparkThread(this.runSyncThread);
                try {
                    this.syncFuture.get();
                } catch (InterruptedException | ExecutionException unused) {
                }
            } else {
                parkThread();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean isRunSyncThreadValid() {
        return this.runSyncThread != null;
    }

    public void inspectComplete(int i) throws IOException {
        BlockInfo block = this.info.getBlock(i);
        if (!Util.isCorrectFull(block.getCurrentOffset(), block.getContentLength())) {
            throw new IOException("The current offset on block-info isn't update correct, " + block.getCurrentOffset() + " != " + block.getContentLength() + " on " + i);
        }
    }

    /* access modifiers changed from: package-private */
    public void inspectAndPersist() throws IOException {
        IOException iOException = this.syncException;
        if (iOException != null) {
            throw iOException;
        } else if (this.syncFuture == null) {
            synchronized (this.syncRunnable) {
                if (this.syncFuture == null) {
                    this.syncFuture = executeSyncRunnableAsync();
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public synchronized void close(int i) throws IOException {
        DownloadOutputStream downloadOutputStream = this.outputStreamMap.get(i);
        if (downloadOutputStream != null) {
            downloadOutputStream.close();
            this.outputStreamMap.remove(i);
            Util.d(TAG, "OutputStream close task[" + this.task.getId() + "] block[" + i + "]");
        }
    }

    /* access modifiers changed from: package-private */
    public void parkThread(long j) {
        LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(j));
    }

    /* access modifiers changed from: package-private */
    public void parkThread() {
        LockSupport.park();
    }

    /* access modifiers changed from: package-private */
    public void unparkThread(Thread thread) {
        LockSupport.unpark(thread);
    }

    /* access modifiers changed from: package-private */
    public Future executeSyncRunnableAsync() {
        return FILE_IO_EXECUTOR.submit(this.syncRunnable);
    }

    /* access modifiers changed from: package-private */
    public void inspectStreamState(StreamsState streamsState) {
        streamsState.newNoMoreStreamBlockList.clear();
        SparseArray<DownloadOutputStream> clone = this.outputStreamMap.clone();
        int size = clone.size();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            int keyAt = clone.keyAt(i);
            if (!this.noMoreStreamList.contains(Integer.valueOf(keyAt))) {
                z = false;
            } else if (!streamsState.noMoreStreamBlockList.contains(Integer.valueOf(keyAt))) {
                streamsState.noMoreStreamBlockList.add(Integer.valueOf(keyAt));
                streamsState.newNoMoreStreamBlockList.add(Integer.valueOf(keyAt));
            }
        }
        streamsState.isNoMoreStream = z;
    }

    /* access modifiers changed from: package-private */
    public static class StreamsState {
        boolean isNoMoreStream;
        List<Integer> newNoMoreStreamBlockList = new ArrayList();
        List<Integer> noMoreStreamBlockList = new ArrayList();

        StreamsState() {
        }

        /* access modifiers changed from: package-private */
        public boolean isStreamsEndOrChanged() {
            return this.isNoMoreStream || this.newNoMoreStreamBlockList.size() > 0;
        }
    }

    /* access modifiers changed from: package-private */
    public void runSyncDelayException() {
        try {
            runSync();
        } catch (IOException e) {
            this.syncException = e;
            Util.w(TAG, "Sync to breakpoint-store for task[" + this.task.getId() + "] " + "failed with cause: " + e);
        }
    }

    /* access modifiers changed from: package-private */
    public void runSync() throws IOException {
        int i;
        Util.d(TAG, "OutputStream start flush looper task[" + this.task.getId() + "] with " + "syncBufferIntervalMills[" + this.syncBufferIntervalMills + "] " + "syncBufferSize[" + this.syncBufferSize + "]");
        this.runSyncThread = Thread.currentThread();
        long j = (long) this.syncBufferIntervalMills;
        flushProcess();
        while (true) {
            parkThread(j);
            inspectStreamState(this.state);
            if (this.state.isStreamsEndOrChanged()) {
                Util.d(TAG, "runSync state change isNoMoreStream[" + this.state.isNoMoreStream + "]" + " newNoMoreStreamBlockList[" + this.state.newNoMoreStreamBlockList + "]");
                if (this.allNoSyncLength.get() > 0) {
                    flushProcess();
                }
                for (Integer num : this.state.newNoMoreStreamBlockList) {
                    Thread thread = this.parkedRunBlockThreadMap.get(num.intValue());
                    this.parkedRunBlockThreadMap.remove(num.intValue());
                    if (thread != null) {
                        unparkThread(thread);
                    }
                }
                if (this.state.isNoMoreStream) {
                    break;
                }
            } else {
                if (isNoNeedFlushForLength()) {
                    i = this.syncBufferIntervalMills;
                } else {
                    j = getNextParkMillisecond();
                    if (j <= 0) {
                        flushProcess();
                        i = this.syncBufferIntervalMills;
                    }
                }
                j = (long) i;
            }
        }
        int size = this.parkedRunBlockThreadMap.size();
        for (int i2 = 0; i2 < size; i2++) {
            Thread valueAt = this.parkedRunBlockThreadMap.valueAt(i2);
            if (valueAt != null) {
                unparkThread(valueAt);
            }
        }
        this.parkedRunBlockThreadMap.clear();
    }

    /* access modifiers changed from: package-private */
    public boolean isNoNeedFlushForLength() {
        return this.allNoSyncLength.get() < ((long) this.syncBufferSize);
    }

    /* access modifiers changed from: package-private */
    public long getNextParkMillisecond() {
        return ((long) this.syncBufferIntervalMills) - (now() - this.lastSyncTimestamp.get());
    }

    /* access modifiers changed from: package-private */
    public long now() {
        return SystemClock.uptimeMillis();
    }

    /* access modifiers changed from: package-private */
    public void flushProcess() throws IOException {
        int size;
        long j;
        boolean z;
        synchronized (this.noSyncLengthMap) {
            size = this.noSyncLengthMap.size();
        }
        SparseArray sparseArray = new SparseArray(size);
        int i = 0;
        while (true) {
            j = 0;
            if (i >= size) {
                break;
            }
            try {
                int keyAt = this.outputStreamMap.keyAt(i);
                long j2 = this.noSyncLengthMap.get(keyAt).get();
                if (j2 > 0) {
                    sparseArray.put(keyAt, Long.valueOf(j2));
                    this.outputStreamMap.get(keyAt).flushAndSync();
                }
                i++;
            } catch (IOException e) {
                Util.w(TAG, "OutputStream flush and sync data to filesystem failed " + e);
                z = false;
            }
        }
        z = true;
        if (z) {
            int size2 = sparseArray.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int keyAt2 = sparseArray.keyAt(i2);
                long longValue = ((Long) sparseArray.valueAt(i2)).longValue();
                this.store.onSyncToFilesystemSuccess(this.info, keyAt2, longValue);
                j += longValue;
                this.noSyncLengthMap.get(keyAt2).addAndGet(-longValue);
                Util.d(TAG, "OutputStream sync success (" + this.task.getId() + ") " + "block(" + keyAt2 + ") " + " syncLength(" + longValue + ")" + " currentOffset(" + this.info.getBlock(keyAt2).getCurrentOffset() + ")");
            }
            this.allNoSyncLength.addAndGet(-j);
            this.lastSyncTimestamp.set(SystemClock.uptimeMillis());
        }
    }

    /* access modifiers changed from: package-private */
    public synchronized DownloadOutputStream outputStream(int i) throws IOException {
        DownloadOutputStream downloadOutputStream;
        Uri uri;
        downloadOutputStream = this.outputStreamMap.get(i);
        if (downloadOutputStream == null) {
            boolean isUriFileScheme = Util.isUriFileScheme(this.task.getUri());
            if (isUriFileScheme) {
                File file = this.task.getFile();
                if (file != null) {
                    File parentFile = this.task.getParentFile();
                    if (!parentFile.exists()) {
                        if (!parentFile.mkdirs()) {
                            throw new IOException("Create parent folder failed!");
                        }
                    }
                    if (file.createNewFile()) {
                        Util.d(TAG, "Create new file: " + file.getName());
                    }
                    uri = Uri.fromFile(file);
                } else {
                    throw new FileNotFoundException("Filename is not ready!");
                }
            } else {
                uri = this.task.getUri();
            }
            DownloadOutputStream create = OkDownload.with().outputStreamFactory().create(OkDownload.with().context(), uri, this.flushBufferSize);
            if (this.supportSeek) {
                long rangeLeft = this.info.getBlock(i).getRangeLeft();
                if (rangeLeft > 0) {
                    create.seek(rangeLeft);
                    Util.d(TAG, "Create output stream write from (" + this.task.getId() + ") block(" + i + ") " + rangeLeft);
                }
            }
            if (!this.info.isChunked() && this.firstOutputStream && this.isPreAllocateLength) {
                long totalLength = this.info.getTotalLength();
                if (isUriFileScheme) {
                    File file2 = this.task.getFile();
                    long length = totalLength - file2.length();
                    if (length > 0) {
                        inspectFreeSpace(new StatFs(file2.getAbsolutePath()), length);
                        create.setLength(totalLength);
                    }
                } else {
                    create.setLength(totalLength);
                }
            }
            synchronized (this.noSyncLengthMap) {
                this.outputStreamMap.put(i, create);
                this.noSyncLengthMap.put(i, new AtomicLong());
            }
            this.firstOutputStream = false;
            downloadOutputStream = create;
        }
        return downloadOutputStream;
    }

    /* access modifiers changed from: package-private */
    public void inspectFreeSpace(StatFs statFs, long j) throws PreAllocateException {
        long freeSpaceBytes = Util.getFreeSpaceBytes(statFs);
        if (freeSpaceBytes < j) {
            throw new PreAllocateException(j, freeSpaceBytes);
        }
    }

    private void inspectValidPath() {
        if (this.path == null && this.task.getFile() != null) {
            this.path = this.task.getFile().getAbsolutePath();
        }
    }
}
