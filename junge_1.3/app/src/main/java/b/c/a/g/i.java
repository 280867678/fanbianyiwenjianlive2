package b.c.a.g;

import android.util.Log;
import b.c.a.e.c;
import com.junge.algorithmAide.hook.Tools;
import de.robv.android.xposed.XC_MethodHook;
import javax.crypto.Mac;

/* loaded from: classes.dex */
public class i extends XC_MethodHook {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k f2651b;

    public i(k kVar) {
        this.f2651b = kVar;
    }

    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        try {
            Log.e(this.f2651b.f2654b, "Hmac doFinal");
            Object obj = methodHookParam.thisObject;
            Mac mac = (Mac) obj;
            int identityHashCode = System.identityHashCode(obj);
            c cVar = this.f2651b.f2653a.get(Integer.valueOf(identityHashCode));
            cVar.f2635b.write((byte[]) methodHookParam.getResult());
            cVar.f2634a = mac.getAlgorithm();
            cVar.f2636c = Tools.e();
            Log.e(this.f2651b.f2654b, cVar.toString());
            this.f2651b.f2653a.remove(Integer.valueOf(identityHashCode));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
