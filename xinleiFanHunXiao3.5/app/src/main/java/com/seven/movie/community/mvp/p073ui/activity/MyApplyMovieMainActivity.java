package com.seven.movie.community.mvp.p073ui.activity;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.p047di.component.AppComponent;
import com.p051ms.banner.view.BannerViewPager;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.adapter.NormalFragmentAdapter;
import com.seven.movie.commonres.provider.PayTabProvider;
import com.seven.movie.commonres.widget.UploadView;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.contract.MyApplyMovieMainContract;
import com.seven.movie.community.mvp.p073ui.fragment.CommunityApplyMovieEditFragment;
import com.seven.movie.community.mvp.presenter.MyApplyMovieMainPresenter;
import com.seven.movie.community.p072di.component.DaggerMyApplyMovieMainComponent;
import com.seven.movie.community.p072di.module.MyApplyMovieMainModule;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Route(path = RouterHub.CommunityComponent.COMMUNITY_MY_APPLY_MOVIE_ACTIVITY)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0006\u0010\r\u001a\u00020\nJ\b\u0010\u000e\u001a\u00020\nH\u0014J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\u0006\u0010\u0011\u001a\u00020\u0010J\b\u0010\u0012\u001a\u00020\u0010H\u0014J\u0012\u0010\u0013\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\b\u0010\u0016\u001a\u00020\nH\u0014J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\nH\u0016J\u0012\u0010\u0019\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0006H\u0016J\b\u0010\u001e\u001a\u00020\u0010H\u0016J\u0010\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\nH\u0007J(\u0010!\u001a\u00020\u00102\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010#H\u0016J\u0010\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020)H\u0016J\u0010\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/activity/MyApplyMovieMainActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/community/mvp/presenter/MyApplyMovieMainPresenter;", "Lcom/seven/movie/community/mvp/contract/MyApplyMovieMainContract$View;", "()V", "isEdit", "", "mNormalFragmentAdapter", "Lcom/seven/movie/commonres/adapter/NormalFragmentAdapter;", "position", "", "getBannerViewPager", "Lcom/ms/banner/view/BannerViewPager;", "getDataSize", "getLayoutId", "initTitleBarView", "", "initUploadView", "initWidget", "onNewIntent", "intent", "Landroid/content/Intent;", "providerPageId", "setBarProgress", NotificationCompat.CATEGORY_PROGRESS, "setData", "uploadTask", "Lcom/seven/movie/commonservice/lvideo/service/UploadTask;", "setStatus", "isEdit1", "setSuccess", "setTitleEditState", "type", "setViewPager", "mFragments", "", "Landroidx/fragment/app/Fragment;", "titles", "", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showUploadView", "show", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.activity.MyApplyMovieMainActivity */
/* loaded from: classes.dex */
public final class MyApplyMovieMainActivity extends HLWBaseActivity<MyApplyMovieMainPresenter> implements MyApplyMovieMainContract.View {
    private HashMap _$_findViewCache;
    private boolean isEdit;
    private NormalFragmentAdapter mNormalFragmentAdapter;
    private int position;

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
        return 27;
    }

    public static final /* synthetic */ MyApplyMovieMainPresenter access$getMPresenter$p(MyApplyMovieMainActivity myApplyMovieMainActivity) {
        return (MyApplyMovieMainPresenter) myApplyMovieMainActivity.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerMyApplyMovieMainComponent.builder().appComponent(appComponent).myApplyMovieMainModule(new MyApplyMovieMainModule(this)).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        ImmersionBar.with(this).statusBarView(_$_findCachedViewById(C4334R.C4339id.v_status)).statusBarDarkFont(true, 0.2f).init();
        ((BannerViewPager) _$_findCachedViewById(C4334R.C4339id.viewpager)).setScrollable(false);
        initUploadView();
        ((ImageView) _$_findCachedViewById(C4334R.C4339id.iv_back)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.MyApplyMovieMainActivity$initWidget$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyApplyMovieMainActivity.this.onLeftTitleClick();
            }
        });
        ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_edit)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.MyApplyMovieMainActivity$initWidget$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z;
                boolean z2;
                if (MyApplyMovieMainActivity.this.getDataSize() != 0) {
                    MyApplyMovieMainActivity myApplyMovieMainActivity = MyApplyMovieMainActivity.this;
                    z = myApplyMovieMainActivity.isEdit;
                    myApplyMovieMainActivity.isEdit = !z;
                    MyApplyMovieMainActivity myApplyMovieMainActivity2 = MyApplyMovieMainActivity.this;
                    z2 = myApplyMovieMainActivity2.isEdit;
                    myApplyMovieMainActivity2.setStatus(z2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(@Nullable Intent intent) {
        super.onNewIntent(intent);
        MyApplyMovieMainPresenter myApplyMovieMainPresenter = (MyApplyMovieMainPresenter) this.mPresenter;
        if (myApplyMovieMainPresenter != null) {
            myApplyMovieMainPresenter.initIntent();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4334R.C4341layout.activity_my_apply_movie_main;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    @Override // com.seven.movie.community.mvp.contract.MyApplyMovieMainContract.View
    public void setViewPager(@Nullable List<? extends Fragment> list, @Nullable List<String> list2) {
        this.mNormalFragmentAdapter = new NormalFragmentAdapter(getSupportFragmentManager(), list, list2);
        ((SmartTabLayout) _$_findCachedViewById(C4334R.C4339id.sm_layout)).setCustomTabView(new PayTabProvider(C4334R.C4337color.tab_bast_styles_text_color_selector, 17));
        BannerViewPager viewpager = (BannerViewPager) _$_findCachedViewById(C4334R.C4339id.viewpager);
        Intrinsics.checkNotNullExpressionValue(viewpager, "viewpager");
        viewpager.setAdapter(this.mNormalFragmentAdapter);
        ((SmartTabLayout) _$_findCachedViewById(C4334R.C4339id.sm_layout)).setViewPager((BannerViewPager) _$_findCachedViewById(C4334R.C4339id.viewpager));
        BannerViewPager viewpager2 = (BannerViewPager) _$_findCachedViewById(C4334R.C4339id.viewpager);
        Intrinsics.checkNotNullExpressionValue(viewpager2, "viewpager");
        viewpager2.setOffscreenPageLimit(3);
        ((SmartTabLayout) _$_findCachedViewById(C4334R.C4339id.sm_layout)).setOnTabClickListener(new SmartTabLayout.OnTabClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.MyApplyMovieMainActivity$setViewPager$1
            @Override // com.seven.movie.commonres.widget.tablayout.SmartTabLayout.OnTabClickListener
            public final void onTabClicked(int i) {
                int i2;
                MyApplyMovieMainActivity.this.position = i;
                i2 = MyApplyMovieMainActivity.this.position;
                if (i2 == 1) {
                    TextView tv_edit = (TextView) MyApplyMovieMainActivity.this._$_findCachedViewById(C4334R.C4339id.tv_edit);
                    Intrinsics.checkNotNullExpressionValue(tv_edit, "tv_edit");
                    tv_edit.setVisibility(4);
                } else {
                    TextView tv_edit2 = (TextView) MyApplyMovieMainActivity.this._$_findCachedViewById(C4334R.C4339id.tv_edit);
                    Intrinsics.checkNotNullExpressionValue(tv_edit2, "tv_edit");
                    if (tv_edit2.getVisibility() == 4) {
                        TextView tv_edit3 = (TextView) MyApplyMovieMainActivity.this._$_findCachedViewById(C4334R.C4339id.tv_edit);
                        Intrinsics.checkNotNullExpressionValue(tv_edit3, "tv_edit");
                        tv_edit3.setVisibility(0);
                    }
                }
                MyApplyMovieMainActivity.this.setStatus(false);
            }
        });
    }

    public final void initUploadView() {
        ((UploadView) _$_findCachedViewById(C4334R.C4339id.up_view)).setOnUploadClickListener(new UploadView.UploadListener() { // from class: com.seven.movie.community.mvp.ui.activity.MyApplyMovieMainActivity$initUploadView$1
            @Override // com.seven.movie.commonres.widget.UploadView.UploadListener
            public void cancelUpload() {
                MyApplyMovieMainPresenter access$getMPresenter$p = MyApplyMovieMainActivity.access$getMPresenter$p(MyApplyMovieMainActivity.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.cancelUpload();
                }
            }

            @Override // com.seven.movie.commonres.widget.UploadView.UploadListener
            public void retryUpload() {
                MyApplyMovieMainPresenter access$getMPresenter$p = MyApplyMovieMainActivity.access$getMPresenter$p(MyApplyMovieMainActivity.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.retryUpload();
                }
            }
        });
    }

    @Override // com.seven.movie.community.mvp.contract.MyApplyMovieMainContract.View
    public void setData(@Nullable UploadTask uploadTask) {
        showUploadView(true);
        ((UploadView) _$_findCachedViewById(C4334R.C4339id.up_view)).setData(uploadTask);
    }

    @Override // com.seven.movie.community.mvp.contract.MyApplyMovieMainContract.View
    public void setBarProgress(int i) {
        ((UploadView) _$_findCachedViewById(C4334R.C4339id.up_view)).setProgress(i);
    }

    @Override // com.seven.movie.community.mvp.contract.MyApplyMovieMainContract.View
    public void setSuccess() {
        showUploadView(false);
    }

    @Override // com.seven.movie.community.mvp.contract.MyApplyMovieMainContract.View
    public void showUploadView(boolean z) {
        UploadView up_view = (UploadView) _$_findCachedViewById(C4334R.C4339id.up_view);
        Intrinsics.checkNotNullExpressionValue(up_view, "up_view");
        up_view.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.community.mvp.contract.MyApplyMovieMainContract.View
    @Nullable
    public BannerViewPager getBannerViewPager() {
        return (BannerViewPager) _$_findCachedViewById(C4334R.C4339id.viewpager);
    }

    public final int getDataSize() {
        List<Fragment> fragments;
        MyApplyMovieMainPresenter myApplyMovieMainPresenter = (MyApplyMovieMainPresenter) this.mPresenter;
        Fragment fragment = (myApplyMovieMainPresenter == null || (fragments = myApplyMovieMainPresenter.getFragments()) == null) ? null : fragments.get(this.position);
        if (fragment instanceof CommunityApplyMovieEditFragment) {
            return ((CommunityApplyMovieEditFragment) fragment).getDataSize();
        }
        return 0;
    }

    @Override // com.seven.movie.community.mvp.contract.MyApplyMovieMainContract.View
    public void setStatus(boolean z) {
        List<Fragment> fragments;
        this.isEdit = z;
        boolean z2 = false;
        if (this.isEdit) {
            TextView tv_edit = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_edit);
            Intrinsics.checkNotNullExpressionValue(tv_edit, "tv_edit");
            tv_edit.setText("取消");
            showUploadView(false);
        } else {
            TextView tv_edit2 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_edit);
            Intrinsics.checkNotNullExpressionValue(tv_edit2, "tv_edit");
            tv_edit2.setText("编辑");
            MyApplyMovieMainPresenter myApplyMovieMainPresenter = (MyApplyMovieMainPresenter) this.mPresenter;
            if (myApplyMovieMainPresenter != null) {
                z2 = myApplyMovieMainPresenter.isShowUploadView();
            }
            showUploadView(z2);
        }
        MyApplyMovieMainPresenter myApplyMovieMainPresenter2 = (MyApplyMovieMainPresenter) this.mPresenter;
        Fragment fragment = (myApplyMovieMainPresenter2 == null || (fragments = myApplyMovieMainPresenter2.getFragments()) == null) ? null : fragments.get(this.position);
        if (fragment instanceof CommunityApplyMovieEditFragment) {
            ((CommunityApplyMovieEditFragment) fragment).setData(Boolean.valueOf(this.isEdit));
        }
    }

    @Subscriber(tag = EventBusHub.TITLE_EDIT_CHANGE)
    public final void setTitleEditState(int i) {
        if (this.position == i && getDataSize() == 0) {
            setStatus(false);
        }
    }
}
