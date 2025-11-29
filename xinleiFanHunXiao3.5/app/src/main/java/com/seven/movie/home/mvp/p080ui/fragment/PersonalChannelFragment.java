package com.seven.movie.home.mvp.p080ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.home.C4541R;
import com.seven.movie.home.mvp.contract.PersonalChannelContract;
import com.seven.movie.home.mvp.presenter.PersonalChannelPresenter;
import com.seven.movie.home.p079di.component.DaggerPersonalChannelComponent;
import com.seven.movie.home.p079di.module.PersonalChannelModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.HomeComponent.HOME_GROUP_CHANNEL_FRAGMENT)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0014J$\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000bH\u0016J\b\u0010\u0016\u001a\u00020\u000bH\u0016J&\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!H\u0016¨\u0006\""}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/fragment/PersonalChannelFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/home/mvp/presenter/PersonalChannelPresenter;", "Lcom/seven/movie/home/mvp/contract/PersonalChannelContract$View;", "()V", "asActivity", "", "getChannelMoreView", "Landroidx/recyclerview/widget/RecyclerView;", "getChannelView", "initOnClick", "", "initTitleBarView", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "killMyself", "onCreateView", "setData", "data", "", "setEditText", "text", "", "setResetText", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.fragment.PersonalChannelFragment */
/* loaded from: classes12.dex */
public final class PersonalChannelFragment extends HLWBaseFragment<PersonalChannelPresenter> implements PersonalChannelContract.View {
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

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean asActivity() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static final /* synthetic */ PersonalChannelPresenter access$getMPresenter$p(PersonalChannelFragment personalChannelFragment) {
        return (PersonalChannelPresenter) personalChannelFragment.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerPersonalChannelComponent.builder().appComponent(appComponent).personalChannelModule(new PersonalChannelModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C4541R.C4548layout.fragment_personalchannel, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…hannel, container, false)");
        return inflate;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View onCreateView = super.onCreateView(inflater, viewGroup, bundle);
        View view = this.contentLayout;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        view.setBackgroundColor(ContextCompat.getColor(activity, C4541R.C4544color.public_white));
        return onCreateView;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        initOnClick();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("个性化频道");
        this.mTitleBarView.chooseWhiteTheme();
        this.mImmersionProxy.statusBarDarkFont();
    }

    @Override // com.seven.movie.home.mvp.contract.PersonalChannelContract.View
    @NotNull
    public RecyclerView getChannelView() {
        RecyclerView rv_my_channel = (RecyclerView) _$_findCachedViewById(C4541R.C4546id.rv_my_channel);
        Intrinsics.checkNotNullExpressionValue(rv_my_channel, "rv_my_channel");
        return rv_my_channel;
    }

    @Override // com.seven.movie.home.mvp.contract.PersonalChannelContract.View
    @NotNull
    public RecyclerView getChannelMoreView() {
        RecyclerView rv_channel_more = (RecyclerView) _$_findCachedViewById(C4541R.C4546id.rv_channel_more);
        Intrinsics.checkNotNullExpressionValue(rv_channel_more, "rv_channel_more");
        return rv_channel_more;
    }

    @Override // com.seven.movie.home.mvp.contract.PersonalChannelContract.View
    public void setEditText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView tv_edit = (TextView) _$_findCachedViewById(C4541R.C4546id.tv_edit);
        Intrinsics.checkNotNullExpressionValue(tv_edit, "tv_edit");
        tv_edit.setText(text);
    }

    @Override // com.seven.movie.home.mvp.contract.PersonalChannelContract.View
    public void setResetText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView tv_reduction = (TextView) _$_findCachedViewById(C4541R.C4546id.tv_reduction);
        Intrinsics.checkNotNullExpressionValue(tv_reduction, "tv_reduction");
        tv_reduction.setText(text);
    }

    private final void initOnClick() {
        ((TextView) _$_findCachedViewById(C4541R.C4546id.tv_reduction)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.home.mvp.ui.fragment.PersonalChannelFragment$initOnClick$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PersonalChannelPresenter access$getMPresenter$p = PersonalChannelFragment.access$getMPresenter$p(PersonalChannelFragment.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.setResetData();
                }
            }
        });
        ((TextView) _$_findCachedViewById(C4541R.C4546id.tv_edit)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.home.mvp.ui.fragment.PersonalChannelFragment$initOnClick$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PersonalChannelPresenter access$getMPresenter$p = PersonalChannelFragment.access$getMPresenter$p(PersonalChannelFragment.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.setEdit();
                }
            }
        });
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void killMyself() {
        onLeftTitleClick();
    }
}
