package com.umeng.analytics.pro;

import com.umeng.analytics.pro.AbstractC6844bc;
import com.umeng.analytics.pro.AbstractC6847bf;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.umeng.analytics.pro.bf */
/* loaded from: classes2.dex */
public abstract class AbstractC6847bf<T extends AbstractC6847bf<?, ?>, F extends AbstractC6844bc> implements AbstractC6832av<T, F> {

    /* renamed from: c */
    private static final Map<Class<? extends AbstractC6880cc>, AbstractC6881cd> f27082c;

    /* renamed from: a */
    protected Object f27083a;

    /* renamed from: b */
    protected F f27084b;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.bf$a */
    /* loaded from: classes2.dex */
    public static class C6849a extends AbstractC6882ce<AbstractC6847bf> {
        private C6849a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: a */
        public void mo2952b(AbstractC6870bu abstractC6870bu, AbstractC6847bf abstractC6847bf) {
            abstractC6847bf.f27084b = null;
            abstractC6847bf.f27083a = null;
            abstractC6870bu.mo3873j();
            C6865bp mo3871l = abstractC6870bu.mo3871l();
            Object m3953a = abstractC6847bf.m3953a(abstractC6870bu, mo3871l);
            abstractC6847bf.f27083a = m3953a;
            if (m3953a != null) {
                abstractC6847bf.f27084b = (F) abstractC6847bf.m3947a(mo3871l.f27149c);
            }
            abstractC6870bu.mo3870m();
            abstractC6870bu.mo3871l();
            abstractC6870bu.mo3872k();
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: b */
        public void mo2954a(AbstractC6870bu abstractC6870bu, AbstractC6847bf abstractC6847bf) {
            if (abstractC6847bf.m3959a() == null || abstractC6847bf.m3946b() == null) {
                throw new C6871bv("Cannot write a TUnion with no set value!");
            }
            abstractC6870bu.mo3886a(abstractC6847bf.m3939d());
            abstractC6870bu.mo3891a(abstractC6847bf.m3940c(abstractC6847bf.f27084b));
            abstractC6847bf.m3954a(abstractC6870bu);
            abstractC6870bu.mo3880c();
            abstractC6870bu.mo3879d();
            abstractC6870bu.mo3881b();
        }
    }

