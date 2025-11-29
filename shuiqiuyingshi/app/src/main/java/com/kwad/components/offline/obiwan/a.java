package com.kwad.components.offline.obiwan;

import android.content.Context;
import com.kwad.components.core.j.e;
import com.kwad.components.core.offline.api.obiwan.ObiwanComponents;
import com.kwad.components.offline.api.obiwan.IObiwanOfflineCompo;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.core.config.d;
import com.kwad.sdk.core.response.model.SdkConfigData;

/* loaded from: classes6.dex */
public final class a extends com.kwad.components.core.offline.init.a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.kwad.components.offline.obiwan.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static final class C0300a {

        /* renamed from: a  reason: collision with root package name */
        private static final a f3019a = new a((byte) 0);
    }

    private a() {
    }

    /* synthetic */ a(byte b2) {
        this();
    }

    public static void b(Context context) {
        g().a(context);
    }

    private static a g() {
        return C0300a.f3019a;
    }

    @Override // com.kwad.components.core.offline.init.a
    public final String a() {
        return "ObiwanInitModule";
    }

    @Override // com.kwad.components.core.offline.init.a
    public final boolean a(Context context, ClassLoader classLoader) {
        IObiwanOfflineCompo iObiwanOfflineCompo = (IObiwanOfflineCompo) a(classLoader, IObiwanOfflineCompo.IMPL);
        if (iObiwanOfflineCompo == null) {
            return false;
        }
        final ObiwanComponentsImpl obiwanComponentsImpl = new ObiwanComponentsImpl(iObiwanOfflineCompo);
        com.kwad.sdk.components.c.a(ObiwanComponents.class, obiwanComponentsImpl);
        iObiwanOfflineCompo.initReal(context, KsAdSDKImpl.get().getSdkConfig(), new c());
        com.kwad.sdk.core.d.b.a(new b(obiwanComponentsImpl.getLog()));
        e.a(new e.a() { // from class: com.kwad.components.offline.obiwan.a.1
            private void b() {
                com.kwad.sdk.core.d.b.a(d.ac() ? new b(obiwanComponentsImpl.getLog()) : null);
                obiwanComponentsImpl.updateConfigs();
            }

            @Override // com.kwad.components.core.j.e.a
            public final void a() {
                b();
            }

            @Override // com.kwad.components.core.j.e.a
            public final void a(SdkConfigData sdkConfigData) {
                b();
            }
        });
        return true;
    }

    @Override // com.kwad.components.core.offline.init.a
    public final boolean b() {
        return d.ac();
    }

    @Override // com.kwad.components.core.offline.init.a
    public final String c() {
        return IObiwanOfflineCompo.PACKAGE_NAME;
    }

    @Override // com.kwad.components.core.offline.init.a
    public final String d() {
        return "3.3.24.3";
    }

    @Override // com.kwad.components.core.offline.init.a
    public final String e() {
        return "https://static.yximgs.com/udata/pkg/KS-Android-KSAdSDk/offline_components/obiwan/ks_so-obiwanNoSoRelease-3.3.24.3.apk";
    }

    @Override // com.kwad.components.core.offline.init.a
    public final String f() {
        return "ed7ce6364c3cbfa6c08587ab840e51a2";
    }
}
