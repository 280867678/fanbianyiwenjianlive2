package com.seven.movie.community.mvp.p073ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.EditorBaseFragment;
import com.seven.movie.commonres.adapter.NormalFragmentAdapter;
import com.seven.movie.commonres.listener.RefreshTotalNumListener;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.contract.CommunityEditContract;
import com.seven.movie.community.mvp.presenter.CommunityEditPresenter;
import com.seven.movie.community.p072di.component.DaggerCommunityEditComponent;
import com.seven.movie.community.p072di.module.CommunityEditModule;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@Route(path = RouterHub.CommunityComponent.COMMUNITY_EDIT_POSTS)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010!\u001a\u00020\u0007H\u0016J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0007H\u0016J\b\u0010&\u001a\u00020\u000fH\u0002J$\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u0010\u0010'\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J\u0010\u0010/\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0007H\u0002J\u0010\u00100\u001a\u00020#2\u0006\u00101\u001a\u00020\u0007H\u0007J\u0012\u00102\u001a\u00020#2\b\u00103\u001a\u0004\u0018\u000104H\u0016J\u0010\u00105\u001a\u00020#2\u0006\u00106\u001a\u00020\u000fH\u0016J\b\u00107\u001a\u00020#H\u0002J\u0010\u00108\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0007H\u0007J\u0010\u00109\u001a\u00020#2\u0006\u0010:\u001a\u00020;H\u0016J\b\u0010<\u001a\u00020#H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016¨\u0006="}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityEditFragment;", "Lcom/seven/movie/common/base/EditorBaseFragment;", "Lcom/seven/movie/community/mvp/presenter/CommunityEditPresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityEditContract$View;", "Lcom/seven/movie/commonres/listener/RefreshTotalNumListener;", "()V", "REVIEW_POSITION", "", "adapter", "Lcom/seven/movie/commonres/adapter/NormalFragmentAdapter;", "getAdapter", "()Lcom/seven/movie/commonres/adapter/NormalFragmentAdapter;", "setAdapter", "(Lcom/seven/movie/commonres/adapter/NormalFragmentAdapter;)V", "isEdit", "", "mFragments", "", "Landroidx/fragment/app/Fragment;", "getMFragments", "()Ljava/util/List;", "setMFragments", "(Ljava/util/List;)V", "position", "getPosition", "()I", "setPosition", "(I)V", "titles", "", "", "getTitles", "setTitles", "getDataSize", "getTotalNum", "", "type", "num", "initNodataStatus", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "refreshList", "refreshUserInfo", "status", "setData", "data", "", "setStatus", "isEdit1", "setTable", "setTitleEditState", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showReviewPosition", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.fragment.CommunityEditFragment */
/* loaded from: classes.dex */
public final class CommunityEditFragment extends EditorBaseFragment<CommunityEditPresenter> implements CommunityEditContract.View, RefreshTotalNumListener {
    private HashMap _$_findViewCache;
    @Nullable
    private NormalFragmentAdapter adapter;
    private boolean isEdit;
    private int position;
    @NotNull
    private List<String> titles;
    private final int REVIEW_POSITION = 1;
    @NotNull
    private List<Fragment> mFragments = new ArrayList();

    @Override // com.seven.movie.common.base.EditorBaseFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.seven.movie.common.base.EditorBaseFragment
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

