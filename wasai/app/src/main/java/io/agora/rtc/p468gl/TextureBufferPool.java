package io.agora.rtc.p468gl;

import android.graphics.Matrix;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import io.agora.rtc.internal.ATrace;
import io.agora.rtc.internal.Logging;
import io.agora.rtc.p468gl.EglBase;
import io.agora.rtc.p468gl.VideoFrame;
import io.agora.rtc.utils.ThreadUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: io.agora.rtc.gl.TextureBufferPool */
/* loaded from: classes2.dex */
public class TextureBufferPool {
    private static final String TAG = "TextureBufferPool";
    private static final boolean VERBOSE = false;
    private static final AtomicInteger nextSeq = new AtomicInteger(0);
    private final GlRectDrawer drawer;
    private int dropCount;
    private final EglBase eglBase;
    private final EglBase.Context eglContext;
    private final int glPixelFormat;
    private final Handler handler;
    private boolean isQuitting;
    private final int keepBufferCnt;
    private final int maxBufferCnt;
    private final String name;
    private final boolean ownGlThread;
    private final boolean shrinkPool;
    private final ArrayList<TextureInfo> textureInfoList;
    private final YuvConverter yuvConverter;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: io.agora.rtc.gl.TextureBufferPool$TextureInfo */
    /* loaded from: classes2.dex */
    public static class TextureInfo {
        int frameBufferId;
        int textureId;
        boolean inUse = false;
        boolean specified = false;
        int width = 0;
        int height = 0;

        public TextureInfo(int i, int i2) {
            this.textureId = i;
            this.frameBufferId = i2;
        }

        public String toString() {
            return "TextureInfo{textureId=" + this.textureId + ", frameBufferId=" + this.frameBufferId + ", inUse=" + this.inUse + ", specified=" + this.specified + ", width=" + this.width + ", height=" + this.height + '}';
        }
    }

