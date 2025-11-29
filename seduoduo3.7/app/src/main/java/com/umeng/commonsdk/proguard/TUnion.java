package com.umeng.commonsdk.proguard;

import com.umeng.commonsdk.proguard.TFieldIdEnum;
import com.umeng.commonsdk.proguard.TUnion;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.proguard.s */
/* loaded from: classes2.dex */
public abstract class TUnion<T extends TUnion<?, ?>, F extends TFieldIdEnum> implements TBase<T, F> {

    /* renamed from: a */
    public static final Map<Class<? extends IScheme>, SchemeFactory> f34609a = new HashMap();

    /* renamed from: c */
    public F f34611c = null;

    /* renamed from: b */
    public Object f34610b = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TUnion.java */
    /* renamed from: com.umeng.commonsdk.proguard.s$a */
    /* loaded from: classes2.dex */
    public static class C5039a extends StandardScheme<TUnion> {
        public C5039a() {
        }

        /* renamed from: a */
        public void mo6347b(TProtocol ahVar, TUnion sVar) throws TException {
            sVar.f34611c = null;
            sVar.f34610b = null;
            ahVar.mo6918i();
            TField k = ahVar.mo6916k();
            sVar.f34610b = sVar.m6812a(ahVar, k);
            if (sVar.f34610b != null) {
                sVar.f34611c = (F) sVar.m6809a(k.f34533c);
            }
            ahVar.mo6915l();
            ahVar.mo6916k();
            ahVar.mo6917j();
        }

        /* renamed from: b */
        public void mo6349a(TProtocol ahVar, TUnion sVar) throws TException {
            if (sVar.m6813a() == null || sVar.m6808b() == null) {
                throw new TProtocolException("Cannot write a TUnion with no set value!");
            }
            ahVar.mo6928a(sVar.m6807c());
            ahVar.mo6931a(sVar.m6810a((TUnion) sVar.f34611c));
            sVar.m6806c(ahVar);
            ahVar.mo6922e();
            ahVar.mo6921f();
            ahVar.mo6923d();
        }
    }

    /* compiled from: TUnion.java */
    /* renamed from: com.umeng.commonsdk.proguard.s$b */
    /* loaded from: classes2.dex */
    private static class C5040b implements SchemeFactory {
        public C5040b() {
        }

        /* renamed from: a */
        public C5039a mo6344b() {
            return new C5039a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TUnion.java */
    /* renamed from: com.umeng.commonsdk.proguard.s$c */
    /* loaded from: classes2.dex */
    public static class C5041c extends TupleScheme<TUnion> {
        public C5041c() {
        }

        /* renamed from: a */
        public void mo6347b(TProtocol ahVar, TUnion sVar) throws TException {
            sVar.f34611c = null;
            sVar.f34610b = null;
            short u = ahVar.mo6906u();
            sVar.f34610b = sVar.m6811a(ahVar, u);
            if (sVar.f34610b != null) {
                sVar.f34611c = (F) sVar.m6809a(u);
            }
        }

        /* renamed from: b */
        public void mo6349a(TProtocol ahVar, TUnion sVar) throws TException {
            if (sVar.m6813a() == null || sVar.m6808b() == null) {
                throw new TProtocolException("Cannot write a TUnion with no set value!");
            }
            ahVar.mo6925a(sVar.f34611c.mo6343a());
            sVar.m6805d(ahVar);
        }
    }

    /* compiled from: TUnion.java */
    /* renamed from: com.umeng.commonsdk.proguard.s$d */
    /* loaded from: classes2.dex */
    private static class C5042d implements SchemeFactory {
        public C5042d() {
        }

        /* renamed from: a */
        public C5041c mo6344b() {
            return new C5041c();
        }
    }

    static {
        f34609a.put(StandardScheme.class, new C5040b());
        f34609a.put(TupleScheme.class, new C5042d());
    }

    /* renamed from: a */
    public abstract TField m6810a(F f);

    /* renamed from: a */
    public F m6813a() {
        return this.f34611c;
    }

    /* renamed from: a */
    public abstract F m6809a(short s);

    /* renamed from: a */
    public abstract Object m6812a(TProtocol ahVar, TField acVar) throws TException;

    /* renamed from: a */
    public abstract Object m6811a(TProtocol ahVar, short s) throws TException;

    /* renamed from: b */
    public Object m6808b() {
        return this.f34610b;
    }

    /* renamed from: c */
    public abstract TStruct m6807c();

    /* renamed from: c */
    public abstract void m6806c(TProtocol ahVar) throws TException;

    /* renamed from: d */
    public abstract void m6805d(TProtocol ahVar) throws TException;

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(TUnion.class.getSimpleName());
        sb.append(" ");
        if (m6813a() != null) {
            Object b = m6808b();
            sb.append(m6810a((TUnion<T, F>) m6813a()).f34531a);
            sb.append(":");
            if (b instanceof ByteBuffer) {
                TBaseHelper.m6820a((ByteBuffer) b, sb);
            } else {
                sb.append(b.toString());
            }
        }
        sb.append(">");
        return sb.toString();
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    /* renamed from: a */
    public void mo6367a(TProtocol ahVar) throws TException {
        f34609a.get(ahVar.mo6895c()).mo6344b().mo6347b(ahVar, this);
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    /* renamed from: b */
    public void mo6365b(TProtocol ahVar) throws TException {
        f34609a.get(ahVar.mo6895c()).mo6344b().mo6349a(ahVar, this);
    }
}
