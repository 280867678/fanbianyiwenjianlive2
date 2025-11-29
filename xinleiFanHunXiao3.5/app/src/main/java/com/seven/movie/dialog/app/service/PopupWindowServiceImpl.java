package com.seven.movie.dialog.app.service;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.app.hubert.guide.NewbieGuide;
import com.app.hubert.guide.core.Controller;
import com.app.hubert.guide.listener.OnGuideChangedListener;
import com.app.hubert.guide.listener.OnHighlightDrewListener;
import com.app.hubert.guide.model.GuidePage;
import com.app.hubert.guide.model.HighLight;
import com.app.hubert.guide.model.HighlightOptions;
import com.jess.arms.integration.AppManager;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.ImageViewerPopupView;
import com.lxj.xpopup.core.LargeImageViewerPopupView;
import com.lxj.xpopup.enums.PopupType;
import com.lxj.xpopup.interfaces.OnInputCancelListener;
import com.lxj.xpopup.interfaces.OnInputConfirmListener;
import com.lxj.xpopup.interfaces.OnSelectListener;
import com.lxj.xpopup.interfaces.OnSrcLViewUpdateListener;
import com.lxj.xpopup.interfaces.OnSrcViewUpdateListener;
import com.lxj.xpopup.interfaces.SimpleCallback;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.utils.SetCacheDataManager;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.CacheManager;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.community.listener.RewardListener;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.dialog.service.ActivityMoreListener;
import com.seven.movie.commonservice.dialog.service.AddressListener;
import com.seven.movie.commonservice.dialog.service.AuditListener;
import com.seven.movie.commonservice.dialog.service.BankInfoListener;
import com.seven.movie.commonservice.dialog.service.ChatMoreListener;
import com.seven.movie.commonservice.dialog.service.CloseListener;
import com.seven.movie.commonservice.dialog.service.EncodeVideoListener;
import com.seven.movie.commonservice.dialog.service.FilterOnClickListener;
import com.seven.movie.commonservice.dialog.service.NormalListener;
import com.seven.movie.commonservice.dialog.service.OnSelect;
import com.seven.movie.commonservice.dialog.service.OnSelectResolution;
import com.seven.movie.commonservice.dialog.service.OnTimeListener;
import com.seven.movie.commonservice.dialog.service.OnUpdateListener;
import com.seven.movie.commonservice.dialog.service.OnUpgradeListener;
import com.seven.movie.commonservice.dialog.service.PaymentListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.dialog.service.TagInputListener;
import com.seven.movie.commonservice.dialog.service.TimeSelectListener;
import com.seven.movie.commonservice.dialog.service.TopSetListener;
import com.seven.movie.commonservice.dialog.service.TransactionTypeListener;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.lvideo.service.OnInputCallBack;
import com.seven.movie.commonservice.lvideo.service.OnLVideoShareCallBack;
import com.seven.movie.commonservice.p071im.bean.ChatInfo;
import com.seven.movie.commonservice.p071im.bean.NoticeInfo;
import com.seven.movie.commonservice.p071im.service.ImageSelectCallBack;
import com.seven.movie.commonservice.pay.bean.BankInfop;
import com.seven.movie.commonservice.pay.bean.rep.Buytimep;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.commonservice.pay.bean.rep.TimeSelect;
import com.seven.movie.commonservice.pay.bean.rep.TransactionTypep;
import com.seven.movie.commonservice.pay.listener.PaymentListListener;
import com.seven.movie.commonservice.player.bean.PlayerUserLine;
import com.seven.movie.commonservice.systemsetting.bean.ApkUpgrade;
import com.seven.movie.commonservice.update.service.UpgradeListener;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.commonservice.wallet.bean.QuotaConversionWalletp;
import com.seven.movie.dialog.C4417R;
import com.seven.movie.dialog.app.service.PopupWindowServiceImpl;
import com.seven.movie.dialog.mvp.adapter.LargeImageLoader;
import com.seven.movie.dialog.mvp.adapter.PicImageLoader;
import com.seven.movie.dialog.mvp.adapter.XPopupImgLoader;
import com.seven.movie.dialog.view.ActivityMoreView;
import com.seven.movie.dialog.view.AddressView;
import com.seven.movie.dialog.view.AnnouncementView;
import com.seven.movie.dialog.view.ApkResDownloadDialog;
import com.seven.movie.dialog.view.AuditView;
import com.seven.movie.dialog.view.BankView;
import com.seven.movie.dialog.view.BottomSexChooseView;
import com.seven.movie.dialog.view.BuyTimeView;
import com.seven.movie.dialog.view.CacheDownAlbumView;
import com.seven.movie.dialog.view.CenterPopupDialog;
import com.seven.movie.dialog.view.ChatHelloView;
import com.seven.movie.dialog.view.ChatMorePopView;
import com.seven.movie.dialog.view.CommentInputView;
import com.seven.movie.dialog.view.CommunityNoticePopView;
import com.seven.movie.dialog.view.CountDownView;
import com.seven.movie.dialog.view.DedicatedServiceView;
import com.seven.movie.dialog.view.FilterMovieView;
import com.seven.movie.dialog.view.FirstNotNetWorkView;
import com.seven.movie.dialog.view.GuideView;
import com.seven.movie.dialog.view.HomeNoticePopView;
import com.seven.movie.dialog.view.HotfixView2;
import com.seven.movie.dialog.view.IdentifyCardView;
import com.seven.movie.dialog.view.LVideoDownView;
import com.seven.movie.dialog.view.LVideoShareView;
import com.seven.movie.dialog.view.LoadingView;
import com.seven.movie.dialog.view.MinorWarningView;
import com.seven.movie.dialog.view.NoAccessView;
import com.seven.movie.dialog.view.NoticePopView;
import com.seven.movie.dialog.view.NoticeToastView;
import com.seven.movie.dialog.view.NoticeView;
import com.seven.movie.dialog.view.PaymentLVideoView;
import com.seven.movie.dialog.view.PaymentView;
import com.seven.movie.dialog.view.RecordListView;
import com.seven.movie.dialog.view.RecyclingView;
import com.seven.movie.dialog.view.ResetIdentifyCardView;
import com.seven.movie.dialog.view.ResolutionView;
import com.seven.movie.dialog.view.RewardAppendMoneyView;
import com.seven.movie.dialog.view.RewardView;
import com.seven.movie.dialog.view.SharePostView;
import com.seven.movie.dialog.view.TagInputView;
import com.seven.movie.dialog.view.TimeSelectView;
import com.seven.movie.dialog.view.TopSetView;
import com.seven.movie.dialog.view.TransactionTypeView;
import com.seven.movie.dialog.view.UpdateDialog;
import com.seven.movie.dialog.view.UpgradeDialog;
import com.seven.movie.dialog.view.UpgradeView;
import com.seven.movie.dialog.view.UploadProgressBarView;
import com.seven.movie.dialog.view.VerificationView;
import com.seven.movie.dialog.view.WalletPrivateView;
import com.seven.movie.dialog.view.WithdrawCheckVIew;
import java.util.List;

