package com.github.penfeizhou.animation.gif.decode;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import com.github.penfeizhou.animation.gif.p322io.C4322a;
import com.github.penfeizhou.animation.gif.p322io.GifReader;
import com.github.penfeizhou.animation.p323io.Reader;
import java.nio.ByteBuffer;
import p063c.p106i.p107a.p108a.p112c.AbstractC1578a;
import p063c.p106i.p107a.p108a.p112c.AbstractC1579b;
import p063c.p106i.p107a.p108a.p116g.AbstractC1606b;

/* renamed from: com.github.penfeizhou.animation.gif.decode.g */
/* loaded from: classes.dex */
public class C4313g extends AbstractC1579b<GifReader, C4322a> {

    /* renamed from: w */
    private final Paint f16049w;

    /* renamed from: v */
    private C4322a f16048v = new C4322a();

    /* renamed from: x */
    private int f16050x = 0;

    /* renamed from: y */
    private C4315b f16051y = new C4315b();

    /* renamed from: z */
    private int f16052z = 0;

    /* renamed from: com.github.penfeizhou.animation.gif.decode.g$b */
    /* loaded from: classes.dex */
    public class C4315b {

        /* renamed from: a */
        ByteBuffer f16053a;

        private C4315b() {
            C4313g.this = r1;
        }
    }

    public C4313g(AbstractC1606b abstractC1606b, AbstractC1579b.AbstractC1588i abstractC1588i) {
        super(abstractC1606b, abstractC1588i);
        Paint paint = new Paint();
        this.f16049w = paint;
        paint.setAntiAlias(true);
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b
    /* renamed from: G */
    protected void mo13201G() {
        this.f16051y.f16053a = null;
        this.f16048v = null;
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b
    /* renamed from: I */
    protected void mo13200I(AbstractC1578a abstractC1578a) {
        GifFrame gifFrame = (GifFrame) abstractC1578a;
        Bitmap m21428D = m21428D(this.f7089q.width() / this.f7085m, this.f7089q.height() / this.f7085m);
        Canvas canvas = this.f7087o.get(m21428D);
        if (canvas == null) {
            canvas = new Canvas(m21428D);
            this.f7087o.put(m21428D, canvas);
        }
        Canvas canvas2 = canvas;
        this.f7088p.rewind();
        m21428D.copyPixelsFromBuffer(this.f7088p);
        int i = !gifFrame.m13207d() ? this.f16050x : 0;
        int i2 = this.f7079g;
        if (i2 == 0) {
            m21428D.eraseColor(i);
        } else {
            GifFrame gifFrame2 = (GifFrame) this.f7078f.get(i2 - 1);
            canvas2.save();
            int i3 = gifFrame2.f7070d;
            int i4 = this.f7085m;
            int i5 = gifFrame2.f7071e;
            canvas2.clipRect(i3 / i4, i5 / i4, (i3 + gifFrame2.f7068b) / i4, (i5 + gifFrame2.f7069c) / i4);
            int i6 = gifFrame2.f16035h;
            if (i6 == 2) {
                canvas2.drawColor(this.f16050x, PorterDuff.Mode.CLEAR);
            } else if (i6 == 3) {
                this.f16051y.f16053a.rewind();
                Bitmap m21428D2 = m21428D(this.f7089q.width() / this.f7085m, this.f7089q.height() / this.f7085m);
                m21428D2.copyPixelsFromBuffer(this.f16051y.f16053a);
                canvas2.drawBitmap(m21428D2, 0.0f, 0.0f, this.f16049w);
                m21427F(m21428D2);
            }
            canvas2.restore();
            if (gifFrame.f16035h == 3 && gifFrame2.f16035h != 3) {
                this.f7088p.rewind();
                this.f16051y.f16053a.rewind();
                this.f16051y.f16053a.put(this.f7088p);
            }
        }
        int i7 = abstractC1578a.f7068b;
        int i8 = this.f7085m;
        Bitmap m21428D3 = m21428D(i7 / i8, abstractC1578a.f7069c / i8);
        gifFrame.mo13210a(canvas2, this.f16049w, this.f7085m, m21428D3, mo13193y());
        canvas2.drawColor(i, PorterDuff.Mode.DST_OVER);
        m21427F(m21428D3);
        this.f7088p.rewind();
        m21428D.copyPixelsToBuffer(this.f7088p);
        m21427F(m21428D);
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b
    /* renamed from: O */
    public GifReader mo13194w(Reader reader) {
        return new GifReader(reader);
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b
    /* renamed from: P */
    public C4322a mo13193y() {
        if (this.f16048v == null) {
            this.f16048v = new C4322a();
        }
        return this.f16048v;
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b
    /* renamed from: Q */
    public Rect mo13202E(GifReader gifReader) {
        C4309c c4309c = null;
        C4318i c4318i = null;
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        for (AbstractC4308b abstractC4308b : C4316h.m13190c(gifReader)) {
            if (abstractC4308b instanceof C4320k) {
                C4320k c4320k = (C4320k) abstractC4308b;
                i2 = c4320k.f16067a;
                i3 = c4320k.f16068b;
                if (c4320k.m13184b()) {
                    i = c4320k.f16070d & 255;
                }
            } else if (abstractC4308b instanceof C4309c) {
                c4309c = (C4309c) abstractC4308b;
            } else if (abstractC4308b instanceof C4318i) {
                c4318i = (C4318i) abstractC4308b;
            } else if (abstractC4308b instanceof C4319j) {
                this.f7078f.add(new GifFrame(gifReader, c4309c, c4318i, (C4319j) abstractC4308b));
            } else if (abstractC4308b instanceof C4307a) {
                C4307a c4307a = (C4307a) abstractC4308b;
                if ("NETSCAPE2.0".equals(c4307a.f16042b)) {
                    this.f16052z = c4307a.f16041a;
                }
            }
        }
        int i4 = i2 * i3;
        int i5 = this.f7085m;
        this.f7088p = ByteBuffer.allocate(((i4 / (i5 * i5)) + 1) * 4);
        C4315b c4315b = this.f16051y;
        int i6 = this.f7085m;
        c4315b.f16053a = ByteBuffer.allocate(((i4 / (i6 * i6)) + 1) * 4);
        if (c4309c != null && i > 0) {
            int i7 = c4309c.m13206b()[i];
            this.f16050x = Color.rgb(i7 & 255, (i7 >> 8) & 255, (i7 >> 16) & 255);
        }
        return new Rect(0, 0, i2, i3);
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b
    /* renamed from: q */
    protected int mo13196q(int i, int i2) {
        return 1;
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b
    /* renamed from: u */
    protected int mo13195u() {
        return this.f16052z;
    }
}
