package com.seven.movie.user.mvp.p113ui.activity;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.adapter.NormalFragmentAdapter;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.CreatorMostListContract;
import com.seven.movie.user.mvp.p113ui.fragment.CreatorMostFragment;
import com.seven.movie.user.mvp.presenter.CreatorMostListPresenter;
import com.seven.movie.user.p112di.component.DaggerCreatorMostListComponent;
import com.seven.movie.user.p112di.module.CreatorMostListModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Route(path = RouterHub.USER_CREATOR_MOST)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0011\u001a\u00020\u000fH\u0014J\b\u0010\u0012\u001a\u00020\u000fH\u0016J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m104d2 = {"Lcom/seven/movie/user/mvp/ui/activity/CreatorMostListActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/user/mvp/presenter/CreatorMostListPresenter;", "Lcom/seven/movie/user/mvp/contract/CreatorMostListContract$View;", "()V", "fragments", "Ljava/util/ArrayList;", "Landroidx/fragment/app/Fragment;", "Lkotlin/collections/ArrayList;", "titles", "", "", "getLayoutId", "", "initTab", "", "initTitleBarView", "initWidget", "killMyself", "setSbTitle", "title", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.user.mvp.ui.activity.CreatorMostListActivity */
/* loaded from: classes6.dex */
public final class CreatorMostListActivity extends HLWBaseActivity<CreatorMostListPresenter> implements CreatorMostListContract.View {
    private HashMap _$_findViewCache;
    private ArrayList<Fragment> fragments = new ArrayList<>();
    private List<String> titles;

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

    public CreatorMostListActivity() {
        List<String> listOf;
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"日榜", "周榜", "月榜"});
        this.titles = listOf;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCreatorMostListComponent.builder().appComponent(appComponent).creatorMostListModule(new CreatorMostListModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_creator_most_list;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        ((StatusBar) _$_findCachedViewById(C5753R.C5758id.sb_title)).setImmersive(this);
        ((StatusBar) _$_findCachedViewById(C5753R.C5758id.sb_title)).setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.CreatorMostListActivity$initWidget$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreatorMostListActivity.this.killMyself();
            }
        });
    }

    @Override // com.seven.movie.user.mvp.contract.CreatorMostListContract.View
    public void initTab() {
        CreatorMostListPresenter creatorMostListPresenter = (CreatorMostListPresenter) this.mPresenter;
        String type = creatorMostListPresenter != null ? creatorMostListPresenter.getType() : null;
        CreatorMostFragment creatorMostFragment = new CreatorMostFragment();
        Bundle bundle = new Bundle();
        bundle.putString(RouterHub.UserComponent.ARGS_RANK_RANGE, ApiConstant.CREATOR_RANK_RANGE.DAY);
        bundle.putString(RouterHub.UserComponent.ARGS_RANK_TYPE, type);
        creatorMostFragment.setArguments(bundle);
        CreatorMostFragment creatorMostFragment2 = new CreatorMostFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putString(RouterHub.UserComponent.ARGS_RANK_RANGE, ApiConstant.CREATOR_RANK_RANGE.WEEK);
        bundle2.putString(RouterHub.UserComponent.ARGS_RANK_TYPE, type);
        creatorMostFragment2.setArguments(bundle2);
        CreatorMostFragment creatorMostFragment3 = new CreatorMostFragment();
        Bundle bundle3 = new Bundle();
        bundle3.putString(RouterHub.UserComponent.ARGS_RANK_RANGE, ApiConstant.CREATOR_RANK_RANGE.MONTH);
        bundle3.putString(RouterHub.UserComponent.ARGS_RANK_TYPE, type);
        creatorMostFragment3.setArguments(bundle3);
        this.fragments.add(creatorMostFragment);
        this.fragments.add(creatorMostFragment2);
        this.fragments.add(creatorMostFragment3);
        NormalFragmentAdapter normalFragmentAdapter = new NormalFragmentAdapter(getSupportFragmentManager(), this.fragments, this.titles);
        ViewPager vp_pager = (ViewPager) _$_findCachedViewById(C5753R.C5758id.vp_pager);
        Intrinsics.checkNotNullExpressionValue(vp_pager, "vp_pager");
        vp_pager.setAdapter(normalFragmentAdapter);
        ViewPager vp_pager2 = (ViewPager) _$_findCachedViewById(C5753R.C5758id.vp_pager);
        Intrinsics.checkNotNullExpressionValue(vp_pager2, "vp_pager");
        vp_pager2.setOffscreenPageLimit(3);
        ((SmartTabLayout) _$_findCachedViewById(C5753R.C5758id.st_tab)).setViewPager((ViewPager) _$_findCachedViewById(C5753R.C5758id.vp_pager));
    }

    @Override // com.seven.movie.user.mvp.contract.CreatorMostListContract.View
    public void setSbTitle(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        ((StatusBar) _$_findCachedViewById(C5753R.C5758id.sb_title)).setTitle(title);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }
}
