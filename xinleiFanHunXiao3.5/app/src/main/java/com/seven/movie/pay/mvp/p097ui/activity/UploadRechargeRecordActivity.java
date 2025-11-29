package com.seven.movie.pay.mvp.p097ui.activity;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.UploadRechargeRecordContract;
import com.seven.movie.pay.mvp.presenter.UploadRechargeRecordPresenter;
import com.seven.movie.pay.p096di.component.DaggerUploadRechargeRecordComponent;
import com.seven.movie.pay.p096di.module.UploadRechargeRecordModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.PAY_RECHARGE_RECORD)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0014J\b\u0010\u000f\u001a\u00020\fH\u0014J\b\u0010\u0010\u001a\u00020\fH\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0006H\u0002J\b\u0010\u0016\u001a\u00020\fH\u0016J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/activity/UploadRechargeRecordActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/pay/mvp/presenter/UploadRechargeRecordPresenter;", "Lcom/seven/movie/pay/mvp/contract/UploadRechargeRecordContract$View;", "()V", "isShowPic", "", "path", "", "getLayoutId", "", "hiddenNewDialog", "", "initListener", "initTitleBarView", "initWidget", "killMyself", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showImage", "show", "showNewDialog", "showPic", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.activity.UploadRechargeRecordActivity */
/* loaded from: classes2.dex */
public final class UploadRechargeRecordActivity extends HLWBaseActivity<UploadRechargeRecordPresenter> implements UploadRechargeRecordContract.View {
    private HashMap _$_findViewCache;
    private boolean isShowPic;
    private String path;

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

    public static final /* synthetic */ UploadRechargeRecordPresenter access$getMPresenter$p(UploadRechargeRecordActivity uploadRechargeRecordActivity) {
        return (UploadRechargeRecordPresenter) uploadRechargeRecordActivity.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerUploadRechargeRecordComponent.builder().appComponent(appComponent).uploadRechargeRecordModule(new UploadRechargeRecordModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5080R.C5087layout.activity_uploadrechargerecord;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("上传凭证");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initLoading();
        initListener();
    }

    @Override // com.seven.movie.pay.mvp.contract.UploadRechargeRecordContract.View
    public void showPic(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        showImage(true);
        new HImageConfig(this).loadLocalImg((ImageView) _$_findCachedViewById(C5080R.C5085id.iv_icon), path, C5080R.C5084drawable.iv_my_grey_bg);
        ((FrameLayout) _$_findCachedViewById(C5080R.C5085id.fl_add)).setBackgroundResource(C5080R.C5084drawable.tv_upload_recharge_upload_select_bg);
    }

    @Override // com.seven.movie.pay.mvp.contract.UploadRechargeRecordContract.View
    public void showNewDialog() {
        this.mLoadingDialog.showDialog();
    }

    @Override // com.seven.movie.pay.mvp.contract.UploadRechargeRecordContract.View
    public void hiddenNewDialog() {
        this.mLoadingDialog.hiddenDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    private final void initListener() {
        ((FrameLayout) _$_findCachedViewById(C5080R.C5085id.fl_add)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.UploadRechargeRecordActivity$initListener$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                boolean z;
                String str;
                UploadRechargeRecordPresenter access$getMPresenter$p = UploadRechargeRecordActivity.access$getMPresenter$p(UploadRechargeRecordActivity.this);
                if (access$getMPresenter$p == null || !access$getMPresenter$p.isUploadTask()) {
                    z = UploadRechargeRecordActivity.this.isShowPic;
                    if (z) {
                        str = UploadRechargeRecordActivity.this.path;
                        StartActivityUtils.startShowBigPic((ImageView) UploadRechargeRecordActivity.this._$_findCachedViewById(C5080R.C5085id.iv_icon), str);
                        return;
                    }
                    UploadRechargeRecordPresenter access$getMPresenter$p2 = UploadRechargeRecordActivity.access$getMPresenter$p(UploadRechargeRecordActivity.this);
                    if (access$getMPresenter$p2 != null) {
                        access$getMPresenter$p2.selectRechargeRecord();
                        return;
                    }
                    return;
                }
                UploadRechargeRecordActivity.this.showMessage("当前已有视频上传中，请稍后尝试");
            }
        });
        ((ImageView) _$_findCachedViewById(C5080R.C5085id.iv_delete)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.UploadRechargeRecordActivity$initListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UploadRechargeRecordActivity.this.showImage(false);
                ((FrameLayout) UploadRechargeRecordActivity.this._$_findCachedViewById(C5080R.C5085id.fl_add)).setBackgroundResource(C5080R.C5084drawable.tv_upload_recharge_upload_bg);
            }
        });
        ((TextView) _$_findCachedViewById(C5080R.C5085id.tv_submit)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.UploadRechargeRecordActivity$initListener$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                UploadRechargeRecordPresenter access$getMPresenter$p = UploadRechargeRecordActivity.access$getMPresenter$p(UploadRechargeRecordActivity.this);
                if (access$getMPresenter$p != null) {
                    str = UploadRechargeRecordActivity.this.path;
                    if (str == null) {
                        str = "";
                    }
                    access$getMPresenter$p.uploadPic(str);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showImage(boolean z) {
        ImageView iv_icon = (ImageView) _$_findCachedViewById(C5080R.C5085id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(iv_icon, "iv_icon");
        int i = 0;
        iv_icon.setVisibility(z ? 0 : 8);
        ImageView iv_delete = (ImageView) _$_findCachedViewById(C5080R.C5085id.iv_delete);
        Intrinsics.checkNotNullExpressionValue(iv_delete, "iv_delete");
        iv_delete.setVisibility(z ? 0 : 8);
        ImageView iv_add = (ImageView) _$_findCachedViewById(C5080R.C5085id.iv_add);
        Intrinsics.checkNotNullExpressionValue(iv_add, "iv_add");
        if (z) {
            i = 8;
        }
        iv_add.setVisibility(i);
        this.isShowPic = z;
    }
}
