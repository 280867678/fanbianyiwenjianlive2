package com.umeng.commonsdk.proguard;

import java.nio.ByteBuffer;

/* renamed from: com.umeng.commonsdk.proguard.ah */
/* loaded from: classes.dex */
public abstract class TProtocol {

    /* renamed from: g */
    public TTransport f4260g;

    private TProtocol() {
    }

    /* renamed from: A */
    public abstract ByteBuffer mo10750A();

    /* renamed from: B */
    public void mo10749B() {
    }

    /* renamed from: C */
    public TTransport m10748C() {
        return this.f4260g;
    }

    /* renamed from: D */
    public Class<? extends IScheme> mo10702D() {
        return StandardScheme.class;
    }

    /* renamed from: a */
    public abstract void mo10747a();

    /* renamed from: a */
    public abstract void mo10746a(byte b);

    /* renamed from: a */
    public abstract void mo10745a(double d);

    /* renamed from: a */
    public abstract void mo10744a(int i);

    /* renamed from: a */
    public abstract void mo10743a(long j);

    /* renamed from: a */
    public abstract void mo10742a(TField acVar);

    /* renamed from: a */
    public abstract void mo10741a(TList adVar);

    /* renamed from: a */
    public abstract void mo10740a(TMap aeVar);

    /* renamed from: a */
    public abstract void mo10739a(TMessage afVar);

    /* renamed from: a */
    public abstract void mo10738a(TSet alVar);

    /* renamed from: a */
    public abstract void mo10737a(TStruct amVar);

    /* renamed from: a */
    public abstract void mo10736a(String str);

    /* renamed from: a */
    public abstract void mo10735a(ByteBuffer byteBuffer);

    /* renamed from: a */
    public abstract void mo10734a(short s);

    /* renamed from: a */
    public abstract void mo10733a(boolean z);

    /* renamed from: b */
    public abstract void mo10732b();

    /* renamed from: c */
    public abstract void mo10731c();

    /* renamed from: d */
    public abstract void mo10730d();

    /* renamed from: e */
    public abstract void mo10729e();

    /* renamed from: f */
    public abstract void mo10728f();

    /* renamed from: g */
    public abstract void mo10727g();

    /* renamed from: h */
    public abstract TMessage mo10726h();

    /* renamed from: i */
    public abstract void mo10725i();

    /* renamed from: j */
    public abstract TStruct mo10724j();

    /* renamed from: k */
    public abstract void mo10723k();

    /* renamed from: l */
    public abstract TField mo10722l();

    /* renamed from: m */
    public abstract void mo10721m();

    /* renamed from: n */
    public abstract TMap mo10720n();

    /* renamed from: o */
    public abstract void mo10719o();

    /* renamed from: p */
    public abstract TList mo10718p();

    /* renamed from: q */
    public abstract void mo10717q();

    /* renamed from: r */
    public abstract TSet mo10716r();

    /* renamed from: s */
    public abstract void mo10715s();

    /* renamed from: t */
    public abstract boolean mo10714t();

    /* renamed from: u */
    public abstract byte mo10713u();

    /* renamed from: v */
    public abstract short mo10712v();

    /* renamed from: w */
    public abstract int mo10711w();

    /* renamed from: x */
    public abstract long mo10710x();

    /* renamed from: y */
    public abstract double mo10709y();

    /* renamed from: z */
    public abstract String mo10708z();

    public TProtocol(TTransport avVar) {
        this.f4260g = avVar;
    }
}
