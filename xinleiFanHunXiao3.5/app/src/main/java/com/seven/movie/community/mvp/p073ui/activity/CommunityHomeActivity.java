package com.seven.movie.community.mvp.p073ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.contract.CommunityHomeContract;
import com.seven.movie.community.mvp.p073ui.fragment.CommunityFragment;
import com.seven.movie.community.mvp.presenter.CommunityHomePresenter;
import com.seven.movie.community.p072di.component.DaggerCommunityHomeComponent;
import com.seven.movie.community.p072di.module.CommunityHomeModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import me.jessyan.autosize.internal.CancelAdapt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.CommunityComponent.COMMUNITY_HOME_ACTIVITY)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\u000bH\u0014J\b\u0010\f\u001a\u00020\u0007H\u0014J\b\u0010\r\u001a\u00020\u0007H\u0014J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u0011"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/activity/CommunityHomeActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/community/mvp/presenter/CommunityHomePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityHomeContract$View;", "Lme/jessyan/autosize/internal/CancelAdapt;", "()V", "configStatus", "", "isExpend", "", "getLayoutId", "", "initTitleBarView", "initWidget", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.activity.CommunityHomeActivity */
/* loaded from: classes11.dex */
public final class CommunityHomeActivity extends HLWBaseActivity<CommunityHomePresenter> implements CommunityHomeContract.View, CancelAdapt {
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

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCommunityHomeComponent.builder().appComponent(appComponent).communityHomeModule(new CommunityHomeModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4334R.C4341layout.activity_community_home;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        Fragment findFragmentById = getSupportFragmentManager().findFragmentById(C4334R.C4339id.fragment_community);
        if (findFragmentById != null) {
            ((CommunityFragment) findFragmentById).setExpendCallBack(new CommunityFragment.ExpendCallBack() { // from class: com.seven.movie.community.mvp.ui.activity.CommunityHomeActivity$initWidget$1
                @Override // com.seven.movie.community.mvp.p073ui.fragment.CommunityFragment.ExpendCallBack
                public void callExpend(boolean z) {
                    CommunityHomeActivity.this.configStatus(z);
                }
            });
            ((ImageView) _$_findCachedViewById(C4334R.C4339id.iv_back)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.CommunityHomeActivity$initWidget$2
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    CommunityHomeActivity.this.onBackPressed();
                }
            });
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.fragment.CommunityFragment");
    }

    public final void configStatus(boolean z) {
        if (z) {
            ((LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_community_status)).setBackgroundColor(ContextCompat.getColor(this, C4334R.C4337color.color_bg_dark_2));
            ((ImageView) _$_findCachedViewById(C4334R.C4339id.iv_back)).setImageResource(C4053R.mipmap.common_nav_back_white);
            ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_community_home_title)).setTextColor(ContextCompat.getColor(this, C4334R.C4337color.public_white));
            View v_divider = _$_findCachedViewById(C4334R.C4339id.v_divider);
            Intrinsics.checkNotNullExpressionValue(v_divider, "v_divider");
            v_divider.setVisibility(4);
            return;
        }
        ((LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_community_status)).setBackgroundColor(ContextCompat.getColor(this, C4334R.C4337color.white));
        ((ImageView) _$_findCachedViewById(C4334R.C4339id.iv_back)).setImageResource(C4053R.mipmap.common_nav_back_black);
        ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_community_home_title)).setTextColor(ContextCompat.getColor(this, C4334R.C4337color.public_black));
        View v_divider2 = _$_findCachedViewById(C4334R.C4339id.v_divider);
        Intrinsics.checkNotNullExpressionValue(v_divider2, "v_divider");
        v_divider2.setVisibility(0);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }
}
