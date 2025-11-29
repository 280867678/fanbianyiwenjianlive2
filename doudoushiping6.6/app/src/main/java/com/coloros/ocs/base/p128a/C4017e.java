package com.coloros.ocs.base.p128a;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.coloros.ocs.base.a.e */
/* loaded from: classes2.dex */
public final class C4017e {
    /* renamed from: a */
    public static C4018a m57123a(Object obj) {
        return new C4018a(obj);
    }

    /* renamed from: a */
    public static boolean m57122a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: com.coloros.ocs.base.a.e$a */
    /* loaded from: classes2.dex */
    public static class C4018a {

        /* renamed from: a */
        private Object f11730a;

        /* renamed from: b */
        private List<String> f11731b;

        public C4018a(Object obj) {
            if (obj != null) {
                this.f11730a = obj;
                this.f11731b = new ArrayList();
                return;
            }
            throw new NullPointerException("null reference");
        }

        /* renamed from: a */
        public final C4018a m57121a(String str, Object obj) {
            List<String> list = this.f11731b;
            list.add(C4015c.m57127a(str + "=" + obj));
            return this;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f11730a.getClass().getSimpleName());
            sb.append('{');
            int size = this.f11731b.size();
            for (int i = 0; i < size; i++) {
                sb.append(this.f11731b.get(i));
                if (i < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }
}
