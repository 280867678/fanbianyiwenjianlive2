package com.bumptech.glide.load.p285q.p286d;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.bumptech.glide.load.q.d.s */
/* loaded from: classes.dex */
public final class C3877s {

    /* renamed from: a */
    public static final boolean f14774a;

    /* renamed from: b */
    public static final boolean f14775b;

    /* renamed from: c */
    private static final File f14776c;

    /* renamed from: d */
    private static volatile C3877s f14777d;

    /* renamed from: e */
    private static volatile int f14778e;

    /* renamed from: g */
    private final int f14780g;

    /* renamed from: h */
    private final int f14781h;

    /* renamed from: i */
    private int f14782i;

    /* renamed from: j */
    private boolean f14783j = true;

    /* renamed from: k */
    private final AtomicBoolean f14784k = new AtomicBoolean(false);

    /* renamed from: f */
    private final boolean f14779f = m14357f();

    static {
        int i = Build.VERSION.SDK_INT;
        boolean z = true;
        f14774a = i < 29;
        if (i < 26) {
            z = false;
        }
        f14775b = z;
        f14776c = new File("/proc/self/fd");
        f14778e = -1;
    }

    C3877s() {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f14780g = 20000;
            this.f14781h = 0;
            return;
        }
        this.f14780g = 700;
        this.f14781h = 128;
    }

    /* renamed from: a */
    private boolean m14362a() {
        return f14774a && !this.f14784k.get();
    }

    /* renamed from: b */
    public static C3877s m14361b() {
        if (f14777d == null) {
            synchronized (C3877s.class) {
                if (f14777d == null) {
                    f14777d = new C3877s();
                }
            }
        }
        return f14777d;
    }

    /* renamed from: c */
    private int m14360c() {
        return f14778e != -1 ? f14778e : this.f14780g;
    }

    /* renamed from: d */
    private synchronized boolean m14359d() {
        boolean z = true;
        int i = this.f14782i + 1;
        this.f14782i = i;
        if (i >= 50) {
            this.f14782i = 0;
            int length = f14776c.list().length;
            long m14360c = m14360c();
            if (length >= m14360c) {
                z = false;
            }
            this.f14783j = z;
            if (!z && Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + m14360c);
            }
        }
        return this.f14783j;
    }

    /* renamed from: f */
    private static boolean m14357f() {
        return !m14356g() && !m14355h();
    }

    /* renamed from: g */
    private static boolean m14356g() {
        if (Build.VERSION.SDK_INT != 26) {
            return false;
        }
        for (String str : Arrays.asList("SC-04J", "SM-N935", "SM-J720", "SM-G570F", "SM-G570M", "SM-G960", "SM-G965", "SM-G935", "SM-G930", "SM-A520", "SM-A720F", "moto e5", "moto e5 play", "moto e5 plus", "moto e5 cruise", "moto g(6) forge", "moto g(6) play")) {
            if (Build.MODEL.startsWith(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    private static boolean m14355h() {
        if (Build.VERSION.SDK_INT != 27) {
            return false;
        }
        return Arrays.asList("LG-M250", "LG-M320", "LG-Q710AL", "LG-Q710PL", "LGM-K121K", "LGM-K121L", "LGM-K121S", "LGM-X320K", "LGM-X320L", "LGM-X320S", "LGM-X401L", "LGM-X401S", "LM-Q610.FG", "LM-Q610.FGN", "LM-Q617.FG", "LM-Q617.FGN", "LM-Q710.FG", "LM-Q710.FGN", "LM-X220PM", "LM-X220QMA", "LM-X410PM").contains(Build.MODEL);
    }

    /* renamed from: e */
    public boolean m14358e(int i, int i2, boolean z, boolean z2) {
        if (!z) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        } else if (!this.f14779f) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by device model");
            }
            return false;
        } else if (!f14775b) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
            }
            return false;
        } else if (m14362a()) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by app state");
            }
            return false;
        } else if (z2) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
            }
            return false;
        } else {
            int i3 = this.f14781h;
            if (i < i3) {
                if (Log.isLoggable("HardwareConfig", 2)) {
                    Log.v("HardwareConfig", "Hardware config disallowed because width is too small");
                }
                return false;
            } else if (i2 < i3) {
                if (Log.isLoggable("HardwareConfig", 2)) {
                    Log.v("HardwareConfig", "Hardware config disallowed because height is too small");
                }
                return false;
            } else if (m14359d()) {
                return true;
            } else {
                if (Log.isLoggable("HardwareConfig", 2)) {
                    Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
                }
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(26)
    /* renamed from: i */
    public boolean m14354i(int i, int i2, BitmapFactory.Options options, boolean z, boolean z2) {
        boolean m14358e = m14358e(i, i2, z, z2);
        if (m14358e) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return m14358e;
    }
}
