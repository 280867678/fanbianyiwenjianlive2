package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import java.io.File;

/* compiled from: HardwareConfigState.java */
/* loaded from: classes.dex */
public final class u {
    @VisibleForTesting
    static final int f = 128;
    private static final int g = 0;
    private static final File h = new File("/proc/self/fd");
    private static final int i = 50;
    private static final int j = 700;
    private static final int k = 20000;
    private static volatile u l;

    /* renamed from: b  reason: collision with root package name */
    private final int f4131b;

    /* renamed from: c  reason: collision with root package name */
    private final int f4132c;
    @GuardedBy("this")

    /* renamed from: d  reason: collision with root package name */
    private int f4133d;
    @GuardedBy("this")
    private boolean e = true;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f4130a = c();

    @VisibleForTesting
    u() {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f4131b = k;
            this.f4132c = 0;
            return;
        }
        this.f4131b = 700;
        this.f4132c = 128;
    }

    public static u a() {
        if (l == null) {
            synchronized (u.class) {
                if (l == null) {
                    l = new u();
                }
            }
        }
        return l;
    }

    private synchronized boolean b() {
        int i2 = this.f4133d + 1;
        this.f4133d = i2;
        if (i2 >= 50) {
            boolean z = false;
            this.f4133d = 0;
            int length = h.list().length;
            if (length < this.f4131b) {
                z = true;
            }
            this.e = z;
            if (!this.e && Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + this.f4131b);
            }
        }
        return this.e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static boolean c() {
        char c2;
        String str = Build.MODEL;
        if (str == null || str.length() < 7) {
            return true;
        }
        String substring = Build.MODEL.substring(0, 7);
        switch (substring.hashCode()) {
            case -1398613787:
                if (substring.equals("SM-A520")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case -1398431166:
                if (substring.equals("SM-G930")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case -1398431161:
                if (substring.equals("SM-G935")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case -1398431073:
                if (substring.equals("SM-G960")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -1398431068:
                if (substring.equals("SM-G965")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case -1398343746:
                if (substring.equals("SM-J720")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case -1398222624:
                if (substring.equals("SM-N935")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return Build.VERSION.SDK_INT != 26;
            default:
                return true;
        }
    }

    public boolean a(int i2, int i3, boolean z, boolean z2) {
        int i4;
        return z && this.f4130a && Build.VERSION.SDK_INT >= 26 && !z2 && i2 >= (i4 = this.f4132c) && i3 >= i4 && b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(26)
    public boolean a(int i2, int i3, BitmapFactory.Options options, boolean z, boolean z2) {
        boolean a2 = a(i2, i3, z, z2);
        if (a2) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return a2;
    }
}
