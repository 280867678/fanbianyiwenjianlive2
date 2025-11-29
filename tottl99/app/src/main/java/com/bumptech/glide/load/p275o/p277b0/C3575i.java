package com.bumptech.glide.load.p275o.p277b0;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* renamed from: com.bumptech.glide.load.o.b0.i */
/* loaded from: classes.dex */
public final class C3575i {

    /* renamed from: a */
    private final int f14162a;

    /* renamed from: b */
    private final int f14163b;

    /* renamed from: c */
    private final Context f14164c;

    /* renamed from: d */
    private final int f14165d;

    /* renamed from: com.bumptech.glide.load.o.b0.i$a */
    /* loaded from: classes.dex */
    public static final class C3576a {

        /* renamed from: a */
        static final int f14166a;

        /* renamed from: b */
        final Context f14167b;

        /* renamed from: c */
        ActivityManager f14168c;

        /* renamed from: d */
        AbstractC3578c f14169d;

        /* renamed from: f */
        float f14171f;

        /* renamed from: e */
        float f14170e = 2.0f;

        /* renamed from: g */
        float f14172g = 0.4f;

        /* renamed from: h */
        float f14173h = 0.33f;

        /* renamed from: i */
        int f14174i = 4194304;

        static {
            f14166a = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public C3576a(Context context) {
            this.f14171f = f14166a;
            this.f14167b = context;
            this.f14168c = (ActivityManager) context.getSystemService("activity");
            this.f14169d = new C3577b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !C3575i.m16195e(this.f14168c)) {
                return;
            }
            this.f14171f = 0.0f;
        }

        /* renamed from: a */
        public C3575i mo13099a() {
            return new C3575i(this);
        }
    }

    /* renamed from: com.bumptech.glide.load.o.b0.i$b */
    /* loaded from: classes.dex */
    private static final class C3577b implements AbstractC3578c {

        /* renamed from: a */
        private final DisplayMetrics f14175a;

        C3577b(DisplayMetrics displayMetrics) {
            this.f14175a = displayMetrics;
        }

        @Override // com.bumptech.glide.load.p275o.p277b0.C3575i.AbstractC3578c
        /* renamed from: a */
        public int mo13100a() {
            return this.f14175a.heightPixels;
        }

        @Override // com.bumptech.glide.load.p275o.p277b0.C3575i.AbstractC3578c
        /* renamed from: b */
        public int mo13101b() {
            return this.f14175a.widthPixels;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.b0.i$c */
    /* loaded from: classes.dex */
    interface AbstractC3578c {
        /* renamed from: a */
        int mo13100a();

        /* renamed from: b */
        int mo13101b();
    }

    C3575i(C3576a c3576a) {
        this.f14164c = c3576a.f14167b;
        int i = m16195e(c3576a.f14168c) ? c3576a.f14174i / 2 : c3576a.f14174i;
        this.f14165d = i;
        int m16194c = m16194c(c3576a.f14168c, c3576a.f14172g, c3576a.f14173h);
        float mo13101b = c3576a.f14169d.mo13101b() * c3576a.f14169d.mo13100a() * 4;
        int round = Math.round(c3576a.f14171f * mo13101b);
        int round2 = Math.round(mo13101b * c3576a.f14170e);
        int i2 = m16194c - i;
        int i3 = round2 + round;
        if (i3 <= i2) {
            this.f14163b = round2;
            this.f14162a = round;
        } else {
            float f = i2;
            float f2 = c3576a.f14171f;
            float f3 = c3576a.f14170e;
            float f4 = f / (f2 + f3);
            this.f14163b = Math.round(f3 * f4);
            this.f14162a = Math.round(f4 * c3576a.f14171f);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(m16196f(this.f14163b));
            sb.append(", pool size: ");
            sb.append(m16196f(this.f14162a));
            sb.append(", byte array size: ");
            sb.append(m16196f(i));
            sb.append(", memory class limited? ");
            sb.append(i3 > m16194c);
            sb.append(", max size: ");
            sb.append(m16196f(m16194c));
            sb.append(", memoryClass: ");
            sb.append(c3576a.f14168c.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(m16195e(c3576a.f14168c));
            Log.d("MemorySizeCalculator", sb.toString());
        }
    }

    /* renamed from: c */
    private static int m16194c(ActivityManager activityManager, float f, float f2) {
        boolean m16195e = m16195e(activityManager);
        float memoryClass = activityManager.getMemoryClass() * 1024 * 1024;
        if (m16195e) {
            f = f2;
        }
        return Math.round(memoryClass * f);
    }

    @TargetApi(19)
    /* renamed from: e */
    static boolean m16195e(ActivityManager activityManager) {
        if (Build.VERSION.SDK_INT >= 19) {
            return activityManager.isLowRamDevice();
        }
        return true;
    }

    /* renamed from: f */
    private String m16196f(int i) {
        return Formatter.formatFileSize(this.f14164c, i);
    }

    /* renamed from: a */
    public int mo13096a() {
        return this.f14165d;
    }

    /* renamed from: b */
    public int mo13097b() {
        return this.f14162a;
    }

    /* renamed from: d */
    public int mo13098d() {
        return this.f14163b;
    }
}
