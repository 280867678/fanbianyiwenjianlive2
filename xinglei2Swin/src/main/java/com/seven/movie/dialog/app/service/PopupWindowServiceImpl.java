package com.seven.movie.dialog.app.service;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.FrameLayout;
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
import com.app.hubert.guide.model.HighLight.Shape;
import com.app.hubert.guide.model.HighlightOptions;
import com.jess.arms.integration.AppManager;
import com.lxj.xpopup.XPopup.Builder;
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
import com.seven.movie.commonres.utils.SetCaheDataManager;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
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
import com.seven.movie.commonservice.im.bean.ChatInfo;
import com.seven.movie.commonservice.im.bean.NoticeInfo;
import com.seven.movie.commonservice.im.service.ImageSelectCallBack;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.lvideo.service.OnInputCallBack;
import com.seven.movie.commonservice.lvideo.service.OnLVideoShareCallBack;
import com.seven.movie.commonservice.pay.bean.BankInfop;
import com.seven.movie.commonservice.pay.bean.rep.Buytimep;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.commonservice.pay.bean.rep.TimeSelect;
import com.seven.movie.commonservice.pay.bean.rep.TransactionTypep;
import com.seven.movie.commonservice.pay.listener.PaymentListListener;
import com.seven.movie.commonservice.systemsetting.bean.ApkUpgrade;
import com.seven.movie.commonservice.update.service.UpgradeListener;
import com.seven.movie.commonservice.update.service.UpgradeViewCallback;
import com.seven.movie.commonservice.user.bean.PaymentTypep.PayChannelsBean;
import com.seven.movie.commonservice.wallet.bean.QuotaConversionWalletp;
import com.seven.movie.dialog.R;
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
import com.seven.movie.dialog.view.CommentInputView$OnCommentInput;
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

