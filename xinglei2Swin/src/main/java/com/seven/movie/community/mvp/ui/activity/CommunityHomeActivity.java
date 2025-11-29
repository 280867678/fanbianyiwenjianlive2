package com.seven.movie.community.mvp.ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.R$mipmap;
import com.seven.movie.community.R;
import com.seven.movie.community.di.component.DaggerCommunityHomeComponent;
import com.seven.movie.community.di.module.CommunityHomeModule;
import com.seven.movie.community.mvp.contract.CommunityHomeContract$View;
import com.seven.movie.community.mvp.presenter.CommunityHomePresenter;
import com.seven.movie.community.mvp.ui.fragment.CommunityFragment;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import me.jessyan.autosize.internal.CancelAdapt;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\u000bH\u0014J\b\u0010\f\u001a\u00020\u0007H\u0014J\b\u0010\r\u001a\u00020\u0007H\u0014J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u0011"}, d2 = {"Lcom/seven/movie/community/mvp/ui/activity/CommunityHomeActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/community/mvp/presenter/CommunityHomePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityHomeContract$View;", "Lme/jessyan/autosize/internal/CancelAdapt;", "()V", "configStatus", "", "isExpend", "", "getLayoutId", "", "initTitleBarView", "initWidget", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/community/CommunityHomeActivity")
public final class CommunityHomeActivity extends HLWBaseActivity<CommunityHomePresenter> implements CommunityHomeContract$View, CancelAdapt {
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

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCommunityHomeComponent.builder().appComponent(appComponent).communityHomeModule(new CommunityHomeModule(this)).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_community_home;
    }

    protected void initWidget() {
        super.initWidget();
        Fragment findFragmentById = getSupportFragmentManager().findFragmentById(R.id.fragment_community);
        if (findFragmentById != null) {
            ((CommunityFragment) findFragmentById).setExpendCallBack(new CommunityHomeActivity$initWidget$1(this));
            ((ImageView) _$_findCachedViewById(R.id.iv_back)).setOnClickListener(new CommunityHomeActivity$initWidget$2(this));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.fragment.CommunityFragment");
    }

    public final void configStatus(boolean z) {
        String str = "v_divider";
        if (z) {
            ((LinearLayout) _$_findCachedViewById(R.id.ll_community_status)).setBackgroundColor(ContextCompat.getColor(this, R.color.color_bg_dark_2));
            ((ImageView) _$_findCachedViewById(R.id.iv_back)).setImageResource(R$mipmap.common_nav_back_white);
            ((TextView) _$_findCachedViewById(R.id.tv_community_home_title)).setTextColor(ContextCompat.getColor(this, R.color.public_white));
            z = _$_findCachedViewById(R.id.v_divider);
            Intrinsics.checkNotNullExpressionValue(z, str);
            z.setVisibility(4);
            return;
        }
        ((LinearLayout) _$_findCachedViewById(R.id.ll_community_status)).setBackgroundColor(ContextCompat.getColor(this, R.color.white));
        ((ImageView) _$_findCachedViewById(R.id.iv_back)).setImageResource(R$mipmap.common_nav_back_black);
        ((TextView) _$_findCachedViewById(R.id.tv_community_home_title)).setTextColor(ContextCompat.getColor(this, R.color.public_black));
        z = _$_findCachedViewById(R.id.v_divider);
        Intrinsics.checkNotNullExpressionValue(z, str);
        z.setVisibility(0);
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }
}
