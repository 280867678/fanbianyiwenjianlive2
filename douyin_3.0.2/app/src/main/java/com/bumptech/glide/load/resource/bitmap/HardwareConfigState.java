package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import java.io.File;

/* renamed from: com.bumptech.glide.load.resource.bitmap.u */
/* loaded from: classes.dex */
public final class HardwareConfigState {
    @VisibleForTesting

    /* renamed from: a */
    static final int f12229a = 128;

    /* renamed from: b */
    private static final int f12230b = 0;

    /* renamed from: c */
    private static final File f12231c = new File("/proc/self/fd");

    /* renamed from: d */
    private static final int f12232d = 50;

    /* renamed from: e */
    private static final int f12233e = 700;

    /* renamed from: f */
    private static final int f12234f = 20000;

    /* renamed from: g */
    private static volatile HardwareConfigState f12235g;

    /* renamed from: i */
    private final int f12237i;

    /* renamed from: j */
    private final int f12238j;
    @GuardedBy("this")

    /* renamed from: k */
    private int f12239k;
    @GuardedBy("this")

    /* renamed from: l */
    private boolean f12240l = true;

    /* renamed from: h */
    private final boolean f12236h = m24629b();

    /* renamed from: a */
    public static HardwareConfigState m24632a() {
        if (f12235g == null) {
            synchronized (HardwareConfigState.class) {
                if (f12235g == null) {
                    f12235g = new HardwareConfigState();
                }
            }
        }
        return f12235g;
    }

    @VisibleForTesting
    HardwareConfigState() {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f12237i = f12234f;
            this.f12238j = 0;
            return;
        }
        this.f12237i = 700;
        this.f12238j = 128;
    }

    /* renamed from: a */
    public boolean m24630a(int i, int i2, boolean z, boolean z2) {
        int i3;
        return z && this.f12236h && Build.VERSION.SDK_INT >= 26 && !z2 && i >= (i3 = this.f12238j) && i2 >= i3 && m24628c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(26)
    /* renamed from: a */
    public boolean m24631a(int i, int i2, BitmapFactory.Options options, boolean z, boolean z2) {
        boolean a = m24630a(i, i2, z, z2);
        if (a) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    private static boolean m24629b() {
        char c;
        if (Build.MODEL == null || Build.MODEL.length() < 7) {
            return true;
        }
        String substring = Build.MODEL.substring(0, 7);
        switch (substring.hashCode()) {
            case -1398613787:
                if (substring.equals("SM-A520")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -1398431166:
                if (substring.equals("SM-G930")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -1398431161:
                if (substring.equals("SM-G935")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1398431073:
                if (substring.equals("SM-G960")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1398431068:
                if (substring.equals("SM-G965")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1398343746:
                if (substring.equals("SM-J720")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1398222624:
                if (substring.equals("SM-N935")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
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

    /* renamed from: c */
    private synchronized boolean m24628c() {
        int i = this.f12239k + 1;
        this.f12239k = i;
        if (i >= 50) {
            boolean z = false;
            this.f12239k = 0;
            int length = f12231c.list().length;
            if (length < this.f12237i) {
                z = true;
            }
            this.f12240l = z;
            if (!this.f12240l && Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + this.f12237i);
            }
        }
        return this.f12240l;
    }
}
