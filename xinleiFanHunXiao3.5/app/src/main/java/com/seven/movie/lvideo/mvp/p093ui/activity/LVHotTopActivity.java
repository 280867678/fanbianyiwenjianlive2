package com.seven.movie.lvideo.mvp.p093ui.activity;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.adapter.NormalFragmentAdapter;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.LVHotTopContract;
import com.seven.movie.lvideo.mvp.model.entity.SortRankRule;
import com.seven.movie.lvideo.mvp.p093ui.fragment.HotTopListFragment;
import com.seven.movie.lvideo.mvp.presenter.LVHotTopPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerLVHotTopComponent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Route(path = RouterHub.LVideo.HOT_TOP_ACTIVITY)
/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.LVHotTopActivity */
/* loaded from: classes14.dex */
public class LVHotTopActivity extends HLWBaseActivity<LVHotTopPresenter> implements LVHotTopContract.View {
    NormalFragmentAdapter adapter;
    @BindView(2131428264)
    SmartTabLayout stKind;
    @BindView(2131428745)
    ViewPager vpInfoList;
    List<String> titles = Arrays.asList("日榜", "周榜", "月榜");
    int[] queryType = {SortRankRule.TYPE_LIKE, SortRankRule.TYPE_COMMENT, SortRankRule.TYPE_NEW};
    List<Fragment> mFragments = new ArrayList();

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerLVHotTopComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4717R.C4724layout.activity_lvhot_top;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("热度榜");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ButterKnife.bind(this);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.LVHotTopContract.View
    public void initTitle(int i) {
        int i2;
        this.mTitleBarView.updateTitle(i == SortRankRule.TYPE_PLAY ? "热度榜" : "热门榜单");
        if (i != SortRankRule.TYPE_PLAY) {
            this.titles = Arrays.asList("点赞榜", "讨论榜", "上新榜");
            int i3 = 0;
            i2 = 0;
            while (true) {
                int[] iArr = this.queryType;
                if (i3 >= iArr.length) {
                    break;
                }
                if (i == iArr[i3]) {
                    i2 = i3;
                }
                i3++;
            }
        } else {
            i2 = 0;
        }
        for (int i4 = 0; i4 < this.titles.size(); i4++) {
            Fragment hotTopListFragment = new HotTopListFragment();
            Bundle bundle = new Bundle();
            SortRankRule sortRankRule = new SortRankRule(1, SortRankRule.TYPE_PLAY);
            if (i == SortRankRule.TYPE_PLAY) {
                sortRankRule.setDateType(i4 + 1);
            } else {
                sortRankRule.setQueryType(this.queryType[i4]);
            }
            bundle.putParcelable(ApiConstant.DATA, sortRankRule);
            hotTopListFragment.setArguments(bundle);
            this.mFragments.add(hotTopListFragment);
        }
        this.adapter = new NormalFragmentAdapter(getSupportFragmentManager(), this.mFragments, this.titles);
        this.vpInfoList.setAdapter(this.adapter);
        this.stKind.setViewPager(this.vpInfoList);
        if (i2 > 0) {
            this.vpInfoList.setCurrentItem(i2);
        }
    }
}
