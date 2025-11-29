package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.IDrawTask.TaskListener;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AbsDisplayer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.DanmakuTimer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.ICacheManager;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus.Consumer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus.DefaultConsumer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDrawingCache;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext.DanmakuConfigTag;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.Danmakus;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DrawingCache;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DrawingCachePoolManager;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.objectpool.Pool;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.objectpool.Pools;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.BaseDanmakuParser;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.renderer.IRenderer.RenderingState;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.DanmakuUtils;
import com.slzhibo.library.ui.view.widget.danmu.tv.cjump.jni.NativeBitmapFactory;

public class CacheManagingDrawTask extends DrawTask {
    private static final int MAX_CACHE_SCREEN_SIZE = 3;
    private CacheManager mCacheManager;
    private DanmakuTimer mCacheTimer;
    private final Object mDrawingNotify = new Object();
    private int mMaxCacheSize = 2;
    private int mRemaininCacheCount;

    public class CacheManager implements ICacheManager {
        public static final byte RESULT_FAILED = (byte) 1;
        public static final byte RESULT_FAILED_OVERSIZE = (byte) 2;
        public static final byte RESULT_SUCCESS = (byte) 0;
        private static final String TAG = "CacheManager";
        Pool<DrawingCache> mCachePool = Pools.finitePool(this.mCachePoolManager, 800);
        DrawingCachePoolManager mCachePoolManager = new DrawingCachePoolManager();
        Danmakus mCaches = new Danmakus();
        private boolean mEndFlag = false;
        private CacheHandler mHandler;
        private int mMaxSize;
        private int mRealSize = 0;
        private int mScreenSize = 3;
        public HandlerThread mThread;

        public class CacheHandler extends Handler {
            public static final int ADD_DANMAKU = 2;
            public static final int BUILD_CACHES = 3;
            public static final int CLEAR_ALL_CACHES = 7;
            public static final int CLEAR_OUTSIDE_CACHES = 8;
            public static final int CLEAR_OUTSIDE_CACHES_AND_RESET = 9;
            public static final int CLEAR_TIMEOUT_CACHES = 4;
            public static final int DISABLE_CANCEL_FLAG = 18;
            public static final int DISPATCH_ACTIONS = 16;
            private static final int PREPARE = 1;
            public static final int QUIT = 6;
            public static final int REBUILD_CACHE = 17;
            public static final int SEEK = 5;
            private boolean mCancelFlag;
            private boolean mIsPlayerPause;
            private boolean mPause;
            private boolean mSeekedFlag;

            public boolean createCache(com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku r1) {
                /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.CacheHandler.createCache(com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku):boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:256)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:256)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
                /*
                r0 = this;
                r0 = r7.isMeasured();
                r1 = 1;
                if (r0 != 0) goto L_0x0010;
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;
                r0 = r0.mDisp;
                r7.measure(r0, r1);
                r0 = 0;
                r2 = 0;
                r3 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;
                r3 = r3.mCachePool;
                r3 = r3.acquire();
                r3 = (com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DrawingCache) r3;
                r4 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;
                r4 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;
                r4 = r4.mDisp;
                r5 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;
                r5 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;
                r5 = r5.mContext;
                r5 = r5.cachingPolicy;
                r5 = r5.bitsPerPixelOfCache;
                r3 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.DanmakuUtils.buildDanmakuDrawingCache(r7, r4, r3, r5);
                r7.cache = r3;
                return r1;
                goto L_0x0038;
                goto L_0x0045;
            L_0x0037:
                r3 = r2;
                if (r3 == 0) goto L_0x0041;
                r1 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;
                r1 = r1.mCachePool;
                r1.release(r3);
                r7.cache = r2;
                return r0;
            L_0x0044:
                r3 = r2;
                if (r3 == 0) goto L_0x004e;
                r1 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;
                r1 = r1.mCachePool;
                r1.release(r3);
                r7.cache = r2;
                return r0;
                */
                throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.CacheHandler.createCache(com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku):boolean");
            }

            public CacheHandler(Looper looper) {
                super(looper);
            }

            public void requestCancelCaching() {
                this.mCancelFlag = true;
            }

