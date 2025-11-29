package com.niming.weipa.browser.utils;

import android.app.Activity;
import android.content.Context;
import android.webkit.JavascriptInterface;
import androidx.core.app.NotificationCompat;
import com.alipay.sdk.widget.C1509d;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lxj.xpopup.PhotosInfoModel;
import com.lxj.xpopup.core.PrivatePhotoPopupView;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.SignInModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.notice.PrivatePhotoDialogFragment;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.discovered.DiscoveredDetailActivity2;
import com.niming.weipa.p274ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.p274ui.feedback.FeedbackReplyActivity;
import com.niming.weipa.p274ui.focus_on.activity.LouFengDetailActivity;
import com.niming.weipa.p274ui.focus_on.interfac.PrivatePhotoDialogOption;
import com.niming.weipa.p274ui.login.LoginActivity;
import com.niming.weipa.p274ui.main.SignInDetailActivity;
import com.niming.weipa.p274ui.profile.FocusOnActivity;
import com.niming.weipa.p274ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.p274ui.promote.InviteRecordActivity;
import com.niming.weipa.p274ui.vip.DiamondDetailActivity;
import com.niming.weipa.p274ui.vip.VipDetailActivity3;
import com.niming.weipa.share.ShareActivity;
import com.niming.weipa.share.ShareViewModel;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.PrivatePhotoDialogUtil;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class AndroidInterface {
    private Context context;

    @JavascriptInterface
    public void showVideo(String str, String str2) {
    }

    public AndroidInterface(Context context) {
        this.context = context;
    }

    @JavascriptInterface
    public void jumpAd(String str) {
        ActivityJumpUtil.m6492a((Activity) this.context, str, false);
    }

    @JavascriptInterface
    public void jumpLabelDetail(String str, String str2) {
        try {
            DiscoverRecommendModel.DataBean dataBean = new DiscoverRecommendModel.DataBean();
            dataBean.setKeys_title(str2);
            dataBean.setKey_id(Integer.parseInt(str));
            DiscoveredDetailActivity2.f27116c.m8751a(this.context, dataBean);
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public void jumpPrivatePhoto(String str) {
        try {
            photosInfo(Integer.parseInt(str));
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public void jumpLouFeng(String str) {
        try {
            LouFengDetailActivity.f27489a.m8386a(this.context, Integer.parseInt(str));
        } catch (Exception unused) {
            ToastUtils.m26597a("骚后重新加载 " + str);
        }
    }

    @JavascriptInterface
    public void jumpVideoDetail(String str) {
        ActivityJumpUtil.m6492a((Activity) this.context, "video://" + str, false);
    }

    @JavascriptInterface
    public void jumpPersonPage(String str) {
        VideoInfo2 videoInfo2 = new VideoInfo2();
        VideoInfo2.UserBean userBean = new VideoInfo2.UserBean();
        userBean.setCode(str);
        videoInfo2.setUser(userBean);
        PersonalHomePageActivity.m7324a(this.context, videoInfo2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @JavascriptInterface
    public void jumpIntent(String str) {
        char c;
        switch (str.hashCode()) {
            case -2001805255:
                if (str.equals("bandPhone")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1059508372:
                if (str.equals("myfans")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -182170699:
                if (str.equals("myinvite")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 3015911:
                if (str.equals(C1509d.f10058l)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 3530173:
                if (str.equals("sign")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 109400031:
                if (str.equals(FirebaseAnalytics.C4011a.f22879s)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 883661939:
                if (str.equals("chargeDiamonds")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1515385516:
                if (str.equals("myfocus")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 1569767625:
                if (str.equals("chargeVip")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1984153269:
                if (str.equals(NotificationCompat.f2842ao)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                ((Activity) this.context).finish();
                return;
            case 1:
                ShareActivity.newInstance(this.context, new ShareViewModel.ShareText(getShareText()));
                return;
            case 2:
                VipDetailActivity3.f28800b.m6720a(this.context);
                return;
            case 3:
                DiamondDetailActivity.f28780b.m6755a(this.context);
                return;
            case 4:
                LoginActivity.m7672a(this.context, 2);
                return;
            case 5:
                userSign();
                return;
            case 6:
                FeedbackReplyActivity.m8585a(this.context);
                return;
            case 7:
                FocusOnActivity.m7557a(this.context, CommonExt.m6452b().getCode(), FocusOnActivity.f28183c, true, FocusOnActivity.f28187g);
                return;
            case '\b':
                FocusOnActivity.m7557a(this.context, CommonExt.m6452b().getCode(), FocusOnActivity.f28182b, true, FocusOnActivity.f28187g);
                return;
            case '\t':
                InviteRecordActivity.m7140a(this.context);
                return;
            default:
                return;
        }
    }

    @JavascriptInterface
    public void onClickBack() {
        ((Activity) this.context).finish();
    }

    @JavascriptInterface
    public void onClickShare() {
        ShareActivity.newInstance(this.context, new ShareViewModel.ShareText(getShareText()));
    }

    @JavascriptInterface
    public String getUserCode() {
        return CommonExt.m6452b().getCode();
    }

    @JavascriptInterface
    public int getBarHeight() {
        return SizeUtils.m26793b(BarUtils.m26436a());
    }

    public String getShareText() {
        return ((AuthLoginDeviceModel) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26853i, (Class<Object>) AuthLoginDeviceModel.class)).getConfig().getSys().getShare_text();
    }

    private void userSign() {
        HttpHelper2.m8877a().m8813l(new AbsHttpCallback() { // from class: com.niming.weipa.browser.utils.AndroidInterface.1
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    SignInModel signInModel = (SignInModel) JSONUtil.m9779a(result.getData(), SignInModel.class);
                    if (signInModel != null) {
                        SignInDetailActivity.f28156c.m7608a(AndroidInterface.this.context, signInModel);
                        return;
                    }
                    return;
                }
                ToastUtils.m26597a(result.getMessage());
            }
        });
    }

    private void photosInfo(int i) {
        HttpHelper2.m8877a().m8811m(i, new AbsHttpCallback() { // from class: com.niming.weipa.browser.utils.AndroidInterface.2
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    AndroidInterface.this.showPhotoDialog((PhotosInfoModel) JSONUtil.m9779a(result.getData(), PhotosInfoModel.class));
                    return;
                }
                ToastUtils.m26597a(result.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPhotoDialog(PhotosInfoModel photosInfoModel) {
        new PrivatePhotoDialogUtil(new PrivatePhotoDialogOption() { // from class: com.niming.weipa.browser.utils.AndroidInterface.3
            @Override // com.niming.weipa.p274ui.focus_on.interfac.PrivatePhotoDialogOption
            public void onDisMiss() {
            }

            @Override // com.niming.weipa.p274ui.focus_on.interfac.PrivatePhotoDialogOption
            public void onPhotosBuy(@NotNull PrivatePhotoPopupView privatePhotoPopupView, @NotNull PrivatePhotoDialogFragment privatePhotoDialogFragment) {
                AndroidInterface.this.photosBuy(privatePhotoPopupView.getPhotosInfoModel().getId(), privatePhotoDialogFragment, privatePhotoPopupView);
            }

            @Override // com.niming.weipa.p274ui.focus_on.interfac.PrivatePhotoDialogOption
            public void onLikeClick(@NotNull PrivatePhotoPopupView privatePhotoPopupView) {
                AndroidInterface.this.photosLike(privatePhotoPopupView.getPhotosInfoModel().getId(), privatePhotoPopupView);
            }
        }).m6363a(photosInfoModel, (Activity) this.context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void photosLike(int i, final PrivatePhotoPopupView privatePhotoPopupView) {
        HttpHelper2.m8877a().m8808n(i, new AbsHttpCallback() { // from class: com.niming.weipa.browser.utils.AndroidInterface.4
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    privatePhotoPopupView.m10617a(Integer.parseInt(result.getDataStr("is_like")));
                } else {
                    ToastUtils.m26597a(result.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void photosBuy(int i, final PrivatePhotoDialogFragment privatePhotoDialogFragment, final PrivatePhotoPopupView privatePhotoPopupView) {
        HttpHelper2.m8877a().m8806o(i, new AbsHttpCallback() { // from class: com.niming.weipa.browser.utils.AndroidInterface.5
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    privatePhotoPopupView.m10592h(true);
                    privatePhotoDialogFragment.dismissAllowingStateLoss();
                    privatePhotoPopupView.getPhotosInfoModel().setIs_free_all(1);
                    privatePhotoPopupView.getPhotoViewAdapter().m31094c();
                    return;
                }
                ToastUtils.m26597a(result.getMessage());
            }
        });
    }
}
