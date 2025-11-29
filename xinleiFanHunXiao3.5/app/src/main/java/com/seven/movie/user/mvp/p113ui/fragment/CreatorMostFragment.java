package com.seven.movie.user.mvp.p113ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.loading.LoadingView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.user.bean.CreatorRankInfop;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.adapter.UserMostListAdapter;
import com.seven.movie.user.mvp.contract.CreatorMostContract;
import com.seven.movie.user.mvp.presenter.CreatorMostPresenter;
import com.seven.movie.user.p112di.component.DaggerCreatorMostComponent;
import com.seven.movie.user.p112di.module.CreatorMostModule;
import com.seven.movie.user.widget.CreatorMostHeadView;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.UserComponent.USER_RANK_LIST)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0011\u001a\u00020\fH\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0012\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J$\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0013H\u0016J\u0012\u0010 \u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0016\u0010 \u001a\u00020\u00132\f\u0010!\u001a\b\u0012\u0004\u0012\u00020$0#H\u0016J\u001e\u0010%\u001a\u00020\u00132\f\u0010!\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\u00132\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020\u0013H\u0002J\b\u0010-\u001a\u00020\u0013H\u0016J\b\u0010.\u001a\u00020\u0013H\u0016J\b\u0010/\u001a\u00020\u0013H\u0016J\u0010\u00100\u001a\u00020\u00132\u0006\u0010'\u001a\u00020(H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u00061"}, m104d2 = {"Lcom/seven/movie/user/mvp/ui/fragment/CreatorMostFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/user/mvp/presenter/CreatorMostPresenter;", "Lcom/seven/movie/user/mvp/contract/CreatorMostContract$View;", "()V", "lv_loading", "Lcom/seven/movie/commonres/loading/LoadingView;", "rl_empty", "Landroid/widget/RelativeLayout;", "rl_error", "rl_loading", "tv_btn_empty", "Landroid/widget/TextView;", "tv_btn_error", "tv_empty", "userMostListAdapter", "Lcom/seven/movie/user/mvp/adapter/UserMostListAdapter;", "getFooterView", "initId", "", "initRecyclerView", "rankType", "", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "setData", "data", "", "", "Lcom/seven/movie/commonservice/user/bean/CreatorRankInfop;", "setHeaderData", "setRankNum", "num", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showData", "showEmptyView", "showErrorView", "showLoadingView", "showOnlyTextNum", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.user.mvp.ui.fragment.CreatorMostFragment */
/* loaded from: classes6.dex */
public final class CreatorMostFragment extends HLWBaseFragment<CreatorMostPresenter> implements CreatorMostContract.View {
    private HashMap _$_findViewCache;
    private LoadingView lv_loading;
    private RelativeLayout rl_empty;
    private RelativeLayout rl_error;
    private RelativeLayout rl_loading;
    private TextView tv_btn_empty;
    private TextView tv_btn_error;
    private TextView tv_empty;
    private UserMostListAdapter userMostListAdapter;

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

    public static final /* synthetic */ CreatorMostPresenter access$getMPresenter$p(CreatorMostFragment creatorMostFragment) {
        return (CreatorMostPresenter) creatorMostFragment.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCreatorMostComponent.builder().appComponent(appComponent).creatorMostModule(new CreatorMostModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C5753R.C5760layout.fragment_creator_most, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…r_most, container, false)");
        return inflate;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        initId();
    }

