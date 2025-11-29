package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.be */
/* loaded from: classes2.dex */
public class C3852be extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11317a = "titl";

    /* renamed from: b */
    private String f11318b;

    /* renamed from: c */
    private String f11319c;

    public C3852be() {
        super(f11317a);
    }

    /* renamed from: c */
    public String m57656c() {
        return this.f11318b;
    }

    /* renamed from: i */
    public String m57655i() {
        return this.f11319c;
    }

    /* renamed from: a */
    public void m57658a(String str) {
        this.f11318b = str;
    }

    /* renamed from: b */
    public void m57657b(String str) {
        this.f11319c = str;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return C3933l.m57246b(this.f11319c) + 7;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57263a(byteBuffer, this.f11318b);
        byteBuffer.put(C3933l.m57248a(this.f11319c));
        byteBuffer.put((byte) 0);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11318b = C3928g.m57270l(byteBuffer);
        this.f11319c = C3928g.m57275g(byteBuffer);
    }

    public String toString() {
        return "TitleBox[language=" + m57656c() + ";title=" + m57655i() + "]";
    }
}
