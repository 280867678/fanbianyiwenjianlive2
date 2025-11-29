package com.bumptech.glide.load.p280q.p281d;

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
public final class C3804s {

    /* renamed from: a */
    public static final boolean f14601a;

    /* renamed from: b */
    public static final boolean f14602b;

    /* renamed from: c */
    private static final File f14603c;

    /* renamed from: d */
    private static volatile C3804s f14604d;

    /* renamed from: e */
    private static volatile int f14605e;

    /* renamed from: g */
    private final int f14607g;

    /* renamed from: h */
    private final int f14608h;

    /* renamed from: i */
    private int f14609i;

    /* renamed from: j */
    private boolean f14610j = true;

    /* renamed from: k */
    private final AtomicBoolean f14611k = new AtomicBoolean(false);

    /* renamed from: f */
    private final boolean f14606f = m13446f();

    static {
        int i = Build.VERSION.SDK_INT;
        boolean z = true;
        f14601a = i < 29;
        if (i < 26) {
            z = false;
        }
        f14602b = z;
        f14603c = new File("/proc/self/fd");
        f14605e = -1;
    }

    C3804s() {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f14607g = 20000;
            this.f14608h = 0;
            return;
        }
        this.f14607g = 700;
        this.f14608h = 128;
    }

    /* renamed from: a */
    private boolean m13451a() {
        return f14601a && !this.f14611k.get();
    }

    /* renamed from: b */
    public static C3804s m13450b() {
        if (f14604d == null) {
            synchronized (C3804s.class) {
                if (f14604d == null) {
                    f14604d = new C3804s();
                }
            }
        }
        return f14604d;
    }

    /* renamed from: c */
    private int m13449c() {
        return f14605e != -1 ? f14605e : this.f14607g;
    }

    /* renamed from: d */
    private synchronized boolean m13448d() {
        boolean z = true;
        int i = this.f14609i + 1;
        this.f14609i = i;
        if (i >= 50) {
            this.f14609i = 0;
            int length = f14603c.list().length;
            long m13449c = m13449c();
            if (length >= m13449c) {
                z = false;
            }
            this.f14610j = z;
            if (!z && Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + m13449c);
            }
        }
        return this.f14610j;
    }

    /* renamed from: f */
    private static boolean m13446f() {
        return !m13445g() && !m13444h();
    }

    /* renamed from: g */
    private static boolean m13445g() {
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
    private static boolean m13444h() {
        if (Build.VERSION.SDK_INT != 27) {
            return false;
        }
        return Arrays.asList("LG-M250", "LG-M320", "LG-Q710AL", "LG-Q710PL", "LGM-K121K", "LGM-K121L", "LGM-K121S", "LGM-X320K", "LGM-X320L", "LGM-X320S", "LGM-X401L", "LGM-X401S", "LM-Q610.FG", "LM-Q610.FGN", "LM-Q617.FG", "LM-Q617.FGN", "LM-Q710.FG", "LM-Q710.FGN", "LM-X220PM", "LM-X220QMA", "LM-X410PM").contains(Build.MODEL);
    }

    /* renamed from: e */
    public boolean m13447e(int i, int i2, boolean z, boolean z2) {
        if (!z) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        } else if (!this.f14606f) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by device model");
            }
            return false;
        } else if (!f14602b) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
            }
            return false;
        } else if (m13451a()) {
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
            int i3 = this.f14608h;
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
            } else if (m13448d()) {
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
    public boolean m13443i(int i, int i2, BitmapFactory.Options options, boolean z, boolean z2) {
        boolean m13447e = m13447e(i, i2, z, z2);
        if (m13447e) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return m13447e;
    }
}
