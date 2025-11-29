package com.seven.movie.imgsearch.mvp.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.loading.Gloading.Holder;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.imgsearch.R;
import com.seven.movie.imgsearch.di.component.DaggerImgSearchResultComponent;
import com.seven.movie.imgsearch.di.module.ImgSearchResultModule;
import com.seven.movie.imgsearch.mvp.contract.ImgSearchResultContract$View;
import com.seven.movie.imgsearch.mvp.presenter.ImgSearchResultPresenter;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/img/search/ImgSearchResultFragment")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0014J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\u0012\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\b\u0010\u0018\u001a\u00020\u0006H\u0016¨\u0006\u001a"}, d2 = {"Lcom/seven/movie/imgsearch/mvp/ui/fragment/ImgSearchResultFragment;", "Lcom/seven/movie/common/base/HLWBasePageFragment;", "Lcom/seven/movie/imgsearch/mvp/presenter/ImgSearchResultPresenter;", "Lcom/seven/movie/imgsearch/mvp/contract/ImgSearchResultContract$View;", "()V", "hiddenLoading", "", "initLoadingStatusViewIfNeed", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "setData", "data", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showEmptyView", "showErrorView", "Companion", "module_img_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ImgSearchResultFragment extends HLWBasePageFragment<ImgSearchResultPresenter> implements ImgSearchResultContract$View {
    public static final ImgSearchResultFragment$Companion Companion = new ImgSearchResultFragment$Companion(null);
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

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public void setData(@Nullable Object obj) {
    }

    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerImgSearchResultComponent.builder().appComponent(appComponent).imgSearchResultModule(new ImgSearchResultModule(this)).build().inject(this);
    }

    @NotNull
    public View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.fragment_img_search_result, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…result, container, false)");
        return layoutInflater;
    }

    protected void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.withData(new LoadEntity("看官，未搜索到相关影片，请重新尝试！"));
        }
    }

    public void initWidget() {
        super.initWidget();
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_img_search_javdb);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_img_search_javdb");
        TextPaint paint = textView.getPaint();
        Intrinsics.checkNotNullExpressionValue(paint, "tv_img_search_javdb.paint");
        paint.setFlags(8);
        ((TextView) _$_findCachedViewById(R.id.tv_img_search_javdb)).setOnClickListener(new ImgSearchResultFragment$initWidget$1(this));
    }

    public void showEmptyView() {
        super.showEmptyView();
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_img_search_title);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_img_search_title");
        textView.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_img_search_tail);
        String str = "ll_img_search_tail";
        Intrinsics.checkNotNullExpressionValue(linearLayout, str);
        linearLayout.setVisibility(0);
        linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_img_search_tail);
        Intrinsics.checkNotNullExpressionValue(linearLayout, str);
        LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams != null) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(3, R.id.view_img_search_center);
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            layoutParams2.topMargin = ArmsUtils.dip2px(context, 80.0f);
            LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R.id.ll_img_search_tail);
            Intrinsics.checkNotNullExpressionValue(linearLayout2, str);
            linearLayout2.setLayoutParams(layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    }

    public void hiddenLoading() {
        super.hiddenLoading();
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_img_search_title);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_img_search_title");
        textView.setVisibility(0);
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_img_search_tail);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_img_search_tail");
        linearLayout.setVisibility(0);
    }

    public void showErrorView() {
        super.showErrorView();
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_img_search_title);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_img_search_title");
        textView.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_img_search_tail);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_img_search_tail");
        linearLayout.setVisibility(8);
    }
}
