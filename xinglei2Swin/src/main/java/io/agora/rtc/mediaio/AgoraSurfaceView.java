package io.agora.rtc.mediaio;

import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceHolder.Callback;
import android.view.SurfaceView;
import io.agora.rtc.gl.EglBase.Context;
import io.agora.rtc.gl.RendererCommon.GlDrawer;
import io.agora.rtc.mediaio.MediaIO.BufferType;
import io.agora.rtc.mediaio.MediaIO.PixelFormat;
import io.agora.rtc.utils.ThreadUtils;
import java.nio.ByteBuffer;

public class AgoraSurfaceView extends SurfaceView implements IVideoSink, Callback {
    private static final String TAG = AgoraSurfaceView.class.getSimpleName();
    private int[] mConfigAttributes;
    private GlDrawer mDrawer;
    private Context mEglContext;
    private BaseVideoRenderer mRender = new BaseVideoRenderer(TAG);

    public void surfaceCreated(SurfaceHolder surfaceHolder) {
    }

    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
    }

    public AgoraSurfaceView(android.content.Context context) {
        super(context);
        this.mRender.setRenderView((SurfaceView) this, (Callback) this);
    }

    public AgoraSurfaceView(android.content.Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mRender.setRenderView((SurfaceView) this, (Callback) this);
    }

    public void init(Context context) {
        this.mEglContext = context;
    }

    public void init(Context context, int[] iArr, GlDrawer glDrawer) {
        this.mEglContext = context;
        this.mConfigAttributes = iArr;
        this.mDrawer = glDrawer;
    }

    public long getEGLContextHandle() {
        return this.mRender.getEGLContextHandle();
    }

    public void setBufferType(BufferType bufferType) {
        this.mRender.setBufferType(bufferType);
    }

    public void setPixelFormat(PixelFormat pixelFormat) {
        this.mRender.setPixelFormat(pixelFormat);
    }

    public void setMirror(boolean z) {
        this.mRender.getEglRender().setMirror(z);
    }

    public boolean onInitialize() {
        int[] iArr = this.mConfigAttributes;
        if (iArr != null) {
            GlDrawer glDrawer = this.mDrawer;
            if (glDrawer != null) {
                this.mRender.init(this.mEglContext, iArr, glDrawer);
                return true;
            }
        }
        this.mRender.init(this.mEglContext);
        return true;
    }

    public boolean onStart() {
        return this.mRender.start();
    }

    public void onStop() {
        this.mRender.stop();
    }

    public void onDispose() {
        this.mRender.release();
    }

    public void consumeByteBufferFrame(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j) {
        this.mRender.consume(byteBuffer, i, i2, i3, i4, j);
    }

    public void consumeByteArrayFrame(byte[] bArr, int i, int i2, int i3, int i4, long j) {
        this.mRender.consume(bArr, i, i2, i3, i4, j);
    }

    public void consumeTextureFrame(int i, int i2, int i3, int i4, int i5, long j, float[] fArr) {
        this.mRender.consume(i, i2, i3, i4, i5, j, fArr);
    }

    public int getBufferType() {
        int bufferType = this.mRender.getBufferType();
        if (bufferType != -1) {
            return bufferType;
        }
        throw new IllegalArgumentException("Buffer type is not set");
    }

    public int getPixelFormat() {
        int pixelFormat = this.mRender.getPixelFormat();
        if (pixelFormat != -1) {
            return pixelFormat;
        }
        throw new IllegalArgumentException("Pixel format is not set");
    }

    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        surfaceHolder = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("surfaceChanged: format: ");
        stringBuilder.append(i);
        stringBuilder.append(" size: ");
        stringBuilder.append(i2);
        stringBuilder.append("x");
        stringBuilder.append(i3);
        Log.i(surfaceHolder, stringBuilder.toString());
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ThreadUtils.checkIsOnMainThread();
        this.mRender.getEglRender().setLayoutAspectRatio(((float) (i3 - i)) / ((float) (i4 - i2)));
    }
}
