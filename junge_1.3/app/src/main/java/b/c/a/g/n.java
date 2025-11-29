package b.c.a.g;

import android.util.Log;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;

/* loaded from: classes.dex */
public class n extends XC_MethodHook {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ m f2667b;

    public n(m mVar) {
        this.f2667b = mVar;
    }

    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        m mVar = this.f2667b;
        if (mVar.f2663d == null) {
            mVar.f2663d = methodHookParam.args[5].getClass();
            m mVar2 = this.f2667b;
            mVar2.getClass();
            Log.d("JustTrustMePlush", "找到OkHostnameVerifier类" + mVar2.f2663d.getName());
            XposedBridge.hookAllMethods(mVar2.f2663d, "verify", new o(mVar2));
        }
        n.super.beforeHookedMethod(methodHookParam);
    }
}
