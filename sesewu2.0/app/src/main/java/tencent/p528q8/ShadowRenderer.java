package tencent.p528q8;

import android.graphics.Paint;
import android.graphics.Path;
import tencent.p241h0.ColorUtils;

/* renamed from: tencent.q8.a */
/* loaded from: classes.dex */
public class ShadowRenderer {

    /* renamed from: i */
    public static final int[] f17754i = new int[3];

    /* renamed from: j */
    public static final float[] f17755j = {0.0f, 0.5f, 1.0f};

    /* renamed from: k */
    public static final int[] f17756k = new int[4];

    /* renamed from: l */
    public static final float[] f17757l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: b */
    public final Paint f17759b;

    /* renamed from: c */
    public final Paint f17760c;

    /* renamed from: d */
    public int f17761d;

    /* renamed from: e */
    public int f17762e;

    /* renamed from: f */
    public int f17763f;

    /* renamed from: g */
    public final Path f17764g = new Path();

    /* renamed from: h */
    public Paint f17765h = new Paint();

    /* renamed from: a */
    public final Paint f17758a = new Paint();

    public ShadowRenderer() {
        m4711a(-16777216);
        this.f17765h.setColor(0);
        Paint paint = new Paint(4);
        this.f17759b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f17760c = new Paint(paint);
    }

    /* renamed from: a */
    public void m4711a(int i) {
        this.f17761d = ColorUtils.m8382c(i, 68);
        this.f17762e = ColorUtils.m8382c(i, 20);
        this.f17763f = ColorUtils.m8382c(i, 0);
        this.f17758a.setColor(this.f17761d);
    }
}
