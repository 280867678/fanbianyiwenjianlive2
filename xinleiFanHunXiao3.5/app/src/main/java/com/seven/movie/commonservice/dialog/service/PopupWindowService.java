package com.seven.movie.commonservice.dialog.service;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.community.listener.RewardListener;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.content.bean.LVideoPage;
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
import com.seven.movie.commonservice.systemsetting.bean.ApkUpgrade;
import com.seven.movie.commonservice.update.service.UpgradeListener;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.commonservice.wallet.bean.QuotaConversionWalletp;
import java.util.List;

/* loaded from: classes10.dex */
public interface PopupWindowService extends BizService {
    void BuyTimeView(Context context, List<Buytimep> list, Integer num, OnTimeListener onTimeListener);

    void activityMoreView(Context context, View view, ActivityMoreListener activityMoreListener);

    void addressShowView(Context context, AddressListener addressListener);

    void announcementView(Context context, String str, boolean z);

    void auditView(Context context, int i, AuditListener auditListener);

    void balanceNotEnough(Context context);

    void bankView(Context context, List<BankInfop> list, BankInfoListener bankInfoListener);

    void buyVipDialog(Context context, String str, String str2);

    void cacheDownAlbumView(Context context, String str, String str2, int i, EncodeVideoListener encodeVideoListener);

    void cancelUploadView(Context context, OnConfirm onConfirm, OnConfirm onConfirm2);

    void cancelUploadView(Context context, String str, OnConfirm onConfirm, OnConfirm onConfirm2);

    void centerPopupChoose(Context context, String str, String str2, OnConfirm onConfirm, String str3, OnConfirm onConfirm2);

    void centerPopupConfirm(Context context, String str, OnConfirm onConfirm);

    void centerPopupConfirm(Context context, String str, String str2, String str3, View.OnClickListener onClickListener, String str4, View.OnClickListener onClickListener2);

    void centerPopupOneConfirm(Context context, String str, String str2, OnConfirm onConfirm);

    void centerPopupOneConfirm(Context context, String str, String str2, OnConfirm onConfirm, boolean z, boolean z2);

    void centerPopupPay(Context context, String str, String str2, int i, int i2, OnConfirm onConfirm, String str3, OnConfirm onConfirm2);

    void chatHelloView(Activity activity, List<ChatInfo> list);

    void chatSettingView(Activity activity, boolean z, View view, ChatMoreListener chatMoreListener);

    void chooseLine(Context context, String str, OnSelect onSelect);

    void choosePicQuality(Context context, OnSelect onSelect);

    void choosePostFileType(Context context, OnSelect onSelect);

    void chooseSex(Context context, OnSelect onSelect);

    void commentInput(Context context, String str, OnInputCallBack onInputCallBack);

    void commentInput(Context context, String str, String str2, int i, boolean z, OnInputCallBack onInputCallBack);

    void commentInput(Context context, String str, String str2, int i, boolean z, boolean z2, OnInputCallBack onInputCallBack);

    void commentInput(Context context, String str, String str2, OnInputCallBack onInputCallBack);

    void communityNoticePop(Context context, String str, NormalListener normalListener);

    void countDownView(Context context, int i, View.OnClickListener onClickListener);

    void dedicatedServiceView(Context context, int i);

    void disimissCountDownView();

    void dismissFirstNotNetWorkView();

    void filterMovieView(Context context, View view, int i, int i2, FilterOnClickListener filterOnClickListener);

    void filterMovieView(Context context, View view, int i, FilterOnClickListener filterOnClickListener);

    void firstNotNetWorkView(Activity activity, View.OnClickListener onClickListener);

    void guideView(Context context, int i, View.OnClickListener onClickListener);

    void hiddenLoading();

    void hiddenNoticeView(View view);

    void hiddenPaymentDialog(View view);

    void hiddenUploadLoading();

    void homeNoticePop(Context context, String str, boolean z, boolean z2, String str2, NormalListener normalListener);

    void hotfixView(Context context, int i);

    void identifyCardView(Activity activity, String str);

    void imageViewerPopupView(Context context, ImageView imageView, int i, List<Object> list);

