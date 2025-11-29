package com.umeng.commonsdk.proguard;

import com.umeng.commonsdk.proguard.TFieldIdEnum;
import com.umeng.commonsdk.proguard.TUnion;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.proguard.s */
/* loaded from: classes.dex */
public abstract class TUnion<T extends TUnion<?, ?>, F extends TFieldIdEnum> implements TBase<T, F> {

    /* renamed from: c */
    private static final Map<Class<? extends IScheme>, SchemeFactory> f4458c;

    /* renamed from: a */
    public Object f4459a;

    /* renamed from: b */
    public F f4460b;

    /* compiled from: TUnion.java */
    /* renamed from: com.umeng.commonsdk.proguard.s$a */
    /* loaded from: classes.dex */
    public static class C0704a extends StandardScheme<TUnion> {
        private C0704a() {
        }

        /* renamed from: a */
        public void mo10018b(TProtocol ahVar, TUnion sVar) {
            sVar.f4460b = null;
            sVar.f4459a = null;
            ahVar.mo10724j();
            TField l = ahVar.mo10722l();
            Object a = sVar.m10525a(ahVar, l);
            sVar.f4459a = a;
            if (a != null) {
                sVar.f4460b = (F) sVar.m10517a(l.f4247c);
            }
            ahVar.mo10721m();
            ahVar.mo10722l();
            ahVar.mo10723k();
        }

        /* renamed from: b */
        public void mo10020a(TProtocol ahVar, TUnion sVar) {
            if (sVar.m10529a() == null || sVar.m10516b() == null) {
                throw new TProtocolException("Cannot write a TUnion with no set value!");
            }
            ahVar.mo10737a(sVar.m10509d());
            ahVar.mo10742a(sVar.m10510c(sVar.f4460b));
            sVar.m10526a(ahVar);
            ahVar.mo10731c();
            ahVar.mo10730d();
            ahVar.mo10732b();
        }
    }

    /* compiled from: TUnion.java */
    /* renamed from: com.umeng.commonsdk.proguard.s$b */
    /* loaded from: classes.dex */
    public static class C0705b implements SchemeFactory {
        private C0705b() {
        }

        /* renamed from: a */
        public C0704a mo10015b() {
            return new C0704a();
        }
    }

    /* compiled from: TUnion.java */
    /* renamed from: com.umeng.commonsdk.proguard.s$c */
    /* loaded from: classes.dex */
    public static class C0706c extends TupleScheme<TUnion> {
        private C0706c() {
        }

        /* renamed from: a */
        public void mo10018b(TProtocol ahVar, TUnion sVar) {
            sVar.f4460b = null;
            sVar.f4459a = null;
            short v = ahVar.mo10712v();
            Object a = sVar.m10524a(ahVar, v);
            sVar.f4459a = a;
            if (a != null) {
                sVar.f4460b = (F) sVar.m10517a(v);
            }
        }

        /* renamed from: b */
        public void mo10020a(TProtocol ahVar, TUnion sVar) {
            if (sVar.m10529a() == null || sVar.m10516b() == null) {
                throw new TProtocolException("Cannot write a TUnion with no set value!");
            }
            ahVar.mo10734a(sVar.f4460b.mo10014a());
            sVar.m10514b(ahVar);
        }
    }

    /* compiled from: TUnion.java */
    /* renamed from: com.umeng.commonsdk.proguard.s$d */
    /* loaded from: classes.dex */
    public static class C0707d implements SchemeFactory {
        private C0707d() {
        }

        /* renamed from: a */
        public C0706c mo10015b() {
            return new C0706c();
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f4458c = hashMap;
        hashMap.put(StandardScheme.class, new C0705b());
        hashMap.put(TupleScheme.class, new C0707d());
    }

    public TUnion() {
        this.f4460b = null;
        this.f4459a = null;
    }

