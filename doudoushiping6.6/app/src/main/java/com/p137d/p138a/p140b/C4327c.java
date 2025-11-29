package com.p137d.p138a.p140b;

import com.googlecode.mp4parser.AbstractC7231a;
import com.p137d.p138a.p140b.C4328d;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: com.d.a.b.c */
/* loaded from: classes2.dex */
public class C4327c extends AbstractC7231a {

    /* renamed from: a */
    public static final String f12657a = "hvcC";

    /* renamed from: b */
    private C4328d f12658b = new C4328d();

    public C4327c() {
        super(f12657a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return this.f12658b.m56160a();
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        this.f12658b.m56151b(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        this.f12658b.m56157a(byteBuffer);
    }

    /* renamed from: a */
    public C4328d m56178a() {
        return this.f12658b;
    }

    /* renamed from: a */
    public void m56177a(C4328d dVar) {
        this.f12658b = dVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C4327c cVar = (C4327c) obj;
        C4328d dVar = this.f12658b;
        return dVar == null ? cVar.f12658b == null : dVar.equals(cVar.f12658b);
    }

    public int hashCode() {
        C4328d dVar = this.f12658b;
        if (dVar != null) {
            return dVar.hashCode();
        }
        return 0;
    }

    /* renamed from: b */
    public int m56176b() {
        return this.f12658b.f12660a;
    }

    /* renamed from: c */
    public int m56175c() {
        return this.f12658b.f12661b;
    }

    /* renamed from: i */
    public boolean m56174i() {
        return this.f12658b.f12662c;
    }

    /* renamed from: j */
    public int m56173j() {
        return this.f12658b.f12663d;
    }

    /* renamed from: k */
    public long m56172k() {
        return this.f12658b.f12664e;
    }

    /* renamed from: l */
    public long m56171l() {
        return this.f12658b.f12665f;
    }

    /* renamed from: m */
    public int m56170m() {
        return this.f12658b.f12666g;
    }

    /* renamed from: n */
    public int m56169n() {
        return this.f12658b.f12668i;
    }

    /* renamed from: o */
    public int m56168o() {
        return this.f12658b.f12670k;
    }

    /* renamed from: p */
    public int m56167p() {
        return this.f12658b.f12672m;
    }

    /* renamed from: q */
    public int m56166q() {
        return this.f12658b.f12674o;
    }

    /* renamed from: r */
    public int m56165r() {
        return this.f12658b.f12676q;
    }

    /* renamed from: s */
    public int m56164s() {
        return this.f12658b.f12677r;
    }

    /* renamed from: t */
    public int m56163t() {
        return this.f12658b.f12679t;
    }

    /* renamed from: u */
    public int m56162u() {
        return this.f12658b.f12681v;
    }

    /* renamed from: z */
    public boolean m56161z() {
        return this.f12658b.f12680u;
    }

    /* renamed from: A */
    public int m56180A() {
        return this.f12658b.f12678s;
    }

    /* renamed from: B */
    public List<C4328d.C4329a> m56179B() {
        return this.f12658b.f12682w;
    }
}
