package p462j.p463a.p464a.p467j;

import java.util.Date;
import java.util.List;
import p462j.p463a.p464a.C7618d;
import p462j.p463a.p464a.C7621g;
import p462j.p463a.p464a.p466i.C7630d;

/* renamed from: j.a.a.j.i */
/* loaded from: classes2.dex */
public interface AbstractC7644i {

    /* renamed from: j.a.a.j.i$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC7645a implements AbstractC7644i {

        /* renamed from: b */
        protected final Object f30414b;

        /* renamed from: a */
        protected final boolean f30413a = true;

        /* renamed from: c */
        protected final Object[] f30415c = null;

        public AbstractC7645a(Object obj) {
            this.f30414b = obj;
        }

        @Override // p462j.p463a.p464a.p467j.AbstractC7644i
        /* renamed from: a */
        public void mo379a(List<Object> list) {
            if (this.f30413a) {
                list.add(this.f30414b);
                return;
            }
            Object[] objArr = this.f30415c;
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
    public static class C7646b extends AbstractC7645a {

        /* renamed from: d */
        public final C7621g f30416d;

        /* renamed from: e */
        public final String f30417e;

        public C7646b(C7621g c7621g, String str, Object obj) {
            super(m377c(c7621g, obj));
            this.f30416d = c7621g;
            this.f30417e = str;
        }

        /* renamed from: c */
        private static Object m377c(C7621g c7621g, Object obj) {
            if (obj == null || !obj.getClass().isArray()) {
                Class<?> cls = c7621g.f30343b;
                if (cls == Date.class) {
                    if (obj instanceof Date) {
                        return Long.valueOf(((Date) obj).getTime());
                    }
                    if (obj instanceof Long) {
                        return obj;
                    }
                    throw new C7618d("Illegal date value: expected java.util.Date or Long for value " + obj);
                }
                if (cls == Boolean.TYPE || cls == Boolean.class) {
                    if (obj instanceof Boolean) {
                        return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
                    }
                    if (obj instanceof Number) {
                        int intValue = ((Number) obj).intValue();
                        if (intValue != 0 && intValue != 1) {
                            throw new C7618d("Illegal boolean value: numbers must be 0 or 1, but was " + obj);
                        }
                    } else if (obj instanceof String) {
                        String str = (String) obj;
                        if ("TRUE".equalsIgnoreCase(str)) {
                            return 1;
                        }
                        if ("FALSE".equalsIgnoreCase(str)) {
                            return 0;
                        }
                        throw new C7618d("Illegal boolean value: Strings must be \"TRUE\" or \"FALSE\" (case insensitive), but was " + obj);
                    }
                }
                return obj;
            }
            throw new C7618d("Illegal value: found array, but simple object required");
        }

        @Override // p462j.p463a.p464a.p467j.AbstractC7644i
        /* renamed from: b */
        public void mo378b(StringBuilder sb, String str) {
            C7630d.m412f(sb, str, this.f30416d).append(this.f30417e);
        }
    }

    /* renamed from: a */
    void mo379a(List<Object> list);

    /* renamed from: b */
    void mo378b(StringBuilder sb, String str);
}
