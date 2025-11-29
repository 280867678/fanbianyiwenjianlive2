package com.googlecode.mp4parser.p235b.p237b;

import com.googlecode.mp4parser.AbstractC7231a;
import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.b.ar */
/* loaded from: classes4.dex */
public class C7337ar extends AbstractC7231a {

    /* renamed from: a */
    public static final String f24415a = "text";

    /* renamed from: c */
    int f24417c;

    /* renamed from: d */
    int f24418d;

    /* renamed from: e */
    int f24419e;

    /* renamed from: o */
    int f24421o;

    /* renamed from: p */
    int f24422p;

    /* renamed from: q */
    int f24423q;

    /* renamed from: b */
    int f24416b = 65536;

    /* renamed from: f */
    int f24420f = 65536;

    /* renamed from: r */
    int f24424r = 1073741824;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 36L;
    }

    public C7337ar() {
        super("text");
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        byteBuffer.putInt(this.f24416b);
        byteBuffer.putInt(this.f24417c);
        byteBuffer.putInt(this.f24418d);
        byteBuffer.putInt(this.f24419e);
        byteBuffer.putInt(this.f24420f);
        byteBuffer.putInt(this.f24421o);
        byteBuffer.putInt(this.f24422p);
        byteBuffer.putInt(this.f24423q);
        byteBuffer.putInt(this.f24424r);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        this.f24416b = byteBuffer.getInt();
        this.f24417c = byteBuffer.getInt();
        this.f24418d = byteBuffer.getInt();
        this.f24419e = byteBuffer.getInt();
        this.f24420f = byteBuffer.getInt();
        this.f24421o = byteBuffer.getInt();
        this.f24422p = byteBuffer.getInt();
        this.f24423q = byteBuffer.getInt();
        this.f24424r = byteBuffer.getInt();
    }

    /* renamed from: a */
    public int m45679a() {
        return this.f24416b;
    }

    /* renamed from: a */
    public void m45678a(int i) {
        this.f24416b = i;
    }

    /* renamed from: b */
    public int m45677b() {
        return this.f24417c;
    }

    /* renamed from: b */
    public void m45676b(int i) {
        this.f24417c = i;
    }

    /* renamed from: c */
    public int m45675c() {
        return this.f24418d;
    }

    /* renamed from: c */
    public void m45674c(int i) {
        this.f24418d = i;
    }

    /* renamed from: i */
    public int m45668i() {
        return this.f24419e;
    }

    /* renamed from: d */
    public void m45673d(int i) {
        this.f24419e = i;
    }

    /* renamed from: j */
    public int m45666j() {
        return this.f24420f;
    }

    /* renamed from: e */
    public void m45672e(int i) {
        this.f24420f = i;
    }

    /* renamed from: k */
    public int m45665k() {
        return this.f24421o;
    }

    /* renamed from: f */
    public void m45671f(int i) {
        this.f24421o = i;
    }

    /* renamed from: l */
    public int m45664l() {
        return this.f24422p;
    }

    /* renamed from: g */
    public void m45670g(int i) {
        this.f24422p = i;
    }

    /* renamed from: m */
    public int m45663m() {
        return this.f24423q;
    }

    /* renamed from: h */
    public void m45669h(int i) {
        this.f24423q = i;
    }

    /* renamed from: n */
    public int m45662n() {
        return this.f24424r;
    }

    /* renamed from: i */
    public void m45667i(int i) {
        this.f24424r = i;
    }
}
