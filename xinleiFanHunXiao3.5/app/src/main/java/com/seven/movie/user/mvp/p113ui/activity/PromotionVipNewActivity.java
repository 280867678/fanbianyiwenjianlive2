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
import com.seven.movie.user.mvp.contract.PromotionVipNewContract;
import com.seven.movie.user.mvp.p113ui.fragment.PromotionVipNew1Fragment;
import com.seven.movie.user.mvp.presenter.PromotionVipNewPresenter;
import com.seven.movie.user.p112di.component.DaggerPromotionVipNewComponent;
import com.seven.movie.user.p112di.module.PromotionVipNewModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Route(path = RouterHub.USER_PROMOTION_VIP)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014J\u0006\u0010\u000f\u001a\u00020\u000eJ\b\u0010\u0010\u001a\u00020\u000eH\u0014J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\b\u0010\u0012\u001a\u00020\fH\u0014J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0016"}, m104d2 = {"Lcom/seven/movie/user/mvp/ui/activity/PromotionVipNewActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/user/mvp/presenter/PromotionVipNewPresenter;", "Lcom/seven/movie/user/mvp/contract/PromotionVipNewContract$View;", "()V", "promotionVipFragment", "Lcom/seven/movie/user/mvp/ui/fragment/PromotionVipNew1Fragment;", "getPromotionVipFragment", "()Lcom/seven/movie/user/mvp/ui/fragment/PromotionVipNew1Fragment;", "setPromotionVipFragment", "(Lcom/seven/movie/user/mvp/ui/fragment/PromotionVipNew1Fragment;)V", "getLayoutId", "", "initTitleBarView", "", "initView", "initWidget", "killMyself", "providerPageId", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.user.mvp.ui.activity.PromotionVipNewActivity */
/* loaded from: classes6.dex */
public final class PromotionVipNewActivity extends HLWBaseActivity<PromotionVipNewPresenter> implements PromotionVipNewContract.View {
    private HashMap _$_findViewCache;
    @NotNull
    public PromotionVipNew1Fragment promotionVipFragment;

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
    protected int providerPageId() {
        return 1;
    }

    @NotNull
    public final PromotionVipNew1Fragment getPromotionVipFragment() {
        PromotionVipNew1Fragment promotionVipNew1Fragment = this.promotionVipFragment;
        if (promotionVipNew1Fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotionVipFragment");
        }
        return promotionVipNew1Fragment;
    }

    public final void setPromotionVipFragment(@NotNull PromotionVipNew1Fragment promotionVipNew1Fragment) {
        Intrinsics.checkNotNullParameter(promotionVipNew1Fragment, "<set-?>");
        this.promotionVipFragment = promotionVipNew1Fragment;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerPromotionVipNewComponent.builder().appComponent(appComponent).promotionVipNewModule(new PromotionVipNewModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_promotion_vip_new;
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
        Intent intent = getIntent();
        this.promotionVipFragment = new PromotionVipNew1Fragment();
        Intrinsics.checkNotNullExpressionValue(intent, "intent");
        Bundle extras = intent.getExtras();
        Intrinsics.checkNotNull(extras);
        extras.putBoolean(ApiConstant.IS_ACTIVITY, true);
        PromotionVipNew1Fragment promotionVipNew1Fragment = this.promotionVipFragment;
        if (promotionVipNew1Fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotionVipFragment");
        }
        promotionVipNew1Fragment.setArguments(extras);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(beginTransaction, "mFragmentManager.beginTransaction()");
        int i = C5753R.C5758id.ll_fragment;
        PromotionVipNew1Fragment promotionVipNew1Fragment2 = this.promotionVipFragment;
        if (promotionVipNew1Fragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotionVipFragment");
        }
        beginTransaction.add(i, promotionVipNew1Fragment2);
        PromotionVipNew1Fragment promotionVipNew1Fragment3 = this.promotionVipFragment;
        if (promotionVipNew1Fragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotionVipFragment");
        }
        beginTransaction.show(promotionVipNew1Fragment3);
        beginTransaction.commitAllowingStateLoss();
    }
}
