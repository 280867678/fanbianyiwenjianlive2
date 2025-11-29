package com.seven.movie.user.mvp.p113ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.CreationCenterNewContract;
import com.seven.movie.user.mvp.p113ui.fragment.CreationCenterFragment;
import com.seven.movie.user.mvp.presenter.CreationCenterNewPresenter;
import com.seven.movie.user.p112di.component.DaggerCreationCenterNewComponent;
import com.seven.movie.user.p112di.module.CreationCenterNewModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Route(path = RouterHub.USER_CREATION_CENTER_NEW)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\fH\u0014J\u0006\u0010\r\u001a\u00020\fJ\b\u0010\u000e\u001a\u00020\fH\u0014J\b\u0010\u000f\u001a\u00020\fH\u0016J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m104d2 = {"Lcom/seven/movie/user/mvp/ui/activity/CreationCenterNewActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/user/mvp/presenter/CreationCenterNewPresenter;", "Lcom/seven/movie/user/mvp/contract/CreationCenterNewContract$View;", "()V", "mCreationCenterFragment", "Lcom/seven/movie/user/mvp/ui/fragment/CreationCenterFragment;", "mFragmentManager", "Landroidx/fragment/app/FragmentManager;", "getLayoutId", "", "initTitleBarView", "", "initView", "initWidget", "killMyself", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.user.mvp.ui.activity.CreationCenterNewActivity */
/* loaded from: classes6.dex */
public final class CreationCenterNewActivity extends HLWBaseActivity<CreationCenterNewPresenter> implements CreationCenterNewContract.View {
    private HashMap _$_findViewCache;
    private CreationCenterFragment mCreationCenterFragment;
    private FragmentManager mFragmentManager;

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

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCreationCenterNewComponent.builder().appComponent(appComponent).creationCenterNewModule(new CreationCenterNewModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_creation_center_new;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initView();
    }

    public final void initView() {
        this.mCreationCenterFragment = new CreationCenterFragment();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "intent");
        Bundle extras = intent.getExtras();
        Intrinsics.checkNotNull(extras);
        extras.putBoolean(ApiConstant.IS_ACTIVITY, true);
        CreationCenterFragment creationCenterFragment = this.mCreationCenterFragment;
        if (creationCenterFragment != null) {
            creationCenterFragment.setArguments(extras);
        }
        this.mFragmentManager = getSupportFragmentManager();
        FragmentManager fragmentManager = this.mFragmentManager;
        FragmentTransaction beginTransaction = fragmentManager != null ? fragmentManager.beginTransaction() : null;
        if (beginTransaction != null) {
            int i = C5753R.C5758id.ll_fragment;
            CreationCenterFragment creationCenterFragment2 = this.mCreationCenterFragment;
            Intrinsics.checkNotNull(creationCenterFragment2);
            beginTransaction.add(i, creationCenterFragment2);
        }
        if (beginTransaction != null) {
            CreationCenterFragment creationCenterFragment3 = this.mCreationCenterFragment;
            Intrinsics.checkNotNull(creationCenterFragment3);
            beginTransaction.show(creationCenterFragment3);
        }
        if (beginTransaction != null) {
            beginTransaction.commitAllowingStateLoss();
        }
    }
}