@Route(name = "弹窗服务", path = RouterHub.DialogComponent.POPUP_WINDOW_SERVICE)
/* loaded from: classes11.dex */
public class PopupWindowServiceImpl extends HBizService implements PopupWindowService {
    private CenterPopupDialog centerPopupDialog;
    private CountDownView countDownView;
    private FilterMovieView filterMovieView;
    private FirstNotNetWorkView firstNotNetWorkView;
    private BasePopupView mLoadingView;
    private UpdateDialog mUpdateDialog;
    private UpgradeView upgradeView;
    private UploadProgressBarView uploadProgressBarView;
    private VerificationView verificationView;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$buyVipDialog$1(View view) {
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void showLoading(Context context) {
        BasePopupView basePopupView = this.mLoadingView;
        if (basePopupView != null) {
            basePopupView.dismiss();
            this.mLoadingView = null;
        }
        this.mLoadingView = new XPopup.Builder(context).dismissOnBackPressed(false).dismissOnTouchOutside(false).hasShadowBg(false).asCustom(new LoadingView(context)).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void showLoading(Context context, String str) {
        BasePopupView basePopupView = this.mLoadingView;
        if (basePopupView != null) {
            basePopupView.dismiss();
            this.mLoadingView = null;
        }
        this.mLoadingView = new XPopup.Builder(context).dismissOnBackPressed(false).dismissOnTouchOutside(false).hasShadowBg(false).asCustom(new LoadingView(context, str)).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void hiddenLoading() {
        BasePopupView basePopupView = this.mLoadingView;
        if (basePopupView != null) {
            basePopupView.dismiss();
            this.mLoadingView.destroy();
            this.mLoadingView = null;
        }
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void chooseSex(Context context, final OnSelect onSelect) {
        BottomSexChooseView bottomSexChooseView = new BottomSexChooseView(context);
        new XPopup.Builder(context).popupType(PopupType.Bottom).asCustom((BottomSexChooseView) bottomSexChooseView.setStringData("性别一经选定不可修改", new String[]{"男", "女", "保存"}, null).setCheckedPosition(-1).setOnSelectListener(new OnSelectListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.1
            @Override // com.lxj.xpopup.interfaces.OnSelectListener
            public void onSelect(int i, String str) {
                OnSelect onSelect2 = onSelect;
                if (onSelect2 != null) {
                    onSelect2.select(i);
                }
            }
        })).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void choosePostFileType(Context context, final OnSelect onSelect) {
        BottomSexChooseView bottomSexChooseView = (BottomSexChooseView) new BottomSexChooseView(context).setStringData("请选择图片或视频", new String[]{"选择图片", "选择视频"}, null).setCheckedPosition(-1).setOnSelectListener(new OnSelectListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.2
            @Override // com.lxj.xpopup.interfaces.OnSelectListener
            public void onSelect(int i, String str) {
                OnSelect onSelect2 = onSelect;
                if (onSelect2 != null) {
                    onSelect2.select(i);
                }
            }
        });
        bottomSexChooseView.setChooseType(2);
        new XPopup.Builder(context).popupType(PopupType.Bottom).asCustom(bottomSexChooseView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void choosePicQuality(Context context, final OnSelect onSelect) {
        int fetchResolutionType = CacheManager.INSTANCE.fetchResolutionType() - 1;
        if (fetchResolutionType == 4) {
            fetchResolutionType = 0;
        }
        new XPopup.Builder(context).popupType(PopupType.Bottom).asCustom((ResolutionView) new ResolutionView(context, false, true).setStringData("请选择画质", SetCacheDataManager.INSTANCE.getQualityDatas(), null).setCheckedPosition(fetchResolutionType).setOnSelectListener(new OnSelectListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.3
            @Override // com.lxj.xpopup.interfaces.OnSelectListener
            public void onSelect(int i, String str) {
                OnSelect onSelect2 = onSelect;
                if (onSelect2 != null) {
                    onSelect2.select(i);
                }
            }
        })).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void chooseLine(Context context, String str, final OnSelect onSelect) {
        List<PlayerUserLine> fetchPlayerUserLine = CacheManager.INSTANCE.fetchPlayerUserLine(str);
        ResolutionView resolutionView = new ResolutionView(context, false, true);
        resolutionView.setStringData("请选择线路", SetCacheDataManager.INSTANCE.getLineDatas(fetchPlayerUserLine), null).setCheckedPosition(SetCacheDataManager.INSTANCE.getLineSelectPosition(fetchPlayerUserLine)).setOnSelectListener(new OnSelectListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.4
            @Override // com.lxj.xpopup.interfaces.OnSelectListener
            public void onSelect(int i, String str2) {
                OnSelect onSelect2 = onSelect;
                if (onSelect2 != null) {
                    onSelect2.select(i);
                }
            }
        });
        new XPopup.Builder(context).popupType(PopupType.Bottom).asCustom(resolutionView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void commentInput(Context context, String str, final OnInputCallBack onInputCallBack) {
        new XPopup.Builder(context).autoOpenSoftInput(true).asCustom(new CommentInputView(context).setContent(str).setConfirmListener(new OnInputConfirmListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.6
            @Override // com.lxj.xpopup.interfaces.OnInputConfirmListener
            public void onConfirm(String str2) {
                OnInputCallBack onInputCallBack2 = onInputCallBack;
                if (onInputCallBack2 != null) {
                    onInputCallBack2.onConfirm(str2);
                }
            }
        }).setCancelListener(new OnInputCancelListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.5
            @Override // com.lxj.xpopup.interfaces.OnInputCancelListener
            public void onCancel(String str2) {
                OnInputCallBack onInputCallBack2 = onInputCallBack;
                if (onInputCallBack2 != null) {
                    onInputCallBack2.onCancel(str2);
                }
            }
        })).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void commentInput(Context context, String str, String str2, final OnInputCallBack onInputCallBack) {
        new XPopup.Builder(context).autoOpenSoftInput(true).asCustom(new CommentInputView(context).setContent(str).setHintText(str2).setConfirmListener(new OnInputConfirmListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.8
            @Override // com.lxj.xpopup.interfaces.OnInputConfirmListener
            public void onConfirm(String str3) {
                OnInputCallBack onInputCallBack2 = onInputCallBack;
                if (onInputCallBack2 != null) {
                    onInputCallBack2.onConfirm(str3);
                }
            }
        }).setCancelListener(new OnInputCancelListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.7
            @Override // com.lxj.xpopup.interfaces.OnInputCancelListener
            public void onCancel(String str3) {
                OnInputCallBack onInputCallBack2 = onInputCallBack;
                if (onInputCallBack2 != null) {
                    onInputCallBack2.onCancel(str3);
                }
            }
        })).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void commentInput(Context context, String str, String str2, int i, boolean z, final OnInputCallBack onInputCallBack) {
        new XPopup.Builder(context).autoOpenSoftInput(true).hasShadowBg(Boolean.valueOf(z)).asCustom(new CommentInputView(context).setContent(str).setHintText(str2).setInputMaxLength(i).setConfirmListener(new OnInputConfirmListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.10
            @Override // com.lxj.xpopup.interfaces.OnInputConfirmListener
            public void onConfirm(String str3) {
                OnInputCallBack onInputCallBack2 = onInputCallBack;
                if (onInputCallBack2 != null) {
                    onInputCallBack2.onConfirm(str3);
                }
            }
        }).setCancelListener(new OnInputCancelListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.9
            @Override // com.lxj.xpopup.interfaces.OnInputCancelListener
            public void onCancel(String str3) {
                OnInputCallBack onInputCallBack2 = onInputCallBack;
                if (onInputCallBack2 != null) {
                    onInputCallBack2.onCancel(str3);
                }
            }
        })).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void commentInput(Context context, String str, String str2, int i, boolean z, boolean z2, final OnInputCallBack onInputCallBack) {
        new XPopup.Builder(context).autoOpenSoftInput(true).hasShadowBg(Boolean.valueOf(z)).asCustom(new CommentInputView(context).setContent(str).setHintText(str2).setInputMaxLength(i).isAddFile(z2).setOnCommentInput(new CommentInputView.OnCommentInput() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.13
            @Override // com.seven.movie.dialog.view.CommentInputView.OnCommentInput
            public void onAddFile() {
                OnInputCallBack onInputCallBack2 = onInputCallBack;
                if (onInputCallBack2 != null) {
                    onInputCallBack2.onAddFile();
                }
            }
        }).setConfirmListener(new OnInputConfirmListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.12
            @Override // com.lxj.xpopup.interfaces.OnInputConfirmListener
            public void onConfirm(String str3) {
                OnInputCallBack onInputCallBack2 = onInputCallBack;
                if (onInputCallBack2 != null) {
                    onInputCallBack2.onConfirm(str3);
                }
            }
        }).setCancelListener(new OnInputCancelListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.11
            @Override // com.lxj.xpopup.interfaces.OnInputCancelListener
            public void onCancel(String str3) {
                OnInputCallBack onInputCallBack2 = onInputCallBack;
                if (onInputCallBack2 != null) {
                    onInputCallBack2.onCancel(str3);
                }
            }
        })).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void centerPopupConfirm(Context context, String str, OnConfirm onConfirm) {
        CenterPopupDialog centerPopupDialog = this.centerPopupDialog;
        if (centerPopupDialog == null || !centerPopupDialog.isShow()) {
            this.centerPopupDialog = new CenterPopupDialog(context).setConfirmListener(onConfirm);
            this.centerPopupDialog.setTextContent(str);
            new XPopup.Builder(context).popupType(PopupType.Center).asCustom(this.centerPopupDialog).show();
        }
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void withdrawCheck(Context context, String str) {
        new XPopup.Builder(context).asCustom(new WithdrawCheckVIew(context).setDesc(str)).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void addressShowView(Context context, AddressListener addressListener) {
        AddressView addressView = new AddressView(context);
        addressView.setOnCallBack(addressListener);
        new XPopup.Builder(context).popupType(PopupType.Bottom).asCustom(addressView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void bankView(Context context, List<BankInfop> list, BankInfoListener bankInfoListener) {
        BankView bankView = new BankView(context, list);
        bankView.initBankInfoListener(bankInfoListener);
        new XPopup.Builder(context).popupType(PopupType.Bottom).asCustom(bankView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void announcementView(Context context, String str, boolean z) {
        new XPopup.Builder(context).asCustom(new AnnouncementView(context, str, z)).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void upgradeView(Context context, boolean z, String str, String str2, String str3, String str4, OnUpdateListener onUpdateListener) {
        this.mUpdateDialog = new UpdateDialog(context, z, str, str2, str3, str4, onUpdateListener);
        this.mUpdateDialog.show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void upgradeView(Context context, boolean z, String str, String str2, String str3, String str4, String str5, Boolean bool, OnUpdateListener onUpdateListener) {
        this.mUpdateDialog = new UpdateDialog(context, z, str, str2, str3, str4, str5, bool.booleanValue(), onUpdateListener);
        this.mUpdateDialog.show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public boolean isUpgradeViewShow() {
        UpdateDialog updateDialog = this.mUpdateDialog;
        return updateDialog != null && updateDialog.isShowing();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void setProgress(int i) {
        UpdateDialog updateDialog = this.mUpdateDialog;
        if (updateDialog != null) {
            updateDialog.setProgress(i);
        }
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void setUpdateStatus(int i) {
        UpdateDialog updateDialog = this.mUpdateDialog;
        if (updateDialog != null) {
            updateDialog.showDownloadStatus(i);
        }
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void showUpgradeView(ApkUpgrade apkUpgrade, boolean z, OnUpgradeListener onUpgradeListener) {
        boolean isForceUpgrade = apkUpgrade.isForceUpgrade();
        UpgradeDialog upgradeDialog = new UpgradeDialog(AppManager.getAppManager().getTopActivity(), z ? true : isForceUpgrade, SessionManager.getDefault().getSessionBrand().getH5Url(), apkUpgrade.getApkVersion(), apkUpgrade.getDescRich(), z, onUpgradeListener);
        if (onUpgradeListener != null) {
            onUpgradeListener.callView(upgradeDialog);
        }
        upgradeDialog.showView();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void showUpdateResource(UpgradeListener upgradeListener) {
        ApkResDownloadDialog apkResDownloadDialog = new ApkResDownloadDialog(AppManager.getAppManager().getTopActivity(), upgradeListener);
        if (upgradeListener != null) {
            upgradeListener.callView(apkResDownloadDialog);
        }
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void setForceUpdate(Context context, boolean z) {
        UpdateDialog updateDialog = this.mUpdateDialog;
        if (updateDialog != null) {
            updateDialog.showCloseBtn(false);
        }
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void recyclingView(Context context, int i, long j, QuotaConversionWalletp quotaConversionWalletp) {
        new XPopup.Builder(context).asCustom(new RecyclingView(context, i, j, quotaConversionWalletp)).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void showNoticePop(Context context, String str, NormalListener normalListener, CloseListener closeListener) {
        NoticePopView noticePopView = new NoticePopView(context, str);
        noticePopView.setmNormalListener(normalListener);
        noticePopView.setmCloseListener(closeListener);
        new XPopup.Builder(context).dismissOnTouchOutside(false).asCustom(noticePopView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void homeNoticePop(Context context, String str, boolean z, boolean z2, String str2, NormalListener normalListener) {
        new XPopup.Builder(context).popupType(PopupType.Center).dismissOnTouchOutside(false).asCustom(new HomeNoticePopView(context).setUrl(str).setIsOutLink(z2).setButtonConfig(str2).isParamsSwitch(z).setOnClickListener(normalListener)).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void communityNoticePop(Context context, String str, NormalListener normalListener) {
        new XPopup.Builder(context).popupType(PopupType.Center).dismissOnTouchOutside(false).asCustom(new CommunityNoticePopView(context).setUrl(str).setOnClickListener(normalListener)).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void centerPopupChoose(Context context, String str, String str2, OnConfirm onConfirm, String str3, OnConfirm onConfirm2) {
        CenterPopupDialog confirmListener = new CenterPopupDialog(context).setConfirmListener(onConfirm);
        confirmListener.setConfirmText(str2);
        confirmListener.setConfirmLight();
        confirmListener.setTextContent(str);
        confirmListener.setCancelText(str3);
        confirmListener.setLeftConfirmListener(onConfirm2);
        new XPopup.Builder(context).popupType(PopupType.Center).asCustom(confirmListener).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void centerPopupOneConfirm(Context context, String str, String str2, OnConfirm onConfirm) {
        centerPopupOneConfirm(context, str, str2, onConfirm, true, true);
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void centerPopupOneConfirm(Context context, String str, String str2, OnConfirm onConfirm, boolean z, boolean z2) {
        CenterPopupDialog centerPopupDialog = this.centerPopupDialog;
        if (centerPopupDialog == null || !centerPopupDialog.isShow()) {
            this.centerPopupDialog = new CenterPopupDialog(context).setConfirmListener(onConfirm);
            this.centerPopupDialog.showOneButton();
            this.centerPopupDialog.setConfirmText(str2);
            this.centerPopupDialog.setConfirmLight();
            this.centerPopupDialog.setTextContent(str);
            new XPopup.Builder(context).popupType(PopupType.Center).dismissOnTouchOutside(Boolean.valueOf(z)).dismissOnBackPressed(Boolean.valueOf(z2)).asCustom(this.centerPopupDialog).show();
        }
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void BuyTimeView(Context context, List<Buytimep> list, Integer num, OnTimeListener onTimeListener) {
        BuyTimeView buyTimeView = new BuyTimeView(context, list, num.intValue());
        buyTimeView.setOnclickListener(onTimeListener);
        new XPopup.Builder(context).popupType(PopupType.Bottom).asCustom(buyTimeView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void transcationTypeView(Context context, List<TransactionTypep> list, TransactionTypeListener transactionTypeListener) {
        TransactionTypeView transactionTypeView = new TransactionTypeView(context, list);
        transactionTypeView.setListener(transactionTypeListener);
        new XPopup.Builder(context).popupType(PopupType.Bottom).asCustom(transactionTypeView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void lVideoShare(Context context, LVideoPage lVideoPage, LVideoAddr lVideoAddr, int i, String str, String str2, OnLVideoShareCallBack onLVideoShareCallBack) {
        String md5MovieId6 = NumberUtils.getMd5MovieId6(lVideoPage.getId() + "");
        LVideoShareView lVideoShareView = new LVideoShareView(context);
        new XPopup.Builder(context).popupType(PopupType.Bottom).asCustom(lVideoShareView.setVName(str + md5MovieId6).setCacheState(i).setVideoData(lVideoPage).setDownData(lVideoAddr).setCode(str2).setShareCallBack(onLVideoShareCallBack)).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void uploadProgressBar(Context context, View.OnClickListener onClickListener) {
        this.uploadProgressBarView = new UploadProgressBarView(context);
        this.uploadProgressBarView.setOnCloseListener(onClickListener);
        new XPopup.Builder(context).dismissOnTouchOutside(false).asCustom(this.uploadProgressBarView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void setUploadProgress(long j, int i) {
        UploadProgressBarView uploadProgressBarView = this.uploadProgressBarView;
        if (uploadProgressBarView != null) {
            uploadProgressBarView.setProgress(j, i);
        }
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void hiddenUploadLoading() {
        UploadProgressBarView uploadProgressBarView = this.uploadProgressBarView;
        if (uploadProgressBarView != null) {
            uploadProgressBarView.dismiss();
        }
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void cancelUploadView(Context context, OnConfirm onConfirm, OnConfirm onConfirm2) {
        cancelUploadView(context, "确定取消上传附件", onConfirm, onConfirm2);
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void cancelUploadView(Context context, String str, OnConfirm onConfirm, OnConfirm onConfirm2) {
        CenterPopupDialog centerPopupDialog = new CenterPopupDialog(context);
        centerPopupDialog.setLeftConfirmListener(onConfirm);
        centerPopupDialog.setConfirmListener(onConfirm2);
        centerPopupDialog.setTextContent(str);
        centerPopupDialog.setCancelText("确定");
        centerPopupDialog.setConfirmText("取消");
        new XPopup.Builder(context).asCustom(centerPopupDialog).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void tagInputView(Context context, TagInputListener tagInputListener) {
        TagInputView tagInputView = new TagInputView(context);
        tagInputView.setMTagInputListener(tagInputListener);
        new XPopup.Builder(context).autoOpenSoftInput(true).asCustom(tagInputView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void verificationView(Context context, NormalListener normalListener) {
        this.verificationView = new VerificationView(context);
        this.verificationView.setCloseListener(normalListener);
        new XPopup.Builder(context).dismissOnBackPressed(false).dismissOnTouchOutside(false).asCustom(this.verificationView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void centerPopupPay(Context context, String str, String str2, int i, int i2, OnConfirm onConfirm, String str3, OnConfirm onConfirm2) {
        CenterPopupDialog centerPopupDialog = this.centerPopupDialog;
        if (centerPopupDialog == null || !centerPopupDialog.isShow()) {
            this.centerPopupDialog = new CenterPopupDialog(context).setConfirmListener(onConfirm);
            this.centerPopupDialog.setConfirmText(str2);
            this.centerPopupDialog.setTextContent(str);
            this.centerPopupDialog.setConfirmTextColor(i);
            this.centerPopupDialog.setConfirmBg(i2);
            this.centerPopupDialog.setConfirmText(str2);
            this.centerPopupDialog.setCancelText(str3);
            this.centerPopupDialog.setConfirmBold(true);
            this.centerPopupDialog.setLeftConfirmListener(onConfirm2);
        }
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public View paymentLVideoView(Context context, String str, Double d, PaymentListener paymentListener) {
        return createPaymentLongVideoView(context, str, d, paymentListener, false, false);
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public View paymentLongVideoView(Context context, String str, Double d, PaymentListener paymentListener) {
        return createPaymentLongVideoView(context, str, d, paymentListener, false, true);
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public View paymentLongVideoView(Context context, String str, Double d, PaymentListener paymentListener, boolean z) {
        return createPaymentLongVideoView(context, str, d, paymentListener, z, true);
    }

    private View createPaymentLongVideoView(Context context, String str, Double d, PaymentListener paymentListener, boolean z, boolean z2) {
        PaymentLVideoView paymentLVideoView = new PaymentLVideoView(context, str, d.doubleValue(), z2, z);
        paymentLVideoView.setPaymentListener(paymentListener);
        new XPopup.Builder(context).asCustom(paymentLVideoView).show();
        return paymentLVideoView;
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public boolean isPaymentViewShow(View view) {
        PaymentLVideoView paymentLVideoView = (PaymentLVideoView) view;
        return paymentLVideoView != null && paymentLVideoView.isShow();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void hiddenPaymentDialog(View view) {
        if (view instanceof PaymentLVideoView) {
            ((PaymentLVideoView) view).dismiss();
        }
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void cacheDownAlbumView(Context context, String str, String str2, int i, EncodeVideoListener encodeVideoListener) {
        new XPopup.Builder(context).popupType(PopupType.Center).asCustom(new CacheDownAlbumView(context, str, str2, i, encodeVideoListener)).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void timeSelectView(Context context, List<TimeSelect> list, TimeSelectListener timeSelectListener) {
        TimeSelectView timeSelectView = new TimeSelectView(context, list);
        timeSelectView.setListener(timeSelectListener);
        new XPopup.Builder(context).asCustom(timeSelectView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void identifyCardView(Activity activity, String str) {
        new XPopup.Builder(activity).asCustom(new IdentifyCardView(activity, str)).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void noAccessView(Context context) {
        new XPopup.Builder(context).dismissOnBackPressed(false).dismissOnTouchOutside(false).asCustom(new NoAccessView(context)).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void minorWarningView(Context context, View.OnClickListener onClickListener) {
        MinorWarningView minorWarningView = new MinorWarningView(context);
        minorWarningView.setHOnClickListener(onClickListener);
        new XPopup.Builder(context).dismissOnBackPressed(false).dismissOnTouchOutside(false).asCustom(minorWarningView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void dedicatedServiceView(Context context, int i) {
        new XPopup.Builder(context).asCustom(new DedicatedServiceView(context, i)).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void lVideoDown(Context context, String str, String str2, String str3, int i, long j, int i2, EncodeVideoListener encodeVideoListener) {
        LVideoDownView fromStatus = new LVideoDownView(context).setDownUrl(str).setVName(str2).setType(str3).setMovieId(i).setTotalSize(j).fromStatus(i2);
        fromStatus.setOnVideoListener(encodeVideoListener);
        new XPopup.Builder(context).popupType(PopupType.Center).dismissOnBackPressed(false).dismissOnTouchOutside(false).asCustom(fromStatus).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void showNewbieGuideCircle(Fragment fragment, String str, View view, int i) {
        NewbieGuide.with(fragment).setLabel(str).anchor(view).setShowCounts(1).addGuidePage(GuidePage.newInstance().addHighLightWithOptions(view, HighLight.Shape.CIRCLE, new HighlightOptions.Builder().setOnHighlightDrewListener(new OnHighlightDrewListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.14
            @Override // com.app.hubert.guide.listener.OnHighlightDrewListener
            public void onHighlightDrew(Canvas canvas, RectF rectF) {
                Paint paint = new Paint();
                paint.setColor(-1);
                paint.setAntiAlias(true);
                paint.setFilterBitmap(true);
                paint.setStyle(Paint.Style.STROKE);
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, paint);
            }
        }).build()).setLayoutRes(i, new int[0])).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void showNewbieGuideCircle(Activity activity, String str, View view, NestedScrollView nestedScrollView, int i, int i2, View.OnClickListener onClickListener) {
        NewbieGuide.with(activity).setLabel(str).setShowCounts(1).alwaysShow(true).addGuidePage(GuidePage.newInstance().setLayoutRes(i, new int[0])).setOnGuideChangedListener(new C444015(nestedScrollView, activity, view, onClickListener)).show();
    }

    /* renamed from: com.seven.movie.dialog.app.service.PopupWindowServiceImpl$15 */
    /* loaded from: classes11.dex */
    class C444015 implements OnGuideChangedListener {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ View val$anchorView;
        final /* synthetic */ NestedScrollView val$nestedScrollView;
        final /* synthetic */ View.OnClickListener val$onClickListener;

        @Override // com.app.hubert.guide.listener.OnGuideChangedListener
        public void onShowed(Controller controller) {
        }

        C444015(NestedScrollView nestedScrollView, Activity activity, View view, View.OnClickListener onClickListener) {
            this.val$nestedScrollView = nestedScrollView;
            this.val$activity = activity;
            this.val$anchorView = view;
            this.val$onClickListener = onClickListener;
        }

        @Override // com.app.hubert.guide.listener.OnGuideChangedListener
        public void onRemoved(Controller controller) {
            this.val$nestedScrollView.fullScroll(130);
            NestedScrollView nestedScrollView = this.val$nestedScrollView;
            final Activity activity = this.val$activity;
            final View view = this.val$anchorView;
            final View.OnClickListener onClickListener = this.val$onClickListener;
            nestedScrollView.post(new Runnable() { // from class: com.seven.movie.dialog.app.service.-$$Lambda$PopupWindowServiceImpl$15$MUGx5pdrmXLmYCrBL8JO-3CU0_A
                @Override // java.lang.Runnable
                public final void run() {
                    PopupWindowServiceImpl.C444015.this.lambda$onRemoved$0$PopupWindowServiceImpl$15(activity, view, onClickListener);
                }
            });
        }

        public /* synthetic */ void lambda$onRemoved$0$PopupWindowServiceImpl$15(Activity activity, View view, View.OnClickListener onClickListener) {
            SessionManager.getDefault().putCommonCache(ApiConstant.SETTING_GUIDE, true);
            PopupWindowServiceImpl.this.guideView(activity, view.getHeight(), onClickListener);
        }
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void showNewbieGuide(Activity activity, String str, View view, int i, final int i2, final View.OnClickListener onClickListener) {
        NewbieGuide.with(activity).setLabel(str).setShowCounts(1).alwaysShow(true).addGuidePage(GuidePage.newInstance().addHighLightWithOptions(view, HighLight.Shape.CIRCLE, new HighlightOptions.Builder().setOnHighlightDrewListener(new OnHighlightDrewListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.16
            @Override // com.app.hubert.guide.listener.OnHighlightDrewListener
            public void onHighlightDrew(Canvas canvas, RectF rectF) {
                Paint paint = new Paint();
                paint.setColor(-1);
                paint.setAntiAlias(true);
                paint.setFilterBitmap(true);
                paint.setStyle(Paint.Style.STROKE);
                Bitmap decodeResource = BitmapFactory.decodeResource(((HBizService) PopupWindowServiceImpl.this).mContext.getResources(), i2);
                canvas.drawBitmap(decodeResource, rectF.centerX() - (decodeResource.getWidth() / 2), rectF.centerY() - (decodeResource.getHeight() / 2), paint);
            }
        }).build()).setLayoutRes(i, new int[0])).setOnGuideChangedListener(new OnGuideChangedListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.17
            @Override // com.app.hubert.guide.listener.OnGuideChangedListener
            public void onShowed(Controller controller) {
                SessionManager.getDefault().putCommonCache(ApiConstant.SETTING_GUIDE, true);
            }

            @Override // com.app.hubert.guide.listener.OnGuideChangedListener
            public void onRemoved(Controller controller) {
                onClickListener.onClick(new View(((HBizService) PopupWindowServiceImpl.this).mContext));
            }
        }).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void showNewbieGuideCircle(final Activity activity, String str, View view, int i, final int i2) {
        NewbieGuide.with(activity).setLabel(str).setShowCounts(1).alwaysShow(true).addGuidePage(GuidePage.newInstance().addHighLightWithOptions(view, HighLight.Shape.CIRCLE, new HighlightOptions.Builder().setOnHighlightDrewListener(new OnHighlightDrewListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.18
            @Override // com.app.hubert.guide.listener.OnHighlightDrewListener
            public void onHighlightDrew(Canvas canvas, RectF rectF) {
                Paint paint = new Paint();
                paint.setColor(-1);
                paint.setAntiAlias(true);
                paint.setFilterBitmap(true);
                Bitmap bitmap = ((BitmapDrawable) activity.getResources().getDrawable(i2)).getBitmap();
                canvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Rect(((int) rectF.centerX()) - bitmap.getWidth(), ((int) rectF.centerY()) - bitmap.getHeight(), ((int) rectF.centerX()) + bitmap.getWidth(), ((int) rectF.centerY()) + bitmap.getHeight()), paint);
            }
        }).build()).setLayoutRes(i, new int[0])).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void firstNotNetWorkView(Activity activity, View.OnClickListener onClickListener) {
        this.firstNotNetWorkView = new FirstNotNetWorkView(activity);
        this.firstNotNetWorkView.setMOnClickListener(onClickListener);
        new XPopup.Builder(activity).dismissOnBackPressed(false).dismissOnTouchOutside(false).asCustom(this.firstNotNetWorkView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void dismissFirstNotNetWorkView() {
        FirstNotNetWorkView firstNotNetWorkView = this.firstNotNetWorkView;
        if (firstNotNetWorkView != null && firstNotNetWorkView.isShow()) {
            this.firstNotNetWorkView.dismiss();
        }
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void resolutionView(Context context, final OnSelectResolution onSelectResolution) {
        String[] stringArray = context.getResources().getStringArray(C4417R.array.video_resolution);
        int commonIntegerCache = SessionManager.getDefault().getCommonIntegerCache(ApiConstant.VIDEO_RESOLUTION, 1);
        new XPopup.Builder(context).popupType(PopupType.Bottom).asCustom((ResolutionView) new ResolutionView(context, true, false).setStringData("", stringArray, null).setCheckedPosition(commonIntegerCache).setOnSelectListener(new OnSelectListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.19
            @Override // com.lxj.xpopup.interfaces.OnSelectListener
            public void onSelect(int i, String str) {
                OnSelectResolution onSelectResolution2 = onSelectResolution;
                if (onSelectResolution2 != null) {
                    onSelectResolution2.onSelect(str, i);
                    SessionManager.getDefault().putCommonCache(ApiConstant.VIDEO_RESOLUTION, i);
                }
            }
        })).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void rewardView(Context context, int i, int i2, RewardListener rewardListener) {
        new XPopup.Builder(context).hasStatusBarShadow(false).isDestroyOnDismiss(true).popupType(PopupType.Center).asCustom(new RewardView(context, i, i2, rewardListener)).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void chatSettingView(Activity activity, boolean z, View view, ChatMoreListener chatMoreListener) {
        ChatMorePopView chatMorePopView = new ChatMorePopView(activity);
        chatMorePopView.setBlackout(z);
        chatMorePopView.setChatMoreListener(chatMoreListener);
        new XPopup.Builder(activity).isDestroyOnDismiss(false).atView(view).hasShadowBg(false).asCustom(chatMorePopView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void chatHelloView(Activity activity, List<ChatInfo> list) {
        ChatHelloView chatHelloView = new ChatHelloView(activity);
        chatHelloView.setHelloChatInfoList(list);
        new XPopup.Builder(activity).isDestroyOnDismiss(false).dismissOnBackPressed(false).dismissOnTouchOutside(false).popupType(PopupType.Center).hasShadowBg(true).asCustom(chatHelloView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void paymentView(Context context, List<Payp> list, int i, List<PaymentTypep.PayChannelsBean> list2, int i2, String str, String str2, int i3, int i4, PaymentListListener paymentListListener) {
        PaymentView paymentView = new PaymentView(context, list, i, list2, i2, str, str2, i3, i4);
        paymentView.setPaymentListener(paymentListListener);
        new XPopup.Builder(context).popupType(PopupType.Center).asCustom(paymentView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void recordListView(Context context) {
        new XPopup.Builder(context).popupType(PopupType.Center).asCustom(new RecordListView(context)).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void guideView(Context context, int i, View.OnClickListener onClickListener) {
        GuideView guideView = new GuideView(context, i);
        guideView.setOnClickListener(onClickListener);
        new XPopup.Builder(context).popupType(PopupType.Center).asCustom(guideView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void activityMoreView(Context context, View view, ActivityMoreListener activityMoreListener) {
        ActivityMoreView activityMoreView = new ActivityMoreView(context);
        activityMoreView.setActivityMoreListener(activityMoreListener);
        new XPopup.Builder(context).isDestroyOnDismiss(false).atView(view).hasShadowBg(false).asCustom(activityMoreView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void balanceNotEnough(Context context) {
        JumpDialog jumpDialog = new JumpDialog(context);
        jumpDialog.setTtitle("余额不足");
        jumpDialog.setContent("余额不足，请先充值！");
        jumpDialog.setLeftText("取消");
        jumpDialog.setRightText("去充值");
        jumpDialog.onConfirmClickListener($$Lambda$PopupWindowServiceImpl$Htcn881ykG_V18uOHsVMp_F_rU.INSTANCE);
        jumpDialog.show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void imageViewerPopupView(Context context, ImageView imageView, Object obj) {
        ImageViewerPopupView imageViewerPopupView = new ImageViewerPopupView(context);
        imageViewerPopupView.setSingleSrcView(imageView, obj);
        imageViewerPopupView.setXPopupImageLoader(new PicImageLoader(obj));
        imageViewerPopupView.isShowIndicator(false);
        imageViewerPopupView.isShowPlaceholder(false);
        imageViewerPopupView.isShowSaveButton(false);
        new XPopup.Builder(context).isDestroyOnDismiss(true).asCustom(imageViewerPopupView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void imageViewerPopupView(Context context, final ImageView imageView, int i, List<Object> list) {
        new XPopup.Builder(imageView.getContext()).asImageViewer(imageView, i, list, new OnSrcViewUpdateListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.20
            @Override // com.lxj.xpopup.interfaces.OnSrcViewUpdateListener
            public void onSrcViewUpdate(@NonNull ImageViewerPopupView imageViewerPopupView, int i2) {
                imageViewerPopupView.updateSrcView(imageView);
            }
        }, new XPopupImgLoader()).isInfinite(false).isShowIndicator(false).isShowPlaceholder(false).isShowSaveButton(false).isShowCircleIndicator(false).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void imageViewerPopupView(Context context, ImageView imageView, int i, List<Object> list, final ImageSelectCallBack imageSelectCallBack) {
        new XPopup.Builder(imageView.getContext()).asImageViewer(imageView, i, list, new OnSrcViewUpdateListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.21
            @Override // com.lxj.xpopup.interfaces.OnSrcViewUpdateListener
            public void onSrcViewUpdate(@NonNull ImageViewerPopupView imageViewerPopupView, int i2) {
                imageViewerPopupView.updateSrcView(imageSelectCallBack.getCurrentImageView(i2));
            }
        }, new XPopupImgLoader()).isInfinite(false).isShowIndicator(false).isShowPlaceholder(false).isShowSaveButton(false).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void imageViewerPopupView(Context context, ImageView imageView, int i, List<Object> list, boolean z, final ImageSelectCallBack imageSelectCallBack) {
        new XPopup.Builder(imageView.getContext()).asImageViewer(imageView, i, list, new OnSrcViewUpdateListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.22
            @Override // com.lxj.xpopup.interfaces.OnSrcViewUpdateListener
            public void onSrcViewUpdate(@NonNull ImageViewerPopupView imageViewerPopupView, int i2) {
                imageViewerPopupView.updateSrcView(imageSelectCallBack.getCurrentImageView(i2));
            }
        }, new XPopupImgLoader()).isInfinite(false).isShowIndicator(false).isShowPlaceholder(false).isShowSaveButton(false).isShowCircleIndicator(z).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void largeImageViewerPopupView(Context context, ImageView imageView, int i, List<Object> list, boolean z, final ImageSelectCallBack imageSelectCallBack) {
        new XPopup.Builder(imageView.getContext()).asLargeImageViewer(imageView, i, list, new OnSrcLViewUpdateListener() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.23
            @Override // com.lxj.xpopup.interfaces.OnSrcLViewUpdateListener
            public void onSrcViewUpdate(@NonNull LargeImageViewerPopupView largeImageViewerPopupView, int i2) {
                largeImageViewerPopupView.updateSrcView(imageSelectCallBack.getCurrentImageView(i2));
            }
        }, new LargeImageLoader()).isInfinite(false).isShowIndicator(false).isShowPlaceholder(false).isShowSaveButton(false).isShowCircleIndicator(z).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void countDownView(Context context, int i, View.OnClickListener onClickListener) {
        this.countDownView = new CountDownView(context, i);
        this.countDownView.setOnmClickListener(onClickListener);
        new XPopup.Builder(context).dismissOnBackPressed(false).dismissOnTouchOutside(false).popupType(PopupType.Center).asCustom(this.countDownView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void disimissCountDownView() {
        CountDownView countDownView = this.countDownView;
        if (countDownView != null) {
            countDownView.dismiss();
        }
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void centerPopupConfirm(Context context, String str, String str2, String str3, View.OnClickListener onClickListener, String str4, View.OnClickListener onClickListener2) {
        JumpDialog jumpDialog = new JumpDialog(context);
        jumpDialog.setTtitle(str);
        jumpDialog.setContent(str2);
        jumpDialog.setLeftText(str3);
        jumpDialog.setRightText(str4);
        jumpDialog.onConfirmClickListener(onClickListener2);
        jumpDialog.onCancelClickListener(onClickListener);
        jumpDialog.show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void buyVipDialog(Context context, String str, String str2) {
        centerPopupConfirm(context, str, str2, "取消", $$Lambda$PopupWindowServiceImpl$7K3wr19ADclABD9ILKGh7xyUU.INSTANCE, "去购买", $$Lambda$PopupWindowServiceImpl$elOmc8YIjM7SHxZFFU_6kr3KuKQ.INSTANCE);
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void vipLineDialog(Context context) {
        buyVipDialog(context, "VIP顺畅线路", "购买任意【VIP】商品可使用");
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void svipLineDialog(Context context) {
        buyVipDialog(context, "SVIP高速线路", "【SVIP】专享福利，独享高速不卡顿");
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void noticeView(Activity activity, NoticeInfo noticeInfo, View.OnClickListener onClickListener) {
        NoticeToastView noticeToastView = new NoticeToastView(activity, noticeInfo);
        noticeToastView.setOnClickListener(onClickListener);
        noticeToastView.show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void hiddenNoticeView(View view) {
        if (view instanceof NoticeView) {
            ((NoticeView) view).dismiss();
        }
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void auditView(Context context, int i, AuditListener auditListener) {
        AuditView auditView = new AuditView(context, i);
        auditView.setListener(auditListener);
        new XPopup.Builder(context).dismissOnBackPressed(true).dismissOnTouchOutside(true).popupType(PopupType.Center).asCustom(auditView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void resetIdentifyCardView(Context context, int i, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        ResetIdentifyCardView resetIdentifyCardView = new ResetIdentifyCardView(context, i);
        resetIdentifyCardView.setOnSuccessOnClickListener(onClickListener);
        resetIdentifyCardView.setOnVerificationOnClickListener(onClickListener2);
        new XPopup.Builder(context).popupType(PopupType.Center).asCustom(resetIdentifyCardView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void hotfixView(Context context, int i) {
        new XPopup.Builder(context).dismissOnBackPressed(false).dismissOnTouchOutside(false).popupType(PopupType.Center).asCustom(new HotfixView2(context)).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void sharePostView(Context context, int i, int i2, String str) {
        new XPopup.Builder(context).popupType(PopupType.Center).asCustom(new SharePostView(context, i, i2, str)).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void filterMovieView(Context context, View view, int i, FilterOnClickListener filterOnClickListener) {
        filterMovieView(context, view, i, 0, filterOnClickListener);
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void filterMovieView(Context context, View view, int i, int i2, final FilterOnClickListener filterOnClickListener) {
        FilterMovieView filterMovieView = this.filterMovieView;
        if (filterMovieView == null || !filterMovieView.isShow()) {
            this.filterMovieView = new FilterMovieView(context, i2, i);
            this.filterMovieView.setFilterClickListener(filterOnClickListener);
            new XPopup.Builder(context).atView(view).isClickThrough(true).setPopupCallback(new SimpleCallback() { // from class: com.seven.movie.dialog.app.service.PopupWindowServiceImpl.24
                @Override // com.lxj.xpopup.interfaces.SimpleCallback, com.lxj.xpopup.interfaces.XPopupCallback
                public void onDismiss() {
                    FilterOnClickListener filterOnClickListener2 = filterOnClickListener;
                    if (filterOnClickListener2 != null) {
                        filterOnClickListener2.onCloseClick();
                    }
                }
            }).asCustom(this.filterMovieView);
            this.filterMovieView.toggle();
            return;
        }
        this.filterMovieView.dismiss();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void rewardAppendMoneyView(Context context, int i, RewardListener rewardListener) {
        RewardAppendMoneyView rewardAppendMoneyView = new RewardAppendMoneyView(context, i);
        rewardAppendMoneyView.setRewardListener(rewardListener);
        new XPopup.Builder(context).hasStatusBarShadow(false).isDestroyOnDismiss(true).popupType(PopupType.Center).asCustom(rewardAppendMoneyView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void topSetView(Context context, View view, TopSetListener topSetListener) {
        TopSetView topSetView = new TopSetView(context);
        topSetView.setTopSetListener(topSetListener);
        new XPopup.Builder(context).isDestroyOnDismiss(true).atView(view).hasShadowBg(false).asCustom(topSetView).show();
    }

    @Override // com.seven.movie.commonservice.dialog.service.PopupWindowService
    public void walletPrivateView(Context context, View.OnClickListener onClickListener) {
        WalletPrivateView walletPrivateView = new WalletPrivateView(context);
        walletPrivateView.setMOnClickListener(onClickListener);
        new XPopup.Builder(context).popupType(PopupType.Bottom).asCustom(walletPrivateView).show();
    }
}