            public void handleMessage(Message message) {
                long longValue;
                int i = message.what;
                int i2 = 0;
                DrawTask drawTask;
                switch (i) {
                    case 1:
                        CacheManager.this.evictAllNotInScreen();
                        while (i2 < 300) {
                            CacheManager.this.mCachePool.release(new DrawingCache());
                            i2++;
                        }
                        break;
                    case 2:
                        addDanmakuAndBuildCache((BaseDanmaku) message.obj);
                        break;
                    case 3:
                        removeMessages(3);
                        message = CacheManagingDrawTask.this;
                        message = ((message.mTaskListener == null || message.mReadyState != null) && this.mSeekedFlag == null) ? null : true;
                        prepareCaches(message);
                        if (message != null) {
                            this.mSeekedFlag = false;
                        }
                        message = CacheManagingDrawTask.this;
                        TaskListener taskListener = message.mTaskListener;
                        if (taskListener != null && message.mReadyState == null) {
                            taskListener.ready();
                            CacheManagingDrawTask.this.mReadyState = true;
                            break;
                        }
                        break;
                    case 4:
                        CacheManager.this.clearTimeOutCaches();
                        break;
                    case 5:
                        Long l = (Long) message.obj;
                        if (l != null) {
                            longValue = l.longValue();
                            long j = CacheManagingDrawTask.this.mCacheTimer.currMillisecond;
                            CacheManagingDrawTask.this.mCacheTimer.update(longValue);
                            this.mSeekedFlag = true;
                            long firstCacheTime = CacheManager.this.getFirstCacheTime();
                            if (longValue <= j) {
                                firstCacheTime -= longValue;
                                message = CacheManager.this;
                                if (firstCacheTime <= CacheManagingDrawTask.this.mContext.mDanmakuFactory.MAX_DANMAKU_DURATION) {
                                    message.clearTimeOutCaches();
                                    prepareCaches(true);
                                    resume();
                                    break;
                                }
                            }
                            CacheManager.this.evictAllNotInScreen();
                            prepareCaches(true);
                            resume();
                        }
                        break;
                    case 6:
                        removeCallbacksAndMessages(null);
                        this.mPause = true;
                        CacheManager.this.evictAll();
                        CacheManager.this.clearCachePool();
                        getLooper().quit();
                        break;
                    case 7:
                        CacheManager.this.evictAll();
                        message = CacheManagingDrawTask.this.mCacheTimer;
                        drawTask = CacheManagingDrawTask.this;
                        message.update(drawTask.mTimer.currMillisecond - drawTask.mContext.mDanmakuFactory.MAX_DANMAKU_DURATION);
                        this.mSeekedFlag = true;
                        break;
                    case 8:
                        CacheManager.this.evictAllNotInScreen();
                        CacheManagingDrawTask.this.mCacheTimer.update(CacheManagingDrawTask.this.mTimer.currMillisecond);
                        break;
                    case 9:
                        CacheManager.this.evictAllNotInScreen();
                        CacheManagingDrawTask.this.mCacheTimer.update(CacheManagingDrawTask.this.mTimer.currMillisecond);
                        CacheManagingDrawTask.this.requestClear();
                        break;
                    default:
                        switch (i) {
                            case 16:
                                break;
                            case 17:
                                BaseDanmaku baseDanmaku = (BaseDanmaku) message.obj;
                                if (baseDanmaku != null) {
                                    IDrawingCache drawingCache = baseDanmaku.getDrawingCache();
                                    if (((baseDanmaku.requestFlags & 1) != 0 ? 1 : null) != null || drawingCache == null || drawingCache.get() == null || drawingCache.hasReferences()) {
                                        if (!baseDanmaku.isLive) {
                                            if (drawingCache != null && drawingCache.hasReferences()) {
                                                drawingCache.destroy();
                                            }
                                            CacheManager.this.entryRemoved(true, baseDanmaku, null);
                                            addDanmakuAndBuildCache(baseDanmaku);
                                            break;
                                        }
                                        CacheManager.this.clearCache(baseDanmaku);
                                        createCache(baseDanmaku);
                                        break;
                                    }
                                    drawTask = CacheManagingDrawTask.this;
                                    baseDanmaku.cache = DanmakuUtils.buildDanmakuDrawingCache(baseDanmaku, drawTask.mDisp, (DrawingCache) baseDanmaku.cache, drawTask.mContext.cachingPolicy.bitsPerPixelOfCache);
                                    CacheManager.this.push(baseDanmaku, 0, true);
                                    return;
                                }
                                break;
                            case 18:
                                this.mCancelFlag = false;
                                break;
                            default:
                                break;
                        }
                }
                longValue = dispatchAction();
                if (longValue <= 0) {
                    longValue = CacheManagingDrawTask.this.mContext.mDanmakuFactory.MAX_DANMAKU_DURATION / 2;
                }
                sendEmptyMessageDelayed(16, longValue);
            }

            private long dispatchAction() {
                long j = CacheManagingDrawTask.this.mCacheTimer.currMillisecond;
                CacheManager cacheManager = CacheManager.this;
                DrawTask drawTask = CacheManagingDrawTask.this;
                long j2 = drawTask.mTimer.currMillisecond;
                DanmakuContext danmakuContext = drawTask.mContext;
                if (j <= j2 - danmakuContext.mDanmakuFactory.MAX_DANMAKU_DURATION) {
                    if (danmakuContext.cachingPolicy.periodOfRecycle != -1) {
                        cacheManager.evictAllNotInScreen();
                    }
                    CacheManagingDrawTask.this.mCacheTimer.update(CacheManagingDrawTask.this.mTimer.currMillisecond);
                    sendEmptyMessage(3);
                    return 0;
                }
                float poolPercent = cacheManager.getPoolPercent();
                BaseDanmaku first = CacheManager.this.mCaches.first();
                long actualTime = first != null ? first.getActualTime() - CacheManagingDrawTask.this.mTimer.currMillisecond : 0;
                DrawTask drawTask2 = CacheManagingDrawTask.this;
                long j3 = drawTask2.mContext.mDanmakuFactory.MAX_DANMAKU_DURATION;
                long j4 = 2 * j3;
                if (poolPercent < 0.6f && actualTime > j3) {
                    drawTask2.mCacheTimer.update(CacheManagingDrawTask.this.mTimer.currMillisecond);
                    removeMessages(3);
                    sendEmptyMessage(3);
                    return 0;
                } else if (poolPercent > 0.4f && actualTime < (-j4)) {
                    removeMessages(4);
                    sendEmptyMessage(4);
                    return 0;
                } else if (poolPercent >= 0.9f) {
                    return 0;
                } else {
                    actualTime = CacheManagingDrawTask.this.mCacheTimer.currMillisecond - CacheManagingDrawTask.this.mTimer.currMillisecond;
                    if (first != null && first.isTimeOut()) {
                        DrawTask drawTask3 = CacheManagingDrawTask.this;
                        if (actualTime < (-drawTask3.mContext.mDanmakuFactory.MAX_DANMAKU_DURATION)) {
                            drawTask3.mCacheTimer.update(CacheManagingDrawTask.this.mTimer.currMillisecond);
                            sendEmptyMessage(8);
                            sendEmptyMessage(3);
                            return 0;
                        }
                    }
                    if (actualTime > j4) {
                        return 0;
                    }
                    removeMessages(3);
                    sendEmptyMessage(3);
                    return 0;
                }
            }

