package com.seven.movie.community.mvp.p073ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.contract.CommunityTagPageContract;
import com.seven.movie.community.mvp.p073ui.widget.CommunityPageView;
import com.seven.movie.community.mvp.presenter.CommunityTagPagePresenter;
import com.seven.movie.community.p072di.component.DaggerCommunityTagPageComponent;
import com.seven.movie.community.p072di.module.CommunityTagPageModule;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import me.jessyan.autosize.internal.CancelAdapt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0005J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u000fH\u0016¨\u0006\u0018"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityTagPageFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/community/mvp/presenter/CommunityTagPagePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityTagPageContract$View;", "Lme/jessyan/autosize/internal/CancelAdapt;", "()V", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "", "setData", "data", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showDefaultView", "Companion", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.fragment.CommunityTagPageFragment */
/* loaded from: classes11.dex */
public final class CommunityTagPageFragment extends HLWBaseFragment<CommunityTagPagePresenter> implements CommunityTagPageContract.View, CancelAdapt {
    public static final Companion Companion = new Companion(null);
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

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showDefaultView() {
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityTagPageFragment$Companion;", "", "()V", "newInstance", "Lcom/seven/movie/community/mvp/ui/fragment/CommunityTagPageFragment;", ConstantUtils.TAB_TAG_ID, "", "tagType", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.community.mvp.ui.fragment.CommunityTagPageFragment$Companion */
    /* loaded from: classes11.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CommunityTagPageFragment newInstance(int i, int i2) {
            CommunityTagPageFragment communityTagPageFragment = new CommunityTagPageFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(CommunityTagPagePresenter.TAG_ID, i);
            bundle.putInt(CommunityTagPagePresenter.TAG_TYPE, i2);
            Unit unit = Unit.INSTANCE;
            communityTagPageFragment.setArguments(bundle);
            return communityTagPageFragment;
        }
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCommunityTagPageComponent.builder().appComponent(appComponent).communityTagPageModule(new CommunityTagPageModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C4334R.C4341layout.fragment_community_tag_page, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…g_page, container, false)");
        return inflate;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        Bundle it2 = getArguments();
        if (it2 != null) {
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            ((CommunityPageView) _$_findCachedViewById(C4334R.C4339id.cpv_community_tag_page_view)).initData(it2, 1);
        }
    }
}
