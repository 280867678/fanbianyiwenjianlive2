package b.c.a.g;

import de.robv.android.xposed.XC_MethodHook;
import java.security.Key;

/* loaded from: classes.dex */
public class a extends XC_MethodHook {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f2643b;

    public a(e eVar) {
        this.f2643b = eVar;
    }

    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        Object obj = methodHookParam.thisObject;
        int intValue = ((Integer) methodHookParam.args[0]).intValue();
        Key key = (Key) methodHookParam.args[1];
        int identityHashCode = System.identityHashCode(obj);
        b.c.a.e.a aVar = this.f2643b.f2647a.get(Integer.valueOf(identityHashCode));
        if (aVar == null) {
            aVar = new b.c.a.e.a();
        }
        aVar.f2627g = intValue;
        aVar.h = "null".getBytes();
        aVar.f2626f = key.getClass().getName();
        aVar.f2625e = key.getEncoded();
        this.f2643b.f2647a.put(Integer.valueOf(identityHashCode), aVar);
    }
}
