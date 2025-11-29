package p063c.p106i.p107a.p108a.p117h.p118b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import java.io.IOException;
import p063c.p106i.p107a.p108a.p112c.AbstractC1578a;
import p063c.p106i.p107a.p108a.p117h.p119c.C1623a;
import p063c.p106i.p107a.p108a.p117h.p119c.C1624b;

/* renamed from: c.i.a.a.h.b.d */
/* loaded from: classes.dex */
public class C1611d extends AbstractC1578a<C1623a, C1624b> {

    /* renamed from: g */
    private static final PorterDuffXfermode f7136g = new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER);

    /* renamed from: h */
    final int f7137h;

    /* renamed from: i */
    final int f7138i;

    /* renamed from: j */
    final boolean f7139j;

    /* renamed from: k */
    final boolean f7140k;

    /* renamed from: l */
    private final boolean f7141l;

    public C1611d(C1623a c1623a, C1610c c1610c) {
        super(c1623a);
        this.f7068b = c1610c.f7129g;
        this.f7069c = c1610c.f7130h;
        this.f7070d = c1610c.f7127e;
        this.f7071e = c1610c.f7128f;
        int i = c1610c.f7131i;
        this.f7072f = i;
        if (i == 0) {
            this.f7072f = 100;
        }
        this.f7139j = c1610c.m21384d();
        this.f7140k = c1610c.m21383e();
        this.f7137h = c1610c.f7144c + 8 + 16;
        int i2 = c1610c.f7143b;
        boolean z = true;
        this.f7138i = (i2 - 16) + (i2 & 1);
        this.f7141l = c1610c.f7133k == null ? false : z;
    }

    /* renamed from: c */
    private int m21381c(C1624b c1624b) {
        int i = 30 + this.f7138i;
        c1624b.mo13173d(i);
        c1624b.m21361h("RIFF");
        c1624b.m21359j(i);
        c1624b.m21361h("WEBP");
        c1624b.m21359j(C1618k.f7149d);
        c1624b.m21359j(10);
        c1624b.m13175b((byte) (this.f7141l ? 16 : 0));
        c1624b.m21360i(0);
        c1624b.m21362g(this.f7068b);
        c1624b.m21362g(this.f7069c);
        try {
            ((C1623a) this.f7067a).reset();
            ((C1623a) this.f7067a).skip(this.f7137h);
            ((C1623a) this.f7067a).read(c1624b.m13171f(), c1624b.m13176a(), this.f7138i);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return i;
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1578a
    /* renamed from: b */
    public Bitmap mo13210a(Canvas canvas, Paint paint, int i, Bitmap bitmap, C1624b c1624b) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inSampleSize = i;
        options.inMutable = true;
        options.inBitmap = bitmap;
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(c1624b.m13171f(), 0, m21381c(c1624b), options);
        paint.setXfermode(this.f7139j ? null : f7136g);
        float f = i;
        canvas.drawBitmap(decodeByteArray, (this.f7070d * 2.0f) / f, (this.f7071e * 2.0f) / f, paint);
        return decodeByteArray;
    }
}
