package com.liulishuo.okdownload.core.download;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.DownloadTask$TaskHideWrapper;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.core.NamedRunnable;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.breakpoint.BlockInfo;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.breakpoint.DownloadStore;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.file.ProcessFileStrategy;
import com.slzhibo.library.utils.ConstantUtils;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class DownloadCall extends NamedRunnable implements Comparable<DownloadCall> {
    private static final ExecutorService EXECUTOR = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("OkDownload Block", false));
    static final int MAX_COUNT_RETRY_FOR_PRECONDITION_FAILED = 3;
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

    protected void interrupted(InterruptedException interruptedException) {
    }

    private DownloadCall(DownloadTask downloadTask, boolean z, @NonNull DownloadStore downloadStore) {
        this(downloadTask, z, new ArrayList(), downloadStore);
    }

    DownloadCall(DownloadTask downloadTask, boolean z, @NonNull ArrayList<DownloadChain> arrayList, @NonNull DownloadStore downloadStore) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("download call: ");
        stringBuilder.append(downloadTask.getId());
        super(stringBuilder.toString());
        this.task = downloadTask;
        this.asyncExecuted = z;
        this.blockChainList = arrayList;
        this.store = downloadStore;
    }

    public static DownloadCall create(DownloadTask downloadTask, boolean z, @NonNull DownloadStore downloadStore) {
        return new DownloadCall(downloadTask, z, downloadStore);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean cancel() {
        /*
        r7 = this;
        monitor-enter(r7);
        r0 = r7.canceled;	 Catch:{ all -> 0x00a7 }
        r1 = 0;
        if (r0 == 0) goto L_0x0008;
    L_0x0006:
        monitor-exit(r7);	 Catch:{ all -> 0x00a7 }
        return r1;
    L_0x0008:
        r0 = r7.finishing;	 Catch:{ all -> 0x00a7 }
        if (r0 == 0) goto L_0x000e;
    L_0x000c:
        monitor-exit(r7);	 Catch:{ all -> 0x00a7 }
        return r1;
    L_0x000e:
        r0 = 1;
        r7.canceled = r0;	 Catch:{ all -> 0x00a7 }
        monitor-exit(r7);	 Catch:{ all -> 0x00a7 }
        r1 = android.os.SystemClock.uptimeMillis();
        r3 = com.liulishuo.okdownload.OkDownload.with();
        r3 = r3.downloadDispatcher();
        r3.flyingCanceled(r7);
        r3 = r7.cache;
        if (r3 == 0) goto L_0x0028;
    L_0x0025:
        r3.setUserCanceled();
    L_0x0028:
        r4 = r7.blockChainList;
        r4 = r4.clone();
        r4 = (java.util.List) r4;
        r5 = r4.iterator();
    L_0x0034:
        r6 = r5.hasNext();
        if (r6 == 0) goto L_0x0044;
    L_0x003a:
        r6 = r5.next();
        r6 = (com.liulishuo.okdownload.core.download.DownloadChain) r6;
        r6.cancel();
        goto L_0x0034;
    L_0x0044:
        r4 = r4.isEmpty();
        if (r4 == 0) goto L_0x006f;
    L_0x004a:
        r4 = r7.currentThread;
        if (r4 == 0) goto L_0x006f;
    L_0x004e:
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "interrupt thread with cancel operation because of chains are not running ";
        r4.append(r5);
        r5 = r7.task;
        r5 = r5.getId();
        r4.append(r5);
        r4 = r4.toString();
        r5 = "DownloadCall";
        com.liulishuo.okdownload.core.Util.d(r5, r4);
        r4 = r7.currentThread;
        r4.interrupt();
    L_0x006f:
        if (r3 == 0) goto L_0x0078;
    L_0x0071:
        r3 = r3.getOutputStream();
        r3.cancelAsync();
    L_0x0078:
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "cancel task ";
        r3.append(r4);
        r4 = r7.task;
        r4 = r4.getId();
        r3.append(r4);
        r4 = " consume: ";
        r3.append(r4);
        r4 = android.os.SystemClock.uptimeMillis();
        r4 = r4 - r1;
        r3.append(r4);
        r1 = "ms";
        r3.append(r1);
        r1 = r3.toString();
        r2 = "DownloadCall";
        com.liulishuo.okdownload.core.Util.d(r2, r1);
        return r0;
    L_0x00a7:
        r0 = move-exception;
        monitor-exit(r7);	 Catch:{ all -> 0x00a7 }
        goto L_0x00ab;
    L_0x00aa:
        throw r0;
    L_0x00ab:
        goto L_0x00aa;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.okdownload.core.download.DownloadCall.cancel():boolean");
    }

    public boolean isCanceled() {
        return this.canceled;
    }

    public boolean isFinishing() {
        return this.finishing;
    }

    public void execute() throws InterruptedException {
        this.currentThread = Thread.currentThread();
        OkDownload with = OkDownload.with();
        ProcessFileStrategy processFileStrategy = with.processFileStrategy();
        inspectTaskStart();
        int i = 0;
        while (this.task.getUrl().length() > 0) {
            if (this.canceled) {
                break;
            }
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
                    createCache.setRedirectLocation(this.task.getRedirectLocation());
                    processFileStrategy.getFileLock().waitForRelease(this.task.getFile().getAbsolutePath());
                    OkDownload.with().downloadStrategy().inspectAnotherSameInfo(this.task, breakpointInfo, createRemoteCheck.getInstanceLength());
                    try {
                        boolean isResumable = createRemoteCheck.isResumable();
                        String str = ConstantUtils.PLACEHOLDER_STR_ONE;
                        String str2 = TAG;
                        if (isResumable) {
                            BreakpointLocalCheck createLocalCheck = createLocalCheck(breakpointInfo, createRemoteCheck.getInstanceLength());
                            createLocalCheck.check();
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("breakpoint invalid: download from beginning because of local check is dirty ");
                            stringBuilder.append(this.task.getId());
                            stringBuilder.append(str);
                            stringBuilder.append(createLocalCheck.toString());
                            Util.d(str2, stringBuilder.toString());
                            if (createLocalCheck.isDirty()) {
                                processFileStrategy.discardProcess(this.task);
                                assembleBlockAndCallbackFromBeginning(breakpointInfo, createRemoteCheck, createLocalCheck.getCauseOrThrow());
                            } else {
                                with.callbackDispatcher().dispatch().downloadFromBreakpoint(this.task, breakpointInfo);
                            }
                        } else {
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("breakpoint invalid: download from beginning because of remote check not resumable ");
                            stringBuilder2.append(this.task.getId());
                            stringBuilder2.append(str);
                            stringBuilder2.append(createRemoteCheck);
                            Util.d(str2, stringBuilder2.toString());
                            processFileStrategy.discardProcess(this.task);
                            assembleBlockAndCallbackFromBeginning(breakpointInfo, createRemoteCheck, createRemoteCheck.getCauseOrThrow());
                        }
                        start(createCache, breakpointInfo);
                        if (!this.canceled) {
                            int i2;
                            Object obj;
                            if (createCache.isPreconditionFailed()) {
                                i2 = i + 1;
                                if (i < 3) {
                                    StringBuilder stringBuilder3 = new StringBuilder();
                                    stringBuilder3.append("ts retryCount = ");
                                    stringBuilder3.append(i2);
                                    stringBuilder3.append(" id = ");
                                    stringBuilder3.append(this.task.getId());
                                    Util.d(str2, stringBuilder3.toString());
                                    Thread.sleep(1000);
                                    this.store.remove(this.task.getId());
                                    obj = 1;
                                    if (obj == null) {
                                        break;
                                    }
                                    i = i2;
                                } else {
                                    i = i2;
                                }
                            }
                            i2 = i;
                            obj = null;
                            if (obj == null) {
                                break;
                            }
                            i = i2;
                        } else {
                            break;
                        }
                    } catch (IOException e) {
                        createCache.setUnknownError(e);
                    }
                } catch (IOException e2) {
                    createCache.catchException(e2);
                }
            } catch (IOException e22) {
                this.cache = new DownloadCache$PreError(e22);
            }
        }
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("unexpected url: ");
        stringBuilder4.append(this.task.getUrl());
        this.cache = new DownloadCache$PreError(new IOException(stringBuilder4.toString()));
        this.finishing = true;
        this.blockChainList.clear();
        DownloadCache downloadCache = this.cache;
        if (!this.canceled) {
            if (downloadCache != null) {
                EndCause endCause;
                Exception exception = null;
                if (!(downloadCache.isServerCanceled() || downloadCache.isUnknownError())) {
                    if (!downloadCache.isPreconditionFailed()) {
                        if (downloadCache.isFileBusyAfterRun()) {
                            endCause = EndCause.FILE_BUSY;
                        } else if (downloadCache.isPreAllocateFailed()) {
                            endCause = EndCause.PRE_ALLOCATE_FAILED;
                            exception = downloadCache.getRealCause();
                        } else {
                            endCause = EndCause.COMPLETED;
                        }
                        inspectTaskEnd(downloadCache, endCause, exception);
                    }
                }
                endCause = EndCause.ERROR;
                exception = downloadCache.getRealCause();
                inspectTaskEnd(downloadCache, endCause, exception);
            }
        }
    }

    private void inspectTaskStart() {
        this.store.onTaskStart(this.task.getId());
        OkDownload.with().callbackDispatcher().dispatch().taskStart(this.task);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void inspectTaskEnd(com.liulishuo.okdownload.core.download.DownloadCache r3, @androidx.annotation.NonNull com.liulishuo.okdownload.core.cause.EndCause r4, @androidx.annotation.Nullable java.lang.Exception r5) {
        /*
        r2 = this;
        r0 = com.liulishuo.okdownload.core.cause.EndCause.CANCELED;
        if (r4 == r0) goto L_0x004f;
    L_0x0004:
        monitor-enter(r2);
        r0 = r2.canceled;	 Catch:{ all -> 0x004c }
        if (r0 == 0) goto L_0x000b;
    L_0x0009:
        monitor-exit(r2);	 Catch:{ all -> 0x004c }
        return;
    L_0x000b:
        r0 = 1;
        r2.finishing = r0;	 Catch:{ all -> 0x004c }
        monitor-exit(r2);	 Catch:{ all -> 0x004c }
        r0 = r2.store;
        r1 = r2.task;
        r1 = r1.getId();
        r0.onTaskEnd(r1, r4, r5);
        r0 = com.liulishuo.okdownload.core.cause.EndCause.COMPLETED;
        if (r4 != r0) goto L_0x003a;
    L_0x001e:
        r0 = r2.store;
        r1 = r2.task;
        r1 = r1.getId();
        r0.markFileClear(r1);
        r0 = com.liulishuo.okdownload.OkDownload.with();
        r0 = r0.processFileStrategy();
        r3 = r3.getOutputStream();
        r1 = r2.task;
        r0.completeProcessStream(r3, r1);
    L_0x003a:
        r3 = com.liulishuo.okdownload.OkDownload.with();
        r3 = r3.callbackDispatcher();
        r3 = r3.dispatch();
        r0 = r2.task;
        r3.taskEnd(r0, r4, r5);
        return;
    L_0x004c:
        r3 = move-exception;
        monitor-exit(r2);	 Catch:{ all -> 0x004c }
        throw r3;
    L_0x004f:
        r3 = new java.lang.IllegalAccessError;
        r4 = "can't recognize cancelled on here";
        r3.<init>(r4);
        throw r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.okdownload.core.download.DownloadCall.inspectTaskEnd(com.liulishuo.okdownload.core.download.DownloadCache, com.liulishuo.okdownload.core.cause.EndCause, java.lang.Exception):void");
    }

    DownloadCache createCache(@NonNull BreakpointInfo breakpointInfo) {
        return new DownloadCache(OkDownload.with().processFileStrategy().createProcessStream(this.task, breakpointInfo, this.store));
    }

    int getPriority() {
        return this.task.getPriority();
    }

    void start(DownloadCache downloadCache, BreakpointInfo breakpointInfo) throws InterruptedException {
        int blockCount = breakpointInfo.getBlockCount();
        List arrayList = new ArrayList(breakpointInfo.getBlockCount());
        List arrayList2 = new ArrayList();
        for (int i = 0; i < blockCount; i++) {
            BlockInfo block = breakpointInfo.getBlock(i);
            if (!Util.isCorrectFull(block.getCurrentOffset(), block.getContentLength())) {
                Util.resetBlockIfDirty(block);
                DownloadChain createChain = DownloadChain.createChain(i, this.task, breakpointInfo, downloadCache, this.store);
                arrayList.add(createChain);
                arrayList2.add(Integer.valueOf(createChain.getBlockIndex()));
            }
        }
        if (this.canceled == null) {
            downloadCache.getOutputStream().setRequireStreamBlocks(arrayList2);
            startBlocks(arrayList);
        }
    }

    protected void finished() {
        OkDownload.with().downloadDispatcher().finish(this);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("call is finished ");
        stringBuilder.append(this.task.getId());
        Util.d(TAG, stringBuilder.toString());
    }

    void startBlocks(java.util.List<com.liulishuo.okdownload.core.download.DownloadChain> r5) throws java.lang.InterruptedException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = new java.util.ArrayList;
        r1 = r5.size();
        r0.<init>(r1);
        r1 = r5.iterator();	 Catch:{ all -> 0x0046 }
    L_0x000d:
        r2 = r1.hasNext();	 Catch:{ all -> 0x0046 }
        if (r2 == 0) goto L_0x0021;	 Catch:{ all -> 0x0046 }
    L_0x0013:
        r2 = r1.next();	 Catch:{ all -> 0x0046 }
        r2 = (com.liulishuo.okdownload.core.download.DownloadChain) r2;	 Catch:{ all -> 0x0046 }
        r2 = r4.submitChain(r2);	 Catch:{ all -> 0x0046 }
        r0.add(r2);	 Catch:{ all -> 0x0046 }
        goto L_0x000d;	 Catch:{ all -> 0x0046 }
    L_0x0021:
        r1 = r4.blockChainList;	 Catch:{ all -> 0x0046 }
        r1.addAll(r5);	 Catch:{ all -> 0x0046 }
        r1 = r0.iterator();	 Catch:{ all -> 0x0046 }
    L_0x002a:
        r2 = r1.hasNext();	 Catch:{ all -> 0x0046 }
        if (r2 == 0) goto L_0x0040;	 Catch:{ all -> 0x0046 }
    L_0x0030:
        r2 = r1.next();	 Catch:{ all -> 0x0046 }
        r2 = (java.util.concurrent.Future) r2;	 Catch:{ all -> 0x0046 }
        r3 = r2.isDone();	 Catch:{ all -> 0x0046 }
        if (r3 != 0) goto L_0x002a;
    L_0x003c:
        r2.get();	 Catch:{ CancellationException -> 0x002a, CancellationException -> 0x002a }
        goto L_0x002a;
    L_0x0040:
        r0 = r4.blockChainList;
        r0.removeAll(r5);
        return;
    L_0x0046:
        r1 = move-exception;
        r0 = r0.iterator();	 Catch:{ all -> 0x005d }
    L_0x004b:
        r2 = r0.hasNext();	 Catch:{ all -> 0x005d }
        if (r2 == 0) goto L_0x005c;	 Catch:{ all -> 0x005d }
    L_0x0051:
        r2 = r0.next();	 Catch:{ all -> 0x005d }
        r2 = (java.util.concurrent.Future) r2;	 Catch:{ all -> 0x005d }
        r3 = 1;	 Catch:{ all -> 0x005d }
        r2.cancel(r3);	 Catch:{ all -> 0x005d }
        goto L_0x004b;	 Catch:{ all -> 0x005d }
    L_0x005c:
        throw r1;	 Catch:{ all -> 0x005d }
    L_0x005d:
        r0 = move-exception;
        r1 = r4.blockChainList;
        r1.removeAll(r5);
        goto L_0x0065;
    L_0x0064:
        throw r0;
    L_0x0065:
        goto L_0x0064;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.okdownload.core.download.DownloadCall.startBlocks(java.util.List):void");
    }

    @NonNull
    BreakpointLocalCheck createLocalCheck(@NonNull BreakpointInfo breakpointInfo, long j) {
        return new BreakpointLocalCheck(this.task, breakpointInfo, j);
    }

    @NonNull
    BreakpointRemoteCheck createRemoteCheck(@NonNull BreakpointInfo breakpointInfo) {
        return new BreakpointRemoteCheck(this.task, breakpointInfo);
    }

    void setInfoToTask(@NonNull BreakpointInfo breakpointInfo) {
        DownloadTask$TaskHideWrapper.setBreakpointInfo(this.task, breakpointInfo);
    }

    void assembleBlockAndCallbackFromBeginning(@NonNull BreakpointInfo breakpointInfo, @NonNull BreakpointRemoteCheck breakpointRemoteCheck, @NonNull ResumeFailedCause resumeFailedCause) {
        Util.assembleBlock(this.task, breakpointInfo, breakpointRemoteCheck.getInstanceLength(), breakpointRemoteCheck.isAcceptRange());
        OkDownload.with().callbackDispatcher().dispatch().downloadFromBeginning(this.task, breakpointInfo, resumeFailedCause);
    }

    Future<?> submitChain(DownloadChain downloadChain) {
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
