package p114io.agora.rtc.mediaio;

import android.graphics.SurfaceTexture;
import java.lang.ref.WeakReference;
import p114io.agora.rtc.mediaio.MediaIO;
import p114io.agora.rtc.mediaio.SurfaceTextureHelper;
import p114io.agora.rtc.p115gl.EglBase;

/* renamed from: io.agora.rtc.mediaio.TextureSource */
public abstract class TextureSource implements IVideoSource, SurfaceTextureHelper.OnTextureFrameAvailableListener {
    protected WeakReference<IVideoFrameConsumer> mConsumer;
    protected int mHeight;
    protected int mPixelFormat = 11;
    protected SurfaceTextureHelper mSurfaceTextureHelper;
    protected int mWidth;

    @Override // p114io.agora.rtc.mediaio.IVideoSource
    public int getBufferType() {
        return 3;
    }

    /* access modifiers changed from: protected */
    public abstract void onCapturerClosed();

    /* access modifiers changed from: protected */
    public abstract boolean onCapturerOpened();

    /* access modifiers changed from: protected */
    public abstract boolean onCapturerStarted();

    /* access modifiers changed from: protected */
    public abstract void onCapturerStopped();

    public TextureSource(EglBase.Context context, int i, int i2) {
        this.mWidth = i;
        this.mHeight = i2;
        this.mSurfaceTextureHelper = SurfaceTextureHelper.create("TexCamThread", context);
        this.mSurfaceTextureHelper.getSurfaceTexture().setDefaultBufferSize(i, i2);
        this.mSurfaceTextureHelper.startListening(this);
    }

    @Override // p114io.agora.rtc.mediaio.IVideoSource
    public boolean onInitialize(IVideoFrameConsumer iVideoFrameConsumer) {
        this.mConsumer = new WeakReference<>(iVideoFrameConsumer);
        return onCapturerOpened();
    }

    @Override // p114io.agora.rtc.mediaio.IVideoSource
    public boolean onStart() {
        return onCapturerStarted();
    }

    @Override // p114io.agora.rtc.mediaio.IVideoSource
    public void onStop() {
        onCapturerStopped();
    }

    @Override // p114io.agora.rtc.mediaio.IVideoSource
    public void onDispose() {
        this.mConsumer = null;
        onCapturerClosed();
    }

    @Override // p114io.agora.rtc.mediaio.IVideoSource
    public int getCaptureType() {
        return MediaIO.CaptureType.CAMERA.intValue();
    }

    @Override // p114io.agora.rtc.mediaio.IVideoSource
    public int getContentHint() {
        return MediaIO.ContentHint.NONE.intValue();
    }

    @Override // p114io.agora.rtc.mediaio.SurfaceTextureHelper.OnTextureFrameAvailableListener
    public void onTextureFrameAvailable(int i, float[] fArr, long j) {
        this.mSurfaceTextureHelper.returnTextureFrame();
    }

    public SurfaceTexture getSurfaceTexture() {
        return this.mSurfaceTextureHelper.getSurfaceTexture();
    }

    public EglBase.Context getEglContext() {
        return this.mSurfaceTextureHelper.getEglContext();
    }

    public void release() {
        this.mSurfaceTextureHelper.stopListening();
        this.mSurfaceTextureHelper.dispose();
        this.mSurfaceTextureHelper = null;
    }
}