    @Override // com.seven.movie.common.base.EditorBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public CommunityEditFragment() {
        List<String> listOf;
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"上架", "审核", "下架"});
        this.titles = listOf;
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

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCommunityEditComponent.builder().appComponent(appComponent).communityEditModule(new CommunityEditModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C4334R.C4341layout.fragment_community_edit, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…y_edit, container, false)");
        return inflate;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
        if (obj != null) {
            this.isEdit = ((Boolean) obj).booleanValue();
            setStatus(this.isEdit);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityEditContract.View
    public void initView(int i) {
        this.mFragments.clear();
        int size = this.titles.size();
        int i2 = 0;
        while (i2 < size) {
            CommunityEditListFragment communityEditListFragment = new CommunityEditListFragment();
            Bundle bundle = new Bundle();
            i2++;
            bundle.putInt(EventBusHub.Community.POSTS_STATE, i2);
            communityEditListFragment.setArguments(bundle);
            communityEditListFragment.setRefreshListener(this);
            this.mFragments.add(communityEditListFragment);
        }
        this.adapter = new NormalFragmentAdapter(getChildFragmentManager(), this.mFragments, this.titles);
        ViewPager vp_community_tab = (ViewPager) _$_findCachedViewById(C4334R.C4339id.vp_community_tab);
        Intrinsics.checkNotNullExpressionValue(vp_community_tab, "vp_community_tab");
        vp_community_tab.setAdapter(this.adapter);
        ViewPager vp_community_tab2 = (ViewPager) _$_findCachedViewById(C4334R.C4339id.vp_community_tab);
        Intrinsics.checkNotNullExpressionValue(vp_community_tab2, "vp_community_tab");
        vp_community_tab2.setOffscreenPageLimit(3);
        ((SmartTabLayout) _$_findCachedViewById(C4334R.C4339id.st_community_tab)).setViewPager((ViewPager) _$_findCachedViewById(C4334R.C4339id.vp_community_tab));
        ViewPager vp_community_tab3 = (ViewPager) _$_findCachedViewById(C4334R.C4339id.vp_community_tab);
        Intrinsics.checkNotNullExpressionValue(vp_community_tab3, "vp_community_tab");
        vp_community_tab3.setCurrentItem(i);
        this.position = i;
        setTable();
    }

    private final void setTable() {
        ((SmartTabLayout) _$_findCachedViewById(C4334R.C4339id.st_community_tab)).setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.seven.movie.community.mvp.ui.fragment.CommunityEditFragment$setTable$1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                CommunityEditFragment.this.setPosition(i);
                CommunityEditFragment.this.setStatus(false);
                EventBus.getDefault().post(true, EventBusHub.UPLOAD_EDIT);
            }
        });
    }

    @Override // com.seven.movie.common.base.EditorBaseFragment
    public void setStatus(boolean z) {
        this.isEdit = z;
        if (this.mFragments.get(this.position) instanceof CommunityEditListFragment) {
            Fragment fragment = this.mFragments.get(this.position);
            if (fragment != null) {
                ((CommunityEditListFragment) fragment).setData(Boolean.valueOf(z));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.fragment.CommunityEditListFragment");
        }
    }

    @Override // com.seven.movie.common.base.EditorBaseFragment
    public int getDataSize() {
        if (!(this.mFragments.get(this.position) instanceof CommunityEditListFragment)) {
            return 0;
        }
        Fragment fragment = this.mFragments.get(this.position);
        if (fragment != null) {
            return ((CommunityEditListFragment) fragment).getDataSize();
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.fragment.CommunityEditListFragment");
    }

    private final boolean initNodataStatus() {
        return getDataSize() == 0;
    }

    private final void refreshList(int i) {
        Fragment fragment = this.mFragments.get(i);
        if (fragment != null) {
            CommunityEditListFragment communityEditListFragment = (CommunityEditListFragment) fragment;
            if (communityEditListFragment != null) {
                communityEditListFragment.refreshList();
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.fragment.CommunityEditListFragment");
    }

    @Override // com.seven.movie.commonres.listener.RefreshTotalNumListener
    public void getTotalNum(int i, int i2) {
        View tabAt = ((SmartTabLayout) _$_findCachedViewById(C4334R.C4339id.st_community_tab)).getTabAt(i);
        if (tabAt != null) {
            ((TextView) tabAt).setText(this.titles.get(i) + ConstantUtils.PLACEHOLDER_STR_ONE + NumberUtils.formatNumberToW(i2));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    @Subscriber(tag = EventBusHub.REFRESH_USERINFO)
    public final void refreshUserInfo(int i) {
        if (i == 3 || i == 4 || i == 2) {
            int size = this.mFragments.size();
            for (int i2 = 0; i2 < size; i2++) {
                refreshList(i2);
            }
        }
    }

    @Subscriber(tag = EventBusHub.TITLE_EDIT_CHANGE)
    public final void setTitleEditState(int i) {
        if (this.position == i && initNodataStatus()) {
            setStatus(false);
        }
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityEditContract.View
    public void showReviewPosition() {
        ViewPager vp_community_tab = (ViewPager) _$_findCachedViewById(C4334R.C4339id.vp_community_tab);
        Intrinsics.checkNotNullExpressionValue(vp_community_tab, "vp_community_tab");
        vp_community_tab.setCurrentItem(this.REVIEW_POSITION);
    }
}
