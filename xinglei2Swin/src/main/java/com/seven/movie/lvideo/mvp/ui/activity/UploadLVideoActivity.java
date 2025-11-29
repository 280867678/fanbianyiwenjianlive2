package com.seven.movie.lvideo.mvp.ui.activity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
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
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerUploadLVideoComponent;
import com.seven.movie.lvideo.di.module.UploadLVideoModule;
import com.seven.movie.lvideo.mvp.contract.UploadLVideoContract$View;
import com.seven.movie.lvideo.mvp.model.data.TagDataManager;
import com.seven.movie.lvideo.mvp.model.data.VideoPicManager;
import com.seven.movie.lvideo.mvp.model.entity.TagBean;
import com.seven.movie.lvideo.mvp.presenter.UploadLVideoPresenter;
import com.seven.movie.lvideo.mvp.ui.widget.UpLoadVideoView;
import com.seven.movie.lvideo.mvp.ui.widget.UploadTimeView;
import com.seven.movie.lvideo.mvp.ui.widget.VideoTagDialogView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\bH\u0016J\b\u0010\u001c\u001a\u00020\u0006H\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0006H\u0016J\b\u0010 \u001a\u00020\u0006H\u0014J\b\u0010!\u001a\u00020\u0006H\u0016J\b\u0010\"\u001a\u00020\u0006H\u0016J\b\u0010#\u001a\u00020$H\u0016J\u0018\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u00190&j\b\u0012\u0004\u0012\u00020\u0019`'H\u0016J\b\u0010(\u001a\u00020\u001bH\u0016J\b\u0010)\u001a\u00020\u001bH\u0002J\b\u0010*\u001a\u00020\u001bH\u0002J\b\u0010+\u001a\u00020\u001bH\u0002J\b\u0010,\u001a\u00020\u001bH\u0014J\u0006\u0010-\u001a\u00020\u001bJ\b\u0010.\u001a\u00020\u001bH\u0014J\u0010\u0010/\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\bH\u0016J\b\u00100\u001a\u00020\u001bH\u0016J\"\u00101\u001a\u00020\u001b2\u0006\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u00062\b\u00104\u001a\u0004\u0018\u000105H\u0014J\b\u00106\u001a\u00020\u001bH\u0014J\b\u00107\u001a\u00020\u001bH\u0002J\u0010\u00108\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\bH\u0002J\u0012\u0010:\u001a\u00020\u001b2\b\u0010;\u001a\u0004\u0018\u00010$H\u0016J\b\u0010<\u001a\u00020\u001bH\u0002J\u001e\u0010=\u001a\u00020\u001b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010>\u001a\u00020\u0006H\u0016J \u0010?\u001a\u00020\u001b2\u0006\u0010@\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0016J\u0010\u0010A\u001a\u00020\u001b2\u0006\u0010B\u001a\u00020$H\u0016J\u0010\u0010C\u001a\u00020\u001b2\u0006\u0010B\u001a\u00020$H\u0016J\u0010\u0010D\u001a\u00020\u001b2\u0006\u0010B\u001a\u00020$H\u0016J\u0010\u0010E\u001a\u00020\u001b2\u0006\u0010F\u001a\u00020\bH\u0016J\b\u0010G\u001a\u00020\u001bH\u0002J\u0018\u0010H\u001a\u00020\u001b2\u0006\u0010I\u001a\u00020J2\u0006\u0010>\u001a\u00020\u0006H\u0016J\u0010\u0010K\u001a\u00020\u001b2\u0006\u0010L\u001a\u00020MH\u0016J\u0010\u0010N\u001a\u00020\u001b2\u0006\u0010O\u001a\u00020$H\u0016J\b\u0010P\u001a\u00020\u001bH\u0016J\u0010\u0010Q\u001a\u00020\u001b2\u0006\u0010R\u001a\u00020\bH\u0016J\u0010\u0010S\u001a\u00020\u001b2\u0006\u0010R\u001a\u00020\bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000¨\u0006T"}, d2 = {"Lcom/seven/movie/lvideo/mvp/ui/activity/UploadLVideoActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/lvideo/mvp/presenter/UploadLVideoPresenter;", "Lcom/seven/movie/lvideo/mvp/contract/UploadLVideoContract$View;", "()V", "agree", "", "hasAgreeDownload", "", "hasAgreeTips", "hasTag", "hasTitle", "getHasTitle", "()Z", "setHasTitle", "(Z)V", "hasVideo", "isSet", "maxDuration", "minDuration", "minSize", "noAgree", "scrollviewHeight", "tags", "", "Lcom/seven/movie/lvideo/mvp/model/entity/TagBean;", "agreeExplanation", "", "canDownload", "getBitmap", "Landroid/graphics/Bitmap;", "getEndreeTime", "getLayoutId", "getPrice", "getStartFreeTime", "getVideoTitle", "", "getVodTagNames", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "hiddenLoading", "initAgreeDownloadBtn", "initAgreeTips", "initInputTitle", "initTitleBarView", "initView", "initWidget", "isSetPrice", "killMyself", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onRightTitleClick", "scrollView", "setCheckAgree", "check", "setCutVideo", "videoUrl", "setHasAgreeTips", "setHotLabel", "type", "setMovieDuration", "time", "setPriceInfo", "priceInfo", "setPriceInfoThree", "setPriceInfoTwo", "setSubmitEnable", "enable", "setSubmitInfo", "setTips", "uploadInfoConfig", "Lcom/seven/movie/commonservice/lvideo/bean/UploadInfoConfig;", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showConfigInfo", "text", "showLoadingView", "showPrice", "show", "showThreeText", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/little_video/UploadLVideoActivity")
public final class UploadLVideoActivity extends HLWBaseActivity<UploadLVideoPresenter> implements UploadLVideoContract$View {
    private HashMap _$_findViewCache;
    private final int agree = 1;
    private boolean hasAgreeDownload;
    private boolean hasAgreeTips;
    private boolean hasTag;
    private boolean hasTitle;
    private boolean hasVideo;
    private boolean isSet;
    private int maxDuration = 10;
    private int minDuration = 10;
    private final int minSize = 4;
    private final int noAgree;
    private int scrollviewHeight;
    private List<? extends TagBean> tags;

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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public final boolean getHasTitle() {
        return this.hasTitle;
    }

    public final void setHasTitle(boolean z) {
        this.hasTitle = z;
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerUploadLVideoComponent.builder().appComponent(appComponent).uploadLVideoModule(new UploadLVideoModule(this)).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_upload_lvideo;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("上传视频", "我的上传");
        this.mTitleBarView.chooseWhiteTheme();
    }

    protected void onRightTitleClick() {
        StartActivityUtils.upload();
    }

    protected void initWidget() {
        super.initWidget();
        NestedScrollView nestedScrollView = (NestedScrollView) _$_findCachedViewById(R.id.scrollView);
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "scrollView");
        nestedScrollView.setNestedScrollingEnabled(false);
        ((VideoTagDialogView) _$_findCachedViewById(R.id.videoTagView)).setDatas(new ArrayList());
        initView();
        initLoading();
    }

    public final void initView() {
        initAgreeDownloadBtn();
        initInputTitle();
        ((TextView) _$_findCachedViewById(R.id.tvSubmit)).setOnClickListener(new UploadLVideoActivity$initView$1(this));
        initAgreeTips();
        ((UpLoadVideoView) _$_findCachedViewById(R.id.uploadView)).setListener(new UploadLVideoActivity$initView$2(this));
        ((VideoTagDialogView) _$_findCachedViewById(R.id.videoTagView)).addViewListener(new UploadLVideoActivity$initView$3(this));
        ((VideoTagDialogView) _$_findCachedViewById(R.id.videoTagView)).setSelectTagsListener(new UploadLVideoActivity$initView$4(this));
        ((VideoTagDialogView) _$_findCachedViewById(R.id.videoTagView)).setOnMoreListener(new UploadLVideoActivity$initView$5(this));
        ((NestedScrollView) _$_findCachedViewById(R.id.scrollView)).setOnScrollChangeListener(new UploadLVideoActivity$initView$6(this));
        ((UploadTimeView) _$_findCachedViewById(R.id.uploadTime)).setOnStartTimeOnClick(new UploadLVideoActivity$initView$7(this));
        ((UploadTimeView) _$_findCachedViewById(R.id.uploadTime)).setOnEndTimeOnClick(new UploadLVideoActivity$initView$8(this));
    }

    private final void scrollView() {
        if (((float) this.scrollviewHeight) - DeviceUtils.dpToPixel(this, 320.0f) < ((float) null)) {
            ((NestedScrollView) _$_findCachedViewById(R.id.scrollView)).smoothScrollTo(0, (int) DeviceUtils.dpToPixel(this, 320.0f));
        }
    }

    private final void initInputTitle() {
        ((EditText) _$_findCachedViewById(R.id.edtTitle)).addTextChangedListener(new UploadLVideoActivity$initInputTitle$1(this));
        ((EditText) _$_findCachedViewById(R.id.etPrice)).addTextChangedListener(new UploadLVideoActivity$initInputTitle$2(this));
    }

    private final void initAgreeTips() {
        ((RelativeLayout) _$_findCachedViewById(R.id.rlAgree)).setOnClickListener(new UploadLVideoActivity$initAgreeTips$1(this));
        ((TextView) _$_findCachedViewById(R.id.tvUploadTips)).setOnClickListener(new UploadLVideoActivity$initAgreeTips$2(this));
    }

    private final void initAgreeDownloadBtn() {
        ((CheckedTextView) _$_findCachedViewById(R.id.tvAgreeDownload)).setOnClickListener(new UploadLVideoActivity$initAgreeDownloadBtn$1(this));
        ((CheckedTextView) _$_findCachedViewById(R.id.tvNoAgreeDownload)).setOnClickListener(new UploadLVideoActivity$initAgreeDownloadBtn$2(this));
    }

    private final void setCheckAgree(boolean z) {
        this.hasAgreeDownload = true;
        String str = "tvNoAgreeDownload";
        String str2 = "tvAgreeDownload";
        CheckedTextView checkedTextView;
        if (z) {
            checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tvAgreeDownload);
            Intrinsics.checkNotNullExpressionValue(checkedTextView, str2);
            checkedTextView.setChecked(true);
            checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tvNoAgreeDownload);
            Intrinsics.checkNotNullExpressionValue(checkedTextView, str);
            checkedTextView.setChecked(false);
        } else {
            checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tvAgreeDownload);
            Intrinsics.checkNotNullExpressionValue(checkedTextView, str2);
            checkedTextView.setChecked(false);
            checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tvNoAgreeDownload);
            Intrinsics.checkNotNullExpressionValue(checkedTextView, str);
            checkedTextView.setChecked(true);
        }
        setSubmitInfo();
    }

    private final void setSubmitInfo() {
        boolean z = this.hasTitle && this.hasAgreeDownload && this.hasAgreeTips && this.hasVideo && this.hasTag;
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvSubmit);
        Intrinsics.checkNotNullExpressionValue(textView, "tvSubmit");
        textView.setEnabled(z);
        ((TextView) _$_findCachedViewById(R.id.tvSubmit)).setBackgroundResource(z ? R.drawable.lv_upload_submit_bg : R.drawable.btn_white_enable_nomal);
        ((TextView) _$_findCachedViewById(R.id.tvSubmit)).setTextColor(ContextCompat.getColor(this, z ? R.color.text_button_change : R.color.public_white));
    }

    public void setSubmitEnable(boolean z) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvSubmit);
        Intrinsics.checkNotNullExpressionValue(textView, "tvSubmit");
        textView.setEnabled(z);
    }

    public void killMyself() {
        finish();
    }

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1001 && intent != null) {
            i = intent.getIntExtra("position", 0);
            UpLoadVideoView upLoadVideoView = (UpLoadVideoView) _$_findCachedViewById(R.id.uploadView);
            Intrinsics.checkNotNullExpressionValue(upLoadVideoView, "uploadView");
            upLoadVideoView.setBitmap(VideoPicManager.getInstance().getBitmap(i));
            ((UpLoadVideoView) _$_findCachedViewById(R.id.uploadView)).setPosition(i);
        }
    }

    @NotNull
    public Bitmap getBitmap() {
        UpLoadVideoView upLoadVideoView = (UpLoadVideoView) _$_findCachedViewById(R.id.uploadView);
        Intrinsics.checkNotNullExpressionValue(upLoadVideoView, "uploadView");
        Bitmap bitmap = upLoadVideoView.getBitmap();
        Intrinsics.checkNotNullExpressionValue(bitmap, "uploadView.bitmap");
        return bitmap;
    }

    public void showPrice(boolean z) {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.llPrice);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "llPrice");
        linearLayout.setVisibility(z ? false : true);
    }

    public void setTips(@NotNull UploadInfoConfig uploadInfoConfig, int i) {
        Intrinsics.checkNotNullParameter(uploadInfoConfig, "uploadInfoConfig");
        ((UpLoadVideoView) _$_findCachedViewById(R.id.uploadView)).setTips(uploadInfoConfig, i);
    }

    public int canDownload() {
        CheckedTextView checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tvAgreeDownload);
        Intrinsics.checkNotNullExpressionValue(checkedTextView, "tvAgreeDownload");
        return checkedTextView.isChecked() ? this.agree : this.noAgree;
    }

    @NotNull
    public String getVideoTitle() {
        EditText editText = (EditText) _$_findCachedViewById(R.id.edtTitle);
        Intrinsics.checkNotNullExpressionValue(editText, "edtTitle");
        return editText.getText().toString();
    }

    @NotNull
    public ArrayList<TagBean> getVodTagNames() {
        VideoTagDialogView videoTagDialogView = (VideoTagDialogView) _$_findCachedViewById(R.id.videoTagView);
        Intrinsics.checkNotNullExpressionValue(videoTagDialogView, "videoTagView");
        ArrayList<TagBean> selectTagBean = videoTagDialogView.getSelectTagBean();
        Intrinsics.checkNotNullExpressionValue(selectTagBean, "videoTagView.selectTagBean");
        return selectTagBean;
    }

    public int getPrice() {
        EditText editText = (EditText) _$_findCachedViewById(R.id.etPrice);
        String str = "etPrice";
        Intrinsics.checkNotNullExpressionValue(editText, str);
        CharSequence obj = editText.getText().toString();
        String str2 = "null cannot be cast to non-null type kotlin.CharSequence";
        if (obj == null) {
            throw new NullPointerException(str2);
        } else if (TextUtils.isEmpty(StringsKt.trim(obj).toString())) {
            return 0;
        } else {
            editText = (EditText) _$_findCachedViewById(R.id.etPrice);
            Intrinsics.checkNotNullExpressionValue(editText, str);
            obj = editText.getText().toString();
            if (obj != null) {
                return (int) (Float.parseFloat(StringsKt.trim(obj).toString()) * ((float) 100));
            }
            throw new NullPointerException(str2);
        }
    }

    public void setCutVideo(@Nullable String str) {
        ((UpLoadVideoView) _$_findCachedViewById(R.id.uploadView)).setShowVideo(str);
    }

    private final void setHasAgreeTips() {
        ((ImageView) _$_findCachedViewById(R.id.ivAgree)).setImageResource(this.hasAgreeTips ? R.mipmap.common_rb_pre_red : R.mipmap.common_rb_nor_gray);
        setSubmitInfo();
    }

    public void agreeExplanation(boolean z) {
        this.hasAgreeTips = z;
        setHasAgreeTips();
    }

    public void setHotLabel(@NotNull List<? extends TagBean> list, int i) {
        Intrinsics.checkNotNullParameter(list, "tags");
        this.tags = list;
        boolean z = true;
        if (i == 1) {
            ((VideoTagDialogView) _$_findCachedViewById(R.id.videoTagView)).setDatas(TagDataManager.getFifteenBefore(list));
        } else {
            ((VideoTagDialogView) _$_findCachedViewById(R.id.videoTagView)).setDatas(list);
        }
        VideoTagDialogView videoTagDialogView = (VideoTagDialogView) _$_findCachedViewById(R.id.videoTagView);
        if (list.size() <= 15) {
            z = false;
        }
        videoTagDialogView.setType(i, z);
    }

    public void showLoadingView() {
        this.mLoadingDialog.showDialog();
    }

    public void hiddenLoading() {
        this.mLoadingDialog.hiddenDialog();
    }

    public void showConfigInfo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvConfigInfo);
        Intrinsics.checkNotNullExpressionValue(textView, "tvConfigInfo");
        textView.setText(str);
    }

    public void setPriceInfo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "priceInfo");
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvPriceInfo);
        Intrinsics.checkNotNullExpressionValue(textView, "tvPriceInfo");
        textView.setText(str);
    }

    public void setPriceInfoTwo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "priceInfo");
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvPriceInfoTwo);
        Intrinsics.checkNotNullExpressionValue(textView, "tvPriceInfoTwo");
        textView.setText(str);
    }

    public void isSetPrice(boolean z) {
        this.isSet = z;
    }

    public void showThreeText(boolean z) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvPriceInfoThree);
        Intrinsics.checkNotNullExpressionValue(textView, "tvPriceInfoThree");
        textView.setVisibility(z ? false : true);
    }

    public void setPriceInfoThree(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "priceInfo");
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvPriceInfoThree);
        Intrinsics.checkNotNullExpressionValue(textView, "tvPriceInfoThree");
        textView.setText(str);
    }

    public void setMovieDuration(int i, int i2, int i3) {
        this.maxDuration = i3;
        this.minDuration = i2;
        ((UploadTimeView) _$_findCachedViewById(R.id.uploadTime)).setTime(i, i2, i3);
    }

    public int getEndreeTime() {
        return ((UploadTimeView) _$_findCachedViewById(R.id.uploadTime)).getEndTime();
    }

    public int getStartFreeTime() {
        return ((UploadTimeView) _$_findCachedViewById(R.id.uploadTime)).getStartTime();
    }
}
