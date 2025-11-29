package com.seven.movie.community.mvp.p073ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.adapter.NormalFragmentAdapter;
import com.seven.movie.commonres.provider.PayTabProvider;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditContract;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieEditPresenter;
import com.seven.movie.community.p072di.component.DaggerCommunityApplyMovieEditComponent;
import com.seven.movie.community.p072di.module.CommunityApplyMovieEditModule;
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

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010!\u001a\u00020\u0015J\u0006\u0010\"\u001a\u00020\fJ\b\u0010#\u001a\u00020$H\u0014J$\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0010\u0010%\u001a\u00020$2\u0006\u0010-\u001a\u00020\u0015H\u0016J\b\u0010.\u001a\u00020$H\u0016J\u0010\u0010/\u001a\u00020$2\u0006\u0010-\u001a\u00020\u0015H\u0016J\u0010\u00100\u001a\u00020$2\u0006\u00101\u001a\u00020\u0015H\u0007J\u0012\u00102\u001a\u00020$2\b\u00103\u001a\u0004\u0018\u000104H\u0016J\u0016\u00105\u001a\u00020$2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010-\u001a\u00020\u0015J\u000e\u00106\u001a\u00020$2\u0006\u00107\u001a\u00020\fJ\u0006\u00108\u001a\u00020$J\u0010\u00109\u001a\u00020$2\u0006\u0010:\u001a\u00020;H\u0016J\b\u0010<\u001a\u00020$H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006="}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityApplyMovieEditFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/community/mvp/presenter/CommunityApplyMovieEditPresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieEditContract$View;", "()V", "adapter", "Lcom/seven/movie/commonres/adapter/NormalFragmentAdapter;", "getAdapter", "()Lcom/seven/movie/commonres/adapter/NormalFragmentAdapter;", "setAdapter", "(Lcom/seven/movie/commonres/adapter/NormalFragmentAdapter;)V", "isEdit", "", "mFragments", "Ljava/util/ArrayList;", "Landroidx/fragment/app/Fragment;", "getMFragments", "()Ljava/util/ArrayList;", "setMFragments", "(Ljava/util/ArrayList;)V", "position", "", "getPosition", "()I", "setPosition", "(I)V", "titles", "", "", "getTitles", "()Ljava/util/List;", "setTitles", "(Ljava/util/List;)V", "getDataSize", "initNodataStatus", "initTitleBarView", "", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "type", "initWidget", "refreshList", "refreshUserInfo", "status", "setData", "data", "", "setFragment", "setStatus", "isEdit1", "setTable", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showReviewPosition", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.fragment.CommunityApplyMovieEditFragment */
/* loaded from: classes.dex */
public final class CommunityApplyMovieEditFragment extends HLWBaseFragment<CommunityApplyMovieEditPresenter> implements CommunityApplyMovieEditContract.View {
    private HashMap _$_findViewCache;
    @Nullable
    private NormalFragmentAdapter adapter;
    private boolean isEdit;
    @NotNull
    private ArrayList<Fragment> mFragments = new ArrayList<>();
    private int position;
    @NotNull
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
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public CommunityApplyMovieEditFragment() {
        List<String> listOf;
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"尚未结束", "已结束"});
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
    public final ArrayList<Fragment> getMFragments() {
        return this.mFragments;
    }

    public final void setMFragments(@NotNull ArrayList<Fragment> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.mFragments = arrayList;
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
        DaggerCommunityApplyMovieEditComponent.builder().appComponent(appComponent).communityApplyMovieEditModule(new CommunityApplyMovieEditModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C4334R.C4341layout.activity_community_apply_movie_edit, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…e_edit, container, false)");
        return inflate;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
        if (obj != null) {
            this.isEdit = ((Boolean) obj).booleanValue();
            setStatus(this.isEdit);
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityApplyMovieEditContract.View
    public void initView(int i) {
        this.mFragments.clear();
        int size = this.titles.size();
        for (int i2 = 0; i2 < size; i2++) {
            setFragment(i2, i);
        }
        this.adapter = new NormalFragmentAdapter(getChildFragmentManager(), this.mFragments, this.titles);
        ((SmartTabLayout) _$_findCachedViewById(C4334R.C4339id.st_works)).setCustomTabView(new PayTabProvider(C4334R.C4337color.tab_bast_styles_text_color_selector, 15));
        ViewPager vp_works = (ViewPager) _$_findCachedViewById(C4334R.C4339id.vp_works);
        Intrinsics.checkNotNullExpressionValue(vp_works, "vp_works");
        vp_works.setAdapter(this.adapter);
        ViewPager vp_works2 = (ViewPager) _$_findCachedViewById(C4334R.C4339id.vp_works);
        Intrinsics.checkNotNullExpressionValue(vp_works2, "vp_works");
        vp_works2.setOffscreenPageLimit(2);
        ((SmartTabLayout) _$_findCachedViewById(C4334R.C4339id.st_works)).setViewPager((ViewPager) _$_findCachedViewById(C4334R.C4339id.vp_works));
        setTable();
    }

    public final void setFragment(int i, int i2) {
        CommunityApplyMovieEditItemFragment communityApplyMovieEditItemFragment = new CommunityApplyMovieEditItemFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i2);
        bundle.putInt("position", i);
        communityApplyMovieEditItemFragment.setArguments(bundle);
        communityApplyMovieEditItemFragment.setType(i);
        this.mFragments.add(communityApplyMovieEditItemFragment);
    }

    public final void setTable() {
        ((ViewPager) _$_findCachedViewById(C4334R.C4339id.vp_works)).setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.seven.movie.community.mvp.ui.fragment.CommunityApplyMovieEditFragment$setTable$1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                CommunityApplyMovieEditFragment.this.setPosition(i);
                CommunityApplyMovieEditFragment.this.setStatus(false);
                EventBus.getDefault().post(true, EventBusHub.UPLOAD_EDIT);
            }
        });
    }

    public final void setStatus(boolean z) {
        this.isEdit = z;
        if (this.mFragments.get(this.position) instanceof CommunityApplyMovieEditItemFragment) {
            Fragment fragment = this.mFragments.get(this.position);
            if (fragment != null) {
                ((CommunityApplyMovieEditItemFragment) fragment).setData(Boolean.valueOf(z));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.fragment.CommunityApplyMovieEditItemFragment");
        }
    }

    public final int getDataSize() {
        if (!(this.mFragments.get(this.position) instanceof CommunityApplyMovieEditItemFragment)) {
            return 0;
        }
        Fragment fragment = this.mFragments.get(this.position);
        if (fragment != null) {
            return ((CommunityApplyMovieEditItemFragment) fragment).getDataSize();
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.fragment.CommunityApplyMovieEditItemFragment");
    }

    public final boolean initNodataStatus() {
        return getDataSize() == 0;
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityApplyMovieEditContract.View
    public void refreshList(int i) {
        Fragment fragment = this.mFragments.get(i);
        if (fragment != null) {
            CommunityApplyMovieEditItemFragment communityApplyMovieEditItemFragment = (CommunityApplyMovieEditItemFragment) fragment;
            if (communityApplyMovieEditItemFragment != null) {
                communityApplyMovieEditItemFragment.refreshList();
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.fragment.CommunityApplyMovieEditItemFragment");
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityApplyMovieEditContract.View
    public void showReviewPosition() {
        ViewPager vp_works = (ViewPager) _$_findCachedViewById(C4334R.C4339id.vp_works);
        Intrinsics.checkNotNullExpressionValue(vp_works, "vp_works");
        vp_works.setCurrentItem(1);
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
}
