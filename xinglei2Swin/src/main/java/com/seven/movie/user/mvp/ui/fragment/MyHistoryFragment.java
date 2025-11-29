package com.seven.movie.user.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.adapter.HistoryFragmentAdapter;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.user.R;
import com.seven.movie.user.di.component.DaggerMyHistoryComponent;
import com.seven.movie.user.mvp.contract.MyHistoryContract$View;
import com.seven.movie.user.mvp.presenter.MyHistoryPresenter;
import java.util.ArrayList;
import org.simple.eventbus.Subscriber;

@Route(path = "/user/MyHistoryFragment")
public class MyHistoryFragment extends HLWBaseFragment<MyHistoryPresenter> implements MyHistoryContract$View {
    private HistoryFragment avWatchHistoryFragment;
    private HistoryFragment cartoonHistoryFragment;
    private boolean isEdit = false;
    private ArrayList<Fragment> mFragmentList = new ArrayList();
    public int position = 0;
    private HistoryFragment svideoWatchHistoryFragment;
    private HistoryFragment thirdLevelHistoryFragment;
    private String[] titles = new String[]{"AV", "动漫", "三级", "短片"};
    private ViewPager viewPager;
    private SmartTabLayout viewPagerTab;

    protected boolean asActivity() {
        return true;
    }

    public void setData(@Nullable Object obj) {
    }

    public static MyHistoryFragment newInstance() {
        Fragment myHistoryFragment = new MyHistoryFragment();
        myHistoryFragment.setArguments(new Bundle());
        return myHistoryFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerMyHistoryComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt(getResources().getString(R.string.user_history_record), "编辑");
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        layoutInflater = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.contentLayout.setBackgroundColor(getResources().getColor(com.seven.movie.common.R.color.public_white));
        return layoutInflater;
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_history_record_new, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
        String str = "type";
        if (this.avWatchHistoryFragment == null) {
            this.avWatchHistoryFragment = new HistoryFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(str, 1);
            this.avWatchHistoryFragment.setArguments(bundle);
            this.mFragmentList.add(this.avWatchHistoryFragment);
        }
        if (this.cartoonHistoryFragment == null) {
            this.cartoonHistoryFragment = new HistoryFragment();
            bundle = new Bundle();
            bundle.putInt(str, 4);
            this.cartoonHistoryFragment.setArguments(bundle);
            this.mFragmentList.add(this.cartoonHistoryFragment);
        }
        if (this.thirdLevelHistoryFragment == null) {
            this.thirdLevelHistoryFragment = new HistoryFragment();
            bundle = new Bundle();
            bundle.putInt(str, 3);
            this.thirdLevelHistoryFragment.setArguments(bundle);
            this.mFragmentList.add(this.thirdLevelHistoryFragment);
        }
        if (this.svideoWatchHistoryFragment == null) {
            this.svideoWatchHistoryFragment = new HistoryFragment();
            bundle = new Bundle();
            bundle.putInt(str, 2);
            this.svideoWatchHistoryFragment.setArguments(bundle);
            this.mFragmentList.add(this.svideoWatchHistoryFragment);
        }
        PagerAdapter historyFragmentAdapter = new HistoryFragmentAdapter(getChildFragmentManager(), this.mFragmentList, this.titles);
        this.viewPagerTab = (SmartTabLayout) findViewById(R.id.viewpagertab);
        this.viewPager = (ViewPager) findViewById(R.id.view_pager);
        this.viewPager.setAdapter(historyFragmentAdapter);
        this.viewPagerTab.setViewPager(this.viewPager);
        setTable();
    }

    public void setTable() {
        this.viewPagerTab.setOnPageChangeListener(new MyHistoryFragment$1(this));
    }

    public void setStatus(boolean z) {
        this.isEdit = z;
        if (this.isEdit) {
            this.mTitleBarView.updateRightTxt("取消");
        } else {
            this.mTitleBarView.updateRightTxt("编辑");
        }
        z = this.position;
        if (!z) {
            this.avWatchHistoryFragment.setHelvEditView(this.isEdit);
        } else if (z) {
            this.cartoonHistoryFragment.setHelvEditView(this.isEdit);
        } else if (z) {
            this.thirdLevelHistoryFragment.setHelvEditView(this.isEdit);
        } else if (z) {
            this.svideoWatchHistoryFragment.setHelvEditView(this.isEdit);
        }
    }

    protected void onRightTitleClick() {
        super.onRightTitleClick();
        if (!initNodataStatus()) {
            this.isEdit ^= 1;
            setStatus(this.isEdit);
        }
    }

    public boolean initNodataStatus() {
        int i = this.position;
        if (i == 0) {
            if (this.avWatchHistoryFragment.getDataSize() == 0) {
                return true;
            }
        } else if (i == 1) {
            if (this.cartoonHistoryFragment.getDataSize() == 0) {
                return true;
            }
        } else if (i == 2) {
            if (this.thirdLevelHistoryFragment.getDataSize() == 0) {
                return true;
            }
        } else if (i == 3 && this.svideoWatchHistoryFragment.getDataSize() == 0) {
            return true;
        }
        return false;
    }

    public void setRefresh(int i) {
        this.position = i;
        setStatus(0);
    }

    @Subscriber(tag = "history_refresh")
    public void refreshHistory(int i) {
        setStatus(0);
    }
}
