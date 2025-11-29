package com.bumptech.glide.load.p245b.p247b;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: com.bumptech.glide.load.b.b.i */
/* loaded from: classes.dex */
public final class MemorySizeCalculator {

    /* renamed from: a */
    private final int f13834a;

    /* renamed from: b */
    private final int f13835b;

    /* renamed from: c */
    private final Context f13836c;

    /* renamed from: d */
    private final int f13837d;

    /* compiled from: MemorySizeCalculator.java */
    /* renamed from: com.bumptech.glide.load.b.b.i$c */
    /* loaded from: classes.dex */
    interface AbstractC2770c {
        /* renamed from: a */
        int mo10962a();

        /* renamed from: b */
        int mo10961b();
    }

    MemorySizeCalculator(C2768a aVar) {
        int i;
        this.f13836c = aVar.f13839b;
        if (m10967a(aVar.f13840c)) {
            i = aVar.f13846i / 2;
        } else {
            i = aVar.f13846i;
        }
        this.f13837d = i;
        int a = m10966a(aVar.f13840c, aVar.f13844g, aVar.f13845h);
        float a2 = aVar.f13841d.mo10962a() * aVar.f13841d.mo10961b() * 4;
        int round = Math.round(aVar.f13843f * a2);
        int round2 = Math.round(a2 * aVar.f13842e);
        int i2 = a - this.f13837d;
        int i3 = round2 + round;
        if (i3 <= i2) {
            this.f13835b = round2;
            this.f13834a = round;
        } else {
            float f = i2 / (aVar.f13843f + aVar.f13842e);
            this.f13835b = Math.round(aVar.f13842e * f);
            this.f13834a = Math.round(f * aVar.f13843f);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(m10968a(this.f13835b));
            sb.append(", pool size: ");
            sb.append(m10968a(this.f13834a));
            sb.append(", byte array size: ");
            sb.append(m10968a(this.f13837d));
            sb.append(", memory class limited? ");
            sb.append(i3 > a);
            sb.append(", max size: ");
            sb.append(m10968a(a));
            sb.append(", memoryClass: ");
            sb.append(aVar.f13840c.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(m10967a(aVar.f13840c));
            Log.d("MemorySizeCalculator", sb.toString());
        }
    }

    /* renamed from: a */
    public int m10969a() {
        return this.f13835b;
    }

    /* renamed from: b */
    public int m10965b() {
        return this.f13834a;
    }

    /* renamed from: c */
    public int m10964c() {
        return this.f13837d;
    }

    /* renamed from: a */
    private static int m10966a(ActivityManager activityManager, float f, float f2) {
        boolean a = m10967a(activityManager);
        float memoryClass = activityManager.getMemoryClass() * 1024 * 1024;
        if (a) {
            f = f2;
        }
        return Math.round(memoryClass * f);
    }

    /* renamed from: a */
    private String m10968a(int i) {
        return Formatter.formatFileSize(this.f13836c, i);
    }

    @TargetApi(19)
    /* renamed from: a */
    static boolean m10967a(ActivityManager activityManager) {
        if (Build.VERSION.SDK_INT >= 19) {
            return activityManager.isLowRamDevice();
        }
        return true;
    }

    /* compiled from: MemorySizeCalculator.java */
    /* renamed from: com.bumptech.glide.load.b.b.i$a */
    /* loaded from: classes.dex */
    public static final class C2768a {

        /* renamed from: a */
        static final int f13838a;

        /* renamed from: b */
        final Context f13839b;

        /* renamed from: c */
        ActivityManager f13840c;

        /* renamed from: d */
        AbstractC2770c f13841d;

        /* renamed from: f */
        float f13843f;

        /* renamed from: e */
        float f13842e = 2.0f;

        /* renamed from: g */
        float f13844g = 0.4f;

        /* renamed from: h */
        float f13845h = 0.33f;

        /* renamed from: i */
        int f13846i = NTLMConstants.FLAG_UNIDENTIFIED_6;

        static {
            f13838a = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public C2768a(Context context) {
            this.f13843f = f13838a;
            this.f13839b = context;
            this.f13840c = (ActivityManager) context.getSystemService("activity");
            this.f13841d = new C2769b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT >= 26 && MemorySizeCalculator.m10967a(this.f13840c)) {
                this.f13843f = 0.0f;
            }
        }

        /* renamed from: a */
        public MemorySizeCalculator m10963a() {
            return new MemorySizeCalculator(this);
        }
    }

    /* compiled from: MemorySizeCalculator.java */
    /* renamed from: com.bumptech.glide.load.b.b.i$b */
    /* loaded from: classes.dex */
    private static final class C2769b implements AbstractC2770c {

        /* renamed from: a */
        private final DisplayMetrics f13847a;

        C2769b(DisplayMetrics displayMetrics) {
            this.f13847a = displayMetrics;
        }

        @Override // com.bumptech.glide.load.p245b.p247b.MemorySizeCalculator.AbstractC2770c
        /* renamed from: a */
        public int mo10962a() {
            return this.f13847a.widthPixels;
        }

        @Override // com.bumptech.glide.load.p245b.p247b.MemorySizeCalculator.AbstractC2770c
        /* renamed from: b */
        public int mo10961b() {
            return this.f13847a.heightPixels;
        }
    }
}
