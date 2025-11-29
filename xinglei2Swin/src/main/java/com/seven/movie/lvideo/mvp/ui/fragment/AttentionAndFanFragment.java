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
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerAttentionAndFanComponent;
import com.seven.movie.lvideo.mvp.contract.AttentionAndFanContract$View;
import com.seven.movie.lvideo.mvp.presenter.AttentionAndFanPresenter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Route(path = "/little_video/AttentionAndFanFragment")
public class AttentionAndFanFragment extends HLWBaseFragment<AttentionAndFanPresenter> implements AttentionAndFanContract$View {
    NormalFragmentAdapter adapter;
    List<Fragment> mFragments = new ArrayList();
    @BindView(2131428257)
    SmartTabLayout stAttentionFan;
    List<String> titles = Arrays.asList(new String[]{"关注", "粉丝"});
    @BindView(2131428741)
    ViewPager vpUserList;

    public void setData(@Nullable Object obj) {
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerAttentionAndFanComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(SessionManager.getDefault().getSessionUser().getNickName());
        this.mTitleBarView.chooseWhiteTheme();
    }

    protected boolean asActivity() {
        return getArguments().getBoolean(ApiConstant.IS_ACTIVITY);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.activity_attention_and_fan, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
        for (int i = 0; i < this.titles.size(); i++) {
            Fragment friendListFragment = new FriendListFragment();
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

    public void setSelect(int i) {
        this.vpUserList.setCurrentItem(i);
    }

    public void initTittle(UpUserStat upUserStat) {
        String[] strArr = new String[2];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("关注 ");
        stringBuilder.append(NumberUtils.formatNumberToW(upUserStat.getFollowerCount()));
        strArr[0] = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append("粉丝 ");
        stringBuilder.append(NumberUtils.formatNumberToW(upUserStat.getFansCount()));
        strArr[1] = stringBuilder.toString();
        this.titles = Arrays.asList(strArr);
        ((TextView) this.stAttentionFan.getTabAt(0)).setText((CharSequence) this.titles.get(0));
        ((TextView) this.stAttentionFan.getTabAt(1)).setText((CharSequence) this.titles.get(1));
    }
}
