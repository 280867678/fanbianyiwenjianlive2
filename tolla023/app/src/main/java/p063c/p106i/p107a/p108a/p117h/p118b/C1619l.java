package p063c.p106i.p107a.p108a.p117h.p118b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import com.github.penfeizhou.animation.p323io.Reader;
import p063c.p106i.p107a.p108a.p112c.AbstractC1578a;
import p063c.p106i.p107a.p108a.p112c.AbstractC1579b;
import p063c.p106i.p107a.p108a.p116g.AbstractC1606b;
import p063c.p106i.p107a.p108a.p117h.p119c.C1623a;
import p063c.p106i.p107a.p108a.p117h.p119c.C1624b;

/* renamed from: c.i.a.a.h.b.l */
/* loaded from: classes.dex */
public class C1619l extends AbstractC1579b<C1623a, C1624b> {

    /* renamed from: A */
    private boolean f7153A;

    /* renamed from: B */
    private int f7154B;

    /* renamed from: C */
    private C1624b f7155C;

    /* renamed from: v */
    private final Paint f7156v;

    /* renamed from: w */
    private Paint f7157w;

    /* renamed from: x */
    private int f7158x;

    /* renamed from: y */
    private int f7159y;

    /* renamed from: z */
    private int f7160z;

    public C1619l(AbstractC1606b abstractC1606b, AbstractC1579b.AbstractC1588i abstractC1588i) {
        super(abstractC1606b, abstractC1588i);
        Paint paint = new Paint();
        this.f7156v = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b
    /* renamed from: G */
    protected void mo13201G() {
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b
    /* renamed from: I */
    protected void mo13200I(AbstractC1578a abstractC1578a) {
        if (abstractC1578a == null) {
            return;
        }
        Bitmap m21428D = m21428D(this.f7089q.width() / this.f7085m, this.f7089q.height() / this.f7085m);
        Canvas canvas = this.f7087o.get(m21428D);
        if (canvas == null) {
            canvas = new Canvas(m21428D);
            this.f7087o.put(m21428D, canvas);
        }
        this.f7088p.rewind();
        m21428D.copyPixelsFromBuffer(this.f7088p);
        int i = this.f7079g;
        if (i == 0) {
            canvas.drawColor(this.f7153A ? 0 : this.f7154B, PorterDuff.Mode.SRC);
        } else {
            AbstractC1578a abstractC1578a2 = this.f7078f.get(i - 1);
            if ((abstractC1578a2 instanceof C1611d) && ((C1611d) abstractC1578a2).f7140k) {
                int i2 = abstractC1578a2.f7070d;
                int i3 = this.f7085m;
                int i4 = abstractC1578a2.f7071e;
                canvas.drawRect((i2 * 2.0f) / i3, (i4 * 2.0f) / i3, ((i2 * 2) + abstractC1578a2.f7068b) / i3, ((i4 * 2) + abstractC1578a2.f7069c) / i3, this.f7156v);
            }
        }
        int i5 = abstractC1578a.f7068b;
        int i6 = this.f7085m;
        Bitmap m21428D2 = m21428D(i5 / i6, abstractC1578a.f7069c / i6);
        m21427F(abstractC1578a.mo13210a(canvas, this.f7157w, this.f7085m, m21428D2, mo13193y()));
        m21427F(m21428D2);
        this.f7088p.rewind();
        m21428D.copyPixelsToBuffer(this.f7088p);
        m21427F(m21428D);
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b
    /* renamed from: O */
    public C1623a mo13194w(Reader reader) {
        return new C1623a(reader);
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b
    /* renamed from: P */
    public C1624b mo13193y() {
        if (this.f7155C == null) {
            this.f7155C = new C1624b();
        }
        return this.f7155C;
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b
    /* renamed from: Q */
    public Rect mo13202E(C1623a c1623a) {
        boolean z = false;
        boolean z2 = false;
        for (C1612e c1612e : C1620m.m21371b(c1623a)) {
            if (c1612e instanceof C1618k) {
                C1618k c1618k = (C1618k) c1612e;
                this.f7159y = c1618k.f7151f;
                this.f7160z = c1618k.f7152g;
                this.f7153A = c1618k.m21377d();
                z2 = true;
            } else if (c1612e instanceof C1609b) {
                C1609b c1609b = (C1609b) c1612e;
                this.f7154B = c1609b.f7124e;
                this.f7158x = c1609b.f7125f;
                z = true;
            } else if (c1612e instanceof C1610c) {
                this.f7078f.add(new C1611d(c1623a, (C1610c) c1612e));
            }
        }
        if (!z) {
            if (!z2) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(c1623a.toInputStream(), null, options);
                this.f7159y = options.outWidth;
                this.f7160z = options.outHeight;
            }
            this.f7078f.add(new C1615h(c1623a, this.f7159y, this.f7160z));
            this.f7158x = 1;
        }
        Paint paint = new Paint();
        this.f7157w = paint;
        paint.setAntiAlias(true);
        if (!this.f7153A) {
            this.f7156v.setColor(this.f7154B);
        }
        return new Rect(0, 0, this.f7159y, this.f7160z);
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b
    /* renamed from: u */
    protected int mo13195u() {
        return this.f7158x;
    }
}
