package com.bumptech.glide.load.engine.a0;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.k;

/* compiled from: MemorySizeCalculator.java */
/* loaded from: classes.dex */
public final class l {
    private static final String e = "MemorySizeCalculator";
    @VisibleForTesting
    static final int f = 4;
    private static final int g = 2;

    /* renamed from: a  reason: collision with root package name */
    private final int f3764a;

    /* renamed from: b  reason: collision with root package name */
    private final int f3765b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f3766c;

    /* renamed from: d  reason: collision with root package name */
    private final int f3767d;

    /* compiled from: MemorySizeCalculator.java */
    /* loaded from: classes.dex */
    private static final class b implements c {

        /* renamed from: a  reason: collision with root package name */
        private final DisplayMetrics f3772a;

        b(DisplayMetrics displayMetrics) {
            this.f3772a = displayMetrics;
        }

        @Override // com.bumptech.glide.load.engine.a0.l.c
        public int a() {
            return this.f3772a.heightPixels;
        }

        @Override // com.bumptech.glide.load.engine.a0.l.c
        public int b() {
            return this.f3772a.widthPixels;
        }
    }

    /* compiled from: MemorySizeCalculator.java */
    /* loaded from: classes.dex */
    interface c {
        int a();

        int b();
    }

    l(a aVar) {
        int i;
        this.f3766c = aVar.f3768a;
        if (a(aVar.f3769b)) {
            i = aVar.h / 2;
        } else {
            i = aVar.h;
        }
        this.f3767d = i;
        int a2 = a(aVar.f3769b, aVar.f, aVar.g);
        float b2 = aVar.f3770c.b() * aVar.f3770c.a() * 4;
        int round = Math.round(aVar.e * b2);
        int round2 = Math.round(b2 * aVar.f3771d);
        int i2 = a2 - this.f3767d;
        int i3 = round2 + round;
        if (i3 <= i2) {
            this.f3765b = round2;
            this.f3764a = round;
        } else {
            float f2 = i2;
            float f3 = aVar.e;
            float f4 = aVar.f3771d;
            float f5 = f2 / (f3 + f4);
            this.f3765b = Math.round(f4 * f5);
            this.f3764a = Math.round(f5 * aVar.e);
        }
        if (Log.isLoggable(e, 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(a(this.f3765b));
            sb.append(", pool size: ");
            sb.append(a(this.f3764a));
            sb.append(", byte array size: ");
            sb.append(a(this.f3767d));
            sb.append(", memory class limited? ");
            sb.append(i3 > a2);
            sb.append(", max size: ");
            sb.append(a(a2));
            sb.append(", memoryClass: ");
            sb.append(aVar.f3769b.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(a(aVar.f3769b));
            Log.d(e, sb.toString());
        }
    }

    public int a() {
        return this.f3767d;
    }

    public int b() {
        return this.f3764a;
    }

    public int c() {
        return this.f3765b;
    }

    /* compiled from: MemorySizeCalculator.java */
    /* loaded from: classes.dex */
    public static final class a {
        @VisibleForTesting
        static final int i = 2;
        static final int j;
        static final float k = 0.4f;
        static final float l = 0.33f;
        static final int m = 4194304;

        /* renamed from: a  reason: collision with root package name */
        final Context f3768a;

        /* renamed from: b  reason: collision with root package name */
        ActivityManager f3769b;

        /* renamed from: c  reason: collision with root package name */
        c f3770c;
        float e;

        /* renamed from: d  reason: collision with root package name */
        float f3771d = 2.0f;
        float f = k;
        float g = l;
        int h = 4194304;

        static {
            j = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public a(Context context) {
            this.e = j;
            this.f3768a = context;
            this.f3769b = (ActivityManager) context.getSystemService("activity");
            this.f3770c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT >= 26 && l.a(this.f3769b)) {
                this.e = 0.0f;
            }
        }

        public a a(float f) {
            k.a(f >= 0.0f, "Bitmap pool screens must be greater than or equal to 0");
            this.e = f;
            return this;
        }

        public a b(float f) {
            k.a(f >= 0.0f && f <= 1.0f, "Low memory max size multiplier must be between 0 and 1");
            this.g = f;
            return this;
        }

        public a c(float f) {
            k.a(f >= 0.0f && f <= 1.0f, "Size multiplier must be between 0 and 1");
            this.f = f;
            return this;
        }

        public a d(float f) {
            k.a(f >= 0.0f, "Memory cache screens must be greater than or equal to 0");
            this.f3771d = f;
            return this;
        }

        public a a(int i2) {
            this.h = i2;
            return this;
        }

        @VisibleForTesting
        a a(ActivityManager activityManager) {
            this.f3769b = activityManager;
            return this;
        }

        @VisibleForTesting
        a a(c cVar) {
            this.f3770c = cVar;
            return this;
        }

        public l a() {
            return new l(this);
        }
    }

    private static int a(ActivityManager activityManager, float f2, float f3) {
        boolean a2 = a(activityManager);
        float memoryClass = activityManager.getMemoryClass() * 1024 * 1024;
        if (a2) {
            f2 = f3;
        }
        return Math.round(memoryClass * f2);
    }

    private String a(int i) {
        return Formatter.formatFileSize(this.f3766c, i);
    }

    @TargetApi(19)
    static boolean a(ActivityManager activityManager) {
        if (Build.VERSION.SDK_INT >= 19) {
            return activityManager.isLowRamDevice();
        }
        return true;
    }
}
