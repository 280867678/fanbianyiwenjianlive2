package com.seven.movie.home.mvp.p080ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonres.widget.TitleTheme;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.home.C4541R;
import com.seven.movie.home.mvp.contract.ColumnUpContract;
import com.seven.movie.home.mvp.presenter.ColumnUpPresenter;
import com.seven.movie.home.p079di.component.DaggerColumnUpComponent;
import com.seven.movie.home.p079di.module.ColumnUpModule;
import com.seven.movie.player.mvp.uitls.PlayerShareUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.HomeComponent.HOME_GROUP_COLUMN_UP_FRAGMENT)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001,B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0010\u001a\u00020\u0006H\u0014J\b\u0010\u0011\u001a\u00020\u0012H\u0014J$\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0012H\u0016J\b\u0010\u001c\u001a\u00020\u0012H\u0016J\b\u0010\u001d\u001a\u00020\u0012H\u0016J\b\u0010\u001e\u001a\u00020\u0012H\u0016J\b\u0010\u001f\u001a\u00020\u0012H\u0016J\b\u0010 \u001a\u00020\u0012H\u0014J\u0012\u0010!\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0010\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020)H\u0016J\u0012\u0010*\u001a\u00020\u00122\b\u0010+\u001a\u0004\u0018\u00010)H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006-"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/fragment/ColumnUpFragment;", "Lcom/seven/movie/common/base/HLWBasePageFragment;", "Lcom/seven/movie/home/mvp/presenter/ColumnUpPresenter;", "Lcom/seven/movie/home/mvp/contract/ColumnUpContract$View;", "()V", "isActivity", "", "()Z", "setActivity", "(Z)V", "shareUtils", "Lcom/seven/movie/commonres/utils/ShareUtils;", "getShareUtils", "()Lcom/seven/movie/commonres/utils/ShareUtils;", "setShareUtils", "(Lcom/seven/movie/commonres/utils/ShareUtils;)V", "asActivity", "initTitleBarView", "", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "killMyself", "onPagePause", "onPageResume", "onResume", "onRightTitleClick", "setData", "data", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "shareUrl", "url", "", "updateTitle", "title", "Companion", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.fragment.ColumnUpFragment */
/* loaded from: classes12.dex */
public final class ColumnUpFragment extends HLWBasePageFragment<ColumnUpPresenter> implements ColumnUpContract.View {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private boolean isActivity;
    @Nullable
    private ShareUtils shareUtils;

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

    public final boolean isActivity() {
        return this.isActivity;
    }

    public final void setActivity(boolean z) {
        this.isActivity = z;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/fragment/ColumnUpFragment$Companion;", "", "()V", "newInstance", "Lcom/seven/movie/home/mvp/ui/fragment/ColumnUpFragment;", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.home.mvp.ui.fragment.ColumnUpFragment$Companion */
    /* loaded from: classes12.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ColumnUpFragment newInstance() {
            return new ColumnUpFragment();
        }
    }

    @Nullable
    public final ShareUtils getShareUtils() {
        return this.shareUtils;
    }

    public final void setShareUtils(@Nullable ShareUtils shareUtils) {
        this.shareUtils = shareUtils;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerColumnUpComponent.builder().appComponent(appComponent).columnUpModule(new ColumnUpModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C4541R.C4548layout.fragment_column_up, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…umn_up, container, false)");
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        if (this.isActivity) {
            this.mTitleBarView.hasBackAndTitleAndRTxt("", "加入我的频道");
            this.mTitleBarView.chooseWhiteTheme();
            this.mImmersionProxy.statusBarDarkFont();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onRightTitleClick() {
        ColumnUpPresenter columnUpPresenter = (ColumnUpPresenter) this.mPresenter;
        PlateColumn plateColumn = columnUpPresenter != null ? columnUpPresenter.getPlateColumn() : null;
        if (plateColumn != null) {
            EventBus.getDefault().post(plateColumn, EventBusHub.REFRESH_MAIN_ADD_CHANNEL);
            killMyself();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean asActivity() {
        Bundle arguments = getArguments();
        this.isActivity = arguments != null ? arguments.getBoolean(ApiConstant.IS_ACTIVITY) : false;
        return this.isActivity;
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    @Override // com.seven.movie.home.mvp.contract.ColumnUpContract.View
    public void shareUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.shareUtils == null) {
            this.shareUtils = new ShareUtils();
        }
        ShareUtils shareUtils = this.shareUtils;
        if (shareUtils != null) {
            shareUtils.Share(getContext(), url);
        }
    }

    @Override // com.seven.movie.home.mvp.contract.ColumnUpContract.View
    public void updateTitle(@Nullable String str) {
        TitleTheme titleTheme = this.mTitleBarView;
        if (titleTheme != null) {
            if (str == null) {
                str = "";
            }
            titleTheme.updateTitle(str);
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPagePause() {
        ColumnUpPresenter columnUpPresenter;
        super.onPagePause();
        if (PlayerShareUtils.INSTANCE.getMPlayer() == null && (columnUpPresenter = (ColumnUpPresenter) this.mPresenter) != null) {
            columnUpPresenter.back2Portrait();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ColumnUpPresenter columnUpPresenter = (ColumnUpPresenter) this.mPresenter;
        if (columnUpPresenter != null) {
            columnUpPresenter.resumePlayer();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPageResume() {
        super.onPageResume();
        if (this.isActivity) {
            this.mImmersionProxy.statusBarDarkFont();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void killMyself() {
        onLeftTitleClick();
    }
}
