package com.kwad.components.offline.tk;

import android.content.Context;
import com.kwad.components.core.j.e;
import com.kwad.components.offline.api.tk.ITkOfflineCompo;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.components.c;
import com.kwad.sdk.core.config.d;
import com.kwad.sdk.core.response.model.SdkConfigData;

/* loaded from: classes6.dex */
public final class a extends com.kwad.components.core.offline.init.a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.kwad.components.offline.tk.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static final class C0301a {

        /* renamed from: a  reason: collision with root package name */
        private static final a f3023a = new a((byte) 0);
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
        return C0301a.f3023a;
    }

    @Override // com.kwad.components.core.offline.init.a
    public final String a() {
        return "TkInitModule";
    }

    @Override // com.kwad.components.core.offline.init.a
    public final boolean a(final Context context, ClassLoader classLoader) {
        ITkOfflineCompo iTkOfflineCompo = (ITkOfflineCompo) a(classLoader, ITkOfflineCompo.IMPL);
        if (iTkOfflineCompo == null) {
            com.kwad.sdk.core.d.b.a("TkInitModule", "onPluginLoaded components is null");
            return false;
        }
        String a2 = a();
        com.kwad.sdk.core.d.b.a(a2, "onOfflineComponentsLoaded components classLoader: " + iTkOfflineCompo.getClass().getClassLoader());
        final TkCompoImpl tkCompoImpl = new TkCompoImpl(iTkOfflineCompo);
        c.a(com.kwad.components.core.offline.api.kwai.a.class, tkCompoImpl);
        iTkOfflineCompo.initReal(context, KsAdSDKImpl.get().getSdkConfig(), new b());
        SdkConfigData G = d.G();
        if (G != null) {
            tkCompoImpl.onConfigRefresh(context, G.toJson());
        }
        e.a(new e.a() { // from class: com.kwad.components.offline.tk.a.1
            @Override // com.kwad.components.core.j.e.a
            public final void a() {
            }

            @Override // com.kwad.components.core.j.e.a
            public final void a(SdkConfigData sdkConfigData) {
                tkCompoImpl.onConfigRefresh(context, sdkConfigData.toJson());
            }
        });
        return true;
    }

    @Override // com.kwad.components.core.offline.init.a
    public final boolean b() {
        return d.C();
    }

    @Override // com.kwad.components.core.offline.init.a
    public final String c() {
        return ITkOfflineCompo.PACKAGE_NAME;
    }

    @Override // com.kwad.components.core.offline.init.a
    public final String d() {
        return "3.3.24.7";
    }

    @Override // com.kwad.components.core.offline.init.a
    public final String e() {
        return "https://static.yximgs.com/udata/pkg/KS-Android-KSAdSDk/offline_components/tk/ks_so-tachikomaNoSoRelease-3.3.24.7-11ed97fe.apk";
    }

    @Override // com.kwad.components.core.offline.init.a
    public final String f() {
        return "32b0020142ec0faf9dae126d121d723e";
    }
}
