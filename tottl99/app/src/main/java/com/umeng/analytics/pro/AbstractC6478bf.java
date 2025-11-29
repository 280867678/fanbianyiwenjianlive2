package com.umeng.analytics.pro;

import com.umeng.analytics.pro.AbstractC6475bc;
import com.umeng.analytics.pro.AbstractC6478bf;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.umeng.analytics.pro.bf */
/* loaded from: classes.dex */
public abstract class AbstractC6478bf<T extends AbstractC6478bf<?, ?>, F extends AbstractC6475bc> implements AbstractC6463av<T, F> {

    /* renamed from: c */
    private static final Map<Class<? extends AbstractC6511cc>, AbstractC6512cd> f24163c;

    /* renamed from: a */
    protected Object f24164a;

    /* renamed from: b */
    protected F f24165b;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.bf$a */
    /* loaded from: classes.dex */
    public static class C6480a extends AbstractC6513ce<AbstractC6478bf> {
        private C6480a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: a */
        public void mo23588b(AbstractC6501bu abstractC6501bu, AbstractC6478bf abstractC6478bf) {
            abstractC6478bf.f24165b = null;
            abstractC6478bf.f24164a = null;
            abstractC6501bu.mo23706j();
            C6496bp mo23708l = abstractC6501bu.mo23708l();
            Object mo23654a = abstractC6478bf.mo23654a(abstractC6501bu, mo23708l);
            abstractC6478bf.f24164a = mo23654a;
            if (mo23654a != null) {
                abstractC6478bf.f24165b = (F) abstractC6478bf.mo23651a(mo23708l.f24230c);
            }
            abstractC6501bu.mo23709m();
            abstractC6501bu.mo23708l();
            abstractC6501bu.mo23707k();
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: b */
        public void mo23586a(AbstractC6501bu abstractC6501bu, AbstractC6478bf abstractC6478bf) {
            if (abstractC6478bf.mo23650a() == null || abstractC6478bf.mo23659b() == null) {
                throw new C6502bv("Cannot write a TUnion with no set value!");
            }
            abstractC6501bu.mo23690a(abstractC6478bf.mo23666d());
            abstractC6501bu.mo23685a(abstractC6478bf.mo23664c(abstractC6478bf.f24165b));
            abstractC6478bf.mo23658a(abstractC6501bu);
            abstractC6501bu.mo23697c();
            abstractC6501bu.mo23699d();
            abstractC6501bu.mo23696b();
        }
    }

