package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.h */
/* loaded from: classes2.dex */
public class C3902h extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11519a = "cslg";

    /* renamed from: b */
    int f11520b;

    /* renamed from: c */
    int f11521c;

    /* renamed from: d */
    int f11522d;

    /* renamed from: e */
    int f11523e;

    /* renamed from: f */
    int f11524f;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 24L;
    }

    public C3902h() {
        super(f11519a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11520b = byteBuffer.getInt();
        this.f11521c = byteBuffer.getInt();
        this.f11522d = byteBuffer.getInt();
        this.f11523e = byteBuffer.getInt();
        this.f11524f = byteBuffer.getInt();
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        byteBuffer.putInt(this.f11520b);
        byteBuffer.putInt(this.f11521c);
        byteBuffer.putInt(this.f11522d);
        byteBuffer.putInt(this.f11523e);
        byteBuffer.putInt(this.f11524f);
    }

    /* renamed from: a */
    public int m57357a() {
        return this.f11520b;
    }

    /* renamed from: a */
    public void m57356a(int i) {
        this.f11520b = i;
    }

    /* renamed from: b */
    public int m57355b() {
        return this.f11521c;
    }

    /* renamed from: c_ */
    public void m57352c_(int i) {
        this.f11521c = i;
    }

    /* renamed from: c */
    public int m57354c() {
        return this.f11522d;
    }

    /* renamed from: c */
    public void m57353c(int i) {
        this.f11522d = i;
    }

    /* renamed from: i */
    public int m57349i() {
        return this.f11523e;
    }

    /* renamed from: d */
    public void m57351d(int i) {
        this.f11523e = i;
    }

    /* renamed from: j */
    public int m57348j() {
        return this.f11524f;
    }

    /* renamed from: e */
    public void m57350e(int i) {
        this.f11524f = i;
    }
}
