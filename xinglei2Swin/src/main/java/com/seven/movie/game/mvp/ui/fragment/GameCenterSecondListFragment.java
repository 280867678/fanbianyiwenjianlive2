package com.seven.movie.game.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.adapter.FragmentStateAdapter;
import com.seven.movie.commonres.view.HViewPager;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.game.bean.GameBookMarkp;
import com.seven.movie.game.R;
import com.seven.movie.game.di.component.DaggerGameCenterSecondListComponent;
import com.seven.movie.game.di.module.GameCenterSecondListModule;
import com.seven.movie.game.mvp.contract.GameCenterSecondListContract$View;
import com.seven.movie.game.mvp.presenter.GameCenterSecondListPresenter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0010\u001a\u00020\u000fJ(\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016J$\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0012H\u0016J\b\u0010\u001e\u001a\u00020\u0012H\u0014J\u0012\u0010\u001f\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0010\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020$H\u0016R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/seven/movie/game/mvp/ui/fragment/GameCenterSecondListFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/game/mvp/presenter/GameCenterSecondListPresenter;", "Lcom/seven/movie/game/mvp/contract/GameCenterSecondListContract$View;", "()V", "datas", "", "Lcom/seven/movie/commonservice/game/bean/GameBookMarkp;", "historyFragmentAdapter", "Lcom/seven/movie/commonres/adapter/FragmentStateAdapter;", "mFragmentList", "Ljava/util/ArrayList;", "Landroidx/fragment/app/Fragment;", "Lkotlin/collections/ArrayList;", "mPosition", "", "getGroupId", "initFragment", "", "id", "position", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "onLoadRetry", "setData", "data", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_game_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class GameCenterSecondListFragment extends HLWBaseFragment<GameCenterSecondListPresenter> implements GameCenterSecondListContract$View {
    private HashMap _$_findViewCache;
    private List<GameBookMarkp> datas;
    private FragmentStateAdapter historyFragmentAdapter;
    private ArrayList<Fragment> mFragmentList = new ArrayList();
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
        if (view == null) {
            view = getView();
            if (view == null) {
                return null;
            }
            view = view.findViewById(i);
            this._$_findViewCache.put(Integer.valueOf(i), view);
        }
        return view;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public void setData(@Nullable Object obj) {
    }

    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerGameCenterSecondListComponent.builder().appComponent(appComponent).gameCenterSecondListModule(new GameCenterSecondListModule(this)).build().inject(this);
    }

    @NotNull
    public View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.fragment_game_center_second_list, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…d_list, container, false)");
        return layoutInflater;
    }

    public void initWidget() {
        super.initWidget();
    }

    protected void onLoadRetry() {
        GameCenterSecondListPresenter gameCenterSecondListPresenter = (GameCenterSecondListPresenter) this.mPresenter;
        if (gameCenterSecondListPresenter != null) {
            gameCenterSecondListPresenter.requestSmallIconGroup();
        }
    }

    public void initFragment(@Nullable List<GameBookMarkp> list, int i, int i2) {
        String[] titles;
        FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(R.id.fl_tab);
        Intrinsics.checkNotNullExpressionValue(frameLayout, "fl_tab");
        int i3 = 0;
        frameLayout.setVisibility(0);
        this.datas = list;
        GameCenterSecondListPresenter gameCenterSecondListPresenter = (GameCenterSecondListPresenter) this.mPresenter;
        if (gameCenterSecondListPresenter != null) {
            titles = gameCenterSecondListPresenter.getTitles(list != null ? list : new ArrayList());
        } else {
            titles = null;
        }
        Intrinsics.checkNotNull(list);
        for (GameBookMarkp gameBookMarkp : list) {
            Fragment gameCenterSecondSmallPicListFragment = new GameCenterSecondSmallPicListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(ApiConstant.GAME_BOOK_MARK_ID, i);
            bundle.putInt(ApiConstant.GAME_GROUP_TYPE_ID, gameBookMarkp.getGroupId());
            gameCenterSecondSmallPicListFragment.setArguments(bundle);
            this.mFragmentList.add(gameCenterSecondSmallPicListFragment);
        }
        this.historyFragmentAdapter = new FragmentStateAdapter(getChildFragmentManager(), this.mFragmentList, titles);
        HViewPager hViewPager = (HViewPager) _$_findCachedViewById(R.id.viewPager);
        String str = "viewPager";
        Intrinsics.checkNotNullExpressionValue(hViewPager, str);
        hViewPager.setAdapter(this.historyFragmentAdapter);
        ((SmartTabLayout) _$_findCachedViewById(R.id.stlTab)).setViewPager((HViewPager) _$_findCachedViewById(R.id.viewPager));
        hViewPager = (HViewPager) _$_findCachedViewById(R.id.viewPager);
        Intrinsics.checkNotNullExpressionValue(hViewPager, str);
        hViewPager.setOffscreenPageLimit(this.mFragmentList.size());
        hViewPager = (HViewPager) _$_findCachedViewById(R.id.viewPager);
        Intrinsics.checkNotNullExpressionValue(hViewPager, str);
        gameCenterSecondListPresenter = (GameCenterSecondListPresenter) this.mPresenter;
        if (gameCenterSecondListPresenter != null) {
            i3 = gameCenterSecondListPresenter.getPosition(list, i2);
        }
        hViewPager.setCurrentItem(i3);
        ((HViewPager) _$_findCachedViewById(R.id.viewPager)).addOnPageChangeListener(new GameCenterSecondListFragment$initFragment$1(this));
    }

    public final int getGroupId() {
        Object obj;
        Collection collection = this.datas;
        if (collection != null) {
            if (!collection.isEmpty()) {
                obj = null;
                if (obj != null) {
                    return -1;
                }
                List list = this.datas;
                GameBookMarkp gameBookMarkp = list == null ? (GameBookMarkp) list.get(this.mPosition) : null;
                Intrinsics.checkNotNull(gameBookMarkp);
                return gameBookMarkp.getGroupId();
            }
        }
        obj = 1;
        if (obj != null) {
            return -1;
        }
        List list2 = this.datas;
        if (list2 == null) {
        }
        Intrinsics.checkNotNull(gameBookMarkp);
        return gameBookMarkp.getGroupId();
    }
}
