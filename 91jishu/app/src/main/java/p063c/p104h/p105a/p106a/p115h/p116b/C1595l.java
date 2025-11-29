package p063c.p104h.p105a.p106a.p115h.p116b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import com.github.penfeizhou.animation.p318io.Reader;
import p063c.p104h.p105a.p106a.p110c.AbstractC1554a;
import p063c.p104h.p105a.p106a.p110c.AbstractC1555b;
import p063c.p104h.p105a.p106a.p114g.AbstractC1582b;
import p063c.p104h.p105a.p106a.p115h.p117c.C1599a;
import p063c.p104h.p105a.p106a.p115h.p117c.C1600b;

/* renamed from: c.h.a.a.h.b.l */
/* loaded from: classes.dex */
public class C1595l extends AbstractC1555b<C1599a, C1600b> {

    /* renamed from: A */
    private boolean f7125A;

    /* renamed from: B */
    private int f7126B;

    /* renamed from: C */
    private C1600b f7127C;

    /* renamed from: v */
    private final Paint f7128v;

    /* renamed from: w */
    private Paint f7129w;

    /* renamed from: x */
    private int f7130x;

    /* renamed from: y */
    private int f7131y;

    /* renamed from: z */
    private int f7132z;

    public C1595l(AbstractC1582b abstractC1582b, AbstractC1555b.AbstractC1564i abstractC1564i) {
        super(abstractC1582b, abstractC1564i);
        Paint paint = new Paint();
        this.f7128v = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b
    /* renamed from: G */
    protected void mo12291G() {
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b
    /* renamed from: I */
    protected void mo12290I(AbstractC1554a abstractC1554a) {
        if (abstractC1554a == null) {
            return;
        }
        Bitmap m20421D = m20421D(this.f7061q.width() / this.f7057m, this.f7061q.height() / this.f7057m);
        Canvas canvas = this.f7059o.get(m20421D);
        if (canvas == null) {
            canvas = new Canvas(m20421D);
            this.f7059o.put(m20421D, canvas);
        }
        this.f7060p.rewind();
        m20421D.copyPixelsFromBuffer(this.f7060p);
        int i = this.f7051g;
        if (i == 0) {
            canvas.drawColor(this.f7125A ? 0 : this.f7126B, PorterDuff.Mode.SRC);
        } else {
            AbstractC1554a abstractC1554a2 = this.f7050f.get(i - 1);
            if ((abstractC1554a2 instanceof C1587d) && ((C1587d) abstractC1554a2).f7112k) {
                int i2 = abstractC1554a2.f7042d;
                int i3 = this.f7057m;
                int i4 = abstractC1554a2.f7043e;
                canvas.drawRect((i2 * 2.0f) / i3, (i4 * 2.0f) / i3, ((i2 * 2) + abstractC1554a2.f7040b) / i3, ((i4 * 2) + abstractC1554a2.f7041c) / i3, this.f7128v);
            }
        }
        int i5 = abstractC1554a.f7040b;
        int i6 = this.f7057m;
        Bitmap m20421D2 = m20421D(i5 / i6, abstractC1554a.f7041c / i6);
        m20420F(abstractC1554a.mo12300a(canvas, this.f7129w, this.f7057m, m20421D2, mo12283y()));
        m20420F(m20421D2);
        this.f7060p.rewind();
        m20421D.copyPixelsToBuffer(this.f7060p);
        m20420F(m20421D);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b
    /* renamed from: O */
    public C1599a mo12284w(Reader reader) {
        return new C1599a(reader);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b
    /* renamed from: P */
    public C1600b mo12283y() {
        if (this.f7127C == null) {
            this.f7127C = new C1600b();
        }
        return this.f7127C;
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b
    /* renamed from: Q */
    public Rect mo12292E(C1599a c1599a) {
        boolean z = false;
        boolean z2 = false;
        for (C1588e c1588e : C1596m.m20364b(c1599a)) {
            if (c1588e instanceof C1594k) {
                C1594k c1594k = (C1594k) c1588e;
                this.f7131y = c1594k.f7123f;
                this.f7132z = c1594k.f7124g;
                this.f7125A = c1594k.m20370d();
                z2 = true;
            } else if (c1588e instanceof C1585b) {
                C1585b c1585b = (C1585b) c1588e;
                this.f7126B = c1585b.f7096e;
                this.f7130x = c1585b.f7097f;
                z = true;
            } else if (c1588e instanceof C1586c) {
                this.f7050f.add(new C1587d(c1599a, (C1586c) c1588e));
            }
        }
        if (!z) {
            if (!z2) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(c1599a.toInputStream(), null, options);
                this.f7131y = options.outWidth;
                this.f7132z = options.outHeight;
            }
            this.f7050f.add(new C1591h(c1599a, this.f7131y, this.f7132z));
            this.f7130x = 1;
        }
        Paint paint = new Paint();
        this.f7129w = paint;
        paint.setAntiAlias(true);
        if (!this.f7125A) {
            this.f7128v.setColor(this.f7126B);
        }
        return new Rect(0, 0, this.f7131y, this.f7132z);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b
    /* renamed from: u */
    protected int mo12285u() {
        return this.f7130x;
    }
}
