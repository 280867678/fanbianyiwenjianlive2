package tencent.p367l2;

import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import tencent.p583s1.outline;

/* renamed from: tencent.l2.j */
/* loaded from: classes.dex */
public final class MemorySizeCalculator {

    /* renamed from: a */
    public final int f13063a;

    /* renamed from: b */
    public final int f13064b;

    /* renamed from: c */
    public final Context f13065c;

    /* renamed from: d */
    public final int f13066d;

    /* compiled from: MemorySizeCalculator.java */
    /* renamed from: tencent.l2.j$a */
    /* loaded from: classes.dex */
    public static final class C3027a {

        /* renamed from: a */
        public final Context f13067a;

        /* renamed from: b */
        public ActivityManager f13068b;

        /* renamed from: c */
        public AbstractC3029c f13069c;

        /* renamed from: d */
        public float f13070d;

        public C3027a(Context context) {
            this.f13070d = 1;
            this.f13067a = context;
            this.f13068b = (ActivityManager) context.getSystemService("activity");
            this.f13069c = new C3028b(context.getResources().getDisplayMetrics());
            if (this.f13068b.isLowRamDevice()) {
                this.f13070d = 0.0f;
            }
        }
    }

    /* compiled from: MemorySizeCalculator.java */
    /* renamed from: tencent.l2.j$b */
    /* loaded from: classes.dex */
    public static final class C3028b implements AbstractC3029c {

        /* renamed from: a */
        public final DisplayMetrics f13071a;

        public C3028b(DisplayMetrics displayMetrics) {
            this.f13071a = displayMetrics;
        }
    }

    /* compiled from: MemorySizeCalculator.java */
    /* renamed from: tencent.l2.j$c */
    /* loaded from: classes.dex */
    public interface AbstractC3029c {
    }

    public MemorySizeCalculator(C3027a aVar) {
        this.f13065c = aVar.f13067a;
        int i = aVar.f13068b.isLowRamDevice() ? 2097152 : 4194304;
        this.f13066d = i;
        ActivityManager activityManager = aVar.f13068b;
        float f = 0.4f;
        f = 0.33f;
        boolean isLowRamDevice = activityManager.isLowRamDevice();
        float memoryClass = activityManager.getMemoryClass() * 1024 * 1024;
        if (isLowRamDevice) {
        }
        int round = Math.round(memoryClass * f);
        DisplayMetrics displayMetrics = ((C3028b) aVar.f13069c).f13071a;
        float f2 = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
        int round2 = Math.round(aVar.f13070d * f2);
        int round3 = Math.round(f2 * 2.0f);
        int i2 = round - i;
        int i3 = round3 + round2;
        if (i3 <= i2) {
            this.f13064b = round3;
            this.f13063a = round2;
        } else {
            float f3 = i2 / (aVar.f13070d + 2.0f);
            this.f13064b = Math.round(2.0f * f3);
            this.f13063a = Math.round(f3 * aVar.f13070d);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder T = outline.m3646T("Calculation complete, Calculated memory cache size: ");
            T.append(m7251a(this.f13064b));
            T.append(", pool size: ");
            T.append(m7251a(this.f13063a));
            T.append(", byte array size: ");
            T.append(m7251a(i));
            T.append(", memory class limited? ");
            T.append(i3 > round);
            T.append(", max size: ");
            T.append(m7251a(round));
            T.append(", memoryClass: ");
            T.append(aVar.f13068b.getMemoryClass());
            T.append(", isLowMemoryDevice: ");
            T.append(aVar.f13068b.isLowRamDevice());
            Log.d("MemorySizeCalculator", T.toString());
        }
    }

    /* renamed from: a */
    public final String m7251a(int i) {
        return Formatter.formatFileSize(this.f13065c, i);
    }
}
