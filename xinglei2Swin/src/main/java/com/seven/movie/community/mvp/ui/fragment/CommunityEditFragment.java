package com.seven.movie.community.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.EditorBaseFragment;
import com.seven.movie.commonres.adapter.NormalFragmentAdapter;
import com.seven.movie.commonres.listener.RefreshTotalNumListener;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.EventBusHub.Community;
import com.seven.movie.community.R;
import com.seven.movie.community.di.component.DaggerCommunityEditComponent;
import com.seven.movie.community.di.module.CommunityEditModule;
import com.seven.movie.community.mvp.contract.CommunityEditContract$View;
import com.seven.movie.community.mvp.presenter.CommunityEditPresenter;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010!\u001a\u00020\u0007H\u0016J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0007H\u0016J\b\u0010&\u001a\u00020\u000fH\u0002J$\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u0010\u0010'\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J\u0010\u0010/\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0007H\u0002J\u0010\u00100\u001a\u00020#2\u0006\u00101\u001a\u00020\u0007H\u0007J\u0012\u00102\u001a\u00020#2\b\u00103\u001a\u0004\u0018\u000104H\u0016J\u0010\u00105\u001a\u00020#2\u0006\u00106\u001a\u00020\u000fH\u0016J\b\u00107\u001a\u00020#H\u0002J\u0010\u00108\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0007H\u0007J\u0010\u00109\u001a\u00020#2\u0006\u0010:\u001a\u00020;H\u0016J\b\u0010<\u001a\u00020#H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007XD¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016¨\u0006="}, d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityEditFragment;", "Lcom/seven/movie/common/base/EditorBaseFragment;", "Lcom/seven/movie/community/mvp/presenter/CommunityEditPresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityEditContract$View;", "Lcom/seven/movie/commonres/listener/RefreshTotalNumListener;", "()V", "REVIEW_POSITION", "", "adapter", "Lcom/seven/movie/commonres/adapter/NormalFragmentAdapter;", "getAdapter", "()Lcom/seven/movie/commonres/adapter/NormalFragmentAdapter;", "setAdapter", "(Lcom/seven/movie/commonres/adapter/NormalFragmentAdapter;)V", "isEdit", "", "mFragments", "", "Landroidx/fragment/app/Fragment;", "getMFragments", "()Ljava/util/List;", "setMFragments", "(Ljava/util/List;)V", "position", "getPosition", "()I", "setPosition", "(I)V", "titles", "", "", "getTitles", "setTitles", "getDataSize", "getTotalNum", "", "type", "num", "initNodataStatus", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "refreshList", "refreshUserInfo", "status", "setData", "data", "", "setStatus", "isEdit1", "setTable", "setTitleEditState", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showReviewPosition", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/community/CommunityEditFragment")
public final class CommunityEditFragment extends EditorBaseFragment<CommunityEditPresenter> implements CommunityEditContract$View, RefreshTotalNumListener {
    private final int REVIEW_POSITION = 1;
    private HashMap _$_findViewCache;
    @Nullable
    private NormalFragmentAdapter adapter;
    private boolean isEdit;
    @NotNull
    private List<Fragment> mFragments = new ArrayList();
    private int position;
    @NotNull
    private List<String> titles = CollectionsKt.listOf(new String[]{"上架", "审核", "下架"});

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

    @NotNull
    public final List<String> getTitles() {
        return this.titles;
    }

    public final void setTitles(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.titles = list;
    }

    @NotNull
    public final List<Fragment> getMFragments() {
        return this.mFragments;
    }

    public final void setMFragments(@NotNull List<Fragment> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mFragments = list;
    }

    @Nullable
    public final NormalFragmentAdapter getAdapter() {
        return this.adapter;
    }

    public final void setAdapter(@Nullable NormalFragmentAdapter normalFragmentAdapter) {
        this.adapter = normalFragmentAdapter;
    }

    public final int getPosition() {
        return this.position;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCommunityEditComponent.builder().appComponent(appComponent).communityEditModule(new CommunityEditModule(this)).build().inject(this);
    }

