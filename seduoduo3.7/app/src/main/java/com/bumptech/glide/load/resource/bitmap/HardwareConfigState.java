package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class HardwareConfigState {

    /* renamed from: a */
    public static final boolean f11994a;

    /* renamed from: b */
    public static final boolean f11995b;

    /* renamed from: c */
    public static final File f11996c;

    /* renamed from: d */
    public static volatile HardwareConfigState f11997d;

    /* renamed from: e */
    public static volatile int f11998e;

    /* renamed from: g */
    public final int f12000g;

    /* renamed from: h */
    public final int f12001h;

    /* renamed from: i */
    public int f12002i;

    /* renamed from: j */
    public boolean f12003j = true;

    /* renamed from: k */
    public final AtomicBoolean f12004k = new AtomicBoolean(false);

    /* renamed from: f */
    public final boolean f11999f = m32514e();

    static {
        boolean z = true;
        f11994a = Build.VERSION.SDK_INT < 29;
        if (Build.VERSION.SDK_INT < 26) {
            z = false;
        }
        f11995b = z;
        f11996c = new File("/proc/self/fd");
        f11998e = -1;
    }

    @VisibleForTesting
    public HardwareConfigState() {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f12000g = 20000;
            this.f12001h = 0;
            return;
        }
        this.f12000g = 700;
        this.f12001h = 128;
    }

    /* renamed from: b */
    public static HardwareConfigState m32517b() {
        if (f11997d == null) {
            synchronized (HardwareConfigState.class) {
                if (f11997d == null) {
                    f11997d = new HardwareConfigState();
                }
            }
        }
        return f11997d;
    }

    /* renamed from: e */
    public static boolean m32514e() {
        return !m32513f() && !m32512g();
    }

    /* renamed from: f */
    public static boolean m32513f() {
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

    /* renamed from: g */
    public static boolean m32512g() {
        if (Build.VERSION.SDK_INT != 27) {
            return false;
        }
        return Arrays.asList("LG-M250", "LG-M320", "LG-Q710AL", "LG-Q710PL", "LGM-K121K", "LGM-K121L", "LGM-K121S", "LGM-X320K", "LGM-X320L", "LGM-X320S", "LGM-X401L", "LGM-X401S", "LM-Q610.FG", "LM-Q610.FGN", "LM-Q617.FG", "LM-Q617.FGN", "LM-Q710.FG", "LM-Q710.FGN", "LM-X220PM", "LM-X220QMA", "LM-X410PM").contains(Build.MODEL);
    }

    /* renamed from: a */
    public boolean m32518a(int i, int i2, boolean z, boolean z2) {
        if (!z) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        } else if (!this.f11999f) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by device model");
            }
            return false;
        } else if (!f11995b) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
            }
            return false;
        } else if (m32520a()) {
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
            int i3 = this.f12001h;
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
            } else if (m32515d()) {
                return true;
            } else {
                if (Log.isLoggable("HardwareConfig", 2)) {
                    Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
                }
                return false;
            }
        }
    }

    /* renamed from: c */
    public final int m32516c() {
        if (f11998e != -1) {
            return f11998e;
        }
        return this.f12000g;
    }

    /* renamed from: d */
    public final synchronized boolean m32515d() {
        int i = this.f12002i + 1;
        this.f12002i = i;
        if (i >= 50) {
            boolean z = false;
            this.f12002i = 0;
            int length = f11996c.list().length;
            long c = m32516c();
            if (length < c) {
                z = true;
            }
            this.f12003j = z;
            if (!this.f12003j && Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + c);
            }
        }
        return this.f12003j;
    }

    /* renamed from: a */
    public final boolean m32520a() {
        return f11994a && !this.f12004k.get();
    }

    @TargetApi(26)
    /* renamed from: a */
    public boolean m32519a(int i, int i2, BitmapFactory.Options options, boolean z, boolean z2) {
        boolean a = m32518a(i, i2, z, z2);
        if (a) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return a;
    }
}
