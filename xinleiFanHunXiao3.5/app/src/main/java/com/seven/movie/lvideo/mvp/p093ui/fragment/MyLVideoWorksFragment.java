package com.seven.movie.lvideo.mvp.p093ui.fragment;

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
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.adapter.NormalFragmentAdapter;
import com.seven.movie.commonres.listener.RefreshTotalNumListener;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.MyLVideoWorksContract;
import com.seven.movie.lvideo.mvp.presenter.MyLVideoWorksPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerMyLVideoWorksComponent;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@Route(path = RouterHub.LVideo.LVIDEO_WORKS_FRAGMENT)
/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.MyLVideoWorksFragment */
/* loaded from: classes.dex */
public class MyLVideoWorksFragment extends HLWBaseFragment<MyLVideoWorksPresenter> implements MyLVideoWorksContract.View, RefreshTotalNumListener {
    public static final int REVIEW_POSITION = 1;
    NormalFragmentAdapter adapter;
    @BindView(2131428266)
    SmartTabLayout stWorks;
    @BindView(2131428751)
    ViewPager vpWorks;
    List<String> titles = Arrays.asList("上架", "审核", "下架");
    List<Fragment> mFragments = new ArrayList();
    private boolean isEdit = false;
    private boolean isTop = false;
    public int position = 0;

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean providerTabPage() {
        return true;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerMyLVideoWorksComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C4717R.C4724layout.activity_my_l_video_works, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    public void setStatusAndTop(boolean z, boolean z2) {
        this.isEdit = z;
        setStatus(this.isEdit, z2);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.MyLVideoWorksContract.View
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
        WorksListFragment worksListFragment = new WorksListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        bundle.putInt("video_type", ((MyLVideoWorksPresenter) this.mPresenter).getVideoType());
        worksListFragment.setArguments(bundle);
        worksListFragment.setType(i);
        worksListFragment.setRefreshListener(this);
        this.mFragments.add(worksListFragment);
    }

    public void setTable() {
        this.stWorks.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.seven.movie.lvideo.mvp.ui.fragment.MyLVideoWorksFragment.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                MyLVideoWorksFragment myLVideoWorksFragment = MyLVideoWorksFragment.this;
                myLVideoWorksFragment.position = i;
                myLVideoWorksFragment.setStatus(false, false);
                EventBus.getDefault().post(true, EventBusHub.UPLOAD_EDIT);
            }
        });
    }

    public void setStatus(boolean z, boolean z2) {
        this.isEdit = z;
        if (this.mFragments.get(this.position) instanceof WorksListFragment) {
            ((WorksListFragment) this.mFragments.get(this.position)).setStatusAndTop(z, z2);
        }
    }

    public int getDataSize() {
        if (this.mFragments.get(this.position) instanceof WorksListFragment) {
            return ((WorksListFragment) this.mFragments.get(this.position)).getDataSize();
        }
        return 0;
    }

    public int getPosition() {
        return this.position;
    }

    public boolean initNodataStatus() {
        return getDataSize() == 0;
    }

    @Override // com.seven.movie.lvideo.mvp.contract.MyLVideoWorksContract.View
    public void refreshList(int i) {
        WorksListFragment worksListFragment = (WorksListFragment) this.mFragments.get(i);
        if (worksListFragment != null) {
            worksListFragment.refreshList();
        }
    }

    @Override // com.seven.movie.lvideo.mvp.contract.MyLVideoWorksContract.View
    public void showReviewPosition() {
        this.vpWorks.setCurrentItem(1);
    }

    @Subscriber(tag = EventBusHub.TITLE_EDIT_CHANGE)
    public void setTitleEditState(int i) {
        if (this.position == i && initNodataStatus()) {
            setStatus(false, false);
        }
    }

    @Subscriber(tag = EventBusHub.REFRESH_USERINFO)
    public void refreshUserInfo(int i) {
        if (i == 3 || i == 4 || i == 2) {
            for (int i2 = 0; i2 < this.mFragments.size(); i2++) {
                refreshList(i2);
            }
        }
    }

    @Subscriber(tag = EventBusHub.REFRESH_WORKS_DATA)
    public void uploadRefresh(String str) {
        for (int i = 0; i < this.mFragments.size(); i++) {
            refreshList(i);
        }
    }

    @Override // com.seven.movie.commonres.listener.RefreshTotalNumListener
    public void getTotalNum(int i, int i2) {
        ((TextView) this.stWorks.getTabAt(i)).setText(this.titles.get(i) + ConstantUtils.PLACEHOLDER_STR_ONE + NumberUtils.formatNumberToW(i2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public int providerPageId() {
        return ((MyLVideoWorksPresenter) this.mPresenter).isShortVideo() ? 17 : 16;
    }
}
