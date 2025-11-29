package com.efs.sdk.memoryinfo;

import com.umeng.commonsdk.UMConfigure;

/* renamed from: com.efs.sdk.memoryinfo.a */
/* loaded from: classes.dex */
final class C4127a {
    public static boolean DEBUG = UMConfigure.isDebugLog();
}SuccessCallback(View view, Context context, Callback.OnReloadListener onReloadListener) {
        super(view, context, onReloadListener);
    }

    public void hide() {
        obtainRootView().setVisibility(4);
    }

    @Override // com.kingja.loadsir.callback.Callback
    protected int onCreateView() {
        return 0;
    }

    public void show() {
        obtainRootView().setVisibility(0);
    }

    public void showWithCallback(boolean z) {
        obtainRootView().setVisibility(z ? 0 : 4);
    }
}
