package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.am */
/* loaded from: classes2.dex */
public class C3825am extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11251a = "perf";

    /* renamed from: b */
    private String f11252b;

    /* renamed from: c */
    private String f11253c;

    public C3825am() {
        super(f11251a);
    }

    /* renamed from: c */
    public String m57754c() {
        return this.f11252b;
    }

    /* renamed from: i */
    public String m57753i() {
        return this.f11253c;
    }

    /* renamed from: a */
    public void m57756a(String str) {
        this.f11252b = str;
    }

    /* renamed from: b */
    public void m57755b(String str) {
        this.f11253c = str;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return C3933l.m57246b(this.f11253c) + 6 + 1;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57263a(byteBuffer, this.f11252b);
        byteBuffer.put(C3933l.m57248a(this.f11253c));
        byteBuffer.put((byte) 0);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11252b = C3928g.m57270l(byteBuffer);
        this.f11253c = C3928g.m57275g(byteBuffer);
    }

    public String toString() {
        return "PerformerBox[language=" + m57754c() + ";performer=" + m57753i() + "]";
    }
}
