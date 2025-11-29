package b.b.b;

import java.math.BigInteger;

/* loaded from: classes.dex */
public final class q extends l {

    /* renamed from: b  reason: collision with root package name */
    public static final Class<?>[] f2429b = {Integer.TYPE, Long.TYPE, Short.TYPE, Float.TYPE, Double.TYPE, Byte.TYPE, Boolean.TYPE, Character.TYPE, Integer.class, Long.class, Short.class, Float.class, Double.class, Byte.class, Boolean.class, Character.class};

    /* renamed from: a  reason: collision with root package name */
    public Object f2430a;

    public q(Boolean bool) {
        e(bool);
    }

    public q(Number number) {
        e(number);
    }

    public q(String str) {
        e(str);
    }

    public static boolean d(q qVar) {
        Object obj = qVar.f2430a;
        if (obj instanceof Number) {
            Number number = (Number) obj;
            if ((number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
                return true;
            }
        }
        return false;
    }

    public boolean a() {
        Object obj = this.f2430a;
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(c());
    }

    public Number b() {
        Object obj = this.f2430a;
        return obj instanceof String ? new b.b.b.w.q((String) this.f2430a) : (Number) obj;
    }

    public String c() {
        Object obj = this.f2430a;
        if (obj instanceof Number) {
            return b().toString();
        }
        return obj instanceof Boolean ? ((Boolean) obj).toString() : (String) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(java.lang.Object r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof java.lang.Character
            if (r0 == 0) goto L_0x000f
            java.lang.Character r8 = (java.lang.Character) r8
            char r8 = r8.charValue()
            java.lang.String r8 = java.lang.String.valueOf(r8)
            goto L_0x0039
        L_0x000f:
            boolean r0 = r8 instanceof java.lang.Number
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x0036
            boolean r0 = r8 instanceof java.lang.String
            if (r0 == 0) goto L_0x001a
            goto L_0x002c
        L_0x001a:
            java.lang.Class r0 = r8.getClass()
            java.lang.Class<?>[] r3 = b.b.b.q.f2429b
            int r4 = r3.length
            r5 = 0
        L_0x0022:
            if (r5 >= r4) goto L_0x0031
            r6 = r3[r5]
            boolean r6 = r6.isAssignableFrom(r0)
            if (r6 == 0) goto L_0x002e
        L_0x002c:
            r0 = 1
            goto L_0x0032
        L_0x002e:
            int r5 = r5 + 1
            goto L_0x0022
        L_0x0031:
            r0 = 0
        L_0x0032:
            if (r0 == 0) goto L_0x0035
            goto L_0x0036
        L_0x0035:
            r1 = 0
        L_0x0036:
            b.b.a.a.a.h(r1)
        L_0x0039:
            r7.f2430a = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.b.q.e(java.lang.Object):void");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        if (this.f2430a == null) {
            return qVar.f2430a == null;
        }
        if (d(this) && d(qVar)) {
            return b().longValue() == qVar.b().longValue();
        }
        Object obj2 = this.f2430a;
        if (!(obj2 instanceof Number) || !(qVar.f2430a instanceof Number)) {
            return obj2.equals(qVar.f2430a);
        }
        double doubleValue = b().doubleValue();
        double doubleValue2 = qVar.b().doubleValue();
        if (doubleValue != doubleValue2) {
            return Double.isNaN(doubleValue) && Double.isNaN(doubleValue2);
        }
        return true;
    }

    public int hashCode() {
        long doubleToLongBits;
        if (this.f2430a == null) {
            return 31;
        }
        if (d(this)) {
            doubleToLongBits = b().longValue();
        } else {
            Object obj = this.f2430a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(b().doubleValue());
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }
}
