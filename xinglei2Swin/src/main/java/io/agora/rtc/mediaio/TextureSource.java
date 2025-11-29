package io.agora.rtc.mediaio;

import android.graphics.SurfaceTexture;
import io.agora.rtc.gl.EglBase.Context;
import io.agora.rtc.mediaio.MediaIO.CaptureType;
import io.agora.rtc.mediaio.MediaIO.ContentHint;
import io.agora.rtc.mediaio.SurfaceTextureHelper.OnTextureFrameAvailableListener;
import java.lang.ref.WeakReference;

public abstract class TextureSource implements IVideoSource, OnTextureFrameAvailableListener {
    protected WeakReference<IVideoFrameConsumer> mConsumer;
    protected int mHeight;
    protected int mPixelFormat = 11;
    protected SurfaceTextureHelper mSurfaceTextureHelper;
    protected int mWidth;

    public int getBufferType() {
        return 3;
    }

    protected abstract void onCapturerClosed();

    protected abstract boolean onCapturerOpened();

    protected abstract boolean onCapturerStarted();

    protected abstract void onCapturerStopped();

    public TextureSource(Context context, int i, int i2) {
        this.mWidth = i;
        this.mHeight = i2;
        this.mSurfaceTextureHelper = SurfaceTextureHelper.create("TexCamThread", context);
        this.mSurfaceTextureHelper.getSurfaceTexture().setDefaultBufferSize(i, i2);
        this.mSurfaceTextureHelper.startListening(this);
    }

    public boolean onInitialize(IVideoFrameConsumer iVideoFrameConsumer) {
        this.mConsumer = new WeakReference(iVideoFrameConsumer);
        return onCapturerOpened();
    }

    public boolean onStart() {
        return onCapturerStarted();
    }

    public void onStop() {
        onCapturerStopped();
    }

    public void onDispose() {
        this.mConsumer = null;
        onCapturerClosed();
    }

    public int getCaptureType() {
        return CaptureType.CAMERA.intValue();
    }

    public int getContentHint() {
        return ContentHint.NONE.intValue();
    }

    public void onTextureFrameAvailable(int i, float[] fArr, long j) {
        this.mSurfaceTextureHelper.returnTextureFrame();
    }

    public SurfaceTexture getSurfaceTexture() {
        return this.mSurfaceTextureHelper.getSurfaceTexture();
    }

    public Context getEglContext() {
        return this.mSurfaceTextureHelper.getEglContext();
    }

    public void release() {
        this.mSurfaceTextureHelper.stopListening();
        this.mSurfaceTextureHelper.dispose();
        this.mSurfaceTextureHelper = null;
    }
}
