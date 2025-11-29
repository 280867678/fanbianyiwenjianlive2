package com.seven.movie.content.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.adapter.HistoryFragmentAdapter;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.RunEnv;
import com.seven.movie.commonservice.cache.entity.SessionSysConfig;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.content.R;
import com.seven.movie.content.di.component.DaggerMyCollectComponent;
import com.seven.movie.content.mvp.contract.MyCollectContract$View;
import com.seven.movie.content.mvp.model.api.MultiBrandCtl;
import com.seven.movie.content.mvp.presenter.MyCollectPresenter;
import java.util.ArrayList;
import java.util.List;
import org.simple.eventbus.Subscriber;

@Route(path = "/content/MyCollectFragment")
public class MyCollectFragment extends HLWBaseFragment<MyCollectPresenter> implements MyCollectContract$View {
    private HLWBasePageFragment actressCollectFragment;
    private boolean isEdit;
    private HLWBasePageFragment longCollectFragment;
    private List<Fragment> mFragmentList;
    private MultiBrandCtl pMultiBrandCtl;
    private int position;
    private SessionSysConfig sessionSysConfig;
    private HLWBasePageFragment shortCollectFragment;
    private ViewPager viewPager;
    private SmartTabLayout viewpagertab;

    protected boolean asActivity() {
        return true;
    }

    public void setData(@Nullable Object obj) {
    }

    public static MyCollectFragment newInstance() {
        Fragment myCollectFragment = new MyCollectFragment();
        myCollectFragment.setArguments(new Bundle());
        return myCollectFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerMyCollectComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_my_collect, viewGroup, false);
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("我的喜欢", "编辑");
        this.mTitleBarView.chooseWhiteTheme();
    }

    protected void onRightTitleClick() {
        if (!initNodataStatus()) {
            setEdit(getEdit() ^ 1);
            setStatus(getEdit());
        }
    }

    public void initWidget() {
        this.viewPager = (ViewPager) getView().findViewById(R.id.viewpager_collection);
        this.viewpagertab = (SmartTabLayout) getView().findViewById(R.id.viewpagertab);
        this.pMultiBrandCtl = (MultiBrandCtl) RunEnv.getInstance().fetchMultiBrandCtl("com.seven.movie.content");
        this.sessionSysConfig = SessionManager.getDefault().getSessionSysConfig();
        this.mFragmentList = new ArrayList();
        this.mFragmentList.addAll(this.pMultiBrandCtl.providerTabFragments());
        this.viewPager.setAdapter(new HistoryFragmentAdapter(getChildFragmentManager(), this.mFragmentList, this.pMultiBrandCtl.providerTitles()));
        this.viewPager.setOffscreenPageLimit(3);
        initTabView();
    }

    private void initTabView() {
        String str = "";
        if (this.pMultiBrandCtl.providerHasTab()) {
            if (this.pMultiBrandCtl.providerTitles().length == 4) {
                this.mTitleBarView.updateRightTxt(str);
            }
            this.viewpagertab.setViewPager(this.viewPager);
            this.viewpagertab.setOnPageChangeListener(new MyCollectFragment$1(this));
            return;
        }
        this.viewpagertab.setVisibility(8);
        this.mTitleBarView.updateRightTxt(str);
    }

    public void setStatus(boolean z) {
        this.isEdit = z;
        if (this.isEdit) {
            this.mTitleBarView.updateRightTxt("取消");
        } else {
            this.mTitleBarView.updateRightTxt("编辑");
        }
        ((BaseFragment) this.mFragmentList.get(this.position)).setData(Boolean.valueOf(this.isEdit));
    }

    public void setEdit(boolean z) {
        this.isEdit = z;
    }

    public boolean getEdit() {
        return this.isEdit;
    }

    public boolean initNodataStatus() {
        Fragment fragment = (Fragment) this.mFragmentList.get(this.position);
        return (fragment instanceof HLWBasePageFragment) && ((HLWBasePageFragment) fragment).getItemCount() == 0;
    }

    @Subscriber(tag = "collect_refresh")
    public void refreshCollect(int i) {
        setStatus(0);
    }
}