            private void releaseDanmakuCache(BaseDanmaku baseDanmaku, DrawingCache drawingCache) {
                if (drawingCache == null) {
                    drawingCache = baseDanmaku.cache;
                }
                baseDanmaku.cache = null;
                if (drawingCache != null) {
                    drawingCache.destroy();
                    CacheManager.this.mCachePool.release(drawingCache);
                }
            }

            private void preMeasure() {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                /*
                r7 = this;
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ Exception -> 0x002d }
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;	 Catch:{ Exception -> 0x002d }
                r0 = r0.mTimer;	 Catch:{ Exception -> 0x002d }
                r0 = r0.currMillisecond;	 Catch:{ Exception -> 0x002d }
                r2 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ Exception -> 0x002d }
                r2 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;	 Catch:{ Exception -> 0x002d }
                r2 = r2.mContext;	 Catch:{ Exception -> 0x002d }
                r2 = r2.mDanmakuFactory;	 Catch:{ Exception -> 0x002d }
                r2 = r2.MAX_DANMAKU_DURATION;	 Catch:{ Exception -> 0x002d }
                r4 = 2;	 Catch:{ Exception -> 0x002d }
                r2 = r2 * r4;	 Catch:{ Exception -> 0x002d }
                r2 = r2 + r0;	 Catch:{ Exception -> 0x002d }
                r4 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ Exception -> 0x002d }
                r4 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;	 Catch:{ Exception -> 0x002d }
                r4 = r4.danmakuList;	 Catch:{ Exception -> 0x002d }
                r5 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ Exception -> 0x002d }
                r5 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;	 Catch:{ Exception -> 0x002d }
                r5 = r5.mContext;	 Catch:{ Exception -> 0x002d }
                r5 = r5.mDanmakuFactory;	 Catch:{ Exception -> 0x002d }
                r5 = r5.MAX_DANMAKU_DURATION;	 Catch:{ Exception -> 0x002d }
                r0 = r0 - r5;	 Catch:{ Exception -> 0x002d }
                r0 = r4.subnew(r0, r2);	 Catch:{ Exception -> 0x002d }
                goto L_0x002e;
            L_0x002d:
                r0 = 0;
            L_0x002e:
                if (r0 == 0) goto L_0x003f;
            L_0x0030:
                r1 = r0.isEmpty();
                if (r1 == 0) goto L_0x0037;
            L_0x0036:
                goto L_0x003f;
            L_0x0037:
                r1 = new com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask$CacheManager$CacheHandler$1;
                r1.<init>();
                r0.forEach(r1);
            L_0x003f:
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.CacheHandler.preMeasure():void");
            }

            private long prepareCaches(boolean r20) {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                /*
                r19 = this;
                r11 = r19;
                r19.preMeasure();
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;
                r0 = r0.mCacheTimer;
                r0 = r0.currMillisecond;
                r2 = 30;
                r5 = r0 - r2;
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;
                r1 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;
                r1 = r1.mContext;
                r1 = r1.mDanmakuFactory;
                r7 = r1.MAX_DANMAKU_DURATION;
                r0 = r0.mScreenSize;
                r0 = (long) r0;
                r7 = r7 * r0;
                r12 = r5 + r7;
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;
                r0 = r0.mTimer;
                r0 = r0.currMillisecond;
                r7 = 0;
                r4 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1));
                if (r4 >= 0) goto L_0x0035;
            L_0x0034:
                return r7;
            L_0x0035:
                r14 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.SystemClock.uptimeMillis();
                r0 = 0;
                r1 = 0;
                r4 = 0;
            L_0x003c:
                r9 = 10;
                r16 = 1;
                r2 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ Exception -> 0x0050 }
                r2 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;	 Catch:{ Exception -> 0x0050 }
                r2 = r2.danmakuList;	 Catch:{ Exception -> 0x0050 }
                r0 = r2.subnew(r5, r12);	 Catch:{ Exception -> 0x0050 }
                r18 = r4;
                r4 = r0;
                r0 = r18;
                goto L_0x0055;
            L_0x0050:
                com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.SystemClock.sleep(r9);
                r4 = r0;
                r0 = 1;
            L_0x0055:
                r1 = r1 + 1;
                r2 = 3;
                if (r1 >= r2) goto L_0x0067;
            L_0x005a:
                if (r4 != 0) goto L_0x0067;
            L_0x005c:
                if (r0 != 0) goto L_0x005f;
            L_0x005e:
                goto L_0x0067;
            L_0x005f:
                r2 = 30;
                r18 = r4;
                r4 = r0;
                r0 = r18;
                goto L_0x003c;
            L_0x0067:
                if (r4 != 0) goto L_0x0075;
            L_0x0069:
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;
                r0 = r0.mCacheTimer;
                r0.update(r12);
                return r7;
            L_0x0075:
                r0 = r4.first();
                r2 = r4.last();
                if (r0 == 0) goto L_0x00d8;
            L_0x007f:
                if (r2 != 0) goto L_0x0082;
            L_0x0081:
                goto L_0x00d8;
            L_0x0082:
                r0 = r0.getActualTime();
                r3 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;
                r3 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;
                r9 = r3.mTimer;
                r9 = r9.currMillisecond;
                r0 = r0 - r9;
                r9 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1));
                if (r9 >= 0) goto L_0x0096;
            L_0x0093:
                r0 = 30;
                goto L_0x00a4;
            L_0x0096:
                r9 = 10;
                r0 = r0 * r9;
                r3 = r3.mContext;
                r3 = r3.mDanmakuFactory;
                r9 = r3.MAX_DANMAKU_DURATION;
                r0 = r0 / r9;
                r9 = 30;
                r0 = r0 + r9;
            L_0x00a4:
                r9 = 100;
                r0 = java.lang.Math.min(r9, r0);
                if (r20 == 0) goto L_0x00ad;
            L_0x00ac:
                goto L_0x00ae;
            L_0x00ad:
                r7 = r0;
            L_0x00ae:
                r9 = r4.size();
                r10 = new com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask$CacheManager$CacheHandler$2;
                r0 = r10;
                r1 = r19;
                r3 = r20;
                r16 = r12;
                r12 = r4;
                r4 = r9;
                r13 = r10;
                r9 = r14;
                r0.<init>(r2, r3, r4, r5, r7, r9);
                r12.forEach(r13);
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.SystemClock.uptimeMillis();
                r0 = r0 - r14;
                r2 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;
                r2 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;
                r2 = r2.mCacheTimer;
                r5 = r16;
                r2.update(r5);
                return r0;
            L_0x00d8:
                r5 = r12;
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;
                r0 = r0.mCacheTimer;
                r0.update(r5);
                return r7;
                */
                throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.CacheHandler.prepareCaches(boolean):long");
            }

