package b.b.b.w.z;

import b.b.b.t;
import b.b.b.w.z.j;
import b.b.b.x.a;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public class i extends j.b {

    /* renamed from: d  reason: collision with root package name */
    public final t<?> f2502d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ b.b.b.i f2503e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Field f2504f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ a f2505g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ j i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, String str, boolean z, boolean z2, b.b.b.i iVar, Field field, a aVar, boolean z3) {
        super(str, z, z2);
        t<?> c2;
        this.i = jVar;
        this.f2503e = iVar;
        this.f2504f = field;
        this.f2505g = aVar;
        this.h = z3;
        b.b.b.v.a aVar2 = (b.b.b.v.a) field.getAnnotation(b.b.b.v.a.class);
        this.f2502d = (aVar2 == null || (c2 = d.b(jVar.f2506b, iVar, aVar, aVar2)) == null) ? iVar.c(aVar) : c2;
    }

    @Override // b.b.b.w.z.j.b
    public void a(b.b.b.y.a aVar, Object obj) {
        Object a2 = this.f2502d.a(aVar);
        if (a2 != null || !this.h) {
            this.f2504f.set(obj, a2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // b.b.b.w.z.j.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(b.b.b.y.c r5, java.lang.Object r6) {
        /*
            r4 = this;
            java.lang.reflect.Field r0 = r4.f2504f
            java.lang.Object r6 = r0.get(r6)
            b.b.b.i r0 = r4.f2503e
            b.b.b.t<?> r1 = r4.f2502d
            b.b.b.x.a r2 = r4.f2505g
            java.lang.reflect.Type r2 = r2.f2545b
            if (r6 == 0) goto L_0x0021
            java.lang.Class<java.lang.Object> r3 = java.lang.Object.class
            if (r2 == r3) goto L_0x001c
            boolean r3 = r2 instanceof java.lang.reflect.TypeVariable
            if (r3 != 0) goto L_0x001c
            boolean r3 = r2 instanceof java.lang.Class
            if (r3 == 0) goto L_0x0021
        L_0x001c:
            java.lang.Class r3 = r6.getClass()
            goto L_0x0022
        L_0x0021:
            r3 = r2
        L_0x0022:
            if (r3 == r2) goto L_0x0038
            b.b.b.x.a r2 = new b.b.b.x.a
            r2.<init>(r3)
            b.b.b.t r0 = r0.c(r2)
            boolean r2 = r0 instanceof b.b.b.w.z.j.a
            if (r2 != 0) goto L_0x0032
            goto L_0x0037
        L_0x0032:
            boolean r2 = r1 instanceof b.b.b.w.z.j.a
            if (r2 != 0) goto L_0x0037
            goto L_0x0038
        L_0x0037:
            r1 = r0
        L_0x0038:
            r1.b(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.b.w.z.i.b(b.b.b.y.c, java.lang.Object):void");
    }

    @Override // b.b.b.w.z.j.b
    public boolean c(Object obj) {
        return this.f2512b && this.f2504f.get(obj) != obj;
    }
}
