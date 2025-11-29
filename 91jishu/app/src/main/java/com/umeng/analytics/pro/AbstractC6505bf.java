package com.umeng.analytics.pro;

import com.umeng.analytics.pro.AbstractC6502bc;
import com.umeng.analytics.pro.AbstractC6505bf;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.umeng.analytics.pro.bf */
/* loaded from: classes.dex */
public abstract class AbstractC6505bf<T extends AbstractC6505bf<?, ?>, F extends AbstractC6502bc> implements AbstractC6490av<T, F> {

    /* renamed from: c */
    private static final Map<Class<? extends AbstractC6538cc>, AbstractC6539cd> f26324c;

    /* renamed from: a */
    protected Object f26325a;

    /* renamed from: b */
    protected F f26326b;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.bf$a */
    /* loaded from: classes.dex */
    public static class C6507a extends AbstractC6540ce<AbstractC6505bf> {
        private C6507a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: a */
        public void mo2823b(AbstractC6528bu abstractC6528bu, AbstractC6505bf abstractC6505bf) {
            abstractC6505bf.f26326b = null;
            abstractC6505bf.f26325a = null;
            abstractC6528bu.mo3744j();
            C6523bp mo3742l = abstractC6528bu.mo3742l();
            Object m3824a = abstractC6505bf.m3824a(abstractC6528bu, mo3742l);
            abstractC6505bf.f26325a = m3824a;
            if (m3824a != null) {
                abstractC6505bf.f26326b = (F) abstractC6505bf.m3818a(mo3742l.f26391c);
            }
            abstractC6528bu.mo3741m();
            abstractC6528bu.mo3742l();
            abstractC6528bu.mo3743k();
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: b */
        public void mo2825a(AbstractC6528bu abstractC6528bu, AbstractC6505bf abstractC6505bf) {
            if (abstractC6505bf.m3830a() == null || abstractC6505bf.m3817b() == null) {
                throw new C6529bv("Cannot write a TUnion with no set value!");
            }
            abstractC6528bu.mo3757a(abstractC6505bf.m3810d());
            abstractC6528bu.mo3762a(abstractC6505bf.m3811c(abstractC6505bf.f26326b));
            abstractC6505bf.m3825a(abstractC6528bu);
            abstractC6528bu.mo3751c();
            abstractC6528bu.mo3750d();
            abstractC6528bu.mo3752b();
        }
    }

