package de.robv.android.xposed;

import de.robv.android.xposed.callbacks.XC_LoadPackage;

/* loaded from: classes2.dex */
public interface IXposedHookLoadPackage extends IXposedMod {

    /* loaded from: classes2.dex */
    public static final class Wrapper extends XC_LoadPackage {

        /* renamed from: a */
        public final IXposedHookLoadPackage f35120a;

        public Wrapper(IXposedHookLoadPackage iXposedHookLoadPackage) {
            this.f35120a = iXposedHookLoadPackage;
        }

        @Override // de.robv.android.xposed.IXposedHookLoadPackage
        /* renamed from: a */
        public void mo6123a(XC_LoadPackage.LoadPackageParam loadPackageParam) throws Throwable {
            this.f35120a.mo6123a(loadPackageParam);
        }
    }

    /* renamed from: a */
    void mo6123a(XC_LoadPackage.LoadPackageParam loadPackageParam) throws Throwable;
}
