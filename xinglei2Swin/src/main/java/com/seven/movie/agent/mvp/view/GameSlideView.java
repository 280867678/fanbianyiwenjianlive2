package com.seven.movie.agent.mvp.view;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.seven.movie.agent.R;
import com.seven.movie.agent.mvp.model.data.GameCenterHelper;
import com.seven.movie.agent.mvp.ui.fragment.GameCenterListFragment;
import com.seven.movie.agent.mvp.ui.fragment.GameCenterNewFragment;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.adapter.FragmentStateAdapter;
import com.seven.movie.commonres.view.HViewPager;
import com.seven.movie.commonres.widget.slidinguppanel.SlidingUpPanelLayout;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.wallet.bean.GameCenterp;
import java.util.ArrayList;
import java.util.List;

public class GameSlideView extends LinearLayout {
    private FragmentStateAdapter historyFragmentAdapter;
    private List<Fragment> mFragmentList;
    private List<GameCenterp> mList;
    private int mPosition;
    private RelativeLayout rlSlide;
    SlidingUpPanelLayout slidingLayout;
    private SmartTabLayout stlTab;
    private HViewPager viewPager;

    public GameSlideView(Context context) {
        this(context, null);
    }

    public GameSlideView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GameSlideView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPosition = null;
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.view_game_slide_view, null, false);
        inflate.setLayoutParams(new LayoutParams(-1, -1));
        addView(inflate);
        this.rlSlide = (RelativeLayout) findViewById(R.id.rl_slide);
        this.stlTab = (SmartTabLayout) findViewById(R.id.stl_tab);
        this.viewPager = (HViewPager) findViewById(R.id.view_pager);
    }

    public void setData(GameCenterNewFragment gameCenterNewFragment, List<GameCenterp> list) {
        this.mFragmentList = new ArrayList();
        this.mList = list;
        List addData = GameCenterHelper.getInstance().addData(list);
        for (int i = 0; i < addData.size(); i++) {
            Fragment gameCenterListFragment = new GameCenterListFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList(ApiConstant.DATA, ((GameCenterp) addData.get(i)).getGameList());
            bundle.putString("type", ((GameCenterp) addData.get(i)).getPlatformCode());
            gameCenterListFragment.setArguments(bundle);
            this.mFragmentList.add(gameCenterListFragment);
        }
        if (ChannelInfoMgr.isUniversalPromotionSwitch()) {
            this.mFragmentList.add(new Fragment());
        }
        this.historyFragmentAdapter = new FragmentStateAdapter(gameCenterNewFragment.getChildFragmentManager(), this.mFragmentList, GameCenterHelper.getInstance().getGameCenterTitles(list));
        this.viewPager.setAdapter(this.historyFragmentAdapter);
        this.stlTab.setViewPager(this.viewPager);
        this.viewPager.setOffscreenPageLimit(this.mFragmentList.size());
        gameCenterNewFragment = this.slidingLayout;
        if (gameCenterNewFragment != null) {
            gameCenterNewFragment.setScrollableView(((GameCenterListFragment) this.mFragmentList.get(0)).getRvList());
        }
        this.viewPager.setOnPageChangeListener(new GameSlideView$1(this));
    }

    public void addHistoryRefresh() {
        if (this.historyFragmentAdapter.getCount() >= 1 && GameCenterHelper.getInstance().isAddHistory(this.historyFragmentAdapter.getTitles())) {
            GameCenterp historyGame = GameCenterHelper.getInstance().getHistoryGame();
            this.mList.add(GameCenterHelper.getInstance().getHostoryPosition(this.historyFragmentAdapter.getTitles()), historyGame);
            Fragment gameCenterListFragment = new GameCenterListFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList(ApiConstant.DATA, historyGame.getGameList());
            bundle.putString("type", historyGame.getPlatformCode());
            gameCenterListFragment.setArguments(bundle);
            this.mFragmentList.add(GameCenterHelper.getInstance().getHostoryPosition(this.historyFragmentAdapter.getTitles()), gameCenterListFragment);
            this.historyFragmentAdapter.updateTitle(GameCenterHelper.getInstance().getGameCenterTitles(this.mList));
            this.historyFragmentAdapter.updateData(this.mFragmentList);
            this.stlTab.setViewPager(this.viewPager);
            this.historyFragmentAdapter.notifyDataSetChanged();
            if (this.mPosition != 0 && GameCenterHelper.getInstance().isHot(this.historyFragmentAdapter.getTitles())) {
                this.viewPager.setCurrentItem(this.mPosition + 1);
            } else if (!GameCenterHelper.getInstance().isHot(this.historyFragmentAdapter.getTitles())) {
                this.viewPager.setCurrentItem(this.mPosition + 1);
            }
        }
    }

    public void setSlidingUpPanelLayout(SlidingUpPanelLayout slidingUpPanelLayout) {
        this.slidingLayout = slidingUpPanelLayout;
    }
}
