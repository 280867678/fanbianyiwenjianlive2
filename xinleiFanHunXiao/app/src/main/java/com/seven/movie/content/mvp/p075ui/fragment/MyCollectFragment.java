package com.seven.movie.content.mvp.p075ui.fragment;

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
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.adapter.HistoryFragmentAdapter;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.RunEnv;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionSysConfig;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.content.C4386R;
import com.seven.movie.content.mvp.contract.MyCollectContract;
import com.seven.movie.content.mvp.model.api.MultiBrandCtl;
import com.seven.movie.content.mvp.presenter.MyCollectPresenter;
import com.seven.movie.content.p074di.component.DaggerMyCollectComponent;
import java.util.ArrayList;
import java.util.List;
import org.simple.eventbus.Subscriber;

@Route(path = RouterHub.ContentComponent.CONTENT_COLLECT)
/* renamed from: com.seven.movie.content.mvp.ui.fragment.MyCollectFragment */
/* loaded from: classes.dex */
public class MyCollectFragment extends HLWBaseFragment<MyCollectPresenter> implements MyCollectContract.View {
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

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean asActivity() {
        return true;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static MyCollectFragment newInstance() {
        MyCollectFragment myCollectFragment = new MyCollectFragment();
        myCollectFragment.setArguments(new Bundle());
        return myCollectFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerMyCollectComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C4386R.C4393layout.fragment_my_collect, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("我的喜欢", "编辑");
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected void onRightTitleClick() {
        if (!initNodataStatus()) {
            setEdit(!getEdit());
            setStatus(getEdit());
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        this.viewPager = (ViewPager) getView().findViewById(C4386R.C4391id.viewpager_collection);
        this.viewpagertab = (SmartTabLayout) getView().findViewById(C4386R.C4391id.viewpagertab);
        this.pMultiBrandCtl = (MultiBrandCtl) RunEnv.getInstance().fetchMultiBrandCtl("com.seven.movie.content");
        this.sessionSysConfig = SessionManager.getDefault().getSessionSysConfig();
        this.mFragmentList = new ArrayList();
        this.mFragmentList.addAll(this.pMultiBrandCtl.providerTabFragments());
        this.viewPager.setAdapter(new HistoryFragmentAdapter(getChildFragmentManager(), this.mFragmentList, this.pMultiBrandCtl.providerTitles()));
        this.viewPager.setOffscreenPageLimit(3);
        initTabView();
    }

    private void initTabView() {
        if (!this.pMultiBrandCtl.providerHasTab()) {
            this.viewpagertab.setVisibility(8);
            this.mTitleBarView.updateRightTxt("");
            return;
        }
        if (this.pMultiBrandCtl.providerTitles().length == 4) {
            this.mTitleBarView.updateRightTxt("");
        }
        this.viewpagertab.setViewPager(this.viewPager);
        this.viewpagertab.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.seven.movie.content.mvp.ui.fragment.MyCollectFragment.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                MyCollectFragment.this.position = i;
                MyCollectFragment.this.sessionSysConfig.setCollectType(i);
                SessionManager.getDefault().setSessionSysConfig(MyCollectFragment.this.sessionSysConfig);
                if (MyCollectFragment.this.position == 0 || MyCollectFragment.this.position == 2) {
                    ((HLWBaseFragment) MyCollectFragment.this).mTitleBarView.updateRightTxt("");
                } else {
                    MyCollectFragment.this.setStatus(false);
                }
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
        ((BaseFragment) this.mFragmentList.get(this.position)).setData(Boolean.valueOf(this.isEdit));
    }

    public void setEdit(boolean z) {
        this.isEdit = z;
    }

    public boolean getEdit() {
        return this.isEdit;
    }

    public boolean initNodataStatus() {
        Fragment fragment = this.mFragmentList.get(this.position);
        return (fragment instanceof HLWBasePageFragment) && ((HLWBasePageFragment) fragment).getItemCount() == 0;
    }

    @Subscriber(tag = EventBusHub.COLLECT_REFRESH)
    public void refreshCollect(int i) {
        setStatus(false);
    }
}
