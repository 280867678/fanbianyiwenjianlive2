package com.umeng.commonsdk.proguard;

import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.commonsdk.proguard.AbstractC16053ax;
import com.umeng.commonsdk.proguard.AbstractC16083v;
import com.xiaomi.mipush.sdk.C16737c;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.umeng.commonsdk.proguard.v */
/* loaded from: classes5.dex */
public abstract class AbstractC16083v<T extends AbstractC16083v<?, ?>, F extends AbstractC16053ax> implements AbstractC16073l<T, F> {

    /* renamed from: c */
    private static final Map<Class<? extends AbstractC16076o>, AbstractC16077p> f50014c = new HashMap();

    /* renamed from: a */
    protected Object f50015a;

    /* renamed from: b */
    protected F f50016b;

    /* renamed from: a */
    protected abstract F m24185a(short s);

    /* renamed from: a */
    protected abstract Object m24191a(AbstractC16062g gVar, C16056b bVar) throws C16079r;

    /* renamed from: a */
    protected abstract Object m24190a(AbstractC16062g gVar, short s) throws C16079r;

    /* renamed from: a */
    protected abstract void m24192a(AbstractC16062g gVar) throws C16079r;

    /* renamed from: b */
    protected abstract void m24181b(F f, Object obj) throws ClassCastException;

    /* renamed from: b */
    protected abstract void m24180b(AbstractC16062g gVar) throws C16079r;

    /* renamed from: c */
    protected abstract C16056b m24178c(F f);

    /* renamed from: d */
    protected abstract C16074m m24177d();

    protected AbstractC16083v() {
        this.f50016b = null;
        this.f50015a = null;
    }

    static {
        f50014c.put(AbstractC16078q.class, new C16086b());
        f50014c.put(AbstractC16080s.class, new C16088d());
    }

    protected AbstractC16083v(F f, Object obj) {
        m24193a((AbstractC16083v<T, F>) f, obj);
    }

    protected AbstractC16083v(AbstractC16083v<T, F> vVar) {
        if (vVar.getClass().equals(getClass())) {
            this.f50016b = vVar.f50016b;
            this.f50015a = m24189a(vVar.f50015a);
            return;
        }
        throw new ClassCastException();
    }

    /* renamed from: a */
    private static Object m24189a(Object obj) {
        if (obj instanceof AbstractC16073l) {
            return ((AbstractC16073l) obj).deepCopy();
        }
        if (obj instanceof ByteBuffer) {
            return C16046as.m24363d((ByteBuffer) obj);
        }
        if (obj instanceof List) {
            return m24188a((List) obj);
        }
        if (obj instanceof Set) {
            return m24186a((Set) obj);
        }
        return obj instanceof Map ? m24187a((Map<Object, Object>) obj) : obj;
    }

