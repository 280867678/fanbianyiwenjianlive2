package org.eclipse.jetty.http;

import org.eclipse.jetty.p561io.Buffers;
import org.eclipse.jetty.p561io.C20598i;
import org.eclipse.jetty.util.p573b.AbstractC20884a;

/* renamed from: org.eclipse.jetty.http.e */
/* loaded from: classes.dex */
public class C20534e extends AbstractC20884a implements AbstractC20533d {

    /* renamed from: a */
    private int f63337a = 16384;

    /* renamed from: b */
    private int f63338b = 6144;

    /* renamed from: c */
    private int f63339c = 32768;

    /* renamed from: d */
    private int f63340d = 6144;

    /* renamed from: e */
    private int f63341e = 1024;

    /* renamed from: f */
    private Buffers.Type f63342f = Buffers.Type.BYTE_ARRAY;

    /* renamed from: g */
    private Buffers.Type f63343g = Buffers.Type.BYTE_ARRAY;

    /* renamed from: h */
    private Buffers.Type f63344h = Buffers.Type.BYTE_ARRAY;

    /* renamed from: i */
    private Buffers.Type f63345i = Buffers.Type.BYTE_ARRAY;

    /* renamed from: j */
    private Buffers f63346j;

    /* renamed from: k */
    private Buffers f63347k;

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: y */
    public int mo5109y() {
        return this.f63337a;
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: h */
    public void mo5130h(int i) {
        this.f63337a = i;
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: z */
    public int mo5108z() {
        return this.f63338b;
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: i */
    public void mo5127i(int i) {
        this.f63338b = i;
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: A */
    public int mo5165A() {
        return this.f63339c;
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: j */
    public void mo5124j(int i) {
        this.f63339c = i;
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: B */
    public int mo5164B() {
        return this.f63340d;
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: k */
    public void mo5122k(int i) {
        this.f63340d = i;
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: C */
    public Buffers.Type mo5163C() {
        return this.f63342f;
    }

    /* renamed from: a */
    public void m5748a(Buffers.Type type) {
        this.f63342f = type;
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: D */
    public Buffers.Type mo5162D() {
        return this.f63343g;
    }

    /* renamed from: b */
    public void m5747b(Buffers.Type type) {
        this.f63343g = type;
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: E */
    public Buffers.Type mo5161E() {
        return this.f63344h;
    }

    /* renamed from: c */
    public void m5746c(Buffers.Type type) {
        this.f63344h = type;
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: F */
    public Buffers.Type mo5160F() {
        return this.f63345i;
    }

    /* renamed from: d */
    public void m5745d(Buffers.Type type) {
        this.f63345i = type;
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: a */
    public void mo5152a(Buffers buffers) {
        this.f63346j = buffers;
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: b */
    public void mo5145b(Buffers buffers) {
        this.f63347k = buffers;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        Buffers.Type type = this.f63343g;
        int i = this.f63338b;
        Buffers.Type type2 = this.f63342f;
        this.f63346j = C20598i.m5408a(type, i, type2, this.f63337a, type2, mo5157I());
        Buffers.Type type3 = this.f63345i;
        int i2 = this.f63340d;
        Buffers.Type type4 = this.f63344h;
        this.f63347k = C20598i.m5408a(type3, i2, type4, this.f63339c, type4, mo5157I());
        super.doStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        this.f63346j = null;
        this.f63347k = null;
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: G */
    public Buffers mo5159G() {
        return this.f63346j;
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: H */
    public Buffers mo5158H() {
        return this.f63347k;
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: l */
    public void mo5120l(int i) {
        this.f63341e = i;
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: I */
    public int mo5157I() {
        return this.f63341e;
    }

    public String toString() {
        return this.f63346j + "/" + this.f63347k;
    }
}
