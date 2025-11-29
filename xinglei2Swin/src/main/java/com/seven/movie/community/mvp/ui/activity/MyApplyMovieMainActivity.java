package com.seven.movie.community.mvp.ui.activity;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.di.component.AppComponent;
import com.ms.banner.view.BannerViewPager;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.adapter.NormalFragmentAdapter;
import com.seven.movie.commonres.provider.PayTabProvider;
import com.seven.movie.commonres.widget.UploadView;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.community.R;
import com.seven.movie.community.di.component.DaggerMyApplyMovieMainComponent;
import com.seven.movie.community.di.module.MyApplyMovieMainModule;
import com.seven.movie.community.mvp.contract.MyApplyMovieMainContract$View;
import com.seven.movie.community.mvp.presenter.MyApplyMovieMainPresenter;
import com.seven.movie.community.mvp.ui.fragment.CommunityApplyMovieEditFragment;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0006\u0010\r\u001a\u00020\nJ\b\u0010\u000e\u001a\u00020\nH\u0014J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\u0006\u0010\u0011\u001a\u00020\u0010J\b\u0010\u0012\u001a\u00020\u0010H\u0014J\u0012\u0010\u0013\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\nH\u0016J\u0012\u0010\u0018\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0006H\u0016J\b\u0010\u001d\u001a\u00020\u0010H\u0016J\u0010\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\nH\u0007J(\u0010 \u001a\u00020\u00102\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\"H\u0016J\u0010\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/seven/movie/community/mvp/ui/activity/MyApplyMovieMainActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/community/mvp/presenter/MyApplyMovieMainPresenter;", "Lcom/seven/movie/community/mvp/contract/MyApplyMovieMainContract$View;", "()V", "isEdit", "", "mNormalFragmentAdapter", "Lcom/seven/movie/commonres/adapter/NormalFragmentAdapter;", "position", "", "getBannerViewPager", "Lcom/ms/banner/view/BannerViewPager;", "getDataSize", "getLayoutId", "initTitleBarView", "", "initUploadView", "initWidget", "onNewIntent", "intent", "Landroid/content/Intent;", "setBarProgress", "progress", "setData", "uploadTask", "Lcom/seven/movie/commonservice/lvideo/service/UploadTask;", "setStatus", "isEdit1", "setSuccess", "setTitleEditState", "type", "setViewPager", "mFragments", "", "Landroidx/fragment/app/Fragment;", "titles", "", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showUploadView", "show", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/community/MyApplyMovieMainActivity")
public final class MyApplyMovieMainActivity extends HLWBaseActivity<MyApplyMovieMainPresenter> implements MyApplyMovieMainContract$View {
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerMyApplyMovieMainComponent.builder().appComponent(appComponent).myApplyMovieMainModule(new MyApplyMovieMainModule(this)).build().inject(this);
    }

    protected void initWidget() {
        super.initWidget();
        ImmersionBar.with(this).statusBarView(_$_findCachedViewById(R.id.v_status)).statusBarDarkFont(true, 0.2f).init();
        ((BannerViewPager) _$_findCachedViewById(R.id.viewpager)).setScrollable(false);
        initUploadView();
        ((ImageView) _$_findCachedViewById(R.id.iv_back)).setOnClickListener(new MyApplyMovieMainActivity$initWidget$1(this));
        ((TextView) _$_findCachedViewById(R.id.tv_edit)).setOnClickListener(new MyApplyMovieMainActivity$initWidget$2(this));
    }

    protected void onNewIntent(@Nullable Intent intent) {
        super.onNewIntent(intent);
        MyApplyMovieMainPresenter myApplyMovieMainPresenter = (MyApplyMovieMainPresenter) this.mPresenter;
        if (myApplyMovieMainPresenter != null) {
            myApplyMovieMainPresenter.initIntent();
        }
    }

    protected int getLayoutId() {
        return R.layout.activity_my_apply_movie_main;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    public void setViewPager(@Nullable List<? extends Fragment> list, @Nullable List<String> list2) {
        this.mNormalFragmentAdapter = new NormalFragmentAdapter(getSupportFragmentManager(), list, list2);
        ((SmartTabLayout) _$_findCachedViewById(R.id.sm_layout)).setCustomTabView(new PayTabProvider(R.color.tab_bast_styles_text_color_selector, 17));
        BannerViewPager bannerViewPager = (BannerViewPager) _$_findCachedViewById(R.id.viewpager);
        list2 = "viewpager";
        Intrinsics.checkNotNullExpressionValue(bannerViewPager, list2);
        bannerViewPager.setAdapter(this.mNormalFragmentAdapter);
        ((SmartTabLayout) _$_findCachedViewById(R.id.sm_layout)).setViewPager((BannerViewPager) _$_findCachedViewById(R.id.viewpager));
        bannerViewPager = (BannerViewPager) _$_findCachedViewById(R.id.viewpager);
        Intrinsics.checkNotNullExpressionValue(bannerViewPager, list2);
        bannerViewPager.setOffscreenPageLimit(3);
        ((SmartTabLayout) _$_findCachedViewById(R.id.sm_layout)).setOnTabClickListener(new MyApplyMovieMainActivity$setViewPager$1(this));
    }

    public final void initUploadView() {
        ((UploadView) _$_findCachedViewById(R.id.up_view)).setOnUploadClickListener(new MyApplyMovieMainActivity$initUploadView$1(this));
    }

    public void setData(@Nullable UploadTask uploadTask) {
        showUploadView(true);
        ((UploadView) _$_findCachedViewById(R.id.up_view)).setData(uploadTask);
    }

    public void setBarProgress(int i) {
        ((UploadView) _$_findCachedViewById(R.id.up_view)).setProgress(i);
    }

    public void setSuccess() {
        showUploadView(false);
    }

    public void showUploadView(boolean z) {
        UploadView uploadView = (UploadView) _$_findCachedViewById(R.id.up_view);
        Intrinsics.checkNotNullExpressionValue(uploadView, "up_view");
        uploadView.setVisibility(z ? false : true);
    }

    @Nullable
    public BannerViewPager getBannerViewPager() {
        return (BannerViewPager) _$_findCachedViewById(R.id.viewpager);
    }

    public final int getDataSize() {
        Fragment fragment;
        MyApplyMovieMainPresenter myApplyMovieMainPresenter = (MyApplyMovieMainPresenter) this.mPresenter;
        if (myApplyMovieMainPresenter != null) {
            List fragments = myApplyMovieMainPresenter.getFragments();
            if (fragments != null) {
                fragment = (Fragment) fragments.get(this.position);
                return fragment instanceof CommunityApplyMovieEditFragment ? ((CommunityApplyMovieEditFragment) fragment).getDataSize() : 0;
            }
        }
        fragment = null;
        if (fragment instanceof CommunityApplyMovieEditFragment) {
        }
    }

    public void setStatus(boolean z) {
        MyApplyMovieMainPresenter myApplyMovieMainPresenter;
        this.isEdit = z;
        boolean z2 = false;
        String str = "tv_edit";
        TextView textView;
        if (this.isEdit) {
            textView = (TextView) _$_findCachedViewById(R.id.tv_edit);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setText("取消");
            showUploadView(false);
        } else {
            textView = (TextView) _$_findCachedViewById(R.id.tv_edit);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setText("编辑");
            myApplyMovieMainPresenter = (MyApplyMovieMainPresenter) this.mPresenter;
            if (myApplyMovieMainPresenter != null) {
                z2 = myApplyMovieMainPresenter.isShowUploadView();
            }
            showUploadView(z2);
        }
        myApplyMovieMainPresenter = (MyApplyMovieMainPresenter) this.mPresenter;
        if (myApplyMovieMainPresenter != null) {
            z = myApplyMovieMainPresenter.getFragments();
            if (z) {
                z = (Fragment) z.get(this.position);
                if (z instanceof CommunityApplyMovieEditFragment) {
                    ((CommunityApplyMovieEditFragment) z).setData(Boolean.valueOf(this.isEdit));
                }
            }
        }
        z = false;
        if (z instanceof CommunityApplyMovieEditFragment) {
            ((CommunityApplyMovieEditFragment) z).setData(Boolean.valueOf(this.isEdit));
        }
    }

    @Subscriber(tag = "title_edit_change")
    public final void setTitleEditState(int i) {
        if (this.position == i && getDataSize() == 0) {
            setStatus(0);
        }
    }
}
