package p468j.p469a.p470a.p473j;

import java.util.Date;
import java.util.List;
import p468j.p469a.p470a.C7984d;
import p468j.p469a.p470a.C7987g;
import p468j.p469a.p470a.p472i.C7996d;

/* renamed from: j.a.a.j.i */
/* loaded from: classes2.dex */
public interface AbstractC8010i {

    /* renamed from: j.a.a.j.i$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC8011a implements AbstractC8010i {

        /* renamed from: b */
        protected final Object f31286b;

        /* renamed from: a */
        protected final boolean f31285a = true;

        /* renamed from: c */
        protected final Object[] f31287c = null;

        public AbstractC8011a(Object obj) {
            this.f31286b = obj;
        }

        @Override // p468j.p469a.p470a.p473j.AbstractC8010i
        /* renamed from: a */
        public void mo411a(List<Object> list) {
            if (this.f31285a) {
                list.add(this.f31286b);
                return;
            }
            Object[] objArr = this.f31287c;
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
    public static class C8012b extends AbstractC8011a {

        /* renamed from: d */
        public final C7987g f31288d;

        /* renamed from: e */
        public final String f31289e;

        public C8012b(C7987g c7987g, String str, Object obj) {
            super(m409c(c7987g, obj));
            this.f31288d = c7987g;
            this.f31289e = str;
        }

        /* renamed from: c */
        private static Object m409c(C7987g c7987g, Object obj) {
            if (obj == null || !obj.getClass().isArray()) {
                Class<?> cls = c7987g.f31215b;
                if (cls == Date.class) {
                    if (obj instanceof Date) {
                        return Long.valueOf(((Date) obj).getTime());
                    }
                    if (obj instanceof Long) {
                        return obj;
                    }
                    throw new C7984d("Illegal date value: expected java.util.Date or Long for value " + obj);
                }
                if (cls == Boolean.TYPE || cls == Boolean.class) {
                    if (obj instanceof Boolean) {
                        return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
                    }
                    if (obj instanceof Number) {
                        int intValue = ((Number) obj).intValue();
                        if (intValue != 0 && intValue != 1) {
                            throw new C7984d("Illegal boolean value: numbers must be 0 or 1, but was " + obj);
                        }
                    } else if (obj instanceof String) {
                        String str = (String) obj;
                        if ("TRUE".equalsIgnoreCase(str)) {
                            return 1;
                        }
                        if ("FALSE".equalsIgnoreCase(str)) {
                            return 0;
                        }
                        throw new C7984d("Illegal boolean value: Strings must be \"TRUE\" or \"FALSE\" (case insensitive), but was " + obj);
                    }
                }
                return obj;
            }
            throw new C7984d("Illegal value: found array, but simple object required");
        }

        @Override // p468j.p469a.p470a.p473j.AbstractC8010i
        /* renamed from: b */
        public void mo410b(StringBuilder sb, String str) {
            C7996d.m444f(sb, str, this.f31288d).append(this.f31289e);
        }
    }

    /* renamed from: a */
    void mo411a(List<Object> list);

    /* renamed from: b */
    void mo410b(StringBuilder sb, String str);
}