            private byte buildCache(com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku r7, boolean r8) {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                /*
                r6 = this;
                r0 = r7.isMeasured();
                r1 = 1;
                if (r0 != 0) goto L_0x0010;
            L_0x0007:
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;
                r0 = r0.mDisp;
                r7.measure(r0, r1);
            L_0x0010:
                r0 = 0;
                r2 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r3 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r3 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r3 = r3.mContext;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r3 = r3.cachingPolicy;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r3 = r3.maxTimesOfStrictReusableFinds;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r2 = r2.findReusableCache(r7, r1, r3);	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                if (r2 == 0) goto L_0x0028;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
            L_0x0023:
                r2 = r2.cache;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r2 = (com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DrawingCache) r2;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                goto L_0x0029;
            L_0x0028:
                r2 = r0;
            L_0x0029:
                r3 = 0;
                if (r2 == 0) goto L_0x003d;
            L_0x002c:
                r2.increaseReference();	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r7.cache = r2;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r0 = r0.mCacheManager;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r0.push(r7, r3, r8);	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                return r3;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
            L_0x003d:
                r4 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r5 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r5 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r5 = r5.mContext;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r5 = r5.cachingPolicy;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r5 = r5.maxTimesOfReusableFinds;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r4 = r4.findReusableCache(r7, r3, r5);	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                if (r4 == 0) goto L_0x0054;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
            L_0x004f:
                r5 = r4.cache;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r5 = (com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DrawingCache) r5;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r2 = r5;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
            L_0x0054:
                if (r2 == 0) goto L_0x007a;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
            L_0x0056:
                r4.cache = r0;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r0 = r0.mDisp;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r4 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r4 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r4 = r4.mContext;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r4 = r4.cachingPolicy;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r4 = r4.bitsPerPixelOfCache;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.DanmakuUtils.buildDanmakuDrawingCache(r7, r0, r2, r4);	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r7.cache = r0;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r2 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r2 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r2 = r2.mCacheManager;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r2.push(r7, r3, r8);	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                return r3;
            L_0x007a:
                r0 = r7.paintWidth;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r0 = (int) r0;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r4 = r7.paintHeight;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r4 = (int) r4;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r5 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r5 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r5 = r5.mContext;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r5 = r5.cachingPolicy;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r5 = r5.bitsPerPixelOfCache;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r5 = r5 / 8;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.DanmakuUtils.getCacheSize(r0, r4, r5);	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r4 = r0 * 2;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r5 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r5 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r5 = r5.mMaxCacheSize;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                if (r4 <= r5) goto L_0x009d;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
            L_0x009c:
                return r1;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
            L_0x009d:
                if (r8 != 0) goto L_0x00ba;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
            L_0x009f:
                r4 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r4 = r4.mRealSize;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r4 = r4 + r0;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r5 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r5 = r5.mMaxSize;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                if (r4 <= r5) goto L_0x00ba;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
            L_0x00ae:
                r8 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r8 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r8 = r8.mCacheManager;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r8.clearTimeOutAndFilteredCaches(r0, r3);	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                return r1;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
            L_0x00ba:
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r0 = r0.mCachePool;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r0 = r0.acquire();	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r0 = (com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DrawingCache) r0;	 Catch:{ OutOfMemoryError -> 0x00fa, Exception -> 0x00f5 }
                r2 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r2 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r2 = r2.mDisp;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r3 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r3 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r3 = r3.mContext;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r3 = r3.cachingPolicy;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r3 = r3.bitsPerPixelOfCache;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r0 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.DanmakuUtils.buildDanmakuDrawingCache(r7, r2, r0, r3);	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r7.cache = r0;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r2 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r2 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.this;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r2 = r2.mCacheManager;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r3 = com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.this;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r3 = r3.sizeOf(r7);	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                r8 = r2.push(r7, r3, r8);	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
                if (r8 != 0) goto L_0x00f1;	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
            L_0x00ee:
                r6.releaseDanmakuCache(r7, r0);	 Catch:{ OutOfMemoryError -> 0x00f9, Exception -> 0x00f4 }
            L_0x00f1:
                r7 = r8 ^ 1;
                return r7;
            L_0x00f4:
                r2 = r0;
            L_0x00f5:
                r6.releaseDanmakuCache(r7, r2);
                return r1;
            L_0x00f9:
                r2 = r0;
            L_0x00fa:
                r6.releaseDanmakuCache(r7, r2);
                return r1;
                */
                throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.CacheManagingDrawTask.CacheManager.CacheHandler.buildCache(com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku, boolean):byte");
            }

