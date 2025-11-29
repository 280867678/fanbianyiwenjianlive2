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
    static final int f13973a = 128;

    /* renamed from: b */
    private static final int f13974b = 0;

    /* renamed from: c */
    private static final File f13975c = new File("/proc/self/fd");

    /* renamed from: d */
    private static final int f13976d = 50;

    /* renamed from: e */
    private static final int f13977e = 700;

    /* renamed from: f */
    private static final int f13978f = 20000;

    /* renamed from: g */
    private static volatile HardwareConfigState f13979g;

    /* renamed from: i */
    private final int f13981i;

    /* renamed from: j */
    private final int f13982j;
    @GuardedBy("this")

    /* renamed from: k */
    private int f13983k;
    @GuardedBy("this")

    /* renamed from: l */
    private boolean f13984l = true;

    /* renamed from: h */
    private final boolean f13980h = m27762b();

    /* renamed from: a */
    public static HardwareConfigState m27765a() {
        if (f13979g == null) {
            synchronized (HardwareConfigState.class) {
                if (f13979g == null) {
                    f13979g = new HardwareConfigState();
                }
            }
        }
        return f13979g;
    }

    @VisibleForTesting
    HardwareConfigState() {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f13981i = f13978f;
            this.f13982j = 0;
            return;
        }
        this.f13981i = 700;
        this.f13982j = 128;
    }

    /* renamed from: a */
    public boolean m27763a(int i, int i2, boolean z, boolean z2) {
        int i3;
        return z && this.f13980h && Build.VERSION.SDK_INT >= 26 && !z2 && i >= (i3 = this.f13982j) && i2 >= i3 && m27761c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(26)
    /* renamed from: a */
    public boolean m27764a(int i, int i2, BitmapFactory.Options options, boolean z, boolean z2) {
        boolean a = m27763a(i, i2, z, z2);
        if (a) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    private static boolean m27762b() {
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
    private synchronized boolean m27761c() {
        int i = this.f13983k + 1;
        this.f13983k = i;
        if (i >= 50) {
            boolean z = false;
            this.f13983k = 0;
            int length = f13975c.list().length;
            if (length < this.f13981i) {
                z = true;
            }
            this.f13984l = z;
            if (!this.f13984l && Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + this.f13981i);
            }
        }
        return this.f13984l;
    }
}
