package com.bumptech.glide.load.engine.cache;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import com.lody.virtual.helper.memory.SKWinNTUtils;

/* loaded from: classes.dex */
public final class MemorySizeCalculator {

    /* renamed from: a */
    public final int f11757a;

    /* renamed from: b */
    public final int f11758b;

    /* renamed from: c */
    public final Context f11759c;

    /* renamed from: d */
    public final int f11760d;

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        public static final int f11761a;

        /* renamed from: b */
        public final Context f11762b;

        /* renamed from: c */
        public ActivityManager f11763c;

        /* renamed from: d */
        public ScreenDimensions f11764d;

        /* renamed from: f */
        public float f11766f;

        /* renamed from: e */
        public float f11765e = 2.0f;

        /* renamed from: g */
        public float f11767g = 0.4f;

        /* renamed from: h */
        public float f11768h = 0.33f;

        /* renamed from: i */
        public int f11769i = SKWinNTUtils.MEM_PHYSICAL;

        static {
            f11761a = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public Builder(Context context) {
            this.f11766f = f11761a;
            this.f11762b = context;
            this.f11763c = (ActivityManager) context.getSystemService(ServiceManagerNative.ACTIVITY);
            this.f11764d = new DisplayMetricsScreenDimensions(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT >= 26 && MemorySizeCalculator.m32723a(this.f11763c)) {
                this.f11766f = 0.0f;
            }
        }

        /* renamed from: a */
        public MemorySizeCalculator m32719a() {
            return new MemorySizeCalculator(this);
        }
    }

    /* loaded from: classes.dex */
    private static final class DisplayMetricsScreenDimensions implements ScreenDimensions {

        /* renamed from: a */
        public final DisplayMetrics f11770a;

        public DisplayMetricsScreenDimensions(DisplayMetrics displayMetrics) {
            this.f11770a = displayMetrics;
        }

        @Override // com.bumptech.glide.load.engine.cache.MemorySizeCalculator.ScreenDimensions
        /* renamed from: a */
        public int mo32718a() {
            return this.f11770a.heightPixels;
        }

        @Override // com.bumptech.glide.load.engine.cache.MemorySizeCalculator.ScreenDimensions
        /* renamed from: b */
        public int mo32717b() {
            return this.f11770a.widthPixels;
        }
    }

    /* loaded from: classes.dex */
    interface ScreenDimensions {
        /* renamed from: a */
        int mo32718a();

        /* renamed from: b */
        int mo32717b();
    }

    public MemorySizeCalculator(Builder builder) {
        int i;
        this.f11759c = builder.f11762b;
        if (m32723a(builder.f11763c)) {
            i = builder.f11769i / 2;
        } else {
            i = builder.f11769i;
        }
        this.f11760d = i;
        int a = m32722a(builder.f11763c, builder.f11767g, builder.f11768h);
        float b = builder.f11764d.mo32717b() * builder.f11764d.mo32718a() * 4;
        int round = Math.round(builder.f11766f * b);
        int round2 = Math.round(b * builder.f11765e);
        int i2 = a - this.f11760d;
        int i3 = round2 + round;
        if (i3 <= i2) {
            this.f11758b = round2;
            this.f11757a = round;
        } else {
            float f = i2;
            float f2 = builder.f11766f;
            float f3 = builder.f11765e;
            float f4 = f / (f2 + f3);
            this.f11758b = Math.round(f3 * f4);
            this.f11757a = Math.round(f4 * builder.f11766f);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(m32724a(this.f11758b));
            sb.append(", pool size: ");
            sb.append(m32724a(this.f11757a));
            sb.append(", byte array size: ");
            sb.append(m32724a(this.f11760d));
            sb.append(", memory class limited? ");
            sb.append(i3 > a);
            sb.append(", max size: ");
            sb.append(m32724a(a));
            sb.append(", memoryClass: ");
            sb.append(builder.f11763c.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(m32723a(builder.f11763c));
            Log.d("MemorySizeCalculator", sb.toString());
        }
    }

    /* renamed from: a */
    public int m32725a() {
        return this.f11760d;
    }

    /* renamed from: b */
    public int m32721b() {
        return this.f11757a;
    }

    /* renamed from: c */
    public int m32720c() {
        return this.f11758b;
    }

    /* renamed from: a */
    public static int m32722a(ActivityManager activityManager, float f, float f2) {
        boolean a = m32723a(activityManager);
        float memoryClass = activityManager.getMemoryClass() * 1024 * 1024;
        if (a) {
            f = f2;
        }
        return Math.round(memoryClass * f);
    }

    /* renamed from: a */
    public final String m32724a(int i) {
        return Formatter.formatFileSize(this.f11759c, i);
    }

    @TargetApi(19)
    /* renamed from: a */
    public static boolean m32723a(ActivityManager activityManager) {
        if (Build.VERSION.SDK_INT >= 19) {
            return activityManager.isLowRamDevice();
        }
        return true;
    }
}
