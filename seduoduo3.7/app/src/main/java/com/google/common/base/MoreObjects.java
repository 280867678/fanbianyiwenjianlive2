package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.util.Arrays;

@GwtCompatible
/* loaded from: classes.dex */
public final class MoreObjects {

    /* loaded from: classes.dex */
    public static final class ToStringHelper {

        /* renamed from: a */
        public final String f24442a;

        /* renamed from: b */
        public final ValueHolder f24443b;

        /* renamed from: c */
        public ValueHolder f24444c;

        /* renamed from: d */
        public boolean f24445d;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public static final class ValueHolder {

            /* renamed from: a */
            public String f24446a;

            /* renamed from: b */
            public Object f24447b;

            /* renamed from: c */
            public ValueHolder f24448c;

            public ValueHolder() {
            }
        }

        /* renamed from: a */
        public ToStringHelper m19055a(String str, Object obj) {
            m19053b(str, obj);
            return this;
        }

        /* renamed from: b */
        public ToStringHelper m19054b(Object obj) {
            m19059a(obj);
            return this;
        }

        public String toString() {
            boolean z = this.f24445d;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.f24442a);
            sb.append('{');
            String str = "";
            for (ValueHolder valueHolder = this.f24443b.f24448c; valueHolder != null; valueHolder = valueHolder.f24448c) {
                Object obj = valueHolder.f24447b;
                if (!z || obj != null) {
                    sb.append(str);
                    String str2 = valueHolder.f24446a;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String deepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                    }
                    str = ", ";
                }
            }
            sb.append('}');
            return sb.toString();
        }

        public ToStringHelper(String str) {
            this.f24443b = new ValueHolder();
            this.f24444c = this.f24443b;
            this.f24445d = false;
            Preconditions.m19035a(str);
            this.f24442a = str;
        }

        /* renamed from: a */
        public ToStringHelper m19058a(String str, double d) {
            m19053b(str, String.valueOf(d));
            return this;
        }

        /* renamed from: b */
        public final ToStringHelper m19053b(String str, Object obj) {
            ValueHolder a = m19060a();
            a.f24447b = obj;
            Preconditions.m19035a(str);
            a.f24446a = str;
            return this;
        }

        /* renamed from: a */
        public ToStringHelper m19057a(String str, int i) {
            m19053b(str, String.valueOf(i));
            return this;
        }

        /* renamed from: a */
        public ToStringHelper m19056a(String str, long j) {
            m19053b(str, String.valueOf(j));
            return this;
        }

        /* renamed from: a */
        public final ValueHolder m19060a() {
            ValueHolder valueHolder = new ValueHolder();
            this.f24444c.f24448c = valueHolder;
            this.f24444c = valueHolder;
            return valueHolder;
        }

        /* renamed from: a */
        public final ToStringHelper m19059a(Object obj) {
            m19060a().f24447b = obj;
            return this;
        }
    }

    /* renamed from: a */
    public static <T> T m19061a(T t, T t2) {
        if (t != null) {
            return t;
        }
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException("Both parameters are null");
    }

    /* renamed from: a */
    public static ToStringHelper m19062a(Object obj) {
        return new ToStringHelper(obj.getClass().getSimpleName());
    }

    /* renamed from: a */
    public static ToStringHelper m19063a(Class<?> cls) {
        return new ToStringHelper(cls.getSimpleName());
    }
}
