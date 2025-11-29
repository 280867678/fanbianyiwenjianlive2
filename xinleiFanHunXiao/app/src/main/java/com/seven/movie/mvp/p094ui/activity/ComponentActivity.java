package com.seven.movie.mvp.p094ui.activity;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.launcher.ARouter;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.C3623R;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.mvp.contract.ComponentContract;
import com.seven.movie.mvp.presenter.ComponentPresenter;
import com.seven.movie.p076di.component.DaggerComponentComponent;
import com.seven.movie.p076di.module.ComponentModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\rB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\u000e"}, m231d2 = {"Lcom/seven/movie/mvp/ui/activity/ComponentActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/mvp/presenter/ComponentPresenter;", "Lcom/seven/movie/mvp/contract/ComponentContract$View;", "()V", "getLayoutId", "", "initTitleBarView", "", "initWidget", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "Companion", "hlw_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.mvp.ui.activity.ComponentActivity */
/* loaded from: classes14.dex */
public final class ComponentActivity extends HLWBaseActivity<ComponentPresenter> implements ComponentContract.View {
    @NotNull
    public static final String ACTIVITY_DATA = "ACTIVITY_DATA";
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C3623R.C3630layout.activity_component;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerComponentComponent.builder().appComponent(appComponent).componentModule(new ComponentModule(this)).build().inject(this);
    }

    @Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m231d2 = {"Lcom/seven/movie/mvp/ui/activity/ComponentActivity$Companion;", "", "()V", ComponentActivity.ACTIVITY_DATA, "", "hlw_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
    /* renamed from: com.seven.movie.mvp.ui.activity.ComponentActivity$Companion */
    /* loaded from: classes13.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        PagerData pagerData = (PagerData) getIntent().getParcelableExtra(ACTIVITY_DATA);
        if (pagerData != null) {
            RoundTextView rtv_bottom_back = (RoundTextView) _$_findCachedViewById(C3623R.C3628id.rtv_bottom_back);
            Intrinsics.checkNotNullExpressionValue(rtv_bottom_back, "rtv_bottom_back");
            int i = 0;
            if (!pagerData.getBundle().getBoolean(EventBusHub.MAIN.AGS_COMPONENT_BOTTOM_BACK, false)) {
                i = 8;
            }
            rtv_bottom_back.setVisibility(i);
            RoundTextView rtv_bottom_back2 = (RoundTextView) _$_findCachedViewById(C3623R.C3628id.rtv_bottom_back);
            Intrinsics.checkNotNullExpressionValue(rtv_bottom_back2, "rtv_bottom_back");
            rtv_bottom_back2.setText(pagerData.getBundle().getString(EventBusHub.MAIN.AGS_COMPONENT_BOTTOM_TEXT, ""));
            Object navigation = ARouter.getInstance().build(pagerData.getRouterName()).navigation();
            if (navigation != null) {
                Fragment fragment = (Fragment) navigation;
                fragment.setArguments(pagerData.getBundle());
                getSupportFragmentManager().beginTransaction().setCustomAnimations(C3623R.C3624anim.public_translate_right_to_center, C3623R.C3624anim.public_translate_center_to_left, C3623R.C3624anim.public_translate_left_to_center, C3623R.C3624anim.public_translate_center_to_right).add(C3623R.C3628id.container, fragment).commitAllowingStateLoss();
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.fragment.app.Fragment");
            }
        }
        ((RoundTextView) _$_findCachedViewById(C3623R.C3628id.rtv_bottom_back)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.mvp.ui.activity.ComponentActivity$initWidget$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ComponentActivity.this.onBackPressed();
            }
        });
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        PagerData pagerData = (PagerData) getIntent().getParcelableExtra(ACTIVITY_DATA);
        if (pagerData != null) {
            String string = pagerData.getBundle().getString(EventBusHub.MAIN.AGS_COMPONENT_TITLE, "");
            boolean z = false;
            if (pagerData.getBundle().getBoolean(EventBusHub.MAIN.AGS_COMPONENT_BACK, false)) {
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
