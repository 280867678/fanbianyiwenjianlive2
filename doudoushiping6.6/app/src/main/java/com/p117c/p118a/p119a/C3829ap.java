package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.ap */
/* loaded from: classes2.dex */
public class C3829ap extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11259a = "rtng";

    /* renamed from: b */
    private String f11260b;

    /* renamed from: c */
    private String f11261c;

    /* renamed from: d */
    private String f11262d;

    /* renamed from: e */
    private String f11263e;

    public C3829ap() {
        super(f11259a);
    }

    /* renamed from: a */
    public void m57746a(String str) {
        this.f11260b = str;
    }

    /* renamed from: b */
    public void m57745b(String str) {
        this.f11261c = str;
    }

    /* renamed from: c */
    public void m57743c(String str) {
        this.f11262d = str;
    }

    /* renamed from: d */
    public void m57742d(String str) {
        this.f11263e = str;
    }

    /* renamed from: c */
    public String m57744c() {
        return this.f11262d;
    }

    /* renamed from: i */
    public String m57741i() {
        return this.f11260b;
    }

    /* renamed from: j */
    public String m57740j() {
        return this.f11261c;
    }

    /* renamed from: k */
    public String m57739k() {
        return this.f11263e;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return C3933l.m57246b(this.f11263e) + 15;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11260b = C3928g.m57269m(byteBuffer);
        this.f11261c = C3928g.m57269m(byteBuffer);
        this.f11262d = C3928g.m57270l(byteBuffer);
        this.f11263e = C3928g.m57275g(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        byteBuffer.put(C3927f.m57287a(this.f11260b));
        byteBuffer.put(C3927f.m57287a(this.f11261c));
        C3930i.m57263a(byteBuffer, this.f11262d);
        byteBuffer.put(C3933l.m57248a(this.f11263e));
        byteBuffer.put((byte) 0);
    }

    public String toString() {
        return "RatingBox[language=" + m57744c() + "ratingEntity=" + m57741i() + ";ratingCriteria=" + m57740j() + ";language=" + m57744c() + ";ratingInfo=" + m57739k() + "]";
    }
}