    /* renamed from: com.umeng.analytics.pro.bf$b */
    /* loaded from: classes.dex */
    private static class C6481b implements AbstractC6512cd {
        private C6481b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6512cd
        /* renamed from: a */
        public C6480a mo23590b() {
            return new C6480a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.bf$c */
    /* loaded from: classes.dex */
    public static class C6482c extends AbstractC6514cf<AbstractC6478bf> {
        private C6482c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: a */
        public void mo23588b(AbstractC6501bu abstractC6501bu, AbstractC6478bf abstractC6478bf) {
            abstractC6478bf.f24165b = null;
            abstractC6478bf.f24164a = null;
            short mo23718v = abstractC6501bu.mo23718v();
            Object mo23655a = abstractC6478bf.mo23655a(abstractC6501bu, mo23718v);
            abstractC6478bf.f24164a = mo23655a;
            if (mo23655a != null) {
                abstractC6478bf.f24165b = (F) abstractC6478bf.mo23651a(mo23718v);
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: b */
        public void mo23586a(AbstractC6501bu abstractC6501bu, AbstractC6478bf abstractC6478bf) {
            if (abstractC6478bf.mo23650a() == null || abstractC6478bf.mo23659b() == null) {
                throw new C6502bv("Cannot write a TUnion with no set value!");
            }
            abstractC6501bu.mo23693a(abstractC6478bf.f24165b.mo23594a());
            abstractC6478bf.mo23661b(abstractC6501bu);
        }
    }

    /* renamed from: com.umeng.analytics.pro.bf$d */
    /* loaded from: classes.dex */
    private static class C6483d implements AbstractC6512cd {
        private C6483d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6512cd
        /* renamed from: a */
        public C6482c mo23590b() {
            return new C6482c();
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f24163c = hashMap;
        hashMap.put(AbstractC6513ce.class, new C6481b());
        hashMap.put(AbstractC6514cf.class, new C6483d());
    }

    protected AbstractC6478bf() {
        this.f24165b = null;
        this.f24164a = null;
    }

    protected AbstractC6478bf(F f, Object obj) {
        mo23657a((AbstractC6478bf<T, F>) f, obj);
    }

    protected AbstractC6478bf(AbstractC6478bf<T, F> abstractC6478bf) {
        if (abstractC6478bf.getClass().equals(getClass())) {
            this.f24165b = abstractC6478bf.f24165b;
            this.f24164a = m28315a(abstractC6478bf.f24164a);
            return;
        }
        throw new ClassCastException();
    }

    /* renamed from: a */
    private static Object m28315a(Object obj) {
        return obj instanceof AbstractC6463av ? ((AbstractC6463av) obj).deepCopy() : obj instanceof ByteBuffer ? C6464aw.m28283d((ByteBuffer) obj) : obj instanceof List ? m28316a((List) obj) : obj instanceof Set ? m28318a((Set) obj) : obj instanceof Map ? m28317a((Map<Object, Object>) obj) : obj;
    }

    /* renamed from: a */
    private static List m28316a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (Object obj : list) {
            arrayList.add(m28315a(obj));
        }
        return arrayList;
    }

    /* renamed from: a */
    private static Map m28317a(Map<Object, Object> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            hashMap.put(m28315a(entry.getKey()), m28315a(entry.getValue()));
        }
        return hashMap;
    }

    /* renamed from: a */
    private static Set m28318a(Set set) {
        HashSet hashSet = new HashSet();
        for (Object obj : set) {
            hashSet.add(m28315a(obj));
        }
        return hashSet;
    }

    /* renamed from: a */
    public F mo23650a() {
        return this.f24165b;
    }

    /* renamed from: a */
    protected abstract F mo23651a(short s);

    /* renamed from: a */
    public Object mo23652a(int i) {
        return mo23653a((AbstractC6478bf<T, F>) mo23651a((short) i));
    }

    /* renamed from: a */
    public Object mo23653a(F f) {
        if (f == this.f24165b) {
            return mo23659b();
        }
        throw new IllegalArgumentException("Cannot get the value of field " + f + " because union's set field is " + this.f24165b);
    }

    /* renamed from: a */
    protected abstract Object mo23654a(AbstractC6501bu abstractC6501bu, C6496bp c6496bp);

    /* renamed from: a */
    protected abstract Object mo23655a(AbstractC6501bu abstractC6501bu, short s);

    /* renamed from: a */
    public void mo23656a(int i, Object obj) {
        mo23657a((AbstractC6478bf<T, F>) mo23651a((short) i), obj);
    }

    /* renamed from: a */
    public void mo23657a(F f, Object obj) {
        mo23660b(f, obj);
        this.f24165b = f;
        this.f24164a = obj;
    }

    /* renamed from: a */
    protected abstract void mo23658a(AbstractC6501bu abstractC6501bu);

    /* renamed from: b */
    public Object mo23659b() {
        return this.f24164a;
    }

    /* renamed from: b */
    protected abstract void mo23660b(F f, Object obj);

    /* renamed from: b */
    protected abstract void mo23661b(AbstractC6501bu abstractC6501bu);

    /* renamed from: b */
    public boolean mo23662b(int i) {
        return mo23663b((AbstractC6478bf<T, F>) mo23651a((short) i));
    }

    /* renamed from: b */
    public boolean mo23663b(F f) {
        return this.f24165b == f;
    }

    /* renamed from: c */
    protected abstract C6496bp mo23664c(F f);

    /* renamed from: c */
    public boolean mo23665c() {
        return this.f24165b != null;
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public final void clear() {
        this.f24165b = null;
        this.f24164a = null;
    }

    /* renamed from: d */
    protected abstract C6506bz mo23666d();

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void read(AbstractC6501bu abstractC6501bu) {
        f24163c.get(abstractC6501bu.mo23732D()).mo23590b().mo23588b(abstractC6501bu, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(getClass().getSimpleName());
        sb.append(" ");
        if (mo23650a() != null) {
            Object mo23659b = mo23659b();
            sb.append(mo23664c(mo23650a()).f24228a);
            sb.append(":");
            if (mo23659b instanceof ByteBuffer) {
                C6464aw.m28278a((ByteBuffer) mo23659b, sb);
            } else {
                sb.append(mo23659b.toString());
            }
        }
        sb.append(">");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void write(AbstractC6501bu abstractC6501bu) {
        f24163c.get(abstractC6501bu.mo23732D()).mo23590b().mo23586a(abstractC6501bu, this);
    }
}
