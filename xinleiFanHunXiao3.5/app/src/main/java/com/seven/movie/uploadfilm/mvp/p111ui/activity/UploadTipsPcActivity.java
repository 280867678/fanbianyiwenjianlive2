package com.seven.movie.uploadfilm.mvp.p111ui.activity;

import android.view.View;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.uploadfilm.C5724R;
import com.seven.movie.uploadfilm.mvp.contract.UploadTipsPcContract;
import com.seven.movie.uploadfilm.mvp.presenter.UploadTipsPcPresenter;
import com.seven.movie.uploadfilm.p110di.component.DaggerUploadTipsPcComponent;
import com.seven.movie.uploadfilm.p110di.module.UploadTipsPcModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Route(path = RouterHub.UploadComponent.UPLOAD_TIPS_PC_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014J\b\u0010\n\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/uploadfilm/mvp/ui/activity/UploadTipsPcActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/uploadfilm/mvp/presenter/UploadTipsPcPresenter;", "Lcom/seven/movie/uploadfilm/mvp/contract/UploadTipsPcContract$View;", "()V", "getLayoutId", "", "initTitleBarView", "", "initWidget", "killMyself", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_upload_film_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.uploadfilm.mvp.ui.activity.UploadTipsPcActivity */
/* loaded from: classes5.dex */
public final class UploadTipsPcActivity extends HLWBaseActivity<UploadTipsPcPresenter> implements UploadTipsPcContract.View {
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

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerUploadTipsPcComponent.builder().appComponent(appComponent).uploadTipsPcModule(new UploadTipsPcModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5724R.C5731layout.activity_upload_tips_pc;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("上传视频");
        this.mTitleBarView.chooseWhiteTheme();
        this.mTitleBarView.isLine(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        TextView tvWebsite = (TextView) _$_findCachedViewById(C5724R.C5729id.tvWebsite);
        Intrinsics.checkNotNullExpressionValue(tvWebsite, "tvWebsite");
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        tvWebsite.setText(sessionBrand != null ? sessionBrand.getWebUpVideoDomain() : null);
        ((TextView) _$_findCachedViewById(C5724R.C5729id.tvScan)).setOnClickListener(UploadTipsPcActivity$initWidget$1.INSTANCE);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }
}
