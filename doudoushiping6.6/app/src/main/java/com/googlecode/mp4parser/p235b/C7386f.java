package com.googlecode.mp4parser.p235b;

import com.googlecode.mp4parser.AbstractC7231a;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7396c;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7397d;
import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.f */
/* loaded from: classes4.dex */
public class C7386f extends AbstractC7231a {

    /* renamed from: a */
    public static final String f24554a = "dmlp";

    /* renamed from: b */
    int f24555b;

    /* renamed from: c */
    int f24556c;

    /* renamed from: d */
    int f24557d;

    /* renamed from: e */
    int f24558e;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 10L;
    }

    public C7386f() {
        super(f24554a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        C7396c cVar = new C7396c(byteBuffer);
        this.f24555b = cVar.m45403a(32);
        this.f24556c = cVar.m45403a(15);
        this.f24557d = cVar.m45403a(1);
        this.f24558e = cVar.m45403a(32);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        C7397d dVar = new C7397d(byteBuffer);
        dVar.m45399a(this.f24555b, 32);
        dVar.m45399a(this.f24556c, 15);
        dVar.m45399a(this.f24557d, 1);
        dVar.m45399a(this.f24558e, 32);
    }

    /* renamed from: a */
    public int m45482a() {
        return this.f24555b;
    }

    /* renamed from: a */
    public void m45481a(int i) {
        this.f24555b = i;
    }

    /* renamed from: b */
    public int m45480b() {
        return this.f24556c;
    }

    /* renamed from: b */
    public void m45479b(int i) {
        this.f24556c = i;
    }

    /* renamed from: c */
    public int m45478c() {
        return this.f24557d;
    }

    /* renamed from: c */
    public void m45477c(int i) {
        this.f24557d = i;
    }

    /* renamed from: i */
    public int m45475i() {
        return this.f24558e;
    }

    /* renamed from: d */
    public void m45476d(int i) {
        this.f24558e = i;
    }
}