            private final void addDanmakuAndBuildCache(BaseDanmaku baseDanmaku) {
                if (!baseDanmaku.isTimeOut()) {
                    if (baseDanmaku.getActualTime() <= CacheManagingDrawTask.this.mCacheTimer.currMillisecond + CacheManagingDrawTask.this.mContext.mDanmakuFactory.MAX_DANMAKU_DURATION || baseDanmaku.isLive) {
                        if (baseDanmaku.priority != (byte) 0 || !baseDanmaku.isFiltered()) {
                            IDrawingCache drawingCache = baseDanmaku.getDrawingCache();
                            if (drawingCache == null || drawingCache.get() == null) {
                                buildCache(baseDanmaku, true);
                            }
                        }
                    }
                }
            }

            public void begin() {
                sendEmptyMessage(1);
                sendEmptyMessageDelayed(4, CacheManagingDrawTask.this.mContext.mDanmakuFactory.MAX_DANMAKU_DURATION);
            }

            public void pause() {
                this.mPause = true;
                sendEmptyMessage(6);
            }

            public void resume() {
                sendEmptyMessage(18);
                this.mPause = false;
                removeMessages(16);
                sendEmptyMessage(16);
                sendEmptyMessageDelayed(4, CacheManagingDrawTask.this.mContext.mDanmakuFactory.MAX_DANMAKU_DURATION);
            }

            public boolean isPause() {
                return this.mPause;
            }

            public void requestBuildCacheAndDraw(long j) {
                removeMessages(3);
                this.mSeekedFlag = true;
                sendEmptyMessage(18);
                CacheManagingDrawTask.this.mCacheTimer.update(CacheManagingDrawTask.this.mTimer.currMillisecond + j);
                sendEmptyMessage(3);
            }

