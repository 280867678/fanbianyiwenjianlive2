package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.IDrawTask.TaskListener;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AbsDanmakuSync;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AbsDisplayer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.DanmakuTimer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDisplayer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.BaseDanmakuParser;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.renderer.IRenderer.RenderingState;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.SystemClock;
import com.slzhibo.library.ui.view.widget.danmu.tv.cjump.jni.DeviceUtils;
import java.util.LinkedList;

public class DrawHandler extends Handler {
    private static final int CLEAR_DANMAKUS_ON_SCREEN = 13;
    private static final int FORCE_RENDER = 14;
    private static final int HIDE_DANMAKUS = 9;
    private static final long INDEFINITE_TIME = 10000000;
    private static final int MAX_RECORD_SIZE = 500;
    private static final int NOTIFY_DISP_SIZE_CHANGED = 10;
    private static final int NOTIFY_RENDERING = 11;
    private static final int PAUSE = 7;
    public static final int PREPARE = 5;
    private static final int QUIT = 6;
    public static final int RESUME = 3;
    public static final int SEEK_POS = 4;
    private static final int SHOW_DANMAKUS = 8;
    public static final int START = 1;
    public static final int UPDATE = 2;
    private static final int UPDATE_WHEN_PAUSED = 12;
    public IDrawTask drawTask;
    private Callback mCallback;
    private DanmakuContext mContext;
    private long mCordonTime = 30;
    private long mCordonTime2 = 60;
    private IDanmakuViewController mDanmakuView;
    private boolean mDanmakusVisible = true;
    private long mDesireSeekingTime;
    private AbsDisplayer mDisp;
    private LinkedList<Long> mDrawTimes = new LinkedList();
    private FrameCallback mFrameCallback;
    private long mFrameUpdateRate = 16;
    private boolean mIdleSleep = (1 ^ DeviceUtils.isProblemBoxDevice());
    private boolean mInSeekingAction;
    private boolean mInSyncAction;
    private boolean mInWaitingState;
    private long mLastDeltaTime;
    private boolean mNonBlockModeEnable;
    private BaseDanmakuParser mParser;
    private boolean mReady;
    private long mRemainingTime;
    private final RenderingState mRenderingState = new RenderingState();
    private UpdateThread mThread;
    private long mThresholdTime;
    private long mTimeBase;
    private boolean mUpdateInSeparateThread;
    private long pausedPosition = 0;
    private boolean quitFlag = true;
    private DanmakuTimer timer = new DanmakuTimer();

    public interface Callback {
        void danmakuShown(BaseDanmaku baseDanmaku);

        void drawingFinished();

        void prepared();

        void updateTimer(DanmakuTimer danmakuTimer);
    }

    @TargetApi(16)
    private class FrameCallback implements android.view.Choreographer.FrameCallback {
        private FrameCallback() {
        }

        public void doFrame(long j) {
            DrawHandler.this.sendEmptyMessage(2);
        }
    }

    public DrawHandler(Looper looper, IDanmakuViewController iDanmakuViewController, boolean z) {
        super(looper);
        bindView(iDanmakuViewController);
        if (z) {
            showDanmakus(null);
        } else {
            hideDanmakus(null);
        }
        this.mDanmakusVisible = z;
    }

    private void bindView(IDanmakuViewController iDanmakuViewController) {
        this.mDanmakuView = iDanmakuViewController;
    }

    public void setIdleSleep(boolean z) {
        this.mIdleSleep = z;
    }

    public void enableNonBlockMode(boolean z) {
        this.mNonBlockModeEnable = z;
    }

    public void setConfig(DanmakuContext danmakuContext) {
        this.mContext = danmakuContext;
    }

    public void setParser(BaseDanmakuParser baseDanmakuParser) {
        this.mParser = baseDanmakuParser;
        baseDanmakuParser = baseDanmakuParser.getTimer();
        if (baseDanmakuParser != null) {
            this.timer = baseDanmakuParser;
        }
    }

    public void setCallback(Callback callback) {
        this.mCallback = callback;
    }

    public void quit() {
        this.quitFlag = true;
        sendEmptyMessage(6);
    }

