package pl.droidsonroids.gif;

import a.b.a.q;
import a.b.a.x;
import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.Surface;
import com.yalantis.ucrop.view.CropImageView;
import e.a.a.d.c.b;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class GifInfoHandle {

    /* renamed from: a  reason: collision with root package name */
    private volatile long f13150a;

    static {
        n.b(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GifInfoHandle() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static GifInfoHandle a(ContentResolver contentResolver, Uri uri) throws IOException {
        if (b.SCHEME_FILE_TAG.equals(uri.getScheme())) {
            return new GifInfoHandle(uri.getPath());
        }
        return new GifInfoHandle(contentResolver.openAssetFileDescriptor(uri, "r"));
    }

    private static native void bindSurface(long j2, Surface surface, long[] jArr);

    private static native void free(long j2);

    private static native long getAllocationByteCount(long j2);

    private static native String getComment(long j2);

    private static native int getCurrentFrameIndex(long j2);

    private static native int getCurrentLoop(long j2);

    private static native int getCurrentPosition(long j2);

    private static native int getDuration(long j2);

    private static native int getFrameDuration(long j2, int i2);

    private static native int getHeight(long j2);

    private static native int getLoopCount(long j2);

    private static native long getMetadataByteCount(long j2);

    private static native int getNativeErrorCode(long j2);

    private static native int getNumberOfFrames(long j2);

    private static native long[] getSavedState(long j2);

    private static native long getSourceLength(long j2);

    private static native int getWidth(long j2);

    private static native void glTexImage2D(long j2, int i2, int i3);

    private static native void glTexSubImage2D(long j2, int i2, int i3);

    private static native void initTexImageDescriptor(long j2);

    private static native boolean isAnimationCompleted(long j2);

    private static native boolean isOpaque(long j2);

    static native long openByteArray(byte[] bArr) throws GifIOException;

    static native long openDirectByteBuffer(ByteBuffer byteBuffer) throws GifIOException;

    static native long openFd(FileDescriptor fileDescriptor, long j2) throws GifIOException;

    static native long openFile(String str) throws GifIOException;

    static native long openStream(InputStream inputStream) throws GifIOException;

    private static native void postUnbindSurface(long j2);

    private static native long renderFrame(long j2, Bitmap bitmap);

    private static native boolean reset(long j2);

    private static native long restoreRemainder(long j2);

    private static native int restoreSavedState(long j2, long[] jArr, Bitmap bitmap);

    private static native void saveRemainder(long j2);

    private static native void seekToFrame(long j2, int i2, Bitmap bitmap);

    private static native void seekToFrameGL(long j2, int i2);

    private static native void seekToTime(long j2, int i2, Bitmap bitmap);

    private static native void setLoopCount(long j2, char c2);

    private static native void setOptions(long j2, char c2, boolean z);

    private static native void setSpeedFactor(long j2, float f2);

    private static native void startDecoderThread(long j2);

    private static native void stopDecoderThread(long j2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized String b() {
        return getComment(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(@x(from = 0, to = 65535) int i2) {
        if (i2 < 0 || i2 > 65535) {
            throw new IllegalArgumentException("Loop count of range <0, 65535>");
        }
        synchronized (this) {
            setLoopCount(this.f13150a, (char) i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized int d() {
        return getCurrentLoop(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized int e() {
        return getCurrentPosition(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized int f() {
        return getDuration(this.f13150a);
    }

    protected void finalize() throws Throwable {
        try {
            t();
        } finally {
            super.finalize();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized int g() {
        return getHeight(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized int h() {
        return getLoopCount(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized long i() {
        return getMetadataByteCount(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized int j() {
        return getNativeErrorCode(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized int k() {
        return getNumberOfFrames(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized long[] l() {
        return getSavedState(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized long m() {
        return getSourceLength(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized int n() {
        return getWidth(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o() {
        initTexImageDescriptor(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean p() {
        return isAnimationCompleted(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean q() {
        return isOpaque(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean r() {
        return this.f13150a == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void s() {
        postUnbindSurface(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void t() {
        free(this.f13150a);
        this.f13150a = 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean u() {
        return reset(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized long v() {
        return restoreRemainder(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void w() {
        saveRemainder(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x() {
        startDecoderThread(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y() {
        stopDecoderThread(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GifInfoHandle(FileDescriptor fileDescriptor) throws GifIOException {
        this.f13150a = openFd(fileDescriptor, 0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void b(@x(from = 0, to = 2147483647L) int i2, Bitmap bitmap) {
        seekToTime(this.f13150a, i2, bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GifInfoHandle(byte[] bArr) throws GifIOException {
        this.f13150a = openByteArray(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized long a(Bitmap bitmap) {
        return renderFrame(this.f13150a, bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(int i2, int i3) {
        glTexSubImage2D(this.f13150a, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Surface surface, long[] jArr) {
        bindSurface(this.f13150a, surface, jArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(@x(from = 0) int i2) {
        if (i2 < 0 || i2 >= getNumberOfFrames(this.f13150a)) {
            throw new IndexOutOfBoundsException("Frame index is out of bounds");
        }
        seekToFrameGL(this.f13150a, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized int c() {
        return getCurrentFrameIndex(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GifInfoHandle(ByteBuffer byteBuffer) throws GifIOException {
        this.f13150a = openDirectByteBuffer(byteBuffer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@q(from = 0.0d, fromInclusive = false) float f2) {
        if (f2 <= CropImageView.DEFAULT_ASPECT_RATIO || Float.isNaN(f2)) {
            throw new IllegalArgumentException("Speed factor is not positive");
        }
        if (f2 < 4.656613E-10f) {
            f2 = 4.656613E-10f;
        }
        synchronized (this) {
            setSpeedFactor(this.f13150a, f2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GifInfoHandle(String str) throws GifIOException {
        this.f13150a = openFile(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GifInfoHandle(InputStream inputStream) throws GifIOException {
        if (inputStream.markSupported()) {
            this.f13150a = openStream(inputStream);
            return;
        }
        throw new IllegalArgumentException("InputStream does not support marking");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(@x(from = 0, to = 2147483647L) int i2, Bitmap bitmap) {
        seekToFrame(this.f13150a, i2, bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized long a() {
        return getAllocationByteCount(this.f13150a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GifInfoHandle(AssetFileDescriptor assetFileDescriptor) throws IOException {
        try {
            this.f13150a = openFd(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset());
        } finally {
            try {
                assetFileDescriptor.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized int a(long[] jArr, Bitmap bitmap) {
        return restoreSavedState(this.f13150a, jArr, bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(@x(from = 0) int i2) {
        int frameDuration;
        synchronized (this) {
            if (i2 >= 0) {
                if (i2 < getNumberOfFrames(this.f13150a)) {
                    frameDuration = getFrameDuration(this.f13150a, i2);
                }
            }
            throw new IndexOutOfBoundsException("Frame index is out of bounds");
        }
        return frameDuration;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(char c2, boolean z) {
        setOptions(this.f13150a, c2, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i2, int i3) {
        glTexImage2D(this.f13150a, i2, i3);
    }
}
