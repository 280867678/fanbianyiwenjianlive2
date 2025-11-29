package e.e.a.a.c;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class c {

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public Object f8622a;

        /* renamed from: b  reason: collision with root package name */
        public List<String> f8623b;

        public a(Object obj) {
            if (obj != null) {
                this.f8622a = obj;
                this.f8623b = new ArrayList();
                return;
            }
            throw new NullPointerException("null reference");
        }

        public final a a(String str, Object obj) {
            List<String> list = this.f8623b;
            String str2 = str + "=" + obj;
            b.a(str2);
            list.add(str2);
            return this;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f8622a.getClass().getSimpleName());
            sb.append('{');
            int size = this.f8623b.size();
            for (int i2 = 0; i2 < size; i2++) {
                sb.append(this.f8623b.get(i2));
                if (i2 < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    public static a a(Object obj) {
        return new a(obj);
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