    public boolean isStop() {
        return this.quitFlag;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void handleMessage(android.os.Message r12) {
        /*
        r11 = this;
        r0 = r12.what;
        r1 = 100;
        r3 = 3;
        r4 = 2;
        r5 = 0;
        r6 = 1;
        switch(r0) {
            case 1: goto L_0x0171;
            case 2: goto L_0x0158;
            case 3: goto L_0x01bb;
            case 4: goto L_0x0182;
            case 5: goto L_0x0135;
            case 6: goto L_0x00e3;
            case 7: goto L_0x00d6;
            case 8: goto L_0x0095;
            case 9: goto L_0x0067;
            case 10: goto L_0x003f;
            case 11: goto L_0x003a;
            case 12: goto L_0x0023;
            case 13: goto L_0x0016;
            case 14: goto L_0x000d;
            default: goto L_0x000b;
        };
    L_0x000b:
        goto L_0x01f8;
    L_0x000d:
        r12 = r11.drawTask;
        if (r12 == 0) goto L_0x01f8;
    L_0x0011:
        r12.requestRender();
        goto L_0x01f8;
    L_0x0016:
        r12 = r11.drawTask;
        if (r12 == 0) goto L_0x01f8;
    L_0x001a:
        r0 = r11.getCurrentTime();
        r12.clearDanmakusOnScreen(r0);
        goto L_0x01f8;
    L_0x0023:
        r12 = r11.quitFlag;
        if (r12 == 0) goto L_0x01f8;
    L_0x0027:
        r12 = r11.mDanmakuView;
        if (r12 == 0) goto L_0x01f8;
    L_0x002b:
        r12 = r11.drawTask;
        r12.requestClear();
        r12 = r11.mDanmakuView;
        r12.drawDanmakus();
        r11.notifyRendering();
        goto L_0x01f8;
    L_0x003a:
        r11.notifyRendering();
        goto L_0x01f8;
    L_0x003f:
        r0 = r11.mContext;
        r1 = r0.mDanmakuFactory;
        r1.notifyDispSizeChanged(r0);
        r12 = r12.obj;
        r12 = (java.lang.Boolean) r12;
        if (r12 == 0) goto L_0x01f8;
    L_0x004c:
        r12 = r12.booleanValue();
        if (r12 == 0) goto L_0x01f8;
    L_0x0052:
        r12 = r11.mContext;
        r12 = r12.mGlobalFlagValues;
        r12.updateMeasureFlag();
        r12 = r11.mContext;
        r12 = r12.mGlobalFlagValues;
        r12.updateVisibleFlag();
        r12 = r11.drawTask;
        r12.requestClearRetainer();
        goto L_0x01f8;
    L_0x0067:
        r11.mDanmakusVisible = r5;
        r1 = r11.mDanmakuView;
        if (r1 == 0) goto L_0x0070;
    L_0x006d:
        r1.clear();
    L_0x0070:
        r1 = r11.drawTask;
        if (r1 == 0) goto L_0x007c;
    L_0x0074:
        r1.requestClear();
        r1 = r11.drawTask;
        r1.requestHide();
    L_0x007c:
        r12 = r12.obj;
        r12 = (java.lang.Boolean) r12;
        r1 = r12.booleanValue();
        if (r1 == 0) goto L_0x008d;
    L_0x0086:
        r1 = r11.drawTask;
        if (r1 == 0) goto L_0x008d;
    L_0x008a:
        r1.quit();
    L_0x008d:
        r12 = r12.booleanValue();
        if (r12 != 0) goto L_0x00d6;
    L_0x0093:
        goto L_0x01f8;
    L_0x0095:
        r11.mDanmakusVisible = r6;
        r7 = r12.obj;
        r7 = (java.lang.Long) r7;
        r8 = r11.drawTask;
        if (r8 == 0) goto L_0x00c3;
    L_0x009f:
        if (r7 != 0) goto L_0x00b0;
    L_0x00a1:
        r7 = r11.timer;
        r8 = r11.getCurrentTime();
        r7.update(r8);
        r7 = r11.drawTask;
        r7.requestClear();
        goto L_0x00c3;
    L_0x00b0:
        r8.start();
        r8 = r11.drawTask;
        r9 = r7.longValue();
        r8.seek(r9);
        r7 = r11.drawTask;
        r7.requestClear();
        r7 = 1;
        goto L_0x00c4;
    L_0x00c3:
        r7 = 0;
    L_0x00c4:
        r8 = r11.quitFlag;
        if (r8 == 0) goto L_0x00cf;
    L_0x00c8:
        r8 = r11.mDanmakuView;
        if (r8 == 0) goto L_0x00cf;
    L_0x00cc:
        r8.drawDanmakus();
    L_0x00cf:
        r11.notifyRendering();
        if (r7 != 0) goto L_0x0171;
    L_0x00d4:
        goto L_0x01f8;
    L_0x00d6:
        r11.removeMessages(r3);
        r11.removeMessages(r4);
        r12 = r11.drawTask;
        if (r12 == 0) goto L_0x00e3;
    L_0x00e0:
        r12.onPlayStateChanged(r4);
    L_0x00e3:
        r12 = 6;
        if (r0 != r12) goto L_0x00ea;
    L_0x00e6:
        r1 = 0;
        r11.removeCallbacksAndMessages(r1);
    L_0x00ea:
        r11.quitFlag = r6;
        r11.syncTimerIfNeeded();
        r1 = r11.timer;
        r1 = r1.currMillisecond;
        r11.pausedPosition = r1;
        r1 = r11.mUpdateInSeparateThread;
        if (r1 == 0) goto L_0x00ff;
    L_0x00f9:
        r11.notifyRendering();
        r11.quitUpdateThread();
    L_0x00ff:
        r1 = r11.mFrameCallback;
        if (r1 == 0) goto L_0x0112;
    L_0x0103:
        r1 = android.os.Build.VERSION.SDK_INT;
        r2 = 16;
        if (r1 < r2) goto L_0x0112;
    L_0x0109:
        r1 = android.view.Choreographer.getInstance();
        r2 = r11.mFrameCallback;
        r1.removeFrameCallback(r2);
    L_0x0112:
        if (r0 != r12) goto L_0x01f8;
    L_0x0114:
        r12 = r11.drawTask;
        if (r12 == 0) goto L_0x011b;
    L_0x0118:
        r12.quit();
    L_0x011b:
        r12 = r11.mParser;
        if (r12 == 0) goto L_0x0122;
    L_0x011f:
        r12.release();
    L_0x0122:
        r12 = r11.getLooper();
        r0 = android.os.Looper.getMainLooper();
        if (r12 == r0) goto L_0x01f8;
    L_0x012c:
        r12 = r11.getLooper();
        r12.quit();
        goto L_0x01f8;
    L_0x0135:
        r3 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.SystemClock.uptimeMillis();
        r11.mTimeBase = r3;
        r12 = r11.mParser;
        if (r12 == 0) goto L_0x0152;
    L_0x013f:
        r12 = r11.mDanmakuView;
        r12 = r12.isViewReady();
        if (r12 != 0) goto L_0x0148;
    L_0x0147:
        goto L_0x0152;
    L_0x0148:
        r12 = new com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.DrawHandler$1;
        r12.<init>();
        r11.prepare(r12);
        goto L_0x01f8;
    L_0x0152:
        r12 = 5;
        r11.sendEmptyMessageDelayed(r12, r1);
        goto L_0x01f8;
    L_0x0158:
        r12 = r11.mContext;
        r12 = r12.updateMethod;
        if (r12 != 0) goto L_0x0163;
    L_0x015e:
        r11.updateInChoreographer();
        goto L_0x01f8;
    L_0x0163:
        if (r12 != r6) goto L_0x016a;
    L_0x0165:
        r11.updateInNewThread();
        goto L_0x01f8;
    L_0x016a:
        if (r12 != r4) goto L_0x01f8;
    L_0x016c:
        r11.updateInCurrentThread();
        goto L_0x01f8;
    L_0x0171:
        r7 = r12.obj;
        r7 = (java.lang.Long) r7;
        if (r7 == 0) goto L_0x017e;
    L_0x0177:
        r7 = r7.longValue();
        r11.pausedPosition = r7;
        goto L_0x0182;
    L_0x017e:
        r7 = 0;
        r11.pausedPosition = r7;
    L_0x0182:
        r7 = 4;
        if (r0 != r7) goto L_0x01bb;
    L_0x0185:
        r11.quitFlag = r6;
        r11.quitUpdateThread();
        r12 = r12.obj;
        r12 = (java.lang.Long) r12;
        r7 = r12.longValue();
        r0 = r11.timer;
        r9 = r0.currMillisecond;
        r7 = r7 - r9;
        r9 = r11.mTimeBase;
        r9 = r9 - r7;
        r11.mTimeBase = r9;
        r7 = r12.longValue();
        r0.update(r7);
        r0 = r11.mContext;
        r0 = r0.mGlobalFlagValues;
        r0.updateMeasureFlag();
        r0 = r11.drawTask;
        if (r0 == 0) goto L_0x01b5;
    L_0x01ae:
        r7 = r12.longValue();
        r0.seek(r7);
    L_0x01b5:
        r7 = r12.longValue();
        r11.pausedPosition = r7;
    L_0x01bb:
        r12 = 7;
        r11.removeMessages(r12);
        r11.quitFlag = r5;
        r12 = r11.mReady;
        if (r12 == 0) goto L_0x01f5;
    L_0x01c5:
        r12 = r11.mRenderingState;
        r12.reset();
        r12 = r11.mDrawTimes;
        r12.clear();
        r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.SystemClock.uptimeMillis();
        r7 = r11.pausedPosition;
        r0 = r0 - r7;
        r11.mTimeBase = r0;
        r12 = r11.timer;
        r12.update(r7);
        r11.removeMessages(r3);
        r11.sendEmptyMessage(r4);
        r12 = r11.drawTask;
        r12.start();
        r11.notifyRendering();
        r11.mInSeekingAction = r5;
        r12 = r11.drawTask;
        if (r12 == 0) goto L_0x01f8;
    L_0x01f1:
        r12.onPlayStateChanged(r6);
        goto L_0x01f8;
    L_0x01f5:
        r11.sendEmptyMessageDelayed(r3, r1);
    L_0x01f8:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.DrawHandler.handleMessage(android.os.Message):void");
    }

    private synchronized void quitUpdateThread() {
        Thread thread = this.mThread;
        this.mThread = null;
        if (thread != null) {
            synchronized (this.drawTask) {
                this.drawTask.notifyAll();
            }
            thread.quit();
            try {
                thread.join(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void updateInCurrentThread() {
        if (!this.quitFlag) {
            long syncTimer = syncTimer(SystemClock.uptimeMillis());
            if (syncTimer >= 0 || this.mNonBlockModeEnable) {
                syncTimer = this.mDanmakuView.drawDanmakus();
                removeMessages(2);
                if (syncTimer > this.mCordonTime2) {
                    this.timer.add(syncTimer);
                    this.mDrawTimes.clear();
                }
                if (this.mDanmakusVisible) {
                    long j;
                    RenderingState renderingState = this.mRenderingState;
                    if (renderingState.nothingRendered && this.mIdleSleep) {
                        j = renderingState.endTime - this.timer.currMillisecond;
                        if (j > 500) {
                            waitRendering(j - 10);
                            return;
                        }
                    }
                    j = this.mFrameUpdateRate;
                    if (syncTimer < j) {
                        sendEmptyMessageDelayed(2, j - syncTimer);
                        return;
                    } else {
                        sendEmptyMessage(2);
                        return;
                    }
                }
                waitRendering(INDEFINITE_TIME);
                return;
            }
            removeMessages(2);
            sendEmptyMessageDelayed(2, 60 - syncTimer);
        }
    }

    private void updateInNewThread() {
        if (this.mThread == null) {
            this.mThread = new UpdateThread("DFM Update") {
                public void run() {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    while (!isQuited() && !DrawHandler.this.quitFlag) {
                        long uptimeMillis2 = SystemClock.uptimeMillis();
                        if (DrawHandler.this.mFrameUpdateRate - (SystemClock.uptimeMillis() - uptimeMillis) <= 1 || DrawHandler.this.mNonBlockModeEnable) {
                            uptimeMillis = DrawHandler.this.syncTimer(uptimeMillis2);
                            if (uptimeMillis >= 0 || DrawHandler.this.mNonBlockModeEnable) {
                                uptimeMillis = DrawHandler.this.mDanmakuView.drawDanmakus();
                                if (uptimeMillis > DrawHandler.this.mCordonTime2) {
                                    DrawHandler.this.timer.add(uptimeMillis);
                                    DrawHandler.this.mDrawTimes.clear();
                                }
                                if (!DrawHandler.this.mDanmakusVisible) {
                                    DrawHandler.this.waitRendering(DrawHandler.INDEFINITE_TIME);
                                } else if (DrawHandler.this.mRenderingState.nothingRendered && DrawHandler.this.mIdleSleep) {
                                    uptimeMillis = DrawHandler.this.mRenderingState.endTime - DrawHandler.this.timer.currMillisecond;
                                    if (uptimeMillis > 500) {
                                        DrawHandler.this.notifyRendering();
                                        DrawHandler.this.waitRendering(uptimeMillis - 10);
                                    }
                                }
                            } else {
                                SystemClock.sleep(60 - uptimeMillis);
                            }
                            uptimeMillis = uptimeMillis2;
                        } else {
                            SystemClock.sleep(1);
                        }
                    }
                }
            };
            this.mThread.start();
        }
    }

    @TargetApi(16)
    private void updateInChoreographer() {
        if (!this.quitFlag) {
            Choreographer.getInstance().postFrameCallback(this.mFrameCallback);
            if (syncTimer(SystemClock.uptimeMillis()) < 0) {
                removeMessages(2);
                return;
            }
            long drawDanmakus = this.mDanmakuView.drawDanmakus();
            removeMessages(2);
            if (drawDanmakus > this.mCordonTime2) {
                this.timer.add(drawDanmakus);
                this.mDrawTimes.clear();
            }
            if (this.mDanmakusVisible) {
                RenderingState renderingState = this.mRenderingState;
                if (renderingState.nothingRendered && this.mIdleSleep) {
                    drawDanmakus = renderingState.endTime - this.timer.currMillisecond;
                    if (drawDanmakus > 500) {
                        waitRendering(drawDanmakus - 10);
                    }
                }
                return;
            }
            waitRendering(INDEFINITE_TIME);
        }
    }

    private final long syncTimer(long j) {
        long j2 = 0;
        if (!this.mInSeekingAction) {
            if (!this.mInSyncAction) {
                this.mInSyncAction = true;
                j -= this.mTimeBase;
                if (this.mNonBlockModeEnable) {
                    j = this.mCallback;
                    if (j != null) {
                        j.updateTimer(this.timer);
                        j2 = this.timer.lastInterval();
                    }
                } else {
                    if (this.mDanmakusVisible && !this.mRenderingState.nothingRendered) {
                        if (!this.mInWaitingState) {
                            j -= this.timer.currMillisecond;
                            long max = Math.max(this.mFrameUpdateRate, getAverageRenderingTime());
                            if (j <= 2000) {
                                long j3 = this.mRenderingState.consumingTime;
                                long j4 = this.mCordonTime;
                                if (j3 <= j4) {
                                    if (max <= j4) {
                                        long j5 = this.mFrameUpdateRate;
                                        j5 = Math.min(this.mCordonTime, Math.max(j5, max + (j / j5)));
                                        long j6 = this.mLastDeltaTime;
                                        long j7 = j5 - j6;
                                        if (j7 > 3 && j7 < 8 && j6 >= this.mFrameUpdateRate && j6 <= this.mCordonTime) {
                                            j5 = j6;
                                        }
                                        j -= j5;
                                        this.mLastDeltaTime = j5;
                                        j2 = j5;
                                        this.mRemainingTime = j;
                                        this.timer.add(j2);
                                        j = this.mCallback;
                                        if (j != null) {
                                            j.updateTimer(this.timer);
                                        }
                                    }
                                }
                            }
                            long j8 = j;
                            j = 0;
                            j2 = j8;
                            this.mRemainingTime = j;
                            this.timer.add(j2);
                            j = this.mCallback;
                            if (j != null) {
                                j.updateTimer(this.timer);
                            }
                        }
                    }
                    this.timer.update(j);
                    this.mRemainingTime = 0;
                    j = this.mCallback;
                    if (j != null) {
                        j.updateTimer(this.timer);
                    }
                }
                this.mInSyncAction = 0;
            }
        }
        return j2;
    }

    private void syncTimerIfNeeded() {
        if (this.mInWaitingState) {
            syncTimer(SystemClock.uptimeMillis());
        }
    }

    private void initRenderingConfigs() {
        this.mCordonTime = Math.max(33, (long) (((float) 16) * 2.5f));
        this.mCordonTime2 = (long) (((float) this.mCordonTime) * 2.5f);
        this.mFrameUpdateRate = Math.max(16, 15);
        this.mThresholdTime = this.mFrameUpdateRate + 3;
    }

    private void prepare(final Runnable runnable) {
        if (this.drawTask == null) {
            this.drawTask = createDrawTask(this.mDanmakuView.isDanmakuDrawingCacheEnabled(), this.timer, this.mDanmakuView.getContext(), this.mDanmakuView.getViewWidth(), this.mDanmakuView.getViewHeight(), this.mDanmakuView.isHardwareAccelerated(), new TaskListener() {
                public void ready() {
                    DrawHandler.this.initRenderingConfigs();
                    runnable.run();
                }

                public void onDanmakuAdd(BaseDanmaku baseDanmaku) {
                    if (!baseDanmaku.isTimeOut()) {
                        long actualTime = baseDanmaku.getActualTime() - DrawHandler.this.getCurrentTime();
                        if (actualTime < DrawHandler.this.mContext.mDanmakuFactory.MAX_DANMAKU_DURATION && (DrawHandler.this.mInWaitingState != null || DrawHandler.this.mRenderingState.nothingRendered != null)) {
                            DrawHandler.this.notifyRendering();
                        } else if (actualTime > 0 && actualTime <= DrawHandler.this.mContext.mDanmakuFactory.MAX_DANMAKU_DURATION) {
                            DrawHandler.this.sendEmptyMessageDelayed(11, actualTime);
                        }
                    }
                }

                public void onDanmakuShown(BaseDanmaku baseDanmaku) {
                    if (DrawHandler.this.mCallback != null) {
                        DrawHandler.this.mCallback.danmakuShown(baseDanmaku);
                    }
                }

                public void onDanmakusDrawingFinished() {
                    if (DrawHandler.this.mCallback != null) {
                        DrawHandler.this.mCallback.drawingFinished();
                    }
                }

                public void onDanmakuConfigChanged() {
                    DrawHandler.this.redrawIfNeeded();
                }
            });
        } else {
            runnable.run();
        }
    }

    public boolean isPrepared() {
        return this.mReady;
    }

    private IDrawTask createDrawTask(boolean z, DanmakuTimer danmakuTimer, Context context, int i, int i2, boolean z2, TaskListener taskListener) {
        this.mDisp = this.mContext.getDisplayer();
        this.mDisp.setSize(i, i2);
        context = context.getResources().getDisplayMetrics();
        this.mDisp.setDensities(context.density, context.densityDpi, context.scaledDensity);
        this.mDisp.resetSlopPixel(this.mContext.scaleTextSize);
        this.mDisp.setHardwareAccelerated(z2);
        z = z ? new CacheManagingDrawTask(danmakuTimer, this.mContext, taskListener) : new DrawTask(danmakuTimer, this.mContext, taskListener);
        z.setParser(this.mParser);
        z.prepare();
        obtainMessage(10, Boolean.valueOf(null)).sendToTarget();
        return z;
    }

    public void seekTo(Long l) {
        this.mInSeekingAction = true;
        this.mDesireSeekingTime = l.longValue();
        removeMessages(2);
        removeMessages(3);
        removeMessages(4);
        obtainMessage(4, l).sendToTarget();
    }

    public void addDanmaku(BaseDanmaku baseDanmaku) {
        if (this.drawTask != null) {
            baseDanmaku.flags = this.mContext.mGlobalFlagValues;
            baseDanmaku.setTimer(this.timer);
            this.drawTask.addDanmaku(baseDanmaku);
            obtainMessage(11).sendToTarget();
        }
    }

    public void invalidateDanmaku(BaseDanmaku baseDanmaku, boolean z) {
        IDrawTask iDrawTask = this.drawTask;
        if (!(iDrawTask == null || baseDanmaku == null)) {
            iDrawTask.invalidateDanmaku(baseDanmaku, z);
        }
        redrawIfNeeded();
    }

    public void resume() {
        removeMessages(7);
        sendEmptyMessage(3);
    }

    public void prepare() {
        boolean z = false;
        this.mReady = false;
        if (VERSION.SDK_INT < 16) {
            DanmakuContext danmakuContext = this.mContext;
            if (danmakuContext.updateMethod == (byte) 0) {
                danmakuContext.updateMethod = (byte) 2;
            }
        }
        if (this.mContext.updateMethod == (byte) 0) {
            this.mFrameCallback = new FrameCallback();
        }
        if (this.mContext.updateMethod == (byte) 1) {
            z = true;
        }
        this.mUpdateInSeparateThread = z;
        sendEmptyMessage(5);
    }

    public void pause() {
        removeMessages(3);
        syncTimerIfNeeded();
        sendEmptyMessage(7);
    }

    public void showDanmakus(Long l) {
        if (!this.mDanmakusVisible) {
            this.mDanmakusVisible = true;
            removeMessages(8);
            removeMessages(9);
            obtainMessage(8, l).sendToTarget();
        }
    }

    public long hideDanmakus(boolean z) {
        if (!this.mDanmakusVisible) {
            return this.timer.currMillisecond;
        }
        this.mDanmakusVisible = false;
        removeMessages(8);
        removeMessages(9);
        obtainMessage(9, Boolean.valueOf(z)).sendToTarget();
        return this.timer.currMillisecond;
    }

    public void forceRender() {
        removeMessages(14);
        obtainMessage(14).sendToTarget();
    }

    public boolean getVisibility() {
        return this.mDanmakusVisible;
    }

    public RenderingState draw(Canvas canvas) {
        if (this.drawTask == null) {
            return this.mRenderingState;
        }
        if (!this.mInWaitingState) {
            AbsDanmakuSync absDanmakuSync = this.mContext.danmakuSync;
            if (absDanmakuSync != null) {
                boolean isSyncPlayingState = absDanmakuSync.isSyncPlayingState();
                if (isSyncPlayingState || !this.quitFlag) {
                    int syncState = absDanmakuSync.getSyncState();
                    if (syncState == 2) {
                        long j = this.timer.currMillisecond;
                        long uptimeMillis = absDanmakuSync.getUptimeMillis();
                        long j2 = uptimeMillis - j;
                        if (Math.abs(j2) > absDanmakuSync.getThresholdTimeMills()) {
                            if (isSyncPlayingState && this.quitFlag) {
                                resume();
                            }
                            this.drawTask.requestSync(j, uptimeMillis, j2);
                            this.timer.update(uptimeMillis);
                            this.mTimeBase -= j2;
                            this.mRemainingTime = 0;
                        }
                    } else if (syncState == 1 && isSyncPlayingState && !this.quitFlag) {
                        pause();
                    }
                }
            }
        }
        this.mDisp.setExtraData(canvas);
        this.mRenderingState.set(this.drawTask.draw(this.mDisp));
        recordRenderingTime();
        return this.mRenderingState;
    }

    private void redrawIfNeeded() {
        if (this.quitFlag && this.mDanmakusVisible) {
            removeMessages(12);
            sendEmptyMessageDelayed(12, 100);
        }
    }

    private void notifyRendering() {
        if (this.mInWaitingState) {
            IDrawTask iDrawTask = this.drawTask;
            if (iDrawTask != null) {
                iDrawTask.requestClear();
            }
            if (this.mUpdateInSeparateThread) {
                synchronized (this) {
                    this.mDrawTimes.clear();
                }
                synchronized (this.drawTask) {
                    this.drawTask.notifyAll();
                }
            } else {
                this.mDrawTimes.clear();
                removeMessages(2);
                sendEmptyMessage(2);
            }
            this.mInWaitingState = false;
        }
    }

    private void waitRendering(long j) {
        if (!isStop() && isPrepared()) {
            if (!this.mInSeekingAction) {
                this.mRenderingState.sysTime = SystemClock.uptimeMillis();
                this.mInWaitingState = true;
                if (this.mUpdateInSeparateThread) {
                    if (this.mThread != null) {
                        try {
                            synchronized (this.drawTask) {
                                if (j == INDEFINITE_TIME) {
                                    this.drawTask.wait();
                                } else {
                                    this.drawTask.wait(j);
                                }
                                sendEmptyMessage(11);
                            }
                        } catch (long j2) {
                            j2.printStackTrace();
                        }
                    }
                } else if (j2 == INDEFINITE_TIME) {
                    removeMessages(11);
                    removeMessages(2);
                } else {
                    removeMessages(11);
                    removeMessages(2);
                    sendEmptyMessageDelayed(11, j2);
                }
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized long getAverageRenderingTime() {
        /*
        r5 = this;
        monitor-enter(r5);
        r0 = r5.mDrawTimes;	 Catch:{ all -> 0x0031 }
        r0 = r0.size();	 Catch:{ all -> 0x0031 }
        r1 = 0;
        if (r0 > 0) goto L_0x000d;
    L_0x000b:
        monitor-exit(r5);
        return r1;
    L_0x000d:
        r3 = r5.mDrawTimes;	 Catch:{ all -> 0x0031 }
        r3 = r3.peekFirst();	 Catch:{ all -> 0x0031 }
        r3 = (java.lang.Long) r3;	 Catch:{ all -> 0x0031 }
        r4 = r5.mDrawTimes;	 Catch:{ all -> 0x0031 }
        r4 = r4.peekLast();	 Catch:{ all -> 0x0031 }
        r4 = (java.lang.Long) r4;	 Catch:{ all -> 0x0031 }
        if (r3 == 0) goto L_0x002f;
    L_0x001f:
        if (r4 != 0) goto L_0x0022;
    L_0x0021:
        goto L_0x002f;
    L_0x0022:
        r1 = r4.longValue();	 Catch:{ all -> 0x0031 }
        r3 = r3.longValue();	 Catch:{ all -> 0x0031 }
        r1 = r1 - r3;
        r3 = (long) r0;	 Catch:{ all -> 0x0031 }
        r1 = r1 / r3;
        monitor-exit(r5);
        return r1;
    L_0x002f:
        monitor-exit(r5);
        return r1;
    L_0x0031:
        r0 = move-exception;
        monitor-exit(r5);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.DrawHandler.getAverageRenderingTime():long");
    }

    private synchronized void recordRenderingTime() {
        this.mDrawTimes.addLast(Long.valueOf(SystemClock.uptimeMillis()));
        if (this.mDrawTimes.size() > 500) {
            this.mDrawTimes.removeFirst();
        }
    }

    public IDisplayer getDisplayer() {
        return this.mDisp;
    }

    public void notifyDispSizeChanged(int i, int i2) {
        IDisplayer iDisplayer = this.mDisp;
        if (iDisplayer != null) {
            if (!(iDisplayer.getWidth() == i && this.mDisp.getHeight() == i2)) {
                this.mDisp.setSize(i, i2);
                obtainMessage(10, Boolean.valueOf(1)).sendToTarget();
            }
        }
    }

    public void removeAllDanmakus(boolean z) {
        IDrawTask iDrawTask = this.drawTask;
        if (iDrawTask != null) {
            iDrawTask.removeAllDanmakus(z);
        }
    }

    public void removeAllLiveDanmakus() {
        IDrawTask iDrawTask = this.drawTask;
        if (iDrawTask != null) {
            iDrawTask.removeAllLiveDanmakus();
        }
    }

    public IDanmakus getCurrentVisibleDanmakus() {
        IDrawTask iDrawTask = this.drawTask;
        return iDrawTask != null ? iDrawTask.getVisibleDanmakusOnTime(getCurrentTime()) : null;
    }

    public long getCurrentTime() {
        if (!this.mReady) {
            return 0;
        }
        if (this.mInSeekingAction) {
            return this.mDesireSeekingTime;
        }
        long uptimeMillis;
        long j;
        if (!this.quitFlag) {
            if (this.mInWaitingState) {
                uptimeMillis = SystemClock.uptimeMillis();
                j = this.mTimeBase;
                return uptimeMillis - j;
            }
        }
        uptimeMillis = this.timer.currMillisecond;
        j = this.mRemainingTime;
        return uptimeMillis - j;
    }

    public void clearDanmakusOnScreen() {
        obtainMessage(13).sendToTarget();
    }

    public DanmakuContext getConfig() {
        return this.mContext;
    }
}
