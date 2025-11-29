package p067e.p119e.p120a.p121a.p122c;

import java.util.ArrayList;
import java.util.List;

/* renamed from: e.e.a.a.c.c */
/* loaded from: classes.dex */
public final class C4265c {

    /* renamed from: e.e.a.a.c.c$a */
    /* loaded from: classes.dex */
    public static class C4266a {

        /* renamed from: a */
        public Object f13086a;

        /* renamed from: b */
        public List<String> f13087b;

        public C4266a(Object obj) {
            if (obj != null) {
                this.f13086a = obj;
                this.f13087b = new ArrayList();
                return;
            }
            throw new NullPointerException("null reference");
        }

        /* renamed from: a */
        public final C4266a m9327a(String str, Object obj) {
            List<String> list = this.f13087b;
            String str2 = str + "=" + obj;
            C4264b.m9331a(str2);
            list.add(str2);
            return this;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f13086a.getClass().getSimpleName());
            sb.append('{');
            int size = this.f13087b.size();
            for (int i = 0; i < size; i++) {
                sb.append(this.f13087b.get(i));
                if (i < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    /* renamed from: a */
    public static C4266a m9329a(Object obj) {
        return new C4266a(obj);
    }

    /* renamed from: a */
    public static boolean m9328a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
