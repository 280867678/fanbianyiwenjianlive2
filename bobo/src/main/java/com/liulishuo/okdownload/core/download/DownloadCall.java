package com.liulishuo.okdownload.core.download;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.core.NamedRunnable;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.breakpoint.BlockInfo;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.breakpoint.DownloadStore;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.download.DownloadCache;
import com.liulishuo.okdownload.core.file.ProcessFileStrategy;
import com.slzhibo.library.utils.ConstantUtils;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class DownloadCall extends NamedRunnable implements Comparable<DownloadCall> {
    private static final ExecutorService EXECUTOR = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("OkDownload Block", false));
    static final int MAX_COUNT_RETRY_FOR_PRECONDITION_FAILED = 1;
    private static final String TAG = "DownloadCall";
    public final boolean asyncExecuted;
    @NonNull
    private final ArrayList<DownloadChain> blockChainList;
    @Nullable
    volatile DownloadCache cache;
    volatile boolean canceled;
    private volatile Thread currentThread;
    volatile boolean finishing;
    @NonNull
    private final DownloadStore store;
    public final DownloadTask task;

    /* access modifiers changed from: protected */
    @Override // com.liulishuo.okdownload.core.NamedRunnable
    public void interrupted(InterruptedException interruptedException) {
    }

    private DownloadCall(DownloadTask downloadTask, boolean z, @NonNull DownloadStore downloadStore) {
        this(downloadTask, z, new ArrayList(), downloadStore);
    }

    DownloadCall(DownloadTask downloadTask, boolean z, @NonNull ArrayList<DownloadChain> arrayList, @NonNull DownloadStore downloadStore) {
        super("download call: " + downloadTask.getId());
        this.task = downloadTask;
        this.asyncExecuted = z;
        this.blockChainList = arrayList;
        this.store = downloadStore;
    }

    public static DownloadCall create(DownloadTask downloadTask, boolean z, @NonNull DownloadStore downloadStore) {
        return new DownloadCall(downloadTask, z, downloadStore);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0012, code lost:
        r1 = android.os.SystemClock.uptimeMillis();
        com.liulishuo.okdownload.OkDownload.with().downloadDispatcher().flyingCanceled(r7);
        r3 = r7.cache;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0023, code lost:
        if (r3 == null) goto L_0x0028;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0025, code lost:
        r3.setUserCanceled();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0028, code lost:
        r4 = (java.util.List) r7.blockChainList.clone();
        r5 = r4.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0038, code lost:
        if (r5.hasNext() == false) goto L_0x0044;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003a, code lost:
        ((com.liulishuo.okdownload.core.download.DownloadChain) r5.next()).cancel();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0048, code lost:
        if (r4.isEmpty() == false) goto L_0x006f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x004c, code lost:
        if (r7.currentThread == null) goto L_0x006f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x004e, code lost:
        com.liulishuo.okdownload.core.Util.d(com.liulishuo.okdownload.core.download.DownloadCall.TAG, "interrupt thread with cancel operation because of chains are not running " + r7.task.getId());
        r7.currentThread.interrupt();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006f, code lost:
        if (r3 == null) goto L_0x0078;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0071, code lost:
        r3.getOutputStream().cancelAsync();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0078, code lost:
        com.liulishuo.okdownload.core.Util.d(com.liulishuo.okdownload.core.download.DownloadCall.TAG, "cancel task " + r7.task.getId() + " consume: " + (android.os.SystemClock.uptimeMillis() - r1) + "ms");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00a6, code lost:
        return true;
     */
    public boolean cancel() {
        synchronized (this) {
            if (this.canceled) {
                return false;
            }
            if (this.finishing) {
                return false;
            }
            this.canceled = true;
        }
    }

    public boolean isCanceled() {
        return this.canceled;
    }

    public boolean isFinishing() {
        return this.finishing;
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x0141 A[LOOP:0: B:1:0x0013->B:36:0x0141, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0156 A[EDGE_INSN: B:65:0x0156->B:43:0x0156 ?: BREAK  , SYNTHETIC] */
    @Override // com.liulishuo.okdownload.core.NamedRunnable
    public void execute() throws InterruptedException {
        EndCause endCause;
        int i;
        boolean z;
        this.currentThread = Thread.currentThread();
        OkDownload with = OkDownload.with();
        ProcessFileStrategy processFileStrategy = with.processFileStrategy();
        inspectTaskStart();
        int i2 = 0;
        while (true) {
            if (this.task.getUrl().length() <= 0) {
                this.cache = new DownloadCache.PreError(new IOException("unexpected url: " + this.task.getUrl()));
                break;
            } else if (this.canceled) {
                break;
            } else {
                try {
                    BreakpointInfo breakpointInfo = this.store.get(this.task.getId());
                    if (breakpointInfo == null) {
                        breakpointInfo = this.store.createAndInsert(this.task);
                    }
                    setInfoToTask(breakpointInfo);
                    if (this.canceled) {
                        break;
                    }
                    DownloadCache createCache = createCache(breakpointInfo);
                    this.cache = createCache;
                    BreakpointRemoteCheck createRemoteCheck = createRemoteCheck(breakpointInfo);
                    try {
                        createRemoteCheck.check();
                        processFileStrategy.getFileLock().waitForRelease(this.task.getFile().getAbsolutePath());
                        OkDownload.with().downloadStrategy().inspectAnotherSameInfo(this.task, breakpointInfo, createRemoteCheck.getInstanceLength());
                        try {
                            if (createRemoteCheck.isResumable()) {
                                BreakpointLocalCheck createLocalCheck = createLocalCheck(breakpointInfo, createRemoteCheck.getInstanceLength());
                                createLocalCheck.check();
                                if (createLocalCheck.isDirty()) {
                                    Util.d(TAG, "breakpoint invalid: download from beginning because of local check is dirty " + this.task.getId() + ConstantUtils.PLACEHOLDER_STR_ONE + createLocalCheck);
                                    processFileStrategy.discardProcess(this.task);
                                    assembleBlockAndCallbackFromBeginning(breakpointInfo, createRemoteCheck, createLocalCheck.getCauseOrThrow());
                                } else {
                                    with.callbackDispatcher().dispatch().downloadFromBreakpoint(this.task, breakpointInfo);
                                }
                            } else {
                                Util.d(TAG, "breakpoint invalid: download from beginning because of remote check not resumable " + this.task.getId() + ConstantUtils.PLACEHOLDER_STR_ONE + createRemoteCheck);
                                processFileStrategy.discardProcess(this.task);
                                assembleBlockAndCallbackFromBeginning(breakpointInfo, createRemoteCheck, createRemoteCheck.getCauseOrThrow());
                            }
                            start(createCache, breakpointInfo);
                            if (this.canceled) {
                                break;
                            }
                            if (createCache.isPreconditionFailed()) {
                                i = i2 + 1;
                                if (i2 < 1) {
                                    this.store.remove(this.task.getId());
                                    z = true;
                                    if (z) {
                                        break;
                                    }
                                    i2 = i;
                                } else {
                                    i2 = i;
                                }
                            }
                            i = i2;
                            z = false;
                            if (z) {
                            }
                        } catch (IOException e) {
                            createCache.setUnknownError(e);
                        }
                    } catch (IOException e2) {
                        createCache.catchException(e2);
                    }
                } catch (IOException e3) {
                    this.cache = new DownloadCache.PreError(e3);
                }
            }
        }
        this.finishing = true;
        this.blockChainList.clear();
        DownloadCache downloadCache = this.cache;
        if (!this.canceled && downloadCache != null) {
            IOException iOException = null;
            if (downloadCache.isServerCanceled() || downloadCache.isUnknownError() || downloadCache.isPreconditionFailed()) {
                endCause = EndCause.ERROR;
                iOException = downloadCache.getRealCause();
            } else if (downloadCache.isFileBusyAfterRun()) {
                endCause = EndCause.FILE_BUSY;
            } else if (downloadCache.isPreAllocateFailed()) {
                endCause = EndCause.PRE_ALLOCATE_FAILED;
                iOException = downloadCache.getRealCause();
            } else {
                endCause = EndCause.COMPLETED;
            }
            inspectTaskEnd(downloadCache, endCause, iOException);
        }
    }

    private void inspectTaskStart() {
        this.store.onTaskStart(this.task.getId());
        OkDownload.with().callbackDispatcher().dispatch().taskStart(this.task);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x000f, code lost:
        r2.store.onTaskEnd(r2.task.getId(), r4, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001c, code lost:
        if (r4 != com.liulishuo.okdownload.core.cause.EndCause.COMPLETED) goto L_0x002f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001e, code lost:
        com.liulishuo.okdownload.OkDownload.with().processFileStrategy().completeProcessStream(r3.getOutputStream(), r2.task);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002f, code lost:
        com.liulishuo.okdownload.OkDownload.with().callbackDispatcher().dispatch().taskEnd(r2.task, r4, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0040, code lost:
        return;
     */
    private void inspectTaskEnd(DownloadCache downloadCache, @NonNull EndCause endCause, @Nullable Exception exc) {
        if (endCause != EndCause.CANCELED) {
            synchronized (this) {
                if (!this.canceled) {
                    this.finishing = true;
                }
            }
        } else {
            throw new IllegalAccessError("can't recognize cancelled on here");
        }
    }

    /* access modifiers changed from: package-private */
    public DownloadCache createCache(@NonNull BreakpointInfo breakpointInfo) {
        return new DownloadCache(OkDownload.with().processFileStrategy().createProcessStream(this.task, breakpointInfo, this.store));
    }

    /* access modifiers changed from: package-private */
    public int getPriority() {
        return this.task.getPriority();
    }

    /* access modifiers changed from: package-private */
    public void start(DownloadCache downloadCache, BreakpointInfo breakpointInfo) throws InterruptedException {
        int blockCount = breakpointInfo.getBlockCount();
        ArrayList arrayList = new ArrayList(breakpointInfo.getBlockCount());
        for (int i = 0; i < blockCount; i++) {
            BlockInfo block = breakpointInfo.getBlock(i);
            if (!Util.isCorrectFull(block.getCurrentOffset(), block.getContentLength())) {
                Util.resetBlockIfDirty(block);
                arrayList.add(DownloadChain.createChain(i, this.task, breakpointInfo, downloadCache, this.store));
            }
        }
        if (!this.canceled) {
            startBlocks(arrayList);
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.liulishuo.okdownload.core.NamedRunnable
    public void finished() {
        OkDownload.with().downloadDispatcher().finish(this);
        Util.d(TAG, "call is finished " + this.task.getId());
    }

    /* access modifiers changed from: package-private */
    public void startBlocks(List<DownloadChain> list) throws InterruptedException {
        ArrayList arrayList = new ArrayList(list.size());
        try {
            for (DownloadChain downloadChain : list) {
                arrayList.add(submitChain(downloadChain));
            }
            this.blockChainList.addAll(list);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Future future = (Future) it2.next();
                if (!future.isDone()) {
                    try {
                        future.get();
                    } catch (CancellationException | ExecutionException unused) {
                    }
                }
            }
            this.blockChainList.removeAll(list);
        } catch (Throwable th) {
            this.blockChainList.removeAll(list);
            throw th;
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public BreakpointLocalCheck createLocalCheck(@NonNull BreakpointInfo breakpointInfo, long j) {
        return new BreakpointLocalCheck(this.task, breakpointInfo, j);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public BreakpointRemoteCheck createRemoteCheck(@NonNull BreakpointInfo breakpointInfo) {
        return new BreakpointRemoteCheck(this.task, breakpointInfo);
    }

    /* access modifiers changed from: package-private */
    public void setInfoToTask(@NonNull BreakpointInfo breakpointInfo) {
        DownloadTask.TaskHideWrapper.setBreakpointInfo(this.task, breakpointInfo);
    }

    /* access modifiers changed from: package-private */
    public void assembleBlockAndCallbackFromBeginning(@NonNull BreakpointInfo breakpointInfo, @NonNull BreakpointRemoteCheck breakpointRemoteCheck, @NonNull ResumeFailedCause resumeFailedCause) {
        Util.assembleBlock(this.task, breakpointInfo, breakpointRemoteCheck.getInstanceLength(), breakpointRemoteCheck.isAcceptRange());
        OkDownload.with().callbackDispatcher().dispatch().downloadFromBeginning(this.task, breakpointInfo, resumeFailedCause);
    }

    /* access modifiers changed from: package-private */
    public Future<?> submitChain(DownloadChain downloadChain) {
        return EXECUTOR.submit(downloadChain);
    }

    public boolean equalsTask(@NonNull DownloadTask downloadTask) {
        return this.task.equals(downloadTask);
    }

    @Nullable
    public File getFile() {
        return this.task.getFile();
    }

    @SuppressFBWarnings(justification = "This special case is just for task priority", value = {"Eq"})
    public int compareTo(@NonNull DownloadCall downloadCall) {
        return downloadCall.getPriority() - getPriority();
    }
}