    private final void initId() {
        View findViewById = findViewById(C5753R.C5758id.rl_empty);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.rl_empty)");
        this.rl_empty = (RelativeLayout) findViewById;
        View findViewById2 = findViewById(C5753R.C5758id.rl_error);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(R.id.rl_error)");
        this.rl_error = (RelativeLayout) findViewById2;
        View findViewById3 = findViewById(C5753R.C5758id.rl_loading);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(R.id.rl_loading)");
        this.rl_loading = (RelativeLayout) findViewById3;
        View findViewById4 = findViewById(C5753R.C5758id.tv_empty);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(R.id.tv_empty)");
        this.tv_empty = (TextView) findViewById4;
        View findViewById5 = findViewById(C5753R.C5758id.tv_btn_empty);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(R.id.tv_btn_empty)");
        this.tv_btn_empty = (TextView) findViewById5;
        View findViewById6 = findViewById(C5753R.C5758id.tv_btn_error);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(R.id.tv_btn_error)");
        this.tv_btn_error = (TextView) findViewById6;
        View findViewById7 = findViewById(C5753R.C5758id.lv_loading);
        Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(R.id.lv_loading)");
        this.lv_loading = (LoadingView) findViewById7;
    }

    @Override // com.seven.movie.user.mvp.contract.CreatorMostContract.View
    public void showOnlyTextNum(int i) {
        showData();
        TextView tv_text = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_text);
        Intrinsics.checkNotNullExpressionValue(tv_text, "tv_text");
        tv_text.setVisibility(0);
        RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
        rv_list.setVisibility(8);
        TextView tv_text2 = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_text);
        Intrinsics.checkNotNullExpressionValue(tv_text2, "tv_text");
        tv_text2.setText("当前排行榜人数只有" + i + (char) 20154);
    }

    @Override // com.seven.movie.user.mvp.contract.CreatorMostContract.View
    public void setHeaderData(@NotNull List<CreatorRankInfop> data, @NotNull String rankType) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(rankType, "rankType");
        CreatorMostHeadView cmhv_head = (CreatorMostHeadView) _$_findCachedViewById(C5753R.C5758id.cmhv_head);
        Intrinsics.checkNotNullExpressionValue(cmhv_head, "cmhv_head");
        cmhv_head.setVisibility(0);
        showData();
        ((CreatorMostHeadView) _$_findCachedViewById(C5753R.C5758id.cmhv_head)).setData(data, rankType);
    }

    @Override // com.seven.movie.user.mvp.contract.CreatorMostContract.View
    public void setData(@NotNull List<CreatorRankInfop> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        TextView tv_text = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_text);
        Intrinsics.checkNotNullExpressionValue(tv_text, "tv_text");
        tv_text.setVisibility(8);
        RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
        rv_list.setVisibility(0);
        UserMostListAdapter userMostListAdapter = this.userMostListAdapter;
        if (userMostListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userMostListAdapter");
        }
        userMostListAdapter.setNewData(data);
    }

    @Override // com.seven.movie.user.mvp.contract.CreatorMostContract.View
    public void initRecyclerView(@Nullable String str) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
        rv_list.setLayoutManager(linearLayoutManager);
        this.userMostListAdapter = new UserMostListAdapter();
        UserMostListAdapter userMostListAdapter = this.userMostListAdapter;
        if (userMostListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userMostListAdapter");
        }
        userMostListAdapter.bindToRecyclerView((RecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_list));
        UserMostListAdapter userMostListAdapter2 = this.userMostListAdapter;
        if (userMostListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userMostListAdapter");
        }
        if (str == null) {
            str = ApiConstant.CREATOR_RANK_TYPE.MAKE_MONEY;
        }
        userMostListAdapter2.setRankType(str);
        RecyclerView rv_list2 = (RecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list2, "rv_list");
        UserMostListAdapter userMostListAdapter3 = this.userMostListAdapter;
        if (userMostListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userMostListAdapter");
        }
        rv_list2.setAdapter(userMostListAdapter3);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showEmptyView() {
        RelativeLayout relativeLayout = this.rl_empty;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_empty");
        }
        relativeLayout.setVisibility(0);
        RelativeLayout relativeLayout2 = this.rl_error;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_error");
        }
        relativeLayout2.setVisibility(8);
        RelativeLayout relativeLayout3 = this.rl_loading;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_loading");
        }
        relativeLayout3.setVisibility(8);
        TextView tv_text = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_text);
        Intrinsics.checkNotNullExpressionValue(tv_text, "tv_text");
        tv_text.setVisibility(8);
        RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
        rv_list.setVisibility(8);
        CreatorMostHeadView cmhv_head = (CreatorMostHeadView) _$_findCachedViewById(C5753R.C5758id.cmhv_head);
        Intrinsics.checkNotNullExpressionValue(cmhv_head, "cmhv_head");
        cmhv_head.setVisibility(8);
        TextView textView = this.tv_empty;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_empty");
        }
        textView.setText("还没有排行数据");
        TextView textView2 = this.tv_btn_empty;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_btn_empty");
        }
        textView2.setVisibility(8);
        LoadingView loadingView = this.lv_loading;
        if (loadingView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lv_loading");
        }
        loadingView.showLoading(false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showErrorView() {
        RelativeLayout relativeLayout = this.rl_empty;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_empty");
        }
        relativeLayout.setVisibility(8);
        RelativeLayout relativeLayout2 = this.rl_error;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_error");
        }
        relativeLayout2.setVisibility(0);
        RelativeLayout relativeLayout3 = this.rl_loading;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_loading");
        }
        relativeLayout3.setVisibility(8);
        TextView tv_text = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_text);
        Intrinsics.checkNotNullExpressionValue(tv_text, "tv_text");
        tv_text.setVisibility(8);
        RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
        rv_list.setVisibility(8);
        CreatorMostHeadView cmhv_head = (CreatorMostHeadView) _$_findCachedViewById(C5753R.C5758id.cmhv_head);
        Intrinsics.checkNotNullExpressionValue(cmhv_head, "cmhv_head");
        cmhv_head.setVisibility(8);
        LoadingView loadingView = this.lv_loading;
        if (loadingView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lv_loading");
        }
        loadingView.showLoading(false);
        TextView textView = this.tv_btn_error;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_btn_error");
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.fragment.CreatorMostFragment$showErrorView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreatorMostPresenter access$getMPresenter$p = CreatorMostFragment.access$getMPresenter$p(CreatorMostFragment.this);
                Intrinsics.checkNotNull(access$getMPresenter$p);
                access$getMPresenter$p.createCenterRank();
            }
        });
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showLoadingView() {
        RelativeLayout relativeLayout = this.rl_empty;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_empty");
        }
        relativeLayout.setVisibility(8);
        RelativeLayout relativeLayout2 = this.rl_error;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_error");
        }
        relativeLayout2.setVisibility(8);
        RelativeLayout relativeLayout3 = this.rl_loading;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_loading");
        }
        relativeLayout3.setVisibility(0);
        TextView tv_text = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_text);
        Intrinsics.checkNotNullExpressionValue(tv_text, "tv_text");
        tv_text.setVisibility(8);
        RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
        rv_list.setVisibility(8);
        CreatorMostHeadView cmhv_head = (CreatorMostHeadView) _$_findCachedViewById(C5753R.C5758id.cmhv_head);
        Intrinsics.checkNotNullExpressionValue(cmhv_head, "cmhv_head");
        cmhv_head.setVisibility(8);
        LoadingView loadingView = this.lv_loading;
        if (loadingView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lv_loading");
        }
        loadingView.showLoading(true);
    }

    private final void showData() {
        RelativeLayout relativeLayout = this.rl_empty;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_empty");
        }
        relativeLayout.setVisibility(8);
        RelativeLayout relativeLayout2 = this.rl_error;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_error");
        }
        relativeLayout2.setVisibility(8);
        RelativeLayout relativeLayout3 = this.rl_loading;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_loading");
        }
        relativeLayout3.setVisibility(8);
        LoadingView loadingView = this.lv_loading;
        if (loadingView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lv_loading");
        }
        loadingView.showLoading(false);
    }

    @Override // com.seven.movie.user.mvp.contract.CreatorMostContract.View
    public void setRankNum(int i) {
        TextView footerView = getFooterView();
        footerView.setText("当前排行榜人数只有" + i + (char) 20154);
        UserMostListAdapter userMostListAdapter = this.userMostListAdapter;
        if (userMostListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userMostListAdapter");
        }
        userMostListAdapter.addFooterView(footerView);
    }

    private final TextView getFooterView() {
        TextView textView = new TextView(getActivity());
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        textView.setTextColor(ContextCompat.getColor(activity, C5753R.C5756color.color_999));
        textView.setTextSize(2, 12.0f);
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2);
        textView.setBackgroundColor(ContextCompat.getColor(activity2, C5753R.C5756color.bg_color));
        FragmentActivity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) DeviceUtils.dpToPixel(activity3, 60.0f)));
        textView.setGravity(17);
        return textView;
    }
}
