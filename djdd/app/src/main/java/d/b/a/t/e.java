package d.b.a.t;

import a.b.a.g0;
import d.b.a.q.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ResourceDecoderRegistry.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f7136a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, List<a<?, ?>>> f7137b = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ResourceDecoderRegistry.java */
    /* loaded from: classes.dex */
    public static class a<T, R> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<T> f7138a;

        /* renamed from: b  reason: collision with root package name */
        final Class<R> f7139b;

        /* renamed from: c  reason: collision with root package name */
        final l<T, R> f7140c;

        public a(@g0 Class<T> cls, @g0 Class<R> cls2, l<T, R> lVar) {
            this.f7138a = cls;
            this.f7139b = cls2;
            this.f7140c = lVar;
        }

        public boolean a(@g0 Class<?> cls, @g0 Class<?> cls2) {
            return this.f7138a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f7139b);
        }
    }

    public synchronized void a(@g0 List<String> list) {
        ArrayList<String> arrayList = new ArrayList(this.f7136a);
        this.f7136a.clear();
        this.f7136a.addAll(list);
        for (String str : arrayList) {
            if (!list.contains(str)) {
                this.f7136a.add(str);
            }
        }
    }

    @g0
    public synchronized <T, R> List<Class<R>> b(@g0 Class<T> cls, @g0 Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f7136a) {
            List<a<?, ?>> list = this.f7137b.get(str);
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f7139b)) {
                        arrayList.add(aVar.f7139b);
                    }
                }
            }
        }
        return arrayList;
    }

    @g0
    public synchronized <T, R> List<l<T, R>> a(@g0 Class<T> cls, @g0 Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f7136a) {
            List<a<?, ?>> list = this.f7137b.get(str);
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f7140c);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized <T, R> void b(@g0 String str, @g0 l<T, R> lVar, @g0 Class<T> cls, @g0 Class<R> cls2) {
        a(str).add(0, new a<>(cls, cls2, lVar));
    }

    public synchronized <T, R> void a(@g0 String str, @g0 l<T, R> lVar, @g0 Class<T> cls, @g0 Class<R> cls2) {
        a(str).add(new a<>(cls, cls2, lVar));
    }

    @g0
    private synchronized List<a<?, ?>> a(@g0 String str) {
        List<a<?, ?>> list;
        if (!this.f7136a.contains(str)) {
            this.f7136a.add(str);
        }
        list = this.f7137b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f7137b.put(str, list);
        }
        return list;
    }
}