@Route(name = "弹窗服务", path = "/dialog/service/PopupWindowService")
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

    static /* synthetic */ void lambda$buyVipDialog$1(View view) {
    }

    public void showLoading(Context context) {
        BasePopupView basePopupView = this.mLoadingView;
        if (basePopupView != null) {
            basePopupView.dismiss();
            this.mLoadingView = null;
        }
        this.mLoadingView = new Builder(context).dismissOnBackPressed(Boolean.valueOf(false)).dismissOnTouchOutside(Boolean.valueOf(false)).hasShadowBg(Boolean.valueOf(false)).asCustom(new LoadingView(context)).show();
    }

    public void showLoading(Context context, String str) {
        BasePopupView basePopupView = this.mLoadingView;
        if (basePopupView != null) {
            basePopupView.dismiss();
            this.mLoadingView = null;
        }
        this.mLoadingView = new Builder(context).dismissOnBackPressed(Boolean.valueOf(false)).dismissOnTouchOutside(Boolean.valueOf(false)).hasShadowBg(Boolean.valueOf(false)).asCustom(new LoadingView(context, str)).show();
    }

    public void hiddenLoading() {
        BasePopupView basePopupView = this.mLoadingView;
        if (basePopupView != null) {
            basePopupView.dismiss();
            this.mLoadingView.destroy();
            this.mLoadingView = null;
        }
    }

    public void chooseSex(Context context, final OnSelect onSelect) {
        new Builder(context).popupType(PopupType.Bottom).asCustom((BottomSexChooseView) new BottomSexChooseView(context).setStringData("性别一经选定不可修改", new String[]{"男", "女", "保存"}, null).setCheckedPosition(-1).setOnSelectListener(new OnSelectListener() {
            public void onSelect(int i, String str) {
                str = onSelect;
                if (str != null) {
                    str.select(i);
                }
            }
        })).show();
    }

    public void choosePostFileType(Context context, final OnSelect onSelect) {
        BottomSexChooseView bottomSexChooseView = (BottomSexChooseView) new BottomSexChooseView(context).setStringData("请选择图片或视频", new String[]{"选择图片", "选择视频"}, null).setCheckedPosition(-1).setOnSelectListener(new OnSelectListener() {
            public void onSelect(int i, String str) {
                str = onSelect;
                if (str != null) {
                    str.select(i);
                }
            }
        });
        bottomSexChooseView.setChooseType(2);
        new Builder(context).popupType(PopupType.Bottom).asCustom(bottomSexChooseView).show();
    }

    public void choosePicQuality(Context context, final OnSelect onSelect) {
        int fetchResolutionType = CacheManager.INSTANCE.fetchResolutionType() - 1;
        if (fetchResolutionType == 4) {
            fetchResolutionType = 0;
        }
        new Builder(context).popupType(PopupType.Bottom).asCustom((ResolutionView) new ResolutionView(context, false, true).setStringData("请选择画质", SetCaheDataManager.INSTANCE.getQualityDatas(), null).setCheckedPosition(fetchResolutionType).setOnSelectListener(new OnSelectListener() {
            public void onSelect(int i, String str) {
                str = onSelect;
                if (str != null) {
                    str.select(i);
                }
            }
        })).show();
    }

    public void chooseLine(Context context, String str, final OnSelect onSelect) {
        str = CacheManager.INSTANCE.fetchPlayerUserLine(str);
        BasePopupView resolutionView = new ResolutionView(context, false, true);
        resolutionView.setStringData("请选择线路", SetCaheDataManager.INSTANCE.getLineDatas(str), null).setCheckedPosition(SetCaheDataManager.INSTANCE.getLineSelectPosition(str)).setOnSelectListener(new OnSelectListener() {
            public void onSelect(int i, String str) {
                str = onSelect;
                if (str != null) {
                    str.select(i);
                }
            }
        });
        new Builder(context).popupType(PopupType.Bottom).asCustom(resolutionView).show();
    }

    public void commentInput(Context context, String str, final OnInputCallBack onInputCallBack) {
        new Builder(context).autoOpenSoftInput(Boolean.valueOf(true)).asCustom(new CommentInputView(context).setContent(str).setConfirmListener(new OnInputConfirmListener() {
            public void onConfirm(String str) {
                OnInputCallBack onInputCallBack = onInputCallBack;
                if (onInputCallBack != null) {
                    onInputCallBack.onConfirm(str);
                }
            }
        }).setCancelListener(new OnInputCancelListener() {
            public void onCancel(String str) {
                OnInputCallBack onInputCallBack = onInputCallBack;
                if (onInputCallBack != null) {
                    onInputCallBack.onCancel(str);
                }
            }
        })).show();
    }

    public void commentInput(Context context, String str, String str2, final OnInputCallBack onInputCallBack) {
        new Builder(context).autoOpenSoftInput(Boolean.valueOf(true)).asCustom(new CommentInputView(context).setContent(str).setHintText(str2).setConfirmListener(new OnInputConfirmListener() {
            public void onConfirm(String str) {
                OnInputCallBack onInputCallBack = onInputCallBack;
                if (onInputCallBack != null) {
                    onInputCallBack.onConfirm(str);
                }
            }
        }).setCancelListener(new OnInputCancelListener() {
            public void onCancel(String str) {
                OnInputCallBack onInputCallBack = onInputCallBack;
                if (onInputCallBack != null) {
                    onInputCallBack.onCancel(str);
                }
            }
        })).show();
    }

    public void commentInput(Context context, String str, String str2, int i, boolean z, final OnInputCallBack onInputCallBack) {
        new Builder(context).autoOpenSoftInput(Boolean.valueOf(true)).hasShadowBg(Boolean.valueOf(z)).asCustom(new CommentInputView(context).setContent(str).setHintText(str2).setInputMaxLength(i).setConfirmListener(new OnInputConfirmListener() {
            public void onConfirm(String str) {
                OnInputCallBack onInputCallBack = onInputCallBack;
                if (onInputCallBack != null) {
                    onInputCallBack.onConfirm(str);
                }
            }
        }).setCancelListener(new OnInputCancelListener() {
            public void onCancel(String str) {
                OnInputCallBack onInputCallBack = onInputCallBack;
                if (onInputCallBack != null) {
                    onInputCallBack.onCancel(str);
                }
            }
        })).show();
    }

    public void commentInput(Context context, String str, String str2, int i, boolean z, boolean z2, final OnInputCallBack onInputCallBack) {
        new Builder(context).autoOpenSoftInput(Boolean.valueOf(true)).hasShadowBg(Boolean.valueOf(z)).asCustom(new CommentInputView(context).setContent(str).setHintText(str2).setInputMaxLength(i).isAddFile(z2).setOnCommentInput(new CommentInputView$OnCommentInput() {
            public void onAddFile() {
                OnInputCallBack onInputCallBack = onInputCallBack;
                if (onInputCallBack != null) {
                    onInputCallBack.onAddFile();
                }
            }
        }).setConfirmListener(new OnInputConfirmListener() {
            public void onConfirm(String str) {
                OnInputCallBack onInputCallBack = onInputCallBack;
                if (onInputCallBack != null) {
                    onInputCallBack.onConfirm(str);
                }
            }
        }).setCancelListener(new OnInputCancelListener() {
            public void onCancel(String str) {
                OnInputCallBack onInputCallBack = onInputCallBack;
                if (onInputCallBack != null) {
                    onInputCallBack.onCancel(str);
                }
            }
        })).show();
    }

    public void centerPopupConfirm(Context context, String str, OnConfirm onConfirm) {
        BasePopupView basePopupView = this.centerPopupDialog;
        if (basePopupView == null || !basePopupView.isShow()) {
            this.centerPopupDialog = new CenterPopupDialog(context).setConfirmListener(onConfirm);
            this.centerPopupDialog.setTextContent(str);
            new Builder(context).popupType(PopupType.Center).asCustom(this.centerPopupDialog).show();
        }
    }

    public void withdrawCheck(Context context, String str) {
        new Builder(context).asCustom(new WithdrawCheckVIew(context).setDesc(str)).show();
    }

    public void addressShowView(Context context, AddressListener addressListener) {
        BasePopupView addressView = new AddressView(context);
        addressView.setOnCallBack(addressListener);
        new Builder(context).popupType(PopupType.Bottom).asCustom(addressView).show();
    }

    public void bankView(Context context, List<BankInfop> list, BankInfoListener bankInfoListener) {
        BasePopupView bankView = new BankView(context, list);
        bankView.initBankInfoListener(bankInfoListener);
        new Builder(context).popupType(PopupType.Bottom).asCustom(bankView).show();
    }

    public void announcementView(Context context, String str, boolean z) {
        new Builder(context).asCustom(new AnnouncementView(context, str, z)).show();
    }

    public void upgradeView(Context context, boolean z, String str, String str2, String str3, String str4, OnUpdateListener onUpdateListener) {
        this.mUpdateDialog = new UpdateDialog(context, z, str, str2, str3, str4, onUpdateListener);
        this.mUpdateDialog.show();
    }

    public void upgradeView(Context context, boolean z, String str, String str2, String str3, String str4, String str5, Boolean bool, OnUpdateListener onUpdateListener) {
        this.mUpdateDialog = new UpdateDialog(context, z, str, str2, str3, str4, str5, bool.booleanValue(), onUpdateListener);
        this.mUpdateDialog.show();
    }

    public boolean isUpgradeViewShow() {
        Dialog dialog = this.mUpdateDialog;
        return dialog != null && dialog.isShowing();
    }

    public void setProgress(int i) {
        UpdateDialog updateDialog = this.mUpdateDialog;
        if (updateDialog != null) {
            updateDialog.setProgress(i);
        }
    }

    public void setUpdateStatus(int i) {
        UpdateDialog updateDialog = this.mUpdateDialog;
        if (updateDialog != null) {
            updateDialog.showDownloadStatus(i);
        }
    }

    public void showUpgradeView(ApkUpgrade apkUpgrade, OnUpgradeListener onUpgradeListener) {
        ApkUpgrade upgradeDialog = new UpgradeDialog(AppManager.getAppManager().getTopActivity(), apkUpgrade.isForceUpgrade(), SessionManager.getDefault().getSessionBrand().getH5Url(), apkUpgrade.getApkVersion(), apkUpgrade.getDescRich(), onUpgradeListener);
        if (onUpgradeListener != null) {
            onUpgradeListener.callView(upgradeDialog);
        }
        upgradeDialog.showView();
    }

    public void showUpdateResource(UpgradeListener upgradeListener) {
        UpgradeViewCallback apkResDownloadDialog = new ApkResDownloadDialog(AppManager.getAppManager().getTopActivity(), upgradeListener);
        if (upgradeListener != null) {
            upgradeListener.callView(apkResDownloadDialog);
        }
    }

    public void setForceUpdate(Context context, boolean z) {
        context = this.mUpdateDialog;
        if (context != null) {
            context.showCloseBtn(false);
        }
    }

    public void recyclingView(Context context, int i, long j, QuotaConversionWalletp quotaConversionWalletp) {
        new Builder(context).asCustom(new RecyclingView(context, i, j, quotaConversionWalletp)).show();
    }

    public void showNoticePop(Context context, String str, NormalListener normalListener, CloseListener closeListener) {
        BasePopupView noticePopView = new NoticePopView(context, str);
        noticePopView.setmNormalListener(normalListener);
        noticePopView.setmCloseListener(closeListener);
        new Builder(context).dismissOnTouchOutside(Boolean.valueOf(null)).asCustom(noticePopView).show();
    }

    public void homeNoticePop(Context context, String str, boolean z, boolean z2, String str2, NormalListener normalListener) {
        new Builder(context).popupType(PopupType.Center).dismissOnTouchOutside(Boolean.valueOf(false)).asCustom(new HomeNoticePopView(context).setUrl(str).setIsOutLink(z2).setButtonConfig(str2).isParamsSwitch(z).setOnClickListener(normalListener)).show();
    }

    public void communityNoticePop(Context context, String str, NormalListener normalListener) {
        new Builder(context).popupType(PopupType.Center).dismissOnTouchOutside(Boolean.valueOf(null)).asCustom(new CommunityNoticePopView(context).setUrl(str).setOnClickListener(normalListener)).show();
    }

    public void centerPopupChoose(Context context, String str, String str2, OnConfirm onConfirm, String str3, OnConfirm onConfirm2) {
        onConfirm = new CenterPopupDialog(context).setConfirmListener(onConfirm);
        onConfirm.setConfirmText(str2);
        onConfirm.setConfirmLight();
        onConfirm.setTextContent(str);
        onConfirm.setCancelText(str3);
        onConfirm.setLeftConfirmListener(onConfirm2);
        new Builder(context).popupType(PopupType.Center).asCustom(onConfirm).show();
    }

    public void centerPopupOneConfirm(Context context, String str, String str2, OnConfirm onConfirm) {
        centerPopupOneConfirm(context, str, str2, onConfirm, true, true);
    }

    public void centerPopupOneConfirm(Context context, String str, String str2, OnConfirm onConfirm, boolean z, boolean z2) {
        BasePopupView basePopupView = this.centerPopupDialog;
        if (basePopupView == null || !basePopupView.isShow()) {
            this.centerPopupDialog = new CenterPopupDialog(context).setConfirmListener(onConfirm);
            this.centerPopupDialog.showOneButton();
            this.centerPopupDialog.setConfirmText(str2);
            this.centerPopupDialog.setConfirmLight();
            this.centerPopupDialog.setTextContent(str);
            new Builder(context).popupType(PopupType.Center).dismissOnTouchOutside(Boolean.valueOf(z)).dismissOnBackPressed(Boolean.valueOf(z2)).asCustom(this.centerPopupDialog).show();
        }
    }

    public void BuyTimeView(Context context, List<Buytimep> list, Integer num, OnTimeListener onTimeListener) {
        BasePopupView buyTimeView = new BuyTimeView(context, list, num.intValue());
        buyTimeView.setOnclickListener(onTimeListener);
        new Builder(context).popupType(PopupType.Bottom).asCustom(buyTimeView).show();
    }

    public void transcationTypeView(Context context, List<TransactionTypep> list, TransactionTypeListener transactionTypeListener) {
        BasePopupView transactionTypeView = new TransactionTypeView(context, list);
        transactionTypeView.setListener(transactionTypeListener);
        new Builder(context).popupType(PopupType.Bottom).asCustom(transactionTypeView).show();
    }

    public void lVideoShare(Context context, LVideoPage lVideoPage, LVideoAddr lVideoAddr, int i, String str, String str2, OnLVideoShareCallBack onLVideoShareCallBack) {
        new Builder(context).popupType(PopupType.Bottom).asCustom(new LVideoShareView(context).setVName(str).setCacheState(i).setVideoData(lVideoPage).setDownData(lVideoAddr).setCode(str2).setShareCallBack(onLVideoShareCallBack)).show();
    }

    public void uploadProgressBar(Context context, OnClickListener onClickListener) {
        this.uploadProgressBarView = new UploadProgressBarView(context);
        this.uploadProgressBarView.setOnCloseListener(onClickListener);
        new Builder(context).dismissOnTouchOutside(Boolean.valueOf(null)).asCustom(this.uploadProgressBarView).show();
    }

    public void setUploadProgress(long j, int i) {
        UploadProgressBarView uploadProgressBarView = this.uploadProgressBarView;
        if (uploadProgressBarView != null) {
            uploadProgressBarView.setProgress(j, i);
        }
    }

    public void hiddenUploadLoading() {
        BasePopupView basePopupView = this.uploadProgressBarView;
        if (basePopupView != null) {
            basePopupView.dismiss();
        }
    }

    public void cancelUploadView(Context context, OnConfirm onConfirm, OnConfirm onConfirm2) {
        cancelUploadView(context, "确定取消上传附件", onConfirm, onConfirm2);
    }

    public void cancelUploadView(Context context, String str, OnConfirm onConfirm, OnConfirm onConfirm2) {
        BasePopupView centerPopupDialog = new CenterPopupDialog(context);
        centerPopupDialog.setLeftConfirmListener(onConfirm);
        centerPopupDialog.setConfirmListener(onConfirm2);
        centerPopupDialog.setTextContent(str);
        centerPopupDialog.setCancelText("确定");
        centerPopupDialog.setConfirmText("取消");
        new Builder(context).asCustom(centerPopupDialog).show();
    }

    public void tagInputView(Context context, TagInputListener tagInputListener) {
        BasePopupView tagInputView = new TagInputView(context);
        tagInputView.setMTagInputListener(tagInputListener);
        new Builder(context).autoOpenSoftInput(Boolean.valueOf(true)).asCustom(tagInputView).show();
    }

    public void verificationView(Context context, NormalListener normalListener) {
        this.verificationView = new VerificationView(context);
        this.verificationView.setCloseListener(normalListener);
        normalListener = new Builder(context);
        context = Boolean.valueOf(null);
        normalListener.dismissOnBackPressed(context).dismissOnTouchOutside(context).asCustom(this.verificationView).show();
    }

    public void centerPopupPay(Context context, String str, String str2, int i, int i2, OnConfirm onConfirm, String str3, OnConfirm onConfirm2) {
        BasePopupView basePopupView = this.centerPopupDialog;
        if (basePopupView == null || !basePopupView.isShow()) {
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

    public View paymentLVideoView(Context context, String str, Double d, PaymentListener paymentListener) {
        return createPaymentLongVideoView(context, str, d, paymentListener, false, false);
    }

    public View paymentLongVideoView(Context context, String str, Double d, PaymentListener paymentListener) {
        return createPaymentLongVideoView(context, str, d, paymentListener, false, true);
    }

    public View paymentLongVideoView(Context context, String str, Double d, PaymentListener paymentListener, boolean z) {
        return createPaymentLongVideoView(context, str, d, paymentListener, z, true);
    }

    private View createPaymentLongVideoView(Context context, String str, Double d, PaymentListener paymentListener, boolean z, boolean z2) {
        View paymentLVideoView = new PaymentLVideoView(context, str, d.doubleValue(), z2, z);
        paymentLVideoView.setPaymentListener(paymentListener);
        new Builder(context).asCustom(paymentLVideoView).show();
        return paymentLVideoView;
    }

    public boolean isPaymentViewShow(View view) {
        PaymentLVideoView paymentLVideoView = (PaymentLVideoView) view;
        return (paymentLVideoView == null || paymentLVideoView.isShow() == null) ? null : true;
    }

    public void hiddenPaymentDialog(View view) {
        if (view instanceof PaymentLVideoView) {
            ((PaymentLVideoView) view).dismiss();
        }
    }

    public void cacheDownAlbumView(Context context, String str, String str2, int i, EncodeVideoListener encodeVideoListener) {
        new Builder(context).popupType(PopupType.Center).asCustom(new CacheDownAlbumView(context, str, str2, i, encodeVideoListener)).show();
    }

    public void timeSelectView(Context context, List<TimeSelect> list, TimeSelectListener timeSelectListener) {
        BasePopupView timeSelectView = new TimeSelectView(context, list);
        timeSelectView.setListener(timeSelectListener);
        new Builder(context).asCustom(timeSelectView).show();
    }

    public void identifyCardView(Activity activity, String str) {
        new Builder(activity).asCustom(new IdentifyCardView(activity, str)).show();
    }

    public void noAccessView(Context context) {
        BasePopupView noAccessView = new NoAccessView(context);
        Builder builder = new Builder(context);
        context = Boolean.valueOf(null);
        builder.dismissOnBackPressed(context).dismissOnTouchOutside(context).asCustom(noAccessView).show();
    }

    public void minorWarningView(Context context, OnClickListener onClickListener) {
        BasePopupView minorWarningView = new MinorWarningView(context);
        minorWarningView.setHOnClickListener(onClickListener);
        onClickListener = new Builder(context);
        context = Boolean.valueOf(null);
        onClickListener.dismissOnBackPressed(context).dismissOnTouchOutside(context).asCustom(minorWarningView).show();
    }

    public void dedicatedServiceView(Context context, int i) {
        new Builder(context).asCustom(new DedicatedServiceView(context, i)).show();
    }

    public void lVideoDown(Context context, String str, String str2, String str3, int i, long j, int i2, EncodeVideoListener encodeVideoListener) {
        str = new LVideoDownView(context).setDownUrl(str).setVName(str2).setType(str3).setMovieId(i).setTotalSize(j).fromStatus(i2);
        str.setOnVideoListener(encodeVideoListener);
        context = new Builder(context).popupType(PopupType.Center);
        str2 = Boolean.valueOf(null);
        context.dismissOnBackPressed(str2).dismissOnTouchOutside(str2).asCustom(str).show();
    }

    public void showNewbieGuideCircle(Fragment fragment, String str, View view, int i) {
        NewbieGuide.with(fragment).setLabel(str).anchor(view).setShowCounts(1).addGuidePage(GuidePage.newInstance().addHighLightWithOptions(view, Shape.CIRCLE, new HighlightOptions.Builder().setOnHighlightDrewListener(new OnHighlightDrewListener() {
            public void onHighlightDrew(Canvas canvas, RectF rectF) {
                Paint paint = new Paint();
                paint.setColor(-1);
                paint.setAntiAlias(true);
                paint.setFilterBitmap(true);
                paint.setStyle(Style.STROKE);
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, paint);
            }
        }).build()).setLayoutRes(i, new int[null])).show();
    }

    public void showNewbieGuideCircle(Activity activity, String str, View view, NestedScrollView nestedScrollView, int i, int i2, OnClickListener onClickListener) {
        final NestedScrollView nestedScrollView2 = nestedScrollView;
        final Activity activity2 = activity;
        final View view2 = view;
        final OnClickListener onClickListener2 = onClickListener;
        NewbieGuide.with(activity).setLabel(str).setShowCounts(1).alwaysShow(true).addGuidePage(GuidePage.newInstance().setLayoutRes(i, new int[0])).setOnGuideChangedListener(new OnGuideChangedListener() {
            public void onShowed(Controller controller) {
            }

            public void onRemoved(Controller controller) {
                nestedScrollView2.fullScroll(130);
                nestedScrollView2.post(new -$$Lambda$PopupWindowServiceImpl$15$MUGx5pdrmXLmYCrBL8JO-3CU0_A(this, activity2, view2, onClickListener2));
            }

            public /* synthetic */ void lambda$onRemoved$0$PopupWindowServiceImpl$15(Activity activity, View view, OnClickListener onClickListener) {
                SessionManager.getDefault().putCommonCache(ApiConstant.SETTING_GUIDE, true);
                PopupWindowServiceImpl.this.guideView(activity, view.getHeight(), onClickListener);
            }
        }).show();
    }

    public void showNewbieGuide(Activity activity, String str, View view, int i, final int i2, final OnClickListener onClickListener) {
        NewbieGuide.with(activity).setLabel(str).setShowCounts(1).alwaysShow(true).addGuidePage(GuidePage.newInstance().addHighLightWithOptions(view, Shape.CIRCLE, new HighlightOptions.Builder().setOnHighlightDrewListener(new OnHighlightDrewListener() {
            public void onHighlightDrew(Canvas canvas, RectF rectF) {
                Paint paint = new Paint();
                paint.setColor(-1);
                paint.setAntiAlias(true);
                paint.setFilterBitmap(true);
                paint.setStyle(Style.STROKE);
                Bitmap decodeResource = BitmapFactory.decodeResource(PopupWindowServiceImpl.this.mContext.getResources(), i2);
                canvas.drawBitmap(decodeResource, rectF.centerX() - ((float) (decodeResource.getWidth() / 2)), rectF.centerY() - ((float) (decodeResource.getHeight() / 2)), paint);
            }
        }).build()).setLayoutRes(i, new int[null])).setOnGuideChangedListener(new OnGuideChangedListener() {
            public void onShowed(Controller controller) {
                SessionManager.getDefault().putCommonCache(ApiConstant.SETTING_GUIDE, true);
            }

            public void onRemoved(Controller controller) {
                onClickListener.onClick(new View(PopupWindowServiceImpl.this.mContext));
            }
        }).show();
    }

    public void showNewbieGuideCircle(final Activity activity, String str, View view, int i, final int i2) {
        NewbieGuide.with(activity).setLabel(str).setShowCounts(1).alwaysShow(true).addGuidePage(GuidePage.newInstance().addHighLightWithOptions(view, Shape.CIRCLE, new HighlightOptions.Builder().setOnHighlightDrewListener(new OnHighlightDrewListener() {
            public void onHighlightDrew(Canvas canvas, RectF rectF) {
                Paint paint = new Paint();
                paint.setColor(-1);
                paint.setAntiAlias(true);
                paint.setFilterBitmap(true);
                Bitmap bitmap = ((BitmapDrawable) activity.getResources().getDrawable(i2)).getBitmap();
                canvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Rect(((int) rectF.centerX()) - bitmap.getWidth(), ((int) rectF.centerY()) - bitmap.getHeight(), ((int) rectF.centerX()) + bitmap.getWidth(), ((int) rectF.centerY()) + bitmap.getHeight()), paint);
            }
        }).build()).setLayoutRes(i, new int[null])).show();
    }

    public void firstNotNetWorkView(Activity activity, OnClickListener onClickListener) {
        this.firstNotNetWorkView = new FirstNotNetWorkView(activity);
        this.firstNotNetWorkView.setMOnClickListener(onClickListener);
        onClickListener = new Builder(activity);
        activity = Boolean.valueOf(null);
        onClickListener.dismissOnBackPressed(activity).dismissOnTouchOutside(activity).asCustom(this.firstNotNetWorkView).show();
    }

    public void dismissFirstNotNetWorkView() {
        BasePopupView basePopupView = this.firstNotNetWorkView;
        if (basePopupView != null && basePopupView.isShow()) {
            this.firstNotNetWorkView.dismiss();
        }
    }

    public void resolutionView(Context context, final OnSelectResolution onSelectResolution) {
        String[] stringArray = context.getResources().getStringArray(R.array.video_resolution);
        new Builder(context).popupType(PopupType.Bottom).asCustom((ResolutionView) new ResolutionView(context, true, false).setStringData("", stringArray, null).setCheckedPosition(SessionManager.getDefault().getCommonIntegerCache(ApiConstant.VIDEO_RESOLUTION, 1)).setOnSelectListener(new OnSelectListener() {
            public void onSelect(int i, String str) {
                OnSelectResolution onSelectResolution = onSelectResolution;
                if (onSelectResolution != null) {
                    onSelectResolution.onSelect(str, i);
                    SessionManager.getDefault().putCommonCache(ApiConstant.VIDEO_RESOLUTION, i);
                }
            }
        })).show();
    }

    public void rewardView(Context context, int i, int i2, RewardListener rewardListener) {
        new Builder(context).hasStatusBarShadow(null).isDestroyOnDismiss(1).popupType(PopupType.Center).asCustom(new RewardView(context, i, i2, rewardListener)).show();
    }

    public void chatSettingView(Activity activity, boolean z, View view, ChatMoreListener chatMoreListener) {
        BasePopupView chatMorePopView = new ChatMorePopView(activity);
        chatMorePopView.setBlackout(z);
        chatMorePopView.setChatMoreListener(chatMoreListener);
        new Builder(activity).isDestroyOnDismiss(false).atView(view).hasShadowBg(Boolean.valueOf(false)).asCustom(chatMorePopView).show();
    }

    public void chatHelloView(Activity activity, List<ChatInfo> list) {
        BasePopupView chatHelloView = new ChatHelloView(activity);
        chatHelloView.setHelloChatInfoList(list);
        list = new Builder(activity);
        Boolean valueOf = Boolean.valueOf(false);
        list.isDestroyOnDismiss(false).dismissOnBackPressed(valueOf).dismissOnTouchOutside(valueOf).popupType(PopupType.Center).hasShadowBg(Boolean.valueOf(true)).asCustom(chatHelloView).show();
    }

    public void paymentView(Context context, List<Payp> list, int i, List<PayChannelsBean> list2, int i2, String str, String str2, int i3, int i4, PaymentListListener paymentListListener) {
        BasePopupView paymentView = new PaymentView(context, list, i, list2, i2, str, str2, i3, i4);
        paymentView.setPaymentListener(paymentListListener);
        new Builder(context).popupType(PopupType.Center).asCustom(paymentView).show();
    }

    public void recordListView(Context context) {
        new Builder(context).popupType(PopupType.Center).asCustom(new RecordListView(context)).show();
    }

    public void guideView(Context context, int i, OnClickListener onClickListener) {
        FrameLayout guideView = new GuideView(context, i);
        guideView.setOnClickListener(onClickListener);
        new Builder(context).popupType(PopupType.Center).asCustom(guideView).show();
    }

    public void activityMoreView(Context context, View view, ActivityMoreListener activityMoreListener) {
        BasePopupView activityMoreView = new ActivityMoreView(context);
        activityMoreView.setActivityMoreListener(activityMoreListener);
        new Builder(context).isDestroyOnDismiss(false).atView(view).hasShadowBg(Boolean.valueOf(false)).asCustom(activityMoreView).show();
    }

    public void balanceNotEnough(Context context) {
        Dialog jumpDialog = new JumpDialog(context);
        jumpDialog.setTtitle("余额不足");
        jumpDialog.setContent("余额不足，请先充值！");
        jumpDialog.setLeftText("取消");
        jumpDialog.setRightText("去充值");
        jumpDialog.onConfirmClickListener(-$$Lambda$PopupWindowServiceImpl$Htcn88-1ykG_V18uOHsVMp_F_rU.INSTANCE);
        jumpDialog.show();
    }

    public void imageViewerPopupView(Context context, ImageView imageView, Object obj) {
        BasePopupView imageViewerPopupView = new ImageViewerPopupView(context);
        imageViewerPopupView.setSingleSrcView(imageView, obj);
        imageViewerPopupView.setXPopupImageLoader(new PicImageLoader(obj));
        imageViewerPopupView.isShowIndicator(false);
        imageViewerPopupView.isShowPlaceholder(false);
        imageViewerPopupView.isShowSaveButton(false);
        new Builder(context).isDestroyOnDismiss(true).asCustom(imageViewerPopupView).show();
    }

    public void imageViewerPopupView(Context context, final ImageView imageView, int i, List<Object> list) {
        new Builder(imageView.getContext()).asImageViewer(imageView, i, list, new OnSrcViewUpdateListener() {
            public void onSrcViewUpdate(@NonNull ImageViewerPopupView imageViewerPopupView, int i) {
                imageViewerPopupView.updateSrcView(imageView);
            }
        }, new XPopupImgLoader()).isInfinite(false).isShowIndicator(false).isShowPlaceholder(false).isShowSaveButton(false).isShowCircleIndicator(false).show();
    }

    public void imageViewerPopupView(Context context, ImageView imageView, int i, List<Object> list, final ImageSelectCallBack imageSelectCallBack) {
        new Builder(imageView.getContext()).asImageViewer(imageView, i, list, new OnSrcViewUpdateListener() {
            public void onSrcViewUpdate(@NonNull ImageViewerPopupView imageViewerPopupView, int i) {
                imageViewerPopupView.updateSrcView(imageSelectCallBack.getCurrentImageView(i));
            }
        }, new XPopupImgLoader()).isInfinite(false).isShowIndicator(false).isShowPlaceholder(false).isShowSaveButton(false).show();
    }

    public void imageViewerPopupView(Context context, ImageView imageView, int i, List<Object> list, boolean z, final ImageSelectCallBack imageSelectCallBack) {
        new Builder(imageView.getContext()).asImageViewer(imageView, i, list, new OnSrcViewUpdateListener() {
            public void onSrcViewUpdate(@NonNull ImageViewerPopupView imageViewerPopupView, int i) {
                imageViewerPopupView.updateSrcView(imageSelectCallBack.getCurrentImageView(i));
            }
        }, new XPopupImgLoader()).isInfinite(false).isShowIndicator(false).isShowPlaceholder(false).isShowSaveButton(false).isShowCircleIndicator(z).show();
    }

    public void largeImageViewerPopupView(Context context, ImageView imageView, int i, List<Object> list, boolean z, final ImageSelectCallBack imageSelectCallBack) {
        new Builder(imageView.getContext()).asLargeImageViewer(imageView, i, list, new OnSrcLViewUpdateListener() {
            public void onSrcViewUpdate(@NonNull LargeImageViewerPopupView largeImageViewerPopupView, int i) {
                largeImageViewerPopupView.updateSrcView(imageSelectCallBack.getCurrentImageView(i));
            }
        }, new LargeImageLoader()).isInfinite(false).isShowIndicator(false).isShowPlaceholder(false).isShowSaveButton(false).isShowCircleIndicator(z).show();
    }

    public void countDownView(Context context, int i, OnClickListener onClickListener) {
        this.countDownView = new CountDownView(context, i);
        this.countDownView.setOnmClickListener(onClickListener);
        i = new Builder(context);
        context = Boolean.valueOf(null);
        i.dismissOnBackPressed(context).dismissOnTouchOutside(context).popupType(PopupType.Center).asCustom(this.countDownView).show();
    }

    public void disimissCountDownView() {
        CountDownView countDownView = this.countDownView;
        if (countDownView != null) {
            countDownView.dismiss();
        }
    }

    public void centerPopupConfirm(Context context, String str, String str2, String str3, OnClickListener onClickListener, String str4, OnClickListener onClickListener2) {
        Dialog jumpDialog = new JumpDialog(context);
        jumpDialog.setTtitle(str);
        jumpDialog.setContent(str2);
        jumpDialog.setLeftText(str3);
        jumpDialog.setRightText(str4);
        jumpDialog.onConfirmClickListener(onClickListener2);
        jumpDialog.onCancelClickListener(onClickListener);
        jumpDialog.show();
    }

    public void buyVipDialog(Context context, String str, String str2) {
        Context context2 = context;
        String str3 = str;
        String str4 = str2;
        centerPopupConfirm(context2, str3, str4, "取消", -$$Lambda$PopupWindowServiceImpl$7K3wr1-9ADclABD9ILKGh7xyU-U.INSTANCE, "去购买", -$$Lambda$PopupWindowServiceImpl$elOmc8YIjM7SHxZFFU_6kr3KuKQ.INSTANCE);
    }

    public void vipLineDialog(Context context) {
        buyVipDialog(context, "VIP顺畅线路", "购买任意【VIP】商品可使用");
    }

    public void svipLineDialog(Context context) {
        buyVipDialog(context, "SVIP高速线路", "【SVIP】专享福利，独享高速不卡顿");
    }

    public void noticeView(Activity activity, NoticeInfo noticeInfo, OnClickListener onClickListener) {
        NoticeToastView noticeToastView = new NoticeToastView(activity, noticeInfo);
        noticeToastView.setOnClickListener(onClickListener);
        noticeToastView.show();
    }

    public void hiddenNoticeView(View view) {
        if (view instanceof NoticeView) {
            ((NoticeView) view).dismiss();
        }
    }

    public void auditView(Context context, int i, AuditListener auditListener) {
        BasePopupView auditView = new AuditView(context, i);
        auditView.setListener(auditListener);
        i = new Builder(context);
        context = Boolean.valueOf(true);
        i.dismissOnBackPressed(context).dismissOnTouchOutside(context).popupType(PopupType.Center).asCustom(auditView).show();
    }

    public void resetIdentifyCardView(Context context, int i, OnClickListener onClickListener, OnClickListener onClickListener2) {
        BasePopupView resetIdentifyCardView = new ResetIdentifyCardView(context, i);
        resetIdentifyCardView.setOnSuccessOnClickListener(onClickListener);
        resetIdentifyCardView.setOnVerificationOnClickListener(onClickListener2);
        new Builder(context).popupType(PopupType.Center).asCustom(resetIdentifyCardView).show();
    }

    public void hotfixView(Context context, int i) {
        i = new HotfixView2(context);
        Builder builder = new Builder(context);
        context = Boolean.valueOf(null);
        builder.dismissOnBackPressed(context).dismissOnTouchOutside(context).popupType(PopupType.Center).asCustom(i).show();
    }

    public void sharePostView(Context context, int i, int i2, String str) {
        new Builder(context).popupType(PopupType.Center).asCustom(new SharePostView(context, i, i2, str)).show();
    }

    public void filterMovieView(Context context, View view, int i, FilterOnClickListener filterOnClickListener) {
        filterMovieView(context, view, i, 0, filterOnClickListener);
    }

    public void filterMovieView(Context context, View view, int i, int i2, final FilterOnClickListener filterOnClickListener) {
        BasePopupView basePopupView = this.filterMovieView;
        if (basePopupView == null || !basePopupView.isShow()) {
            this.filterMovieView = new FilterMovieView(context, i2, i);
            this.filterMovieView.setFilterClickListener(filterOnClickListener);
            new Builder(context).atView(view).isClickThrough(true).setPopupCallback(new SimpleCallback() {
                public void onDismiss() {
                    FilterOnClickListener filterOnClickListener = filterOnClickListener;
                    if (filterOnClickListener != null) {
                        filterOnClickListener.onCloseClick();
                    }
                }
            }).asCustom(this.filterMovieView);
            this.filterMovieView.toggle();
            return;
        }
        this.filterMovieView.dismiss();
    }

    public void rewardAppendMoneyView(Context context, int i, RewardListener rewardListener) {
        BasePopupView rewardAppendMoneyView = new RewardAppendMoneyView(context, i);
        rewardAppendMoneyView.setRewardListener(rewardListener);
        new Builder(context).hasStatusBarShadow(null).isDestroyOnDismiss(1).popupType(PopupType.Center).asCustom(rewardAppendMoneyView).show();
    }

    public void topSetView(Context context, View view, TopSetListener topSetListener) {
        BasePopupView topSetView = new TopSetView(context);
        topSetView.setTopSetListener(topSetListener);
        new Builder(context).isDestroyOnDismiss(true).atView(view).hasShadowBg(Boolean.valueOf(null)).asCustom(topSetView).show();
    }

    public void walletPrivateView(Context context, OnClickListener onClickListener) {
        BasePopupView walletPrivateView = new WalletPrivateView(context);
        walletPrivateView.setMOnClickListener(onClickListener);
        new Builder(context).popupType(PopupType.Bottom).asCustom(walletPrivateView).show();
    }
}
