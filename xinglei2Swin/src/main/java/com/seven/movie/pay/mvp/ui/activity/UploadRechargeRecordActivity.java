package com.seven.movie.pay.mvp.ui.activity;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerUploadRechargeRecordComponent;
import com.seven.movie.pay.di.module.UploadRechargeRecordModule;
import com.seven.movie.pay.mvp.contract.UploadRechargeRecordContract.View;
import com.seven.movie.pay.mvp.presenter.UploadRechargeRecordPresenter;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0014J\b\u0010\u000f\u001a\u00020\fH\u0014J\b\u0010\u0010\u001a\u00020\fH\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0006H\u0002J\b\u0010\u0016\u001a\u00020\fH\u0016J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/seven/movie/pay/mvp/ui/activity/UploadRechargeRecordActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/pay/mvp/presenter/UploadRechargeRecordPresenter;", "Lcom/seven/movie/pay/mvp/contract/UploadRechargeRecordContract$View;", "()V", "isShowPic", "", "path", "", "getLayoutId", "", "hiddenNewDialog", "", "initListener", "initTitleBarView", "initWidget", "killMyself", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showImage", "show", "showNewDialog", "showPic", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/pay/UploadRechargeRecordActivity")
public final class UploadRechargeRecordActivity extends HLWBaseActivity<UploadRechargeRecordPresenter> implements View {
    private HashMap _$_findViewCache;
    private boolean isShowPic;
    private String path;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public android.view.View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        android.view.View view = (android.view.View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerUploadRechargeRecordComponent.builder().appComponent(appComponent).uploadRechargeRecordModule(new UploadRechargeRecordModule(this)).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_uploadrechargerecord;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("上传凭证");
        this.mTitleBarView.chooseWhiteTheme();
    }

    protected void initWidget() {
        super.initWidget();
        initLoading();
        initListener();
    }

    public void showPic(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        this.path = str;
        showImage(true);
        new HImageConfig(this).loadLocalImg((ImageView) _$_findCachedViewById(R.id.iv_icon), str, R.drawable.iv_my_grey_bg);
        ((FrameLayout) _$_findCachedViewById(R.id.fl_add)).setBackgroundResource(R.drawable.tv_upload_recharge_upload_select_bg);
    }

    public void showNewDialog() {
        this.mLoadingDialog.showDialog();
    }

    public void hiddenNewDialog() {
        this.mLoadingDialog.hiddenDialog();
    }

    public void killMyself() {
        finish();
    }

    private final void initListener() {
        ((FrameLayout) _$_findCachedViewById(R.id.fl_add)).setOnClickListener(new UploadRechargeRecordActivity$initListener$1(this));
        ((ImageView) _$_findCachedViewById(R.id.iv_delete)).setOnClickListener(new UploadRechargeRecordActivity$initListener$2(this));
        ((TextView) _$_findCachedViewById(R.id.tv_submit)).setOnClickListener(new UploadRechargeRecordActivity$initListener$3(this));
    }

    private final void showImage(boolean z) {
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(imageView, "iv_icon");
        int i = 0;
        imageView.setVisibility(z ? 0 : 8);
        imageView = (ImageView) _$_findCachedViewById(R.id.iv_delete);
        Intrinsics.checkNotNullExpressionValue(imageView, "iv_delete");
        imageView.setVisibility(z ? 0 : 8);
        imageView = (ImageView) _$_findCachedViewById(R.id.iv_add);
        Intrinsics.checkNotNullExpressionValue(imageView, "iv_add");
        if (z) {
            i = 8;
        }
        imageView.setVisibility(i);
        this.isShowPic = z;
    }
}
