package p063c.p104h.p105a.p106a.p115h.p116b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import com.github.penfeizhou.animation.p319io.Reader;
import p063c.p104h.p105a.p106a.p110c.AbstractC1536a;
import p063c.p104h.p105a.p106a.p110c.AbstractC1537b;
import p063c.p104h.p105a.p106a.p114g.AbstractC1564b;
import p063c.p104h.p105a.p106a.p115h.p117c.C1581a;
import p063c.p104h.p105a.p106a.p115h.p117c.C1582b;

/* renamed from: c.h.a.a.h.b.l */
/* loaded from: classes.dex */
public class C1577l extends AbstractC1537b<C1581a, C1582b> {

    /* renamed from: A */
    private boolean f7119A;

    /* renamed from: B */
    private int f7120B;

    /* renamed from: C */
    private C1582b f7121C;

    /* renamed from: v */
    private final Paint f7122v;

    /* renamed from: w */
    private Paint f7123w;

    /* renamed from: x */
    private int f7124x;

    /* renamed from: y */
    private int f7125y;

    /* renamed from: z */
    private int f7126z;

    public C1577l(AbstractC1564b abstractC1564b, AbstractC1537b.AbstractC1546i abstractC1546i) {
        super(abstractC1564b, abstractC1546i);
        Paint paint = new Paint();
        this.f7122v = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b
    /* renamed from: G */
    protected void mo6882G() {
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b
    /* renamed from: I */
    protected void mo6883I(AbstractC1536a abstractC1536a) {
        if (abstractC1536a == null) {
            return;
        }
        Bitmap mo6902D = mo6902D(this.f7055q.width() / this.f7051m, this.f7055q.height() / this.f7051m);
        Canvas canvas = this.f7053o.get(mo6902D);
        if (canvas == null) {
            canvas = new Canvas(mo6902D);
            this.f7053o.put(mo6902D, canvas);
        }
        this.f7054p.rewind();
        mo6902D.copyPixelsFromBuffer(this.f7054p);
        int i = this.f7045g;
        if (i == 0) {
            canvas.drawColor(this.f7119A ? 0 : this.f7120B, PorterDuff.Mode.SRC);
        } else {
            AbstractC1536a abstractC1536a2 = this.f7044f.get(i - 1);
            if ((abstractC1536a2 instanceof C1569d) && ((C1569d) abstractC1536a2).f7106k) {
                int i2 = abstractC1536a2.f7036d;
                int i3 = this.f7051m;
                int i4 = abstractC1536a2.f7037e;
                canvas.drawRect((i2 * 2.0f) / i3, (i4 * 2.0f) / i3, ((i2 * 2) + abstractC1536a2.f7034b) / i3, ((i4 * 2) + abstractC1536a2.f7035c) / i3, this.f7122v);
            }
        }
        int i5 = abstractC1536a.f7034b;
        int i6 = this.f7051m;
        Bitmap mo6902D2 = mo6902D(i5 / i6, abstractC1536a.f7035c / i6);
        mo6903F(abstractC1536a.mo6890a(canvas, this.f7123w, this.f7051m, mo6902D2, mo6889y()));
        mo6903F(mo6902D2);
        this.f7054p.rewind();
        mo6902D.copyPixelsToBuffer(this.f7054p);
        mo6903F(mo6902D);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b
    /* renamed from: O */
    public C1581a mo6888w(Reader reader) {
        return new C1581a(reader);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b
    /* renamed from: P */
    public C1582b mo6889y() {
        if (this.f7121C == null) {
            this.f7121C = new C1582b();
        }
        return this.f7121C;
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b
    /* renamed from: Q */
    public Rect mo6881E(C1581a c1581a) {
        boolean z = false;
        boolean z2 = false;
        for (C1570e c1570e : C1578m.m7751b(c1581a)) {
            if (c1570e instanceof C1576k) {
                C1576k c1576k = (C1576k) c1570e;
                this.f7125y = c1576k.f7117f;
                this.f7126z = c1576k.f7118g;
                this.f7119A = c1576k.mo6945d();
                z2 = true;
            } else if (c1570e instanceof C1567b) {
                C1567b c1567b = (C1567b) c1570e;
                this.f7120B = c1567b.f7090e;
                this.f7124x = c1567b.f7091f;
                z = true;
            } else if (c1570e instanceof C1568c) {
                this.f7044f.add(new C1569d(c1581a, (C1568c) c1570e));
            }
        }
        if (!z) {
            if (!z2) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(c1581a.toInputStream(), null, options);
                this.f7125y = options.outWidth;
                this.f7126z = options.outHeight;
            }
            this.f7044f.add(new C1573h(c1581a, this.f7125y, this.f7126z));
            this.f7124x = 1;
        }
        Paint paint = new Paint();
        this.f7123w = paint;
        paint.setAntiAlias(true);
        if (!this.f7119A) {
            this.f7122v.setColor(this.f7120B);
        }
        return new Rect(0, 0, this.f7125y, this.f7126z);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b
    /* renamed from: u */
    protected int mo6887u() {
        return this.f7124x;
    }
}
