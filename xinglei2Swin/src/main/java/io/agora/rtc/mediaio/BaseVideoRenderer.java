package io.agora.rtc.mediaio;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceHolder.Callback;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.TextureView.SurfaceTextureListener;
import io.agora.rtc.gl.EglBase;
import io.agora.rtc.gl.EglBase.Context;
import io.agora.rtc.gl.EglRenderer;
import io.agora.rtc.gl.GlRectDrawer;
import io.agora.rtc.gl.JavaI420Buffer;
import io.agora.rtc.gl.RendererCommon;
import io.agora.rtc.gl.RendererCommon.GlDrawer;
import io.agora.rtc.gl.RgbaBuffer;
import io.agora.rtc.gl.TextureBufferImpl;
import io.agora.rtc.gl.VideoFrame;
import io.agora.rtc.gl.VideoFrame.Buffer;
import io.agora.rtc.gl.VideoFrame.TextureBuffer.Type;
import io.agora.rtc.mediaio.MediaIO.BufferType;
import io.agora.rtc.mediaio.MediaIO.PixelFormat;
import io.agora.rtc.utils.ThreadUtils;
import java.nio.ByteBuffer;
import java.util.concurrent.CountDownLatch;

public class BaseVideoRenderer implements Callback, SurfaceTextureListener {
    private static final String ERROR_EGL = "Only one egl surface allowed";
    private static final String TAG = BaseVideoRenderer.class.getSimpleName();
    private final EglRenderer eglRenderer;
    private int mBufferType = -1;
    private boolean mHasEglSurface = false;
    private int mPixelFormat = -1;
    private boolean mStarted = false;
    private Surface mSurface;
    private SurfaceTexture mSurfaceTexture;
    private SurfaceTextureListener mSurfaceTextureListener;
    private SurfaceView mSurfaceView;
    private Callback mSurfaceViewListener;
    private TextureView mTextureView;

    private void releaseBuffer(ByteBuffer byteBuffer) {
    }

    public BaseVideoRenderer(String str) {
        this.eglRenderer = new EglRenderer(str);
    }

    public EglRenderer getEglRender() {
        return this.eglRenderer;
    }

    public long getEGLContextHandle() {
        return this.eglRenderer.getEglContext().getNativeEglContext();
    }

    public void init(Context context) {
        init(context, EglBase.CONFIG_PLAIN, new GlRectDrawer());
    }

    public void init(Context context, int[] iArr, GlDrawer glDrawer) {
        this.eglRenderer.init(context, iArr, glDrawer);
    }

    public void setRenderView(SurfaceView surfaceView, Callback callback) {
        ThreadUtils.checkIsOnMainThread();
        if (this.mHasEglSurface) {
            throw new IllegalStateException(ERROR_EGL);
        }
        this.mSurfaceView = surfaceView;
        this.mSurfaceViewListener = callback;
        this.mSurfaceView.getHolder().addCallback(this);
    }

    public void setRenderView(TextureView textureView, SurfaceTextureListener surfaceTextureListener) {
        ThreadUtils.checkIsOnMainThread();
        if (this.mHasEglSurface) {
            throw new IllegalStateException(ERROR_EGL);
        }
        this.mTextureView = textureView;
        this.mSurfaceTextureListener = surfaceTextureListener;
        this.mTextureView.setSurfaceTextureListener(this);
    }

    public void setRenderSurface(Surface surface) {
        ThreadUtils.checkIsOnMainThread();
        if (this.mHasEglSurface) {
            throw new IllegalStateException(ERROR_EGL);
        }
        this.mSurface = surface;
        this.eglRenderer.createEglSurface(surface);
        this.mHasEglSurface = true;
    }

    public void setRenderSurface(SurfaceTexture surfaceTexture) {
        ThreadUtils.checkIsOnMainThread();
        if (this.mHasEglSurface) {
            throw new IllegalStateException(ERROR_EGL);
        }
        this.mSurfaceTexture = surfaceTexture;
        this.eglRenderer.createEglSurface(surfaceTexture);
        this.mHasEglSurface = true;
    }

    public void setBufferType(BufferType bufferType) {
        this.mBufferType = bufferType.intValue();
    }

    public void setPixelFormat(PixelFormat pixelFormat) {
        this.mPixelFormat = pixelFormat.intValue();
    }

    public void release() {
        this.eglRenderer.release();
    }

    public boolean start() {
        this.mStarted = true;
        return true;
    }

    public void stop() {
        this.mStarted = false;
    }

    public void consume(int i, int i2, int i3, int i4, int i5, long j, float[] fArr) {
        int i6 = i2;
        if (this.mStarted) {
            Type type;
            if (i6 == 11) {
                type = Type.OES;
            } else {
                if (i6 == 10) {
                    type = Type.RGB;
                }
            }
            rendTextureFrame(i, type, i3, i4, i5, j, fArr);
        }
    }

    public void consume(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j) {
        if (this.mStarted) {
            if (i == 1) {
                rendI420Frame(byteBuffer, i, i2, i3, i4, j);
            } else if (i == 4) {
                rendRGBAFrame(byteBuffer, i, i2, i3, i4, j);
            }
        }
    }

