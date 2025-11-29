package p063c.p089d.p090a.p093l;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.pro.C6520d;
import java.lang.reflect.Method;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: c.d.a.l.w */
/* loaded from: classes.dex */
public final class C1460w {

    /* renamed from: a */
    public static final C1461a f6870a = new C1461a(null);

    /* renamed from: b */
    private static SharedPreferences f6871b;

    /* renamed from: c.d.a.l.w$a */
    /* loaded from: classes.dex */
    public static final class C1461a {
        private C1461a() {
        }

        public /* synthetic */ C1461a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final Object mo6778a(String str, Object obj) {
            if (obj instanceof String) {
                SharedPreferences mo6779b = mo6779b();
                C7234l.m30615c(mo6779b);
                return mo6779b.getString(str, (String) obj);
            } else if (obj instanceof Integer) {
                SharedPreferences mo6779b2 = mo6779b();
                C7234l.m30615c(mo6779b2);
                Integer num = (Integer) obj;
                C7234l.m30615c(num);
                return Integer.valueOf(mo6779b2.getInt(str, num.intValue()));
            } else if (obj instanceof Boolean) {
                SharedPreferences mo6779b3 = mo6779b();
                C7234l.m30615c(mo6779b3);
                Boolean bool = (Boolean) obj;
                C7234l.m30615c(bool);
                return Boolean.valueOf(mo6779b3.getBoolean(str, bool.booleanValue()));
            } else if (obj instanceof Float) {
                SharedPreferences mo6779b4 = mo6779b();
                C7234l.m30615c(mo6779b4);
                Float f = (Float) obj;
                C7234l.m30615c(f);
                return Float.valueOf(mo6779b4.getFloat(str, f.floatValue()));
            } else if (!(obj instanceof Long)) {
                return "";
            } else {
                SharedPreferences mo6779b5 = mo6779b();
                C7234l.m30615c(mo6779b5);
                Long l = (Long) obj;
                C7234l.m30615c(l);
                return Long.valueOf(mo6779b5.getLong(str, l.longValue()));
            }
        }

        /* renamed from: b */
        public final SharedPreferences mo6779b() {
            return C1460w.f6871b;
        }

        /* renamed from: c */
        public final SharedPreferences mo6780c(Context context) {
            C7234l.m30617e(context, C6520d.f24300R);
            if (mo6779b() == null) {
                mo6782e(context.getSharedPreferences("MySms", 0));
            }
            return mo6779b();
        }

        /* renamed from: d */
        public final SharedPreferences.Editor mo6781d(String str, Object obj) {
            String valueOf;
            SharedPreferences mo6779b = mo6779b();
            C7234l.m30615c(mo6779b);
            SharedPreferences.Editor edit = mo6779b.edit();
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
                C1462b c1462b = C1462b.f6872a;
                C7234l.m30616d(edit, "editor");
                c1462b.mo6783a(edit);
                return edit;
            }
            valueOf = (String) obj;
            edit.putString(str, valueOf);
            C1462b c1462b2 = C1462b.f6872a;
            C7234l.m30616d(edit, "editor");
            c1462b2.mo6783a(edit);
            return edit;
        }

        /* renamed from: e */
        public final void mo6782e(SharedPreferences sharedPreferences) {
            C1460w.f6871b = sharedPreferences;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.d.a.l.w$b */
    /* loaded from: classes.dex */
    public static final class C1462b {

        /* renamed from: a */
        public static final C1462b f6872a;

        /* renamed from: b */
        private static final Method f6873b;

        static {
            C1462b c1462b = new C1462b();
            f6872a = c1462b;
            f6873b = c1462b.m7435b();
        }

        private C1462b() {
        }

        /* renamed from: b */
        private final Method m7435b() {
            try {
                return SharedPreferences.Editor.class.getMethod("apply", new Class[0]);
            } catch (NoSuchMethodException unused) {
                return null;
            }
        }

        /* renamed from: a */
        public final void mo6783a(SharedPreferences.Editor editor) {
            C7234l.m30617e(editor, "editor");
            try {
                Method method = f6873b;
                if (method != null) {
                    method.invoke(editor, new Object[0]);
                    return;
                }
            } catch (Exception unused) {
                C1453p.m7403a("此处报错请求处理.");
            }
            editor.commit();
        }
    }

    /* renamed from: c */
    public static final Object m7428c(String str, Object obj) {
        return f6870a.mo6778a(str, obj);
    }

    /* renamed from: d */
    public static final SharedPreferences.Editor m7429d(String str, Object obj) {
        return f6870a.mo6781d(str, obj);
    }
}
