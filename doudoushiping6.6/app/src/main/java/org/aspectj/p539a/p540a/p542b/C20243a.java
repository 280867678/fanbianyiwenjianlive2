package org.aspectj.p539a.p540a.p542b;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import org.aspectj.lang.p547a.AbstractC20305a;
import org.aspectj.lang.reflect.AbstractC20329a;
import org.aspectj.lang.reflect.AbstractC20334c;
import org.aspectj.lang.reflect.AbstractC20355x;
import org.aspectj.lang.reflect.AdviceKind;
import org.aspectj.lang.reflect.C20335d;

/* renamed from: org.aspectj.a.a.b.a */
/* loaded from: classes.dex */
public class C20243a implements AbstractC20329a {

    /* renamed from: a */
    private static final String f62489a = "org.aspectj.runtime.internal";

    /* renamed from: b */
    private final AdviceKind f62490b;

    /* renamed from: c */
    private final Method f62491c;

    /* renamed from: d */
    private AbstractC20355x f62492d;

    /* renamed from: e */
    private boolean f62493e = false;

    /* renamed from: f */
    private Type[] f62494f;

    /* renamed from: g */
    private AbstractC20334c[] f62495g;

    /* renamed from: h */
    private AbstractC20334c[] f62496h;

    /* JADX INFO: Access modifiers changed from: protected */
    public C20243a(Method method, String str, AdviceKind adviceKind) {
        this.f62490b = adviceKind;
        this.f62491c = method;
        this.f62492d = new C20259n(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public C20243a(Method method, String str, AdviceKind adviceKind, String str2) {
        this(method, str, adviceKind);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20329a
    /* renamed from: a */
    public AbstractC20334c mo7024a() {
        return C20335d.m6950a(this.f62491c.getDeclaringClass());
    }

    @Override // org.aspectj.lang.reflect.AbstractC20329a
    /* renamed from: b */
    public Type[] mo7023b() {
        if (this.f62494f == null) {
            Type[] genericParameterTypes = this.f62491c.getGenericParameterTypes();
            int i = 0;
            int i2 = 0;
            for (Type type : genericParameterTypes) {
                if ((type instanceof Class) && ((Class) type).getPackage().getName().equals(f62489a)) {
                    i2++;
                }
            }
            this.f62494f = new Type[genericParameterTypes.length - i2];
            while (true) {
                Type[] typeArr = this.f62494f;
                if (i >= typeArr.length) {
                    break;
                }
                if (genericParameterTypes[i] instanceof Class) {
                    typeArr[i] = C20335d.m6950a((Class) genericParameterTypes[i]);
                } else {
                    typeArr[i] = genericParameterTypes[i];
                }
                i++;
            }
        }
        return this.f62494f;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20329a
    /* renamed from: c */
    public AbstractC20334c<?>[] mo7022c() {
        if (this.f62495g == null) {
            Class<?>[] parameterTypes = this.f62491c.getParameterTypes();
            int i = 0;
            int i2 = 0;
            for (Class<?> cls : parameterTypes) {
                if (cls.getPackage().getName().equals(f62489a)) {
                    i2++;
                }
            }
            this.f62495g = new AbstractC20334c[parameterTypes.length - i2];
            while (true) {
                AbstractC20334c[] cVarArr = this.f62495g;
                if (i >= cVarArr.length) {
                    break;
                }
                cVarArr[i] = C20335d.m6950a(parameterTypes[i]);
                i++;
            }
        }
        return this.f62495g;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20329a
    /* renamed from: d */
    public AbstractC20334c<?>[] mo7021d() {
        if (this.f62496h == null) {
            Class<?>[] exceptionTypes = this.f62491c.getExceptionTypes();
            this.f62496h = new AbstractC20334c[exceptionTypes.length];
            for (int i = 0; i < exceptionTypes.length; i++) {
                this.f62496h[i] = C20335d.m6950a(exceptionTypes[i]);
            }
        }
        return this.f62496h;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20329a
    /* renamed from: e */
    public AdviceKind mo7020e() {
        return this.f62490b;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20329a
    /* renamed from: f */
    public String mo7019f() {
        String name = this.f62491c.getName();
        if (!name.startsWith("ajc$")) {
            return name;
        }
        AbstractC20305a aVar = (AbstractC20305a) this.f62491c.getAnnotation(AbstractC20305a.class);
        return aVar != null ? aVar.m7098a() : "";
    }

    @Override // org.aspectj.lang.reflect.AbstractC20329a
    /* renamed from: g */
    public AbstractC20355x mo7018g() {
        return this.f62492d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a6, code lost:
        if (r10 != 3) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.p539a.p540a.p542b.C20243a.toString():java.lang.String");
    }

    /* renamed from: org.aspectj.a.a.b.a$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C202441 {

        /* renamed from: a */
        static final /* synthetic */ int[] f62497a = new int[AdviceKind.values().length];

        static {
            try {
                f62497a[AdviceKind.AFTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62497a[AdviceKind.AFTER_RETURNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62497a[AdviceKind.AFTER_THROWING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62497a[AdviceKind.AROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f62497a[AdviceKind.BEFORE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }
}
