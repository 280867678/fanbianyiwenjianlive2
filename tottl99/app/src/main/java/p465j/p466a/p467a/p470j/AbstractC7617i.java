package p465j.p466a.p467a.p470j;

import java.util.Date;
import java.util.List;
import p465j.p466a.p467a.C7591d;
import p465j.p466a.p467a.C7594g;
import p465j.p466a.p467a.p469i.C7603d;

/* renamed from: j.a.a.j.i */
/* loaded from: classes2.dex */
public interface AbstractC7617i {

    /* renamed from: j.a.a.j.i$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC7618a implements AbstractC7617i {

        /* renamed from: b */
        protected final Object f27565b;

        /* renamed from: a */
        protected final boolean f27564a = true;

        /* renamed from: c */
        protected final Object[] f27566c = null;

        public AbstractC7618a(Object obj) {
            this.f27565b = obj;
        }

        @Override // p465j.p466a.p467a.p470j.AbstractC7617i
        /* renamed from: a */
        public void mo26241a(List<Object> list) {
            if (this.f27564a) {
                list.add(this.f27565b);
                return;
            }
            Object[] objArr = this.f27566c;
            if (objArr == null) {
                return;
            }
            for (Object obj : objArr) {
                list.add(obj);
            }
        }
    }

    /* renamed from: j.a.a.j.i$b */
    /* loaded from: classes2.dex */
    public static class C7619b extends AbstractC7618a {

        /* renamed from: d */
        public final C7594g f27567d;

        /* renamed from: e */
        public final String f27568e;

        public C7619b(C7594g c7594g, String str, Object obj) {
            super(m32400c(c7594g, obj));
            this.f27567d = c7594g;
            this.f27568e = str;
        }

        /* renamed from: c */
        private static Object m32400c(C7594g c7594g, Object obj) {
            if (obj == null || !obj.getClass().isArray()) {
                Class<?> cls = c7594g.f27494b;
                if (cls == Date.class) {
                    if (obj instanceof Date) {
                        return Long.valueOf(((Date) obj).getTime());
                    }
                    if (obj instanceof Long) {
                        return obj;
                    }
                    throw new C7591d("Illegal date value: expected java.util.Date or Long for value " + obj);
                }
                if (cls == Boolean.TYPE || cls == Boolean.class) {
                    if (obj instanceof Boolean) {
                        return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
                    }
                    if (obj instanceof Number) {
                        int intValue = ((Number) obj).intValue();
                        if (intValue != 0 && intValue != 1) {
                            throw new C7591d("Illegal boolean value: numbers must be 0 or 1, but was " + obj);
                        }
                    } else if (obj instanceof String) {
                        String str = (String) obj;
                        if ("TRUE".equalsIgnoreCase(str)) {
                            return 1;
                        }
                        if ("FALSE".equalsIgnoreCase(str)) {
                            return 0;
                        }
                        throw new C7591d("Illegal boolean value: Strings must be \"TRUE\" or \"FALSE\" (case insensitive), but was " + obj);
                    }
                }
                return obj;
            }
            throw new C7591d("Illegal value: found array, but simple object required");
        }

        @Override // p465j.p466a.p467a.p470j.AbstractC7617i
        /* renamed from: b */
        public void mo26242b(StringBuilder sb, String str) {
            C7603d.m32362f(sb, str, this.f27567d).append(this.f27568e);
        }
    }

    /* renamed from: a */
    void mo26241a(List<Object> list);

    /* renamed from: b */
    void mo26242b(StringBuilder sb, String str);
}
