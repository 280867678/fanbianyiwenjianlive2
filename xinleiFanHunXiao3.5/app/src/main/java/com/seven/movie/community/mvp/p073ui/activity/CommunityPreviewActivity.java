package com.seven.movie.community.mvp.p073ui.activity;

import android.annotation.TargetApi;
import android.app.SharedElementCallback;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.community.bean.rep.CommunityTypeItem;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.contract.CommunityPreviewContract;
import com.seven.movie.community.mvp.p073ui.adapter.IndicatorAdapter;
import com.seven.movie.community.mvp.p073ui.fragment.ImagePreviewFragment;
import com.seven.movie.community.mvp.presenter.CommunityPreviewPresenter;
import com.seven.movie.community.p072di.component.DaggerCommunityPreviewComponent;
import com.seven.movie.community.p072di.module.CommunityPreviewModule;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.CommunityComponent.COMMUNITY_PREVIEW_ACTIVITY)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u001a\u001bB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0014J\b\u0010\u0013\u001a\u00020\u0011H\u0014J\b\u0010\u0014\u001a\u00020\u0011H\u0016J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0011H\u0002J\b\u0010\u0019\u001a\u00020\u0011H\u0017R$\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/activity/CommunityPreviewActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/community/mvp/presenter/CommunityPreviewPresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityPreviewContract$View;", "()V", "data", "", "Lcom/seven/movie/commonservice/community/bean/rep/CommunityTypeItem;", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "previewAdapter", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "getLayoutId", "", "initAdapter", "", "initTitleBarView", "initWidget", "onBackPressed", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "stopTransition", "supportFinishAfterTransition", "Companion", "PagerAdapter", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.activity.CommunityPreviewActivity */
/* loaded from: classes11.dex */
public final class CommunityPreviewActivity extends HLWBaseActivity<CommunityPreviewPresenter> implements CommunityPreviewContract.View {
    public static final Companion Companion = new Companion(null);
    @NotNull
    public static final String DATA = "community_preview_data";
    @NotNull
    public static final String SELECT = "community_preview_select";
    private HashMap _$_findViewCache;
    @Nullable
    private List<CommunityTypeItem> data;
    private FragmentStatePagerAdapter previewAdapter;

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

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/activity/CommunityPreviewActivity$Companion;", "", "()V", ApiConstant.DATA, "", "SELECT", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.community.mvp.ui.activity.CommunityPreviewActivity$Companion */
    /* loaded from: classes11.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Nullable
    public final List<CommunityTypeItem> getData() {
        return this.data;
    }

    public final void setData(@Nullable List<CommunityTypeItem> list) {
        this.data = list;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCommunityPreviewComponent.builder().appComponent(appComponent).communityPreviewModule(new CommunityPreviewModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4334R.C4341layout.activity_community_preview;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initAdapter();
    }

    private final void initAdapter() {
        this.data = getIntent().getParcelableArrayListExtra(DATA);
        final int intExtra = getIntent().getIntExtra(SELECT, 0);
        stopTransition();
        this.previewAdapter = new PagerAdapter();
        ViewPager view_pager = (ViewPager) _$_findCachedViewById(C4334R.C4339id.view_pager);
        Intrinsics.checkNotNullExpressionValue(view_pager, "view_pager");
        view_pager.setAdapter(this.previewAdapter);
        ViewPager view_pager2 = (ViewPager) _$_findCachedViewById(C4334R.C4339id.view_pager);
        Intrinsics.checkNotNullExpressionValue(view_pager2, "view_pager");
        view_pager2.setCurrentItem(intExtra);
        if (Build.VERSION.SDK_INT >= 21) {
            setEnterSharedElementCallback(new SharedElementCallback() { // from class: com.seven.movie.community.mvp.ui.activity.CommunityPreviewActivity$initAdapter$1
                @Override // android.app.SharedElementCallback
                public void onMapSharedElements(@NotNull List<String> names, @NotNull Map<String, View> sharedElements) {
                    String str;
                    FragmentStatePagerAdapter fragmentStatePagerAdapter;
                    Object obj;
                    Intrinsics.checkNotNullParameter(names, "names");
                    Intrinsics.checkNotNullParameter(sharedElements, "sharedElements");
                    List<CommunityTypeItem> data = CommunityPreviewActivity.this.getData();
                    Intrinsics.checkNotNull(data);
                    CommunityTypeItem communityTypeItem = data.get(intExtra);
                    if (communityTypeItem == null || (str = communityTypeItem.getImageShareKey()) == null) {
                        str = "";
                    }
                    fragmentStatePagerAdapter = CommunityPreviewActivity.this.previewAdapter;
                    if (fragmentStatePagerAdapter != null) {
                        ViewPager view_pager3 = (ViewPager) CommunityPreviewActivity.this._$_findCachedViewById(C4334R.C4339id.view_pager);
                        Intrinsics.checkNotNullExpressionValue(view_pager3, "view_pager");
                        obj = fragmentStatePagerAdapter.instantiateItem((ViewGroup) ((ViewPager) CommunityPreviewActivity.this._$_findCachedViewById(C4334R.C4339id.view_pager)), view_pager3.getCurrentItem());
                    } else {
                        obj = null;
                    }
                    if (obj != null) {
                        sharedElements.clear();
                        View sharedElement = ((ImagePreviewFragment) obj).getSharedElement();
                        if (sharedElement != null) {
                            sharedElements.put(str, sharedElement);
                            return;
                        }
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.fragment.ImagePreviewFragment");
                }
            });
        }
        List<CommunityTypeItem> list = this.data;
        if (list != null) {
            RecyclerView rv_view_indicator = (RecyclerView) _$_findCachedViewById(C4334R.C4339id.rv_view_indicator);
            Intrinsics.checkNotNullExpressionValue(rv_view_indicator, "rv_view_indicator");
            rv_view_indicator.setVisibility(list.size() > 1 ? 0 : 8);
            RecyclerView rv_view_indicator2 = (RecyclerView) _$_findCachedViewById(C4334R.C4339id.rv_view_indicator);
            Intrinsics.checkNotNullExpressionValue(rv_view_indicator2, "rv_view_indicator");
            rv_view_indicator2.setLayoutManager(new LinearLayoutManager(this, 0, false));
            IndicatorAdapter indicatorAdapter = new IndicatorAdapter();
            ViewPager view_pager3 = (ViewPager) _$_findCachedViewById(C4334R.C4339id.view_pager);
            Intrinsics.checkNotNullExpressionValue(view_pager3, "view_pager");
            indicatorAdapter.setupViewPager(view_pager3, intExtra);
            RecyclerView rv_view_indicator3 = (RecyclerView) _$_findCachedViewById(C4334R.C4339id.rv_view_indicator);
            Intrinsics.checkNotNullExpressionValue(rv_view_indicator3, "rv_view_indicator");
            rv_view_indicator3.setAdapter(indicatorAdapter);
            indicatorAdapter.setNewData(this.data);
        }
    }

    private final void stopTransition() {
        if (Build.VERSION.SDK_INT >= 21) {
            postponeEnterTransition();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity
    @TargetApi(22)
    public void supportFinishAfterTransition() {
        String str;
        Intent intent = new Intent();
        ViewPager view_pager = (ViewPager) _$_findCachedViewById(C4334R.C4339id.view_pager);
        Intrinsics.checkNotNullExpressionValue(view_pager, "view_pager");
        int currentItem = view_pager.getCurrentItem();
        RankDataHelper rankDataHelper = RankDataHelper.INSTANCE;
        List<CommunityTypeItem> list = this.data;
        Intrinsics.checkNotNull(list);
        CommunityTypeItem communityTypeItem = list.get(currentItem);
        if (communityTypeItem == null || (str = communityTypeItem.getImageShareKey()) == null) {
            str = "";
        }
        rankDataHelper.setImageShareKey(str);
        ViewPager view_pager2 = (ViewPager) _$_findCachedViewById(C4334R.C4339id.view_pager);
        Intrinsics.checkNotNullExpressionValue(view_pager2, "view_pager");
        intent.putExtra("index", view_pager2.getCurrentItem());
        setResult(-1, intent);
        super.supportFinishAfterTransition();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        String str;
        Intent intent = new Intent();
        ViewPager view_pager = (ViewPager) _$_findCachedViewById(C4334R.C4339id.view_pager);
        Intrinsics.checkNotNullExpressionValue(view_pager, "view_pager");
        int currentItem = view_pager.getCurrentItem();
        RankDataHelper rankDataHelper = RankDataHelper.INSTANCE;
        List<CommunityTypeItem> list = this.data;
        Intrinsics.checkNotNull(list);
        CommunityTypeItem communityTypeItem = list.get(currentItem);
        if (communityTypeItem == null || (str = communityTypeItem.getImageShareKey()) == null) {
            str = "";
        }
        rankDataHelper.setImageShareKey(str);
        ViewPager view_pager2 = (ViewPager) _$_findCachedViewById(C4334R.C4339id.view_pager);
        Intrinsics.checkNotNullExpressionValue(view_pager2, "view_pager");
        intent.putExtra("index", view_pager2.getCurrentItem());
        setResult(-1, intent);
        super.supportFinishAfterTransition();
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/activity/CommunityPreviewActivity$PagerAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "(Lcom/seven/movie/community/mvp/ui/activity/CommunityPreviewActivity;)V", "getCount", "", "getItem", "Landroidx/fragment/app/Fragment;", "position", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.community.mvp.ui.activity.CommunityPreviewActivity$PagerAdapter */
    /* loaded from: classes11.dex */
    public final class PagerAdapter extends FragmentStatePagerAdapter {
        public PagerAdapter() {
            super(CommunityPreviewActivity.this.getSupportFragmentManager());
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        @NotNull
        public Fragment getItem(int i) {
            ImagePreviewFragment.Companion companion = ImagePreviewFragment.Companion;
            List<CommunityTypeItem> data = CommunityPreviewActivity.this.getData();
            Intrinsics.checkNotNull(data);
            CommunityTypeItem communityTypeItem = data.get(i);
            Intrinsics.checkNotNull(communityTypeItem);
            String imageShareKey = communityTypeItem.getImageShareKey();
            List<CommunityTypeItem> data2 = CommunityPreviewActivity.this.getData();
            Intrinsics.checkNotNull(data2);
            CommunityTypeItem communityTypeItem2 = data2.get(i);
            Intrinsics.checkNotNull(communityTypeItem2);
            return companion.newFragment(imageShareKey, communityTypeItem2.getUrl());
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            List<CommunityTypeItem> data = CommunityPreviewActivity.this.getData();
            Intrinsics.checkNotNull(data);
            return data.size();
        }
    }
}
