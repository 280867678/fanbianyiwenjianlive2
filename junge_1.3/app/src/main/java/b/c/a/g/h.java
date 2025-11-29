package b.c.a.g;

import android.util.Log;
import b.c.a.e.c;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;
import java.security.Key;

/* loaded from: classes.dex */
public class h extends XC_MethodHook {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k f2650b;

    public h(k kVar) {
        this.f2650b = kVar;
    }

    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        Object obj = methodHookParam.thisObject;
        Log.e(this.f2650b.f2654b, "Hmac init2");
        Object[] objArr = methodHookParam.args;
        Key key = (Key) objArr[0];
        Object obj2 = objArr[1];
        int identityHashCode = System.identityHashCode(obj);
        c cVar = this.f2650b.f2653a.get(Integer.valueOf(identityHashCode));
        if (cVar == null) {
            cVar = new c();
        }
        cVar.f2640g = 1;
        cVar.f2638e = key.getEncoded();
        cVar.f2639f = key.getClass().getName();
        cVar.i = (byte[]) XposedHelpers.callMethod(obj2, "getIV", new Object[0]);
        this.f2650b.f2653a.put(Integer.valueOf(identityHashCode), cVar);
    }
}