            public void onPlayStateChanged(boolean z) {
                this.mIsPlayerPause = z ^ 1;
            }
        }

        public CacheManager(int i, int i2) {
            this.mMaxSize = i;
            this.mScreenSize = i2;
        }

        public void seek(long j) {
            CacheHandler cacheHandler = this.mHandler;
            if (cacheHandler != null) {
                cacheHandler.requestCancelCaching();
                this.mHandler.removeMessages(3);
                this.mHandler.obtainMessage(5, Long.valueOf(j)).sendToTarget();
            }
        }

        public void addDanmaku(BaseDanmaku baseDanmaku) {
            if (this.mHandler != null) {
                if (baseDanmaku.isLive && baseDanmaku.forceBuildCacheInSameThread) {
                    if (!baseDanmaku.isTimeOut()) {
                        this.mHandler.createCache(baseDanmaku);
                    }
                    return;
                }
                this.mHandler.obtainMessage(2, baseDanmaku).sendToTarget();
            }
        }

        public void invalidateDanmaku(BaseDanmaku baseDanmaku, boolean z) {
            z = this.mHandler;
            if (z) {
                z.requestCancelCaching();
                this.mHandler.obtainMessage(17, baseDanmaku).sendToTarget();
                this.mHandler.sendEmptyMessage(true);
                requestBuild(null);
            }
        }

        public void begin() {
            this.mEndFlag = false;
            if (this.mThread == null) {
                this.mThread = new HandlerThread("DFM Cache-Building Thread");
                this.mThread.start();
            }
            if (this.mHandler == null) {
                this.mHandler = new CacheHandler(this.mThread.getLooper());
            }
            this.mHandler.begin();
        }

        public void end() {
            this.mEndFlag = true;
            synchronized (CacheManagingDrawTask.this.mDrawingNotify) {
                CacheManagingDrawTask.this.mDrawingNotify.notifyAll();
            }
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.mHandler.pause();
                this.mHandler = null;
            }
            HandlerThread handlerThread = this.mThread;
            if (handlerThread != null) {
                try {
                    handlerThread.join();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                this.mThread.quit();
                this.mThread = null;
            }
        }

        public void resume() {
            CacheHandler cacheHandler = this.mHandler;
            if (cacheHandler != null) {
                cacheHandler.resume();
            } else {
                begin();
            }
        }

        public void onPlayStateChanged(int i) {
            CacheHandler cacheHandler = this.mHandler;
            if (cacheHandler != null) {
                boolean z = true;
                if (i != 1) {
                    z = false;
                }
                cacheHandler.onPlayStateChanged(z);
            }
        }

        public float getPoolPercent() {
            int i = this.mMaxSize;
            if (i == 0) {
                return 0.0f;
            }
            return ((float) this.mRealSize) / ((float) i);
        }

        public boolean isPoolFull() {
            return this.mRealSize + 5120 >= this.mMaxSize;
        }

        private void evictAll() {
            Danmakus danmakus = this.mCaches;
            if (danmakus != null) {
                danmakus.forEach(new DefaultConsumer<BaseDanmaku>() {
                    public int accept(BaseDanmaku baseDanmaku) {
                        CacheManager.this.entryRemoved(true, baseDanmaku, null);
                        return null;
                    }
                });
                this.mCaches.clear();
            }
            this.mRealSize = 0;
        }

        private void evictAllNotInScreen() {
            Danmakus danmakus = this.mCaches;
            if (danmakus != null) {
                danmakus.forEach(new DefaultConsumer<BaseDanmaku>() {
                    public int accept(BaseDanmaku baseDanmaku) {
                        if (!baseDanmaku.isOutside()) {
                            return null;
                        }
                        CacheManager.this.entryRemoved(true, baseDanmaku, null);
                        return 2;
                    }
                });
            }
        }

        protected void entryRemoved(boolean z, BaseDanmaku baseDanmaku, BaseDanmaku baseDanmaku2) {
            z = baseDanmaku.getDrawingCache();
            if (z) {
                long clearCache = clearCache(baseDanmaku);
                if (baseDanmaku.isTimeOut() != null) {
                    CacheManagingDrawTask.this.mContext.getDisplayer().getCacheStuffer().releaseResource(baseDanmaku);
                }
                if (clearCache > null) {
                    this.mRealSize = (int) (((long) this.mRealSize) - clearCache);
                    this.mCachePool.release((DrawingCache) z);
                }
            }
        }

        private long clearCache(BaseDanmaku baseDanmaku) {
            IDrawingCache iDrawingCache = baseDanmaku.cache;
            if (iDrawingCache == null) {
                return 0;
            }
            if (iDrawingCache.hasReferences()) {
                iDrawingCache.decreaseReference();
                baseDanmaku.cache = null;
                return 0;
            }
            long sizeOf = (long) sizeOf(baseDanmaku);
            iDrawingCache.destroy();
            baseDanmaku.cache = null;
            return sizeOf;
        }

        protected int sizeOf(BaseDanmaku baseDanmaku) {
            IDrawingCache iDrawingCache = baseDanmaku.cache;
            return (iDrawingCache == null || iDrawingCache.hasReferences()) ? null : baseDanmaku.cache.size();
        }

        private void clearCachePool() {
            while (true) {
                DrawingCache drawingCache = (DrawingCache) this.mCachePool.acquire();
                if (drawingCache != null) {
                    drawingCache.destroy();
                } else {
                    return;
                }
            }
        }

        private boolean push(BaseDanmaku baseDanmaku, int i, boolean z) {
            if (i > 0) {
                clearTimeOutAndFilteredCaches(i, z);
            }
            this.mCaches.addItem(baseDanmaku);
            this.mRealSize += i;
            return true;
        }

        private void clearTimeOutCaches() {
            this.mCaches.forEach(new DefaultConsumer<BaseDanmaku>() {
                public int accept(BaseDanmaku baseDanmaku) {
                    if (!baseDanmaku.isTimeOut()) {
                        return 1;
                    }
                    IDrawingCache iDrawingCache = baseDanmaku.cache;
                    if (CacheManagingDrawTask.this.mContext.cachingPolicy.periodOfRecycle == -1 && iDrawingCache != null && !iDrawingCache.hasReferences() && ((float) iDrawingCache.size()) / ((float) CacheManagingDrawTask.this.mMaxCacheSize) < CacheManagingDrawTask.this.mContext.cachingPolicy.forceRecyleThreshold) {
                        return 0;
                    }
                    if (!CacheManager.this.mEndFlag) {
                        synchronized (CacheManagingDrawTask.this.mDrawingNotify) {
                            try {
                                CacheManagingDrawTask.this.mDrawingNotify.wait(30);
                            } catch (BaseDanmaku baseDanmaku2) {
                                baseDanmaku2.printStackTrace();
                                return 1;
                            }
                        }
                    }
                    CacheManager.this.entryRemoved(false, baseDanmaku2, null);
                    return 2;
                }
            });
        }

        private BaseDanmaku findReusableCache(BaseDanmaku baseDanmaku, boolean z, int i) {
            final int slopPixel = (!z ? CacheManagingDrawTask.this.mDisp.getSlopPixel() * 2 : 0) + CacheManagingDrawTask.this.mContext.cachingPolicy.reusableOffsetPixel;
            final int i2 = i;
            final BaseDanmaku baseDanmaku2 = baseDanmaku;
            final boolean z2 = z;
            Consumer anonymousClass4 = new Consumer<BaseDanmaku, BaseDanmaku>() {
                int count = null;
                BaseDanmaku mResult;

                public BaseDanmaku result() {
                    return this.mResult;
                }

                public int accept(BaseDanmaku baseDanmaku) {
                    int i = this.count;
                    this.count = i + 1;
                    if (i >= i2) {
                        return 1;
                    }
                    IDrawingCache drawingCache = baseDanmaku.getDrawingCache();
                    if (drawingCache != null) {
                        if (drawingCache.get() != null) {
                            float f = baseDanmaku.paintWidth;
                            BaseDanmaku baseDanmaku2 = baseDanmaku2;
                            if (f == baseDanmaku2.paintWidth && baseDanmaku.paintHeight == baseDanmaku2.paintHeight && baseDanmaku.underlineColor == baseDanmaku2.underlineColor && baseDanmaku.borderColor == baseDanmaku2.borderColor && baseDanmaku.textColor == baseDanmaku2.textColor && baseDanmaku.text.equals(baseDanmaku2.text) && baseDanmaku.tag == baseDanmaku2.tag) {
                                this.mResult = baseDanmaku;
                                return 1;
                            } else if (z2) {
                                return 0;
                            } else {
                                if (!baseDanmaku.isTimeOut()) {
                                    return 1;
                                }
                                if (drawingCache.hasReferences()) {
                                    return 0;
                                }
                                f = ((float) drawingCache.width()) - baseDanmaku2.paintWidth;
                                float height = ((float) drawingCache.height()) - baseDanmaku2.paintHeight;
                                if (f >= 0.0f) {
                                    int i2 = slopPixel;
                                    if (f <= ((float) i2) && height >= 0.0f && height <= ((float) i2)) {
                                        this.mResult = baseDanmaku;
                                        return 1;
                                    }
                                }
                            }
                        }
                    }
                    return 0;
                }
            };
            this.mCaches.forEach(anonymousClass4);
            return (BaseDanmaku) anonymousClass4.result();
        }

        private void clearTimeOutAndFilteredCaches(final int i, final boolean z) {
            this.mCaches.forEach(new DefaultConsumer<BaseDanmaku>() {
                public int accept(BaseDanmaku baseDanmaku) {
                    if (CacheManager.this.mEndFlag || CacheManager.this.mRealSize + i <= CacheManager.this.mMaxSize) {
                        return 1;
                    }
                    if (!baseDanmaku.isTimeOut()) {
                        if (!baseDanmaku.isFiltered()) {
                            if (z != null) {
                                return 1;
                            }
                            return 0;
                        }
                    }
                    CacheManager.this.entryRemoved(false, baseDanmaku, null);
                    return 2;
                }
            });
        }

        public long getFirstCacheTime() {
            Danmakus danmakus = this.mCaches;
            if (danmakus == null || danmakus.size() <= 0) {
                return 0;
            }
            BaseDanmaku first = this.mCaches.first();
            if (first == null) {
                return 0;
            }
            return first.getActualTime();
        }

        public void requestBuild(long j) {
            CacheHandler cacheHandler = this.mHandler;
            if (cacheHandler != null) {
                cacheHandler.requestBuildCacheAndDraw(j);
            }
        }

        public void requestClearAll() {
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.removeMessages(3);
                this.mHandler.removeMessages(18);
                this.mHandler.requestCancelCaching();
                this.mHandler.removeMessages(7);
                this.mHandler.sendEmptyMessage(7);
            }
        }

        public void requestClearUnused() {
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.removeMessages(9);
                this.mHandler.sendEmptyMessage(9);
            }
        }

        public void requestClearTimeout() {
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.removeMessages(4);
                this.mHandler.sendEmptyMessage(4);
            }
        }

        public void post(Runnable runnable) {
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.post(runnable);
            }
        }
    }

    public CacheManagingDrawTask(DanmakuTimer danmakuTimer, DanmakuContext danmakuContext, TaskListener taskListener) {
        super(danmakuTimer, danmakuContext, taskListener);
        NativeBitmapFactory.loadLibs();
        this.mMaxCacheSize = (int) Math.max(4194304.0f, ((float) Runtime.getRuntime().maxMemory()) * danmakuContext.cachingPolicy.maxCachePoolSizeFactorPercentage);
        this.mCacheManager = new CacheManager(this.mMaxCacheSize, 3);
        this.mRenderer.setCacheManager(this.mCacheManager);
    }

    protected void initTimer(DanmakuTimer danmakuTimer) {
        this.mTimer = danmakuTimer;
        this.mCacheTimer = new DanmakuTimer();
        this.mCacheTimer.update(danmakuTimer.currMillisecond);
    }

    public void addDanmaku(BaseDanmaku baseDanmaku) {
        super.addDanmaku(baseDanmaku);
        CacheManager cacheManager = this.mCacheManager;
        if (cacheManager != null) {
            cacheManager.addDanmaku(baseDanmaku);
        }
    }

    public void invalidateDanmaku(BaseDanmaku baseDanmaku, boolean z) {
        super.invalidateDanmaku(baseDanmaku, z);
        CacheManager cacheManager = this.mCacheManager;
        if (cacheManager != null) {
            cacheManager.invalidateDanmaku(baseDanmaku, z);
        }
    }

    public void removeAllDanmakus(boolean z) {
        super.removeAllDanmakus(z);
        z = this.mCacheManager;
        if (z) {
            z.requestClearAll();
        }
    }

    protected void onDanmakuRemoved(BaseDanmaku baseDanmaku) {
        super.onDanmakuRemoved(baseDanmaku);
        CacheManager cacheManager = this.mCacheManager;
        if (cacheManager != null) {
            baseDanmaku = this.mRemaininCacheCount + 1;
            this.mRemaininCacheCount = baseDanmaku;
            if (baseDanmaku > 5) {
                cacheManager.requestClearTimeout();
                this.mRemaininCacheCount = null;
                return;
            }
            return;
        }
        IDrawingCache drawingCache = baseDanmaku.getDrawingCache();
        if (drawingCache != null) {
            if (drawingCache.hasReferences()) {
                drawingCache.decreaseReference();
            } else {
                drawingCache.destroy();
            }
            baseDanmaku.cache = null;
        }
    }

    public RenderingState draw(AbsDisplayer absDisplayer) {
        absDisplayer = super.draw(absDisplayer);
        synchronized (this.mDrawingNotify) {
            this.mDrawingNotify.notify();
        }
        if (absDisplayer != null) {
            CacheManager cacheManager = this.mCacheManager;
            if (cacheManager != null && absDisplayer.totalDanmakuCount - absDisplayer.lastTotalDanmakuCount < -20) {
                cacheManager.requestClearTimeout();
                this.mCacheManager.requestBuild(-this.mContext.mDanmakuFactory.MAX_DANMAKU_DURATION);
            }
        }
        return absDisplayer;
    }

    public void seek(long j) {
        super.seek(j);
        if (this.mCacheManager == null) {
            start();
        }
        this.mCacheManager.seek(j);
    }

    public void start() {
        super.start();
        NativeBitmapFactory.loadLibs();
        CacheManager cacheManager = this.mCacheManager;
        if (cacheManager == null) {
            this.mCacheManager = new CacheManager(this.mMaxCacheSize, 3);
            this.mCacheManager.begin();
            this.mRenderer.setCacheManager(this.mCacheManager);
            return;
        }
        cacheManager.resume();
    }

    public void quit() {
        super.quit();
        reset();
        this.mRenderer.setCacheManager(null);
        CacheManager cacheManager = this.mCacheManager;
        if (cacheManager != null) {
            cacheManager.end();
            this.mCacheManager = null;
        }
        NativeBitmapFactory.releaseLibs();
    }

    public void prepare() {
        BaseDanmakuParser baseDanmakuParser = this.mParser;
        if (baseDanmakuParser != null) {
            loadDanmakus(baseDanmakuParser);
            this.mCacheManager.begin();
        }
    }

    public void onPlayStateChanged(int i) {
        super.onPlayStateChanged(i);
        CacheManager cacheManager = this.mCacheManager;
        if (cacheManager != null) {
            cacheManager.onPlayStateChanged(i);
        }
    }

    public void requestSync(long j, long j2, long j3) {
        super.requestSync(j, j2, j3);
        j = this.mCacheManager;
        if (j != null) {
            j.seek(j2);
        }
    }

    public boolean onDanmakuConfigChanged(DanmakuContext danmakuContext, DanmakuConfigTag danmakuConfigTag, Object... objArr) {
        if (super.handleOnDanmakuConfigChanged(danmakuContext, danmakuConfigTag, objArr) == null) {
            if (DanmakuConfigTag.SCROLL_SPEED_FACTOR.equals(danmakuConfigTag) != null) {
                this.mDisp.resetSlopPixel(this.mContext.scaleTextSize);
                requestClear();
            } else if (danmakuConfigTag.isVisibilityRelatedTag() != null) {
                if (objArr != null && objArr.length > null && objArr[0] != null && ((objArr[0] instanceof Boolean) == null || ((Boolean) objArr[0]).booleanValue() != null)) {
                    danmakuContext = this.mCacheManager;
                    if (danmakuContext != null) {
                        danmakuContext.requestBuild(0);
                    }
                }
                requestClear();
            } else {
                if (DanmakuConfigTag.TRANSPARENCY.equals(danmakuConfigTag) == null && DanmakuConfigTag.SCALE_TEXTSIZE.equals(danmakuConfigTag) == null) {
                    if (DanmakuConfigTag.DANMAKU_STYLE.equals(danmakuConfigTag) == null) {
                        danmakuContext = this.mCacheManager;
                        if (danmakuContext != null) {
                            danmakuContext.requestClearUnused();
                            this.mCacheManager.requestBuild(0);
                        }
                    }
                }
                if (DanmakuConfigTag.SCALE_TEXTSIZE.equals(danmakuConfigTag) != null) {
                    this.mDisp.resetSlopPixel(this.mContext.scaleTextSize);
                }
                danmakuContext = this.mCacheManager;
                if (danmakuContext != null) {
                    danmakuContext.requestClearAll();
                    this.mCacheManager.requestBuild(-this.mContext.mDanmakuFactory.MAX_DANMAKU_DURATION);
                }
            }
        }
        if (this.mTaskListener != null) {
            danmakuContext = this.mCacheManager;
            if (danmakuContext != null) {
                danmakuContext.post(new Runnable() {
                    public void run() {
                        CacheManagingDrawTask.this.mTaskListener.onDanmakuConfigChanged();
                    }
                });
            }
        }
        return true;
    }
}
