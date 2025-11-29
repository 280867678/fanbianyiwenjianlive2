package com.seven.movie.lvideo.mvp.p093ui.activity;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.adapter.NormalFragmentAdapter;
import com.seven.movie.commonres.widget.TitleTheme;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.lvideo.C4721R;
import com.seven.movie.lvideo.mvp.contract.TitleLVideoContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.TagListFragment;
import com.seven.movie.lvideo.mvp.presenter.TitleLVideoPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerTitleLVideoComponent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Route(path = RouterHub.LVideo.LVIDEO_TITLELVIDEO_ACTIVITY)
/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.TitleLVideoActivity */
/* loaded from: classes14.dex */
public class TitleLVideoActivity extends HLWBaseActivity<TitleLVideoPresenter> implements TitleLVideoContract.View {
    NormalFragmentAdapter adapter;
    @BindView(2131428258)
    SmartTabLayout stKind;
    @BindView(2131428739)
    ViewPager vpList;
    List<Fragment> mFragments = new ArrayList();
    List<String> titles = Arrays.asList("最新", "最热");

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerTitleLVideoComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4721R.C4728layout.fragment_title_lvideo;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("");
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.TitleLVideoContract.View
    public void setTitle(String str) {
        TitleTheme titleTheme = this.mTitleBarView;
        titleTheme.updateTitle("#" + str);
        int i = 0;
        while (i < this.titles.size()) {
            TagListFragment tagListFragment = new TagListFragment();
            Bundle bundle = new Bundle();
            i++;
            bundle.putInt("type", i);
            bundle.putString(ApiConstant.DATA, str);
            tagListFragment.setArguments(bundle);
            this.mFragments.add(tagListFragment);
        }
        this.adapter = new NormalFragmentAdapter(getSupportFragmentManager(), this.mFragments, this.titles);
        this.vpList.setAdapter(this.adapter);
        this.stKind.setViewPager(this.vpList);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        ((TitleLVideoPresenter) this.mPresenter).initData(getIntent());
    }
}
