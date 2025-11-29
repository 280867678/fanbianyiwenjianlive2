package com.p117c.p118a.p119a.p120a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.a.b */
/* loaded from: classes2.dex */
public class C3805b extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11173a = "rdrf";

    /* renamed from: b */
    private int f11174b;

    /* renamed from: c */
    private String f11175c;

    /* renamed from: d */
    private String f11176d;

    public C3805b() {
        super(f11173a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return this.f11174b + 12;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11175c = C3928g.m57269m(byteBuffer);
        this.f11174b = C7466c.m45137a(C3928g.m57280b(byteBuffer));
        this.f11176d = C3928g.m57281a(byteBuffer, this.f11174b);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        byteBuffer.put(C3927f.m57287a(this.f11175c));
        C3930i.m57260b(byteBuffer, this.f11174b);
        byteBuffer.put(C3933l.m57248a(this.f11176d));
    }

    /* renamed from: c */
    public long m57865c() {
        return this.f11174b;
    }

    /* renamed from: i */
    public String m57864i() {
        return this.f11175c;
    }

    /* renamed from: j */
    public String m57863j() {
        return this.f11176d;
    }
}
