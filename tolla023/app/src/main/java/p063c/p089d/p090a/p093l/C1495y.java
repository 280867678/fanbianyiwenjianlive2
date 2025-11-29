package p063c.p089d.p090a.p093l;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.pro.C6889d;
import java.lang.reflect.Method;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: c.d.a.l.y */
/* loaded from: classes.dex */
public final class C1495y {

    /* renamed from: a */
    public static final C1496a f6883a = new C1496a(null);

    /* renamed from: b */
    private static SharedPreferences f6884b;

    /* renamed from: c.d.a.l.y$a */
    /* loaded from: classes.dex */
    public static final class C1496a {
        private C1496a() {
        }

        public /* synthetic */ C1496a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final Object m21627a(String str, Object obj) {
            if (obj instanceof String) {
                SharedPreferences m21626b = m21626b();
                C7603l.m1982c(m21626b);
                return m21626b.getString(str, (String) obj);
            } else if (obj instanceof Integer) {
                SharedPreferences m21626b2 = m21626b();
                C7603l.m1982c(m21626b2);
                Integer num = (Integer) obj;
                C7603l.m1982c(num);
                return Integer.valueOf(m21626b2.getInt(str, num.intValue()));
            } else if (obj instanceof Boolean) {
                SharedPreferences m21626b3 = m21626b();
                C7603l.m1982c(m21626b3);
                Boolean bool = (Boolean) obj;
                C7603l.m1982c(bool);
                return Boolean.valueOf(m21626b3.getBoolean(str, bool.booleanValue()));
            } else if (obj instanceof Float) {
                SharedPreferences m21626b4 = m21626b();
                C7603l.m1982c(m21626b4);
                Float f = (Float) obj;
                C7603l.m1982c(f);
                return Float.valueOf(m21626b4.getFloat(str, f.floatValue()));
            } else if (!(obj instanceof Long)) {
                return "";
            } else {
                SharedPreferences m21626b5 = m21626b();
                C7603l.m1982c(m21626b5);
                Long l = (Long) obj;
                C7603l.m1982c(l);
                return Long.valueOf(m21626b5.getLong(str, l.longValue()));
            }
        }

        /* renamed from: b */
        public final SharedPreferences m21626b() {
            return C1495y.f6884b;
        }

        /* renamed from: c */
        public final SharedPreferences m21625c(Context context) {
            C7603l.m1980e(context, C6889d.f27219R);
            if (m21626b() == null) {
                m21623e(context.getSharedPreferences("MySms", 0));
            }
            return m21626b();
        }

        /* renamed from: d */
        public final SharedPreferences.Editor m21624d(String str, Object obj) {
            String valueOf;
            SharedPreferences m21626b = m21626b();
            C7603l.m1982c(m21626b);
            SharedPreferences.Editor edit = m21626b.edit();
            if (!(obj instanceof String)) {
                if (obj instanceof Integer) {
                    edit.putInt(str, ((Number) obj).intValue());
                } else if (obj instanceof Boolean) {
                    edit.putBoolean(str, ((Boolean) obj).booleanValue());
                } else if (obj instanceof Float) {
                    edit.putFloat(str, ((Number) obj).floatValue());
                } else if (obj instanceof Long) {
                    edit.putLong(str, ((Number) obj).longValue());
                } else {
                    valueOf = String.valueOf(obj);
                }
                C1497b c1497b = C1497b.f6885a;
                C7603l.m1981d(edit, "editor");
                c1497b.m21622a(edit);
                return edit;
            }
            valueOf = (String) obj;
            edit.putString(str, valueOf);
            C1497b c1497b2 = C1497b.f6885a;
            C7603l.m1981d(edit, "editor");
            c1497b2.m21622a(edit);
            return edit;
        }

        /* renamed from: e */
        public final void m21623e(SharedPreferences sharedPreferences) {
            C1495y.f6884b = sharedPreferences;
        }
    }

    /* renamed from: c.d.a.l.y$b */
    /* loaded from: classes.dex */
    public static final class C1497b {

        /* renamed from: a */
        public static final C1497b f6885a;

        /* renamed from: b */
        private static final Method f6886b;

        static {
            C1497b c1497b = new C1497b();
            f6885a = c1497b;
            f6886b = c1497b.m21621b();
        }

        private C1497b() {
        }

        /* renamed from: b */
        private final Method m21621b() {
            try {
                return SharedPreferences.Editor.class.getMethod("apply", new Class[0]);
            } catch (NoSuchMethodException unused) {
                return null;
            }
        }

        /* renamed from: a */
        public final void m21622a(SharedPreferences.Editor editor) {
            C7603l.m1980e(editor, "editor");
            try {
                Method method = f6886b;
                if (method != null) {
                    method.invoke(editor, new Object[0]);
                    return;
                }
            } catch (Exception unused) {
                C1487q.m21656a("此处报错请求处理.");
            }
            editor.commit();
        }
    }

    /* renamed from: c */
    public static final Object m21629c(String str, Object obj) {
        return f6883a.m21627a(str, obj);
    }

    /* renamed from: d */
    public static final SharedPreferences.Editor m21628d(String str, Object obj) {
        return f6883a.m21624d(str, obj);
    }
}
