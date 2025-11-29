package b.b.b.w.z;

import b.b.b.d;
import b.b.b.i;
import b.b.b.r;
import b.b.b.t;
import b.b.b.u;
import b.b.b.w.g;
import b.b.b.w.o;
import b.b.b.w.s;
import b.b.b.y.c;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class j implements u {

    /* renamed from: b  reason: collision with root package name */
    public final g f2506b;

    /* renamed from: c  reason: collision with root package name */
    public final d f2507c;

    /* renamed from: d  reason: collision with root package name */
    public final o f2508d;

    /* loaded from: classes.dex */
    public static final class a<T> extends t<T> {

        /* renamed from: a  reason: collision with root package name */
        public final s<T> f2509a;

        /* renamed from: b  reason: collision with root package name */
        public final Map<String, b> f2510b;

        public a(s<T> sVar, Map<String, b> map) {
            this.f2509a = sVar;
            this.f2510b = map;
        }

        @Override // b.b.b.t
        public T a(b.b.b.y.a aVar) {
            if (aVar.T() == b.b.b.y.b.NULL) {
                aVar.P();
                return null;
            }
            T a2 = this.f2509a.a();
            try {
                aVar.z();
                while (aVar.H()) {
                    b bVar = this.f2510b.get(aVar.N());
                    if (bVar != null && bVar.f2513c) {
                        bVar.a(aVar, a2);
                    }
                    aVar.Y();
                }
                aVar.D();
                return a2;
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            } catch (IllegalStateException e3) {
                throw new r(e3);
            }
        }

        @Override // b.b.b.t
        public void b(c cVar, T t) {
            if (t == null) {
                cVar.G();
                return;
            }
            cVar.A();
            try {
                for (b bVar : this.f2510b.values()) {
                    if (bVar.c(t)) {
                        cVar.E(bVar.f2511a);
                        bVar.b(cVar, t);
                    }
                }
                cVar.D();
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        public final String f2511a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f2512b;

        /* renamed from: c  reason: collision with root package name */
        public final boolean f2513c;

        public b(String str, boolean z, boolean z2) {
            this.f2511a = str;
            this.f2512b = z;
            this.f2513c = z2;
        }

        public abstract void a(b.b.b.y.a aVar, Object obj);

        public abstract void b(c cVar, Object obj);

        public abstract boolean c(Object obj);
    }

    public j(g gVar, d dVar, o oVar) {
        this.f2506b = gVar;
        this.f2507c = dVar;
        this.f2508d = oVar;
    }

    @Override // b.b.b.u
    public <T> t<T> a(i iVar, b.b.b.x.a<T> aVar) {
        int i;
        boolean z;
        j jVar = this;
        Class<? super T> cls = Object.class;
        Class<? super T> cls2 = aVar.f2544a;
        if (!cls.isAssignableFrom(cls2)) {
            return null;
        }
        s<T> a2 = jVar.f2506b.a(aVar);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls2.isInterface()) {
            Type type = aVar.f2545b;
            b.b.b.x.a<T> aVar2 = aVar;
            Class<? super T> cls3 = cls2;
            while (cls3 != cls) {
                Field[] declaredFields = cls3.getDeclaredFields();
                int length = declaredFields.length;
                boolean z2 = false;
                int i2 = 0;
                while (i2 < length) {
                    Field field = declaredFields[i2];
                    boolean b2 = jVar.b(field, true);
                    boolean b3 = jVar.b(field, z2);
                    if (b2 || b3) {
                        field.setAccessible(true);
                        Type f2 = b.b.b.w.a.f(aVar2.f2545b, cls3, field.getGenericType());
                        d dVar = jVar.f2507c;
                        b.b.b.v.b bVar = (b.b.b.v.b) field.getAnnotation(b.b.b.v.b.class);
                        LinkedList linkedList = new LinkedList();
                        if (bVar == null) {
                            linkedList.add(dVar.a(field));
                            z = b2;
                            field = field;
                        } else {
                            linkedList.add(bVar.value());
                            String[] alternate = bVar.alternate();
                            int length2 = alternate.length;
                            z = b2;
                            int i3 = 0;
                            while (i3 < length2) {
                                linkedList.add(alternate[i3]);
                                i3++;
                                field = field;
                            }
                        }
                        b bVar2 = null;
                        int i4 = 0;
                        while (i4 < linkedList.size()) {
                            String str = (String) linkedList.get(i4);
                            if (i4 != 0) {
                                z = false;
                            }
                            b.b.b.x.a aVar3 = new b.b.b.x.a(f2);
                            bVar2 = (b) linkedHashMap.put(str, new i(this, str, z, b3, iVar, field, aVar3, b.b.b.w.t.f2478a.containsKey(aVar3.f2544a)));
                            if (bVar2 != null) {
                                bVar2 = bVar2;
                            }
                            i4++;
                            cls3 = cls3;
                            aVar2 = aVar2;
                            z = z;
                            a2 = a2;
                            linkedList = linkedList;
                            cls = cls;
                            i2 = i2;
                            f2 = f2;
                            length = length;
                            declaredFields = declaredFields;
                        }
                        i = i2;
                        length = length;
                        declaredFields = declaredFields;
                        cls3 = cls3;
                        cls = cls;
                        a2 = a2;
                        aVar2 = aVar2;
                        if (bVar2 != null) {
                            throw new IllegalArgumentException(type + " declares multiple JSON fields named " + bVar2.f2511a);
                        }
                    } else {
                        i = i2;
                        length = length;
                        declaredFields = declaredFields;
                        cls3 = cls3;
                        cls = cls;
                        a2 = a2;
                        aVar2 = aVar2;
                    }
                    i2 = i + 1;
                    jVar = this;
                    z2 = false;
                }
                aVar2 = new b.b.b.x.a<>(b.b.b.w.a.f(aVar2.f2545b, cls3, cls3.getGenericSuperclass()));
                cls3 = aVar2.f2544a;
                jVar = this;
                a2 = a2;
            }
        }
        return new a(a2, linkedHashMap);
    }

    public boolean b(Field field, boolean z) {
        boolean z2;
        o oVar = this.f2508d;
        if (oVar.b(field.getType(), z)) {
            return false;
        }
        if ((field.getModifiers() & 136) != 0 || field.isSynthetic() || oVar.c(field.getType())) {
            z2 = true;
            break;
        }
        List<b.b.b.a> list = z ? oVar.f2450b : oVar.f2451c;
        if (!list.isEmpty()) {
            b.b.b.b bVar = new b.b.b.b(field);
            for (b.b.b.a aVar : list) {
                if (aVar.b(bVar)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        return !z2;
    }
}
