package com.seven.movie.pay.mvp.p097ui.activity;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.github.piasy.biv.view.BigImageView;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.VipRightsContract;
import com.seven.movie.pay.mvp.presenter.VipRightsPresenter;
import com.seven.movie.pay.p096di.component.DaggerVipRightsComponent;
import com.seven.movie.pay.p096di.module.VipRightsModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Route(path = RouterHub.PAY_VIP_RIGHTS)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/activity/VipRightsActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/pay/mvp/presenter/VipRightsPresenter;", "Lcom/seven/movie/pay/mvp/contract/VipRightsContract$View;", "()V", "getLayoutId", "", "initTitleBarView", "", "initWidget", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.activity.VipRightsActivity */
/* loaded from: classes2.dex */
public final class VipRightsActivity extends HLWBaseActivity<VipRightsPresenter> implements VipRightsContract.View {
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
        DaggerVipRightsComponent.builder().appComponent(appComponent).vipRightsModule(new VipRightsModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5080R.C5087layout.activity_viprights;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        String str;
        super.initWidget();
        ((StatusBar) _$_findCachedViewById(C5080R.C5085id.sb_title)).setImmersive(this);
        ((StatusBar) _$_findCachedViewById(C5080R.C5085id.sb_title)).setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.VipRightsActivity$initWidget$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipRightsActivity.this.onBackPressed();
            }
        });
        HImageConfig hImageConfig = new HImageConfig(this);
        BigImageView bigImageView = (BigImageView) _$_findCachedViewById(C5080R.C5085id.biv_pic);
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        if (sessionBrand == null || (str = sessionBrand.getVipRights()) == null) {
            str = "";
        }
        hImageConfig.loadLargeImg(bigImageView, str);
    }
}
