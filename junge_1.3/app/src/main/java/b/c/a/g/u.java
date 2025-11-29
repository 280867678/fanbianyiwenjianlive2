package b.c.a.g;

import de.robv.android.xposed.XC_MethodHook;

/* loaded from: classes.dex */
public class u extends XC_MethodHook {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t f2680b;

    public u(t tVar) {
        this.f2680b = tVar;
    }

    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        this.f2680b.a((ClassLoader) methodHookParam.thisObject);
    }
}
