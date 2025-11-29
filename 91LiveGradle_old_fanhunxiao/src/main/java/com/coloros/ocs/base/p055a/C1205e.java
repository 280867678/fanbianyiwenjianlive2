package com.coloros.ocs.base.p055a;

import com.j256.ormlite.stmt.query.SimpleComparison;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.coloros.ocs.base.a.e */
public final class C1205e {
    /* renamed from: a */
    public static C1206a m1600a(Object obj) {
        return new C1206a(obj);
    }

    /* renamed from: a */
    public static boolean m1601a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: com.coloros.ocs.base.a.e$a */
    public static class C1206a {

        /* renamed from: a */
        private Object f1247a;

        /* renamed from: b */
        private List<String> f1248b;

        public C1206a(Object obj) {
            if (obj != null) {
                this.f1247a = obj;
                this.f1248b = new ArrayList();
                return;
            }
            throw new NullPointerException("null reference");
        }

        /* renamed from: a */
        public final C1206a mo21806a(String str, Object obj) {
            List<String> list = this.f1248b;
            String str2 = str + SimpleComparison.EQUAL_TO_OPERATION + obj;
            C1204c.m1598a(str2);
            list.add(str2);
            return this;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f1247a.getClass().getSimpleName());
            sb.append('{');
            int size = this.f1248b.size();
            for (int i = 0; i < size; i++) {
                sb.append(this.f1248b.get(i));
                if (i < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }
}
