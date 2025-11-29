package com.p117c.p118a.p119a.p124e;

import com.googlecode.mp4parser.AbstractC7231a;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.e.b */
/* loaded from: classes2.dex */
public class C3884b extends AbstractC7231a {

    /* renamed from: a */
    public static final String f11419a = "damr";

    /* renamed from: b */
    private String f11420b;

    /* renamed from: c */
    private int f11421c;

    /* renamed from: d */
    private int f11422d;

    /* renamed from: e */
    private int f11423e;

    /* renamed from: f */
    private int f11424f;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 9L;
    }

    public C3884b() {
        super(f11419a);
    }

    /* renamed from: a */
    public String m57471a() {
        return this.f11420b;
    }

    /* renamed from: b */
    public int m57470b() {
        return this.f11421c;
    }

    /* renamed from: c */
    public int m57469c() {
        return this.f11422d;
    }

    /* renamed from: i */
    public int m57468i() {
        return this.f11423e;
    }

    /* renamed from: j */
    public int m57467j() {
        return this.f11424f;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        this.f11420b = C3927f.m57285a(bArr);
        this.f11421c = C3928g.m57276f(byteBuffer);
        this.f11422d = C3928g.m57278d(byteBuffer);
        this.f11423e = C3928g.m57276f(byteBuffer);
        this.f11424f = C3928g.m57276f(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    public void mo45216b(ByteBuffer byteBuffer) {
        byteBuffer.put(C3927f.m57287a(this.f11420b));
        C3930i.m57254d(byteBuffer, this.f11421c);
        C3930i.m57261b(byteBuffer, this.f11422d);
        C3930i.m57254d(byteBuffer, this.f11423e);
        C3930i.m57254d(byteBuffer, this.f11424f);
    }

    public String toString() {
        return "AmrSpecificBox[vendor=" + m57471a() + ";decoderVersion=" + m57470b() + ";modeSet=" + m57469c() + ";modeChangePeriod=" + m57468i() + ";framesPerSample=" + m57467j() + "]";
    }
}
