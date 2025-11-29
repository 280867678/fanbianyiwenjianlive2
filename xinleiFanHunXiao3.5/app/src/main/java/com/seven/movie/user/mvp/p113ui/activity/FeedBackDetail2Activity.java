package com.seven.movie.user.mvp.p113ui.activity;

import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alipay.sdk.widget.C1065j;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.FeedBackDetail2Contract;
import com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter;
import com.seven.movie.user.p112di.component.DaggerFeedBackDetail2Component;
import com.seven.movie.user.p112di.module.FeedBackDetail2Module;
import com.seven.movie.user.widget.FeedBackInputView;
import com.seven.movie.user.widget.FeedBackUploadView;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.USER_FEEDBACK_DETAIL_2)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0014J\u0010\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0011\u001a\u00020\u000fH\u0014J\b\u0010\u0012\u001a\u00020\u000fH\u0016J\"\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u000fH\u0002J\b\u0010\u001c\u001a\u00020\u000fH\u0016J\b\u0010\u001d\u001a\u00020\u000fH\u0002J\u0010\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u0006H\u0016J\u0010\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\u000fH\u0016¨\u0006'"}, m104d2 = {"Lcom/seven/movie/user/mvp/ui/activity/FeedBackDetail2Activity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/user/mvp/presenter/FeedBackDetail2Presenter;", "Lcom/seven/movie/user/mvp/contract/FeedBackDetail2Contract$View;", "()V", "getEtUserFeedBackText", "", "getFrameLayout", "Landroid/widget/FrameLayout;", "getLayoutId", "", "getPostfile", "", "Lcom/seven/movie/commonres/entity/PostFile;", "hiddenNewLoading", "", "initTitleBarView", "initWidget", "killMyself", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "refreshBtn", "enable", "", "setEnableButton", "setExampleHeaderView", "setNomalButton", "setPhoneMedia", "phoneMedia", "Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", C1065j.f695d, "title", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showNewLoading", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.user.mvp.ui.activity.FeedBackDetail2Activity */
/* loaded from: classes6.dex */
public final class FeedBackDetail2Activity extends HLWBaseActivity<FeedBackDetail2Presenter> implements FeedBackDetail2Contract.View {
    private HashMap _$_findViewCache;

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

    public static final /* synthetic */ FeedBackDetail2Presenter access$getMPresenter$p(FeedBackDetail2Activity feedBackDetail2Activity) {
        return (FeedBackDetail2Presenter) feedBackDetail2Activity.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerFeedBackDetail2Component.builder().appComponent(appComponent).feedBackDetail2Module(new FeedBackDetail2Module(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_feedbackdetail2;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("");
        this.mTitleBarView.chooseWhiteTheme();
        this.mTitleBarView.isLine(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initLoading();
        refreshBtn(false);
        ((FeedBackInputView) _$_findCachedViewById(C5753R.C5758id.fbiv_input)).setmInputListener(new FeedBackInputView.EditInputListener() { // from class: com.seven.movie.user.mvp.ui.activity.FeedBackDetail2Activity$initWidget$1
            @Override // com.seven.movie.user.widget.FeedBackInputView.EditInputListener
            public void inputNum(int i) {
                FeedBackDetail2Presenter access$getMPresenter$p = FeedBackDetail2Activity.access$getMPresenter$p(FeedBackDetail2Activity.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.setmInputText(i > 0);
                }
            }
        });
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_submit)).setOnClickListener(new HOnClickListener(3000) { // from class: com.seven.movie.user.mvp.ui.activity.FeedBackDetail2Activity$initWidget$2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                FeedBackDetail2Presenter access$getMPresenter$p = FeedBackDetail2Activity.access$getMPresenter$p(FeedBackDetail2Activity.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.setSubmitEvent();
                }
            }
        });
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackDetail2Contract.View
    @NotNull
    public FrameLayout getFrameLayout() {
        FrameLayout fl_layout = (FrameLayout) _$_findCachedViewById(C5753R.C5758id.fl_layout);
        Intrinsics.checkNotNullExpressionValue(fl_layout, "fl_layout");
        return fl_layout;
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackDetail2Contract.View
    public void setTitle(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.mTitleBarView.updateTitle(title);
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackDetail2Contract.View
    public void refreshBtn(boolean z) {
        TextView tv_submit = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_submit);
        Intrinsics.checkNotNullExpressionValue(tv_submit, "tv_submit");
        tv_submit.setEnabled(z);
        if (z) {
            setEnableButton();
        } else {
            setNomalButton();
        }
    }

    private final void setEnableButton() {
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_submit)).setBackgroundResource(C5753R.C5757drawable.btn_white_nomal);
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_submit)).setTextColor(ContextCompat.getColor(this, C5753R.C5756color.color_btn_text));
    }

    private final void setNomalButton() {
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_submit)).setBackgroundResource(C5753R.C5757drawable.btn_white_enable_nomal);
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_submit)).setTextColor(ContextCompat.getColor(this, C5753R.C5756color.white));
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackDetail2Contract.View
    public void setPhoneMedia(@NotNull PhoneMedia phoneMedia) {
        Intrinsics.checkNotNullParameter(phoneMedia, "phoneMedia");
        ((FeedBackUploadView) _$_findCachedViewById(C5753R.C5758id.fbuv_upload)).setPhoneMedia(phoneMedia);
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackDetail2Contract.View
    @Nullable
    public List<PostFile> getPostfile() {
        return ((FeedBackUploadView) _$_findCachedViewById(C5753R.C5758id.fbuv_upload)).getPostfile();
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackDetail2Contract.View
    @NotNull
    public String getEtUserFeedBackText() {
        String etUserFeedBackText = ((FeedBackInputView) _$_findCachedViewById(C5753R.C5758id.fbiv_input)).getEtUserFeedBackText();
        return etUserFeedBackText != null ? etUserFeedBackText : "";
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackDetail2Contract.View
    public void showNewLoading() {
        this.mLoadingDialog.showDialog();
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackDetail2Contract.View
    public void hiddenNewLoading() {
        this.mLoadingDialog.hiddenDialog();
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackDetail2Contract.View
    public void setExampleHeaderView() {
        ((FeedBackUploadView) _$_findCachedViewById(C5753R.C5758id.fbuv_upload)).setExampleHeaderView();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 100) {
            String stringExtra = intent != null ? intent.getStringExtra(ApiConstant.IAMGE_PATH) : null;
            if (stringExtra != null) {
                ((FeedBackUploadView) _$_findCachedViewById(C5753R.C5758id.fbuv_upload)).changeVideoCover(stringExtra);
            }
        }
    }
}
