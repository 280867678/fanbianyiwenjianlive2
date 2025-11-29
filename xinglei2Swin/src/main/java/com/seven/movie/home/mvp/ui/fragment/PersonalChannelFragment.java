package com.seven.movie.home.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.home.R;
import com.seven.movie.home.di.component.DaggerPersonalChannelComponent;
import com.seven.movie.home.di.module.PersonalChannelModule;
import com.seven.movie.home.mvp.contract.PersonalChannelContract$View;
import com.seven.movie.home.mvp.presenter.PersonalChannelPresenter;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0014J$\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000bH\u0016J\b\u0010\u0016\u001a\u00020\u000bH\u0016J&\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!H\u0016¨\u0006\""}, d2 = {"Lcom/seven/movie/home/mvp/ui/fragment/PersonalChannelFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/home/mvp/presenter/PersonalChannelPresenter;", "Lcom/seven/movie/home/mvp/contract/PersonalChannelContract$View;", "()V", "asActivity", "", "getChannelMoreView", "Landroidx/recyclerview/widget/RecyclerView;", "getChannelView", "initOnClick", "", "initTitleBarView", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "killMyself", "onCreateView", "setData", "data", "", "setEditText", "text", "", "setResetText", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/home/PersonalChannelFragment")
public final class PersonalChannelFragment extends HLWBaseFragment<PersonalChannelPresenter> implements PersonalChannelContract$View {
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

    protected boolean asActivity() {
        return true;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public void setData(@Nullable Object obj) {
    }

    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerPersonalChannelComponent.builder().appComponent(appComponent).personalChannelModule(new PersonalChannelModule(this)).build().inject(this);
    }

    @NotNull
    public View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.fragment_personalchannel, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…hannel, container, false)");
        return layoutInflater;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = super.onCreateView(layoutInflater, viewGroup, bundle);
        viewGroup = this.contentLayout;
        bundle = getActivity();
        Intrinsics.checkNotNull(bundle);
        viewGroup.setBackgroundColor(ContextCompat.getColor(bundle, R.color.public_white));
        return layoutInflater;
    }

    public void initWidget() {
        super.initWidget();
        initOnClick();
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("个性化频道");
        this.mTitleBarView.chooseWhiteTheme();
        this.mImmersionProxy.statusBarDarkFont();
    }

    @NotNull
    public RecyclerView getChannelView() {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_my_channel);
        Intrinsics.checkNotNullExpressionValue(recyclerView, "rv_my_channel");
        return recyclerView;
    }

    @NotNull
    public RecyclerView getChannelMoreView() {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_channel_more);
        Intrinsics.checkNotNullExpressionValue(recyclerView, "rv_channel_more");
        return recyclerView;
    }

    public void setEditText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_edit);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_edit");
        textView.setText(str);
    }

    public void setResetText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_reduction);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_reduction");
        textView.setText(str);
    }

    private final void initOnClick() {
        ((TextView) _$_findCachedViewById(R.id.tv_reduction)).setOnClickListener(new PersonalChannelFragment$initOnClick$1(this));
        ((TextView) _$_findCachedViewById(R.id.tv_edit)).setOnClickListener(new PersonalChannelFragment$initOnClick$2(this));
    }

    public void killMyself() {
        onLeftTitleClick();
    }
}
