package com.p117c.p118a.p119a;

import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.bm */
/* loaded from: classes2.dex */
public class C3860bm extends AbstractC3803a {

    /* renamed from: a */
    public static final String f11341a = "vmhd";

    /* renamed from: b */
    private int f11342b = 0;

    /* renamed from: c */
    private int[] f11343c = {0, 0, 0};

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 12L;
    }

    public C3860bm() {
        super(f11341a);
        mo45088b(1);
    }

    /* renamed from: c */
    public int m57617c() {
        return this.f11342b;
    }

    /* renamed from: i */
    public int[] m57615i() {
        return this.f11343c;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11342b = C3928g.m57278d(byteBuffer);
        this.f11343c = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f11343c[i] = C3928g.m57278d(byteBuffer);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57261b(byteBuffer, this.f11342b);
        for (int i : this.f11343c) {
            C3930i.m57261b(byteBuffer, i);
        }
    }

    public String toString() {
        return "VideoMediaHeaderBox[graphicsmode=" + m57617c() + ";opcolor0=" + m57615i()[0] + ";opcolor1=" + m57615i()[1] + ";opcolor2=" + m57615i()[2] + "]";
    }

    /* renamed from: a */
    public void m57618a(int[] iArr) {
        this.f11343c = iArr;
    }

    /* renamed from: c */
    public void m57616c(int i) {
        this.f11342b = i;
    }
}
