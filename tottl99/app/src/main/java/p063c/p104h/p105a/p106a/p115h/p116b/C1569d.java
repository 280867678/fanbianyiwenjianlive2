package p063c.p104h.p105a.p106a.p115h.p116b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import java.io.IOException;
import p063c.p104h.p105a.p106a.p110c.AbstractC1536a;
import p063c.p104h.p105a.p106a.p115h.p117c.C1581a;
import p063c.p104h.p105a.p106a.p115h.p117c.C1582b;

/* renamed from: c.h.a.a.h.b.d */
/* loaded from: classes.dex */
public class C1569d extends AbstractC1536a<C1581a, C1582b> {

    /* renamed from: g */
    private static final PorterDuffXfermode f7102g = new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER);

    /* renamed from: h */
    final int f7103h;

    /* renamed from: i */
    final int f7104i;

    /* renamed from: j */
    final boolean f7105j;

    /* renamed from: k */
    final boolean f7106k;

    /* renamed from: l */
    private final boolean f7107l;

    public C1569d(C1581a c1581a, C1568c c1568c) {
        super(c1581a);
        this.f7034b = c1568c.f7095g;
        this.f7035c = c1568c.f7096h;
        this.f7036d = c1568c.f7093e;
        this.f7037e = c1568c.f7094f;
        int i = c1568c.f7097i;
        this.f7038f = i;
        if (i == 0) {
            this.f7038f = 100;
        }
        this.f7105j = c1568c.mo6941d();
        this.f7106k = c1568c.mo6942e();
        this.f7103h = c1568c.f7110c + 8 + 16;
        int i2 = c1568c.f7109b;
        boolean z = true;
        this.f7104i = (i2 - 16) + (i2 & 1);
        this.f7107l = c1568c.f7099k == null ? false : z;
    }

    /* renamed from: c */
    private int m7731c(C1582b c1582b) {
        int i = 30 + this.f7104i;
        c1582b.mo6898d(i);
        c1582b.mo6957h("RIFF");
        c1582b.mo6959j(i);
        c1582b.mo6957h("WEBP");
        c1582b.mo6959j(C1576k.f7115d);
        c1582b.mo6959j(10);
        c1582b.mo15023b((byte) (this.f7107l ? 16 : 0));
        c1582b.mo6958i(0);
        c1582b.mo6956g(this.f7034b);
        c1582b.mo6956g(this.f7035c);
        try {
            ((C1581a) this.f7033a).reset();
            ((C1581a) this.f7033a).skip(this.f7103h);
            ((C1581a) this.f7033a).read(c1582b.mo15026f(), c1582b.mo15022a(), this.f7104i);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return i;
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1536a
    /* renamed from: b */
    public Bitmap mo6890a(Canvas canvas, Paint paint, int i, Bitmap bitmap, C1582b c1582b) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inSampleSize = i;
        options.inMutable = true;
        options.inBitmap = bitmap;
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(c1582b.mo15026f(), 0, m7731c(c1582b), options);
        paint.setXfermode(this.f7105j ? null : f7102g);
        float f = i;
        canvas.drawBitmap(decodeByteArray, (this.f7036d * 2.0f) / f, (this.f7037e * 2.0f) / f, paint);
        return decodeByteArray;
    }
}
