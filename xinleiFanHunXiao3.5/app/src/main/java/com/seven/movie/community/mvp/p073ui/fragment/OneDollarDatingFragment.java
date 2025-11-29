package com.seven.movie.community.mvp.p073ui.fragment;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonres.widget.marquee.MarqueeLayout;
import com.seven.movie.commonres.widget.marquee.MarqueeProvider;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.community.bean.ActivityMarqueep;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.contract.OneDollarDatingContract;
import com.seven.movie.community.mvp.presenter.OneDollarDatingPresenter;
import com.seven.movie.community.p072di.component.DaggerOneDollarDatingComponent;
import com.seven.movie.community.p072di.module.OneDollarDatingModule;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.CommunityComponent.COMMUNITY_ONE_DOLLAR_DATING_FRAGMENT)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u000f\u001a\u00020\rH\u0014J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0018\u001a\u00020\rH\u0016J\b\u0010\u0019\u001a\u00020\rH\u0016J\b\u0010\u001a\u001a\u00020\u0006H\u0014J\u0012\u0010\u001b\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0018\u0010\u001e\u001a\u00020\r2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010 H\u0016J\u0010\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\rH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/OneDollarDatingFragment;", "Lcom/seven/movie/common/base/HLWBasePageFragment;", "Lcom/seven/movie/community/mvp/presenter/OneDollarDatingPresenter;", "Lcom/seven/movie/community/mvp/contract/OneDollarDatingContract$View;", "()V", "fromType", "", "isActivity", "", "marquee", "Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;", "Lcom/seven/movie/commonservice/community/bean/ActivityMarqueep;", "hiddenNewLoading", "", "initTitle", "initTitleBarView", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "onDestroy", "providerPageId", "setData", "data", "", "setMarqueeData", "lists", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showNewLoading", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.fragment.OneDollarDatingFragment */
/* loaded from: classes11.dex */
public final class OneDollarDatingFragment extends HLWBasePageFragment<OneDollarDatingPresenter> implements OneDollarDatingContract.View {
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

