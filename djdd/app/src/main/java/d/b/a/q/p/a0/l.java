package d.b.a.q.p.a0;

import a.b.a.w0;
import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import com.yalantis.ucrop.view.CropImageView;
import d.b.a.w.j;

/* compiled from: MemorySizeCalculator.java */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: e  reason: collision with root package name */
    private static final String f6520e = "MemorySizeCalculator";
    @w0

    /* renamed from: f  reason: collision with root package name */
    static final int f6521f = 4;

    /* renamed from: g  reason: collision with root package name */
    private static final int f6522g = 2;

    /* renamed from: a  reason: collision with root package name */
    private final int f6523a;

    /* renamed from: b  reason: collision with root package name */
    private final int f6524b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f6525c;

    /* renamed from: d  reason: collision with root package name */
    private final int f6526d;

    /* compiled from: MemorySizeCalculator.java */
    /* loaded from: classes.dex */
    private static final class b implements c {

        /* renamed from: a  reason: collision with root package name */
        private final DisplayMetrics f6538a;

        b(DisplayMetrics displayMetrics) {
            this.f6538a = displayMetrics;
        }

        @Override // d.b.a.q.p.a0.l.c
        public int a() {
            return this.f6538a.heightPixels;
        }

        @Override // d.b.a.q.p.a0.l.c
        public int b() {
            return this.f6538a.widthPixels;
        }
    }

    /* compiled from: MemorySizeCalculator.java */
    /* loaded from: classes.dex */
    interface c {
        int a();

        int b();
    }

    l(a aVar) {
        int i2;
        this.f6525c = aVar.f6530a;
        if (a(aVar.f6531b)) {
            i2 = aVar.f6537h / 2;
        } else {
            i2 = aVar.f6537h;
        }
        this.f6526d = i2;
        int a2 = a(aVar.f6531b, aVar.f6535f, aVar.f6536g);
        float b2 = aVar.f6532c.b() * aVar.f6532c.a() * 4;
        int round = Math.round(aVar.f6534e * b2);
        int round2 = Math.round(b2 * aVar.f6533d);
        int i3 = a2 - this.f6526d;
        int i4 = round2 + round;
        if (i4 <= i3) {
            this.f6524b = round2;
            this.f6523a = round;
        } else {
            float f2 = i3;
            float f3 = aVar.f6534e;
            float f4 = aVar.f6533d;
            float f5 = f2 / (f3 + f4);
            this.f6524b = Math.round(f4 * f5);
            this.f6523a = Math.round(f5 * aVar.f6534e);
        }
        if (Log.isLoggable(f6520e, 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(a(this.f6524b));
            sb.append(", pool size: ");
            sb.append(a(this.f6523a));
            sb.append(", byte array size: ");
            sb.append(a(this.f6526d));
            sb.append(", memory class limited? ");
            sb.append(i4 > a2);
            sb.append(", max size: ");
            sb.append(a(a2));
            sb.append(", memoryClass: ");
            sb.append(aVar.f6531b.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(a(aVar.f6531b));
            Log.d(f6520e, sb.toString());
        }
    }

    public int a() {
        return this.f6526d;
    }

    public int b() {
        return this.f6523a;
    }

    public int c() {
        return this.f6524b;
    }

    /* compiled from: MemorySizeCalculator.java */
    /* loaded from: classes.dex */
    public static final class a {
        @w0

        /* renamed from: i  reason: collision with root package name */
        static final int f6527i = 2;

        /* renamed from: j  reason: collision with root package name */
        static final int f6528j;

        /* renamed from: k  reason: collision with root package name */
        static final float f6529k = 0.4f;
        static final float l = 0.33f;
        static final int m = 4194304;

        /* renamed from: a  reason: collision with root package name */
        final Context f6530a;

        /* renamed from: b  reason: collision with root package name */
        ActivityManager f6531b;

        /* renamed from: c  reason: collision with root package name */
        c f6532c;

        /* renamed from: e  reason: collision with root package name */
        float f6534e;

        /* renamed from: d  reason: collision with root package name */
        float f6533d = 2.0f;

        /* renamed from: f  reason: collision with root package name */
        float f6535f = f6529k;

        /* renamed from: g  reason: collision with root package name */
        float f6536g = l;

        /* renamed from: h  reason: collision with root package name */
        int f6537h = m;

        static {
            f6528j = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public a(Context context) {
            this.f6534e = f6528j;
            this.f6530a = context;
            this.f6531b = (ActivityManager) context.getSystemService("activity");
            this.f6532c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT >= 26 && l.a(this.f6531b)) {
                this.f6534e = CropImageView.DEFAULT_ASPECT_RATIO;
            }
        }

        public a a(float f2) {
            j.a(f2 >= CropImageView.DEFAULT_ASPECT_RATIO, "Bitmap pool screens must be greater than or equal to 0");
            this.f6534e = f2;
            return this;
        }

        public a b(float f2) {
            j.a(f2 >= CropImageView.DEFAULT_ASPECT_RATIO && f2 <= 1.0f, "Low memory max size multiplier must be between 0 and 1");
            this.f6536g = f2;
            return this;
        }

        public a c(float f2) {
            j.a(f2 >= CropImageView.DEFAULT_ASPECT_RATIO && f2 <= 1.0f, "Size multiplier must be between 0 and 1");
            this.f6535f = f2;
            return this;
        }

        public a d(float f2) {
            j.a(f2 >= CropImageView.DEFAULT_ASPECT_RATIO, "Memory cache screens must be greater than or equal to 0");
            this.f6533d = f2;
            return this;
        }

        public a a(int i2) {
            this.f6537h = i2;
            return this;
        }

        @w0
        a a(ActivityManager activityManager) {
            this.f6531b = activityManager;
            return this;
        }

        @w0
        a a(c cVar) {
            this.f6532c = cVar;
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

    private String a(int i2) {
        return Formatter.formatFileSize(this.f6525c, i2);
    }

    @TargetApi(19)
    static boolean a(ActivityManager activityManager) {
        if (Build.VERSION.SDK_INT >= 19) {
            return activityManager.isLowRamDevice();
        }
        return true;
    }
}
