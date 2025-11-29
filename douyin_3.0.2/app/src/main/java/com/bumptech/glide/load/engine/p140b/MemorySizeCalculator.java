package com.bumptech.glide.load.engine.p140b;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.C1995k;

/* renamed from: com.bumptech.glide.load.engine.b.l */
/* loaded from: classes.dex */
public final class MemorySizeCalculator {
    @VisibleForTesting

    /* renamed from: a */
    static final int f11773a = 4;

    /* renamed from: b */
    private static final String f11774b = "MemorySizeCalculator";

    /* renamed from: c */
    private static final int f11775c = 2;

    /* renamed from: d */
    private final int f11776d;

    /* renamed from: e */
    private final int f11777e;

    /* renamed from: f */
    private final Context f11778f;

    /* renamed from: g */
    private final int f11779g;

    /* compiled from: MemorySizeCalculator.java */
    /* renamed from: com.bumptech.glide.load.engine.b.l$c */
    /* loaded from: classes.dex */
    interface AbstractC1870c {
        /* renamed from: a */
        int mo24990a();

        /* renamed from: b */
        int mo24989b();
    }

    MemorySizeCalculator(C1868a aVar) {
        int i;
        this.f11778f = aVar.f11785f;
        if (m25002a(aVar.f11786g)) {
            i = aVar.f11792m / 2;
        } else {
            i = aVar.f11792m;
        }
        this.f11779g = i;
        int a = m25001a(aVar.f11786g, aVar.f11790k, aVar.f11791l);
        float a2 = aVar.f11787h.mo24990a() * aVar.f11787h.mo24989b() * 4;
        int round = Math.round(aVar.f11789j * a2);
        int round2 = Math.round(a2 * aVar.f11788i);
        int i2 = a - this.f11779g;
        int i3 = round2 + round;
        if (i3 <= i2) {
            this.f11777e = round2;
            this.f11776d = round;
        } else {
            float f = i2 / (aVar.f11789j + aVar.f11788i);
            this.f11777e = Math.round(aVar.f11788i * f);
            this.f11776d = Math.round(f * aVar.f11789j);
        }
        if (Log.isLoggable(f11774b, 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(m25003a(this.f11777e));
            sb.append(", pool size: ");
            sb.append(m25003a(this.f11776d));
            sb.append(", byte array size: ");
            sb.append(m25003a(this.f11779g));
            sb.append(", memory class limited? ");
            sb.append(i3 > a);
            sb.append(", max size: ");
            sb.append(m25003a(a));
            sb.append(", memoryClass: ");
            sb.append(aVar.f11786g.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(m25002a(aVar.f11786g));
            Log.d(f11774b, sb.toString());
        }
    }

    /* renamed from: a */
    public int m25004a() {
        return this.f11777e;
    }

    /* renamed from: b */
    public int m25000b() {
        return this.f11776d;
    }

    /* renamed from: c */
    public int m24999c() {
        return this.f11779g;
    }

    /* renamed from: a */
    private static int m25001a(ActivityManager activityManager, float f, float f2) {
        boolean a = m25002a(activityManager);
        float memoryClass = activityManager.getMemoryClass() * 1024 * 1024;
        if (a) {
            f = f2;
        }
        return Math.round(memoryClass * f);
    }

    /* renamed from: a */
    private String m25003a(int i) {
        return Formatter.formatFileSize(this.f11778f, i);
    }

    @TargetApi(19)
    /* renamed from: a */
    static boolean m25002a(ActivityManager activityManager) {
        if (Build.VERSION.SDK_INT >= 19) {
            return activityManager.isLowRamDevice();
        }
        return true;
    }

    /* compiled from: MemorySizeCalculator.java */
    /* renamed from: com.bumptech.glide.load.engine.b.l$a */
    /* loaded from: classes.dex */
    public static final class C1868a {
        @VisibleForTesting

        /* renamed from: a */
        static final int f11780a = 2;

        /* renamed from: b */
        static final int f11781b;

        /* renamed from: c */
        static final float f11782c = 0.4f;

        /* renamed from: d */
        static final float f11783d = 0.33f;

        /* renamed from: e */
        static final int f11784e = 4194304;

        /* renamed from: f */
        final Context f11785f;

        /* renamed from: g */
        ActivityManager f11786g;

        /* renamed from: h */
        AbstractC1870c f11787h;

        /* renamed from: j */
        float f11789j;

        /* renamed from: i */
        float f11788i = 2.0f;

        /* renamed from: k */
        float f11790k = f11782c;

        /* renamed from: l */
        float f11791l = f11783d;

        /* renamed from: m */
        int f11792m = 4194304;

        static {
            f11781b = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public C1868a(Context context) {
            this.f11789j = f11781b;
            this.f11785f = context;
            this.f11786g = (ActivityManager) context.getSystemService("activity");
            this.f11787h = new C1869b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT >= 26 && MemorySizeCalculator.m25002a(this.f11786g)) {
                this.f11789j = 0.0f;
            }
        }

        /* renamed from: a */
        public C1868a m24997a(float f) {
            C1995k.m24185a(f >= 0.0f, "Memory cache screens must be greater than or equal to 0");
            this.f11788i = f;
            return this;
        }

        /* renamed from: b */
        public C1868a m24993b(float f) {
            C1995k.m24185a(f >= 0.0f, "Bitmap pool screens must be greater than or equal to 0");
            this.f11789j = f;
            return this;
        }

        /* renamed from: c */
        public C1868a m24992c(float f) {
            C1995k.m24185a(f >= 0.0f && f <= 1.0f, "Size multiplier must be between 0 and 1");
            this.f11790k = f;
            return this;
        }

        /* renamed from: d */
        public C1868a m24991d(float f) {
            C1995k.m24185a(f >= 0.0f && f <= 1.0f, "Low memory max size multiplier must be between 0 and 1");
            this.f11791l = f;
            return this;
        }

        /* renamed from: a */
        public C1868a m24996a(int i) {
            this.f11792m = i;
            return this;
        }

        @VisibleForTesting
        /* renamed from: a */
        C1868a m24995a(ActivityManager activityManager) {
            this.f11786g = activityManager;
            return this;
        }

        @VisibleForTesting
        /* renamed from: a */
        C1868a m24994a(AbstractC1870c cVar) {
            this.f11787h = cVar;
            return this;
        }

        /* renamed from: a */
        public MemorySizeCalculator m24998a() {
            return new MemorySizeCalculator(this);
        }
    }

    /* compiled from: MemorySizeCalculator.java */
    /* renamed from: com.bumptech.glide.load.engine.b.l$b */
    /* loaded from: classes.dex */
    private static final class C1869b implements AbstractC1870c {

        /* renamed from: a */
        private final DisplayMetrics f11793a;

        C1869b(DisplayMetrics displayMetrics) {
            this.f11793a = displayMetrics;
        }

        @Override // com.bumptech.glide.load.engine.p140b.MemorySizeCalculator.AbstractC1870c
        /* renamed from: a */
        public int mo24990a() {
            return this.f11793a.widthPixels;
        }

        @Override // com.bumptech.glide.load.engine.p140b.MemorySizeCalculator.AbstractC1870c
        /* renamed from: b */
        public int mo24989b() {
            return this.f11793a.heightPixels;
        }
    }
}