    public static final /* synthetic */ OneDollarDatingPresenter access$getMPresenter$p(OneDollarDatingFragment oneDollarDatingFragment) {
        return (OneDollarDatingPresenter) oneDollarDatingFragment.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerOneDollarDatingComponent.builder().appComponent(appComponent).oneDollarDatingModule(new OneDollarDatingModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C4334R.C4341layout.fragment_onedollardating, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…dating, container, false)");
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    private final void initTitle() {
        Bundle arguments = getArguments();
        this.isActivity = arguments != null ? arguments.getBoolean(ApiConstant.IS_ACTIVITY) : false;
        Bundle arguments2 = getArguments();
        this.fromType = arguments2 != null ? arguments2.getInt(ApiConstant.FROM) : 1;
        if (this.isActivity && this.fromType == 1) {
            StatusBar sb_title = (StatusBar) _$_findCachedViewById(C4334R.C4339id.sb_title);
            Intrinsics.checkNotNullExpressionValue(sb_title, "sb_title");
            sb_title.setVisibility(0);
            ((StatusBar) _$_findCachedViewById(C4334R.C4339id.sb_title)).setTitle("1元春宵");
            ((StatusBar) _$_findCachedViewById(C4334R.C4339id.sb_title)).showLine(true);
            ((StatusBar) _$_findCachedViewById(C4334R.C4339id.sb_title)).setRightText(ConstantUtils.PLACEHOLDER_STR_ONE);
            StatusBar sb_title2 = (StatusBar) _$_findCachedViewById(C4334R.C4339id.sb_title);
            Intrinsics.checkNotNullExpressionValue(sb_title2, "sb_title");
            TextView tvRight = sb_title2.getTvRight();
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            tvRight.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(activity, C4334R.mipmap.chat_more), (Drawable) null, (Drawable) null, (Drawable) null);
            ((StatusBar) _$_findCachedViewById(C4334R.C4339id.sb_title)).chooseWhiteTheme(getActivity());
            RoundTextView tv_history_record = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.tv_history_record);
            Intrinsics.checkNotNullExpressionValue(tv_history_record, "tv_history_record");
            tv_history_record.setVisibility(0);
        } else if (!this.isActivity || this.fromType != 2) {
            StatusBar sb_title3 = (StatusBar) _$_findCachedViewById(C4334R.C4339id.sb_title);
            Intrinsics.checkNotNullExpressionValue(sb_title3, "sb_title");
            sb_title3.setVisibility(8);
            RoundTextView tv_history_record2 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.tv_history_record);
            Intrinsics.checkNotNullExpressionValue(tv_history_record2, "tv_history_record");
            tv_history_record2.setVisibility(8);
        } else {
            StatusBar sb_title4 = (StatusBar) _$_findCachedViewById(C4334R.C4339id.sb_title);
            Intrinsics.checkNotNullExpressionValue(sb_title4, "sb_title");
            sb_title4.setVisibility(0);
            ((StatusBar) _$_findCachedViewById(C4334R.C4339id.sb_title)).setTitle("往期活动");
            ((StatusBar) _$_findCachedViewById(C4334R.C4339id.sb_title)).chooseWhiteTheme(getActivity());
            RoundTextView tv_history_record3 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.tv_history_record);
            Intrinsics.checkNotNullExpressionValue(tv_history_record3, "tv_history_record");
            tv_history_record3.setVisibility(8);
        }
        ((StatusBar) _$_findCachedViewById(C4334R.C4339id.sb_title)).setImmersive(getActivity());
        ((StatusBar) _$_findCachedViewById(C4334R.C4339id.sb_title)).setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.fragment.OneDollarDatingFragment$initTitle$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FragmentActivity activity2 = OneDollarDatingFragment.this.getActivity();
                if (activity2 != null) {
                    activity2.onBackPressed();
                }
            }
        });
        ((StatusBar) _$_findCachedViewById(C4334R.C4339id.sb_title)).setRightOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.fragment.OneDollarDatingFragment$initTitle$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OneDollarDatingPresenter access$getMPresenter$p = OneDollarDatingFragment.access$getMPresenter$p(OneDollarDatingFragment.this);
                if (access$getMPresenter$p != null) {
                    StatusBar sb_title5 = (StatusBar) OneDollarDatingFragment.this._$_findCachedViewById(C4334R.C4339id.sb_title);
                    Intrinsics.checkNotNullExpressionValue(sb_title5, "sb_title");
                    TextView tvRight2 = sb_title5.getTvRight();
                    Intrinsics.checkNotNullExpressionValue(tvRight2, "sb_title.tvRight");
                    access$getMPresenter$p.showActivityMore(tvRight2);
                }
            }
        });
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        initLoadingView();
        initTitle();
        this.marquee = (MarqueeLayout) findViewById(C4334R.C4339id.marquee);
        ((RoundTextView) _$_findCachedViewById(C4334R.C4339id.tv_history_record)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.fragment.OneDollarDatingFragment$initWidget$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OneDollarDatingPresenter access$getMPresenter$p = OneDollarDatingFragment.access$getMPresenter$p(OneDollarDatingFragment.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.startHisRecord();
                }
            }
        });
    }

    @Override // com.seven.movie.community.mvp.contract.OneDollarDatingContract.View
    public void setMarqueeData(@Nullable List<ActivityMarqueep> list) {
        MarqueeLayout<ActivityMarqueep> marqueeLayout = this.marquee;
        if (marqueeLayout != null) {
            marqueeLayout.setData(list);
        }
        MarqueeLayout<ActivityMarqueep> marqueeLayout2 = this.marquee;
        int i = 0;
        if (marqueeLayout2 != null) {
            marqueeLayout2.setRightViewShow(false);
        }
        MarqueeLayout<ActivityMarqueep> marqueeLayout3 = this.marquee;
        if (marqueeLayout3 != null) {
            if (list == null || list.isEmpty()) {
                i = 8;
            }
            marqueeLayout3.setVisibility(i);
        }
        MarqueeLayout<ActivityMarqueep> marqueeLayout4 = this.marquee;
        if (marqueeLayout4 != null) {
            marqueeLayout4.setMarqueeProvider(new MarqueeProvider<ActivityMarqueep>() { // from class: com.seven.movie.community.mvp.ui.fragment.OneDollarDatingFragment$setMarqueeData$1
                @Override // com.seven.movie.commonres.widget.marquee.MarqueeProvider
                public /* synthetic */ View providerItemView() {
                    return MarqueeProvider.CC.$default$providerItemView(this);
                }

                public final void setUpItem(ActivityMarqueep activityMarqueep, View view, int i2) {
                    Context context;
                    Context context2;
                    Context context3;
                    Context context4;
                    if (view != null) {
                        TextView textView = (TextView) view;
                        if (textView != null) {
                            context4 = ((BaseFragment) OneDollarDatingFragment.this).mContext;
                            textView.setTextColor(ContextCompat.getColor(context4, C4334R.C4337color.text_title));
                        }
                        textView.setText("");
                        context = ((BaseFragment) OneDollarDatingFragment.this).mContext;
                        textView.append(TextStyleUtils.specifyColorAndBoldStyle(context, activityMarqueep.getNickName(), C4334R.C4337color.text_title));
                        textView.append(" 在 ");
                        context2 = ((BaseFragment) OneDollarDatingFragment.this).mContext;
                        textView.append(TextStyleUtils.specifyColorAndBoldStyle(context2, activityMarqueep.getActName(), C4334R.C4337color.text_title));
                        textView.append(" 场,投入了 ");
                        context3 = ((BaseFragment) OneDollarDatingFragment.this).mContext;
                        textView.append(TextStyleUtils.specifyColorAndBoldStyle(context3, String.valueOf(activityMarqueep.getBettingAmount() / 100), C4334R.C4337color.text_title));
                        textView.append(" 元 ");
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
                }
            });
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        MarqueeLayout<ActivityMarqueep> marqueeLayout = this.marquee;
        if (marqueeLayout != null) {
            marqueeLayout.release();
        }
    }

    @Override // com.seven.movie.community.mvp.contract.OneDollarDatingContract.View
    public void showNewLoading() {
        this.loadingDialog.showDialog();
    }

    @Override // com.seven.movie.community.mvp.contract.OneDollarDatingContract.View
    public void hiddenNewLoading() {
        this.loadingDialog.hiddenDialog();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public int providerPageId() {
        if (!this.isActivity || this.fromType != 1) {
            return super.providerPageId();
        }
        return 25;
    }
}
