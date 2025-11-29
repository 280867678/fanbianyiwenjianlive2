package com.seven.movie.lvideo.mvp.p093ui.activity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CheckedTextView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig;
import com.seven.movie.lvideo.C4721R;
import com.seven.movie.lvideo.mvp.contract.UploadLVideoContract;
import com.seven.movie.lvideo.mvp.model.data.TagDataManager;
import com.seven.movie.lvideo.mvp.model.data.VideoPicManager;
import com.seven.movie.lvideo.mvp.model.entity.TagBean;
import com.seven.movie.lvideo.mvp.p093ui.widget.UpLoadVideoView;
import com.seven.movie.lvideo.mvp.p093ui.widget.UploadTimeView;
import com.seven.movie.lvideo.mvp.p093ui.widget.VideoTagDialogView;
import com.seven.movie.lvideo.mvp.p093ui.widget.VideoTagView;
import com.seven.movie.lvideo.mvp.presenter.UploadLVideoPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerUploadLVideoComponent;
import com.seven.movie.lvideo.p092di.module.UploadLVideoModule;
import com.slzhibo.library.analytics.AopConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.LVideo.LVIDEO_UPLOAD_ACTIVITY)
@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\bH\u0016J\b\u0010\u001c\u001a\u00020\u0006H\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0006H\u0016J\b\u0010 \u001a\u00020\u0006H\u0014J\b\u0010!\u001a\u00020\u0006H\u0016J\b\u0010\"\u001a\u00020\u0006H\u0016J\b\u0010#\u001a\u00020$H\u0016J\u0018\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u00190&j\b\u0012\u0004\u0012\u00020\u0019`'H\u0016J\b\u0010(\u001a\u00020\u001bH\u0016J\b\u0010)\u001a\u00020\u001bH\u0002J\b\u0010*\u001a\u00020\u001bH\u0002J\b\u0010+\u001a\u00020\u001bH\u0002J\b\u0010,\u001a\u00020\u001bH\u0014J\u0006\u0010-\u001a\u00020\u001bJ\b\u0010.\u001a\u00020\u001bH\u0014J\u0010\u0010/\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\bH\u0016J\b\u00100\u001a\u00020\u001bH\u0016J\"\u00101\u001a\u00020\u001b2\u0006\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u00062\b\u00104\u001a\u0004\u0018\u000105H\u0014J\b\u00106\u001a\u00020\u001bH\u0014J\b\u00107\u001a\u00020\u001bH\u0002J\u0010\u00108\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\bH\u0002J\u0012\u0010:\u001a\u00020\u001b2\b\u0010;\u001a\u0004\u0018\u00010$H\u0016J\b\u0010<\u001a\u00020\u001bH\u0002J\u001e\u0010=\u001a\u00020\u001b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010>\u001a\u00020\u0006H\u0016J \u0010?\u001a\u00020\u001b2\u0006\u0010@\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0016J\u0010\u0010A\u001a\u00020\u001b2\u0006\u0010B\u001a\u00020$H\u0016J\u0010\u0010C\u001a\u00020\u001b2\u0006\u0010B\u001a\u00020$H\u0016J\u0010\u0010D\u001a\u00020\u001b2\u0006\u0010B\u001a\u00020$H\u0016J\u0010\u0010E\u001a\u00020\u001b2\u0006\u0010F\u001a\u00020\bH\u0016J\b\u0010G\u001a\u00020\u001bH\u0002J\u0018\u0010H\u001a\u00020\u001b2\u0006\u0010I\u001a\u00020J2\u0006\u0010>\u001a\u00020\u0006H\u0016J\u0010\u0010K\u001a\u00020\u001b2\u0006\u0010L\u001a\u00020MH\u0016J\u0010\u0010N\u001a\u00020\u001b2\u0006\u0010O\u001a\u00020$H\u0016J\b\u0010P\u001a\u00020\u001bH\u0016J\u0010\u0010Q\u001a\u00020\u001b2\u0006\u0010R\u001a\u00020\bH\u0016J\u0010\u0010S\u001a\u00020\u001b2\u0006\u0010R\u001a\u00020\bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006T"}, m231d2 = {"Lcom/seven/movie/lvideo/mvp/ui/activity/UploadLVideoActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/lvideo/mvp/presenter/UploadLVideoPresenter;", "Lcom/seven/movie/lvideo/mvp/contract/UploadLVideoContract$View;", "()V", "agree", "", "hasAgreeDownload", "", "hasAgreeTips", "hasTag", "hasTitle", "getHasTitle", "()Z", "setHasTitle", "(Z)V", "hasVideo", "isSet", "maxDuration", "minDuration", "minSize", "noAgree", "scrollviewHeight", "tags", "", "Lcom/seven/movie/lvideo/mvp/model/entity/TagBean;", "agreeExplanation", "", "canDownload", "getBitmap", "Landroid/graphics/Bitmap;", "getEndreeTime", "getLayoutId", "getPrice", "getStartFreeTime", "getVideoTitle", "", "getVodTagNames", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "hiddenLoading", "initAgreeDownloadBtn", "initAgreeTips", "initInputTitle", "initTitleBarView", "initView", "initWidget", "isSetPrice", "killMyself", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onRightTitleClick", "scrollView", "setCheckAgree", "check", "setCutVideo", "videoUrl", "setHasAgreeTips", "setHotLabel", "type", "setMovieDuration", AopConstants.TIME_KEY, "setPriceInfo", "priceInfo", "setPriceInfoThree", "setPriceInfoTwo", "setSubmitEnable", "enable", "setSubmitInfo", "setTips", "uploadInfoConfig", "Lcom/seven/movie/commonservice/lvideo/bean/UploadInfoConfig;", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showConfigInfo", "text", "showLoadingView", "showPrice", "show", "showThreeText", "module_little_video_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity */
/* loaded from: classes14.dex */
public final class UploadLVideoActivity extends HLWBaseActivity<UploadLVideoPresenter> implements UploadLVideoContract.View {
    private HashMap _$_findViewCache;
    private boolean hasAgreeDownload;
    private boolean hasAgreeTips;
    private boolean hasTag;
    private boolean hasTitle;
    private boolean hasVideo;
    private boolean isSet;
    private final int noAgree;
    private int scrollviewHeight;
    private List<? extends TagBean> tags;
    private final int agree = 1;
    private final int minSize = 4;
    private int maxDuration = 10;
    private int minDuration = 10;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public static final /* synthetic */ UploadLVideoPresenter access$getMPresenter$p(UploadLVideoActivity uploadLVideoActivity) {
        return (UploadLVideoPresenter) uploadLVideoActivity.mPresenter;
    }

    public final boolean getHasTitle() {
        return this.hasTitle;
    }

    public final void setHasTitle(boolean z) {
        this.hasTitle = z;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerUploadLVideoComponent.builder().appComponent(appComponent).uploadLVideoModule(new UploadLVideoModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4721R.C4728layout.activity_upload_lvideo;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("上传视频", "我的上传");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick() {
        StartActivityUtils.upload();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        NestedScrollView scrollView = (NestedScrollView) _$_findCachedViewById(C4721R.C4726id.scrollView);
        Intrinsics.checkNotNullExpressionValue(scrollView, "scrollView");
        scrollView.setNestedScrollingEnabled(false);
        ((VideoTagDialogView) _$_findCachedViewById(C4721R.C4726id.videoTagView)).setDatas(new ArrayList());
        initView();
        initLoading();
    }

    public final void initView() {
        initAgreeDownloadBtn();
        initInputTitle();
        ((TextView) _$_findCachedViewById(C4721R.C4726id.tvSubmit)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity$initView$1
            /* JADX WARN: Code restructure failed: missing block: B:13:0x0072, code lost:
                if (r4 < r0) goto L14;
             */
            @Override // com.common.use.delayclick.HOnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onMultiClick(@org.jetbrains.annotations.Nullable android.view.View r4) {
                /*
                    r3 = this;
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r4 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    int r4 = r4.getPrice()
                    if (r4 == 0) goto L42
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r0 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    com.seven.movie.lvideo.mvp.presenter.UploadLVideoPresenter r0 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.access$getMPresenter$p(r0)
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    int r0 = r0.getPrice()
                    if (r4 <= r0) goto L42
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r4 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    r0.<init>()
                    java.lang.String r1 = "输入金额不能大于"
                    r0.append(r1)
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r1 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    com.seven.movie.lvideo.mvp.presenter.UploadLVideoPresenter r1 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.access$getMPresenter$p(r1)
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                    int r1 = r1.getPrice()
                    int r1 = r1 / 100
                    r0.append(r1)
                    java.lang.String r1 = "元"
                    r0.append(r1)
                    java.lang.String r0 = r0.toString()
                    r4.showMessage(r0)
                    return
                L42:
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r4 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    int r4 = r4.getPrice()
                    if (r4 == 0) goto La4
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r4 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    int r4 = r4.getEndreeTime()
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r0 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    int r0 = r0.getStartFreeTime()
                    int r4 = r4 - r0
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r0 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    int r0 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.access$getMaxDuration$p(r0)
                    if (r4 > r0) goto L74
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r4 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    int r4 = r4.getEndreeTime()
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r0 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    int r0 = r0.getStartFreeTime()
                    int r4 = r4 - r0
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r0 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    int r0 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.access$getMinDuration$p(r0)
                    if (r4 >= r0) goto La4
                L74:
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r4 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    r0.<init>()
                    java.lang.String r1 = "试看片段在"
                    r0.append(r1)
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r1 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    int r1 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.access$getMinDuration$p(r1)
                    r0.append(r1)
                    r1 = 45
                    r0.append(r1)
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r1 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    int r1 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.access$getMaxDuration$p(r1)
                    r0.append(r1)
                    java.lang.String r1 = "秒之间！"
                    r0.append(r1)
                    java.lang.String r0 = r0.toString()
                    r4.showMessage(r0)
                    return
                La4:
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r4 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    r4.showLoadingView()
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r4 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    r0 = 0
                    r4.setSubmitEnable(r0)
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r4 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    com.seven.movie.lvideo.mvp.presenter.UploadLVideoPresenter r4 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.access$getMPresenter$p(r4)
                    if (r4 == 0) goto Le4
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r0 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    int r1 = com.seven.movie.lvideo.C4721R.C4726id.edtTitle
                    android.view.View r0 = r0._$_findCachedViewById(r1)
                    android.widget.EditText r0 = (android.widget.EditText) r0
                    java.lang.String r1 = "edtTitle"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                    android.text.Editable r0 = r0.getText()
                    java.lang.String r0 = r0.toString()
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r1 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    int r2 = com.seven.movie.lvideo.C4721R.C4726id.uploadView
                    android.view.View r1 = r1._$_findCachedViewById(r2)
                    com.seven.movie.lvideo.mvp.ui.widget.UpLoadVideoView r1 = (com.seven.movie.lvideo.mvp.p093ui.widget.UpLoadVideoView) r1
                    java.lang.String r2 = "uploadView"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
                    java.lang.String r1 = r1.getUrl()
                    r4.validateUpLevelUpload(r0, r1)
                Le4:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity$initView$1.onMultiClick(android.view.View):void");
            }
        });
        initAgreeTips();
        ((UpLoadVideoView) _$_findCachedViewById(C4721R.C4726id.uploadView)).setListener(new UpLoadVideoView.UpLoadVideoListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity$initView$2
            @Override // com.seven.movie.lvideo.mvp.p093ui.widget.UpLoadVideoView.UpLoadVideoListener
            public final void isShowVideo(boolean z) {
                UploadLVideoActivity.this.hasVideo = z;
                UploadLVideoActivity.this.setSubmitInfo();
            }
        });
        ((VideoTagDialogView) _$_findCachedViewById(C4721R.C4726id.videoTagView)).addViewListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity$initView$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ((EditText) UploadLVideoActivity.this._$_findCachedViewById(C4721R.C4726id.edtTitle)).clearFocus();
            }
        });
        ((VideoTagDialogView) _$_findCachedViewById(C4721R.C4726id.videoTagView)).setSelectTagsListener(new VideoTagView.SelectTagsListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity$initView$4
            @Override // com.seven.movie.lvideo.mvp.p093ui.widget.VideoTagView.SelectTagsListener
            public final void selectTagsData(List<TagBean> list) {
                UploadLVideoActivity.this.hasTag = list.size() > 0;
                UploadLVideoActivity.this.setSubmitInfo();
            }
        });
        ((VideoTagDialogView) _$_findCachedViewById(C4721R.C4726id.videoTagView)).setOnMoreListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity$initView$5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                List list;
                list = UploadLVideoActivity.this.tags;
                ((VideoTagDialogView) UploadLVideoActivity.this._$_findCachedViewById(C4721R.C4726id.videoTagView)).addDatas(TagDataManager.getFifteenAfter(list));
            }
        });
        ((NestedScrollView) _$_findCachedViewById(C4721R.C4726id.scrollView)).setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity$initView$6
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(@Nullable NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                UploadLVideoActivity uploadLVideoActivity = UploadLVideoActivity.this;
                Integer valueOf = nestedScrollView != null ? Integer.valueOf(nestedScrollView.getScrollY()) : null;
                Intrinsics.checkNotNull(valueOf);
                uploadLVideoActivity.scrollviewHeight = valueOf.intValue();
            }
        });
        ((UploadTimeView) _$_findCachedViewById(C4721R.C4726id.uploadTime)).setOnStartTimeOnClick(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity$initView$7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UploadLVideoActivity.this.scrollView();
            }
        });
        ((UploadTimeView) _$_findCachedViewById(C4721R.C4726id.uploadTime)).setOnEndTimeOnClick(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity$initView$8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UploadLVideoActivity.this.scrollView();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scrollView() {
        if (this.scrollviewHeight - DeviceUtils.dpToPixel(this, 320.0f) < 0) {
            ((NestedScrollView) _$_findCachedViewById(C4721R.C4726id.scrollView)).smoothScrollTo(0, (int) DeviceUtils.dpToPixel(this, 320.0f));
        }
    }

    private final void initInputTitle() {
        ((EditText) _$_findCachedViewById(C4721R.C4726id.edtTitle)).addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity$initInputTitle$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
                if (r5 >= r1) goto L10;
             */
            @Override // android.text.TextWatcher
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void afterTextChanged(@org.jetbrains.annotations.Nullable android.text.Editable r5) {
                /*
                    r4 = this;
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r0 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    java.lang.String r1 = java.lang.String.valueOf(r5)
                    int r1 = r1.length()
                    r2 = 1
                    r3 = 0
                    if (r1 <= 0) goto L10
                    r1 = 1
                    goto L11
                L10:
                    r1 = 0
                L11:
                    if (r1 == 0) goto L24
                    java.lang.String r5 = java.lang.String.valueOf(r5)
                    int r5 = r5.length()
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r1 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    int r1 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.access$getMinSize$p(r1)
                    if (r5 < r1) goto L24
                    goto L25
                L24:
                    r2 = 0
                L25:
                    r0.setHasTitle(r2)
                    com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity r5 = com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.this
                    com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity.access$setSubmitInfo(r5)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity$initInputTitle$1.afterTextChanged(android.text.Editable):void");
            }
        });
        ((EditText) _$_findCachedViewById(C4721R.C4726id.etPrice)).addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity$initInputTitle$2
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                boolean z;
                z = UploadLVideoActivity.this.isSet;
                if (z || !(!Intrinsics.areEqual(String.valueOf(editable), "0"))) {
                    UploadLVideoPresenter access$getMPresenter$p = UploadLVideoActivity.access$getMPresenter$p(UploadLVideoActivity.this);
                    Integer valueOf = access$getMPresenter$p != null ? Integer.valueOf(access$getMPresenter$p.getPrice()) : null;
                    Intrinsics.checkNotNull(valueOf);
                    int intValue = valueOf.intValue() / 100;
                    String valueOf2 = String.valueOf(editable);
                    if ((valueOf2 == null || valueOf2.length() == 0) || Long.parseLong(String.valueOf(editable)) <= intValue || intValue == 0) {
                        String valueOf3 = String.valueOf(editable);
                        if ((valueOf3 == null || valueOf3.length() == 0) || !(!Intrinsics.areEqual(String.valueOf(editable), "0"))) {
                            ((UploadTimeView) UploadLVideoActivity.this._$_findCachedViewById(C4721R.C4726id.uploadTime)).setEnable(false);
                        } else {
                            ((UploadTimeView) UploadLVideoActivity.this._$_findCachedViewById(C4721R.C4726id.uploadTime)).setEnable(true);
                        }
                    } else {
                        ((EditText) UploadLVideoActivity.this._$_findCachedViewById(C4721R.C4726id.etPrice)).setText(String.valueOf(intValue));
                        EditText etPrice = (EditText) UploadLVideoActivity.this._$_findCachedViewById(C4721R.C4726id.etPrice);
                        Intrinsics.checkNotNullExpressionValue(etPrice, "etPrice");
                        ((EditText) UploadLVideoActivity.this._$_findCachedViewById(C4721R.C4726id.etPrice)).setSelection(etPrice.getText().length());
                        ((UploadTimeView) UploadLVideoActivity.this._$_findCachedViewById(C4721R.C4726id.uploadTime)).setEnable(true);
                    }
                } else {
                    ((EditText) UploadLVideoActivity.this._$_findCachedViewById(C4721R.C4726id.etPrice)).setText("0");
                    ((UploadTimeView) UploadLVideoActivity.this._$_findCachedViewById(C4721R.C4726id.uploadTime)).setEnable(false);
                }
            }
        });
    }

    private final void initAgreeTips() {
        ((RelativeLayout) _$_findCachedViewById(C4721R.C4726id.rlAgree)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity$initAgreeTips$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z;
                UploadLVideoActivity uploadLVideoActivity = UploadLVideoActivity.this;
                z = uploadLVideoActivity.hasAgreeTips;
                uploadLVideoActivity.hasAgreeTips = !z;
                UploadLVideoActivity.this.setHasAgreeTips();
            }
        });
        ((TextView) _$_findCachedViewById(C4721R.C4726id.tvUploadTips)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity$initAgreeTips$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Bundle bundle = new Bundle();
                UploadLVideoPresenter access$getMPresenter$p = UploadLVideoActivity.access$getMPresenter$p(UploadLVideoActivity.this);
                bundle.putInt("type", access$getMPresenter$p != null ? access$getMPresenter$p.getType() : 2);
                StartActivityUtils.uploadExplanation(bundle);
            }
        });
    }

    private final void initAgreeDownloadBtn() {
        ((CheckedTextView) _$_findCachedViewById(C4721R.C4726id.tvAgreeDownload)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity$initAgreeDownloadBtn$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckedTextView tvAgreeDownload = (CheckedTextView) UploadLVideoActivity.this._$_findCachedViewById(C4721R.C4726id.tvAgreeDownload);
                Intrinsics.checkNotNullExpressionValue(tvAgreeDownload, "tvAgreeDownload");
                if (!tvAgreeDownload.isChecked()) {
                    UploadLVideoActivity.this.setCheckAgree(true);
                }
            }
        });
        ((CheckedTextView) _$_findCachedViewById(C4721R.C4726id.tvNoAgreeDownload)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity$initAgreeDownloadBtn$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckedTextView tvNoAgreeDownload = (CheckedTextView) UploadLVideoActivity.this._$_findCachedViewById(C4721R.C4726id.tvNoAgreeDownload);
                Intrinsics.checkNotNullExpressionValue(tvNoAgreeDownload, "tvNoAgreeDownload");
                if (!tvNoAgreeDownload.isChecked()) {
                    UploadLVideoActivity.this.setCheckAgree(false);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCheckAgree(boolean z) {
        this.hasAgreeDownload = true;
        if (z) {
            CheckedTextView tvAgreeDownload = (CheckedTextView) _$_findCachedViewById(C4721R.C4726id.tvAgreeDownload);
            Intrinsics.checkNotNullExpressionValue(tvAgreeDownload, "tvAgreeDownload");
            tvAgreeDownload.setChecked(true);
            CheckedTextView tvNoAgreeDownload = (CheckedTextView) _$_findCachedViewById(C4721R.C4726id.tvNoAgreeDownload);
            Intrinsics.checkNotNullExpressionValue(tvNoAgreeDownload, "tvNoAgreeDownload");
            tvNoAgreeDownload.setChecked(false);
        } else {
            CheckedTextView tvAgreeDownload2 = (CheckedTextView) _$_findCachedViewById(C4721R.C4726id.tvAgreeDownload);
            Intrinsics.checkNotNullExpressionValue(tvAgreeDownload2, "tvAgreeDownload");
            tvAgreeDownload2.setChecked(false);
            CheckedTextView tvNoAgreeDownload2 = (CheckedTextView) _$_findCachedViewById(C4721R.C4726id.tvNoAgreeDownload);
            Intrinsics.checkNotNullExpressionValue(tvNoAgreeDownload2, "tvNoAgreeDownload");
            tvNoAgreeDownload2.setChecked(true);
        }
        setSubmitInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSubmitInfo() {
        boolean z = this.hasTitle && this.hasAgreeDownload && this.hasAgreeTips && this.hasVideo && this.hasTag;
        TextView tvSubmit = (TextView) _$_findCachedViewById(C4721R.C4726id.tvSubmit);
        Intrinsics.checkNotNullExpressionValue(tvSubmit, "tvSubmit");
        tvSubmit.setEnabled(z);
        ((TextView) _$_findCachedViewById(C4721R.C4726id.tvSubmit)).setBackgroundResource(z ? C4721R.C4725drawable.lv_upload_submit_bg : C4721R.C4725drawable.btn_white_enable_nomal);
        ((TextView) _$_findCachedViewById(C4721R.C4726id.tvSubmit)).setTextColor(ContextCompat.getColor(this, z ? C4721R.C4724color.text_button_change : C4721R.C4724color.public_white));
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.View
    public void setSubmitEnable(boolean z) {
        TextView tvSubmit = (TextView) _$_findCachedViewById(C4721R.C4726id.tvSubmit);
        Intrinsics.checkNotNullExpressionValue(tvSubmit, "tvSubmit");
        tvSubmit.setEnabled(z);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1001 && intent != null) {
            int intExtra = intent.getIntExtra("position", 0);
            UpLoadVideoView uploadView = (UpLoadVideoView) _$_findCachedViewById(C4721R.C4726id.uploadView);
            Intrinsics.checkNotNullExpressionValue(uploadView, "uploadView");
            uploadView.setBitmap(VideoPicManager.getInstance().getBitmap(intExtra));
            ((UpLoadVideoView) _$_findCachedViewById(C4721R.C4726id.uploadView)).setPosition(intExtra);
        }
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.View
    @NotNull
    public Bitmap getBitmap() {
        UpLoadVideoView uploadView = (UpLoadVideoView) _$_findCachedViewById(C4721R.C4726id.uploadView);
        Intrinsics.checkNotNullExpressionValue(uploadView, "uploadView");
        Bitmap bitmap = uploadView.getBitmap();
        Intrinsics.checkNotNullExpressionValue(bitmap, "uploadView.bitmap");
        return bitmap;
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.View
    public void showPrice(boolean z) {
        LinearLayout llPrice = (LinearLayout) _$_findCachedViewById(C4721R.C4726id.llPrice);
        Intrinsics.checkNotNullExpressionValue(llPrice, "llPrice");
        llPrice.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.View
    public void setTips(@NotNull UploadInfoConfig uploadInfoConfig, int i) {
        Intrinsics.checkNotNullParameter(uploadInfoConfig, "uploadInfoConfig");
        ((UpLoadVideoView) _$_findCachedViewById(C4721R.C4726id.uploadView)).setTips(uploadInfoConfig, i);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.View
    public int canDownload() {
        CheckedTextView tvAgreeDownload = (CheckedTextView) _$_findCachedViewById(C4721R.C4726id.tvAgreeDownload);
        Intrinsics.checkNotNullExpressionValue(tvAgreeDownload, "tvAgreeDownload");
        return tvAgreeDownload.isChecked() ? this.agree : this.noAgree;
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.View
    @NotNull
    public String getVideoTitle() {
        EditText edtTitle = (EditText) _$_findCachedViewById(C4721R.C4726id.edtTitle);
        Intrinsics.checkNotNullExpressionValue(edtTitle, "edtTitle");
        return edtTitle.getText().toString();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.View
    @NotNull
    public ArrayList<TagBean> getVodTagNames() {
        VideoTagDialogView videoTagView = (VideoTagDialogView) _$_findCachedViewById(C4721R.C4726id.videoTagView);
        Intrinsics.checkNotNullExpressionValue(videoTagView, "videoTagView");
        ArrayList<TagBean> selectTagBean = videoTagView.getSelectTagBean();
        Intrinsics.checkNotNullExpressionValue(selectTagBean, "videoTagView.selectTagBean");
        return selectTagBean;
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.View
    public int getPrice() {
        CharSequence trim;
        CharSequence trim2;
        EditText etPrice = (EditText) _$_findCachedViewById(C4721R.C4726id.etPrice);
        Intrinsics.checkNotNullExpressionValue(etPrice, "etPrice");
        String obj = etPrice.getText().toString();
        if (obj != null) {
            trim = StringsKt__StringsKt.trim((CharSequence) obj);
            if (TextUtils.isEmpty(trim.toString())) {
                return 0;
            }
            EditText etPrice2 = (EditText) _$_findCachedViewById(C4721R.C4726id.etPrice);
            Intrinsics.checkNotNullExpressionValue(etPrice2, "etPrice");
            String obj2 = etPrice2.getText().toString();
            if (obj2 != null) {
                trim2 = StringsKt__StringsKt.trim((CharSequence) obj2);
                return (int) (Float.parseFloat(trim2.toString()) * 100);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.View
    public void setCutVideo(@Nullable String str) {
        ((UpLoadVideoView) _$_findCachedViewById(C4721R.C4726id.uploadView)).setShowVideo(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setHasAgreeTips() {
        ((ImageView) _$_findCachedViewById(C4721R.C4726id.ivAgree)).setImageResource(this.hasAgreeTips ? C4721R.mipmap.common_rb_pre_red : C4721R.mipmap.common_rb_nor_gray);
        setSubmitInfo();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.View
    public void agreeExplanation(boolean z) {
        this.hasAgreeTips = z;
        setHasAgreeTips();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.View
    public void setHotLabel(@NotNull List<? extends TagBean> tags, int i) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.tags = tags;
        boolean z = true;
        if (i == 1) {
            ((VideoTagDialogView) _$_findCachedViewById(C4721R.C4726id.videoTagView)).setDatas(TagDataManager.getFifteenBefore(tags));
        } else {
            ((VideoTagDialogView) _$_findCachedViewById(C4721R.C4726id.videoTagView)).setDatas(tags);
        }
        VideoTagDialogView videoTagDialogView = (VideoTagDialogView) _$_findCachedViewById(C4721R.C4726id.videoTagView);
        if (tags.size() <= 15) {
            z = false;
        }
        videoTagDialogView.setType(i, z);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showLoadingView() {
        this.mLoadingDialog.showDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void hiddenLoading() {
        this.mLoadingDialog.hiddenDialog();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.View
    public void showConfigInfo(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView tvConfigInfo = (TextView) _$_findCachedViewById(C4721R.C4726id.tvConfigInfo);
        Intrinsics.checkNotNullExpressionValue(tvConfigInfo, "tvConfigInfo");
        tvConfigInfo.setText(text);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.View
    public void setPriceInfo(@NotNull String priceInfo) {
        Intrinsics.checkNotNullParameter(priceInfo, "priceInfo");
        TextView tvPriceInfo = (TextView) _$_findCachedViewById(C4721R.C4726id.tvPriceInfo);
        Intrinsics.checkNotNullExpressionValue(tvPriceInfo, "tvPriceInfo");
        tvPriceInfo.setText(priceInfo);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.View
    public void setPriceInfoTwo(@NotNull String priceInfo) {
        Intrinsics.checkNotNullParameter(priceInfo, "priceInfo");
        TextView tvPriceInfoTwo = (TextView) _$_findCachedViewById(C4721R.C4726id.tvPriceInfoTwo);
        Intrinsics.checkNotNullExpressionValue(tvPriceInfoTwo, "tvPriceInfoTwo");
        tvPriceInfoTwo.setText(priceInfo);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.View
    public void isSetPrice(boolean z) {
        this.isSet = z;
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.View
    public void showThreeText(boolean z) {
        TextView tvPriceInfoThree = (TextView) _$_findCachedViewById(C4721R.C4726id.tvPriceInfoThree);
        Intrinsics.checkNotNullExpressionValue(tvPriceInfoThree, "tvPriceInfoThree");
        tvPriceInfoThree.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.View
    public void setPriceInfoThree(@NotNull String priceInfo) {
        Intrinsics.checkNotNullParameter(priceInfo, "priceInfo");
        TextView tvPriceInfoThree = (TextView) _$_findCachedViewById(C4721R.C4726id.tvPriceInfoThree);
        Intrinsics.checkNotNullExpressionValue(tvPriceInfoThree, "tvPriceInfoThree");
        tvPriceInfoThree.setText(priceInfo);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.View
    public void setMovieDuration(int i, int i2, int i3) {
        this.maxDuration = i3;
        this.minDuration = i2;
        ((UploadTimeView) _$_findCachedViewById(C4721R.C4726id.uploadTime)).setTime(i, i2, i3);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.View
    public int getEndreeTime() {
        return ((UploadTimeView) _$_findCachedViewById(C4721R.C4726id.uploadTime)).getEndTime();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.View
    public int getStartFreeTime() {
        return ((UploadTimeView) _$_findCachedViewById(C4721R.C4726id.uploadTime)).getStartTime();
    }
}
