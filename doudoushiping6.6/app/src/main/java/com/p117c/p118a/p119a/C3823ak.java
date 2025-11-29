package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.C19592n;

/* renamed from: com.c.a.a.ak */
/* loaded from: classes2.dex */
public final class C3823ak extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11243a = "odaf";

    /* renamed from: b */
    private boolean f11244b;

    /* renamed from: c */
    private byte f11245c;

    /* renamed from: d */
    private int f11246d;

    /* renamed from: e */
    private int f11247e;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 7L;
    }

    public C3823ak() {
        super(f11243a);
    }

    /* renamed from: c */
    public boolean m57763c() {
        return this.f11244b;
    }

    /* renamed from: i */
    public int m57760i() {
        return this.f11246d;
    }

    /* renamed from: j */
    public int m57759j() {
        return this.f11247e;
    }

    /* renamed from: c */
    public void m57762c(int i) {
        this.f11247e = i;
    }

    /* renamed from: d */
    public void m57761d(int i) {
        this.f11246d = i;
    }

    /* renamed from: a */
    public void m57764a(byte b) {
        this.f11245c = b;
        this.f11244b = (b & C19592n.f60139a) == 128;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11245c = (byte) C3928g.m57276f(byteBuffer);
        this.f11244b = (this.f11245c & C19592n.f60139a) == 128;
        this.f11246d = C3928g.m57276f(byteBuffer);
        this.f11247e = C3928g.m57276f(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57254d(byteBuffer, (int) this.f11245c);
        C3930i.m57254d(byteBuffer, this.f11246d);
        C3930i.m57254d(byteBuffer, this.f11247e);
    }
}