    /* renamed from: com.umeng.analytics.pro.bf$b */
    /* loaded from: classes.dex */
    private static class C6508b implements AbstractC6539cd {
        private C6508b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6539cd
        /* renamed from: a */
        public C6507a mo2820b() {
            return new C6507a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.bf$c */
    /* loaded from: classes.dex */
    public static class C6509c extends AbstractC6541cf<AbstractC6505bf> {
        private C6509c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: a */
        public void mo2823b(AbstractC6528bu abstractC6528bu, AbstractC6505bf abstractC6505bf) {
            abstractC6505bf.f26326b = null;
            abstractC6505bf.f26325a = null;
            short mo3732v = abstractC6528bu.mo3732v();
            Object m3823a = abstractC6505bf.m3823a(abstractC6528bu, mo3732v);
            abstractC6505bf.f26325a = m3823a;
            if (m3823a != null) {
                abstractC6505bf.f26326b = (F) abstractC6505bf.m3818a(mo3732v);
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: b */
        public void mo2825a(AbstractC6528bu abstractC6528bu, AbstractC6505bf abstractC6505bf) {
            if (abstractC6505bf.m3830a() == null || abstractC6505bf.m3817b() == null) {
                throw new C6529bv("Cannot write a TUnion with no set value!");
            }
            abstractC6528bu.mo3754a(abstractC6505bf.f26326b.mo2819a());
            abstractC6505bf.m3813b(abstractC6528bu);
        }
    }

    /* renamed from: com.umeng.analytics.pro.bf$d */
    /* loaded from: classes.dex */
    private static class C6510d implements AbstractC6539cd {
        private C6510d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6539cd
        /* renamed from: a */
        public C6509c mo2820b() {
            return new C6509c();
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f26324c = hashMap;
        hashMap.put(AbstractC6540ce.class, new C6508b());
        hashMap.put(AbstractC6541cf.class, new C6510d());
    }

    protected AbstractC6505bf() {
        this.f26326b = null;
        this.f26325a = null;
    }

    protected AbstractC6505bf(F f, Object obj) {
        m3826a((AbstractC6505bf<T, F>) f, obj);
    }

    protected AbstractC6505bf(AbstractC6505bf<T, F> abstractC6505bf) {
        if (abstractC6505bf.getClass().equals(getClass())) {
            this.f26326b = abstractC6505bf.f26326b;
            this.f26325a = m3822a(abstractC6505bf.f26325a);
            return;
        }
        throw new ClassCastException();
    }

    /* renamed from: a */
    private static Object m3822a(Object obj) {
        return obj instanceof AbstractC6490av ? ((AbstractC6490av) obj).deepCopy() : obj instanceof ByteBuffer ? C6491aw.m3857d((ByteBuffer) obj) : obj instanceof List ? m3821a((List) obj) : obj instanceof Set ? m3819a((Set) obj) : obj instanceof Map ? m3820a((Map<Object, Object>) obj) : obj;
    }

    /* renamed from: a */
    private static List m3821a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (Object obj : list) {
            arrayList.add(m3822a(obj));
        }
        return arrayList;
    }

    /* renamed from: a */
    private static Map m3820a(Map<Object, Object> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            hashMap.put(m3822a(entry.getKey()), m3822a(entry.getValue()));
        }
        return hashMap;
    }

    /* renamed from: a */
    private static Set m3819a(Set set) {
        HashSet hashSet = new HashSet();
        for (Object obj : set) {
            hashSet.add(m3822a(obj));
        }
        return hashSet;
    }

    /* renamed from: a */
    public F m3830a() {
        return this.f26326b;
    }

    /* renamed from: a */
    protected abstract F m3818a(short s);

    /* renamed from: a */
    public Object m3829a(int i) {
        return m3827a((AbstractC6505bf<T, F>) m3818a((short) i));
    }

    /* renamed from: a */
    public Object m3827a(F f) {
        if (f == this.f26326b) {
            return m3817b();
        }
        throw new IllegalArgumentException("Cannot get the value of field " + f + " because union's set field is " + this.f26326b);
    }

    /* renamed from: a */
    protected abstract Object m3824a(AbstractC6528bu abstractC6528bu, C6523bp c6523bp);

    /* renamed from: a */
    protected abstract Object m3823a(AbstractC6528bu abstractC6528bu, short s);

    /* renamed from: a */
    public void m3828a(int i, Object obj) {
        m3826a((AbstractC6505bf<T, F>) m3818a((short) i), obj);
    }

    /* renamed from: a */
    public void m3826a(F f, Object obj) {
        m3814b(f, obj);
        this.f26326b = f;
        this.f26325a = obj;
    }

    /* renamed from: a */
    protected abstract void m3825a(AbstractC6528bu abstractC6528bu);

    /* renamed from: b */
    public Object m3817b() {
        return this.f26325a;
    }

    /* renamed from: b */
    protected abstract void m3814b(F f, Object obj);

    /* renamed from: b */
    protected abstract void m3813b(AbstractC6528bu abstractC6528bu);

    /* renamed from: b */
    public boolean m3816b(int i) {
        return m3815b((AbstractC6505bf<T, F>) m3818a((short) i));
    }

    /* renamed from: b */
    public boolean m3815b(F f) {
        return this.f26326b == f;
    }

    /* renamed from: c */
    protected abstract C6523bp m3811c(F f);

    /* renamed from: c */
    public boolean m3812c() {
        return this.f26326b != null;
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public final void clear() {
        this.f26326b = null;
        this.f26325a = null;
    }

    /* renamed from: d */
    protected abstract C6533bz m3810d();

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void read(AbstractC6528bu abstractC6528bu) {
        f26324c.get(abstractC6528bu.mo3722D()).mo2820b().mo2823b(abstractC6528bu, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(getClass().getSimpleName());
        sb.append(" ");
        if (m3830a() != null) {
            Object m3817b = m3817b();
            sb.append(m3811c(m3830a()).f26389a);
            sb.append(":");
            if (m3817b instanceof ByteBuffer) {
                C6491aw.m3868a((ByteBuffer) m3817b, sb);
            } else {
                sb.append(m3817b.toString());
            }
        }
        sb.append(">");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void write(AbstractC6528bu abstractC6528bu) {
        f26324c.get(abstractC6528bu.mo3722D()).mo2820b().mo2825a(abstractC6528bu, this);
    }
}
