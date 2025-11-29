package f.b.c;

import f.b.a.a;
import java.util.Map;

/* compiled from: SwitchConfigUtil.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private static a f11475a;

    public static void a(a aVar) {
        if (aVar != null) {
            f11475a = aVar;
        }
    }

    public static Map<String, String> a(String str) {
        a aVar = f11475a;
        if (aVar != null) {
            return aVar.a(str);
        }
        e.e("mtopsdk.SwitchConfigUtil", "[getSwitchConfigByGroupName] MtopConfigListener is null");
        return null;
    }
}