    public static TextureBufferPool create(final String str, final EglBase.Context context, final int i) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        final Handler handler = new Handler(handlerThread.getLooper());
        return (TextureBufferPool) ThreadUtils.invokeAtFrontUninterruptibly(handler, new Callable<TextureBufferPool>() { // from class: io.agora.rtc.gl.TextureBufferPool.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public TextureBufferPool call() {
                try {
                    EglBase create = EglBase.create(EglBase.Context.this, EglBase.CONFIG_PIXEL_BUFFER);
                    try {
                        create.createDummyPbufferSurface();
                        create.makeCurrent();
                        return new TextureBufferPool(str, i, 6408, handler, true, create, null);
                    } catch (RuntimeException e) {
                        String str2 = TextureBufferPool.TAG;
                        Logging.m115e(str2, str + " failed to create pbufferSurface!!");
                        create.release();
                        handler.getLooper().quit();
                        throw e;
                    }
                } catch (RuntimeException e2) {
                    String str3 = TextureBufferPool.TAG;
                    Logging.m114e(str3, str + " create failure", e2);
                    return null;
                }
            }
        });
    }

    public static TextureBufferPool createWithinGlThread(String str, int i, int i2, Handler handler, EglBase eglBase, YuvConverter yuvConverter) {
        return new TextureBufferPool(str, i, i2, handler, false, eglBase, yuvConverter);
    }

    private TextureBufferPool(String str, int i, int i2, Handler handler, boolean z, EglBase eglBase, YuvConverter yuvConverter) {
        this.shrinkPool = true;
        this.textureInfoList = new ArrayList<>();
        this.isQuitting = false;
        this.dropCount = 0;
        String str2 = TAG;
        Logging.m112i(str2, str + " init buffer pool, ownGlThread: " + z + " cnt: " + i);
        this.name = str;
        this.maxBufferCnt = Math.max(i, 1);
        this.keepBufferCnt = Math.min(this.maxBufferCnt, 3);
        this.glPixelFormat = i2;
        this.handler = handler;
        this.ownGlThread = z;
        this.eglBase = eglBase;
        this.yuvConverter = yuvConverter == null ? new YuvConverter() : yuvConverter;
        this.eglContext = eglBase.getEglBaseContext();
        this.drawer = new GlRectDrawer();
    }

    public VideoFrame.TextureBuffer textureCopy(VideoFrame.TextureBuffer textureBuffer, Runnable runnable) {
        if (textureBuffer == null) {
            return null;
        }
        return textureCopy(textureBuffer.getTextureId(), textureBuffer.getType(), textureBuffer.getWidth(), textureBuffer.getHeight(), textureBuffer.getTransformMatrix(), runnable);
    }

    public VideoFrame.TextureBuffer textureCopy(final int i, final VideoFrame.TextureBuffer.Type type, final int i2, final int i3, final Matrix matrix, final Runnable runnable) {
        return (VideoFrame.TextureBuffer) ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Callable<VideoFrame.TextureBuffer>() { // from class: io.agora.rtc.gl.TextureBufferPool.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public VideoFrame.TextureBuffer call() throws Exception {
                return TextureBufferPool.this.doTextureCopy(i, type, i2, i3, matrix, runnable);
            }
        });
    }

    public void dispose() {
        String str = TAG;
        Logging.m112i(str, this.name + " dispose()");
        ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Runnable() { // from class: io.agora.rtc.gl.TextureBufferPool.3
            @Override // java.lang.Runnable
            public void run() {
                TextureBufferPool.this.isQuitting = true;
                if (!TextureBufferPool.this.anyTextureInUse()) {
                    String str2 = TextureBufferPool.TAG;
                    Logging.m112i(str2, TextureBufferPool.this.name + " ready to release since no more buffer in flight");
                    TextureBufferPool.this.release();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public VideoFrame.TextureBuffer doTextureCopy(int i, VideoFrame.TextureBuffer.Type type, int i2, int i3, Matrix matrix, final Runnable runnable) {
        final TextureInfo acquireTextureFramebuffer = acquireTextureFramebuffer();
        if (acquireTextureFramebuffer == null) {
            return null;
        }
        ATrace.beginSection("setupTextureFrameBuffer");
        boolean z = setupTextureFrameBuffer(acquireTextureFramebuffer, i2, i3);
        ATrace.endSection();
        if (!z) {
            releaseTextureFramebuffer(acquireTextureFramebuffer);
            return null;
        }
        GLES20.glBindFramebuffer(36160, acquireTextureFramebuffer.frameBufferId);
        ATrace.beginSection("drawTexture");
        drawTexture(i, type, i2, i3);
        ATrace.endSection();
        ATrace.beginSection("flush");
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glUseProgram(0);
        GLES20.glFlush();
        ATrace.endSection();
        final VideoFrame.TextureBuffer[] textureBufferArr = {new TextureBufferImpl(this.eglContext, i2, i3, VideoFrame.TextureBuffer.Type.RGB, acquireTextureFramebuffer.textureId, matrix, this.handler, this.yuvConverter, new Runnable() { // from class: io.agora.rtc.gl.TextureBufferPool.4
            @Override // java.lang.Runnable
            public void run() {
                TextureBufferPool.this.handler.post(new Runnable() { // from class: io.agora.rtc.gl.TextureBufferPool.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        TextureBufferPool.this.releaseTextureFramebuffer(acquireTextureFramebuffer);
                        if (TextureBufferPool.this.isQuitting && !TextureBufferPool.this.anyTextureInUse()) {
                            String str = TextureBufferPool.TAG;
                            Logging.m112i(str, TextureBufferPool.this.name + " ready to release since no buffer in flight");
                            TextureBufferPool.this.release();
                        }
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                });
            }
        }, nextSeq.getAndIncrement())};
        return textureBufferArr[0];
    }

    private TextureInfo acquireTextureFramebuffer() {
        TextureInfo textureInfo;
        Iterator<TextureInfo> it2 = this.textureInfoList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                textureInfo = null;
                break;
            }
            textureInfo = it2.next();
            if (!textureInfo.inUse) {
                break;
            }
        }
        if (textureInfo == null) {
            if (this.textureInfoList.size() >= this.maxBufferCnt) {
                this.dropCount++;
                ATrace.traceCounter("Drop@TexPool", this.dropCount);
                return null;
            }
            int generateTexture = GlUtil.generateTexture(3553);
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            TextureInfo textureInfo2 = new TextureInfo(generateTexture, iArr[0]);
            this.textureInfoList.add(textureInfo2);
            textureInfo = textureInfo2;
        }
        textureInfo.inUse = true;
        return textureInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseTextureFramebuffer(TextureInfo textureInfo) {
        textureInfo.inUse = false;
        int indexOf = this.textureInfoList.indexOf(textureInfo);
        if (indexOf < 0) {
            Logging.m115e(TAG, "texture info not found!");
        } else if (indexOf >= this.keepBufferCnt) {
            GLES20.glDeleteTextures(1, new int[]{textureInfo.textureId}, 0);
            GLES20.glDeleteFramebuffers(1, new int[]{textureInfo.frameBufferId}, 0);
            this.textureInfoList.remove(indexOf);
        }
    }

    private boolean setupTextureFrameBuffer(TextureInfo textureInfo, int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            String str = TAG;
            Logging.m110w(str, "Invalid size: " + i + "x" + i2);
            return false;
        } else if (textureInfo.specified && textureInfo.width == i && textureInfo.height == i2) {
            return true;
        } else {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, textureInfo.textureId);
            ATrace.beginSection("glTexImage2D");
            int i3 = this.glPixelFormat;
            GLES20.glTexImage2D(3553, 0, i3, i, i2, 0, i3, 5121, null);
            ATrace.endSection();
            GlUtil.checkNoGLES2Error("TextureBufferPool.glTexImage2D");
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindFramebuffer(36160, textureInfo.frameBufferId);
            ATrace.beginSection("glFramebufferTexture2D");
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, textureInfo.textureId, 0);
            ATrace.endSection();
            int glCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
            GLES20.glBindFramebuffer(36160, 0);
            if (glCheckFramebufferStatus != 36053) {
                String str2 = TAG;
                Logging.m110w(str2, "Framebuffer not complete, status: " + glCheckFramebufferStatus);
                return false;
            }
            textureInfo.specified = true;
            textureInfo.width = i;
            textureInfo.height = i2;
            return true;
        }
    }

    private void drawTexture(int i, VideoFrame.TextureBuffer.Type type, int i2, int i3) {
        GLES20.glClear(16384);
        switch (type) {
            case OES:
                this.drawer.drawOes(i, GlUtil.IDENTITY_MATRIX, i2, i3, 0, 0, i2, i3);
                break;
            case RGB:
                this.drawer.drawRgb(i, GlUtil.IDENTITY_MATRIX, i2, i3, 0, 0, i2, i3);
                break;
            default:
                throw new RuntimeException("Unknown texture type.");
        }
        GlUtil.checkNoGLES2Error("TextureBufferPool.drawFrameBuffer");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean anyTextureInUse() {
        Iterator<TextureInfo> it2 = this.textureInfoList.iterator();
        while (it2.hasNext()) {
            if (it2.next().inUse) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void release() {
        String str = TAG;
        Logging.m112i(str, this.name + " release()");
        if (!this.textureInfoList.isEmpty()) {
            int size = this.textureInfoList.size();
            int[] iArr = new int[size];
            int[] iArr2 = new int[size];
            for (int i = 0; i < size; i++) {
                TextureInfo textureInfo = this.textureInfoList.get(i);
                iArr[i] = textureInfo.textureId;
                iArr2[i] = textureInfo.frameBufferId;
            }
            String str2 = TAG;
            Logging.m117d(str2, this.name + ": delete textures " + Arrays.toString(iArr));
            GLES20.glDeleteTextures(iArr.length, iArr, 0);
            GLES20.glDeleteFramebuffers(1, iArr2, 0);
            this.textureInfoList.clear();
        }
        this.drawer.release();
        if (this.ownGlThread) {
            EglBase eglBase = this.eglBase;
            if (eglBase != null) {
                eglBase.release();
            }
            this.handler.getLooper().quit();
        }
    }

    public static VideoFrame.TextureBuffer makeTextureBuffer(EglBase.Context context, int i, int i2, int i3, int i4, float[] fArr, Handler handler, YuvConverter yuvConverter, Runnable runnable) {
        Matrix matrix;
        if (fArr == null) {
            matrix = new Matrix();
        } else {
            matrix = RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
        }
        return new TextureBufferImpl(context == null ? EglBase.getCurrentContext() : context, i3, i4, agoraFrameTypeToTextureBufferType(i), i2, matrix, handler, yuvConverter, runnable, nextSeq.getAndIncrement());
    }

    public static VideoFrame.TextureBuffer.Type agoraFrameTypeToTextureBufferType(int i) {
        return i == 11 ? VideoFrame.TextureBuffer.Type.OES : VideoFrame.TextureBuffer.Type.RGB;
    }
}
