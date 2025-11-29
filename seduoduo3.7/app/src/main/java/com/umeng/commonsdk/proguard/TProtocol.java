package com.umeng.commonsdk.proguard;

import java.nio.ByteBuffer;

/* renamed from: com.umeng.commonsdk.proguard.ah */
/* loaded from: classes2.dex */
public abstract class TProtocol {

    /* renamed from: a */
    public TTransport f34542a;

    public TProtocol() {
    }

    /* renamed from: a */
    public abstract ByteBuffer mo6934a() throws TException;

    /* renamed from: a */
    public abstract void mo6933a(int i) throws TException;

    /* renamed from: a */
    public abstract void mo6932a(long j) throws TException;

    /* renamed from: a */
    public abstract void mo6931a(TField acVar) throws TException;

    /* renamed from: a */
    public abstract void mo6930a(TList adVar) throws TException;

    /* renamed from: a */
    public abstract void mo6929a(TMap aeVar) throws TException;

    /* renamed from: a */
    public abstract void mo6928a(TStruct amVar) throws TException;

    /* renamed from: a */
    public abstract void mo6927a(String str) throws TException;

    /* renamed from: a */
    public abstract void mo6926a(ByteBuffer byteBuffer) throws TException;

    /* renamed from: a */
    public abstract void mo6925a(short s) throws TException;

    /* renamed from: b */
    public void mo6924b() {
    }

    /* renamed from: c */
    public Class<? extends IScheme> mo6895c() {
        return StandardScheme.class;
    }

    /* renamed from: d */
    public abstract void mo6923d() throws TException;

    /* renamed from: e */
    public abstract void mo6922e() throws TException;

    /* renamed from: f */
    public abstract void mo6921f() throws TException;

    /* renamed from: g */
    public abstract void mo6920g() throws TException;

    /* renamed from: h */
    public abstract void mo6919h() throws TException;

    /* renamed from: i */
    public abstract TStruct mo6918i() throws TException;

    /* renamed from: j */
    public abstract void mo6917j() throws TException;

    /* renamed from: k */
    public abstract TField mo6916k() throws TException;

    /* renamed from: l */
    public abstract void mo6915l() throws TException;

    /* renamed from: m */
    public abstract TMap mo6914m() throws TException;

    /* renamed from: n */
    public abstract void mo6913n() throws TException;

    /* renamed from: o */
    public abstract TList mo6912o() throws TException;

    /* renamed from: p */
    public abstract void mo6911p() throws TException;

    /* renamed from: q */
    public abstract TSet mo6910q() throws TException;

    /* renamed from: r */
    public abstract void mo6909r() throws TException;

    /* renamed from: s */
    public abstract boolean mo6908s() throws TException;

    /* renamed from: t */
    public abstract byte mo6907t() throws TException;

    /* renamed from: u */
    public abstract short mo6906u() throws TException;

    /* renamed from: v */
    public abstract int mo6905v() throws TException;

    /* renamed from: w */
    public abstract long mo6904w() throws TException;

    /* renamed from: x */
    public abstract double mo6903x() throws TException;

    /* renamed from: y */
    public abstract String mo6902y() throws TException;

    public TProtocol(TTransport avVar) {
        this.f34542a = avVar;
    }
}
