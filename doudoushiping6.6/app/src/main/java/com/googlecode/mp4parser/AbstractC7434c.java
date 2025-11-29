package com.googlecode.mp4parser;

import com.googlecode.mp4parser.p228a.AbstractC7232a;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.p119a.AbstractC3918v;
import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.c */
/* loaded from: classes4.dex */
public abstract class AbstractC7434c extends AbstractC7231a implements AbstractC3918v {

    /* renamed from: a */
    private int f24770a;

    /* renamed from: b */
    private int f24771b;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC7434c(String str) {
        super(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC7434c(String str, byte[] bArr) {
        super(str, bArr);
    }

    @Override // com.p117c.p118a.p119a.AbstractC3918v
    @AbstractC7232a
    /* renamed from: n_ */
    public int mo45085n_() {
        if (!this.f23862h) {
            m45972v();
        }
        return this.f24770a;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3918v
    /* renamed from: b_ */
    public void mo45086b_(int i) {
        this.f24770a = i;
    }

    @AbstractC7232a
    /* renamed from: o_ */
    public int mo45084o_() {
        if (!this.f23862h) {
            m45972v();
        }
        return this.f24771b;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3918v
    /* renamed from: b */
    public void mo45088b(int i) {
        this.f24771b = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public final long m45238f(ByteBuffer byteBuffer) {
        this.f24770a = C3928g.m57276f(byteBuffer);
        this.f24771b = C3928g.m57279c(byteBuffer);
        return 4L;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public final void m45237g(ByteBuffer byteBuffer) {
        C3930i.m57254d(byteBuffer, this.f24770a);
        C3930i.m57265a(byteBuffer, this.f24771b);
    }
}
