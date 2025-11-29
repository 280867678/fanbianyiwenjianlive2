package b.c.a.g;

import b.c.a.e.a;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;
import java.security.Key;

/* loaded from: classes.dex */
public class b extends XC_MethodHook {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f2644b;

    public b(e eVar) {
        this.f2644b = eVar;
    }

    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        Object obj = methodHookParam.thisObject;
        int intValue = ((Integer) methodHookParam.args[0]).intValue();
        Object[] objArr = methodHookParam.args;
        Key key = (Key) objArr[1];
        Object obj2 = objArr[2];
        int identityHashCode = System.identityHashCode(obj);
        a aVar = this.f2644b.f2647a.get(Integer.valueOf(identityHashCode));
        if (aVar == null) {
            aVar = new a();
        }
        aVar.f2627g = intValue;
        aVar.f2625e = key.getEncoded();
        aVar.f2626f = key.getClass().getName();
        aVar.h = (byte[]) XposedHelpers.callMethod(obj2, "getIV", new Object[0]);
        this.f2644b.f2647a.put(Integer.valueOf(identityHashCode), aVar);
    }
}
