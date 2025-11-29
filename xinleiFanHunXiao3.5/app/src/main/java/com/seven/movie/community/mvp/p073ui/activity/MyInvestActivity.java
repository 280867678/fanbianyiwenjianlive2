package com.seven.movie.community.mvp.p073ui.activity;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.adapter.NormalFragmentAdapter;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.contract.MyInvestContract;
import com.seven.movie.community.mvp.presenter.MyInvestPresenter;
import com.seven.movie.community.p072di.component.DaggerMyInvestComponent;
import com.seven.movie.community.p072di.module.MyInvestModule;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Route(path = RouterHub.CommunityComponent.COMMUNITY_MY_INVEST_ACTIVITY)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0014J$\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0014J\b\u0010\u0010\u001a\u00020\bH\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016¨\u0006\u0014"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/activity/MyInvestActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/community/mvp/presenter/MyInvestPresenter;", "Lcom/seven/movie/community/mvp/contract/MyInvestContract$View;", "()V", "getLayoutId", "", "initTitleBarView", "", "initViewPager", "fragments", "", "Landroidx/fragment/app/Fragment;", "titles", "", "initWidget", "killMyself", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.activity.MyInvestActivity */
/* loaded from: classes11.dex */
public final class MyInvestActivity extends HLWBaseActivity<MyInvestPresenter> implements MyInvestContract.View {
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
        DaggerMyInvestComponent.builder().appComponent(appComponent).myInvestModule(new MyInvestModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4334R.C4341layout.activity_myinvest;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("我的投入");
        this.mTitleBarView.isLine(true);
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
    }

    @Override // com.seven.movie.community.mvp.contract.MyInvestContract.View
    public void initViewPager(@NotNull List<? extends Fragment> fragments, @NotNull List<String> titles) {
        Intrinsics.checkNotNullParameter(fragments, "fragments");
        Intrinsics.checkNotNullParameter(titles, "titles");
        NormalFragmentAdapter normalFragmentAdapter = new NormalFragmentAdapter(getSupportFragmentManager(), fragments, titles);
        ViewPager vp_invest = (ViewPager) _$_findCachedViewById(C4334R.C4339id.vp_invest);
        Intrinsics.checkNotNullExpressionValue(vp_invest, "vp_invest");
        vp_invest.setAdapter(normalFragmentAdapter);
        ((SmartTabLayout) _$_findCachedViewById(C4334R.C4339id.stl_invest_tab)).setViewPager((ViewPager) _$_findCachedViewById(C4334R.C4339id.vp_invest));
        ViewPager vp_invest2 = (ViewPager) _$_findCachedViewById(C4334R.C4339id.vp_invest);
        Intrinsics.checkNotNullExpressionValue(vp_invest2, "vp_invest");
        vp_invest2.setOffscreenPageLimit(4);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }
}
