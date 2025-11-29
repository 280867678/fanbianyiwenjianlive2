package com.seven.movie.lvideo.mvp.ui.activity;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.adapter.NormalFragmentAdapter;
import com.seven.movie.commonres.widget.TitleTheme;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerTitleLVideoComponent;
import com.seven.movie.lvideo.mvp.contract.TitleLVideoContract$View;
import com.seven.movie.lvideo.mvp.presenter.TitleLVideoPresenter;
import com.seven.movie.lvideo.mvp.ui.fragment.TagListFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Route(path = "/little_video/TitleLVideoActivity")
public class TitleLVideoActivity extends HLWBaseActivity<TitleLVideoPresenter> implements TitleLVideoContract$View {
    NormalFragmentAdapter adapter;
    List<Fragment> mFragments = new ArrayList();
    @BindView(2131428258)
    SmartTabLayout stKind;
    List<String> titles = Arrays.asList(new String[]{"最新", "最热"});
    @BindView(2131428739)
    ViewPager vpList;

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerTitleLVideoComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.fragment_title_lvideo;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("");
        this.mTitleBarView.chooseWhiteTheme();
    }

    public void setTitle(String str) {
        TitleTheme titleTheme = this.mTitleBarView;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("#");
        stringBuilder.append(str);
        titleTheme.updateTitle(stringBuilder.toString());
        int i = 0;
        while (i < this.titles.size()) {
            Fragment tagListFragment = new TagListFragment();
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

    public void initWidget() {
        super.initWidget();
        ((TitleLVideoPresenter) this.mPresenter).initData(getIntent());
    }
}
