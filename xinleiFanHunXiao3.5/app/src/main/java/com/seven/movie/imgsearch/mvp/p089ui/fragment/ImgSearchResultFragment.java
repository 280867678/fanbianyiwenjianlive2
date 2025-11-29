package com.seven.movie.imgsearch.mvp.p089ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.imgsearch.C4651R;
import com.seven.movie.imgsearch.mvp.contract.ImgSearchResultContract;
import com.seven.movie.imgsearch.mvp.presenter.ImgSearchResultPresenter;
import com.seven.movie.imgsearch.p088di.component.DaggerImgSearchResultComponent;
import com.seven.movie.imgsearch.p088di.module.ImgSearchResultModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.SearchComponent.IMG_SEARCH_RESULT_FRAGMENT)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0014J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\u0012\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\b\u0010\u0018\u001a\u00020\u0006H\u0016¨\u0006\u001a"}, m104d2 = {"Lcom/seven/movie/imgsearch/mvp/ui/fragment/ImgSearchResultFragment;", "Lcom/seven/movie/common/base/HLWBasePageFragment;", "Lcom/seven/movie/imgsearch/mvp/presenter/ImgSearchResultPresenter;", "Lcom/seven/movie/imgsearch/mvp/contract/ImgSearchResultContract$View;", "()V", "hiddenLoading", "", "initLoadingStatusViewIfNeed", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "setData", "data", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showEmptyView", "showErrorView", "Companion", "module_img_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.imgsearch.mvp.ui.fragment.ImgSearchResultFragment */
/* loaded from: classes13.dex */
public final class ImgSearchResultFragment extends HLWBasePageFragment<ImgSearchResultPresenter> implements ImgSearchResultContract.View {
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

    public static final /* synthetic */ ImgSearchResultPresenter access$getMPresenter$p(ImgSearchResultFragment imgSearchResultFragment) {
        return (ImgSearchResultPresenter) imgSearchResultFragment.mPresenter;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/imgsearch/mvp/ui/fragment/ImgSearchResultFragment$Companion;", "", "()V", "newInstance", "Lcom/seven/movie/imgsearch/mvp/ui/fragment/ImgSearchResultFragment;", "module_img_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.imgsearch.mvp.ui.fragment.ImgSearchResultFragment$Companion */
    /* loaded from: classes13.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ImgSearchResultFragment newInstance() {
            return new ImgSearchResultFragment();
        }
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerImgSearchResultComponent.builder().appComponent(appComponent).imgSearchResultModule(new ImgSearchResultModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C4651R.C4658layout.fragment_img_search_result, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…result, container, false)");
        return inflate;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        Gloading.C4088Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.withData(new LoadEntity("看官，未搜索到相关影片，请重新尝试！"));
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        TextView tv_img_search_javdb = (TextView) _$_findCachedViewById(C4651R.C4656id.tv_img_search_javdb);
        Intrinsics.checkNotNullExpressionValue(tv_img_search_javdb, "tv_img_search_javdb");
        TextPaint paint = tv_img_search_javdb.getPaint();
        Intrinsics.checkNotNullExpressionValue(paint, "tv_img_search_javdb.paint");
        paint.setFlags(8);
        ((TextView) _$_findCachedViewById(C4651R.C4656id.tv_img_search_javdb)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.imgsearch.mvp.ui.fragment.ImgSearchResultFragment$initWidget$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImgSearchResultPresenter access$getMPresenter$p = ImgSearchResultFragment.access$getMPresenter$p(ImgSearchResultFragment.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.openActorWebView();
                }
            }
        });
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showEmptyView() {
        super.showEmptyView();
        TextView tv_img_search_title = (TextView) _$_findCachedViewById(C4651R.C4656id.tv_img_search_title);
        Intrinsics.checkNotNullExpressionValue(tv_img_search_title, "tv_img_search_title");
        tv_img_search_title.setVisibility(8);
        LinearLayout ll_img_search_tail = (LinearLayout) _$_findCachedViewById(C4651R.C4656id.ll_img_search_tail);
        Intrinsics.checkNotNullExpressionValue(ll_img_search_tail, "ll_img_search_tail");
        ll_img_search_tail.setVisibility(0);
        LinearLayout ll_img_search_tail2 = (LinearLayout) _$_findCachedViewById(C4651R.C4656id.ll_img_search_tail);
        Intrinsics.checkNotNullExpressionValue(ll_img_search_tail2, "ll_img_search_tail");
        ViewGroup.LayoutParams layoutParams = ll_img_search_tail2.getLayoutParams();
        if (layoutParams != null) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(3, C4651R.C4656id.view_img_search_center);
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            layoutParams2.topMargin = ArmsUtils.dip2px(context, 80.0f);
            LinearLayout ll_img_search_tail3 = (LinearLayout) _$_findCachedViewById(C4651R.C4656id.ll_img_search_tail);
            Intrinsics.checkNotNullExpressionValue(ll_img_search_tail3, "ll_img_search_tail");
            ll_img_search_tail3.setLayoutParams(layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void hiddenLoading() {
        super.hiddenLoading();
        TextView tv_img_search_title = (TextView) _$_findCachedViewById(C4651R.C4656id.tv_img_search_title);
        Intrinsics.checkNotNullExpressionValue(tv_img_search_title, "tv_img_search_title");
        tv_img_search_title.setVisibility(0);
        LinearLayout ll_img_search_tail = (LinearLayout) _$_findCachedViewById(C4651R.C4656id.ll_img_search_tail);
        Intrinsics.checkNotNullExpressionValue(ll_img_search_tail, "ll_img_search_tail");
        ll_img_search_tail.setVisibility(0);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showErrorView() {
        super.showErrorView();
        TextView tv_img_search_title = (TextView) _$_findCachedViewById(C4651R.C4656id.tv_img_search_title);
        Intrinsics.checkNotNullExpressionValue(tv_img_search_title, "tv_img_search_title");
        tv_img_search_title.setVisibility(8);
        LinearLayout ll_img_search_tail = (LinearLayout) _$_findCachedViewById(C4651R.C4656id.ll_img_search_tail);
        Intrinsics.checkNotNullExpressionValue(ll_img_search_tail, "ll_img_search_tail");
        ll_img_search_tail.setVisibility(8);
    }
}
