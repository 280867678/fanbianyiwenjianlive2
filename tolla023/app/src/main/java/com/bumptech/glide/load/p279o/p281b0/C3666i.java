package com.bumptech.glide.load.p279o.p281b0;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* renamed from: com.bumptech.glide.load.o.b0.i */
/* loaded from: classes.dex */
public final class C3666i {

    /* renamed from: a */
    private final int f14341a;

    /* renamed from: b */
    private final int f14342b;

    /* renamed from: c */
    private final Context f14343c;

    /* renamed from: d */
    private final int f14344d;

    /* renamed from: com.bumptech.glide.load.o.b0.i$a */
    /* loaded from: classes.dex */
    public static final class C3667a {

        /* renamed from: a */
        static final int f14345a;

        /* renamed from: b */
        final Context f14346b;

        /* renamed from: c */
        ActivityManager f14347c;

        /* renamed from: d */
        AbstractC3669c f14348d;

        /* renamed from: f */
        float f14350f;

        /* renamed from: e */
        float f14349e = 2.0f;

        /* renamed from: g */
        float f14351g = 0.4f;

        /* renamed from: h */
        float f14352h = 0.33f;

        /* renamed from: i */
        int f14353i = 4194304;

        static {
            f14345a = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public C3667a(Context context) {
            this.f14350f = f14345a;
            this.f14346b = context;
            this.f14347c = (ActivityManager) context.getSystemService("activity");
            this.f14348d = new C3668b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !C3666i.m14727e(this.f14347c)) {
                return;
            }
            this.f14350f = 0.0f;
        }

        /* renamed from: a */
        public C3666i m14725a() {
            return new C3666i(this);
        }
    }

    /* renamed from: com.bumptech.glide.load.o.b0.i$b */
    /* loaded from: classes.dex */
    private static final class C3668b implements AbstractC3669c {

        /* renamed from: a */
        private final DisplayMetrics f14354a;

        C3668b(DisplayMetrics displayMetrics) {
            this.f14354a = displayMetrics;
        }

        @Override // com.bumptech.glide.load.p279o.p281b0.C3666i.AbstractC3669c
        /* renamed from: a */
        public int mo14724a() {
            return this.f14354a.heightPixels;
        }

        @Override // com.bumptech.glide.load.p279o.p281b0.C3666i.AbstractC3669c
        /* renamed from: b */
        public int mo14723b() {
            return this.f14354a.widthPixels;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.b0.i$c */
    /* loaded from: classes.dex */
    interface AbstractC3669c {
        /* renamed from: a */
        int mo14724a();

        /* renamed from: b */
        int mo14723b();
    }

    C3666i(C3667a c3667a) {
        this.f14343c = c3667a.f14346b;
        int i = m14727e(c3667a.f14347c) ? c3667a.f14353i / 2 : c3667a.f14353i;
        this.f14344d = i;
        int m14729c = m14729c(c3667a.f14347c, c3667a.f14351g, c3667a.f14352h);
        float mo14723b = c3667a.f14348d.mo14723b() * c3667a.f14348d.mo14724a() * 4;
        int round = Math.round(c3667a.f14350f * mo14723b);
        int round2 = Math.round(mo14723b * c3667a.f14349e);
        int i2 = m14729c - i;
        int i3 = round2 + round;
        if (i3 <= i2) {
            this.f14342b = round2;
            this.f14341a = round;
        } else {
            float f = i2;
            float f2 = c3667a.f14350f;
            float f3 = c3667a.f14349e;
            float f4 = f / (f2 + f3);
            this.f14342b = Math.round(f3 * f4);
            this.f14341a = Math.round(f4 * c3667a.f14350f);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(m14726f(this.f14342b));
            sb.append(", pool size: ");
            sb.append(m14726f(this.f14341a));
            sb.append(", byte array size: ");
            sb.append(m14726f(i));
            sb.append(", memory class limited? ");
            sb.append(i3 > m14729c);
            sb.append(", max size: ");
            sb.append(m14726f(m14729c));
            sb.append(", memoryClass: ");
            sb.append(c3667a.f14347c.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(m14727e(c3667a.f14347c));
            Log.d("MemorySizeCalculator", sb.toString());
        }
    }

    /* renamed from: c */
    private static int m14729c(ActivityManager activityManager, float f, float f2) {
        boolean m14727e = m14727e(activityManager);
        float memoryClass = activityManager.getMemoryClass() * 1024 * 1024;
        if (m14727e) {
            f = f2;
        }
        return Math.round(memoryClass * f);
    }

    @TargetApi(19)
    /* renamed from: e */
    static boolean m14727e(ActivityManager activityManager) {
        if (Build.VERSION.SDK_INT >= 19) {
            return activityManager.isLowRamDevice();
        }
        return true;
    }

    /* renamed from: f */
    private String m14726f(int i) {
        return Formatter.formatFileSize(this.f14343c, i);
    }

    /* renamed from: a */
    public int m14731a() {
        return this.f14344d;
    }

    /* renamed from: b */
    public int m14730b() {
        return this.f14341a;
    }

    /* renamed from: d */
    public int m14728d() {
        return this.f14342b;
    }
}
