package com.coloros.ocs.base.a;

import com.j256.ormlite.stmt.query.SimpleComparison;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class e {
    public static a a(Object obj) {
        return new a(obj);
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private Object f459a;

        /* renamed from: b  reason: collision with root package name */
        private List<String> f460b;

        public a(Object obj) {
            if (obj != null) {
                this.f459a = obj;
                this.f460b = new ArrayList();
                return;
            }
            throw new NullPointerException("null reference");
        }

        public final a a(String str, Object obj) {
            List<String> list = this.f460b;
            String str2 = str + SimpleComparison.EQUAL_TO_OPERATION + obj;
            c.a(str2);
            list.add(str2);
            return this;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f459a.getClass().getSimpleName());
            sb.append('{');
            int size = this.f460b.size();
            for (int i = 0; i < size; i++) {
                sb.append(this.f460b.get(i));
                if (i < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }
}