    /* renamed from: a */
    private static Object m10521a(Object obj) {
        if (obj instanceof TBase) {
            return ((TBase) obj).deepCopy();
        }
        if (obj instanceof ByteBuffer) {
            return TBaseHelper.m10551d((ByteBuffer) obj);
        }
        if (obj instanceof List) {
            return m10520a((List) obj);
        }
        if (obj instanceof Set) {
            return m10518a((Set) obj);
        }
        return obj instanceof Map ? m10519a((Map<Object, Object>) obj) : obj;
    }

    /* renamed from: a */
    public abstract F m10517a(short s);

    /* renamed from: a */
    public abstract Object m10525a(TProtocol ahVar, TField acVar);

    /* renamed from: a */
    public abstract Object m10524a(TProtocol ahVar, short s);

    /* renamed from: a */
    public abstract void m10526a(TProtocol ahVar);

    /* renamed from: b */
    public Object m10516b() {
        return this.f4459a;
    }

    /* renamed from: b */
    public abstract void m10514b(TProtocol ahVar);

    /* renamed from: b */
    public abstract void m10512b(F f, Object obj);

    /* renamed from: c */
    public abstract TField m10510c(F f);

    /* renamed from: c */
    public boolean m10511c() {
        return this.f4460b != null;
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public final void clear() {
        this.f4460b = null;
        this.f4459a = null;
    }

    /* renamed from: d */
    public abstract TStruct m10509d();

    @Override // com.umeng.commonsdk.proguard.TBase
    public void read(TProtocol ahVar) {
        f4458c.get(ahVar.mo10702D()).mo10015b().mo10018b(ahVar, this);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("<");
        T.append(getClass().getSimpleName());
        T.append(" ");
        if (m10529a() != null) {
            Object b = m10516b();
            T.append(m10510c(m10529a()).f4245a);
            T.append(":");
            if (b instanceof ByteBuffer) {
                TBaseHelper.m10562a((ByteBuffer) b, T);
            } else {
                T.append(b.toString());
            }
        }
        T.append(">");
        return T.toString();
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void write(TProtocol ahVar) {
        f4458c.get(ahVar.mo10702D()).mo10015b().mo10020a(ahVar, this);
    }

    /* renamed from: b */
    public boolean m10513b(F f) {
        return this.f4460b == f;
    }

    /* renamed from: b */
    public boolean m10515b(int i) {
        return m10513b((TUnion<T, F>) m10517a((short) i));
    }

    public TUnion(F f, Object obj) {
        m10522a((TUnion<T, F>) f, obj);
    }

    public TUnion(TUnion<T, F> sVar) {
        if (sVar.getClass().equals(getClass())) {
            this.f4460b = sVar.f4460b;
            this.f4459a = m10521a(sVar.f4459a);
            return;
        }
        throw new ClassCastException();
    }

    /* renamed from: a */
    private static Map m10519a(Map<Object, Object> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            hashMap.put(m10521a(entry.getKey()), m10521a(entry.getValue()));
        }
        return hashMap;
    }

    /* renamed from: a */
    private static Set m10518a(Set set) {
        HashSet hashSet = new HashSet();
        for (Object obj : set) {
            hashSet.add(m10521a(obj));
        }
        return hashSet;
    }

    /* renamed from: a */
    private static List m10520a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (Object obj : list) {
            arrayList.add(m10521a(obj));
        }
        return arrayList;
    }

    /* renamed from: a */
    public F m10529a() {
        return this.f4460b;
    }

    /* renamed from: a */
    public Object m10523a(F f) {
        if (f == this.f4460b) {
            return m10516b();
        }
        throw new IllegalArgumentException("Cannot get the value of field " + f + " because union's set field is " + this.f4460b);
    }

    /* renamed from: a */
    public Object m10528a(int i) {
        return m10523a((TUnion<T, F>) m10517a((short) i));
    }

    /* renamed from: a */
    public void m10522a(F f, Object obj) {
        m10512b(f, obj);
        this.f4460b = f;
        this.f4459a = obj;
    }

    /* renamed from: a */
    public void m10527a(int i, Object obj) {
        m10522a((TUnion<T, F>) m10517a((short) i), obj);
    }
}
