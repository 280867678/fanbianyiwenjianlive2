package com.bumptech.glide.load.p281q.p282d;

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
public final class C3786s {

    /* renamed from: a */
    public static final boolean f14595a;

    /* renamed from: b */
    public static final boolean f14596b;

    /* renamed from: c */
    private static final File f14597c;

    /* renamed from: d */
    private static volatile C3786s f14598d;

    /* renamed from: e */
    private static volatile int f14599e;

    /* renamed from: g */
    private final int f14601g;

    /* renamed from: h */
    private final int f14602h;

    /* renamed from: i */
    private int f14603i;

    /* renamed from: j */
    private boolean f14604j = true;

    /* renamed from: k */
    private final AtomicBoolean f14605k = new AtomicBoolean(false);

    /* renamed from: f */
    private final boolean f14600f = m16790f();

    static {
        int i = Build.VERSION.SDK_INT;
        boolean z = true;
        f14595a = i < 29;
        if (i < 26) {
            z = false;
        }
        f14596b = z;
        f14597c = new File("/proc/self/fd");
        f14599e = -1;
    }

    C3786s() {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f14601g = 20000;
            this.f14602h = 0;
            return;
        }
        this.f14601g = 700;
        this.f14602h = 128;
    }

    /* renamed from: a */
    private boolean m16786a() {
        return f14595a && !this.f14605k.get();
    }

    /* renamed from: b */
    public static C3786s m16787b() {
        if (f14598d == null) {
            synchronized (C3786s.class) {
                if (f14598d == null) {
                    f14598d = new C3786s();
                }
            }
        }
        return f14598d;
    }

    /* renamed from: c */
    private int m16788c() {
        return f14599e != -1 ? f14599e : this.f14601g;
    }

    /* renamed from: d */
    private synchronized boolean m16789d() {
        boolean z = true;
        int i = this.f14603i + 1;
        this.f14603i = i;
        if (i >= 50) {
            this.f14603i = 0;
            int length = f14597c.list().length;
            long m16788c = m16788c();
            if (length >= m16788c) {
                z = false;
            }
            this.f14604j = z;
            if (!z && Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + m16788c);
            }
        }
        return this.f14604j;
    }

    /* renamed from: f */
    private static boolean m16790f() {
        return !m16791g() && !m16792h();
    }

    /* renamed from: g */
    private static boolean m16791g() {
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
    private static boolean m16792h() {
        if (Build.VERSION.SDK_INT != 27) {
            return false;
        }
        return Arrays.asList("LG-M250", "LG-M320", "LG-Q710AL", "LG-Q710PL", "LGM-K121K", "LGM-K121L", "LGM-K121S", "LGM-X320K", "LGM-X320L", "LGM-X320S", "LGM-X401L", "LGM-X401S", "LM-Q610.FG", "LM-Q610.FGN", "LM-Q617.FG", "LM-Q617.FGN", "LM-Q710.FG", "LM-Q710.FGN", "LM-X220PM", "LM-X220QMA", "LM-X410PM").contains(Build.MODEL);
    }

    /* renamed from: e */
    public boolean mo13392e(int i, int i2, boolean z, boolean z2) {
        if (!z) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        } else if (!this.f14600f) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by device model");
            }
            return false;
        } else if (!f14596b) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
            }
            return false;
        } else if (m16786a()) {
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
            int i3 = this.f14602h;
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
            } else if (m16789d()) {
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
    public boolean mo13393i(int i, int i2, BitmapFactory.Options options, boolean z, boolean z2) {
        boolean mo13392e = mo13392e(i, i2, z, z2);
        if (mo13392e) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return mo13392e;
    }
}
