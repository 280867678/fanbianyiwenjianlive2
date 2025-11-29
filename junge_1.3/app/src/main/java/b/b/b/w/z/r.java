package b.b.b.w.z;

import b.b.b.i;
import b.b.b.t;
import b.b.b.u;
import b.b.b.y.c;

/* loaded from: classes.dex */
public final class r implements u {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Class f2539b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ t f2540c;

    /* loaded from: classes.dex */
    public class a extends t<T1> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Class f2541a;

        public a(Class cls) {
            this.f2541a = cls;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, T1] */
        /* JADX WARN: Unknown variable types count: 1 */
        @Override // b.b.b.t
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public T1 a(b.b.b.y.a r4) {
            /*
                r3 = this;
                b.b.b.w.z.r r0 = b.b.b.w.z.r.this
                b.b.b.t r0 = r0.f2540c
                java.lang.Object r4 = r0.a(r4)
                if (r4 == 0) goto L_0x003c
                java.lang.Class r0 = r3.f2541a
                boolean r0 = r0.isInstance(r4)
                if (r0 == 0) goto L_0x0013
                goto L_0x003c
            L_0x0013:
                b.b.b.r r0 = new b.b.b.r
                java.lang.String r1 = "Expected a "
                java.lang.StringBuilder r1 = b.a.a.a.a.i(r1)
                java.lang.Class r2 = r3.f2541a
                java.lang.String r2 = r2.getName()
                r1.append(r2)
                java.lang.String r2 = " but was "
                r1.append(r2)
                java.lang.Class r4 = r4.getClass()
                java.lang.String r4 = r4.getName()
                r1.append(r4)
                java.lang.String r4 = r1.toString()
                r0.<init>(r4)
                throw r0
            L_0x003c:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: b.b.b.w.z.r.a.a(b.b.b.y.a):java.lang.Object");
        }

        @Override // b.b.b.t
        public void b(c cVar, T1 t1) {
            r.this.f2540c.b(cVar, t1);
        }
    }

    public r(Class cls, t tVar) {
        this.f2539b = cls;
        this.f2540c = tVar;
    }

    @Override // b.b.b.u
    public <T2> t<T2> a(i iVar, b.b.b.x.a<T2> aVar) {
        Class<? super T2> cls = aVar.f2544a;
        if (!this.f2539b.isAssignableFrom(cls)) {
            return null;
        }
        return new a(cls);
    }

    public String toString() {
        StringBuilder i = b.a.a.a.a.i("Factory[typeHierarchy=");
        i.append(this.f2539b.getName());
        i.append(",adapter=");
        i.append(this.f2540c);
        i.append("]");
        return i.toString();
    }
}
