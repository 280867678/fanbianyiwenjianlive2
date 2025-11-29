package tencent.p465o7;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.l7 */
/* loaded from: classes.dex */
public final class C3839l7 {

    /* renamed from: d */
    public static final C3839l7 f15857d = new C3839l7(true);

    /* renamed from: a */
    public final C3931r9 f15858a;

    /* renamed from: b */
    public boolean f15859b;

    /* renamed from: c */
    public boolean f15860c;

    public C3839l7() {
        this.f15858a = new C3811j9(16);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m5989b(tencent.p465o7.AbstractC3824k7 r4, java.lang.Object r5) {
        /*
            tencent.o7.ka r0 = r4.m6087d()
            java.nio.charset.Charset r1 = tencent.p465o7.C3675a8.f15512a
            java.util.Objects.requireNonNull(r5)
            tencent.o7.ka r1 = tencent.p465o7.EnumC3827ka.DOUBLE
            tencent.o7.la r1 = tencent.p465o7.EnumC3842la.INT
            tencent.o7.la r0 = r0.m6080a()
            int r0 = r0.ordinal()
            switch(r0) {
                case 0: goto L3b;
                case 1: goto L38;
                case 2: goto L35;
                case 3: goto L32;
                case 4: goto L2f;
                case 5: goto L2c;
                case 6: goto L23;
                case 7: goto L1e;
                case 8: goto L19;
                default: goto L18;
            }
        L18:
            goto L40
        L19:
            boolean r0 = r5 instanceof tencent.p465o7.AbstractC4005w8
            if (r0 == 0) goto L40
            goto L3f
        L1e:
            boolean r0 = r5 instanceof java.lang.Integer
            if (r0 == 0) goto L40
            goto L3f
        L23:
            boolean r0 = r5 instanceof tencent.p465o7.AbstractC4018x6
            if (r0 != 0) goto L3f
            boolean r0 = r5 instanceof byte[]
            if (r0 == 0) goto L40
            goto L3f
        L2c:
            boolean r0 = r5 instanceof java.lang.String
            goto L3d
        L2f:
            boolean r0 = r5 instanceof java.lang.Boolean
            goto L3d
        L32:
            boolean r0 = r5 instanceof java.lang.Double
            goto L3d
        L35:
            boolean r0 = r5 instanceof java.lang.Float
            goto L3d
        L38:
            boolean r0 = r5 instanceof java.lang.Long
            goto L3d
        L3b:
            boolean r0 = r5 instanceof java.lang.Integer
        L3d:
            if (r0 == 0) goto L40
        L3f:
            return
        L40:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1 = 3
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            int r3 = r4.m6088c()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1[r2] = r3
            r2 = 1
            tencent.o7.ka r4 = r4.m6087d()
            tencent.o7.la r4 = r4.m6080a()
            r1[r2] = r4
            r4 = 2
            java.lang.Class r5 = r5.getClass()
            java.lang.String r5 = r5.getName()
            r1[r4] = r5
            java.lang.String r4 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r4 = java.lang.String.format(r4, r1)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p465o7.C3839l7.m5989b(tencent.o7.k7, java.lang.Object):void");
    }

    /* renamed from: a */
    public final void m5990a(AbstractC3824k7 k7Var, Object obj) {
        if (!k7Var.m6086e()) {
            m5989b(k7Var, obj);
        } else if (obj instanceof List) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                m5989b(k7Var, arrayList.get(i));
            }
            obj = arrayList;
        } else {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        this.f15858a.put(k7Var, obj);
    }

    public final Object clone() {
        C3839l7 l7Var = new C3839l7();
        for (int i = 0; i < this.f15858a.m5737b(); i++) {
            Map.Entry d = this.f15858a.m5735d(i);
            l7Var.m5990a((AbstractC3824k7) d.getKey(), d.getValue());
        }
        C3931r9 r9Var = this.f15858a;
        for (Map.Entry entry : r9Var.f16050c.isEmpty() ? C3871n9.f15954b : r9Var.f16050c.entrySet()) {
            l7Var.m5990a((AbstractC3824k7) entry.getKey(), entry.getValue());
        }
        l7Var.f15860c = this.f15860c;
        return l7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3839l7)) {
            return false;
        }
        return this.f15858a.equals(((C3839l7) obj).f15858a);
    }

    public final int hashCode() {
        return this.f15858a.hashCode();
    }

    public C3839l7(boolean z) {
        C3811j9 j9Var = new C3811j9(0);
        this.f15858a = j9Var;
        if (!this.f15859b) {
            j9Var.mo5738a();
            this.f15859b = true;
        }
        if (!this.f15859b) {
            j9Var.mo5738a();
            this.f15859b = true;
        }
    }
}