    void imageViewerPopupView(Context context, ImageView imageView, int i, List<Object> list, ImageSelectCallBack imageSelectCallBack);

    void imageViewerPopupView(Context context, ImageView imageView, int i, List<Object> list, boolean z, ImageSelectCallBack imageSelectCallBack);

    void imageViewerPopupView(Context context, ImageView imageView, Object obj);

    boolean isPaymentViewShow(View view);

    boolean isUpgradeViewShow();

    void lVideoDown(Context context, String str, String str2, String str3, int i, long j, int i2, EncodeVideoListener encodeVideoListener);

    void lVideoShare(Context context, LVideoPage lVideoPage, LVideoAddr lVideoAddr, int i, String str, String str2, OnLVideoShareCallBack onLVideoShareCallBack);

    void largeImageViewerPopupView(Context context, ImageView imageView, int i, List<Object> list, boolean z, ImageSelectCallBack imageSelectCallBack);

    void minorWarningView(Context context, View.OnClickListener onClickListener);

    void noAccessView(Context context);

    void noticeView(Activity activity, NoticeInfo noticeInfo, View.OnClickListener onClickListener);

    View paymentLVideoView(Context context, String str, Double d, PaymentListener paymentListener);

    View paymentLongVideoView(Context context, String str, Double d, PaymentListener paymentListener);

    View paymentLongVideoView(Context context, String str, Double d, PaymentListener paymentListener, boolean z);

    void paymentView(Context context, List<Payp> list, int i, List<PaymentTypep.PayChannelsBean> list2, int i2, String str, String str2, int i3, int i4, PaymentListListener paymentListListener);

    void recordListView(Context context);

    void recyclingView(Context context, int i, long j, QuotaConversionWalletp quotaConversionWalletp);

    void resetIdentifyCardView(Context context, int i, View.OnClickListener onClickListener, View.OnClickListener onClickListener2);

    void resolutionView(Context context, OnSelectResolution onSelectResolution);

    void rewardAppendMoneyView(Context context, int i, RewardListener rewardListener);

    void rewardView(Context context, int i, int i2, RewardListener rewardListener);

    void setForceUpdate(Context context, boolean z);

    void setProgress(int i);

    void setUpdateStatus(int i);

    void setUploadProgress(long j, int i);

    void sharePostView(Context context, int i, int i2, String str);

    void showLoading(Context context);

    void showLoading(Context context, String str);

    void showNewbieGuide(Activity activity, String str, View view, int i, int i2, View.OnClickListener onClickListener);

    void showNewbieGuideCircle(Activity activity, String str, View view, int i, int i2);

    void showNewbieGuideCircle(Activity activity, String str, View view, NestedScrollView nestedScrollView, int i, int i2, View.OnClickListener onClickListener);

    void showNewbieGuideCircle(Fragment fragment, String str, View view, int i);

    void showNoticePop(Context context, String str, NormalListener normalListener, CloseListener closeListener);

    void showUpdateResource(UpgradeListener upgradeListener);

    void showUpgradeView(ApkUpgrade apkUpgrade, boolean z, OnUpgradeListener onUpgradeListener);

    void svipLineDialog(Context context);

    void tagInputView(Context context, TagInputListener tagInputListener);

    void timeSelectView(Context context, List<TimeSelect> list, TimeSelectListener timeSelectListener);

    void topSetView(Context context, View view, TopSetListener topSetListener);

    void transcationTypeView(Context context, List<TransactionTypep> list, TransactionTypeListener transactionTypeListener);

    void upgradeView(Context context, boolean z, String str, String str2, String str3, String str4, OnUpdateListener onUpdateListener);

    void upgradeView(Context context, boolean z, String str, String str2, String str3, String str4, String str5, Boolean bool, OnUpdateListener onUpdateListener);

    void uploadProgressBar(Context context, View.OnClickListener onClickListener);

    void verificationView(Context context, NormalListener normalListener);

    void vipLineDialog(Context context);

    void walletPrivateView(Context context, View.OnClickListener onClickListener);

    void withdrawCheck(Context context, String str);
}
