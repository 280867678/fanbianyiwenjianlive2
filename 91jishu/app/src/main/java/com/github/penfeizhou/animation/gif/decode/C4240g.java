package com.github.penfeizhou.animation.gif.decode;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import com.github.penfeizhou.animation.gif.p317io.C4249a;
import com.github.penfeizhou.animation.gif.p317io.GifReader;
import com.github.penfeizhou.animation.p318io.Reader;
import java.nio.ByteBuffer;
import p063c.p104h.p105a.p106a.p110c.AbstractC1554a;
import p063c.p104h.p105a.p106a.p110c.AbstractC1555b;
import p063c.p104h.p105a.p106a.p114g.AbstractC1582b;

/* renamed from: com.github.penfeizhou.animation.gif.decode.g */
/* loaded from: classes.dex */
public class C4240g extends AbstractC1555b<GifReader, C4249a> {

    /* renamed from: w */
    private final Paint f15876w;

    /* renamed from: v */
    private C4249a f15875v = new C4249a();

    /* renamed from: x */
    private int f15877x = 0;

    /* renamed from: y */
    private C4242b f15878y = new C4242b();

    /* renamed from: z */
    private int f15879z = 0;

    /* renamed from: com.github.penfeizhou.animation.gif.decode.g$b */
    /* loaded from: classes.dex */
    public class C4242b {

        /* renamed from: a */
        ByteBuffer f15880a;

        private C4242b() {
            C4240g.this = r1;
        }
    }

    public C4240g(AbstractC1582b abstractC1582b, AbstractC1555b.AbstractC1564i abstractC1564i) {
        super(abstractC1582b, abstractC1564i);
        Paint paint = new Paint();
        this.f15876w = paint;
        paint.setAntiAlias(true);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b
    /* renamed from: G */
    protected void mo12291G() {
        this.f15878y.f15880a = null;
        this.f15875v = null;
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b
    /* renamed from: I */
    protected void mo12290I(AbstractC1554a abstractC1554a) {
        GifFrame gifFrame = (GifFrame) abstractC1554a;
        Bitmap m20421D = m20421D(this.f7061q.width() / this.f7057m, this.f7061q.height() / this.f7057m);
        Canvas canvas = this.f7059o.get(m20421D);
        if (canvas == null) {
            canvas = new Canvas(m20421D);
            this.f7059o.put(m20421D, canvas);
        }
        Canvas canvas2 = canvas;
        this.f7060p.rewind();
        m20421D.copyPixelsFromBuffer(this.f7060p);
        int i = !gifFrame.m12297d() ? this.f15877x : 0;
        int i2 = this.f7051g;
        if (i2 == 0) {
            m20421D.eraseColor(i);
        } else {
            GifFrame gifFrame2 = (GifFrame) this.f7050f.get(i2 - 1);
            canvas2.save();
            int i3 = gifFrame2.f7042d;
            int i4 = this.f7057m;
            int i5 = gifFrame2.f7043e;
            canvas2.clipRect(i3 / i4, i5 / i4, (i3 + gifFrame2.f7040b) / i4, (i5 + gifFrame2.f7041c) / i4);
            int i6 = gifFrame2.f15862h;
            if (i6 == 2) {
                canvas2.drawColor(this.f15877x, PorterDuff.Mode.CLEAR);
            } else if (i6 == 3) {
                this.f15878y.f15880a.rewind();
                Bitmap m20421D2 = m20421D(this.f7061q.width() / this.f7057m, this.f7061q.height() / this.f7057m);
                m20421D2.copyPixelsFromBuffer(this.f15878y.f15880a);
                canvas2.drawBitmap(m20421D2, 0.0f, 0.0f, this.f15876w);
                m20420F(m20421D2);
            }
            canvas2.restore();
            if (gifFrame.f15862h == 3 && gifFrame2.f15862h != 3) {
                this.f7060p.rewind();
                this.f15878y.f15880a.rewind();
                this.f15878y.f15880a.put(this.f7060p);
            }
        }
        int i7 = abstractC1554a.f7040b;
        int i8 = this.f7057m;
        Bitmap m20421D3 = m20421D(i7 / i8, abstractC1554a.f7041c / i8);
        gifFrame.mo12300a(canvas2, this.f15876w, this.f7057m, m20421D3, mo12283y());
        canvas2.drawColor(i, PorterDuff.Mode.DST_OVER);
        m20420F(m20421D3);
        this.f7060p.rewind();
        m20421D.copyPixelsToBuffer(this.f7060p);
        m20420F(m20421D);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b
    /* renamed from: O */
    public GifReader mo12284w(Reader reader) {
        return new GifReader(reader);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b
    /* renamed from: P */
    public C4249a mo12283y() {
        if (this.f15875v == null) {
            this.f15875v = new C4249a();
        }
        return this.f15875v;
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b
    /* renamed from: Q */
    public Rect mo12292E(GifReader gifReader) {
        C4236c c4236c = null;
        C4245i c4245i = null;
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        for (AbstractC4235b abstractC4235b : C4243h.m12280c(gifReader)) {
            if (abstractC4235b instanceof C4247k) {
                C4247k c4247k = (C4247k) abstractC4235b;
                i2 = c4247k.f15894a;
                i3 = c4247k.f15895b;
                if (c4247k.m12274b()) {
                    i = c4247k.f15897d & 255;
                }
            } else if (abstractC4235b instanceof C4236c) {
                c4236c = (C4236c) abstractC4235b;
            } else if (abstractC4235b instanceof C4245i) {
                c4245i = (C4245i) abstractC4235b;
            } else if (abstractC4235b instanceof C4246j) {
                this.f7050f.add(new GifFrame(gifReader, c4236c, c4245i, (C4246j) abstractC4235b));
            } else if (abstractC4235b instanceof C4234a) {
                C4234a c4234a = (C4234a) abstractC4235b;
                if ("NETSCAPE2.0".equals(c4234a.f15869b)) {
                    this.f15879z = c4234a.f15868a;
                }
            }
        }
        int i4 = i2 * i3;
        int i5 = this.f7057m;
        this.f7060p = ByteBuffer.allocate(((i4 / (i5 * i5)) + 1) * 4);
        C4242b c4242b = this.f15878y;
        int i6 = this.f7057m;
        c4242b.f15880a = ByteBuffer.allocate(((i4 / (i6 * i6)) + 1) * 4);
        if (c4236c != null && i > 0) {
            int i7 = c4236c.m12296b()[i];
            this.f15877x = Color.rgb(i7 & 255, (i7 >> 8) & 255, (i7 >> 16) & 255);
        }
        return new Rect(0, 0, i2, i3);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b
    /* renamed from: q */
    protected int mo12286q(int i, int i2) {
        return 1;
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b
    /* renamed from: u */
    protected int mo12285u() {
        return this.f15879z;
    }
}
