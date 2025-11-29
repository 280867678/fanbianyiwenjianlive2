package com.seven.movie.agent.mvp.view;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.seven.movie.agent.C3715R;
import com.seven.movie.agent.mvp.model.data.GameCenterHelper;
import com.seven.movie.agent.mvp.p063ui.fragment.GameCenterListFragment;
import com.seven.movie.agent.mvp.p063ui.fragment.GameCenterNewFragment;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.adapter.FragmentStateAdapter;
import com.seven.movie.commonres.view.HViewPager;
import com.seven.movie.commonres.widget.slidinguppanel.SlidingUpPanelLayout;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.wallet.bean.GameCenterp;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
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
        this.mPosition = 0;
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C3715R.C3722layout.view_game_slide_view, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.rlSlide = (RelativeLayout) findViewById(C3715R.C3720id.rl_slide);
        this.stlTab = (SmartTabLayout) findViewById(C3715R.C3720id.stl_tab);
        this.viewPager = (HViewPager) findViewById(C3715R.C3720id.view_pager);
    }

    public void setData(GameCenterNewFragment gameCenterNewFragment, List<GameCenterp> list) {
        this.mFragmentList = new ArrayList();
        this.mList = list;
        List<GameCenterp> addData = GameCenterHelper.getInstance().addData(list);
        for (int i = 0; i < addData.size(); i++) {
            GameCenterListFragment gameCenterListFragment = new GameCenterListFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList(ApiConstant.DATA, addData.get(i).getGameList());
            bundle.putString("type", addData.get(i).getPlatformCode());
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
        SlidingUpPanelLayout slidingUpPanelLayout = this.slidingLayout;
        if (slidingUpPanelLayout != null) {
            slidingUpPanelLayout.setScrollableView(((GameCenterListFragment) this.mFragmentList.get(0)).getRvList());
        }
        this.viewPager.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.seven.movie.agent.mvp.view.GameSlideView.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i2, float f, int i3) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i2) {
                if (i2 != GameSlideView.this.mFragmentList.size() - 1 || !ChannelInfoMgr.isUniversalPromotionSwitch()) {
                    GameSlideView.this.mPosition = i2;
                    GameSlideView gameSlideView = GameSlideView.this;
                    if (gameSlideView.slidingLayout != null && (gameSlideView.mFragmentList.get(i2) instanceof GameCenterListFragment)) {
                        GameSlideView gameSlideView2 = GameSlideView.this;
                        gameSlideView2.slidingLayout.setScrollableView(((GameCenterListFragment) gameSlideView2.mFragmentList.get(i2)).getRvList());
                        return;
                    }
                    return;
                }
                StartActivityUtils.universalPromotion();
                new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.agent.mvp.view.GameSlideView.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        GameSlideView.this.viewPager.setCurrentItem(GameSlideView.this.mPosition);
                    }
                }, 500L);
            }
        });
    }

    public void addHistoryRefresh() {
        if (this.historyFragmentAdapter.getCount() >= 1 && GameCenterHelper.getInstance().isAddHistory(this.historyFragmentAdapter.getTitles())) {
            GameCenterp historyGame = GameCenterHelper.getInstance().getHistoryGame();
            this.mList.add(GameCenterHelper.getInstance().getHostoryPosition(this.historyFragmentAdapter.getTitles()), historyGame);
            GameCenterListFragment gameCenterListFragment = new GameCenterListFragment();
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
