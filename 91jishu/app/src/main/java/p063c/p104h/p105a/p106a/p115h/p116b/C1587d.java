package p063c.p104h.p105a.p106a.p115h.p116b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import java.io.IOException;
import p063c.p104h.p105a.p106a.p110c.AbstractC1554a;
import p063c.p104h.p105a.p106a.p115h.p117c.C1599a;
import p063c.p104h.p105a.p106a.p115h.p117c.C1600b;

/* renamed from: c.h.a.a.h.b.d */
/* loaded from: classes.dex */
public class C1587d extends AbstractC1554a<C1599a, C1600b> {

    /* renamed from: g */
    private static final PorterDuffXfermode f7108g = new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER);

    /* renamed from: h */
    final int f7109h;

    /* renamed from: i */
    final int f7110i;

    /* renamed from: j */
    final boolean f7111j;

    /* renamed from: k */
    final boolean f7112k;

    /* renamed from: l */
    private final boolean f7113l;

    public C1587d(C1599a c1599a, C1586c c1586c) {
        super(c1599a);
        this.f7040b = c1586c.f7101g;
        this.f7041c = c1586c.f7102h;
        this.f7042d = c1586c.f7099e;
        this.f7043e = c1586c.f7100f;
        int i = c1586c.f7103i;
        this.f7044f = i;
        if (i == 0) {
            this.f7044f = 100;
        }
        this.f7111j = c1586c.m20377d();
        this.f7112k = c1586c.m20376e();
        this.f7109h = c1586c.f7116c + 8 + 16;
        int i2 = c1586c.f7115b;
        boolean z = true;
        this.f7110i = (i2 - 16) + (i2 & 1);
        this.f7113l = c1586c.f7105k == null ? false : z;
    }

    /* renamed from: c */
    private int m20374c(C1600b c1600b) {
        int i = 30 + this.f7110i;
        c1600b.mo12263d(i);
        c1600b.m20354h("RIFF");
        c1600b.m20352j(i);
        c1600b.m20354h("WEBP");
        c1600b.m20352j(C1594k.f7121d);
        c1600b.m20352j(10);
        c1600b.m12265b((byte) (this.f7113l ? 16 : 0));
        c1600b.m20353i(0);
        c1600b.m20355g(this.f7040b);
        c1600b.m20355g(this.f7041c);
        try {
            ((C1599a) this.f7039a).reset();
            ((C1599a) this.f7039a).skip(this.f7109h);
            ((C1599a) this.f7039a).read(c1600b.m12261f(), c1600b.m12266a(), this.f7110i);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return i;
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1554a
    /* renamed from: b */
    public Bitmap mo12300a(Canvas canvas, Paint paint, int i, Bitmap bitmap, C1600b c1600b) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inSampleSize = i;
        options.inMutable = true;
        options.inBitmap = bitmap;
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(c1600b.m12261f(), 0, m20374c(c1600b), options);
        paint.setXfermode(this.f7111j ? null : f7108g);
        float f = i;
        canvas.drawBitmap(decodeByteArray, (this.f7042d * 2.0f) / f, (this.f7043e * 2.0f) / f, paint);
        return decodeByteArray;
    }
}
