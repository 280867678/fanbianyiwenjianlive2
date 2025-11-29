package com.coloros.ocs.base.p026a;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.coloros.ocs.base.a.e */
/* loaded from: classes6.dex */
public final class C1607e {
    /* renamed from: a */
    public static C1608a m1862a(Object obj) {
        return new C1608a(obj);
    }

    /* renamed from: a */
    public static boolean m1861a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: com.coloros.ocs.base.a.e$a */
    /* loaded from: classes6.dex */
    public static class C1608a {

        /* renamed from: a */
        private Object f932a;

        /* renamed from: b */
        private List<String> f933b;

        public C1608a(Object obj) {
            if (obj != null) {
                this.f932a = obj;
                this.f933b = new ArrayList();
                return;
            }
            throw new NullPointerException("null reference");
        }

        /* renamed from: a */
        public final C1608a m1860a(String str, Object obj) {
            List<String> list = this.f933b;
            list.add(C1605c.m1866a(str + "=" + obj));
            return this;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f932a.getClass().getSimpleName());
            sb.append('{');
            int size = this.f933b.size();
            for (int i = 0; i < size; i++) {
                sb.append(this.f933b.get(i));
                if (i < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }
}