    /* renamed from: a */
    private static Map m24187a(Map<Object, Object> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            hashMap.put(m24189a(entry.getKey()), m24189a(entry.getValue()));
        }
        return hashMap;
    }

    /* renamed from: a */
    private static Set m24186a(Set set) {
        HashSet hashSet = new HashSet();
        for (Object obj : set) {
            hashSet.add(m24189a(obj));
        }
        return hashSet;
    }

    /* renamed from: a */
    private static List m24188a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (Object obj : list) {
            arrayList.add(m24189a(obj));
        }
        return arrayList;
    }

    /* renamed from: a */
    public F m24197a() {
        return this.f50016b;
    }

    /* renamed from: b */
    public Object m24184b() {
        return this.f50015a;
    }

    /* renamed from: a */
    public Object m24194a(F f) {
        if (f == this.f50016b) {
            return m24184b();
        }
        throw new IllegalArgumentException("Cannot get the value of field " + f + " because union's set field is " + this.f50016b);
    }

    /* renamed from: a */
    public Object m24196a(int i) {
        return m24194a((AbstractC16083v<T, F>) m24185a((short) i));
    }

    /* renamed from: c */
    public boolean m24179c() {
        return this.f50016b != null;
    }

    /* renamed from: b */
    public boolean m24182b(F f) {
        return this.f50016b == f;
    }

    /* renamed from: b */
    public boolean m24183b(int i) {
        return m24182b((AbstractC16083v<T, F>) m24185a((short) i));
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void read(AbstractC16062g gVar) throws C16079r {
        f50014c.get(gVar.mo24335D()).mo23539a().mo23543a(gVar, this);
    }

    /* renamed from: a */
    public void m24193a(F f, Object obj) {
        m24181b(f, obj);
        this.f50016b = f;
        this.f50015a = obj;
    }

    /* renamed from: a */
    public void m24195a(int i, Object obj) {
        m24193a((AbstractC16083v<T, F>) m24185a((short) i), obj);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void write(AbstractC16062g gVar) throws C16079r {
        f50014c.get(gVar.mo24335D()).mo23539a().mo23541b(gVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(getClass().getSimpleName());
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        if (m24197a() != null) {
            Object b = m24184b();
            sb.append(m24178c(m24197a()).f49914a);
            sb.append(C16737c.f52579I);
            if (b instanceof ByteBuffer) {
                C16046as.m24374a((ByteBuffer) b, sb);
            } else {
                sb.append(b.toString());
            }
        }
        sb.append(">");
        return sb.toString();
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public final void clear() {
        this.f50016b = null;
        this.f50015a = null;
    }

    /* renamed from: com.umeng.commonsdk.proguard.v$b */
    /* loaded from: classes5.dex */
    private static class C16086b implements AbstractC16077p {
        private C16086b() {
        }

        /* renamed from: b */
        public C16085a mo23539a() {
            return new C16085a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.proguard.v$a */
    /* loaded from: classes5.dex */
    public static class C16085a extends AbstractC16078q<AbstractC16083v> {
        private C16085a() {
        }

        /* renamed from: a */
        public void mo23543a(AbstractC16062g gVar, AbstractC16083v vVar) throws C16079r {
            vVar.f50016b = null;
            vVar.f50015a = null;
            gVar.mo24311j();
            C16056b l = gVar.mo24309l();
            vVar.f50015a = vVar.m24191a(gVar, l);
            if (vVar.f50015a != null) {
                vVar.f50016b = (F) vVar.m24185a(l.f49916c);
            }
            gVar.mo24308m();
            gVar.mo24309l();
            gVar.mo24310k();
        }

        /* renamed from: b */
        public void mo23541b(AbstractC16062g gVar, AbstractC16083v vVar) throws C16079r {
            if (vVar.m24197a() == null || vVar.m24184b() == null) {
                throw new C16038al("Cannot write a TUnion with no set value!");
            }
            gVar.mo24324a(vVar.m24177d());
            gVar.mo24329a(vVar.m24178c(vVar.f50016b));
            vVar.m24192a(gVar);
            gVar.mo24318c();
            gVar.mo24317d();
            gVar.mo24319b();
        }
    }

    /* renamed from: com.umeng.commonsdk.proguard.v$d */
    /* loaded from: classes5.dex */
    private static class C16088d implements AbstractC16077p {
        private C16088d() {
        }

        /* renamed from: b */
        public C16087c mo23539a() {
            return new C16087c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.proguard.v$c */
    /* loaded from: classes5.dex */
    public static class C16087c extends AbstractC16080s<AbstractC16083v> {
        private C16087c() {
        }

        /* renamed from: a */
        public void mo23543a(AbstractC16062g gVar, AbstractC16083v vVar) throws C16079r {
            vVar.f50016b = null;
            vVar.f50015a = null;
            short v = gVar.mo24299v();
            vVar.f50015a = vVar.m24190a(gVar, v);
            if (vVar.f50015a != null) {
                vVar.f50016b = (F) vVar.m24185a(v);
            }
        }

        /* renamed from: b */
        public void mo23541b(AbstractC16062g gVar, AbstractC16083v vVar) throws C16079r {
            if (vVar.m24197a() == null || vVar.m24184b() == null) {
                throw new C16038al("Cannot write a TUnion with no set value!");
            }
            gVar.mo24321a(vVar.f50016b.mo23537a());
            vVar.m24180b(gVar);
        }
    }
}
