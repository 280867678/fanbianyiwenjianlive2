package com.seven.movie.mvp.ui.activity;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.launcher.ARouter;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.R;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonsdk.core.EventBusHub.MAIN;
import com.seven.movie.di.component.DaggerComponentComponent;
import com.seven.movie.di.module.ComponentModule;
import com.seven.movie.mvp.contract.ComponentContract$View;
import com.seven.movie.mvp.presenter.ComponentPresenter;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\rB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"Lcom/seven/movie/mvp/ui/activity/ComponentActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/mvp/presenter/ComponentPresenter;", "Lcom/seven/movie/mvp/contract/ComponentContract$View;", "()V", "getLayoutId", "", "initTitleBarView", "", "initWidget", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "Companion", "hlw_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ComponentActivity extends HLWBaseActivity<ComponentPresenter> implements ComponentContract$View {
    @NotNull
    public static final String ACTIVITY_DATA = "ACTIVITY_DATA";
    public static final ComponentActivity$Companion Companion = new ComponentActivity$Companion(null);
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    protected int getLayoutId() {
        return R.layout.activity_component;
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerComponentComponent.builder().appComponent(appComponent).componentModule(new ComponentModule(this)).build().inject(this);
    }

    protected void initWidget() {
        super.initWidget();
        PagerData pagerData = (PagerData) getIntent().getParcelableExtra(ACTIVITY_DATA);
        if (pagerData != null) {
            RoundTextView roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_bottom_back);
            String str = "rtv_bottom_back";
            Intrinsics.checkNotNullExpressionValue(roundTextView, str);
            int i = 0;
            if (!pagerData.getBundle().getBoolean(MAIN.AGS_COMPONENT_BOTTOM_BACK, false)) {
                i = 8;
            }
            roundTextView.setVisibility(i);
            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_bottom_back);
            Intrinsics.checkNotNullExpressionValue(roundTextView, str);
            roundTextView.setText(pagerData.getBundle().getString(MAIN.AGS_COMPONENT_BOTTOM_TEXT, ""));
            Object navigation = ARouter.getInstance().build(pagerData.getRouterName()).navigation();
            if (navigation != null) {
                Fragment fragment = (Fragment) navigation;
                fragment.setArguments(pagerData.getBundle());
                getSupportFragmentManager().beginTransaction().setCustomAnimations(R.anim.public_translate_right_to_center, R.anim.public_translate_center_to_left, R.anim.public_translate_left_to_center, R.anim.public_translate_center_to_right).add(R.id.container, fragment).commitAllowingStateLoss();
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.fragment.app.Fragment");
            }
        }
        ((RoundTextView) _$_findCachedViewById(R.id.rtv_bottom_back)).setOnClickListener(new ComponentActivity$initWidget$2(this));
    }

    protected void initTitleBarView() {
        PagerData pagerData = (PagerData) getIntent().getParcelableExtra(ACTIVITY_DATA);
        if (pagerData != null) {
            Object string = pagerData.getBundle().getString(MAIN.AGS_COMPONENT_TITLE, "");
            boolean z = false;
            if (pagerData.getBundle().getBoolean(MAIN.AGS_COMPONENT_BACK, false)) {
                this.mTitleBarView.hasBackAndTitle(string);
                return;
            }
            if (string == null || string.length() == 0) {
                z = true;
            }
            if (z) {
                this.mTitleBarView.hasNoTitle();
            } else {
                this.mTitleBarView.hasOnlyTitle(string);
            }
        }
    }
}
