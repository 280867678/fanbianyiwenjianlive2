package kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: kotlin.jvm.internal.ap */
/* loaded from: classes.dex */
public class C19574ap {

    /* renamed from: a */
    private final ArrayList<Object> f60115a;

    public C19574ap(int i) {
        this.f60115a = new ArrayList<>(i);
    }

    /* renamed from: a */
    public void m10662a(Object obj) {
        if (obj != null) {
            if (obj instanceof Object[]) {
                Object[] objArr = (Object[]) obj;
                if (objArr.length > 0) {
                    ArrayList<Object> arrayList = this.f60115a;
                    arrayList.ensureCapacity(arrayList.size() + objArr.length);
                    Collections.addAll(this.f60115a, objArr);
                }
            } else if (obj instanceof Collection) {
                this.f60115a.addAll((Collection) obj);
            } else if (obj instanceof Iterable) {
                for (Object obj2 : (Iterable) obj) {
                    this.f60115a.add(obj2);
                }
            } else if (obj instanceof Iterator) {
                Iterator it2 = (Iterator) obj;
                while (it2.hasNext()) {
                    this.f60115a.add(it2.next());
                }
            } else {
                throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
            }
        }
    }

    /* renamed from: a */
    public int m10663a() {
        return this.f60115a.size();
    }

    /* renamed from: b */
    public void m10660b(Object obj) {
        this.f60115a.add(obj);
    }

    /* renamed from: a */
    public Object[] m10661a(Object[] objArr) {
        return this.f60115a.toArray(objArr);
    }
}
