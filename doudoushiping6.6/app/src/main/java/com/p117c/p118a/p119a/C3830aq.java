package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.aq */
/* loaded from: classes2.dex */
public class C3830aq extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11264a = "yrrc";

    /* renamed from: b */
    int f11265b;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 6L;
    }

    public C3830aq() {
        super(f11264a);
    }

    /* renamed from: c */
    public int m57738c() {
        return this.f11265b;
    }

    /* renamed from: c */
    public void m57737c(int i) {
        this.f11265b = i;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11265b = C3928g.m57278d(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57261b(byteBuffer, this.f11265b);
    }
}
