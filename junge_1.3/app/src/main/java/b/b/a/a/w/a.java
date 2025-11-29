package b.b.a.a.w;

import android.graphics.Paint;
import android.graphics.Path;

/* loaded from: classes.dex */
public class a {
    public static final int[] i = new int[3];
    public static final float[] j = {0.0f, 0.5f, 1.0f};
    public static final int[] k = new int[4];
    public static final float[] l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: b  reason: collision with root package name */
    public final Paint f2333b;

    /* renamed from: c  reason: collision with root package name */
    public final Paint f2334c;

    /* renamed from: d  reason: collision with root package name */
    public int f2335d;

    /* renamed from: e  reason: collision with root package name */
    public int f2336e;

    /* renamed from: f  reason: collision with root package name */
    public int f2337f;

    /* renamed from: g  reason: collision with root package name */
    public final Path f2338g = new Path();
    public Paint h = new Paint();

    /* renamed from: a  reason: collision with root package name */
    public final Paint f2332a = new Paint();

    public a() {
        a(-16777216);
        this.h.setColor(0);
        Paint paint = new Paint(4);
        this.f2333b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f2334c = new Paint(paint);
    }

    public void a(int i2) {
        this.f2335d = a.h.d.a.c(i2, 68);
        this.f2336e = a.h.d.a.c(i2, 20);
        this.f2337f = a.h.d.a.c(i2, 0);
        this.f2332a.setColor(this.f2335d);
    }
}
