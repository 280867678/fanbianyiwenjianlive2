package com.seven.movie.community.mvp.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonres.widget.marquee.MarqueeLayout;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.community.bean.ActivityMarqueep;
import com.seven.movie.community.R;
import com.seven.movie.community.di.component.DaggerOneDollarDatingComponent;
import com.seven.movie.community.di.module.OneDollarDatingModule;
import com.seven.movie.community.mvp.contract.OneDollarDatingContract$View;
import com.seven.movie.community.mvp.presenter.OneDollarDatingPresenter;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u000f\u001a\u00020\rH\u0014J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0018\u001a\u00020\rH\u0016J\b\u0010\u0019\u001a\u00020\rH\u0016J\b\u0010\u001a\u001a\u00020\u0006H\u0014J\u0012\u0010\u001b\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0018\u0010\u001e\u001a\u00020\r2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010 H\u0016J\u0010\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\rH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/OneDollarDatingFragment;", "Lcom/seven/movie/common/base/HLWBasePageFragment;", "Lcom/seven/movie/community/mvp/presenter/OneDollarDatingPresenter;", "Lcom/seven/movie/community/mvp/contract/OneDollarDatingContract$View;", "()V", "fromType", "", "isActivity", "", "marquee", "Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;", "Lcom/seven/movie/commonservice/community/bean/ActivityMarqueep;", "hiddenNewLoading", "", "initTitle", "initTitleBarView", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "onDestroy", "providerPageId", "setData", "data", "", "setMarqueeData", "lists", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showNewLoading", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/community/OneDollarDatingFragment")
public final class OneDollarDatingFragment extends HLWBasePageFragment<OneDollarDatingPresenter> implements OneDollarDatingContract$View {
    private HashMap _$_findViewCache;
    private int fromType = 1;
    private boolean isActivity;
    private MarqueeLayout<ActivityMarqueep> marquee;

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
        DaggerOneDollarDatingComponent.builder().appComponent(appComponent).oneDollarDatingModule(new OneDollarDatingModule(this)).build().inject(this);
    }

    @NotNull
    public View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.fragment_onedollardating, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…dating, container, false)");
        return layoutInflater;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    private final void initTitle() {
        Bundle arguments = getArguments();
        this.isActivity = arguments != null ? arguments.getBoolean(ApiConstant.IS_ACTIVITY) : false;
        arguments = getArguments();
        this.fromType = arguments != null ? arguments.getInt(ApiConstant.FROM) : 1;
        String str = "tv_history_record";
        String str2 = "sb_title";
        StatusBar statusBar;
        RoundTextView roundTextView;
        if (this.isActivity && this.fromType == 1) {
            statusBar = (StatusBar) _$_findCachedViewById(R.id.sb_title);
            Intrinsics.checkNotNullExpressionValue(statusBar, str2);
            statusBar.setVisibility(0);
            ((StatusBar) _$_findCachedViewById(R.id.sb_title)).setTitle("1元春宵");
            ((StatusBar) _$_findCachedViewById(R.id.sb_title)).showLine(true);
            ((StatusBar) _$_findCachedViewById(R.id.sb_title)).setRightText(ConstantUtils.PLACEHOLDER_STR_ONE);
            statusBar = (StatusBar) _$_findCachedViewById(R.id.sb_title);
            Intrinsics.checkNotNullExpressionValue(statusBar, str2);
            TextView tvRight = statusBar.getTvRight();
            Context activity = getActivity();
            Intrinsics.checkNotNull(activity);
            tvRight.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(activity, R.mipmap.chat_more), null, null, null);
            ((StatusBar) _$_findCachedViewById(R.id.sb_title)).chooseWhiteTheme(getActivity());
            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.tv_history_record);
            Intrinsics.checkNotNullExpressionValue(roundTextView, str);
            roundTextView.setVisibility(0);
        } else if (this.isActivity && this.fromType == 2) {
            statusBar = (StatusBar) _$_findCachedViewById(R.id.sb_title);
            Intrinsics.checkNotNullExpressionValue(statusBar, str2);
            statusBar.setVisibility(0);
            ((StatusBar) _$_findCachedViewById(R.id.sb_title)).setTitle("往期活动");
            ((StatusBar) _$_findCachedViewById(R.id.sb_title)).chooseWhiteTheme(getActivity());
            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.tv_history_record);
            Intrinsics.checkNotNullExpressionValue(roundTextView, str);
            roundTextView.setVisibility(8);
        } else {
            statusBar = (StatusBar) _$_findCachedViewById(R.id.sb_title);
            Intrinsics.checkNotNullExpressionValue(statusBar, str2);
            statusBar.setVisibility(8);
            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.tv_history_record);
            Intrinsics.checkNotNullExpressionValue(roundTextView, str);
            roundTextView.setVisibility(8);
        }
        ((StatusBar) _$_findCachedViewById(R.id.sb_title)).setImmersive(getActivity());
        ((StatusBar) _$_findCachedViewById(R.id.sb_title)).setLeftOnClickListener(new OneDollarDatingFragment$initTitle$1(this));
        ((StatusBar) _$_findCachedViewById(R.id.sb_title)).setRightOnClickListener(new OneDollarDatingFragment$initTitle$2(this));
    }

    public void initWidget() {
        super.initWidget();
        initLoadingView();
        initTitle();
        this.marquee = (MarqueeLayout) findViewById(R.id.marquee);
        ((RoundTextView) _$_findCachedViewById(R.id.tv_history_record)).setOnClickListener(new OneDollarDatingFragment$initWidget$1(this));
    }

    public void setMarqueeData(@Nullable List<ActivityMarqueep> list) {
        MarqueeLayout marqueeLayout = this.marquee;
        if (marqueeLayout != null) {
            marqueeLayout.setData(list);
        }
        marqueeLayout = this.marquee;
        int i = 0;
        if (marqueeLayout != null) {
            marqueeLayout.setRightViewShow(false);
        }
        RelativeLayout relativeLayout = this.marquee;
        if (relativeLayout != null) {
            if (list != null) {
                if (list.isEmpty() == null) {
                    list = null;
                    if (list != null) {
                        i = 8;
                    }
                    relativeLayout.setVisibility(i);
                }
            }
            list = true;
            if (list != null) {
                i = 8;
            }
            relativeLayout.setVisibility(i);
        }
        list = this.marquee;
        if (list != null) {
            list.setMarqueeProvider(new OneDollarDatingFragment$setMarqueeData$1(this));
        }
    }

    public void onDestroy() {
        super.onDestroy();
        MarqueeLayout marqueeLayout = this.marquee;
        if (marqueeLayout != null) {
            marqueeLayout.release();
        }
    }

    public void showNewLoading() {
        this.loadingDialog.showDialog();
    }

    public void hiddenNewLoading() {
        this.loadingDialog.hiddenDialog();
    }

    protected int providerPageId() {
        if (this.isActivity && this.fromType == 1) {
            return 25;
        }
        return super.providerPageId();
    }
}
