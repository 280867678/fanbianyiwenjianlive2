package pro.dxys.ad;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.kuaishou.weapon.p0.C0074;
import com.kuaishou.weapon.p0.C0171;
import com.kwad.sdk.api.KsFeedAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.qq.e.ads.nativ.ADSize;
import com.qq.e.ads.nativ.NativeExpressAD;
import com.qq.e.ads.nativ.NativeExpressADView;
import com.qq.e.comm.compliance.DownloadConfirmCallBack;
import com.qq.e.comm.compliance.DownloadConfirmListener;
import com.qq.e.comm.util.AdError;
import com.umeng.analytics.pro.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pro.dxys.ad.AdSdkFeed;
import pro.dxys.ad.bean.AdSdkConfigBean;
import pro.dxys.ad.confirm.AdSdkDownloadApkConfirmDialogWebView;
import pro.dxys.ad.listener.OnAdSdkFeedListener;
import pro.dxys.ad.listener.OnLoadAdSdkExpressListener;
import pro.dxys.ad.util.AdSdkHttpUtil;
import pro.dxys.ad.util.AdSdkLogger;
import pro.dxys.ad.util.AdSdkPlatformUtil;
import pro.dxys.ad.util.AdSdkSPUtil;
import pro.dxys.ad.util.AdSdkUnitUtil;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 E2\u00020\u0001:\u0002FEB1\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u001d\u001a\u00020\u0015\u0012\u0006\u0010\u001a\u001a\u00020\u0015\u0012\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\bA\u0010BB#\b\u0016\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\bA\u0010CB+\b\u0016\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u001d\u001a\u00020\u0015\u0012\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\bA\u0010DJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0016\u001a\u00020\u00158\u0006@\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001a\u001a\u00020\u00158\u0006@\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00158\u0002@\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u0019\u0010\u001d\u001a\u00020\u00158\u0006@\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u0019\u0010 \u001a\u00020\u001f8\u0006@\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020\u00158\u0002@\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010\u0017R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u0017R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010)R\u0016\u0010*\u001a\u00020\u00158\u0002@\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010\u0017R\u001b\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R&\u00103\u001a\u0012\u0012\u0004\u0012\u00020100j\b\u0012\u0004\u0012\u000201`28\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010)R\u0016\u00106\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010)R\u0016\u00107\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010\u0017R\u001e\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u001e\u0010=\u001a\n\u0012\u0004\u0012\u00020<\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010;R\u0016\u0010>\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010\u0017R\u001e\u0010@\u001a\n\u0012\u0004\u0012\u00020?\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010;¨\u0006G"}, d2 = {"Lpro/dxys/ad/AdSdkFeed;", "", "Lpro/dxys/ad/bean/AdSdkConfigBean$Data;", "sConfig", "", "loadOne", "(Lpro/dxys/ad/bean/AdSdkConfigBean$Data;)V", "loadksOne", "loadCsjOne", "loadGdtOne", "checkFinish", "()V", "addGdt2List", "addCsj2List", "addKs2List", "", "hasExit", "setHasExit", "(Z)V", "load", "stopStatistic", "", "adCount", "I", "getAdCount", "()I", "adHeightDp", "getAdHeightDp", "state_fail", "adWidthDp", "getAdWidthDp", "Landroid/content/Context;", TTDownloadField.TT_ACTIVITY, "Landroid/content/Context;", "getActivity", "()Landroid/content/Context;", "state_success", "Lpro/dxys/ad/util/AdSdkPlatformUtil;", "adSdkPlatformUtil", "Lpro/dxys/ad/util/AdSdkPlatformUtil;", "ksState", "Z", "state_wait", "Lpro/dxys/ad/listener/OnLoadAdSdkExpressListener;", "onLoadLis", "Lpro/dxys/ad/listener/OnLoadAdSdkExpressListener;", "getOnLoadLis", "()Lpro/dxys/ad/listener/OnLoadAdSdkExpressListener;", "Ljava/util/ArrayList;", "Lpro/dxys/ad/AdSdkFeed$AdSdkFeedHolder;", "Lkotlin/collections/ArrayList;", "adList", "Ljava/util/ArrayList;", "isStopStatistic", "banCsj", "csjState", "", "Lcom/bytedance/sdk/openadsdk/TTNativeExpressAd;", "csjAdList", "Ljava/util/List;", "Lcom/qq/e/ads/nativ/NativeExpressADView;", "gdtAdList", "gdtState", "Lcom/kwad/sdk/api/KsFeedAd;", "ksAdList", "<init>", "(Landroid/content/Context;IIILpro/dxys/ad/listener/OnLoadAdSdkExpressListener;)V", "(Landroid/content/Context;ILpro/dxys/ad/listener/OnLoadAdSdkExpressListener;)V", "(Landroid/content/Context;IILpro/dxys/ad/listener/OnLoadAdSdkExpressListener;)V", "Companion", "AdSdkFeedHolder", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkFeed {
    public static final Companion Companion = new Companion(null);
    private final Context activity;
    private final int adCount;
    private final int adHeightDp;
    private final ArrayList<AdSdkFeedHolder> adList;
    private AdSdkPlatformUtil adSdkPlatformUtil;
    private final int adWidthDp;
    private boolean banCsj;
    private List<TTNativeExpressAd> csjAdList;
    private int csjState;
    private List<NativeExpressADView> gdtAdList;
    private int gdtState;
    private boolean hasExit;
    private boolean isStopStatistic;
    private List<KsFeedAd> ksAdList;
    private int ksState;
    private final OnLoadAdSdkExpressListener onLoadLis;
    private final int state_fail;
    private final int state_success;
    private final int state_wait;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 K2\u00020\u0001:\u0001KB#\b\u0016\u0012\u0006\u0010\u001b\u001a\u000202\u0012\b\u0010C\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010@\u001a\u00020\u001d¢\u0006\u0004\bG\u0010HB#\b\u0016\u0012\u0006\u0010\u001b\u001a\u000202\u0012\b\u0010-\u001a\u0004\u0018\u00010,\u0012\u0006\u0010@\u001a\u00020\u001d¢\u0006\u0004\bG\u0010IB#\b\u0016\u0012\u0006\u0010\u001b\u001a\u000202\u0012\b\u00100\u001a\u0004\u0018\u00010/\u0012\u0006\u0010@\u001a\u00020\u001d¢\u0006\u0004\bG\u0010JJ\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\nJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u0018\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0018\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 R\"\u0010!\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#\"\u0004\b$\u0010 R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010:\u001a\u0004\u0018\u0001098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0016\u0010@\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010\"R\u0016\u0010A\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010\"R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010BR\u0018\u0010C\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\"\u0010E\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010\"\u001a\u0004\bE\u0010#\"\u0004\bF\u0010 ¨\u0006L"}, d2 = {"Lpro/dxys/ad/AdSdkFeed$AdSdkFeedHolder;", "", "Landroid/view/View;", "getViewBase", "()Landroid/view/View;", "getView", "Lcom/qq/e/ads/nativ/NativeExpressADView;", C0074.f36, "", "onGdtClick", "(Lcom/qq/e/ads/nativ/NativeExpressADView;)V", "onGdtExposed", "onGdtRenderSuccess", "onGdtADLeftApplication", "onGdtRenderFail", "onGdtAdClosed", "Lpro/dxys/ad/listener/OnAdSdkFeedListener;", "onAdSdkLis", "setOnFeedListener", "(Lpro/dxys/ad/listener/OnAdSdkFeedListener;)V", "render", "()V", "Landroid/view/ViewGroup;", "fl_adContainer", "showIn", "(Landroid/view/ViewGroup;Lpro/dxys/ad/listener/OnAdSdkFeedListener;)V", "Landroid/app/Activity;", TTDownloadField.TT_ACTIVITY, "(Landroid/app/Activity;Landroid/view/ViewGroup;Lpro/dxys/ad/listener/OnAdSdkFeedListener;)V", "", "stopStatistic", "setIsStopStatistic", "(Z)V", "isClose", "Z", "()Z", "setClose", "", "type", "I", "getType", "()I", "setType", "(I)V", "Lcom/bytedance/sdk/openadsdk/TTNativeExpressAd;", "csj", "Lcom/bytedance/sdk/openadsdk/TTNativeExpressAd;", "Lcom/kwad/sdk/api/KsFeedAd;", "ks", "Lcom/kwad/sdk/api/KsFeedAd;", "Landroid/content/Context;", d.R, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "Lpro/dxys/ad/util/AdSdkPlatformUtil;", "adSdkPlatformUtil", "Lpro/dxys/ad/util/AdSdkPlatformUtil;", "getAdSdkPlatformUtil", "()Lpro/dxys/ad/util/AdSdkPlatformUtil;", "setAdSdkPlatformUtil", "(Lpro/dxys/ad/util/AdSdkPlatformUtil;)V", "hasExit", "isStopStatistic", "Lpro/dxys/ad/listener/OnAdSdkFeedListener;", "gdt", "Lcom/qq/e/ads/nativ/NativeExpressADView;", "isRendered", "setRendered", "<init>", "(Landroid/content/Context;Lcom/qq/e/ads/nativ/NativeExpressADView;Z)V", "(Landroid/content/Context;Lcom/bytedance/sdk/openadsdk/TTNativeExpressAd;Z)V", "(Landroid/content/Context;Lcom/kwad/sdk/api/KsFeedAd;Z)V", "Companion", "adsdk_release"}, k = 1, mv = {1, 4, 2})
    /* loaded from: classes5.dex */
    public static final class AdSdkFeedHolder {
        private AdSdkPlatformUtil adSdkPlatformUtil;
        private Context context;
        private TTNativeExpressAd csj;
        private NativeExpressADView gdt;
        private boolean hasExit;
        private boolean isClose;
        private boolean isRendered;
        private boolean isStopStatistic;
        private KsFeedAd ks;
        private OnAdSdkFeedListener onAdSdkLis;
        private int type;
        public static final Companion Companion = new Companion(null);
        private static final int type_gdt = 1;
        private static final int type_csj = 2;
        private static final int type_ks = 3;

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\r"}, d2 = {"Lpro/dxys/ad/AdSdkFeed$AdSdkFeedHolder$Companion;", "", "", "type_ks", "I", "getType_ks", "()I", "type_csj", "getType_csj", "type_gdt", "getType_gdt", "<init>", "()V", "adsdk_release"}, k = 1, mv = {1, 4, 2})
        /* loaded from: classes5.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int getType_csj() {
                return AdSdkFeedHolder.type_csj;
            }

            public final int getType_gdt() {
                return AdSdkFeedHolder.type_gdt;
            }

            public final int getType_ks() {
                return AdSdkFeedHolder.type_ks;
            }
        }

        public AdSdkFeedHolder(Context activity, TTNativeExpressAd tTNativeExpressAd, boolean z) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.csj = tTNativeExpressAd;
            this.type = type_csj;
            this.context = activity;
            this.hasExit = z;
        }

        public AdSdkFeedHolder(Context activity, KsFeedAd ksFeedAd, boolean z) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.ks = ksFeedAd;
            this.type = type_ks;
            this.context = activity;
            this.hasExit = z;
        }

        public AdSdkFeedHolder(Context activity, NativeExpressADView nativeExpressADView, boolean z) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.gdt = nativeExpressADView;
            this.type = type_gdt;
            this.context = activity;
            this.hasExit = z;
        }

        private final View getViewBase() {
            try {
                int i = this.type;
                if (i == type_gdt) {
                    AdSdkPlatformUtil adSdkPlatformUtil = this.adSdkPlatformUtil;
                    if (adSdkPlatformUtil != null) {
                        adSdkPlatformUtil.success("g");
                    }
                    return this.gdt;
                } else if (i == type_csj) {
                    AdSdkPlatformUtil adSdkPlatformUtil2 = this.adSdkPlatformUtil;
                    if (adSdkPlatformUtil2 != null) {
                        adSdkPlatformUtil2.success("c");
                    }
                    TTNativeExpressAd tTNativeExpressAd = this.csj;
                    if (tTNativeExpressAd == null) {
                        return null;
                    }
                    return tTNativeExpressAd.getExpressAdView();
                } else if (i != type_ks) {
                    return null;
                } else {
                    AdSdkPlatformUtil adSdkPlatformUtil3 = this.adSdkPlatformUtil;
                    if (adSdkPlatformUtil3 != null) {
                        adSdkPlatformUtil3.success(C0171.f403);
                    }
                    KsFeedAd ksFeedAd = this.ks;
                    if (ksFeedAd == null) {
                        return null;
                    }
                    return ksFeedAd.getFeedView(this.context);
                }
            } catch (Throwable th) {
                AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.AdSdkFeedHolder.getView:异常");
                th.printStackTrace();
                return null;
            }
        }

        public final AdSdkPlatformUtil getAdSdkPlatformUtil() {
            return this.adSdkPlatformUtil;
        }

        public final Context getContext() {
            return this.context;
        }

        public final int getType() {
            return this.type;
        }

        public final View getView() {
            View viewBase = getViewBase();
            if (this.hasExit) {
                View inflate = View.inflate(this.context, R.layout.adsdk_feed, null);
                Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.RelativeLayout");
                final RelativeLayout relativeLayout = (RelativeLayout) inflate;
                View v_jump = relativeLayout.findViewById(R.id.v_jump);
                AdSdkConfigBean.Data sConfig = AdSdk.Companion.getSConfig();
                if (sConfig != null) {
                    Intrinsics.checkNotNullExpressionValue(v_jump, "v_jump");
                    ViewGroup.LayoutParams layoutParams = v_jump.getLayoutParams();
                    AdSdkUnitUtil adSdkUnitUtil = AdSdkUnitUtil.INSTANCE;
                    layoutParams.width = adSdkUnitUtil.dp2px(this.context, sConfig.getDaxiaoTanchuangX());
                    v_jump.getLayoutParams().height = adSdkUnitUtil.dp2px(this.context, sConfig.getDaxiaoTanchuangX());
                }
                v_jump.setOnClickListener(new View.OnClickListener() { // from class: pro.dxys.ad.AdSdkFeed$AdSdkFeedHolder$getView$2
                    {
                        AdSdkFeed.AdSdkFeedHolder.this = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        OnAdSdkFeedListener onAdSdkFeedListener;
                        ViewParent parent = relativeLayout.getParent();
                        Objects.requireNonNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                        ViewGroup viewGroup = (ViewGroup) parent;
                        onAdSdkFeedListener = AdSdkFeed.AdSdkFeedHolder.this.onAdSdkLis;
                        if (onAdSdkFeedListener != null) {
                            onAdSdkFeedListener.onAdClose();
                        }
                    }
                });
                ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -2);
                if (viewBase != null && viewBase.getParent() != null) {
                    ViewParent parent = viewBase.getParent();
                    Objects.requireNonNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((ViewGroup) parent).removeView(viewBase);
                }
                relativeLayout.addView(viewBase, 0, layoutParams2);
                return relativeLayout;
            }
            return viewBase;
        }

        public final boolean isClose() {
            return this.isClose;
        }

        public final boolean isRendered() {
            return this.isRendered;
        }

        public final void onGdtADLeftApplication(NativeExpressADView nativeExpressADView) {
        }

        public final void onGdtAdClosed(NativeExpressADView nativeExpressADView) {
            if (Intrinsics.areEqual(nativeExpressADView, this.gdt)) {
                try {
                    NativeExpressADView nativeExpressADView2 = this.gdt;
                    if (nativeExpressADView2 != null) {
                        ViewParent parent = nativeExpressADView2.getParent();
                        if (parent == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                        }
                        ((ViewGroup) parent).removeView(nativeExpressADView2);
                    }
                    OnAdSdkFeedListener onAdSdkFeedListener = this.onAdSdkLis;
                    if (onAdSdkFeedListener == null) {
                        return;
                    }
                    onAdSdkFeedListener.onAdClose();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        public final void onGdtClick(NativeExpressADView nativeExpressADView) {
            if (Intrinsics.areEqual(nativeExpressADView, this.gdt)) {
                if (!this.isStopStatistic) {
                    AdSdkHttpUtil.Companion.upload(4, 2);
                }
                OnAdSdkFeedListener onAdSdkFeedListener = this.onAdSdkLis;
                if (onAdSdkFeedListener == null) {
                    return;
                }
                onAdSdkFeedListener.onAdClick();
            }
        }

        public final void onGdtExposed(NativeExpressADView nativeExpressADView) {
            if (Intrinsics.areEqual(nativeExpressADView, this.gdt)) {
                if (!this.isStopStatistic) {
                    AdSdkHttpUtil.Companion.upload(4, 1);
                }
                OnAdSdkFeedListener onAdSdkFeedListener = this.onAdSdkLis;
                if (onAdSdkFeedListener == null) {
                    return;
                }
                onAdSdkFeedListener.onAdShow();
            }
        }

        public final void onGdtRenderFail(NativeExpressADView nativeExpressADView) {
            OnAdSdkFeedListener onAdSdkFeedListener;
            if (!Intrinsics.areEqual(nativeExpressADView, this.gdt) || (onAdSdkFeedListener = this.onAdSdkLis) == null) {
                return;
            }
            onAdSdkFeedListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.load:gdt渲染失败"));
        }

        public final void onGdtRenderSuccess(NativeExpressADView nativeExpressADView) {
            if (Intrinsics.areEqual(nativeExpressADView, this.gdt)) {
                OnAdSdkFeedListener onAdSdkFeedListener = this.onAdSdkLis;
                if (onAdSdkFeedListener != null) {
                    onAdSdkFeedListener.onRender();
                }
                this.isRendered = true;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x004f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void render() {
            OnAdSdkFeedListener onAdSdkFeedListener;
            AdSdkLogger.Companion companion;
            String str;
            try {
                int i = this.type;
                Unit unit = null;
                if (i == type_gdt) {
                    NativeExpressADView nativeExpressADView = this.gdt;
                    if (nativeExpressADView != null) {
                        if (this.isRendered) {
                            OnAdSdkFeedListener onAdSdkFeedListener2 = this.onAdSdkLis;
                            if (onAdSdkFeedListener2 != null) {
                                onAdSdkFeedListener2.onRender();
                            }
                            if (unit != null) {
                                return;
                            }
                        } else {
                            nativeExpressADView.render();
                        }
                        unit = Unit.INSTANCE;
                        if (unit != null) {
                        }
                    }
                    AdSdkHttpUtil.Companion.upload(4, 3);
                    onAdSdkFeedListener = this.onAdSdkLis;
                    if (onAdSdkFeedListener == null) {
                        return;
                    }
                    companion = AdSdkLogger.Companion;
                    str = "pro.dxys.ad.AdSdkFeed.AdSdkFeedHolder.render:gdt为空";
                } else if (i != type_csj) {
                    if (i != type_ks) {
                        return;
                    }
                    this.isRendered = true;
                    OnAdSdkFeedListener onAdSdkFeedListener3 = this.onAdSdkLis;
                    if (onAdSdkFeedListener3 == null) {
                        return;
                    }
                    onAdSdkFeedListener3.onRender();
                    return;
                } else {
                    TTNativeExpressAd tTNativeExpressAd = this.csj;
                    if (tTNativeExpressAd != null) {
                        if (this.isRendered) {
                            OnAdSdkFeedListener onAdSdkFeedListener4 = this.onAdSdkLis;
                            if (onAdSdkFeedListener4 != null) {
                                onAdSdkFeedListener4.onRender();
                            }
                            if (unit != null) {
                                return;
                            }
                        } else {
                            tTNativeExpressAd.render();
                        }
                        unit = Unit.INSTANCE;
                        if (unit != null) {
                        }
                    }
                    AdSdkHttpUtil.Companion.upload(4, 3);
                    onAdSdkFeedListener = this.onAdSdkLis;
                    if (onAdSdkFeedListener == null) {
                        return;
                    }
                    companion = AdSdkLogger.Companion;
                    str = "pro.dxys.ad.AdSdkFeed.AdSdkFeedHolder.render:csj为空";
                }
                onAdSdkFeedListener.onError(companion.e(str));
            } catch (Throwable th) {
                AdSdkHttpUtil.Companion.upload(4, 3);
                OnAdSdkFeedListener onAdSdkFeedListener5 = this.onAdSdkLis;
                if (onAdSdkFeedListener5 != null) {
                    onAdSdkFeedListener5.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.AdSdkFeedHolder.render:异常"));
                }
                th.printStackTrace();
            }
        }

        public final void setAdSdkPlatformUtil(AdSdkPlatformUtil adSdkPlatformUtil) {
            this.adSdkPlatformUtil = adSdkPlatformUtil;
        }

        public final void setClose(boolean z) {
            this.isClose = z;
        }

        public final void setContext(Context context) {
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            this.context = context;
        }

        public final void setIsStopStatistic(boolean z) {
            this.isStopStatistic = z;
        }

        public final void setOnFeedListener(final OnAdSdkFeedListener onAdSdkLis) {
            TTNativeExpressAd tTNativeExpressAd;
            Intrinsics.checkNotNullParameter(onAdSdkLis, "onAdSdkLis");
            this.onAdSdkLis = onAdSdkLis;
            try {
                int i = this.type;
                if (i == type_gdt) {
                    return;
                }
                if (i != type_csj) {
                    if (i != type_ks) {
                        return;
                    }
                    KsFeedAd ksFeedAd = this.ks;
                    if (ksFeedAd != null) {
                        ksFeedAd.setAdInteractionListener(new KsFeedAd.AdInteractionListener() { // from class: pro.dxys.ad.AdSdkFeed$AdSdkFeedHolder$setOnFeedListener$4
                            {
                                AdSdkFeed.AdSdkFeedHolder.this = this;
                            }

                            @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
                            public void onAdClicked() {
                                boolean z;
                                z = AdSdkFeed.AdSdkFeedHolder.this.isStopStatistic;
                                if (!z) {
                                    AdSdkHttpUtil.Companion.upload(4, 2);
                                }
                                onAdSdkLis.onAdClick();
                            }

                            @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
                            public void onAdShow() {
                                boolean z;
                                z = AdSdkFeed.AdSdkFeedHolder.this.isStopStatistic;
                                if (!z) {
                                    AdSdkHttpUtil.Companion.upload(4, 1);
                                }
                                onAdSdkLis.onAdShow();
                            }

                            @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
                            public void onDislikeClicked() {
                                onAdSdkLis.onAdClose();
                            }

                            @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
                            public void onDownloadTipsDialogDismiss() {
                            }

                            @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
                            public void onDownloadTipsDialogShow() {
                            }
                        });
                        return;
                    }
                    AdSdkHttpUtil.Companion.upload(4, 3);
                    onAdSdkLis.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.AdSdkFeedHolder.setOnFeedListener:ks为空"));
                    return;
                }
                TTNativeExpressAd tTNativeExpressAd2 = this.csj;
                if (tTNativeExpressAd2 != null) {
                    tTNativeExpressAd2.setExpressInteractionListener(new TTNativeExpressAd.ExpressAdInteractionListener() { // from class: pro.dxys.ad.AdSdkFeed$AdSdkFeedHolder$setOnFeedListener$1
                        {
                            AdSdkFeed.AdSdkFeedHolder.this = this;
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                        public void onAdClicked(View view, int i2) {
                            boolean z;
                            z = AdSdkFeed.AdSdkFeedHolder.this.isStopStatistic;
                            if (!z) {
                                AdSdkHttpUtil.Companion.upload(4, 2);
                            }
                            onAdSdkLis.onAdClick();
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                        public void onAdShow(View view, int i2) {
                            boolean z;
                            z = AdSdkFeed.AdSdkFeedHolder.this.isStopStatistic;
                            if (!z) {
                                AdSdkHttpUtil.Companion.upload(4, 1);
                            }
                            onAdSdkLis.onAdShow();
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                        public void onRenderFail(View view, String str, int i2) {
                            AdSdkHttpUtil.Companion.upload(4, 3);
                            OnAdSdkFeedListener onAdSdkFeedListener = onAdSdkLis;
                            AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                            onAdSdkFeedListener.onError(companion.e("pro.dxys.ad.AdSdkFeed.AdSdkFeedHolder.setOnFeedListener:csj渲染失败:msg:" + str + " code:" + i2));
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                        public void onRenderSuccess(View view, float f, float f2) {
                            onAdSdkLis.onRender();
                            AdSdkFeed.AdSdkFeedHolder.this.setRendered(true);
                        }
                    });
                } else {
                    AdSdkHttpUtil.Companion.upload(4, 3);
                    onAdSdkLis.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.AdSdkFeedHolder.setOnFeedListener:csj为空"));
                }
                Context context = this.context;
                if (!(context instanceof Activity) || (tTNativeExpressAd = this.csj) == null) {
                    return;
                }
                if (context == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
                }
                tTNativeExpressAd.setDislikeCallback((Activity) context, new TTAdDislike.DislikeInteractionCallback() { // from class: pro.dxys.ad.AdSdkFeed$AdSdkFeedHolder$setOnFeedListener$3
                    @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
                    public void onCancel() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
                    public void onSelected(int i2, String str, boolean z) {
                        onAdSdkLis.onAdClose();
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
                    public void onShow() {
                    }
                });
            } catch (Throwable th) {
                AdSdkHttpUtil.Companion.upload(4, 3);
                onAdSdkLis.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.AdSdkFeedHolder.setOnFeedListener:异常"));
                th.printStackTrace();
            }
        }

        public final void setRendered(boolean z) {
            this.isRendered = z;
        }

        public final void setType(int i) {
            this.type = i;
        }

        public final void showIn(Activity activity, final ViewGroup fl_adContainer, final OnAdSdkFeedListener onAdSdkFeedListener) {
            Intrinsics.checkNotNullParameter(fl_adContainer, "fl_adContainer");
            if (activity != null) {
                try {
                    this.context = activity;
                } catch (Throwable th) {
                    AdSdkHttpUtil.Companion.upload(4, 3);
                    if (onAdSdkFeedListener != null) {
                        onAdSdkFeedListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.AdSdkFeedHolder.showIn:异常"));
                    }
                    th.printStackTrace();
                    return;
                }
            }
            if (this.isClose) {
                fl_adContainer.getLayoutParams().height = 0;
                return;
            }
            fl_adContainer.getLayoutParams().height = -2;
            setOnFeedListener(new OnAdSdkFeedListener() { // from class: pro.dxys.ad.AdSdkFeed$AdSdkFeedHolder$showIn$2
                {
                    AdSdkFeed.AdSdkFeedHolder.this = this;
                }

                @Override // pro.dxys.ad.listener.OnAdSdkFeedListener
                public void onAdClick() {
                    OnAdSdkFeedListener onAdSdkFeedListener2 = onAdSdkFeedListener;
                    if (onAdSdkFeedListener2 != null) {
                        onAdSdkFeedListener2.onAdClick();
                    }
                }

                @Override // pro.dxys.ad.listener.OnAdSdkFeedListener
                public void onAdClose() {
                    fl_adContainer.removeAllViews();
                    AdSdkFeed.AdSdkFeedHolder.this.setClose(true);
                    OnAdSdkFeedListener onAdSdkFeedListener2 = onAdSdkFeedListener;
                    if (onAdSdkFeedListener2 != null) {
                        onAdSdkFeedListener2.onAdClose();
                    }
                }

                @Override // pro.dxys.ad.listener.OnAdSdkFeedListener
                public void onAdShow() {
                    OnAdSdkFeedListener onAdSdkFeedListener2 = onAdSdkFeedListener;
                    if (onAdSdkFeedListener2 != null) {
                        onAdSdkFeedListener2.onAdShow();
                    }
                }

                @Override // pro.dxys.ad.listener.OnAdSdkFeedListener
                public void onError(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    AdSdkHttpUtil.Companion.upload(4, 3);
                    OnAdSdkFeedListener onAdSdkFeedListener2 = onAdSdkFeedListener;
                    if (onAdSdkFeedListener2 != null) {
                        onAdSdkFeedListener2.onError(msg);
                    }
                }

                @Override // pro.dxys.ad.listener.OnAdSdkFeedListener
                public void onRender() {
                    View view = AdSdkFeed.AdSdkFeedHolder.this.getView();
                    if (fl_adContainer.getChildCount() <= 0 || fl_adContainer.getChildAt(0) != view) {
                        if (fl_adContainer.getChildCount() > 0) {
                            fl_adContainer.removeAllViews();
                        }
                        if (view != null && view.getParent() != null) {
                            ViewParent parent = view.getParent();
                            Objects.requireNonNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                            ((ViewGroup) parent).removeView(view);
                        }
                        fl_adContainer.addView(view, new ViewGroup.LayoutParams(-1, -2));
                        OnAdSdkFeedListener onAdSdkFeedListener2 = onAdSdkFeedListener;
                        if (onAdSdkFeedListener2 == null) {
                            return;
                        }
                        onAdSdkFeedListener2.onRender();
                    }
                }
            });
            render();
        }

        public final void showIn(ViewGroup fl_adContainer, OnAdSdkFeedListener onAdSdkFeedListener) {
            Intrinsics.checkNotNullParameter(fl_adContainer, "fl_adContainer");
            showIn(null, fl_adContainer, onAdSdkFeedListener);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\rJ9\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\u000f¨\u0006\u0012"}, d2 = {"Lpro/dxys/ad/AdSdkFeed$Companion;", "", "Landroid/app/Activity;", TTDownloadField.TT_ACTIVITY, "Landroid/view/ViewGroup;", "adContainer", "", "adWidthDp", "Lpro/dxys/ad/listener/OnAdSdkFeedListener;", "onAdSdkLis", "", "showOne", "(Landroid/app/Activity;Landroid/view/ViewGroup;ILpro/dxys/ad/listener/OnAdSdkFeedListener;)V", "(Landroid/app/Activity;Landroid/view/ViewGroup;Lpro/dxys/ad/listener/OnAdSdkFeedListener;)V", "adHeightDp", "(Landroid/app/Activity;Landroid/view/ViewGroup;IILpro/dxys/ad/listener/OnAdSdkFeedListener;)V", "<init>", "()V", "adsdk_release"}, k = 1, mv = {1, 4, 2})
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void showOne(Activity activity, final ViewGroup adContainer, int i, int i2, final OnAdSdkFeedListener onAdSdkFeedListener) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(adContainer, "adContainer");
            try {
                new AdSdkFeed(activity, 1, i, i2, new OnLoadAdSdkExpressListener() { // from class: pro.dxys.ad.AdSdkFeed$Companion$showOne$adsdkExpress$1
                    @Override // pro.dxys.ad.listener.OnLoadAdSdkExpressListener
                    public void onError(String str) {
                        AdSdkHttpUtil.Companion.upload(4, 3);
                        OnAdSdkFeedListener onAdSdkFeedListener2 = onAdSdkFeedListener;
                        if (onAdSdkFeedListener2 != null) {
                            onAdSdkFeedListener2.onError(str);
                        }
                    }

                    @Override // pro.dxys.ad.listener.OnLoadAdSdkExpressListener
                    public void onLoaded(List<AdSdkFeed.AdSdkFeedHolder> list) {
                        AdSdkFeed.AdSdkFeedHolder adSdkFeedHolder = list != null ? list.get(0) : null;
                        if (adSdkFeedHolder != null) {
                            adSdkFeedHolder.showIn(adContainer, onAdSdkFeedListener);
                            return;
                        }
                        AdSdkHttpUtil.Companion.upload(4, 3);
                        OnAdSdkFeedListener onAdSdkFeedListener2 = onAdSdkFeedListener;
                        if (onAdSdkFeedListener2 == null) {
                            return;
                        }
                        onAdSdkFeedListener2.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.Companion.showOne:加载失败"));
                    }
                }).load();
            } catch (Throwable th) {
                AdSdkHttpUtil.Companion.upload(4, 3);
                if (onAdSdkFeedListener != null) {
                    onAdSdkFeedListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.Companion.showOne:异常"));
                }
                th.printStackTrace();
            }
        }

        @JvmStatic
        public final void showOne(Activity activity, ViewGroup adContainer, int i, OnAdSdkFeedListener onAdSdkFeedListener) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(adContainer, "adContainer");
            showOne(activity, adContainer, i, 0, onAdSdkFeedListener);
        }

        @JvmStatic
        public final void showOne(Activity activity, ViewGroup adContainer, OnAdSdkFeedListener onAdSdkFeedListener) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(adContainer, "adContainer");
            showOne(activity, adContainer, 0, 0, onAdSdkFeedListener);
        }
    }

    public AdSdkFeed(Context activity, int i, int i2, int i3, OnLoadAdSdkExpressListener onLoadAdSdkExpressListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.adCount = i;
        this.adWidthDp = i2;
        this.adHeightDp = i3;
        this.onLoadLis = onLoadAdSdkExpressListener;
        this.adList = new ArrayList<>();
        this.state_success = 1;
        this.state_fail = 2;
        int i4 = this.state_wait;
        this.gdtState = i4;
        this.csjState = i4;
        this.ksState = i4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdSdkFeed(Context activity, int i, int i2, OnLoadAdSdkExpressListener onLoadAdSdkExpressListener) {
        this(activity, i, i2, 0, onLoadAdSdkExpressListener);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdSdkFeed(Context activity, int i, OnLoadAdSdkExpressListener onLoadAdSdkExpressListener) {
        this(activity, i, 0, 0, onLoadAdSdkExpressListener);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public static final /* synthetic */ AdSdkPlatformUtil access$getAdSdkPlatformUtil$p(AdSdkFeed adSdkFeed) {
        AdSdkPlatformUtil adSdkPlatformUtil = adSdkFeed.adSdkPlatformUtil;
        if (adSdkPlatformUtil == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adSdkPlatformUtil");
        }
        return adSdkPlatformUtil;
    }

    private final void addCsj2List() {
        try {
            List<TTNativeExpressAd> list = this.csjAdList;
            if (list == null) {
                AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.addCsj2List:csjAdList为空");
                return;
            }
            for (TTNativeExpressAd tTNativeExpressAd : list) {
                this.adList.add(new AdSdkFeedHolder(this.activity, tTNativeExpressAd, this.hasExit));
            }
        } catch (Throwable th) {
            AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.addCsj2List:异常");
            th.printStackTrace();
        }
    }

    private final void addGdt2List() {
        try {
            List<NativeExpressADView> list = this.gdtAdList;
            if (list == null) {
                AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.addGdt2List:gdtAdList为空");
                return;
            }
            for (NativeExpressADView nativeExpressADView : list) {
                this.adList.add(new AdSdkFeedHolder(this.activity, nativeExpressADView, this.hasExit));
            }
        } catch (Throwable th) {
            AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.addGdt2List:异常");
            th.printStackTrace();
        }
    }

    private final void addKs2List() {
        try {
            List<KsFeedAd> list = this.ksAdList;
            if (list == null) {
                AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.addKs2List:ksAdList为空");
                return;
            }
            for (KsFeedAd ksFeedAd : list) {
                this.adList.add(new AdSdkFeedHolder(this.activity, ksFeedAd, this.hasExit));
            }
        } catch (Throwable th) {
            AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.addKs2List:异常");
            th.printStackTrace();
        }
    }

    public final void checkFinish() {
        OnLoadAdSdkExpressListener onLoadAdSdkExpressListener;
        AdSdkLogger.Companion companion;
        String str;
        int i;
        int i2;
        try {
            AdSdkConfigBean.Data sConfig = AdSdk.Companion.getSConfig();
            if (sConfig != null) {
                int i3 = this.gdtState;
                int i4 = this.state_wait;
                if (i3 == i4 || (i = this.csjState) == i4 || (i2 = this.ksState) == i4) {
                    return;
                }
                int i5 = this.state_fail;
                if (i3 == i5 && i == i5 && i2 == i5) {
                    AdSdkHttpUtil.Companion.upload(4, 3);
                    onLoadAdSdkExpressListener = this.onLoadLis;
                    if (onLoadAdSdkExpressListener == null) {
                        return;
                    }
                    companion = AdSdkLogger.Companion;
                    str = "pro.dxys.ad.AdSdkFeed.checkFinish:加载失败,详情见日志AdSdk";
                } else {
                    String yuansheng1 = sConfig.getYuansheng1();
                    int hashCode = yuansheng1.hashCode();
                    if (hashCode != 99) {
                        if (hashCode != 103) {
                            if (hashCode == 107 && yuansheng1.equals(C0171.f403)) {
                                addKs2List();
                            }
                        } else if (yuansheng1.equals("g")) {
                            addGdt2List();
                        }
                    } else if (yuansheng1.equals("c")) {
                        addCsj2List();
                    }
                    String yuansheng2 = sConfig.getYuansheng2();
                    int hashCode2 = yuansheng2.hashCode();
                    if (hashCode2 != 99) {
                        if (hashCode2 != 103) {
                            if (hashCode2 == 107 && yuansheng2.equals(C0171.f403)) {
                                addKs2List();
                            }
                        } else if (yuansheng2.equals("g")) {
                            addGdt2List();
                        }
                    } else if (yuansheng2.equals("c")) {
                        addCsj2List();
                    }
                    String yuansheng3 = sConfig.getYuansheng3();
                    int hashCode3 = yuansheng3.hashCode();
                    if (hashCode3 != 99) {
                        if (hashCode3 != 103) {
                            if (hashCode3 == 107 && yuansheng3.equals(C0171.f403)) {
                                addKs2List();
                            }
                        } else if (yuansheng3.equals("g")) {
                            addGdt2List();
                        }
                    } else if (yuansheng3.equals("c")) {
                        addCsj2List();
                    }
                    if (this.adList.size() != 0) {
                        OnLoadAdSdkExpressListener onLoadAdSdkExpressListener2 = this.onLoadLis;
                        if (onLoadAdSdkExpressListener2 == null) {
                            return;
                        }
                        onLoadAdSdkExpressListener2.onLoaded(this.adList);
                        return;
                    }
                    AdSdkHttpUtil.Companion.upload(4, 3);
                    onLoadAdSdkExpressListener = this.onLoadLis;
                    if (onLoadAdSdkExpressListener == null) {
                        return;
                    }
                    companion = AdSdkLogger.Companion;
                    str = "pro.dxys.ad.AdSdkFeed.checkFinish:加载失败";
                }
            } else {
                AdSdkHttpUtil.Companion.upload(4, 3);
                onLoadAdSdkExpressListener = this.onLoadLis;
                if (onLoadAdSdkExpressListener == null) {
                    return;
                }
                companion = AdSdkLogger.Companion;
                str = "pro.dxys.ad.AdSdkFeed.checkFinish:AdSdk.sConfig为空:初始化未成功";
            }
            onLoadAdSdkExpressListener.onError(companion.e(str));
        } catch (Throwable th) {
            AdSdkHttpUtil.Companion.upload(4, 3);
            OnLoadAdSdkExpressListener onLoadAdSdkExpressListener3 = this.onLoadLis;
            if (onLoadAdSdkExpressListener3 != null) {
                onLoadAdSdkExpressListener3.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.checkFinish:异常"));
            }
            th.printStackTrace();
        }
    }

    public final void loadCsjOne(AdSdkConfigBean.Data data) {
        try {
            final AdSlot build = new AdSlot.Builder().setCodeId(this.isStopStatistic ? data.getCsjChapingYuansheng() : data.getCsjYuanshengheng()).setAdCount(1).setExpressViewAcceptedSize(this.adWidthDp, this.adHeightDp).setImageAcceptedSize(640, 320).build();
            TTAdManager adManager = TTAdSdk.getAdManager();
            if (adManager != null) {
                adManager.createAdNative(this.activity).loadNativeExpressAd(build, new TTAdNative.NativeExpressAdListener() { // from class: pro.dxys.ad.AdSdkFeed$loadCsjOne$$inlined$let$lambda$1
                    {
                        AdSdkFeed.this = this;
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener, com.bytedance.sdk.openadsdk.common.CommonListener
                    public void onError(int i, String str) {
                        int i2;
                        AdSdkFeed adSdkFeed = AdSdkFeed.this;
                        i2 = adSdkFeed.state_fail;
                        adSdkFeed.csjState = i2;
                        AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                        companion.e("pro.dxys.ad.AdSdkFeed.load:csj信息流失败 msg:" + str + " code:" + i);
                        AdSdkFeed.access$getAdSdkPlatformUtil$p(AdSdkFeed.this).failedPlatform("c");
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
                    public void onNativeExpressAdLoad(List<TTNativeExpressAd> list) {
                        int i;
                        boolean z;
                        boolean z2;
                        try {
                            AdSdkFeed adSdkFeed = AdSdkFeed.this;
                            i = adSdkFeed.state_success;
                            adSdkFeed.csjState = i;
                            AdSdkFeed.this.csjAdList = list;
                            ArrayList arrayList = new ArrayList();
                            Context activity = AdSdkFeed.this.getActivity();
                            TTNativeExpressAd tTNativeExpressAd = list != null ? list.get(0) : null;
                            z = AdSdkFeed.this.hasExit;
                            AdSdkFeed.AdSdkFeedHolder adSdkFeedHolder = new AdSdkFeed.AdSdkFeedHolder(activity, tTNativeExpressAd, z);
                            z2 = AdSdkFeed.this.isStopStatistic;
                            adSdkFeedHolder.setIsStopStatistic(z2);
                            adSdkFeedHolder.setAdSdkPlatformUtil(AdSdkFeed.access$getAdSdkPlatformUtil$p(AdSdkFeed.this));
                            arrayList.add(adSdkFeedHolder);
                            OnLoadAdSdkExpressListener onLoadLis = AdSdkFeed.this.getOnLoadLis();
                            if (onLoadLis == null) {
                                return;
                            }
                            onLoadLis.onLoaded(arrayList);
                        } catch (Throwable th) {
                            AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.loadCsjOne:异常");
                            AdSdkFeed.access$getAdSdkPlatformUtil$p(AdSdkFeed.this).failedPlatform("c");
                            th.printStackTrace();
                        }
                    }
                });
            } else {
                this.csjState = this.state_fail;
            }
        } catch (Throwable th) {
            AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.loadCsjOne:异常");
            AdSdkPlatformUtil adSdkPlatformUtil = this.adSdkPlatformUtil;
            if (adSdkPlatformUtil == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adSdkPlatformUtil");
            }
            adSdkPlatformUtil.failedPlatform("c");
            th.printStackTrace();
        }
    }

    public final void loadGdtOne(AdSdkConfigBean.Data data) {
        try {
            String gdtChapingYuansheng = this.isStopStatistic ? data.getGdtChapingYuansheng() : data.getGdtYuanshengheng();
            int i = this.adWidthDp;
            if (i == 0) {
                i = -1;
            }
            int i2 = this.adHeightDp;
            if (i2 == 0) {
                i2 = -2;
            }
            new NativeExpressAD(this.activity, new ADSize(i, i2), gdtChapingYuansheng, new NativeExpressAD.NativeExpressADListener() { // from class: pro.dxys.ad.AdSdkFeed$loadGdtOne$nativeExpressAD$1
                {
                    AdSdkFeed.this = this;
                }

                @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
                public void onADClicked(NativeExpressADView nativeExpressADView) {
                    ArrayList arrayList;
                    arrayList = AdSdkFeed.this.adList;
                    Iterator it = arrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "adList.iterator()");
                    while (it.hasNext()) {
                        AdSdkFeed.AdSdkFeedHolder adSdkFeedHolder = (AdSdkFeed.AdSdkFeedHolder) it.next();
                        if (adSdkFeedHolder.getType() == AdSdkFeed.AdSdkFeedHolder.Companion.getType_gdt()) {
                            adSdkFeedHolder.onGdtClick(nativeExpressADView);
                        }
                    }
                }

                @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
                public void onADClosed(NativeExpressADView nativeExpressADView) {
                    ArrayList arrayList;
                    arrayList = AdSdkFeed.this.adList;
                    Iterator it = arrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "adList.iterator()");
                    while (it.hasNext()) {
                        AdSdkFeed.AdSdkFeedHolder adSdkFeedHolder = (AdSdkFeed.AdSdkFeedHolder) it.next();
                        if (adSdkFeedHolder.getType() == AdSdkFeed.AdSdkFeedHolder.Companion.getType_gdt()) {
                            adSdkFeedHolder.onGdtAdClosed(nativeExpressADView);
                        }
                    }
                }

                @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
                public void onADExposure(NativeExpressADView nativeExpressADView) {
                    ArrayList arrayList;
                    arrayList = AdSdkFeed.this.adList;
                    Iterator it = arrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "adList.iterator()");
                    while (it.hasNext()) {
                        AdSdkFeed.AdSdkFeedHolder adSdkFeedHolder = (AdSdkFeed.AdSdkFeedHolder) it.next();
                        if (adSdkFeedHolder.getType() == AdSdkFeed.AdSdkFeedHolder.Companion.getType_gdt()) {
                            adSdkFeedHolder.onGdtExposed(nativeExpressADView);
                        }
                    }
                }

                @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
                public void onADLeftApplication(NativeExpressADView nativeExpressADView) {
                    ArrayList arrayList;
                    arrayList = AdSdkFeed.this.adList;
                    Iterator it = arrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "adList.iterator()");
                    while (it.hasNext()) {
                        AdSdkFeed.AdSdkFeedHolder adSdkFeedHolder = (AdSdkFeed.AdSdkFeedHolder) it.next();
                        if (adSdkFeedHolder.getType() == AdSdkFeed.AdSdkFeedHolder.Companion.getType_gdt()) {
                            adSdkFeedHolder.onGdtADLeftApplication(nativeExpressADView);
                        }
                    }
                }

                @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
                public void onADLoaded(List<NativeExpressADView> list) {
                    int i3;
                    boolean z;
                    boolean z2;
                    ArrayList arrayList;
                    ArrayList arrayList2;
                    try {
                        if (AdSdk.Companion.isOpenDownloadConfirm() && list != null) {
                            for (NativeExpressADView nativeExpressADView : list) {
                                nativeExpressADView.setDownloadConfirmListener(new DownloadConfirmListener() { // from class: pro.dxys.ad.AdSdkFeed$loadGdtOne$nativeExpressAD$1$onADLoaded$1$1
                                    @Override // com.qq.e.comm.compliance.DownloadConfirmListener
                                    public void onDownloadConfirm(Activity activity, int i4, String str, DownloadConfirmCallBack downloadConfirmCallBack) {
                                        new AdSdkDownloadApkConfirmDialogWebView(activity, i4, str, downloadConfirmCallBack).show();
                                    }
                                });
                            }
                        }
                        AdSdkFeed adSdkFeed = AdSdkFeed.this;
                        i3 = adSdkFeed.state_success;
                        adSdkFeed.gdtState = i3;
                        AdSdkFeed.this.gdtAdList = list;
                        Context activity = AdSdkFeed.this.getActivity();
                        NativeExpressADView nativeExpressADView2 = list != null ? list.get(0) : null;
                        z = AdSdkFeed.this.hasExit;
                        AdSdkFeed.AdSdkFeedHolder adSdkFeedHolder = new AdSdkFeed.AdSdkFeedHolder(activity, nativeExpressADView2, z);
                        z2 = AdSdkFeed.this.isStopStatistic;
                        adSdkFeedHolder.setIsStopStatistic(z2);
                        adSdkFeedHolder.setAdSdkPlatformUtil(AdSdkFeed.access$getAdSdkPlatformUtil$p(AdSdkFeed.this));
                        arrayList = AdSdkFeed.this.adList;
                        arrayList.add(adSdkFeedHolder);
                        OnLoadAdSdkExpressListener onLoadLis = AdSdkFeed.this.getOnLoadLis();
                        if (onLoadLis == null) {
                            return;
                        }
                        arrayList2 = AdSdkFeed.this.adList;
                        onLoadLis.onLoaded(arrayList2);
                    } catch (Throwable th) {
                        AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.loadGdtOne:异常");
                        AdSdkFeed.access$getAdSdkPlatformUtil$p(AdSdkFeed.this).failedPlatform("g");
                        th.printStackTrace();
                    }
                }

                @Override // com.qq.e.ads.NativeAbstractAD.BasicADListener
                public void onNoAD(AdError adError) {
                    int i3;
                    AdSdkFeed adSdkFeed = AdSdkFeed.this;
                    i3 = adSdkFeed.state_fail;
                    adSdkFeed.gdtState = i3;
                    AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                    StringBuilder sb = new StringBuilder();
                    sb.append("pro.dxys.ad.AdSdkFeed.load:gdt信息流失败 msg:");
                    Integer num = null;
                    sb.append(adError != null ? adError.getErrorMsg() : null);
                    sb.append(" code:");
                    if (adError != null) {
                        num = Integer.valueOf(adError.getErrorCode());
                    }
                    sb.append(num);
                    companion.e(sb.toString());
                    AdSdkFeed.access$getAdSdkPlatformUtil$p(AdSdkFeed.this).failedPlatform("g");
                }

                @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
                public void onRenderFail(NativeExpressADView nativeExpressADView) {
                    ArrayList arrayList;
                    arrayList = AdSdkFeed.this.adList;
                    Iterator it = arrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "adList.iterator()");
                    while (it.hasNext()) {
                        AdSdkFeed.AdSdkFeedHolder adSdkFeedHolder = (AdSdkFeed.AdSdkFeedHolder) it.next();
                        if (adSdkFeedHolder.getType() == AdSdkFeed.AdSdkFeedHolder.Companion.getType_gdt()) {
                            adSdkFeedHolder.onGdtRenderFail(nativeExpressADView);
                        }
                    }
                }

                @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
                public void onRenderSuccess(NativeExpressADView nativeExpressADView) {
                    ArrayList arrayList;
                    arrayList = AdSdkFeed.this.adList;
                    Iterator it = arrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "adList.iterator()");
                    while (it.hasNext()) {
                        AdSdkFeed.AdSdkFeedHolder adSdkFeedHolder = (AdSdkFeed.AdSdkFeedHolder) it.next();
                        if (adSdkFeedHolder.getType() == AdSdkFeed.AdSdkFeedHolder.Companion.getType_gdt()) {
                            adSdkFeedHolder.onGdtRenderSuccess(nativeExpressADView);
                        }
                    }
                }
            }).loadAD(1);
        } catch (Throwable th) {
            AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.loadGdtOne:异常");
            AdSdkPlatformUtil adSdkPlatformUtil = this.adSdkPlatformUtil;
            if (adSdkPlatformUtil == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adSdkPlatformUtil");
            }
            adSdkPlatformUtil.failedPlatform("g");
            th.printStackTrace();
        }
    }

    public final void loadOne(final AdSdkConfigBean.Data data) {
        try {
            AdSdkPlatformUtil adSdkPlatformUtil = new AdSdkPlatformUtil(AdSdkSPUtil.AdType_feed, data.getYuansheng1(), data.getYuansheng2(), data.getYuansheng3(), data.getYuanshengGdt(), data.getYuanshengCsj(), data.getYuanshengKs(), new AdSdkPlatformUtil.OnShowWhichPlatformLis() { // from class: pro.dxys.ad.AdSdkFeed$loadOne$1
                {
                    AdSdkFeed.this = this;
                }

                @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                public void onCsj() {
                    AdSdkFeed.this.loadCsjOne(data);
                }

                @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                public void onFailed(String s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                    AdSdkHttpUtil.Companion.upload(4, 3);
                    OnLoadAdSdkExpressListener onLoadLis = AdSdkFeed.this.getOnLoadLis();
                    if (onLoadLis != null) {
                        onLoadLis.onError(s);
                    }
                }

                @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                public void onGdt() {
                    AdSdkFeed.this.loadGdtOne(data);
                }

                @Override // pro.dxys.ad.util.AdSdkPlatformUtil.OnShowWhichPlatformLis
                public void onKs() {
                    AdSdkFeed.this.loadksOne(data);
                }
            });
            this.adSdkPlatformUtil = adSdkPlatformUtil;
            adSdkPlatformUtil.start();
        } catch (Throwable th) {
            AdSdkHttpUtil.Companion.upload(4, 3);
            OnLoadAdSdkExpressListener onLoadAdSdkExpressListener = this.onLoadLis;
            if (onLoadAdSdkExpressListener != null) {
                onLoadAdSdkExpressListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.loadOne:异常"));
            }
            th.printStackTrace();
        }
    }

    public final void loadksOne(AdSdkConfigBean.Data data) {
        try {
            String ksChapingYuansheng = this.isStopStatistic ? data.getKsChapingYuansheng() : data.getKsYuanshengheng();
            if (Intrinsics.areEqual(ksChapingYuansheng, "")) {
                this.ksState = this.state_fail;
                AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.load:id为空");
                AdSdkPlatformUtil adSdkPlatformUtil = this.adSdkPlatformUtil;
                if (adSdkPlatformUtil == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adSdkPlatformUtil");
                }
                adSdkPlatformUtil.failedPlatform(C0171.f403);
                return;
            }
            KsScene.Builder builder = new KsScene.Builder(Long.parseLong(ksChapingYuansheng));
            AdSdkUnitUtil adSdkUnitUtil = AdSdkUnitUtil.INSTANCE;
            final KsScene build = builder.width(adSdkUnitUtil.dp2px(this.activity, this.adWidthDp)).height(adSdkUnitUtil.dp2px(this.activity, this.adHeightDp)).adNum(1).build();
            KsLoadManager ksManager = AdSdk.Companion.getKsManager();
            if (ksManager != null) {
                ksManager.loadConfigFeedAd(build, new KsLoadManager.FeedAdListener() { // from class: pro.dxys.ad.AdSdkFeed$loadksOne$$inlined$let$lambda$1
                    {
                        AdSdkFeed.this = this;
                    }

                    @Override // com.kwad.sdk.api.KsLoadManager.FeedAdListener
                    public void onError(int i, String str) {
                        int i2;
                        AdSdkFeed adSdkFeed = AdSdkFeed.this;
                        i2 = adSdkFeed.state_fail;
                        adSdkFeed.ksState = i2;
                        AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                        companion.e("pro.dxys.ad.AdSdkFeed.load:ks信息流失败 msg:" + str + " code:" + i);
                        AdSdkFeed.access$getAdSdkPlatformUtil$p(AdSdkFeed.this).failedPlatform(C0171.f403);
                    }

                    @Override // com.kwad.sdk.api.KsLoadManager.FeedAdListener
                    public void onFeedAdLoad(List<KsFeedAd> list) {
                        int i;
                        boolean z;
                        boolean z2;
                        try {
                            AdSdkFeed adSdkFeed = AdSdkFeed.this;
                            i = adSdkFeed.state_success;
                            adSdkFeed.ksState = i;
                            AdSdkFeed.this.ksAdList = list;
                            ArrayList arrayList = new ArrayList();
                            Context activity = AdSdkFeed.this.getActivity();
                            KsFeedAd ksFeedAd = list != null ? list.get(0) : null;
                            z = AdSdkFeed.this.hasExit;
                            AdSdkFeed.AdSdkFeedHolder adSdkFeedHolder = new AdSdkFeed.AdSdkFeedHolder(activity, ksFeedAd, z);
                            z2 = AdSdkFeed.this.isStopStatistic;
                            adSdkFeedHolder.setIsStopStatistic(z2);
                            adSdkFeedHolder.setAdSdkPlatformUtil(AdSdkFeed.access$getAdSdkPlatformUtil$p(AdSdkFeed.this));
                            arrayList.add(adSdkFeedHolder);
                            OnLoadAdSdkExpressListener onLoadLis = AdSdkFeed.this.getOnLoadLis();
                            if (onLoadLis == null) {
                                return;
                            }
                            onLoadLis.onLoaded(arrayList);
                        } catch (Throwable th) {
                            AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.load:ks未初始化");
                            AdSdkFeed.access$getAdSdkPlatformUtil$p(AdSdkFeed.this).failedPlatform(C0171.f403);
                            th.printStackTrace();
                        }
                    }
                });
                return;
            }
            AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.load:ks未初始化");
            AdSdkPlatformUtil adSdkPlatformUtil2 = this.adSdkPlatformUtil;
            if (adSdkPlatformUtil2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adSdkPlatformUtil");
            }
            adSdkPlatformUtil2.failedPlatform(C0171.f403);
        } catch (Throwable th) {
            AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.loadksOne:异常");
            AdSdkPlatformUtil adSdkPlatformUtil3 = this.adSdkPlatformUtil;
            if (adSdkPlatformUtil3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adSdkPlatformUtil");
            }
            adSdkPlatformUtil3.failedPlatform(C0171.f403);
            th.printStackTrace();
        }
    }

    @JvmStatic
    public static final void showOne(Activity activity, ViewGroup viewGroup, int i, int i2, OnAdSdkFeedListener onAdSdkFeedListener) {
        Companion.showOne(activity, viewGroup, i, i2, onAdSdkFeedListener);
    }

    @JvmStatic
    public static final void showOne(Activity activity, ViewGroup viewGroup, int i, OnAdSdkFeedListener onAdSdkFeedListener) {
        Companion.showOne(activity, viewGroup, i, onAdSdkFeedListener);
    }

    @JvmStatic
    public static final void showOne(Activity activity, ViewGroup viewGroup, OnAdSdkFeedListener onAdSdkFeedListener) {
        Companion.showOne(activity, viewGroup, onAdSdkFeedListener);
    }

    public final Context getActivity() {
        return this.activity;
    }

    public final int getAdCount() {
        return this.adCount;
    }

    public final int getAdHeightDp() {
        return this.adHeightDp;
    }

    public final int getAdWidthDp() {
        return this.adWidthDp;
    }

    public final OnLoadAdSdkExpressListener getOnLoadLis() {
        return this.onLoadLis;
    }

    public final void load() {
        try {
            AdSdk.Companion.checkIsInitFinish(new AdSdkFeed$load$1(this));
        } catch (Throwable th) {
            AdSdkHttpUtil.Companion.upload(4, 3);
            OnLoadAdSdkExpressListener onLoadAdSdkExpressListener = this.onLoadLis;
            if (onLoadAdSdkExpressListener != null) {
                onLoadAdSdkExpressListener.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkFeed.load:异常"));
            }
            th.printStackTrace();
        }
    }

    public final void setHasExit(boolean z) {
        this.hasExit = z;
    }

    public final void stopStatistic() {
        this.isStopStatistic = true;
    }
}
