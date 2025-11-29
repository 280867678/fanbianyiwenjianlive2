package d.b.a.q.r.c;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import d.b.a.q.b;
import java.io.File;

/* compiled from: HardwareConfigState.java */
/* loaded from: classes.dex */
final class s {

    /* renamed from: c  reason: collision with root package name */
    private static final int f6985c = 128;

    /* renamed from: d  reason: collision with root package name */
    private static final File f6986d = new File("/proc/self/fd");

    /* renamed from: e  reason: collision with root package name */
    private static final int f6987e = 50;

    /* renamed from: f  reason: collision with root package name */
    private static final int f6988f = 700;

    /* renamed from: g  reason: collision with root package name */
    private static volatile s f6989g;

    /* renamed from: a  reason: collision with root package name */
    private volatile int f6990a;

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f6991b = true;

    private s() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static s a() {
        if (f6989g == null) {
            synchronized (s.class) {
                if (f6989g == null) {
                    f6989g = new s();
                }
            }
        }
        return f6989g;
    }

    private synchronized boolean b() {
        int i2 = this.f6990a + 1;
        this.f6990a = i2;
        if (i2 >= 50) {
            boolean z = false;
            this.f6990a = 0;
            int length = f6986d.list().length;
            if (length < f6988f) {
                z = true;
            }
            this.f6991b = z;
            if (!this.f6991b && Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + f6988f);
            }
        }
        return this.f6991b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(26)
    public boolean a(int i2, int i3, BitmapFactory.Options options, b bVar, boolean z, boolean z2) {
        if (!z || Build.VERSION.SDK_INT < 26 || bVar == b.PREFER_ARGB_8888_DISALLOW_HARDWARE || z2) {
            return false;
        }
        boolean z3 = i2 >= 128 && i3 >= 128 && b();
        if (z3) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return z3;
    }
}
