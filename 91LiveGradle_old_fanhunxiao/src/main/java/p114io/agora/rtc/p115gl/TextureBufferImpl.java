package p114io.agora.rtc.p115gl;

import android.graphics.Matrix;
import p114io.agora.rtc.mediaio.SurfaceTextureHelper;
import p114io.agora.rtc.p115gl.VideoFrame;

/* renamed from: io.agora.rtc.gl.TextureBufferImpl */
public class TextureBufferImpl implements VideoFrame.TextureBuffer {
    private final int height;

    /* renamed from: id */
    private final int f2997id;
    private int refCount;
    private final Object refCountLock = new Object();
    private final Runnable releaseCallback;
    private final SurfaceTextureHelper surfaceTextureHelper;
    private final Matrix transformMatrix;
    private final VideoFrame.TextureBuffer.Type type;
    private final int width;

    public TextureBufferImpl(int i, int i2, VideoFrame.TextureBuffer.Type type2, int i3, Matrix matrix, SurfaceTextureHelper surfaceTextureHelper2, Runnable runnable) {
        this.width = i;
        this.height = i2;
        this.type = type2;
        this.f2997id = i3;
        this.transformMatrix = matrix;
        this.surfaceTextureHelper = surfaceTextureHelper2;
        this.releaseCallback = runnable;
        this.refCount = 1;
    }

    @Override // p114io.agora.rtc.p115gl.VideoFrame.TextureBuffer
    public VideoFrame.TextureBuffer.Type getType() {
        return this.type;
    }

    @Override // p114io.agora.rtc.p115gl.VideoFrame.TextureBuffer
    public int getTextureId() {
        return this.f2997id;
    }

    @Override // p114io.agora.rtc.p115gl.VideoFrame.TextureBuffer
    public Matrix getTransformMatrix() {
        return this.transformMatrix;
    }

    @Override // p114io.agora.rtc.p115gl.VideoFrame.Buffer
    public int getWidth() {
        return this.width;
    }

    @Override // p114io.agora.rtc.p115gl.VideoFrame.Buffer
    public int getHeight() {
        return this.height;
    }

    @Override // p114io.agora.rtc.p115gl.VideoFrame.Buffer
    public VideoFrame.I420Buffer toI420() {
        return this.surfaceTextureHelper.textureToYuv(this);
    }

    @Override // p114io.agora.rtc.p115gl.VideoFrame.Buffer
    public void retain() {
        synchronized (this.refCountLock) {
            this.refCount++;
        }
    }

    @Override // p114io.agora.rtc.p115gl.VideoFrame.Buffer
    public void release() {
        synchronized (this.refCountLock) {
            int i = this.refCount - 1;
            this.refCount = i;
            if (i == 0 && this.releaseCallback != null) {
                this.releaseCallback.run();
            }
        }
    }

    @Override // p114io.agora.rtc.p115gl.VideoFrame.Buffer
    public VideoFrame.Buffer cropAndScale(int i, int i2, int i3, int i4, int i5, int i6) {
        retain();
        Matrix matrix = new Matrix(this.transformMatrix);
        matrix.postScale(((float) i3) / ((float) this.width), ((float) i4) / ((float) this.height));
        matrix.postTranslate(((float) i) / ((float) this.width), ((float) i2) / ((float) this.height));
        return new TextureBufferImpl(i5, i6, this.type, this.f2997id, matrix, this.surfaceTextureHelper, new Runnable() {
            /* class p114io.agora.rtc.p115gl.TextureBufferImpl.RunnableC48931 */

            public void run() {
                TextureBufferImpl.this.release();
            }
        });
    }
}
