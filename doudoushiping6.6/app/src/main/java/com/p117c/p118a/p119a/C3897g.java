package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.g */
/* loaded from: classes2.dex */
public class C3897g extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11504a = "clsf";

    /* renamed from: b */
    private String f11505b;

    /* renamed from: c */
    private int f11506c;

    /* renamed from: d */
    private String f11507d;

    /* renamed from: e */
    private String f11508e;

    public C3897g() {
        super(f11504a);
    }

    /* renamed from: a */
    public String m57375a() {
        return this.f11507d;
    }

    /* renamed from: b */
    public String m57372b() {
        return this.f11505b;
    }

    /* renamed from: c */
    public int m57370c() {
        return this.f11506c;
    }

    /* renamed from: i */
    public String m57368i() {
        return this.f11508e;
    }

    /* renamed from: a */
    public void m57373a(String str) {
        this.f11505b = str;
    }

    /* renamed from: a */
    public void m57374a(int i) {
        this.f11506c = i;
    }

    /* renamed from: b */
    public void m57371b(String str) {
        this.f11507d = str;
    }

    /* renamed from: c */
    public void m57369c(String str) {
        this.f11508e = str;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return C3933l.m57246b(this.f11508e) + 8 + 1;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        this.f11505b = C3927f.m57285a(bArr);
        this.f11506c = C3928g.m57278d(byteBuffer);
        this.f11507d = C3928g.m57270l(byteBuffer);
        this.f11508e = C3928g.m57275g(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        byteBuffer.put(C3927f.m57287a(this.f11505b));
        C3930i.m57261b(byteBuffer, this.f11506c);
        C3930i.m57263a(byteBuffer, this.f11507d);
        byteBuffer.put(C3933l.m57248a(this.f11508e));
        byteBuffer.put((byte) 0);
    }

    public String toString() {
        return "ClassificationBox[language=" + m57375a() + "classificationEntity=" + m57372b() + ";classificationTableIndex=" + m57370c() + ";language=" + m57375a() + ";classificationInfo=" + m57368i() + "]";
    }
}
