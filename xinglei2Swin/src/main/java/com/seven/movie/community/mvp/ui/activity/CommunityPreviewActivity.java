package com.seven.movie.community.mvp.ui.activity;

import android.annotation.TargetApi;
import android.content.Intent;
import android.os.Build.VERSION;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonservice.community.bean.rep.CommunityTypeItem;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.community.R;
import com.seven.movie.community.di.component.DaggerCommunityPreviewComponent;
import com.seven.movie.community.di.module.CommunityPreviewModule;
import com.seven.movie.community.mvp.contract.CommunityPreviewContract$View;
import com.seven.movie.community.mvp.presenter.CommunityPreviewPresenter;
import com.seven.movie.community.mvp.ui.adapter.IndicatorAdapter;
import com.seven.movie.community.mvp.ui.fragment.ImagePreviewFragment;
import com.seven.movie.community.mvp.ui.fragment.ImagePreviewFragment$Companion;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/community/CommunityPreviewActivity")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u001a\u001bB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0014J\b\u0010\u0013\u001a\u00020\u0011H\u0014J\b\u0010\u0014\u001a\u00020\u0011H\u0016J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0011H\u0002J\b\u0010\u0019\u001a\u00020\u0011H\u0017R$\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/seven/movie/community/mvp/ui/activity/CommunityPreviewActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/community/mvp/presenter/CommunityPreviewPresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityPreviewContract$View;", "()V", "data", "", "Lcom/seven/movie/commonservice/community/bean/rep/CommunityTypeItem;", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "previewAdapter", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "getLayoutId", "", "initAdapter", "", "initTitleBarView", "initWidget", "onBackPressed", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "stopTransition", "supportFinishAfterTransition", "Companion", "PagerAdapter", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityPreviewActivity extends HLWBaseActivity<CommunityPreviewPresenter> implements CommunityPreviewContract$View {
    public static final CommunityPreviewActivity$Companion Companion = new CommunityPreviewActivity$Companion(null);
    @NotNull
    public static final String DATA = "community_preview_data";
    @NotNull
    public static final String SELECT = "community_preview_select";
    private HashMap _$_findViewCache;
    @Nullable
    private List<CommunityTypeItem> data;
    private FragmentStatePagerAdapter previewAdapter;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"Lcom/seven/movie/community/mvp/ui/activity/CommunityPreviewActivity$PagerAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "(Lcom/seven/movie/community/mvp/ui/activity/CommunityPreviewActivity;)V", "getCount", "", "getItem", "Landroidx/fragment/app/Fragment;", "position", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public final class PagerAdapter extends FragmentStatePagerAdapter {
        public PagerAdapter() {
            super(CommunityPreviewActivity.this.getSupportFragmentManager());
        }

        @NotNull
        public Fragment getItem(int i) {
            ImagePreviewFragment$Companion imagePreviewFragment$Companion = ImagePreviewFragment.Companion;
            List data = CommunityPreviewActivity.this.getData();
            Intrinsics.checkNotNull(data);
            Object obj = data.get(i);
            Intrinsics.checkNotNull(obj);
            String imageShareKey = ((CommunityTypeItem) obj).getImageShareKey();
            List data2 = CommunityPreviewActivity.this.getData();
            Intrinsics.checkNotNull(data2);
            i = data2.get(i);
            Intrinsics.checkNotNull(i);
            return imagePreviewFragment$Companion.newFragment(imageShareKey, ((CommunityTypeItem) i).getUrl());
        }

        public int getCount() {
            List data = CommunityPreviewActivity.this.getData();
            Intrinsics.checkNotNull(data);
            return data.size();
        }
    }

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

    @Nullable
    public final List<CommunityTypeItem> getData() {
        return this.data;
    }

    public final void setData(@Nullable List<CommunityTypeItem> list) {
        this.data = list;
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCommunityPreviewComponent.builder().appComponent(appComponent).communityPreviewModule(new CommunityPreviewModule(this)).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_community_preview;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    protected void initWidget() {
        super.initWidget();
        initAdapter();
    }

    private final void initAdapter() {
        this.data = getIntent().getParcelableArrayListExtra(DATA);
        int intExtra = getIntent().getIntExtra(SELECT, 0);
        stopTransition();
        this.previewAdapter = new PagerAdapter();
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.view_pager);
        String str = "view_pager";
        Intrinsics.checkNotNullExpressionValue(viewPager, str);
        viewPager.setAdapter(this.previewAdapter);
        viewPager = (ViewPager) _$_findCachedViewById(R.id.view_pager);
        Intrinsics.checkNotNullExpressionValue(viewPager, str);
        viewPager.setCurrentItem(intExtra);
        if (VERSION.SDK_INT >= 21) {
            setEnterSharedElementCallback(new CommunityPreviewActivity$initAdapter$1(this, intExtra));
        }
        List list = this.data;
        if (list != null) {
            RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_view_indicator);
            String str2 = "rv_view_indicator";
            Intrinsics.checkNotNullExpressionValue(recyclerView, str2);
            recyclerView.setVisibility(list.size() > 1 ? 0 : 8);
            RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.rv_view_indicator);
            Intrinsics.checkNotNullExpressionValue(recyclerView2, str2);
            recyclerView2.setLayoutManager(new LinearLayoutManager(this, 0, false));
            Adapter indicatorAdapter = new IndicatorAdapter();
            viewPager = (ViewPager) _$_findCachedViewById(R.id.view_pager);
            Intrinsics.checkNotNullExpressionValue(viewPager, str);
            indicatorAdapter.setupViewPager(viewPager, intExtra);
            RecyclerView recyclerView3 = (RecyclerView) _$_findCachedViewById(R.id.rv_view_indicator);
            Intrinsics.checkNotNullExpressionValue(recyclerView3, str2);
            recyclerView3.setAdapter(indicatorAdapter);
            indicatorAdapter.setNewData(this.data);
        }
    }

    private final void stopTransition() {
        if (VERSION.SDK_INT >= 21) {
            postponeEnterTransition();
        }
    }

    @TargetApi(22)
    public void supportFinishAfterTransition() {
        String imageShareKey;
        Intent intent = new Intent();
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.view_pager);
        String str = "view_pager";
        Intrinsics.checkNotNullExpressionValue(viewPager, str);
        int currentItem = viewPager.getCurrentItem();
        RankDataHelper rankDataHelper = RankDataHelper.INSTANCE;
        List list = this.data;
        Intrinsics.checkNotNull(list);
        CommunityTypeItem communityTypeItem = (CommunityTypeItem) list.get(currentItem);
        if (communityTypeItem != null) {
            imageShareKey = communityTypeItem.getImageShareKey();
            if (imageShareKey != null) {
                rankDataHelper.setImageShareKey(imageShareKey);
                viewPager = (ViewPager) _$_findCachedViewById(R.id.view_pager);
                Intrinsics.checkNotNullExpressionValue(viewPager, str);
                intent.putExtra("index", viewPager.getCurrentItem());
                setResult(-1, intent);
                super.supportFinishAfterTransition();
            }
        }
        imageShareKey = "";
        rankDataHelper.setImageShareKey(imageShareKey);
        viewPager = (ViewPager) _$_findCachedViewById(R.id.view_pager);
        Intrinsics.checkNotNullExpressionValue(viewPager, str);
        intent.putExtra("index", viewPager.getCurrentItem());
        setResult(-1, intent);
        super.supportFinishAfterTransition();
    }

    public void onBackPressed() {
        String imageShareKey;
        Intent intent = new Intent();
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.view_pager);
        String str = "view_pager";
        Intrinsics.checkNotNullExpressionValue(viewPager, str);
        int currentItem = viewPager.getCurrentItem();
        RankDataHelper rankDataHelper = RankDataHelper.INSTANCE;
        List list = this.data;
        Intrinsics.checkNotNull(list);
        CommunityTypeItem communityTypeItem = (CommunityTypeItem) list.get(currentItem);
        if (communityTypeItem != null) {
            imageShareKey = communityTypeItem.getImageShareKey();
            if (imageShareKey != null) {
                rankDataHelper.setImageShareKey(imageShareKey);
                viewPager = (ViewPager) _$_findCachedViewById(R.id.view_pager);
                Intrinsics.checkNotNullExpressionValue(viewPager, str);
                intent.putExtra("index", viewPager.getCurrentItem());
                setResult(-1, intent);
                super.supportFinishAfterTransition();
            }
        }
        imageShareKey = "";
        rankDataHelper.setImageShareKey(imageShareKey);
        viewPager = (ViewPager) _$_findCachedViewById(R.id.view_pager);
        Intrinsics.checkNotNullExpressionValue(viewPager, str);
        intent.putExtra("index", viewPager.getCurrentItem());
        setResult(-1, intent);
        super.supportFinishAfterTransition();
    }
}
