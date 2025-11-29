package com.cxw.comment.base;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.multidex.MultiDex;
import com.google.android.exoplayer2.util.AbstractC1222ar;
import com.google.android.exoplayer2.util.AbstractC1259br;
import com.google.android.exoplayer2.util.AbstractC1866sq;
import com.google.android.exoplayer2.util.AbstractC1901tq;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.C1526j8;
import com.google.android.exoplayer2.util.C1722oq;
import com.google.android.exoplayer2.util.C1758pq;
import com.google.android.exoplayer2.util.C1810r6;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.tencent.mmkv.MMKV;
import com.tencent.smtt.export.external.TbsCoreSettings;
import com.tencent.smtt.sdk.QbSdk;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class HappyVideoApp extends Application implements ViewModelStoreOwner {
    public ViewModelStore OooO0Oo;

    /* loaded from: classes3.dex */
    public static final class OooO00o implements AbstractC1222ar {
        public static final OooO00o OooO00o = new OooO00o();

        @Override // com.google.android.exoplayer2.util.AbstractC1222ar
        public final AbstractC1866sq OooO00o(Context context, AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(context, "context");
            C1907tw.OooO0o0(vqVar, "<anonymous parameter 1>");
            return new C1722oq(context);
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO0O0 implements AbstractC1259br {
        public static final OooO0O0 OooO00o = new OooO0O0();

        @Override // com.google.android.exoplayer2.util.AbstractC1259br
        public final AbstractC1901tq OooO00o(Context context, AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(context, "context");
            C1907tw.OooO0o0(vqVar, "<anonymous parameter 1>");
            return new C1758pq(context);
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO0OO implements OnInitializationCompleteListener {
        public static final OooO0OO OooO00o = new OooO0OO();

        @Override // com.google.android.gms.ads.initialization.OnInitializationCompleteListener
        public final void onInitializationComplete(InitializationStatus initializationStatus) {
        }
    }

    public HappyVideoApp() {
        System.loadLibrary("opencv");
        System.loadLibrary("signature");
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        MultiDex.install(this);
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        ViewModelStore viewModelStore = this.OooO0Oo;
        if (viewModelStore != null) {
            return viewModelStore;
        }
        C1907tw.OooOo00("mAppViewModelStore");
        throw null;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        this.OooO0Oo = new ViewModelStore();
        C1810r6.OooO0Oo(this);
        MMKV.OooOo00(this);
        SmartRefreshLayout.setDefaultRefreshFooterCreator(OooO00o.OooO00o);
        SmartRefreshLayout.setDefaultRefreshHeaderCreator(OooO0O0.OooO00o);
        HashMap hashMap = new HashMap();
        hashMap.put(TbsCoreSettings.TBS_SETTINGS_USE_SPEEDY_CLASSLOADER, Boolean.TRUE);
        hashMap.put(TbsCoreSettings.TBS_SETTINGS_USE_DEXLOADER_SERVICE, Boolean.TRUE);
        QbSdk.initTbsSettings(hashMap);
        new C1526j8.OooO00o().OooO00o(this, "VJV6QB74Y2JYKPY5M4NJ");
        MobileAds.initialize(this, OooO0OO.OooO00o);
    }
}
