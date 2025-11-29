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
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.lvideo.C4721R;
import com.seven.movie.lvideo.mvp.contract.AttentionAndFanContract;
import com.seven.movie.lvideo.mvp.presenter.AttentionAndFanPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerAttentionAndFanComponent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Route(path = RouterHub.LVideo.ATTENTION_AND_FAN)
/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.AttentionAndFanFragment */
/* loaded from: classes14.dex */
public class AttentionAndFanFragment extends HLWBaseFragment<AttentionAndFanPresenter> implements AttentionAndFanContract.View {
    NormalFragmentAdapter adapter;
    @BindView(2131428257)
    SmartTabLayout stAttentionFan;
    @BindView(2131428741)
    ViewPager vpUserList;
    List<Fragment> mFragments = new ArrayList();
    List<String> titles = Arrays.asList("关注", "粉丝");

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerAttentionAndFanComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(SessionManager.getDefault().getSessionUser().getNickName());
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean asActivity() {
        return getArguments().getBoolean(ApiConstant.IS_ACTIVITY);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C4721R.C4728layout.activity_attention_and_fan, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        for (int i = 0; i < this.titles.size(); i++) {
            FriendListFragment friendListFragment = new FriendListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", i);
            friendListFragment.setArguments(bundle);
            friendListFragment.setType(i);
            this.mFragments.add(friendListFragment);
        }
        this.adapter = new NormalFragmentAdapter(getChildFragmentManager(), this.mFragments, this.titles);
        this.vpUserList.setAdapter(this.adapter);
        this.stAttentionFan.setViewPager(this.vpUserList);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.AttentionAndFanContract.View
    public void setSelect(int i) {
        this.vpUserList.setCurrentItem(i);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.AttentionAndFanContract.View
    public void initTittle(UpUserStat upUserStat) {
        this.titles = Arrays.asList("关注 " + NumberUtils.formatNumberToW(upUserStat.getFollowerCount()), "粉丝 " + NumberUtils.formatNumberToW(upUserStat.getFansCount()));
        ((TextView) this.stAttentionFan.getTabAt(0)).setText(this.titles.get(0));
        ((TextView) this.stAttentionFan.getTabAt(1)).setText(this.titles.get(1));
    }
}
