package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.ac */
/* loaded from: classes2.dex */
public class C3815ac extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11212a = "kywd";

    /* renamed from: b */
    private String f11213b;

    /* renamed from: c */
    private String[] f11214c;

    public C3815ac() {
        super(f11212a);
    }

    /* renamed from: c */
    public String m57818c() {
        return this.f11213b;
    }

    /* renamed from: i */
    public String[] m57817i() {
        return this.f11214c;
    }

    /* renamed from: a */
    public void m57820a(String str) {
        this.f11213b = str;
    }

    /* renamed from: a */
    public void m57819a(String[] strArr) {
        this.f11214c = strArr;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        long j = 7;
        for (String str : this.f11214c) {
            j += C3933l.m57246b(str) + 1 + 1;
        }
        return j;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11213b = C3928g.m57270l(byteBuffer);
        int f = C3928g.m57276f(byteBuffer);
        this.f11214c = new String[f];
        for (int i = 0; i < f; i++) {
            C3928g.m57276f(byteBuffer);
            this.f11214c[i] = C3928g.m57275g(byteBuffer);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        String[] strArr;
        m45237g(byteBuffer);
        C3930i.m57263a(byteBuffer, this.f11213b);
        C3930i.m57254d(byteBuffer, this.f11214c.length);
        for (String str : this.f11214c) {
            C3930i.m57254d(byteBuffer, C3933l.m57246b(str) + 1);
            byteBuffer.put(C3933l.m57248a(str));
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("KeywordsBox[language=");
        stringBuffer.append(m57818c());
        for (int i = 0; i < this.f11214c.length; i++) {
            stringBuffer.append(";keyword");
            stringBuffer.append(i);
            stringBuffer.append("=");
            stringBuffer.append(this.f11214c[i]);
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
