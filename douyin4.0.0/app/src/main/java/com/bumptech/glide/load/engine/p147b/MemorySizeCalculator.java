package com.bumptech.glide.load.engine.p147b;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.C2280k;

/* renamed from: com.bumptech.glide.load.engine.b.l */
/* loaded from: classes.dex */
public final class MemorySizeCalculator {
    @VisibleForTesting

    /* renamed from: a */
    static final int f13517a = 4;

    /* renamed from: b */
    private static final String f13518b = "MemorySizeCalculator";

    /* renamed from: c */
    private static final int f13519c = 2;

    /* renamed from: d */
    private final int f13520d;

    /* renamed from: e */
    private final int f13521e;

    /* renamed from: f */
    private final Context f13522f;

    /* renamed from: g */
    private final int f13523g;

    /* compiled from: MemorySizeCalculator.java */
    /* renamed from: com.bumptech.glide.load.engine.b.l$c */
    /* loaded from: classes.dex */
    interface AbstractC2155c {
        /* renamed from: a */
        int mo28123a();

        /* renamed from: b */
        int mo28122b();
    }

    MemorySizeCalculator(C2153a aVar) {
        int i;
        this.f13522f = aVar.f13529f;
        if (m28135a(aVar.f13530g)) {
            i = aVar.f13536m / 2;
        } else {
            i = aVar.f13536m;
        }
        this.f13523g = i;
        int a = m28134a(aVar.f13530g, aVar.f13534k, aVar.f13535l);
        float a2 = aVar.f13531h.mo28123a() * aVar.f13531h.mo28122b() * 4;
        int round = Math.round(aVar.f13533j * a2);
        int round2 = Math.round(a2 * aVar.f13532i);
        int i2 = a - this.f13523g;
        int i3 = round2 + round;
        if (i3 <= i2) {
            this.f13521e = round2;
            this.f13520d = round;
        } else {
            float f = i2 / (aVar.f13533j + aVar.f13532i);
            this.f13521e = Math.round(aVar.f13532i * f);
            this.f13520d = Math.round(f * aVar.f13533j);
        }
        if (Log.isLoggable(f13518b, 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(m28136a(this.f13521e));
            sb.append(", pool size: ");
            sb.append(m28136a(this.f13520d));
            sb.append(", byte array size: ");
            sb.append(m28136a(this.f13523g));
            sb.append(", memory class limited? ");
            sb.append(i3 > a);
            sb.append(", max size: ");
            sb.append(m28136a(a));
            sb.append(", memoryClass: ");
            sb.append(aVar.f13530g.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(m28135a(aVar.f13530g));
            Log.d(f13518b, sb.toString());
        }
    }

    /* renamed from: a */
    public int m28137a() {
        return this.f13521e;
    }

    /* renamed from: b */
    public int m28133b() {
        return this.f13520d;
    }

    /* renamed from: c */
    public int m28132c() {
        return this.f13523g;
    }

    /* renamed from: a */
    private static int m28134a(ActivityManager activityManager, float f, float f2) {
        boolean a = m28135a(activityManager);
        float memoryClass = activityManager.getMemoryClass() * 1024 * 1024;
        if (a) {
            f = f2;
        }
        return Math.round(memoryClass * f);
    }

    /* renamed from: a */
    private String m28136a(int i) {
        return Formatter.formatFileSize(this.f13522f, i);
    }

    @TargetApi(19)
    /* renamed from: a */
    static boolean m28135a(ActivityManager activityManager) {
        if (Build.VERSION.SDK_INT >= 19) {
            return activityManager.isLowRamDevice();
        }
        return true;
    }

    /* compiled from: MemorySizeCalculator.java */
    /* renamed from: com.bumptech.glide.load.engine.b.l$a */
    /* loaded from: classes.dex */
    public static final class C2153a {
        @VisibleForTesting

        /* renamed from: a */
        static final int f13524a = 2;

        /* renamed from: b */
        static final int f13525b;

        /* renamed from: c */
        static final float f13526c = 0.4f;

        /* renamed from: d */
        static final float f13527d = 0.33f;

        /* renamed from: e */
        static final int f13528e = 4194304;

        /* renamed from: f */
        final Context f13529f;

        /* renamed from: g */
        ActivityManager f13530g;

        /* renamed from: h */
        AbstractC2155c f13531h;

        /* renamed from: j */
        float f13533j;

        /* renamed from: i */
        float f13532i = 2.0f;

        /* renamed from: k */
        float f13534k = f13526c;

        /* renamed from: l */
        float f13535l = f13527d;

        /* renamed from: m */
        int f13536m = 4194304;

        static {
            f13525b = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public C2153a(Context context) {
            this.f13533j = f13525b;
            this.f13529f = context;
            this.f13530g = (ActivityManager) context.getSystemService("activity");
            this.f13531h = new C2154b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT >= 26 && MemorySizeCalculator.m28135a(this.f13530g)) {
                this.f13533j = 0.0f;
            }
        }

        /* renamed from: a */
        public C2153a m28130a(float f) {
            C2280k.m27318a(f >= 0.0f, "Memory cache screens must be greater than or equal to 0");
            this.f13532i = f;
            return this;
        }

        /* renamed from: b */
        public C2153a m28126b(float f) {
            C2280k.m27318a(f >= 0.0f, "Bitmap pool screens must be greater than or equal to 0");
            this.f13533j = f;
            return this;
        }

        /* renamed from: c */
        public C2153a m28125c(float f) {
            C2280k.m27318a(f >= 0.0f && f <= 1.0f, "Size multiplier must be between 0 and 1");
            this.f13534k = f;
            return this;
        }

        /* renamed from: d */
        public C2153a m28124d(float f) {
            C2280k.m27318a(f >= 0.0f && f <= 1.0f, "Low memory max size multiplier must be between 0 and 1");
            this.f13535l = f;
            return this;
        }

        /* renamed from: a */
        public C2153a m28129a(int i) {
            this.f13536m = i;
            return this;
        }

        @VisibleForTesting
        /* renamed from: a */
        C2153a m28128a(ActivityManager activityManager) {
            this.f13530g = activityManager;
            return this;
        }

        @VisibleForTesting
        /* renamed from: a */
        C2153a m28127a(AbstractC2155c cVar) {
            this.f13531h = cVar;
            return this;
        }

        /* renamed from: a */
        public MemorySizeCalculator m28131a() {
            return new MemorySizeCalculator(this);
        }
    }

    /* compiled from: MemorySizeCalculator.java */
    /* renamed from: com.bumptech.glide.load.engine.b.l$b */
    /* loaded from: classes.dex */
    private static final class C2154b implements AbstractC2155c {

        /* renamed from: a */
        private final DisplayMetrics f13537a;

        C2154b(DisplayMetrics displayMetrics) {
            this.f13537a = displayMetrics;
        }

        @Override // com.bumptech.glide.load.engine.p147b.MemorySizeCalculator.AbstractC2155c
        /* renamed from: a */
        public int mo28123a() {
            return this.f13537a.widthPixels;
        }

        @Override // com.bumptech.glide.load.engine.p147b.MemorySizeCalculator.AbstractC2155c
        /* renamed from: b */
        public int mo28122b() {
            return this.f13537a.heightPixels;
        }
    }
}
