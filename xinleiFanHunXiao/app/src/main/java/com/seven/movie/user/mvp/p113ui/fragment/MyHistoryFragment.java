package com.seven.movie.user.mvp.p113ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.C3955R;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.adapter.HistoryFragmentAdapter;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.user.C5749R;
import com.seven.movie.user.mvp.contract.MyHistoryContract;
import com.seven.movie.user.mvp.presenter.MyHistoryPresenter;
import com.seven.movie.user.p112di.component.DaggerMyHistoryComponent;
import java.util.ArrayList;
import org.simple.eventbus.Subscriber;

@Route(path = RouterHub.USER_HISTORY)
/* renamed from: com.seven.movie.user.mvp.ui.fragment.MyHistoryFragment */
/* loaded from: classes.dex */
public class MyHistoryFragment extends HLWBaseFragment<MyHistoryPresenter> implements MyHistoryContract.View {
    private HistoryFragment avWatchHistoryFragment;
    private HistoryFragment cartoonHistoryFragment;
    private HistoryFragment svideoWatchHistoryFragment;
    private HistoryFragment thirdLevelHistoryFragment;
    private ViewPager viewPager;
    private SmartTabLayout viewPagerTab;
    private ArrayList<Fragment> mFragmentList = new ArrayList<>();
    private boolean isEdit = false;
    public int position = 0;
    private String[] titles = {"AV", "动漫", "三级", "短片"};

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean asActivity() {
        return true;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static MyHistoryFragment newInstance() {
        MyHistoryFragment myHistoryFragment = new MyHistoryFragment();
        myHistoryFragment.setArguments(new Bundle());
        return myHistoryFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerMyHistoryComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt(getResources().getString(C5749R.string.user_history_record), "编辑");
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.contentLayout.setBackgroundColor(getResources().getColor(C3955R.C3958color.public_white));
        return onCreateView;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5749R.C5756layout.fragment_history_record_new, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        if (this.avWatchHistoryFragment == null) {
            this.avWatchHistoryFragment = new HistoryFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", 1);
            this.avWatchHistoryFragment.setArguments(bundle);
            this.mFragmentList.add(this.avWatchHistoryFragment);
        }
        if (this.cartoonHistoryFragment == null) {
            this.cartoonHistoryFragment = new HistoryFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("type", 4);
            this.cartoonHistoryFragment.setArguments(bundle2);
            this.mFragmentList.add(this.cartoonHistoryFragment);
        }
        if (this.thirdLevelHistoryFragment == null) {
            this.thirdLevelHistoryFragment = new HistoryFragment();
            Bundle bundle3 = new Bundle();
            bundle3.putInt("type", 3);
            this.thirdLevelHistoryFragment.setArguments(bundle3);
            this.mFragmentList.add(this.thirdLevelHistoryFragment);
        }
        if (this.svideoWatchHistoryFragment == null) {
            this.svideoWatchHistoryFragment = new HistoryFragment();
            Bundle bundle4 = new Bundle();
            bundle4.putInt("type", 2);
            this.svideoWatchHistoryFragment.setArguments(bundle4);
            this.mFragmentList.add(this.svideoWatchHistoryFragment);
        }
        HistoryFragmentAdapter historyFragmentAdapter = new HistoryFragmentAdapter(getChildFragmentManager(), this.mFragmentList, this.titles);
        this.viewPagerTab = (SmartTabLayout) findViewById(C5749R.C5754id.viewpagertab);
        this.viewPager = (ViewPager) findViewById(C5749R.C5754id.view_pager);
        this.viewPager.setAdapter(historyFragmentAdapter);
        this.viewPagerTab.setViewPager(this.viewPager);
        setTable();
    }

    public void setTable() {
        this.viewPagerTab.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.seven.movie.user.mvp.ui.fragment.MyHistoryFragment.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                MyHistoryFragment myHistoryFragment = MyHistoryFragment.this;
                myHistoryFragment.position = i;
                myHistoryFragment.setStatus(false);
            }
        });
    }

    public void setStatus(boolean z) {
        this.isEdit = z;
        if (this.isEdit) {
            this.mTitleBarView.updateRightTxt("取消");
        } else {
            this.mTitleBarView.updateRightTxt("编辑");
        }
        int i = this.position;
        if (i == 0) {
            this.avWatchHistoryFragment.setHelvEditView(this.isEdit);
        } else if (i == 1) {
            this.cartoonHistoryFragment.setHelvEditView(this.isEdit);
        } else if (i == 2) {
            this.thirdLevelHistoryFragment.setHelvEditView(this.isEdit);
        } else if (i == 3) {
            this.svideoWatchHistoryFragment.setHelvEditView(this.isEdit);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onRightTitleClick() {
        super.onRightTitleClick();
        if (!initNodataStatus()) {
            this.isEdit = !this.isEdit;
            setStatus(this.isEdit);
        }
    }

    public boolean initNodataStatus() {
        int i = this.position;
        return i == 0 ? this.avWatchHistoryFragment.getDataSize() == 0 : i == 1 ? this.cartoonHistoryFragment.getDataSize() == 0 : i == 2 ? this.thirdLevelHistoryFragment.getDataSize() == 0 : i == 3 && this.svideoWatchHistoryFragment.getDataSize() == 0;
    }

    @Override // com.seven.movie.user.mvp.contract.MyHistoryContract.View
    public void setRefresh(int i) {
        this.position = i;
        setStatus(false);
    }

    @Subscriber(tag = EventBusHub.HISTORY_REFRESH)
    public void refreshHistory(int i) {
        setStatus(false);
    }
}
