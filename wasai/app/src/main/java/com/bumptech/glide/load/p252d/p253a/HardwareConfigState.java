package com.bumptech.glide.load.p252d.p253a;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import java.io.File;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.d.a.q */
/* loaded from: classes.dex */
public final class HardwareConfigState {

    /* renamed from: a */
    private static final File f14239a = new File("/proc/self/fd");

    /* renamed from: d */
    private static volatile HardwareConfigState f14240d;

    /* renamed from: b */
    private volatile int f14241b;

    /* renamed from: c */
    private volatile boolean f14242c = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static HardwareConfigState m10634a() {
        if (f14240d == null) {
            synchronized (HardwareConfigState.class) {
                if (f14240d == null) {
                    f14240d = new HardwareConfigState();
                }
            }
        }
        return f14240d;
    }

    private HardwareConfigState() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(26)
    /* renamed from: a */
    public boolean m10633a(int i, int i2, BitmapFactory.Options options, DecodeFormat bVar, boolean z, boolean z2) {
        if (!z || Build.VERSION.SDK_INT < 26 || z2) {
            return false;
        }
        boolean z3 = i >= 128 && i2 >= 128 && m10632b();
        if (z3) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return z3;
    }

    /* renamed from: b */
    private synchronized boolean m10632b() {
        int i = this.f14241b + 1;
        this.f14241b = i;
        if (i >= 50) {
            boolean z = false;
            this.f14241b = 0;
            int length = f14239a.list().length;
            if (length < 700) {
                z = true;
            }
            this.f14242c = z;
            if (!this.f14242c && Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit 700");
            }
        }
        return this.f14242c;
    }
}
