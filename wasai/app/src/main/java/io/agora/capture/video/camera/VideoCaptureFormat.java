package io.agora.capture.video.camera;

/* loaded from: classes2.dex */
public class VideoCaptureFormat {
    private int mFrameRate;
    private int mHeight;
    private int mPixelFormat;
    private int mTexFormat;
    private int mWidth;

    /* JADX INFO: Access modifiers changed from: package-private */
    public VideoCaptureFormat(int i, int i2, int i3, int i4, int i5) {
        this.mWidth = i;
        this.mHeight = i2;
        this.mFrameRate = i3;
        this.mPixelFormat = i4;
        this.mTexFormat = i5;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public void setWidth(int i) {
        this.mWidth = i;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public void setHeight(int i) {
        this.mHeight = i;
    }

    public int getFrameRate() {
        return this.mFrameRate;
    }

    public int getPixelFormat() {
        return this.mPixelFormat;
    }

    public void setPixelFormat(int i) {
        this.mPixelFormat = i;
    }

    public int getTexFormat() {
        return this.mTexFormat;
    }

    public void setTexFormat(int i) {
        this.mTexFormat = i;
    }

    public String toString() {
        return "VideoCaptureFormat{mFormat=" + this.mPixelFormat + "mFrameRate=" + this.mFrameRate + ", mWidth=" + this.mWidth + ", mHeight=" + this.mHeight + '}';
    }

    public VideoCaptureFormat copy() {
        return new VideoCaptureFormat(this.mWidth, this.mHeight, this.mFrameRate, this.mPixelFormat, this.mTexFormat);
    }
}
