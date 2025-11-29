package io.agora.rtc.gl;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.view.Surface;
import io.agora.rtc.gl.EglBase.Context;
import io.agora.rtc.gl.RendererCommon.GlDrawer;
import io.agora.rtc.utils.ThreadUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class EglRenderer {
    private static final long LOG_INTERVAL_SEC = 4;
    private static final int MAX_SURFACE_CLEAR_COUNT = 3;
    private static final String TAG = "EglRenderer";
    private final Matrix drawMatrix = new Matrix();
    private GlDrawer drawer;
    private EglBase eglBase;
    private final EglSurfaceCreation eglSurfaceCreationRunnable = new EglSurfaceCreation();
    private final Object fpsReductionLock = new Object();
    private final VideoFrameDrawer frameDrawer = new VideoFrameDrawer();
    private final ArrayList<FrameListenerAndParams> frameListeners = new ArrayList();
    private final Object frameLock = new Object();
    private int framesDropped;
    private int framesReceived;
    private int framesRendered;
    private final Object handlerLock = new Object();
    private float layoutAspectRatio;
    private final Object layoutLock = new Object();
    private final Runnable logStatisticsRunnable = new Runnable() {
        public void run() {
            EglRenderer.this.logStatistics();
            synchronized (EglRenderer.this.handlerLock) {
                if (EglRenderer.this.renderThreadHandler != null) {
                    EglRenderer.this.renderThreadHandler.removeCallbacks(EglRenderer.this.logStatisticsRunnable);
                    EglRenderer.this.renderThreadHandler.postDelayed(EglRenderer.this.logStatisticsRunnable, TimeUnit.SECONDS.toMillis(4));
                }
            }
        }
    };
    private long minRenderPeriodNs;
    private boolean mirror;
    private final String name;
    private long nextFrameTimeNs;
    private VideoFrame pendingFrame;
    private long renderSwapBufferTimeNs;
    private Handler renderThreadHandler;
    private long renderTimeNs;
    private final Object statisticsLock = new Object();
    private long statisticsStartTimeNs;

    private class EglSurfaceCreation implements Runnable {
        private Object surface;

        private EglSurfaceCreation() {
        }

        public synchronized void setSurface(Object obj) {
            this.surface = obj;
        }

        public synchronized void run() {
            if (!(this.surface == null || EglRenderer.this.eglBase == null || EglRenderer.this.eglBase.hasSurface())) {
                if (this.surface instanceof Surface) {
                    EglRenderer.this.eglBase.createSurface((Surface) this.surface);
                } else if (this.surface instanceof SurfaceTexture) {
                    EglRenderer.this.eglBase.createSurface((SurfaceTexture) this.surface);
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Invalid surface: ");
                    stringBuilder.append(this.surface);
                    throw new IllegalStateException(stringBuilder.toString());
                }
                EglRenderer.this.eglBase.makeCurrent();
                GLES20.glPixelStorei(3317, 1);
            }
        }
    }

    public interface FrameListener {
        void onFrame(Bitmap bitmap);
    }

    private static class FrameListenerAndParams {
        public final boolean applyFpsReduction;
        public final GlDrawer drawer;
        public final FrameListener listener;
        public final float scale;

        public FrameListenerAndParams(FrameListener frameListener, float f, GlDrawer glDrawer, boolean z) {
            this.listener = frameListener;
            this.scale = f;
            this.drawer = glDrawer;
            this.applyFpsReduction = z;
        }
    }

    public EglRenderer(String str) {
        this.name = str;
    }

    public void init(final Context context, final int[] iArr, GlDrawer glDrawer) {
        synchronized (this.handlerLock) {
            if (this.renderThreadHandler == null) {
                logD("Initializing EglRenderer");
                this.drawer = glDrawer;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.name);
                stringBuilder.append(TAG);
                glDrawer = new HandlerThread(stringBuilder.toString());
                glDrawer.start();
                this.renderThreadHandler = new Handler(glDrawer.getLooper());
                ThreadUtils.invokeAtFrontUninterruptibly(this.renderThreadHandler, new Runnable() {
                    public void run() {
                        if (context == null) {
                            EglRenderer.this.logD("EglBase.create context");
                            EglRenderer.this.eglBase = EglBase.create(context, iArr);
                            return;
                        }
                        EglRenderer.this.logD("EglBase.create shared context");
                        EglRenderer.this.eglBase = EglBase.create(context, iArr);
                    }
                });
                this.renderThreadHandler.post(this.eglSurfaceCreationRunnable);
                resetStatistics(System.nanoTime());
            } else {
                iArr = new StringBuilder();
                iArr.append(this.name);
                iArr.append("Already initialized");
                throw new IllegalStateException(iArr.toString());
            }
        }
    }

    public Context getEglContext() {
        return this.eglBase.getEglBaseContext();
    }

    public void createEglSurface(Surface surface) {
        createEglSurfaceInternal(surface);
    }

    public void createEglSurface(SurfaceTexture surfaceTexture) {
        createEglSurfaceInternal(surfaceTexture);
    }

    private void createEglSurfaceInternal(Object obj) {
        this.eglSurfaceCreationRunnable.setSurface(obj);
        postToRenderThread(this.eglSurfaceCreationRunnable);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void release() {
        /*
        r5 = this;
        r0 = "Releasing.";
        r5.logD(r0);
        r0 = new java.util.concurrent.CountDownLatch;
        r1 = 1;
        r0.<init>(r1);
        r1 = r5.handlerLock;
        monitor-enter(r1);
        r2 = r5.renderThreadHandler;	 Catch:{ all -> 0x0052 }
        if (r2 != 0) goto L_0x0019;
    L_0x0012:
        r0 = "Already released";
        r5.logD(r0);	 Catch:{ all -> 0x0052 }
        monitor-exit(r1);	 Catch:{ all -> 0x0052 }
        return;
    L_0x0019:
        r2 = r5.renderThreadHandler;	 Catch:{ all -> 0x0052 }
        r3 = new io.agora.rtc.gl.EglRenderer$3;	 Catch:{ all -> 0x0052 }
        r3.<init>();	 Catch:{ all -> 0x0052 }
        r2.postAtFrontOfQueue(r3);	 Catch:{ all -> 0x0052 }
        r2 = r5.renderThreadHandler;	 Catch:{ all -> 0x0052 }
        r2 = r2.getLooper();	 Catch:{ all -> 0x0052 }
        r3 = r5.renderThreadHandler;	 Catch:{ all -> 0x0052 }
        r4 = new io.agora.rtc.gl.EglRenderer$4;	 Catch:{ all -> 0x0052 }
        r4.<init>(r2, r0);	 Catch:{ all -> 0x0052 }
        r3.post(r4);	 Catch:{ all -> 0x0052 }
        monitor-exit(r1);	 Catch:{ all -> 0x0052 }
        io.agora.rtc.utils.ThreadUtils.awaitUninterruptibly(r0);
        r0 = 0;
        r5.renderThreadHandler = r0;
        r2 = r5.frameLock;
        monitor-enter(r2);
        r1 = r5.pendingFrame;	 Catch:{ all -> 0x004f }
        if (r1 == 0) goto L_0x0048;
    L_0x0041:
        r1 = r5.pendingFrame;	 Catch:{ all -> 0x004f }
        r1.release();	 Catch:{ all -> 0x004f }
        r5.pendingFrame = r0;	 Catch:{ all -> 0x004f }
    L_0x0048:
        monitor-exit(r2);	 Catch:{ all -> 0x004f }
        r0 = "Releasing done.";
        r5.logD(r0);
        return;
    L_0x004f:
        r0 = move-exception;
        monitor-exit(r2);	 Catch:{ all -> 0x004f }
        throw r0;
    L_0x0052:
        r0 = move-exception;
        monitor-exit(r1);	 Catch:{ all -> 0x0052 }
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.gl.EglRenderer.release():void");
    }

    private void resetStatistics(long j) {
        synchronized (this.statisticsLock) {
            this.statisticsStartTimeNs = j;
            this.framesReceived = 0;
            this.framesDropped = 0;
            this.framesRendered = 0;
            this.renderTimeNs = 0;
            this.renderSwapBufferTimeNs = 0;
        }
    }

    public void printStackTrace() {
        synchronized (this.handlerLock) {
            Thread thread;
            if (this.renderThreadHandler == null) {
                thread = null;
            } else {
                thread = this.renderThreadHandler.getLooper().getThread();
            }
            if (thread != null) {
                StackTraceElement[] stackTrace = thread.getStackTrace();
                if (stackTrace.length > 0) {
                    logD("EglRenderer stack trace:");
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        logD(stackTraceElement.toString());
                    }
                }
            }
        }
    }

    public void setMirror(boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setMirror: ");
        stringBuilder.append(z);
        logD(stringBuilder.toString());
        synchronized (this.layoutLock) {
            this.mirror = z;
        }
    }

    public void setLayoutAspectRatio(float f) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setLayoutAspectRatio: ");
        stringBuilder.append(f);
        logD(stringBuilder.toString());
        synchronized (this.layoutLock) {
            this.layoutAspectRatio = f;
        }
    }

    public void setFpsReduction(float f) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setFpsReduction: ");
        stringBuilder.append(f);
        logD(stringBuilder.toString());
        synchronized (this.fpsReductionLock) {
            long j = this.minRenderPeriodNs;
            if (f <= 0.0f) {
                this.minRenderPeriodNs = Long.MAX_VALUE;
            } else {
                this.minRenderPeriodNs = (long) (((float) TimeUnit.SECONDS.toNanos(1)) / f);
            }
            if (this.minRenderPeriodNs != j) {
                this.nextFrameTimeNs = System.nanoTime();
            }
        }
    }

    public void disableFpsReduction() {
        setFpsReduction(Float.POSITIVE_INFINITY);
    }

    public void pauseVideo() {
        setFpsReduction(0.0f);
    }

    public void addFrameListener(FrameListener frameListener, float f) {
        addFrameListener(frameListener, f, null, false);
    }

    public void addFrameListener(FrameListener frameListener, float f, GlDrawer glDrawer) {
        addFrameListener(frameListener, f, glDrawer, false);
    }

    public void addFrameListener(FrameListener frameListener, float f, GlDrawer glDrawer, boolean z) {
        final GlDrawer glDrawer2 = glDrawer;
        final FrameListener frameListener2 = frameListener;
        final float f2 = f;
        final boolean z2 = z;
        postToRenderThread(new Runnable() {
            public void run() {
                GlDrawer glDrawer = glDrawer2;
                if (glDrawer == null) {
                    glDrawer = EglRenderer.this.drawer;
                }
                EglRenderer.this.frameListeners.add(new FrameListenerAndParams(frameListener2, f2, glDrawer, z2));
            }
        });
    }

    public void removeFrameListener(final FrameListener frameListener) {
        if (Thread.currentThread() != this.renderThreadHandler.getLooper().getThread()) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            postToRenderThread(new Runnable() {
                public void run() {
                    countDownLatch.countDown();
                    Iterator it = EglRenderer.this.frameListeners.iterator();
                    while (it.hasNext()) {
                        if (((FrameListenerAndParams) it.next()).listener == frameListener) {
                            it.remove();
                        }
                    }
                }
            });
            ThreadUtils.awaitUninterruptibly(countDownLatch);
            return;
        }
        throw new RuntimeException("removeFrameListener must not be called on the render thread.");
    }

    public void renderFrame(VideoFrame videoFrame) {
        onFrame(videoFrame);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onFrame(io.agora.rtc.gl.VideoFrame r6) {
        /*
        r5 = this;
        r0 = r5.statisticsLock;
        monitor-enter(r0);
        r1 = r5.framesReceived;	 Catch:{ all -> 0x0052 }
        r2 = 1;
        r1 = r1 + r2;
        r5.framesReceived = r1;	 Catch:{ all -> 0x0052 }
        monitor-exit(r0);	 Catch:{ all -> 0x0052 }
        r1 = r5.handlerLock;
        monitor-enter(r1);
        r0 = r5.renderThreadHandler;	 Catch:{ all -> 0x004f }
        if (r0 != 0) goto L_0x0018;
    L_0x0011:
        r6 = "Dropping frame - Not initialized or already released.";
        r5.logD(r6);	 Catch:{ all -> 0x004f }
        monitor-exit(r1);	 Catch:{ all -> 0x004f }
        return;
    L_0x0018:
        r0 = r5.frameLock;	 Catch:{ all -> 0x004f }
        monitor-enter(r0);	 Catch:{ all -> 0x004f }
        r3 = r5.pendingFrame;	 Catch:{ all -> 0x004c }
        if (r3 == 0) goto L_0x0021;
    L_0x001f:
        r3 = 1;
        goto L_0x0022;
    L_0x0021:
        r3 = 0;
    L_0x0022:
        if (r3 == 0) goto L_0x0029;
    L_0x0024:
        r4 = r5.pendingFrame;	 Catch:{ all -> 0x004c }
        r4.release();	 Catch:{ all -> 0x004c }
    L_0x0029:
        r5.pendingFrame = r6;	 Catch:{ all -> 0x004c }
        r6 = r5.pendingFrame;	 Catch:{ all -> 0x004c }
        r6.retain();	 Catch:{ all -> 0x004c }
        monitor-exit(r0);	 Catch:{ all -> 0x004c }
        r6 = r5.renderThreadHandler;	 Catch:{ all -> 0x004f }
        r0 = new io.agora.rtc.gl.EglRenderer$7;	 Catch:{ all -> 0x004f }
        r0.<init>();	 Catch:{ all -> 0x004f }
        io.agora.rtc.utils.ThreadUtils.invokeAtFrontUninterruptibly(r6, r0);	 Catch:{ all -> 0x004f }
        monitor-exit(r1);	 Catch:{ all -> 0x004f }
        if (r3 == 0) goto L_0x004b;
    L_0x003e:
        r6 = r5.statisticsLock;
        monitor-enter(r6);
        r0 = r5.framesDropped;	 Catch:{ all -> 0x0048 }
        r0 = r0 + r2;
        r5.framesDropped = r0;	 Catch:{ all -> 0x0048 }
        monitor-exit(r6);	 Catch:{ all -> 0x0048 }
        goto L_0x004b;
    L_0x0048:
        r0 = move-exception;
        monitor-exit(r6);	 Catch:{ all -> 0x0048 }
        throw r0;
    L_0x004b:
        return;
    L_0x004c:
        r6 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x004c }
        throw r6;	 Catch:{ all -> 0x004f }
    L_0x004f:
        r6 = move-exception;
        monitor-exit(r1);	 Catch:{ all -> 0x004f }
        throw r6;
    L_0x0052:
        r6 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x0052 }
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.gl.EglRenderer.onFrame(io.agora.rtc.gl.VideoFrame):void");
    }

    public void releaseEglSurface(final Runnable runnable) {
        this.eglSurfaceCreationRunnable.setSurface(null);
        synchronized (this.handlerLock) {
            if (this.renderThreadHandler != null) {
                this.renderThreadHandler.removeCallbacks(this.eglSurfaceCreationRunnable);
                this.renderThreadHandler.postAtFrontOfQueue(new Runnable() {
                    public void run() {
                        if (EglRenderer.this.eglBase != null) {
                            EglRenderer.this.eglBase.detachCurrent();
                            EglRenderer.this.eglBase.releaseSurface();
                        }
                        runnable.run();
                    }
                });
                return;
            }
            runnable.run();
        }
    }

    private void postToRenderThread(Runnable runnable) {
        synchronized (this.handlerLock) {
            if (this.renderThreadHandler != null) {
                this.renderThreadHandler.post(runnable);
            }
        }
    }

    private void clearSurfaceOnRenderThread(float f, float f2, float f3, float f4) {
        EglBase eglBase = this.eglBase;
        if (eglBase != null && eglBase.hasSurface()) {
            logD("clearSurface");
            GLES20.glClearColor(f, f2, f3, f4);
            GLES20.glClear(2.2959E-41f);
            this.eglBase.swapBuffers();
        }
    }

    public void clearImage() {
        clearImage(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public void clearImage(float f, float f2, float f3, float f4) {
        synchronized (this.handlerLock) {
            if (this.renderThreadHandler == null) {
                return;
            }
            final float f5 = f;
            final float f6 = f2;
            final float f7 = f3;
            final float f8 = f4;
            this.renderThreadHandler.postAtFrontOfQueue(new Runnable() {
                public void run() {
                    EglRenderer.this.clearSurfaceOnRenderThread(f5, f6, f7, f8);
                }
            });
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void renderFrameOnRenderThread() {
        /*
        r13 = this;
        r0 = r13.frameLock;
        monitor-enter(r0);
        r1 = r13.pendingFrame;	 Catch:{ all -> 0x0103 }
        if (r1 != 0) goto L_0x0009;
    L_0x0007:
        monitor-exit(r0);	 Catch:{ all -> 0x0103 }
        return;
    L_0x0009:
        r1 = r13.pendingFrame;	 Catch:{ all -> 0x0103 }
        r2 = 0;
        r13.pendingFrame = r2;	 Catch:{ all -> 0x0103 }
        monitor-exit(r0);	 Catch:{ all -> 0x0103 }
        r0 = r13.eglBase;
        if (r0 == 0) goto L_0x00fa;
    L_0x0013:
        r0 = r0.hasSurface();
        if (r0 != 0) goto L_0x001b;
    L_0x0019:
        goto L_0x00fa;
    L_0x001b:
        r0 = r13.fpsReductionLock;
        monitor-enter(r0);
        r2 = r13.minRenderPeriodNs;	 Catch:{ all -> 0x00f7 }
        r4 = 9223372036854775807; // 0x7fffffffffffffff float:NaN double:NaN;
        r6 = 0;
        r10 = 1;
        r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1));
        if (r7 != 0) goto L_0x002c;
    L_0x002b:
        goto L_0x0056;
    L_0x002c:
        r2 = r13.minRenderPeriodNs;	 Catch:{ all -> 0x00f7 }
        r4 = 0;
        r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1));
        if (r7 > 0) goto L_0x0036;
    L_0x0034:
        r6 = 1;
        goto L_0x0056;
    L_0x0036:
        r2 = java.lang.System.nanoTime();	 Catch:{ all -> 0x00f7 }
        r4 = r13.nextFrameTimeNs;	 Catch:{ all -> 0x00f7 }
        r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1));
        if (r7 >= 0) goto L_0x0046;
    L_0x0040:
        r2 = "Skipping frame rendering - fps reduction is active.";
        r13.logD(r2);	 Catch:{ all -> 0x00f7 }
        goto L_0x0056;
    L_0x0046:
        r4 = r13.nextFrameTimeNs;	 Catch:{ all -> 0x00f7 }
        r6 = r13.minRenderPeriodNs;	 Catch:{ all -> 0x00f7 }
        r4 = r4 + r6;
        r13.nextFrameTimeNs = r4;	 Catch:{ all -> 0x00f7 }
        r4 = r13.nextFrameTimeNs;	 Catch:{ all -> 0x00f7 }
        r2 = java.lang.Math.max(r4, r2);	 Catch:{ all -> 0x00f7 }
        r13.nextFrameTimeNs = r2;	 Catch:{ all -> 0x00f7 }
        goto L_0x0034;
    L_0x0056:
        monitor-exit(r0);	 Catch:{ all -> 0x00f7 }
        r11 = java.lang.System.nanoTime();
        r0 = r1.getRotatedWidth();
        r0 = (float) r0;
        r2 = r1.getRotatedHeight();
        r2 = (float) r2;
        r0 = r0 / r2;
        r2 = r13.layoutLock;
        monitor-enter(r2);
        r3 = r13.layoutAspectRatio;	 Catch:{ all -> 0x00f4 }
        r4 = 0;
        r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1));
        if (r3 == 0) goto L_0x0073;
    L_0x0070:
        r3 = r13.layoutAspectRatio;	 Catch:{ all -> 0x00f4 }
        goto L_0x0074;
    L_0x0073:
        r3 = r0;
    L_0x0074:
        monitor-exit(r2);	 Catch:{ all -> 0x00f4 }
        r2 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r5 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1));
        if (r5 <= 0) goto L_0x0080;
    L_0x007b:
        r0 = r3 / r0;
        r3 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        goto L_0x0084;
    L_0x0080:
        r0 = r0 / r3;
        r3 = r0;
        r0 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
    L_0x0084:
        r5 = r13.drawMatrix;
        r5.reset();
        r5 = r13.drawMatrix;
        r7 = 1056964608; // 0x3f000000 float:0.5 double:5.222099017E-315;
        r5.preTranslate(r7, r7);
        r5 = r13.mirror;
        if (r5 == 0) goto L_0x009b;
    L_0x0094:
        r5 = r13.drawMatrix;
        r7 = -1082130432; // 0xffffffffbf800000 float:-1.0 double:NaN;
        r5.preScale(r7, r2);
    L_0x009b:
        r2 = r13.drawMatrix;
        r2.preScale(r0, r3);
        r0 = r13.drawMatrix;
        r2 = -1090519040; // 0xffffffffbf000000 float:-0.5 double:NaN;
        r0.preTranslate(r2, r2);
        if (r6 == 0) goto L_0x00f0;
    L_0x00a9:
        android.opengl.GLES20.glClearColor(r4, r4, r4, r4);
        r0 = 16384; // 0x4000 float:2.2959E-41 double:8.0948E-320;
        android.opengl.GLES20.glClear(r0);
        r2 = r13.frameDrawer;
        r4 = r13.drawer;
        r5 = r13.drawMatrix;
        r6 = 0;
        r7 = 0;
        r0 = r13.eglBase;
        r8 = r0.surfaceWidth();
        r0 = r13.eglBase;
        r9 = r0.surfaceHeight();
        r3 = r1;
        r2.drawFrame(r3, r4, r5, r6, r7, r8, r9);
        r2 = java.lang.System.nanoTime();
        r0 = r13.eglBase;
        r0.swapBuffers();
        r4 = java.lang.System.nanoTime();
        r0 = r13.statisticsLock;
        monitor-enter(r0);
        r6 = r13.framesRendered;	 Catch:{ all -> 0x00ed }
        r6 = r6 + r10;
        r13.framesRendered = r6;	 Catch:{ all -> 0x00ed }
        r6 = r13.renderTimeNs;	 Catch:{ all -> 0x00ed }
        r8 = r4 - r11;
        r6 = r6 + r8;
        r13.renderTimeNs = r6;	 Catch:{ all -> 0x00ed }
        r6 = r13.renderSwapBufferTimeNs;	 Catch:{ all -> 0x00ed }
        r4 = r4 - r2;
        r6 = r6 + r4;
        r13.renderSwapBufferTimeNs = r6;	 Catch:{ all -> 0x00ed }
        monitor-exit(r0);	 Catch:{ all -> 0x00ed }
        goto L_0x00f0;
    L_0x00ed:
        r1 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x00ed }
        throw r1;
    L_0x00f0:
        r1.release();
        return;
    L_0x00f4:
        r0 = move-exception;
        monitor-exit(r2);	 Catch:{ all -> 0x00f4 }
        throw r0;
    L_0x00f7:
        r1 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x00f7 }
        throw r1;
    L_0x00fa:
        r0 = "Dropping frame - No surface";
        r13.logD(r0);
        r1.release();
        return;
    L_0x0103:
        r1 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x0103 }
        goto L_0x0107;
    L_0x0106:
        throw r1;
    L_0x0107:
        goto L_0x0106;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.gl.EglRenderer.renderFrameOnRenderThread():void");
    }

    private String averageTimeAsString(long j, int i) {
        if (i <= 0) {
            return "NA";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(TimeUnit.NANOSECONDS.toMicros(j / ((long) i)));
        stringBuilder.append(" us");
        return stringBuilder.toString();
    }

    private void logStatistics() {
        long nanoTime = System.nanoTime();
        synchronized (this.statisticsLock) {
            long j = nanoTime - this.statisticsStartTimeNs;
            if (j <= 0) {
                return;
            }
            float toNanos = ((float) (((long) this.framesRendered) * TimeUnit.SECONDS.toNanos(1))) / ((float) j);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Duration: ");
            stringBuilder.append(TimeUnit.NANOSECONDS.toMillis(j));
            stringBuilder.append(" ms. Frames received: ");
            stringBuilder.append(this.framesReceived);
            stringBuilder.append(". Dropped: ");
            stringBuilder.append(this.framesDropped);
            stringBuilder.append(". Rendered: ");
            stringBuilder.append(this.framesRendered);
            stringBuilder.append(". Render fps: ");
            stringBuilder.append(String.format(Locale.US, "%.1f", new Object[]{Float.valueOf(toNanos)}));
            stringBuilder.append(". Average render time: ");
            stringBuilder.append(averageTimeAsString(this.renderTimeNs, this.framesRendered));
            stringBuilder.append(". Average swapBuffer time: ");
            stringBuilder.append(averageTimeAsString(this.renderSwapBufferTimeNs, this.framesRendered));
            stringBuilder.append(".");
            logD(stringBuilder.toString());
            resetStatistics(nanoTime);
        }
    }

    private void logD(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.name);
        stringBuilder.append(str);
        Log.d(TAG, stringBuilder.toString());
    }
}
