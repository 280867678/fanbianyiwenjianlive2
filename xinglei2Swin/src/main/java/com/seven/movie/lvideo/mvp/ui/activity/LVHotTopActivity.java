package com.seven.movie.lvideo.mvp.ui.activity;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.adapter.NormalFragmentAdapter;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerLVHotTopComponent;
import com.seven.movie.lvideo.mvp.contract.LVHotTopContract$View;
import com.seven.movie.lvideo.mvp.model.entity.SortRankRule;
import com.seven.movie.lvideo.mvp.presenter.LVHotTopPresenter;
import com.seven.movie.lvideo.mvp.ui.fragment.HotTopListFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Route(path = "/little_video/LVHotTopActivity")
public class LVHotTopActivity extends HLWBaseActivity<LVHotTopPresenter> implements LVHotTopContract$View {
    NormalFragmentAdapter adapter;
    List<Fragment> mFragments = new ArrayList();
    int[] queryType = new int[]{SortRankRule.TYPE_LIKE, SortRankRule.TYPE_COMMENT, SortRankRule.TYPE_NEW};
    @BindView(2131428258)
    SmartTabLayout stKind;
    List<String> titles = Arrays.asList(new String[]{"日榜", "周榜", "月榜"});
    @BindView(2131428738)
    ViewPager vpInfoList;

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerLVHotTopComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_lvhot_top;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("热度榜");
        this.mTitleBarView.chooseWhiteTheme();
    }

    protected void initWidget() {
        super.initWidget();
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ButterKnife.bind(this);
    }

    public void initTitle(int i) {
        int i2;
        this.mTitleBarView.updateTitle(i == SortRankRule.TYPE_PLAY ? "热度榜" : "热门榜单");
        int i3 = 0;
        if (i != SortRankRule.TYPE_PLAY) {
            this.titles = Arrays.asList(new String[]{"点赞榜", "讨论榜", "上新榜"});
            int i4 = 0;
            i2 = 0;
            while (true) {
                int[] iArr = this.queryType;
                if (i4 >= iArr.length) {
                    break;
                }
                if (i == iArr[i4]) {
                    i2 = i4;
                }
                i4++;
            }
        } else {
            i2 = 0;
        }
        while (i3 < this.titles.size()) {
            Fragment hotTopListFragment = new HotTopListFragment();
            Bundle bundle = new Bundle();
            Parcelable sortRankRule = new SortRankRule(1, SortRankRule.TYPE_PLAY);
            if (i == SortRankRule.TYPE_PLAY) {
                sortRankRule.setDateType(i3 + 1);
            } else {
                sortRankRule.setQueryType(this.queryType[i3]);
            }
            bundle.putParcelable(ApiConstant.DATA, sortRankRule);
            hotTopListFragment.setArguments(bundle);
            this.mFragments.add(hotTopListFragment);
            i3++;
        }
        this.adapter = new NormalFragmentAdapter(getSupportFragmentManager(), this.mFragments, this.titles);
        this.vpInfoList.setAdapter(this.adapter);
        this.stKind.setViewPager(this.vpInfoList);
        if (i2 > 0) {
            this.vpInfoList.setCurrentItem(i2);
        }
    }
}
