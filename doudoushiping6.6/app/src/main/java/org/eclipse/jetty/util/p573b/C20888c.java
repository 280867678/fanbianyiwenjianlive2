package org.eclipse.jetty.util.p573b;

import java.lang.ref.WeakReference;
import java.util.EventListener;
import java.util.concurrent.CopyOnWriteArrayList;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.util.b.c */
/* loaded from: classes.dex */
public class C20888c {

    /* renamed from: a */
    private static final AbstractC20904e f65063a = C20902d.m3444a(C20888c.class);

    /* renamed from: b */
    private final CopyOnWriteArrayList<AbstractC20890a> f65064b = new CopyOnWriteArrayList<>();

    /* renamed from: org.eclipse.jetty.util.b.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC20890a extends EventListener {
        /* renamed from: a */
        void m3468a(Object obj);

        /* renamed from: a */
        void m3467a(C20891b bVar);

        /* renamed from: b */
        void m3466b(Object obj);

        /* renamed from: b */
        void m3465b(C20891b bVar);
    }

    /* renamed from: a */
    public void m3472a(AbstractC20890a aVar) {
        this.f65064b.add(aVar);
    }

    /* renamed from: b */
    public void m3469b(AbstractC20890a aVar) {
        this.f65064b.remove(aVar);
    }

    /* renamed from: a */
    public void m3477a(Object obj, Object obj2, Object obj3, String str) {
        if (obj2 != null && !obj2.equals(obj3)) {
            m3470b(obj, obj2, str);
        }
        if (obj3 != null && !obj3.equals(obj2)) {
            m3475a(obj, obj3, str);
        }
    }

    /* renamed from: a */
    public void m3476a(Object obj, Object obj2, Object obj3, String str, boolean z) {
        if (obj2 != null && !obj2.equals(obj3)) {
            m3470b(obj, obj2, str);
            if (z) {
                m3471b(obj2);
            }
        }
        if (obj3 != null && !obj3.equals(obj2)) {
            if (z) {
                m3478a(obj3);
            }
            m3475a(obj, obj3, str);
        }
    }

    /* renamed from: a */
    public void m3474a(Object obj, Object[] objArr, Object[] objArr2, String str) {
        m3473a(obj, objArr, objArr2, str, false);
    }

    /* renamed from: a */
    public void m3473a(Object obj, Object[] objArr, Object[] objArr2, String str, boolean z) {
        Object[] objArr3 = null;
        if (objArr2 != null) {
            Object[] objArr4 = new Object[objArr2.length];
            int length = objArr2.length;
            while (true) {
                int i = length - 1;
                if (length <= 0) {
                    break;
                }
                boolean z2 = true;
                if (objArr != null) {
                    int length2 = objArr.length;
                    while (true) {
                        int i2 = length2 - 1;
                        if (length2 <= 0) {
                            break;
                        } else if (objArr2[i] == null || !objArr2[i].equals(objArr[i2])) {
                            length2 = i2;
                        } else {
                            objArr[i2] = null;
                            length2 = i2;
                            z2 = false;
                        }
                    }
                }
                if (z2) {
                    objArr4[i] = objArr2[i];
                }
                length = i;
            }
            objArr3 = objArr4;
        }
        if (objArr != null) {
            int length3 = objArr.length;
            while (true) {
                int i3 = length3 - 1;
                if (length3 <= 0) {
                    break;
                }
                if (objArr[i3] != null) {
                    m3470b(obj, objArr[i3], str);
                    if (z) {
                        m3471b(objArr[i3]);
                    }
                }
                length3 = i3;
            }
        }
        if (objArr3 != null) {
            for (int i4 = 0; i4 < objArr3.length; i4++) {
                if (objArr3[i4] != null) {
                    if (z) {
                        m3478a(objArr3[i4]);
                    }
                    m3475a(obj, objArr3[i4], str);
                }
            }
        }
    }

    /* renamed from: a */
    public void m3478a(Object obj) {
        if (this.f65064b != null) {
            for (int i = 0; i < LazyList.size(this.f65064b); i++) {
                ((AbstractC20890a) LazyList.get(this.f65064b, i)).m3468a(obj);
            }
        }
    }

    /* renamed from: b */
    public void m3471b(Object obj) {
        if (this.f65064b != null) {
            for (int i = 0; i < LazyList.size(this.f65064b); i++) {
                ((AbstractC20890a) LazyList.get(this.f65064b, i)).m3466b(obj);
            }
        }
    }

    /* renamed from: a */
    private void m3475a(Object obj, Object obj2, String str) {
        if (f65063a.mo3403b()) {
            AbstractC20904e eVar = f65063a;
            eVar.mo3394c("Container " + obj + " + " + obj2 + " as " + str, new Object[0]);
        }
        if (this.f65064b != null) {
            C20891b bVar = new C20891b(obj, obj2, str);
            for (int i = 0; i < LazyList.size(this.f65064b); i++) {
                ((AbstractC20890a) LazyList.get(this.f65064b, i)).m3467a(bVar);
            }
        }
    }

    /* renamed from: b */
    private void m3470b(Object obj, Object obj2, String str) {
        if (f65063a.mo3403b()) {
            AbstractC20904e eVar = f65063a;
            eVar.mo3394c("Container " + obj + " - " + obj2 + " as " + str, new Object[0]);
        }
        if (this.f65064b != null) {
            C20891b bVar = new C20891b(obj, obj2, str);
            for (int i = 0; i < LazyList.size(this.f65064b); i++) {
                ((AbstractC20890a) LazyList.get(this.f65064b, i)).m3465b(bVar);
            }
        }
    }

    /* renamed from: org.eclipse.jetty.util.b.c$b */
    /* loaded from: classes.dex */
    public static class C20891b {

        /* renamed from: a */
        private final WeakReference<Object> f65065a;

        /* renamed from: b */
        private final WeakReference<Object> f65066b;

        /* renamed from: c */
        private String f65067c;

        /* renamed from: d */
        private C20888c f65068d;

        private C20891b(C20888c cVar, Object obj, Object obj2, String str) {
            this.f65068d = cVar;
            this.f65065a = new WeakReference<>(obj);
            this.f65066b = new WeakReference<>(obj2);
            this.f65067c = str;
        }

        /* renamed from: a */
        public C20888c m3464a() {
            return this.f65068d;
        }

        /* renamed from: b */
        public Object m3463b() {
            return this.f65066b.get();
        }

        /* renamed from: c */
        public Object m3462c() {
            return this.f65065a.get();
        }

        /* renamed from: d */
        public String m3461d() {
            return this.f65067c;
        }

        public String toString() {
            return this.f65065a + "---" + this.f65067c + "-->" + this.f65066b;
        }

        public int hashCode() {
            return this.f65065a.hashCode() + this.f65066b.hashCode() + this.f65067c.hashCode();
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof C20891b)) {
                return false;
            }
            C20891b bVar = (C20891b) obj;
            return bVar.f65065a.get() == this.f65065a.get() && bVar.f65066b.get() == this.f65066b.get() && bVar.f65067c.equals(this.f65067c);
        }
    }
}
