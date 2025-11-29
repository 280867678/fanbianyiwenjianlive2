package com.seven.movie.game.mvp.p078ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.adapter.FragmentStateAdapter;
import com.seven.movie.commonres.view.HViewPager;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.game.bean.GameBookMarkp;
import com.seven.movie.game.C4510R;
import com.seven.movie.game.mvp.contract.GameCenterSecondListContract;
import com.seven.movie.game.mvp.presenter.GameCenterSecondListPresenter;
import com.seven.movie.game.p077di.component.DaggerGameCenterSecondListComponent;
import com.seven.movie.game.p077di.module.GameCenterSecondListModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0010\u001a\u00020\u000fJ(\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016J$\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0012H\u0016J\b\u0010\u001e\u001a\u00020\u0012H\u0014J\u0012\u0010\u001f\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0010\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020$H\u0016R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, m104d2 = {"Lcom/seven/movie/game/mvp/ui/fragment/GameCenterSecondListFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/game/mvp/presenter/GameCenterSecondListPresenter;", "Lcom/seven/movie/game/mvp/contract/GameCenterSecondListContract$View;", "()V", "datas", "", "Lcom/seven/movie/commonservice/game/bean/GameBookMarkp;", "historyFragmentAdapter", "Lcom/seven/movie/commonres/adapter/FragmentStateAdapter;", "mFragmentList", "Ljava/util/ArrayList;", "Landroidx/fragment/app/Fragment;", "Lkotlin/collections/ArrayList;", "mPosition", "", "getGroupId", "initFragment", "", "id", "position", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "onLoadRetry", "setData", "data", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_game_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.game.mvp.ui.fragment.GameCenterSecondListFragment */
/* loaded from: classes12.dex */
public final class GameCenterSecondListFragment extends HLWBaseFragment<GameCenterSecondListPresenter> implements GameCenterSecondListContract.View {
    private HashMap _$_findViewCache;
    private List<GameBookMarkp> datas;
    private FragmentStateAdapter historyFragmentAdapter;
    private ArrayList<Fragment> mFragmentList = new ArrayList<>();
    private int mPosition;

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
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerGameCenterSecondListComponent.builder().appComponent(appComponent).gameCenterSecondListModule(new GameCenterSecondListModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C4510R.C4517layout.fragment_game_center_second_list, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…d_list, container, false)");
        return inflate;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLoadRetry() {
        GameCenterSecondListPresenter gameCenterSecondListPresenter = (GameCenterSecondListPresenter) this.mPresenter;
        if (gameCenterSecondListPresenter != null) {
            gameCenterSecondListPresenter.requestSmallIconGroup();
        }
    }

    @Override // com.seven.movie.game.mvp.contract.GameCenterSecondListContract.View
    public void initFragment(@Nullable List<GameBookMarkp> list, int i, int i2) {
        FrameLayout fl_tab = (FrameLayout) _$_findCachedViewById(C4510R.C4515id.fl_tab);
        Intrinsics.checkNotNullExpressionValue(fl_tab, "fl_tab");
        int i3 = 0;
        fl_tab.setVisibility(0);
        this.datas = list;
        GameCenterSecondListPresenter gameCenterSecondListPresenter = (GameCenterSecondListPresenter) this.mPresenter;
        String[] titles = gameCenterSecondListPresenter != null ? gameCenterSecondListPresenter.getTitles(list != null ? list : new ArrayList<>()) : null;
        Intrinsics.checkNotNull(list);
        for (GameBookMarkp gameBookMarkp : list) {
            GameCenterSecondSmallPicListFragment gameCenterSecondSmallPicListFragment = new GameCenterSecondSmallPicListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(ApiConstant.GAME_BOOK_MARK_ID, i);
            bundle.putInt(ApiConstant.GAME_GROUP_TYPE_ID, gameBookMarkp.getGroupId());
            gameCenterSecondSmallPicListFragment.setArguments(bundle);
            this.mFragmentList.add(gameCenterSecondSmallPicListFragment);
        }
        this.historyFragmentAdapter = new FragmentStateAdapter(getChildFragmentManager(), this.mFragmentList, titles);
        HViewPager viewPager = (HViewPager) _$_findCachedViewById(C4510R.C4515id.viewPager);
        Intrinsics.checkNotNullExpressionValue(viewPager, "viewPager");
        viewPager.setAdapter(this.historyFragmentAdapter);
        ((SmartTabLayout) _$_findCachedViewById(C4510R.C4515id.stlTab)).setViewPager((HViewPager) _$_findCachedViewById(C4510R.C4515id.viewPager));
        HViewPager viewPager2 = (HViewPager) _$_findCachedViewById(C4510R.C4515id.viewPager);
        Intrinsics.checkNotNullExpressionValue(viewPager2, "viewPager");
        viewPager2.setOffscreenPageLimit(this.mFragmentList.size());
        HViewPager viewPager3 = (HViewPager) _$_findCachedViewById(C4510R.C4515id.viewPager);
        Intrinsics.checkNotNullExpressionValue(viewPager3, "viewPager");
        GameCenterSecondListPresenter gameCenterSecondListPresenter2 = (GameCenterSecondListPresenter) this.mPresenter;
        if (gameCenterSecondListPresenter2 != null) {
            i3 = gameCenterSecondListPresenter2.getPosition(list, i2);
        }
        viewPager3.setCurrentItem(i3);
        ((HViewPager) _$_findCachedViewById(C4510R.C4515id.viewPager)).addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.seven.movie.game.mvp.ui.fragment.GameCenterSecondListFragment$initFragment$1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i4) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i4, float f, int i5) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i4) {
                GameCenterSecondListFragment.this.mPosition = i4;
            }
        });
    }

    public final int getGroupId() {
        List<GameBookMarkp> list = this.datas;
        if (list == null || list.isEmpty()) {
            return -1;
        }
        List<GameBookMarkp> list2 = this.datas;
        GameBookMarkp gameBookMarkp = list2 != null ? list2.get(this.mPosition) : null;
        Intrinsics.checkNotNull(gameBookMarkp);
        return gameBookMarkp.getGroupId();
    }
}
