package com.googlecode.mp4parser.p235b.p238c;

import com.googlecode.mp4parser.AbstractC7231a;
import com.p137d.p138a.p140b.C4325a;
import com.p137d.p138a.p140b.C4326b;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: com.googlecode.mp4parser.b.c.a */
/* loaded from: classes4.dex */
public class C7372a extends AbstractC7231a {

    /* renamed from: a */
    public static final String f24486a = "avcn";

    /* renamed from: b */
    C4326b f24487b;

    public C7372a() {
        super(f24486a);
    }

    public C7372a(C4325a aVar) {
        super(f24486a);
        this.f24487b = aVar.m56188t();
    }

    /* renamed from: a */
    public C4326b m45562a() {
        return this.f24487b;
    }

    /* renamed from: b */
    public int m45561b() {
        return this.f24487b.f12644e;
    }

    /* renamed from: c */
    public String[] m45560c() {
        return this.f24487b.m56184c();
    }

    /* renamed from: i */
    public String[] m45559i() {
        return this.f24487b.m56185b();
    }

    /* renamed from: j */
    public List<String> m45558j() {
        return this.f24487b.m56183d();
    }

    /* renamed from: k */
    public List<String> m45557k() {
        return this.f24487b.m56182e();
    }

    /* renamed from: l */
    public List<String> m45556l() {
        return this.f24487b.m56181f();
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return this.f24487b.m56187a();
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        this.f24487b = new C4326b(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        this.f24487b.m56186a(byteBuffer);
    }

    public String toString() {
        return "AvcNalUnitStorageBox{SPS=" + this.f24487b.m56183d() + ",PPS=" + this.f24487b.m56181f() + ",lengthSize=" + (this.f24487b.f12644e + 1) + '}';
    }
}