    @NotNull
    public View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.fragment_community_edit, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…y_edit, container, false)");
        return layoutInflater;
    }

    public void setData(@Nullable Object obj) {
        if (obj != null) {
            this.isEdit = ((Boolean) obj).booleanValue();
            setStatus(this.isEdit);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void initView(int i) {
        this.mFragments.clear();
        int size = this.titles.size();
        int i2 = 0;
        while (i2 < size) {
            Fragment communityEditListFragment = new CommunityEditListFragment();
            Bundle bundle = new Bundle();
            i2++;
            bundle.putInt(Community.POSTS_STATE, i2);
            communityEditListFragment.setArguments(bundle);
            communityEditListFragment.setRefreshListener(this);
            this.mFragments.add(communityEditListFragment);
        }
        this.adapter = new NormalFragmentAdapter(getChildFragmentManager(), this.mFragments, this.titles);
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.vp_community_tab);
        String str = "vp_community_tab";
        Intrinsics.checkNotNullExpressionValue(viewPager, str);
        viewPager.setAdapter(this.adapter);
        viewPager = (ViewPager) _$_findCachedViewById(R.id.vp_community_tab);
        Intrinsics.checkNotNullExpressionValue(viewPager, str);
        viewPager.setOffscreenPageLimit(3);
        ((SmartTabLayout) _$_findCachedViewById(R.id.st_community_tab)).setViewPager((ViewPager) _$_findCachedViewById(R.id.vp_community_tab));
        viewPager = (ViewPager) _$_findCachedViewById(R.id.vp_community_tab);
        Intrinsics.checkNotNullExpressionValue(viewPager, str);
        viewPager.setCurrentItem(i);
        this.position = i;
        setTable();
    }

    private final void setTable() {
        ((SmartTabLayout) _$_findCachedViewById(R.id.st_community_tab)).setOnPageChangeListener(new CommunityEditFragment$setTable$1(this));
    }

    public void setStatus(boolean z) {
        this.isEdit = z;
        if (this.mFragments.get(this.position) instanceof CommunityEditListFragment) {
            Object obj = this.mFragments.get(this.position);
            if (obj != null) {
                ((CommunityEditListFragment) obj).setData(Boolean.valueOf(z));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.fragment.CommunityEditListFragment");
        }
    }

    public int getDataSize() {
        if (!(this.mFragments.get(this.position) instanceof CommunityEditListFragment)) {
            return 0;
        }
        Object obj = this.mFragments.get(this.position);
        if (obj != null) {
            return ((CommunityEditListFragment) obj).getDataSize();
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.fragment.CommunityEditListFragment");
    }

    private final boolean initNodataStatus() {
        return getDataSize() == 0;
    }

    private final void refreshList(int i) {
        i = this.mFragments.get(i);
        if (i != 0) {
            CommunityEditListFragment communityEditListFragment = (CommunityEditListFragment) i;
            if (communityEditListFragment != null) {
                communityEditListFragment.refreshList();
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.fragment.CommunityEditListFragment");
    }

    public void getTotalNum(int i, int i2) {
        View tabAt = ((SmartTabLayout) _$_findCachedViewById(R.id.st_community_tab)).getTabAt(i);
        if (tabAt != null) {
            TextView textView = (TextView) tabAt;
            String str = (String) this.titles.get(i);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            stringBuilder.append(NumberUtils.formatNumberToW(i2));
            textView.setText(stringBuilder.toString());
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    @Subscriber(tag = "refresh_userInfo")
    public final void refreshUserInfo(int i) {
        if (i == 3 || i == 4 || i == 2) {
            int size = this.mFragments.size();
            for (i = 0; i < size; i++) {
                refreshList(i);
            }
        }
    }

    @Subscriber(tag = "title_edit_change")
    public final void setTitleEditState(int i) {
        if (this.position == i && initNodataStatus() != 0) {
            setStatus(0);
        }
    }

    public void showReviewPosition() {
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.vp_community_tab);
        Intrinsics.checkNotNullExpressionValue(viewPager, "vp_community_tab");
        viewPager.setCurrentItem(this.REVIEW_POSITION);
    }
}
