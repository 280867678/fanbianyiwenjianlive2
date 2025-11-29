package com.github.penfeizhou.animation.gif.decode;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import com.github.penfeizhou.animation.gif.p318io.C4227a;
import com.github.penfeizhou.animation.gif.p318io.GifReader;
import com.github.penfeizhou.animation.p319io.Reader;
import java.nio.ByteBuffer;
import p063c.p104h.p105a.p106a.p110c.AbstractC1536a;
import p063c.p104h.p105a.p106a.p110c.AbstractC1537b;
import p063c.p104h.p105a.p106a.p114g.AbstractC1564b;

/* renamed from: com.github.penfeizhou.animation.gif.decode.g */
/* loaded from: classes.dex */
public class C4218g extends AbstractC1537b<GifReader, C4227a> {

    /* renamed from: w */
    private final Paint f15863w;

    /* renamed from: v */
    private C4227a f15862v = new C4227a();

    /* renamed from: x */
    private int f15864x = 0;

    /* renamed from: y */
    private C4220b f15865y = new C4220b();

    /* renamed from: z */
    private int f15866z = 0;

    /* renamed from: com.github.penfeizhou.animation.gif.decode.g$b */
    /* loaded from: classes.dex */
    public class C4220b {

        /* renamed from: a */
        ByteBuffer f15867a;

        private C4220b() {
            C4218g.this = r1;
        }
    }

    public C4218g(AbstractC1564b abstractC1564b, AbstractC1537b.AbstractC1546i abstractC1546i) {
        super(abstractC1564b, abstractC1546i);
        Paint paint = new Paint();
        this.f15863w = paint;
        paint.setAntiAlias(true);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b
    /* renamed from: G */
    protected void mo6882G() {
        this.f15865y.f15867a = null;
        this.f15862v = null;
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b
    /* renamed from: I */
    protected void mo6883I(AbstractC1536a abstractC1536a) {
        GifFrame gifFrame = (GifFrame) abstractC1536a;
        Bitmap mo6902D = mo6902D(this.f7055q.width() / this.f7051m, this.f7055q.height() / this.f7051m);
        Canvas canvas = this.f7053o.get(mo6902D);
        if (canvas == null) {
            canvas = new Canvas(mo6902D);
            this.f7053o.put(mo6902D, canvas);
        }
        Canvas canvas2 = canvas;
        this.f7054p.rewind();
        mo6902D.copyPixelsFromBuffer(this.f7054p);
        int i = !gifFrame.mo14995d() ? this.f15864x : 0;
        int i2 = this.f7045g;
        if (i2 == 0) {
            mo6902D.eraseColor(i);
        } else {
            GifFrame gifFrame2 = (GifFrame) this.f7044f.get(i2 - 1);
            canvas2.save();
            int i3 = gifFrame2.f7036d;
            int i4 = this.f7051m;
            int i5 = gifFrame2.f7037e;
            canvas2.clipRect(i3 / i4, i5 / i4, (i3 + gifFrame2.f7034b) / i4, (i5 + gifFrame2.f7035c) / i4);
            int i6 = gifFrame2.f15849h;
            if (i6 == 2) {
                canvas2.drawColor(this.f15864x, PorterDuff.Mode.CLEAR);
            } else if (i6 == 3) {
                this.f15865y.f15867a.rewind();
                Bitmap mo6902D2 = mo6902D(this.f7055q.width() / this.f7051m, this.f7055q.height() / this.f7051m);
                mo6902D2.copyPixelsFromBuffer(this.f15865y.f15867a);
                canvas2.drawBitmap(mo6902D2, 0.0f, 0.0f, this.f15863w);
                mo6903F(mo6902D2);
            }
            canvas2.restore();
            if (gifFrame.f15849h == 3 && gifFrame2.f15849h != 3) {
                this.f7054p.rewind();
                this.f15865y.f15867a.rewind();
                this.f15865y.f15867a.put(this.f7054p);
            }
        }
        int i7 = abstractC1536a.f7034b;
        int i8 = this.f7051m;
        Bitmap mo6902D3 = mo6902D(i7 / i8, abstractC1536a.f7035c / i8);
        gifFrame.mo6890a(canvas2, this.f15863w, this.f7051m, mo6902D3, mo6889y());
        canvas2.drawColor(i, PorterDuff.Mode.DST_OVER);
        mo6903F(mo6902D3);
        this.f7054p.rewind();
        mo6902D.copyPixelsToBuffer(this.f7054p);
        mo6903F(mo6902D);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b
    /* renamed from: O */
    public GifReader mo6888w(Reader reader) {
        return new GifReader(reader);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b
    /* renamed from: P */
    public C4227a mo6889y() {
        if (this.f15862v == null) {
            this.f15862v = new C4227a();
        }
        return this.f15862v;
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b
    /* renamed from: Q */
    public Rect mo6881E(GifReader gifReader) {
        C4214c c4214c = null;
        C4223i c4223i = null;
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        for (AbstractC4213b abstractC4213b : C4221h.m18179c(gifReader)) {
            if (abstractC4213b instanceof C4225k) {
                C4225k c4225k = (C4225k) abstractC4213b;
                i2 = c4225k.f15881a;
                i3 = c4225k.f15882b;
                if (c4225k.mo15007b()) {
                    i = c4225k.f15884d & 255;
                }
            } else if (abstractC4213b instanceof C4214c) {
                c4214c = (C4214c) abstractC4213b;
            } else if (abstractC4213b instanceof C4223i) {
                c4223i = (C4223i) abstractC4213b;
            } else if (abstractC4213b instanceof C4224j) {
                this.f7044f.add(new GifFrame(gifReader, c4214c, c4223i, (C4224j) abstractC4213b));
            } else if (abstractC4213b instanceof C4212a) {
                C4212a c4212a = (C4212a) abstractC4213b;
                if ("NETSCAPE2.0".equals(c4212a.f15856b)) {
                    this.f15866z = c4212a.f15855a;
                }
            }
        }
        int i4 = i2 * i3;
        int i5 = this.f7051m;
        this.f7054p = ByteBuffer.allocate(((i4 / (i5 * i5)) + 1) * 4);
        C4220b c4220b = this.f15865y;
        int i6 = this.f7051m;
        c4220b.f15867a = ByteBuffer.allocate(((i4 / (i6 * i6)) + 1) * 4);
        if (c4214c != null && i > 0) {
            int i7 = c4214c.mo14997b()[i];
            this.f15864x = Color.rgb(i7 & 255, (i7 >> 8) & 255, (i7 >> 16) & 255);
        }
        return new Rect(0, 0, i2, i3);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b
    /* renamed from: q */
    protected int mo6911q(int i, int i2) {
        return 1;
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b
    /* renamed from: u */
    protected int mo6887u() {
        return this.f15866z;
    }
}
