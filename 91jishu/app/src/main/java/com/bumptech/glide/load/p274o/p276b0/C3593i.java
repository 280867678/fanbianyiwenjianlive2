package com.bumptech.glide.load.p274o.p276b0;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* renamed from: com.bumptech.glide.load.o.b0.i */
/* loaded from: classes.dex */
public final class C3593i {

    /* renamed from: a */
    private final int f14168a;

    /* renamed from: b */
    private final int f14169b;

    /* renamed from: c */
    private final Context f14170c;

    /* renamed from: d */
    private final int f14171d;

    /* renamed from: com.bumptech.glide.load.o.b0.i$a */
    /* loaded from: classes.dex */
    public static final class C3594a {

        /* renamed from: a */
        static final int f14172a;

        /* renamed from: b */
        final Context f14173b;

        /* renamed from: c */
        ActivityManager f14174c;

        /* renamed from: d */
        AbstractC3596c f14175d;

        /* renamed from: f */
        float f14177f;

        /* renamed from: e */
        float f14176e = 2.0f;

        /* renamed from: g */
        float f14178g = 0.4f;

        /* renamed from: h */
        float f14179h = 0.33f;

        /* renamed from: i */
        int f14180i = 4194304;

        static {
            f14172a = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public C3594a(Context context) {
            this.f14177f = f14172a;
            this.f14173b = context;
            this.f14174c = (ActivityManager) context.getSystemService("activity");
            this.f14175d = new C3595b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !C3593i.m13816e(this.f14174c)) {
                return;
            }
            this.f14177f = 0.0f;
        }

        /* renamed from: a */
        public C3593i m13814a() {
            return new C3593i(this);
        }
    }

    /* renamed from: com.bumptech.glide.load.o.b0.i$b */
    /* loaded from: classes.dex */
    private static final class C3595b implements AbstractC3596c {

        /* renamed from: a */
        private final DisplayMetrics f14181a;

        C3595b(DisplayMetrics displayMetrics) {
            this.f14181a = displayMetrics;
        }

        @Override // com.bumptech.glide.load.p274o.p276b0.C3593i.AbstractC3596c
        /* renamed from: a */
        public int mo13813a() {
            return this.f14181a.heightPixels;
        }

        @Override // com.bumptech.glide.load.p274o.p276b0.C3593i.AbstractC3596c
        /* renamed from: b */
        public int mo13812b() {
            return this.f14181a.widthPixels;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.b0.i$c */
    /* loaded from: classes.dex */
    interface AbstractC3596c {
        /* renamed from: a */
        int mo13813a();

        /* renamed from: b */
        int mo13812b();
    }

    C3593i(C3594a c3594a) {
        this.f14170c = c3594a.f14173b;
        int i = m13816e(c3594a.f14174c) ? c3594a.f14180i / 2 : c3594a.f14180i;
        this.f14171d = i;
        int m13818c = m13818c(c3594a.f14174c, c3594a.f14178g, c3594a.f14179h);
        float mo13812b = c3594a.f14175d.mo13812b() * c3594a.f14175d.mo13813a() * 4;
        int round = Math.round(c3594a.f14177f * mo13812b);
        int round2 = Math.round(mo13812b * c3594a.f14176e);
        int i2 = m13818c - i;
        int i3 = round2 + round;
        if (i3 <= i2) {
            this.f14169b = round2;
            this.f14168a = round;
        } else {
            float f = i2;
            float f2 = c3594a.f14177f;
            float f3 = c3594a.f14176e;
            float f4 = f / (f2 + f3);
            this.f14169b = Math.round(f3 * f4);
            this.f14168a = Math.round(f4 * c3594a.f14177f);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(m13815f(this.f14169b));
            sb.append(", pool size: ");
            sb.append(m13815f(this.f14168a));
            sb.append(", byte array size: ");
            sb.append(m13815f(i));
            sb.append(", memory class limited? ");
            sb.append(i3 > m13818c);
            sb.append(", max size: ");
            sb.append(m13815f(m13818c));
            sb.append(", memoryClass: ");
            sb.append(c3594a.f14174c.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(m13816e(c3594a.f14174c));
            Log.d("MemorySizeCalculator", sb.toString());
        }
    }

    /* renamed from: c */
    private static int m13818c(ActivityManager activityManager, float f, float f2) {
        boolean m13816e = m13816e(activityManager);
        float memoryClass = activityManager.getMemoryClass() * 1024 * 1024;
        if (m13816e) {
            f = f2;
        }
        return Math.round(memoryClass * f);
    }

    @TargetApi(19)
    /* renamed from: e */
    static boolean m13816e(ActivityManager activityManager) {
        if (Build.VERSION.SDK_INT >= 19) {
            return activityManager.isLowRamDevice();
        }
        return true;
    }

    /* renamed from: f */
    private String m13815f(int i) {
        return Formatter.formatFileSize(this.f14170c, i);
    }

    /* renamed from: a */
    public int m13820a() {
        return this.f14171d;
    }

    /* renamed from: b */
    public int m13819b() {
        return this.f14168a;
    }

    /* renamed from: d */
    public int m13817d() {
        return this.f14169b;
    }
}
