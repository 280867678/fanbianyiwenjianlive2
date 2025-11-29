package com.slzhibo.library.ui.view.custom;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.widget.NestedScrollView;
import androidx.core.widget.NestedScrollView.OnScrollChangeListener;
import com.alipay.sdk.sys.a;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.SPUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.model.SocketMessageEvent.ResultData;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.ui.interfaces.OnLiveFloatingWindowCallback;
import com.slzhibo.library.ui.view.custom.TaskBoxView.OnRefreshTaskListener;
import com.slzhibo.library.ui.view.task.TaskBoxUtils;
import com.slzhibo.library.ui.view.widget.BannerWebView;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.ui.view.widget.bgabanner.BGAViewPager;
import com.slzhibo.library.ui.view.widget.bgabanner.TopBannerUtils;
import com.slzhibo.library.ui.view.widget.bgabanner.TopBannerUtils.InteractWindowListener;
import com.slzhibo.library.utils.AnimUtils;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.LogConstants;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class LiveAdBannerBottomView extends LinearLayout {
    private final int CONTENT_TYPE_BANNER = 1;
    private final int CONTENT_TYPE_PRODUCT = 3;
    private final int CONTENT_TYPE_VIDEO_LINK = 2;
    private BGABanner bannerView;
    private ObjectAnimator bluetoothAnimator;
    private int contentType = 1;
    private View hjProductView;
    private ImageView ivBannerArrow;
    private ImageView ivBannerClose;
    private ImageView ivBannerTopClose;
    private ImageView ivBluetoothClose;
    private ImageView ivHJProductClose;
    private ImageView ivUpDownArrowView;
    private Context mContext;
    private TaskBoxView mTaskBoxView;
    private NestedScrollView nestedScrollView;
    private OnLiveFloatingWindowCallback onAdBannerClickListener;
    private HJProductWindowView productDetailWindowView;
    private HJProductEntity productEntity = null;
    private LinearLayout rlBannerBottomBg;
    private RelativeLayout rlBannerTopBg;
    private View rlBluetoothView;
    private RelativeLayout rlBottomWindowBg;
    private int scrollChangeStatus = 33;
    private List<QMInteractTaskEntity> taskEntityList = new ArrayList();
    private TopBannerUtils topBannerUtils;
    private View upDownArrowView;
    private BGAViewPager vpTop;
    private YYLinkSmallWindow yyLinkSmallWindow;
    private YYLinkApplyEntity yyLinkUserEntity = null;

    public LiveAdBannerBottomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        initView();
        initListener();
    }

    private void initView() {
        setOrientation(1);
        LinearLayout.inflate(this.mContext, R.layout.fq_layout_live_banner_bottom_view, this);
        this.bannerView = (BGABanner) findViewById(R.id.banner_bottom);
        this.ivBannerClose = (ImageView) findViewById(R.id.iv_banner_close);
        this.ivHJProductClose = (ImageView) findViewById(R.id.iv_product_close);
        this.rlBannerBottomBg = (LinearLayout) findViewById(R.id.rl_banner_bottom_bg);
        this.mTaskBoxView = (TaskBoxView) findViewById(R.id.task_view);
        this.rlBannerTopBg = (RelativeLayout) findViewById(R.id.rl_banner_top_bg);
        this.ivBannerTopClose = (ImageView) findViewById(R.id.iv_banner_top_close);
        this.vpTop = (BGAViewPager) findViewById(R.id.vp_top);
        this.yyLinkSmallWindow = (YYLinkSmallWindow) findViewById(R.id.yy_link_small_window);
        this.productDetailWindowView = (HJProductWindowView) findViewById(R.id.hj_product_window);
        this.hjProductView = findViewById(R.id.rl_product_bg);
        this.nestedScrollView = (NestedScrollView) findViewById(R.id.sv_scroll_view);
        this.upDownArrowView = findViewById(R.id.rl_arrow_bg);
        this.ivUpDownArrowView = (ImageView) findViewById(R.id.iv_sv_arrow);
        this.ivBannerArrow = (ImageView) findViewById(R.id.iv_banner_arrow);
        this.rlBottomWindowBg = (RelativeLayout) findViewById(R.id.rl_bottom_window_bg);
        this.ivBluetoothClose = (ImageView) findViewById(R.id.iv_bluetooth_close);
        this.rlBluetoothView = findViewById(R.id.rl_bluetooth_bg);
        this.topBannerUtils = new TopBannerUtils(this.vpTop, this.mContext);
        initContentView(1);
    }

    private void initListener() {
        this.ivBannerClose.setOnClickListener(new -$$Lambda$LiveAdBannerBottomView$EebBWJvxAxxEMvSzt7a0pq02aHc(this));
        this.ivBannerTopClose.setOnClickListener(new -$$Lambda$LiveAdBannerBottomView$tytm4MnjDRVg1HsI5IELXcgi3nY(this));
        this.yyLinkSmallWindow.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LiveAdBannerBottomView.this.onAdBannerClickListener != null) {
                    LiveAdBannerBottomView.this.onAdBannerClickListener.onYYLinkWindowClickListener(LiveAdBannerBottomView.this.yyLinkUserEntity);
                }
            }
        });
        this.productDetailWindowView.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LiveAdBannerBottomView.this.onAdBannerClickListener != null) {
                    LiveAdBannerBottomView.this.onAdBannerClickListener.onHJProductWindowClickListener(true, LiveAdBannerBottomView.this.productEntity);
                }
            }
        });
        this.productDetailWindowView.setProductWindowCloseListener(new OnClickListener() {
            public void onClick(View view) {
                LiveAdBannerBottomView.this.productDetailWindowView.setVisibility(8);
            }
        });
        this.ivHJProductClose.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                LiveAdBannerBottomView.this.hjProductView.setVisibility(8);
                LiveAdBannerBottomView.this.updateArrowViewStatus();
            }
        });
        this.hjProductView.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LiveAdBannerBottomView.this.onAdBannerClickListener != null) {
                    LiveAdBannerBottomView.this.onAdBannerClickListener.onHJProductWindowClickListener(false, LiveAdBannerBottomView.this.productEntity);
                }
            }
        });
        this.nestedScrollView.setOnScrollChangeListener(new OnScrollChangeListener() {
            public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                if (i2 == 0) {
                    LiveAdBannerBottomView.this.ivUpDownArrowView.setImageResource(R.drawable.fq_icon_arrow_up_white);
                    LiveAdBannerBottomView.this.scrollChangeStatus = 33;
                } else if (i2 == nestedScrollView.getChildAt(0).getMeasuredHeight() - nestedScrollView.getMeasuredHeight()) {
                    LiveAdBannerBottomView.this.ivUpDownArrowView.setImageResource(R.drawable.fq_icon_arrow_down_white);
                    LiveAdBannerBottomView.this.scrollChangeStatus = 130;
                } else {
                    LiveAdBannerBottomView.this.ivUpDownArrowView.setImageResource(R.drawable.fq_icon_arrow_up_white);
                    LiveAdBannerBottomView.this.scrollChangeStatus = 33;
                }
            }
        });
        this.upDownArrowView.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LiveAdBannerBottomView.this.scrollChangeStatus == 33) {
                    LiveAdBannerBottomView.this.nestedScrollView.fullScroll(130);
                } else {
                    LiveAdBannerBottomView.this.nestedScrollView.fullScroll(33);
                }
            }
        });
        this.ivBluetoothClose.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                LiveAdBannerBottomView.this.rlBluetoothView.setVisibility(8);
                LiveAdBannerBottomView.this.updateArrowViewStatus();
            }
        });
        this.rlBluetoothView.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LiveAdBannerBottomView.this.onAdBannerClickListener != null) {
                    LiveAdBannerBottomView.this.onAdBannerClickListener.onLYBluetoothWindowClickListener();
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$LiveAdBannerBottomView(View view) {
        this.rlBannerBottomBg.setVisibility(8);
    }

    public /* synthetic */ void lambda$initListener$1$LiveAdBannerBottomView(View view) {
        SPUtils.getInstance().put(ConstantUtils.IS_CLOSE_QM_WINDOW, true);
        closeBannerTop();
    }

    public void showYYSmallWindow(YYLinkApplyEntity yYLinkApplyEntity, String str) {
        this.yyLinkUserEntity = yYLinkApplyEntity;
        showYYSmallWindow(yYLinkApplyEntity.userAvatar, yYLinkApplyEntity.userName, yYLinkApplyEntity.isMuteStatus(), str);
    }

    public void showYYSmallWindow(String str, String str2, boolean z, String str3) {
        initContentView(2);
        this.yyLinkSmallWindow.show(str, str2, str3);
        muteMic(z);
    }

    public void dismissYYSmallWindow() {
        this.yyLinkUserEntity = null;
        stopYYVoiceAnim();
        this.yyLinkSmallWindow.setVisibility(8);
        this.rlBannerBottomBg.setVisibility(0);
    }

    public void muteMic(boolean z) {
        this.yyLinkSmallWindow.muteMic(z);
        if (z) {
            stopYYVoiceAnim();
        }
    }

    public void showYYVoiceAnim() {
        this.yyLinkSmallWindow.startMicAnim();
    }

    public void stopYYVoiceAnim() {
        this.yyLinkSmallWindow.stopMicAnim();
    }

    public void updateYYLinkMuteStatus(String str) {
        YYLinkApplyEntity yYLinkApplyEntity = this.yyLinkUserEntity;
        if (yYLinkApplyEntity != null) {
            yYLinkApplyEntity.isQuiet = str;
            muteMic(TextUtils.equals(str, "1"));
        }
    }

    private void closeBannerTop() {
        this.rlBannerTopBg.setVisibility(8);
        this.ivBannerTopClose.setVisibility(8);
        this.topBannerUtils.onReleaseData();
        this.taskEntityList.clear();
        updateArrowViewStatus();
    }

    public void addHdLotteryWindowView(boolean z, String str, long j) {
        if (!SPUtils.getInstance().getBoolean(ConstantUtils.IS_CLOSE_QM_WINDOW)) {
            showTopBannerView(z);
            this.topBannerUtils.addHdLotteryWindowView(z, str, j);
        }
    }

    public void onDeleteHdLotteryWindowView() {
        this.topBannerUtils.onDeleteHdLotteryWindowView();
        if (this.topBannerUtils.isEmpty()) {
            closeBannerTop();
        }
    }

    private void showTopBannerView(boolean z) {
        int i = 0;
        this.rlBannerTopBg.setVisibility(0);
        ImageView imageView = this.ivBannerTopClose;
        if (z) {
            i = 4;
        }
        imageView.setVisibility(i);
        updateArrowViewStatus();
    }

    public void setOnInteractWindowClickListener(InteractWindowListener interactWindowListener) {
        this.topBannerUtils.setListener(interactWindowListener);
    }

    public void initAdBannerImages(String str, String str2, List<BannerEntity> list) {
        if (this.bannerView != null) {
            List imgBannerItem = AppUtils.getImgBannerItem(list);
            if (imgBannerItem != null) {
                if (!imgBannerItem.isEmpty()) {
                    int i = 4;
                    boolean z = false;
                    this.ivBannerArrow.setVisibility(imgBannerItem.size() > 1 ? 0 : 4);
                    ImageView imageView = this.ivBannerClose;
                    if (isAllowClose(list) != null) {
                        i = 0;
                    }
                    imageView.setVisibility(i);
                    this.bannerView.setAdapter(new -$$Lambda$LiveAdBannerBottomView$GWTqr8-U4FXlaV26LT4_bLyns-o(this, str, str2));
                    str = this.bannerView;
                    if (imgBannerItem.size() > 1) {
                        z = true;
                    }
                    str.setAutoPlayAble(z);
                    this.bannerView.setDataWithWebView(getBannerView(imgBannerItem), imgBannerItem);
                    this.bannerView.setDelegate(new -$$Lambda$LiveAdBannerBottomView$it64DhXhgnycPP1JIFZErXdEnyc());
                    return;
                }
            }
            this.rlBannerBottomBg.setVisibility(8);
        }
    }

    public /* synthetic */ void lambda$initAdBannerImages$2$LiveAdBannerBottomView(String str, String str2, BGABanner bGABanner, View view, BannerEntity bannerEntity, int i) {
        if ((view instanceof ImageView) != null) {
            loadImg(bannerEntity.img, (ImageView) view);
        }
        if ((view instanceof BannerWebView) != null) {
            BannerWebView bannerWebView = (BannerWebView) view;
            if (bannerWebView.isLoadBoolean() == null) {
                bannerWebView.loadUrl(getWebH5Url(bannerEntity.img, str, str2));
            }
        }
    }

    public /* synthetic */ void lambda$initAdBannerImages$3$LiveAdBannerBottomView(BGABanner bGABanner, View view, BannerEntity bannerEntity, int i) {
        onAdBannerClick(bannerEntity);
    }

    private List<View> getBannerView(List<BannerEntity> list) {
        List<View> arrayList = new ArrayList();
        for (BannerEntity isWebH5View : list) {
            if (isWebH5View.isWebH5View()) {
                arrayList.add(new BannerWebView(getContext()));
            } else {
                ImageView imageView = new ImageView(getContext());
                imageView.setScaleType(ScaleType.CENTER_CROP);
                arrayList.add(imageView);
            }
        }
        return arrayList;
    }

    private void onAdBannerClick(BannerEntity bannerEntity) {
        AppUtils.onAdvChannelHitsListener(this.mContext, bannerEntity.id, "2");
        OnLiveFloatingWindowCallback onLiveFloatingWindowCallback = this.onAdBannerClickListener;
        if (onLiveFloatingWindowCallback != null) {
            onLiveFloatingWindowCallback.onAdBannerClickListener(bannerEntity);
        }
    }

    private void loadImg(String str, ImageView imageView) {
        GlideUtils.loadImageForAllFormat(this.mContext, imageView, str, R.drawable.fq_shape_default_banner_cover_bg);
    }

    public void setOnAdBannerClickListener(OnLiveFloatingWindowCallback onLiveFloatingWindowCallback) {
        this.onAdBannerClickListener = onLiveFloatingWindowCallback;
    }

    private String getWebH5Url(String str, String str2, String str3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append("?");
        stringBuilder.append(LogConstants.APP_ID);
        str = "=";
        stringBuilder.append(str);
        stringBuilder.append(str2);
        stringBuilder.append(a.b);
        stringBuilder.append(LogConstants.OPEN_ID);
        stringBuilder.append(str);
        stringBuilder.append(str3);
        return stringBuilder.toString();
    }

    private boolean isAllowClose(List<BannerEntity> list) {
        boolean z = true;
        for (BannerEntity isAllowClose : list) {
            if (isAllowClose.isAllowClose()) {
                z = false;
            }
        }
        return z;
    }

    public void setTaskBoxVisibility(int i) {
        RelativeLayout relativeLayout = this.mTaskBoxView;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(i);
            updateArrowViewStatus();
        }
    }

    public void changeRedCountForTaskBox(boolean z) {
        TaskBoxView taskBoxView = this.mTaskBoxView;
        if (taskBoxView != null) {
            taskBoxView.changeRedCount(z);
        }
    }

    public void checkToCountdownForTaskBox() {
        TaskBoxView taskBoxView = this.mTaskBoxView;
        if (taskBoxView != null) {
            taskBoxView.checkToCountdown();
        }
    }

    public void refreshTaskButtonForTaskBox() {
        TaskBoxView taskBoxView = this.mTaskBoxView;
        if (taskBoxView != null) {
            taskBoxView.refreshTaskButton();
        }
    }

    public void releaseForTaskBox() {
        TaskBoxView taskBoxView = this.mTaskBoxView;
        if (taskBoxView != null) {
            taskBoxView.release();
        }
        TaskBoxUtils.getInstance().clear();
    }

    public void setOnRefreshTaskListener(OnRefreshTaskListener onRefreshTaskListener) {
        TaskBoxView taskBoxView = this.mTaskBoxView;
        if (taskBoxView != null) {
            taskBoxView.setOnRefreshTaskListener(onRefreshTaskListener);
        }
    }

    public void onDestroyWebView() {
        BGABanner bGABanner = this.bannerView;
        if (bGABanner != null) {
            bGABanner.onDestroyWebView();
        }
    }

    public void onReleaseAllView() {
        dismissYYSmallWindow();
        setTaskBoxVisibility(8);
        releaseForTaskBox();
        onReleaseTopBanner();
        this.hjProductView.setVisibility(8);
        this.productDetailWindowView.setVisibility(8);
        this.rlBluetoothView.setVisibility(8);
        ObjectAnimator objectAnimator = this.bluetoothAnimator;
        if (objectAnimator != null) {
            AnimUtils.stopAnim(objectAnimator, this.rlBluetoothView);
            this.bluetoothAnimator = null;
        }
    }

    public void onReleaseTopBanner() {
        closeBannerTop();
    }

    public void onReleaseHdLotteryWindowView() {
        this.topBannerUtils.onReleaseLotteryWindowView();
    }

    public void onLotteryEnd() {
        this.topBannerUtils.onLotteryEnd();
    }

    public boolean hasQMTaskView() {
        return this.topBannerUtils.hasQMTaskView();
    }

    public void showRedPoint() {
        this.topBannerUtils.showRedPoint();
    }

    public void hideRedPoint() {
        this.topBannerUtils.hideRedPoint();
    }

    public QMInteractTaskEntity getCurTaskEntity() {
        return this.topBannerUtils.getCurTaskEntity();
    }

    public void initIntimateTaskList(boolean z, List<QMInteractTaskEntity> list) {
        this.taskEntityList.clear();
        this.taskEntityList.addAll(list);
        dealIntimateTaskShow(z, true, (QMInteractTaskEntity) this.taskEntityList.get(0));
        if (this.taskEntityList.size() > true) {
            for (QMInteractTaskEntity qMInteractTaskEntity : this.taskEntityList) {
                if (TextUtils.equals(qMInteractTaskEntity.putUserId, UserInfoManager.getInstance().getUserId()) == null) {
                    showRedPoint();
                    return;
                }
            }
        }
    }

    public void dealIntimateTaskShowFromSocket(boolean z, ResultData resultData) {
        QMInteractTaskEntity formatQMInteractTaskEntity = formatQMInteractTaskEntity(resultData);
        if (resultData.isDisPlayWindow() != null) {
            if (isAddTask(formatQMInteractTaskEntity) != null) {
                this.taskEntityList.add(formatQMInteractTaskEntity);
            }
            if (hasQMTaskView() == null) {
                dealIntimateTaskShow(z, true, (QMInteractTaskEntity) this.taskEntityList.get(0));
                return;
            }
            return;
        }
        removeTaskList(formatQMInteractTaskEntity.taskId);
        dealIntimateTaskShow(z, false, formatQMInteractTaskEntity);
    }

    public void dealIntimateTaskShow(boolean z, boolean z2, QMInteractTaskEntity qMInteractTaskEntity) {
        if (z2) {
            addQMNoticeWindow(z, qMInteractTaskEntity);
            return;
        }
        z2 = getCurTaskEntity();
        if (!z2 || !TextUtils.equals(qMInteractTaskEntity.taskId, z2.taskId)) {
            return;
        }
        if (this.taskEntityList.isEmpty()) {
            onDeleteQMNoticeWindow();
        } else {
            addQMNoticeWindow(z, (QMInteractTaskEntity) this.taskEntityList.get(null));
        }
    }

    public void dealIntimateTaskChargeFormSocket(ResultData resultData) {
        ResultData<QMInteractTaskEntity> resultData2 = resultData.intimateTaskChargeList;
        synchronized (LiveAdBannerBottomView.class) {
            for (QMInteractTaskEntity qMInteractTaskEntity : this.taskEntityList) {
                for (QMInteractTaskEntity qMInteractTaskEntity2 : resultData2) {
                    if (TextUtils.equals(qMInteractTaskEntity.taskId, qMInteractTaskEntity2.taskId)) {
                        qMInteractTaskEntity.giftMarkId = qMInteractTaskEntity2.giftMarkId;
                        qMInteractTaskEntity.giftNum = qMInteractTaskEntity2.giftNum;
                        qMInteractTaskEntity.chargeGiftNum = qMInteractTaskEntity2.chargeGiftNum;
                    }
                }
            }
        }
        QMInteractTaskEntity curTaskEntity = getCurTaskEntity();
        if (curTaskEntity != null) {
            for (QMInteractTaskEntity qMInteractTaskEntity3 : resultData2) {
                if (TextUtils.equals(qMInteractTaskEntity3.taskId, curTaskEntity.taskId)) {
                    setChargeProgress(NumberUtils.string2int(qMInteractTaskEntity3.chargeGiftNum));
                }
            }
        }
    }

    public void dealIntimateTaskChargeCompleteFromSocket(ResultData resultData) {
        synchronized (LiveAdBannerBottomView.class) {
            for (QMInteractTaskEntity qMInteractTaskEntity : this.taskEntityList) {
                if (TextUtils.equals(resultData.taskId, qMInteractTaskEntity.taskId)) {
                    qMInteractTaskEntity.chargeGiftNum = qMInteractTaskEntity.giftNum;
                }
            }
        }
        QMInteractTaskEntity curTaskEntity = getCurTaskEntity();
        if (curTaskEntity != null && TextUtils.equals(resultData.taskId, curTaskEntity.taskId) != null) {
            setChargeProgress(NumberUtils.string2int(curTaskEntity.giftNum));
        }
    }

    public int getTaskListSize() {
        return this.taskEntityList.size();
    }

    public boolean isShowCloseLiveTips() {
        for (QMInteractTaskEntity qMInteractTaskEntity : this.taskEntityList) {
            if (TextUtils.equals(qMInteractTaskEntity.taskType, "2")) {
                return true;
            }
        }
        return false;
    }

    public boolean isOneselfInitiateTask() {
        List list = this.taskEntityList;
        if (list == null) {
            return false;
        }
        if (list.isEmpty()) {
            return false;
        }
        for (QMInteractTaskEntity qMInteractTaskEntity : this.taskEntityList) {
            if (TextUtils.equals(qMInteractTaskEntity.putUserId, UserInfoManager.getInstance().getUserId())) {
                return true;
            }
        }
        return false;
    }

    public boolean isShowQMInviteChatMsg(ResultData resultData) {
        if (TextUtils.isEmpty(resultData.taskId)) {
            return false;
        }
        List list = this.taskEntityList;
        if (list != null) {
            if (!list.isEmpty()) {
                boolean z = true;
                for (QMInteractTaskEntity qMInteractTaskEntity : this.taskEntityList) {
                    if (TextUtils.equals(resultData.taskId, qMInteractTaskEntity.taskId)) {
                        z = false;
                        break;
                    }
                }
                return z;
            }
        }
        return resultData.isShowQMInviteChatMsg();
    }

    private void removeTaskList(String str) {
        synchronized (LiveAdBannerBottomView.class) {
            for (QMInteractTaskEntity qMInteractTaskEntity : this.taskEntityList) {
                if (TextUtils.equals(str, qMInteractTaskEntity.taskId)) {
                    this.taskEntityList.remove(qMInteractTaskEntity);
                    break;
                }
            }
        }
    }

    private void onDeleteQMNoticeWindow() {
        this.topBannerUtils.onReleaseQMNoticeWindow();
        if (this.topBannerUtils.isEmpty()) {
            closeBannerTop();
        }
    }

    private void addQMNoticeWindow(boolean z, QMInteractTaskEntity qMInteractTaskEntity) {
        if (!SPUtils.getInstance().getBoolean(ConstantUtils.IS_CLOSE_QM_WINDOW)) {
            showTopBannerView(z);
            this.topBannerUtils.addQMNoticeWindow(qMInteractTaskEntity);
        }
    }

    private void setChargeProgress(int i) {
        this.topBannerUtils.setProgressValue(i);
    }

    private boolean isAddTask(QMInteractTaskEntity qMInteractTaskEntity) {
        for (QMInteractTaskEntity qMInteractTaskEntity2 : this.taskEntityList) {
            if (TextUtils.equals(qMInteractTaskEntity.taskId, qMInteractTaskEntity2.taskId)) {
                return null;
            }
        }
        return true;
    }

    private QMInteractTaskEntity formatQMInteractTaskEntity(ResultData resultData) {
        QMInteractTaskEntity qMInteractTaskEntity = new QMInteractTaskEntity();
        String str = resultData.taskId;
        qMInteractTaskEntity.id = str;
        qMInteractTaskEntity.taskId = str;
        qMInteractTaskEntity.taskType = resultData.taskType;
        qMInteractTaskEntity.taskName = resultData.taskName;
        qMInteractTaskEntity.putName = resultData.putName;
        qMInteractTaskEntity.giftMarkId = resultData.giftMarkId;
        qMInteractTaskEntity.giftNum = resultData.giftNum;
        qMInteractTaskEntity.chargeGiftNum = resultData.chargeGiftNum;
        qMInteractTaskEntity.giftUrl = resultData.giftUrl;
        qMInteractTaskEntity.putUserId = resultData.putUserId;
        qMInteractTaskEntity.createTime = resultData.createTime;
        return qMInteractTaskEntity;
    }

    private boolean isWindowViewVisible(View view) {
        return view.getVisibility() == null ? true : null;
    }

    private void initContentView(int i) {
        this.contentType = i;
        if (i == 1) {
            this.rlBannerBottomBg.setVisibility(0);
            this.yyLinkSmallWindow.setVisibility(8);
        } else if (i == 2) {
            this.rlBannerBottomBg.setVisibility(8);
            this.yyLinkSmallWindow.setVisibility(0);
            this.rlBottomWindowBg.bringChildToFront(this.yyLinkSmallWindow);
        } else if (i == 3) {
            this.productDetailWindowView.setVisibility(0);
            this.rlBottomWindowBg.bringChildToFront(this.productDetailWindowView);
        }
    }

    private void updateArrowViewStatus() {
        List<Boolean> arrayList = new ArrayList();
        arrayList.add(Boolean.valueOf(isWindowViewVisible(this.hjProductView)));
        arrayList.add(Boolean.valueOf(isWindowViewVisible(this.rlBannerTopBg)));
        arrayList.add(Boolean.valueOf(isWindowViewVisible(this.mTaskBoxView)));
        arrayList.add(Boolean.valueOf(isWindowViewVisible(this.rlBluetoothView)));
        int i = 0;
        AtomicInteger atomicInteger = new AtomicInteger(0);
        for (Boolean booleanValue : arrayList) {
            if (booleanValue.booleanValue()) {
                atomicInteger.incrementAndGet();
            }
        }
        final boolean z = atomicInteger.get() >= 3;
        View view = this.upDownArrowView;
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        this.nestedScrollView.post(new Runnable() {
            public void run() {
                LayoutParams layoutParams = LiveAdBannerBottomView.this.nestedScrollView.getLayoutParams();
                if (z) {
                    layoutParams.height = ConvertUtils.dp2px(130.0f);
                } else {
                    layoutParams.height = ConvertUtils.dp2px(115.0f);
                }
                LiveAdBannerBottomView.this.nestedScrollView.setLayoutParams(layoutParams);
            }
        });
    }

    public void showHJProductWindow(boolean z, HJProductEntity hJProductEntity) {
        if (hJProductEntity != null) {
            showHJProductShelfWindow(z, TextUtils.isEmpty(hJProductEntity.shelfId) ^ 1);
            showHJProductDetailWindow(hJProductEntity);
        }
    }

    public void showHJProductShelfWindow(boolean z, boolean z2) {
        int i = 8;
        if (z2) {
            z2 = this.ivHJProductClose;
            if (!z) {
                i = 0;
            }
            z2.setVisibility(i);
            this.hjProductView.setVisibility(0);
        } else {
            this.ivHJProductClose.setVisibility(8);
            this.hjProductView.setVisibility(8);
        }
        updateArrowViewStatus();
    }

    public void showHJProductDetailWindow(HJProductEntity hJProductEntity) {
        if (hJProductEntity == null) {
            this.productDetailWindowView.setVisibility(8);
            return;
        }
        this.productEntity = hJProductEntity;
        if (hJProductEntity.isHotFlag()) {
            initContentView(3);
            this.productDetailWindowView.initProductDetailData(hJProductEntity);
        }
    }

    public void showLYBluetoothView(boolean z) {
        showLYBluetoothView(z, true);
    }

    public void showLYBluetoothView(boolean z, boolean z2) {
        if (z) {
            if (z2) {
                this.bluetoothAnimator = AnimUtils.startShakeByPropertyAnim(this.rlBluetoothView, true, 1200);
            }
            this.rlBluetoothView.setVisibility(false);
            z = this.bluetoothAnimator;
            if (z) {
                z.start();
            }
        } else {
            if (z2) {
                AnimUtils.stopAnim(this.bluetoothAnimator, this.rlBluetoothView);
            }
            this.rlBluetoothView.setVisibility(true);
        }
        updateArrowViewStatus();
    }
}