    public void consume(byte[] bArr, int i, int i2, int i3, int i4, long j) {
        if (this.mStarted) {
            if (i == 1) {
                rendI420Frame(bArr, i, i2, i3, i4, j);
            } else if (i == 4) {
                rendRGBAFrame(bArr, i, i2, i3, i4, j);
            }
        }
    }

    public int getBufferType() {
        int i = this.mBufferType;
        if (i != -1) {
            return i;
        }
        throw new IllegalArgumentException("Buffer type is not set");
    }

    public int getPixelFormat() {
        int i = this.mPixelFormat;
        if (i != -1) {
            return i;
        }
        throw new IllegalArgumentException("Pixel format is not set");
    }

    private void rendTextureFrame(int i, Type type, int i2, int i3, int i4, long j, float[] fArr) {
        Buffer textureBufferImpl = new TextureBufferImpl(i2, i3, type, i, RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr), null, new Runnable() {
            public void run() {
            }
        });
        int i5 = i4;
        VideoFrame videoFrame = new VideoFrame(textureBufferImpl, i4, j);
        this.eglRenderer.renderFrame(videoFrame);
        videoFrame.release();
    }

    private void rendI420Frame(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j) {
        if (byteBuffer != null) {
            i = new byte[byteBuffer.remaining()];
            byteBuffer.get(i, 0, i.length);
            byteBuffer = JavaI420Buffer.createYUV(i, i2, i3);
            if (byteBuffer != null) {
                i = new VideoFrame(byteBuffer, i4, j);
                this.eglRenderer.renderFrame(i);
                i.release();
            }
        }
    }

    private void rendI420Frame(byte[] bArr, int i, int i2, int i3, int i4, long j) {
        if (bArr != null) {
            if (bArr.length != 0) {
                bArr = JavaI420Buffer.createYUV(bArr, i2, i3);
                if (bArr != null) {
                    i = new VideoFrame(bArr, i4, j);
                    this.eglRenderer.renderFrame(i);
                    i.release();
                }
            }
        }
    }

    private void rendRGBAFrame(final ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j) {
        if (byteBuffer != null) {
            byteBuffer = new VideoFrame(new RgbaBuffer(byteBuffer, i2, i3, new Runnable() {
                public void run() {
                    BaseVideoRenderer.this.releaseBuffer(byteBuffer);
                }
            }), i4, j);
            this.eglRenderer.renderFrame(byteBuffer);
            byteBuffer.release();
        }
    }

    private void rendRGBAFrame(byte[] bArr, int i, int i2, int i3, int i4, long j) {
        if (bArr == null) {
            return;
        }
        if (bArr.length != 0) {
            bArr = ByteBuffer.wrap(bArr);
            bArr = new VideoFrame(new RgbaBuffer(bArr, i2, i3, new Runnable() {
                public void run() {
                    BaseVideoRenderer.this.releaseBuffer(bArr);
                }
            }), i4, j);
            this.eglRenderer.renderFrame(bArr);
            bArr.release();
        }
    }

    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        ThreadUtils.checkIsOnMainThread();
        this.eglRenderer.createEglSurface(surfaceHolder.getSurface());
        this.mHasEglSurface = true;
        Callback callback = this.mSurfaceViewListener;
        if (callback != null) {
            callback.surfaceCreated(surfaceHolder);
        }
    }

    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        ThreadUtils.checkIsOnMainThread();
        String str = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("surfaceChanged: format: ");
        stringBuilder.append(i);
        stringBuilder.append(" size: ");
        stringBuilder.append(i2);
        stringBuilder.append("x");
        stringBuilder.append(i3);
        Log.e(str, stringBuilder.toString());
        Callback callback = this.mSurfaceViewListener;
        if (callback != null) {
            callback.surfaceChanged(surfaceHolder, i, i2, i3);
        }
    }

    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        ThreadUtils.checkIsOnMainThread();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.eglRenderer.releaseEglSurface(new Runnable() {
            public void run() {
                countDownLatch.countDown();
            }
        });
        ThreadUtils.awaitUninterruptibly(countDownLatch);
        Callback callback = this.mSurfaceViewListener;
        if (callback != null) {
            callback.surfaceDestroyed(surfaceHolder);
        }
    }

    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        ThreadUtils.checkIsOnMainThread();
        this.eglRenderer.createEglSurface(surfaceTexture);
        this.mHasEglSurface = true;
        SurfaceTextureListener surfaceTextureListener = this.mSurfaceTextureListener;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, i, i2);
        }
    }

    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        String str = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onSurfaceTextureSizeChanged: width- ");
        stringBuilder.append(i);
        stringBuilder.append(", height: ");
        stringBuilder.append(i2);
        Log.e(str, stringBuilder.toString());
        SurfaceTextureListener surfaceTextureListener = this.mSurfaceTextureListener;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
        }
    }

    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ThreadUtils.checkIsOnMainThread();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.eglRenderer.releaseEglSurface(new Runnable() {
            public void run() {
                countDownLatch.countDown();
            }
        });
        ThreadUtils.awaitUninterruptibly(countDownLatch);
        SurfaceTextureListener surfaceTextureListener = this.mSurfaceTextureListener;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture);
        }
        return true;
    }

    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        SurfaceTextureListener surfaceTextureListener = this.mSurfaceTextureListener;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
        }
    }
}
