package com.seven.movie.lvideo.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.adapter.NormalFragmentAdapter;
import com.seven.movie.commonres.listener.RefreshTotalNumListener;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerMyLVideoWorksComponent;
import com.seven.movie.lvideo.mvp.contract.MyLVideoWorksContract$View;
import com.seven.movie.lvideo.mvp.presenter.MyLVideoWorksPresenter;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.simple.eventbus.Subscriber;

@Route(path = "/little_video/MyLVideoWorksFragment")
public class MyLVideoWorksFragment extends HLWBaseFragment<MyLVideoWorksPresenter> implements MyLVideoWorksContract$View, RefreshTotalNumListener {
    public static final int REVIEW_POSITION = 1;
    NormalFragmentAdapter adapter;
    private boolean isEdit = false;
    private boolean isTop = false;
    List<Fragment> mFragments = new ArrayList();
    public int position = 0;
    @BindView(2131428260)
    SmartTabLayout stWorks;
    List<String> titles = Arrays.asList(new String[]{"上架", "审核", "下架"});
    @BindView(2131428744)
    ViewPager vpWorks;

    protected boolean providerTabPage() {
        return true;
    }

    public void setData(@Nullable Object obj) {
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerMyLVideoWorksComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.activity_my_l_video_works, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
    }

    public void setStatusAndTop(boolean z, boolean z2) {
        this.isEdit = z;
        setStatus(this.isEdit, z2);
    }

    public void initView(int i) {
        this.mFragments.clear();
        for (int i2 = 0; i2 < this.titles.size(); i2++) {
            setWorkFragment(i2);
        }
        this.adapter = new NormalFragmentAdapter(getChildFragmentManager(), this.mFragments, this.titles);
        this.vpWorks.setAdapter(this.adapter);
        this.vpWorks.setOffscreenPageLimit(3);
        this.stWorks.setViewPager(this.vpWorks);
        this.vpWorks.setCurrentItem(i);
        this.position = i;
        setTable();
    }

    public void setWorkFragment(int i) {
        Fragment worksListFragment = new WorksListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        bundle.putInt("video_type", ((MyLVideoWorksPresenter) this.mPresenter).getVideoType());
        worksListFragment.setArguments(bundle);
        worksListFragment.setType(i);
        worksListFragment.setRefreshListener(this);
        this.mFragments.add(worksListFragment);
    }

    public void setTable() {
        this.stWorks.setOnPageChangeListener(new MyLVideoWorksFragment$1(this));
    }

    public void setStatus(boolean z, boolean z2) {
        this.isEdit = z;
        if (this.mFragments.get(this.position) instanceof WorksListFragment) {
            ((WorksListFragment) this.mFragments.get(this.position)).setStatusAndTop(z, z2);
        }
    }

    public int getDataSize() {
        return this.mFragments.get(this.position) instanceof WorksListFragment ? ((WorksListFragment) this.mFragments.get(this.position)).getDataSize() : 0;
    }

    public int getPosition() {
        return this.position;
    }

    public boolean initNodataStatus() {
        return getDataSize() == 0;
    }

    public void refreshList(int i) {
        WorksListFragment worksListFragment = (WorksListFragment) this.mFragments.get(i);
        if (worksListFragment != null) {
            worksListFragment.refreshList();
        }
    }

    public void showReviewPosition() {
        this.vpWorks.setCurrentItem(1);
    }

    @Subscriber(tag = "title_edit_change")
    public void setTitleEditState(int i) {
        if (this.position == i && initNodataStatus() != 0) {
            setStatus(false, false);
        }
    }

    @Subscriber(tag = "refresh_userInfo")
    public void refreshUserInfo(int i) {
        if (i == 3 || i == 4 || i == 2) {
            for (i = 0; i < this.mFragments.size(); i++) {
                refreshList(i);
            }
        }
    }

    @Subscriber(tag = "refresh_works_data")
    public void uploadRefresh(String str) {
        for (str = null; str < this.mFragments.size(); str++) {
            refreshList(str);
        }
    }

    public void getTotalNum(int i, int i2) {
        TextView textView = (TextView) this.stWorks.getTabAt(i);
        String str = (String) this.titles.get(i);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuilder.append(NumberUtils.formatNumberToW(i2));
        textView.setText(stringBuilder.toString());
    }

    protected int providerPageId() {
        return ((MyLVideoWorksPresenter) this.mPresenter).isShortVideo() ? 17 : 16;
    }
}
