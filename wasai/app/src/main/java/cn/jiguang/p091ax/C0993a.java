package cn.jiguang.p091ax;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.p092ay.C0999c;
import cn.jiguang.p093az.C1001b;
import cn.jiguang.p095ba.C1020e;
import cn.jiguang.p095ba.C1021f;
import cn.jiguang.p095ba.C1025j;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: cn.jiguang.ax.a */
/* loaded from: classes.dex */
public class C0993a {

    /* renamed from: a */
    private static Map<Integer, Bundle> f5444a = new ConcurrentHashMap();

    static {
        m20593a();
    }

    /* renamed from: a */
    public static File m20591a(Context context, int i) {
        try {
            return m20588a(context, m20587b(context, i), true);
        } catch (Throwable th) {
            C1001b.m20544e("PH", "getIIf error:" + th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static File m20588a(Context context, C0999c cVar, boolean z) {
        File a;
        if (cVar == null) {
            return null;
        }
        try {
            a = C0994b.m20585a(context, cVar.f5497s, cVar.f5491m, cVar.f5493o);
            C1001b.m20547b("PH", "pF:" + a);
        } catch (Throwable th) {
            C1001b.m20547b("PH", "gIF error:" + th.getMessage());
        }
        if (C0994b.m20584a(a, cVar, z)) {
            return a;
        }
        return null;
    }

    /* renamed from: a */
    public static String m20592a(int i, int i2) {
        String str;
        switch (i2) {
            case 0:
                str = "ic";
                break;
            case 1:
                str = "if";
                break;
            case 2:
                str = "iff";
                break;
            case 3:
                str = "dc";
                break;
            case 4:
                str = JThirdPlatFormInterface.KEY_CODE;
                break;
            default:
                C1001b.m20544e("PH", "unkown type:" + i2);
                return "";
        }
        return f5444a.containsKey(Integer.valueOf(i)) ? f5444a.get(Integer.valueOf(i)).getString(str) : "";
    }

    /* renamed from: a */
    private static void m20593a() {
        try {
            C1001b.m20547b("PH", "[loadPinfo]");
            f5444a.putAll(C1021f.m20449a());
            Bundle bundle = new Bundle();
            bundle.putInt("pid", 1);
            bundle.putString(JThirdPlatFormInterface.KEY_CODE, C1021f.m20446b() + "");
            bundle.putString("ic", C1025j.m20424a("Y24ucC5qaWd1YW5nLkpDb3JlSGVscGVy"));
            Class<?> cls = Class.forName(C1025j.m20424a("Y24uamlndWFuZy5pbnRlcm5hbC5KQ29yZUludGVybmFsSGVscGVy"));
            bundle.putString("if", cls.getCanonicalName());
            Field[] declaredFields = cls.getDeclaredFields();
            int length = declaredFields.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Field field = declaredFields[i];
                Class<?> type = field.getType();
                if (type.getCanonicalName().equals(C1025j.m20424a("Y24uamlndWFuZy5pbnRlcm5hbC5KQ29yZUhlbHBlckFjdGlvbg"))) {
                    C1001b.m20547b("PH", "find filed name:" + field.getName());
                    bundle.putString("iff", field.getName());
                    break;
                }
                i++;
            }
            bundle.putString("dc", C1025j.m20424a("Y24ucC5qaWd1YW5nLkpDb3JlQ2xhc3NMb2FkZXI"));
            f5444a.put(1, bundle);
            C1001b.m20547b("PH", "[loadPinfo] end:" + f5444a);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m20590a(Context context, int i, String str, boolean z) {
        C1020e.m20450a(context, i, "use", str, z);
    }

    /* renamed from: a */
    public static void m20589a(Context context, C0999c cVar) {
        try {
            C1001b.m20547b("PH", "clearPlugin...");
            C1020e.m20450a(context, cVar.f5491m, "use", "", false);
            File a = C0994b.m20585a(context, cVar.f5497s, cVar.f5491m, cVar.f5493o);
            if (a.exists()) {
                a.delete();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static C0999c m20587b(Context context, int i) {
        return C0999c.m20553a(C1020e.m20451a(context, i, "use"));
    }
}
