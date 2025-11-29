package com.p117c.p118a.p119a;

import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.y */
/* loaded from: classes2.dex */
public class C3921y extends AbstractC3803a {

    /* renamed from: a */
    public static final String f11575a = "hmhd";

    /* renamed from: b */
    private int f11576b;

    /* renamed from: c */
    private int f11577c;

    /* renamed from: d */
    private long f11578d;

    /* renamed from: e */
    private long f11579e;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 20L;
    }

    public C3921y() {
        super(f11575a);
    }

    /* renamed from: c */
    public int m57301c() {
        return this.f11576b;
    }

    /* renamed from: i */
    public int m57300i() {
        return this.f11577c;
    }

    /* renamed from: j */
    public long m57299j() {
        return this.f11578d;
    }

    /* renamed from: k */
    public long m57298k() {
        return this.f11579e;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11576b = C3928g.m57278d(byteBuffer);
        this.f11577c = C3928g.m57278d(byteBuffer);
        this.f11578d = C3928g.m57280b(byteBuffer);
        this.f11579e = C3928g.m57280b(byteBuffer);
        C3928g.m57280b(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57261b(byteBuffer, this.f11576b);
        C3930i.m57261b(byteBuffer, this.f11577c);
        C3930i.m57260b(byteBuffer, this.f11578d);
        C3930i.m57260b(byteBuffer, this.f11579e);
        C3930i.m57260b(byteBuffer, 0L);
    }

    public String toString() {
        return "HintMediaHeaderBox{maxPduSize=" + this.f11576b + ", avgPduSize=" + this.f11577c + ", maxBitrate=" + this.f11578d + ", avgBitrate=" + this.f11579e + '}';
    }
}
