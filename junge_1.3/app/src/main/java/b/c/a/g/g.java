package b.c.a.g;

import android.util.Log;
import b.c.a.e.c;
import de.robv.android.xposed.XC_MethodHook;
import java.security.Key;

/* loaded from: classes.dex */
public class g extends XC_MethodHook {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k f2649b;

    public g(k kVar) {
        this.f2649b = kVar;
    }

    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        Log.e(this.f2649b.f2654b, "Hmac init1");
        Object obj = methodHookParam.thisObject;
        Key key = (Key) methodHookParam.args[0];
        int identityHashCode = System.identityHashCode(obj);
        c cVar = this.f2649b.f2653a.get(Integer.valueOf(identityHashCode));
        if (cVar == null) {
            cVar = new c();
        }
        cVar.f2640g = 1;
        cVar.i = "null".getBytes();
        cVar.f2639f = key.getClass().getName();
        cVar.f2638e = key.getEncoded();
        this.f2649b.f2653a.put(Integer.valueOf(identityHashCode), cVar);
    }
}
