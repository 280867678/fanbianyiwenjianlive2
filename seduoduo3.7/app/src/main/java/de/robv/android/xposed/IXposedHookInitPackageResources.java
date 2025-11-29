package de.robv.android.xposed;

import de.robv.android.xposed.callbacks.XC_InitPackageResources;

/* loaded from: classes2.dex */
public interface IXposedHookInitPackageResources extends IXposedMod {

    /* loaded from: classes2.dex */
    public static final class Wrapper extends XC_InitPackageResources {

        /* renamed from: a */
        public final IXposedHookInitPackageResources f35119a;

        @Override // de.robv.android.xposed.IXposedHookInitPackageResources
        /* renamed from: a */
        public void mo6124a(XC_InitPackageResources.InitPackageResourcesParam initPackageResourcesParam) throws Throwable {
            this.f35119a.mo6124a(initPackageResourcesParam);
        }
    }

    /* renamed from: a */
    void mo6124a(XC_InitPackageResources.InitPackageResourcesParam initPackageResourcesParam) throws Throwable;
}
