package pro.dxys.ad;

import android.content.Context;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import com.umeng.analytics.pro.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import pro.dxys.ad.AdSdk;
import pro.dxys.ad.listener.OnAdSdkSplashListener;
import pro.dxys.ad.util.AdSdkDialogUtil;
import pro.dxys.ad.util.AdSdkLogger;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b7\u00108J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0010\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0010\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0015R\u0019\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\"\u0010#\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0015\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0019\u0010(\u001a\u00020'8\u0006@\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u0010\u0013R\"\u00101\u001a\u0002008\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00069"}, d2 = {"Lpro/dxys/ad/AdSdkSplash;", "", "", "success", "", NotificationCompat.CATEGORY_MESSAGE, "", "onCompleteSplash", "(ZLjava/lang/String;)V", "load", "()V", "", "widthPx", "heightPx", "loadWithSize", "(II)V", "show", "Landroid/view/ViewGroup;", "adContainer", "(Landroid/view/ViewGroup;)V", "isCalledShow", "Z", "isNeedShowWhenLoaded", "Lpro/dxys/ad/AdSdkS;", "adSdkS", "Lpro/dxys/ad/AdSdkS;", "Lpro/dxys/ad/AdSdkSF;", "adSdkSF", "Lpro/dxys/ad/AdSdkSF;", "isCalledLoad", "Landroid/content/Context;", d.R, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "isCompleted", "()Z", "setCompleted", "(Z)V", "Lpro/dxys/ad/listener/OnAdSdkSplashListener;", "onLis", "Lpro/dxys/ad/listener/OnAdSdkSplashListener;", "getOnLis", "()Lpro/dxys/ad/listener/OnAdSdkSplashListener;", "Landroid/view/ViewGroup;", "getAdContainer", "()Landroid/view/ViewGroup;", "setAdContainer", "Lpro/dxys/ad/util/AdSdkDialogUtil;", "adSdkDialogUtil", "Lpro/dxys/ad/util/AdSdkDialogUtil;", "getAdSdkDialogUtil", "()Lpro/dxys/ad/util/AdSdkDialogUtil;", "setAdSdkDialogUtil", "(Lpro/dxys/ad/util/AdSdkDialogUtil;)V", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;Lpro/dxys/ad/listener/OnAdSdkSplashListener;)V", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkSplash {
    private ViewGroup adContainer;
    public AdSdkDialogUtil adSdkDialogUtil;
    private AdSdkS adSdkS;
    private AdSdkSF adSdkSF;
    private final Context context;
    private boolean isCalledLoad;
    private boolean isCalledShow;
    private boolean isCompleted;
    private boolean isNeedShowWhenLoaded;
    private final OnAdSdkSplashListener onLis;

    public AdSdkSplash(Context context, ViewGroup viewGroup, OnAdSdkSplashListener onLis) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onLis, "onLis");
        this.context = context;
        this.adContainer = viewGroup;
        this.onLis = onLis;
    }

    public final void onCompleteSplash(boolean z, String str) {
        AdSdkLogger.Companion companion = AdSdkLogger.Companion;
        companion.e("onComplete " + z + ' ' + str);
        if (this.isCompleted) {
            return;
        }
        this.isCompleted = true;
        this.onLis.onComplete(Boolean.valueOf(z), str);
    }

    public final ViewGroup getAdContainer() {
        return this.adContainer;
    }

    public final AdSdkDialogUtil getAdSdkDialogUtil() {
        AdSdkDialogUtil adSdkDialogUtil = this.adSdkDialogUtil;
        if (adSdkDialogUtil == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adSdkDialogUtil");
        }
        return adSdkDialogUtil;
    }

    public final Context getContext() {
        return this.context;
    }

    public final OnAdSdkSplashListener getOnLis() {
        return this.onLis;
    }

    public final boolean isCompleted() {
        return this.isCompleted;
    }

    public final void load() {
        loadWithSize(0, 0);
    }

    public final void loadWithSize(int i, int i2) {
        AdSdk.Companion companion = AdSdk.Companion;
        if (!companion.isCalledInit()) {
            onCompleteSplash(false, "pro.dxys.ad.AdSdkSplash.load:未调用初始化");
            return;
        }
        this.isCalledLoad = true;
        companion.checkIsInitFinish(new AdSdkSplash$loadWithSize$1(this, i, i2));
    }

    public final void setAdContainer(ViewGroup viewGroup) {
        this.adContainer = viewGroup;
    }

    public final void setAdSdkDialogUtil(AdSdkDialogUtil adSdkDialogUtil) {
        Intrinsics.checkNotNullParameter(adSdkDialogUtil, "<set-?>");
        this.adSdkDialogUtil = adSdkDialogUtil;
    }

    public final void setCompleted(boolean z) {
        this.isCompleted = z;
    }

    public final void show() {
        show(null);
    }

    public final void show(ViewGroup viewGroup) {
        String str;
        if (viewGroup == null && this.adContainer == null) {
            str = "pro.dxys.ad.AdSdkS.show:展示时仍未传入广告容器";
        } else {
            if (viewGroup != null) {
                this.adContainer = viewGroup;
            }
            ViewGroup viewGroup2 = this.adContainer;
            if (viewGroup2 != null) {
                Intrinsics.checkNotNull(viewGroup2);
                if (viewGroup2.getVisibility() != 0) {
                    str = "pro.dxys.ad.AdSdkS.show:展示时广告容器不可见";
                }
            }
            if (!this.isCalledShow) {
                this.isCalledShow = true;
                if (!this.isCalledLoad) {
                    this.isNeedShowWhenLoaded = true;
                    load();
                    return;
                } else if (viewGroup != null) {
                    AdSdkS adSdkS = this.adSdkS;
                    if (adSdkS != null) {
                        adSdkS.show(viewGroup);
                    }
                    AdSdkSF adSdkSF = this.adSdkSF;
                    if (adSdkSF == null) {
                        return;
                    }
                    adSdkSF.show(viewGroup);
                    return;
                } else {
                    AdSdkS adSdkS2 = this.adSdkS;
                    if (adSdkS2 != null) {
                        adSdkS2.show();
                    }
                    AdSdkSF adSdkSF2 = this.adSdkSF;
                    if (adSdkSF2 == null) {
                        return;
                    }
                    adSdkSF2.show();
                    return;
                }
            }
            str = "pro.dxys.ad.AdSdkSplash.show:一个广告对象只能展示一次";
        }
        onCompleteSplash(false, str);
    }
}