    /* renamed from: com.umeng.analytics.pro.bf$b */
    /* loaded from: classes2.dex */
    private static class C6850b implements AbstractC6881cd {
        private C6850b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6881cd
        /* renamed from: a */
        public C6849a mo2949b() {
            return new C6849a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.bf$c */
    /* loaded from: classes2.dex */
    public static class C6851c extends AbstractC6883cf<AbstractC6847bf> {
        private C6851c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: a */
        public void mo2952b(AbstractC6870bu abstractC6870bu, AbstractC6847bf abstractC6847bf) {
            abstractC6847bf.f27084b = null;
            abstractC6847bf.f27083a = null;
            short mo3861v = abstractC6870bu.mo3861v();
            Object m3952a = abstractC6847bf.m3952a(abstractC6870bu, mo3861v);
            abstractC6847bf.f27083a = m3952a;
            if (m3952a != null) {
                abstractC6847bf.f27084b = (F) abstractC6847bf.m3947a(mo3861v);
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: b */
        public void mo2954a(AbstractC6870bu abstractC6870bu, AbstractC6847bf abstractC6847bf) {
            if (abstractC6847bf.m3959a() == null || abstractC6847bf.m3946b() == null) {
                throw new C6871bv("Cannot write a TUnion with no set value!");
            }
            abstractC6870bu.mo3883a(abstractC6847bf.f27084b.mo2948a());
            abstractC6847bf.m3942b(abstractC6870bu);
        }
    }

    /* renamed from: com.umeng.analytics.pro.bf$d */
    /* loaded from: classes2.dex */
    private static class C6852d implements AbstractC6881cd {
        private C6852d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6881cd
        /* renamed from: a */
        public C6851c mo2949b() {
            return new C6851c();
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f27082c = hashMap;
        hashMap.put(AbstractC6882ce.class, new C6850b());
        hashMap.put(AbstractC6883cf.class, new C6852d());
    }

    protected AbstractC6847bf() {
        this.f27084b = null;
        this.f27083a = null;
    }

    protected AbstractC6847bf(F f, Object obj) {
        m3955a((AbstractC6847bf<T, F>) f, obj);
    }

    protected AbstractC6847bf(AbstractC6847bf<T, F> abstractC6847bf) {
        if (abstractC6847bf.getClass().equals(getClass())) {
            this.f27084b = abstractC6847bf.f27084b;
            this.f27083a = m3951a(abstractC6847bf.f27083a);
            return;
        }
        throw new ClassCastException();
    }

    /* renamed from: a */
    private static Object m3951a(Object obj) {
        return obj instanceof AbstractC6832av ? ((AbstractC6832av) obj).deepCopy() : obj instanceof ByteBuffer ? C6833aw.m3986d((ByteBuffer) obj) : obj instanceof List ? m3950a((List) obj) : obj instanceof Set ? m3948a((Set) obj) : obj instanceof Map ? m3949a((Map<Object, Object>) obj) : obj;
    }

    /* renamed from: a */
    private static List m3950a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (Object obj : list) {
            arrayList.add(m3951a(obj));
        }
        return arrayList;
    }

    /* renamed from: a */
    private static Map m3949a(Map<Object, Object> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            hashMap.put(m3951a(entry.getKey()), m3951a(entry.getValue()));
        }
        return hashMap;
    }

    /* renamed from: a */
    private static Set m3948a(Set set) {
        HashSet hashSet = new HashSet();
        for (Object obj : set) {
            hashSet.add(m3951a(obj));
        }
        return hashSet;
    }

    /* renamed from: a */
    public F m3959a() {
        return this.f27084b;
    }

    /* renamed from: a */
    protected abstract F m3947a(short s);

    /* renamed from: a */
    public Object m3958a(int i) {
        return m3956a((AbstractC6847bf<T, F>) m3947a((short) i));
    }

    /* renamed from: a */
    public Object m3956a(F f) {
        if (f == this.f27084b) {
            return m3946b();
        }
        throw new IllegalArgumentException("Cannot get the value of field " + f + " because union's set field is " + this.f27084b);
    }

    /* renamed from: a */
    protected abstract Object m3953a(AbstractC6870bu abstractC6870bu, C6865bp c6865bp);

    /* renamed from: a */
    protected abstract Object m3952a(AbstractC6870bu abstractC6870bu, short s);

    /* renamed from: a */
    public void m3957a(int i, Object obj) {
        m3955a((AbstractC6847bf<T, F>) m3947a((short) i), obj);
    }

    /* renamed from: a */
    public void m3955a(F f, Object obj) {
        m3943b(f, obj);
        this.f27084b = f;
        this.f27083a = obj;
    }

    /* renamed from: a */
    protected abstract void m3954a(AbstractC6870bu abstractC6870bu);

    /* renamed from: b */
    public Object m3946b() {
        return this.f27083a;
    }

    /* renamed from: b */
    protected abstract void m3943b(F f, Object obj);

    /* renamed from: b */
    protected abstract void m3942b(AbstractC6870bu abstractC6870bu);

    /* renamed from: b */
    public boolean m3945b(int i) {
        return m3944b((AbstractC6847bf<T, F>) m3947a((short) i));
    }

    /* renamed from: b */
    public boolean m3944b(F f) {
        return this.f27084b == f;
    }

    /* renamed from: c */
    protected abstract C6865bp m3940c(F f);

    /* renamed from: c */
    public boolean m3941c() {
        return this.f27084b != null;
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public final void clear() {
        this.f27084b = null;
        this.f27083a = null;
    }

    /* renamed from: d */
    protected abstract C6875bz m3939d();

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void read(AbstractC6870bu abstractC6870bu) {
        f27082c.get(abstractC6870bu.mo3851D()).mo2949b().mo2952b(abstractC6870bu, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(getClass().getSimpleName());
        sb.append(" ");
        if (m3959a() != null) {
            Object m3946b = m3946b();
            sb.append(m3940c(m3959a()).f27147a);
            sb.append(":");
            if (m3946b instanceof ByteBuffer) {
                C6833aw.m3997a((ByteBuffer) m3946b, sb);
            } else {
                sb.append(m3946b.toString());
            }
        }
        sb.append(">");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void write(AbstractC6870bu abstractC6870bu) {
        f27082c.get(abstractC6870bu.mo3851D()).mo2949b().mo2954a(abstractC6870bu, this);
    }
}
