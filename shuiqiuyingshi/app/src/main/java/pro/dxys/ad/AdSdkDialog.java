package pro.dxys.ad;

import android.app.Activity;
import com.umeng.analytics.pro.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import pro.dxys.ad.AdSdk;
import pro.dxys.ad.bean.AdSdkConfigBean;
import pro.dxys.ad.listener.OnAdSdkDialogListener;
import pro.dxys.ad.util.AdSdkDialogUtil;
import pro.dxys.ad.util.AdSdkLogger;
import pro.dxys.ad.util.AdSdkSPUtil;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010<\u001a\u00020;\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b@\u0010AB\u001b\b\u0016\u0012\u0006\u0010<\u001a\u00020;\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b@\u0010BJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bR\u0016\u0010\u000b\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\fR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\fR\u0016\u0010\u0016\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\fR\u0016\u0010\u0017\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\fR\u0019\u0010\u0019\u001a\u00020\u00188\u0006@\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0010R\"\u0010#\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0010\u001a\u0004\b$\u0010\u0012\"\u0004\b%\u0010\u0014R$\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010.\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0019\u0010<\u001a\u00020;8\u0006@\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?¨\u0006C"}, d2 = {"Lpro/dxys/ad/AdSdkDialog;", "", "", "hasVoice", "", "setHasVoice", "(Z)V", "dismiss", "()V", "load", "show", "isThisCalledLoad", "Z", "dialog3CalledLoaded", "", "platform_dialog2", "Ljava/lang/String;", "getPlatform_dialog2", "()Ljava/lang/String;", "setPlatform_dialog2", "(Ljava/lang/String;)V", "isNeedShowWhenLoad", "dialog2CalledLoaded", "isShowed", "", "widthDp", "I", "getWidthDp", "()I", "Lpro/dxys/ad/listener/OnAdSdkDialogListener;", "onLis", "Lpro/dxys/ad/listener/OnAdSdkDialogListener;", "getOnLis", "()Lpro/dxys/ad/listener/OnAdSdkDialogListener;", "showPlatform", "platform_dialog3", "getPlatform_dialog3", "setPlatform_dialog3", "Lpro/dxys/ad/AdSdkDI3;", "dialog3", "Lpro/dxys/ad/AdSdkDI3;", "getDialog3", "()Lpro/dxys/ad/AdSdkDI3;", "setDialog3", "(Lpro/dxys/ad/AdSdkDI3;)V", "Lpro/dxys/ad/AdSdkDF2;", "dialog2", "Lpro/dxys/ad/AdSdkDF2;", "getDialog2", "()Lpro/dxys/ad/AdSdkDF2;", "setDialog2", "(Lpro/dxys/ad/AdSdkDF2;)V", "Lpro/dxys/ad/util/AdSdkDialogUtil;", "adSdkDialogUtil", "Lpro/dxys/ad/util/AdSdkDialogUtil;", "getAdSdkDialogUtil", "()Lpro/dxys/ad/util/AdSdkDialogUtil;", "setAdSdkDialogUtil", "(Lpro/dxys/ad/util/AdSdkDialogUtil;)V", "Landroid/app/Activity;", d.R, "Landroid/app/Activity;", "getContext", "()Landroid/app/Activity;", "<init>", "(Landroid/app/Activity;ILpro/dxys/ad/listener/OnAdSdkDialogListener;)V", "(Landroid/app/Activity;Lpro/dxys/ad/listener/OnAdSdkDialogListener;)V", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkDialog {
    public AdSdkDialogUtil adSdkDialogUtil;
    private final Activity context;
    private AdSdkDF2 dialog2;
    private boolean dialog2CalledLoaded;
    private AdSdkDI3 dialog3;
    private boolean dialog3CalledLoaded;
    private boolean isNeedShowWhenLoad;
    private boolean isShowed;
    private boolean isThisCalledLoad;
    private final OnAdSdkDialogListener onLis;
    private String platform_dialog2;
    private String platform_dialog3;
    private String showPlatform;
    private final int widthDp;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"pro/dxys/ad/AdSdkDialog$1", "Lpro/dxys/ad/AdSdk$OnAdSdkInitListener;", "", "onSuccess", "()V", "onFailed", "adsdk_release"}, k = 1, mv = {1, 4, 2})
    /* renamed from: pro.dxys.ad.AdSdkDialog$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 implements AdSdk.OnAdSdkInitListener {
        public AnonymousClass1() {
        }

        @Override // pro.dxys.ad.AdSdk.OnAdSdkInitListener
        public void onFailed() {
            AdSdkLogger.Companion.e("AdsdkDialog init 初始化失败");
        }

        @Override // pro.dxys.ad.AdSdk.OnAdSdkInitListener
        public void onSuccess() {
            try {
                AdSdkConfigBean.Data sConfig = AdSdk.Companion.getSConfig();
                if (sConfig == null) {
                    return;
                }
                AdSdkDialog adSdkDialog = AdSdkDialog.this;
                String str = "c";
                String str2 = sConfig.isChapingYuansheng() == 1 ? "g" : str;
                if (sConfig.isChapingYuansheng() != 1) {
                    str = "g";
                }
                adSdkDialog.setAdSdkDialogUtil(new AdSdkDialogUtil(AdSdkSPUtil.AdType_chapingyuansheng, str2, str, "", sConfig.getChapingYuansheng2(), sConfig.getChapingYuansheng3(), 0, new AdSdkDialogUtil.OnShowWhichPlatformLis() { // from class: pro.dxys.ad.AdSdkDialog$1$onSuccess$$inlined$let$lambda$1
                    @Override // pro.dxys.ad.util.AdSdkDialogUtil.OnShowWhichPlatformLis
                    public void onCsj() {
                        boolean z;
                        boolean z2;
                        boolean z3;
                        AdSdkDI3 dialog3;
                        AdSdkDI3 dialog32;
                        AdSdkDialog adSdkDialog2 = AdSdkDialog.this;
                        adSdkDialog2.showPlatform = adSdkDialog2.getPlatform_dialog3();
                        AdSdkDialog adSdkDialog3 = AdSdkDialog.this;
                        adSdkDialog3.setDialog3(new AdSdkDI3(adSdkDialog3.getContext(), new OnAdSdkDialogListener() { // from class: pro.dxys.ad.AdSdkDialog$1$onSuccess$$inlined$let$lambda$1.2
                            @Override // pro.dxys.ad.listener.OnAdSdkDialogListener
                            public void onAdClick() {
                                OnAdSdkDialogListener onLis = AdSdkDialog.this.getOnLis();
                                if (onLis != null) {
                                    onLis.onAdClick();
                                }
                            }

                            @Override // pro.dxys.ad.listener.OnAdSdkDialogListener
                            public void onAdClose() {
                                OnAdSdkDialogListener onLis = AdSdkDialog.this.getOnLis();
                                if (onLis != null) {
                                    onLis.onAdClose();
                                }
                            }

                            @Override // pro.dxys.ad.listener.OnAdSdkDialogListener
                            public void onAdShow() {
                                OnAdSdkDialogListener onLis = AdSdkDialog.this.getOnLis();
                                if (onLis != null) {
                                    onLis.onAdShow();
                                }
                                AdSdkDialog.this.getAdSdkDialogUtil().success("c");
                            }

                            @Override // pro.dxys.ad.listener.OnAdSdkDialogListener
                            public void onError(String str3) {
                                boolean z4;
                                AdSdkDialog.this.setDialog3(null);
                                z4 = AdSdkDialog.this.isShowed;
                                if (z4) {
                                    AdSdkDialog.this.isNeedShowWhenLoad = true;
                                }
                                AdSdkDialog.this.getAdSdkDialogUtil().failedPlatform("c");
                            }

                            @Override // pro.dxys.ad.listener.OnAdSdkDialogListener
                            public void onLoaded() {
                                OnAdSdkDialogListener onLis = AdSdkDialog.this.getOnLis();
                                if (onLis != null) {
                                    onLis.onLoaded();
                                }
                            }
                        }));
                        z = AdSdkDialog.this.isNeedShowWhenLoad;
                        if (z && (dialog32 = AdSdkDialog.this.getDialog3()) != null) {
                            AdSdkDialog.this.dialog3CalledLoaded = true;
                            dialog32.show();
                        }
                        z2 = AdSdkDialog.this.isThisCalledLoad;
                        if (z2) {
                            z3 = AdSdkDialog.this.dialog3CalledLoaded;
                            if (z3 || (dialog3 = AdSdkDialog.this.getDialog3()) == null) {
                                return;
                            }
                            AdSdkDialog.this.dialog3CalledLoaded = true;
                            dialog3.load();
                        }
                    }

                    @Override // pro.dxys.ad.util.AdSdkDialogUtil.OnShowWhichPlatformLis
                    public void onFailed(String s) {
                        Intrinsics.checkNotNullParameter(s, "s");
                        OnAdSdkDialogListener onLis = AdSdkDialog.this.getOnLis();
                        if (onLis != null) {
                            AdSdkLogger.Companion companion = AdSdkLogger.Companion;
                            onLis.onError(companion.e("pro.dxys.ad.AdSdkDialog.init:" + s));
                        }
                    }

                    @Override // pro.dxys.ad.util.AdSdkDialogUtil.OnShowWhichPlatformLis
                    public void onGdt() {
                        boolean z;
                        boolean z2;
                        boolean z3;
                        AdSdkDF2 dialog2;
                        AdSdkDF2 dialog22;
                        AdSdkDialog adSdkDialog2 = AdSdkDialog.this;
                        adSdkDialog2.showPlatform = adSdkDialog2.getPlatform_dialog2();
                        AdSdkDialog.this.setDialog2(new AdSdkDF2(AdSdkDialog.this.getContext(), AdSdkDialog.this.getWidthDp(), new OnAdSdkDialogListener() { // from class: pro.dxys.ad.AdSdkDialog$1$onSuccess$$inlined$let$lambda$1.1
                            @Override // pro.dxys.ad.listener.OnAdSdkDialogListener
                            public void onAdClick() {
                                OnAdSdkDialogListener onLis = AdSdkDialog.this.getOnLis();
                                if (onLis != null) {
                                    onLis.onAdClick();
                                }
                            }

                            @Override // pro.dxys.ad.listener.OnAdSdkDialogListener
                            public void onAdClose() {
                                OnAdSdkDialogListener onLis = AdSdkDialog.this.getOnLis();
                                if (onLis != null) {
                                    onLis.onAdClose();
                                }
                            }

                            @Override // pro.dxys.ad.listener.OnAdSdkDialogListener
                            public void onAdShow() {
                                OnAdSdkDialogListener onLis = AdSdkDialog.this.getOnLis();
                                if (onLis != null) {
                                    onLis.onAdShow();
                                }
                                AdSdkDialog.this.getAdSdkDialogUtil().success("g");
                            }

                            @Override // pro.dxys.ad.listener.OnAdSdkDialogListener
                            public void onError(String str3) {
                                boolean z4;
                                AdSdkDialog.this.setDialog2(null);
                                z4 = AdSdkDialog.this.isShowed;
                                if (z4) {
                                    AdSdkDialog.this.isNeedShowWhenLoad = true;
                                }
                                AdSdkDialog.this.getAdSdkDialogUtil().failedPlatform("g");
                            }

                            @Override // pro.dxys.ad.listener.OnAdSdkDialogListener
                            public void onLoaded() {
                                OnAdSdkDialogListener onLis = AdSdkDialog.this.getOnLis();
                                if (onLis != null) {
                                    onLis.onLoaded();
                                }
                            }
                        }));
                        z = AdSdkDialog.this.isNeedShowWhenLoad;
                        if (z && (dialog22 = AdSdkDialog.this.getDialog2()) != null) {
                            AdSdkDialog.this.dialog2CalledLoaded = true;
                            dialog22.show();
                        }
                        z2 = AdSdkDialog.this.isThisCalledLoad;
                        if (z2) {
                            z3 = AdSdkDialog.this.dialog2CalledLoaded;
                            if (z3 || (dialog2 = AdSdkDialog.this.getDialog2()) == null) {
                                return;
                            }
                            AdSdkDialog.this.dialog2CalledLoaded = true;
                            dialog2.load();
                        }
                    }

                    @Override // pro.dxys.ad.util.AdSdkDialogUtil.OnShowWhichPlatformLis
                    public void onKs() {
                    }
                }));
                AdSdkDialog.this.getAdSdkDialogUtil().start();
            } catch (Exception e) {
                OnAdSdkDialogListener onLis = AdSdkDialog.this.getOnLis();
                if (onLis != null) {
                    onLis.onError(AdSdkLogger.Companion.e("pro.dxys.ad.AdSdkDialog.init:异常"));
                }
                e.printStackTrace();
            }
        }
    }

    public AdSdkDialog(Activity context, int i, OnAdSdkDialogListener onAdSdkDialogListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.widthDp = i;
        this.onLis = onAdSdkDialogListener;
        this.showPlatform = "";
        this.platform_dialog2 = "platform_dialog2";
        this.platform_dialog3 = "platform_dialog3";
        AdSdk.Companion.checkIsInitFinish(new AnonymousClass1());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdSdkDialog(Activity context, OnAdSdkDialogListener onAdSdkDialogListener) {
        this(context, 0, onAdSdkDialogListener);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void dismiss() {
        AdSdkDF2 adSdkDF2 = this.dialog2;
        if (adSdkDF2 != null) {
            adSdkDF2.dismiss();
        }
    }

    public final AdSdkDialogUtil getAdSdkDialogUtil() {
        AdSdkDialogUtil adSdkDialogUtil = this.adSdkDialogUtil;
        if (adSdkDialogUtil == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adSdkDialogUtil");
        }
        return adSdkDialogUtil;
    }

    public final Activity getContext() {
        return this.context;
    }

    public final AdSdkDF2 getDialog2() {
        return this.dialog2;
    }

    public final AdSdkDI3 getDialog3() {
        return this.dialog3;
    }

    public final OnAdSdkDialogListener getOnLis() {
        return this.onLis;
    }

    public final String getPlatform_dialog2() {
        return this.platform_dialog2;
    }

    public final String getPlatform_dialog3() {
        return this.platform_dialog3;
    }

    public final int getWidthDp() {
        return this.widthDp;
    }

    public final void load() {
        this.isThisCalledLoad = true;
        AdSdk.Companion.checkIsInitFinish(new AdSdk.OnAdSdkInitListener() { // from class: pro.dxys.ad.AdSdkDialog$load$1
            @Override // pro.dxys.ad.AdSdk.OnAdSdkInitListener
            public void onFailed() {
                OnAdSdkDialogListener onLis = AdSdkDialog.this.getOnLis();
                if (onLis != null) {
                    onLis.onError(AdSdkLogger.Companion.e("AdsdkDialog load 初始化失败"));
                }
            }

            @Override // pro.dxys.ad.AdSdk.OnAdSdkInitListener
            public void onSuccess() {
                AdSdkDF2 dialog2 = AdSdkDialog.this.getDialog2();
                if (dialog2 != null) {
                    AdSdkDialog.this.dialog2CalledLoaded = true;
                    dialog2.load();
                }
                AdSdkDI3 dialog3 = AdSdkDialog.this.getDialog3();
                if (dialog3 != null) {
                    dialog3.load();
                    AdSdkDialog.this.dialog3CalledLoaded = true;
                }
            }
        });
    }

    public final void setAdSdkDialogUtil(AdSdkDialogUtil adSdkDialogUtil) {
        Intrinsics.checkNotNullParameter(adSdkDialogUtil, "<set-?>");
        this.adSdkDialogUtil = adSdkDialogUtil;
    }

    public final void setDialog2(AdSdkDF2 adSdkDF2) {
        this.dialog2 = adSdkDF2;
    }

    public final void setDialog3(AdSdkDI3 adSdkDI3) {
        this.dialog3 = adSdkDI3;
    }

    public final void setHasVoice(boolean z) {
        AdSdkDI3 adSdkDI3 = this.dialog3;
        if (adSdkDI3 != null) {
            adSdkDI3.setHasVoice(z);
        }
    }

    public final void setPlatform_dialog2(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.platform_dialog2 = str;
    }

    public final void setPlatform_dialog3(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.platform_dialog3 = str;
    }

    public final void show() {
        AdSdk.Companion.checkIsInitFinish(new AdSdk.OnAdSdkInitListener() { // from class: pro.dxys.ad.AdSdkDialog$show$1
            @Override // pro.dxys.ad.AdSdk.OnAdSdkInitListener
            public void onFailed() {
                AdSdkLogger.Companion.e("AdsdkDialog show 初始化失败");
            }

            @Override // pro.dxys.ad.AdSdk.OnAdSdkInitListener
            public void onSuccess() {
                boolean z;
                z = AdSdkDialog.this.isShowed;
                if (z) {
                    OnAdSdkDialogListener onLis = AdSdkDialog.this.getOnLis();
                    if (onLis == null) {
                        return;
                    }
                    onLis.onError("一个广告对象只能展示一次");
                    return;
                }
                AdSdkDialog.this.isShowed = true;
                AdSdkDF2 dialog2 = AdSdkDialog.this.getDialog2();
                if (dialog2 != null) {
                    AdSdkDialog.this.dialog2CalledLoaded = true;
                    dialog2.show();
                }
                AdSdkDI3 dialog3 = AdSdkDialog.this.getDialog3();
                if (dialog3 == null) {
                    return;
                }
                AdSdkDialog.this.dialog3CalledLoaded = true;
                dialog3.show();
            }
        });
    }
}
