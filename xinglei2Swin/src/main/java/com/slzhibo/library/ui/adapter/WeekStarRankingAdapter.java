package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.WeekStarRankingEntity;
import com.slzhibo.library.ui.fragment.RankingWeekStarAnchorFragment;
import com.slzhibo.library.ui.view.divider.RVDividerHorizontalLinear;
import com.slzhibo.library.ui.view.divider.RVDividerWeekStarReward;
import com.slzhibo.library.ui.view.widget.WrapContentHeightViewPager;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.OnPagerTitleChangeListener;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseMultiItemQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;

public class WeekStarRankingAdapter extends BaseMultiItemQuickAdapter<WeekStarRankingEntity, BaseViewHolder> {
    public static final int TYPE_ANCHOR_REWARD = 3;
    public static final int TYPE_CONTEST = 2;
    public static final int TYPE_SHINE = 1;
    public static final int TYPE_USER_REWARD = 4;
    private CommonNavigator commonNavigator;
    private CommonNavigatorAdapter commonNavigatorAdapter;
    private BaseFragment currentViewPagerFragment = null;
    private int currentViewPagerIndex = null;
    private FragmentManager fragmentFM;
    private List<BaseFragment> fragmentList = new ArrayList();
    private List<GiftDownloadItemEntity> labelList = new ArrayList();
    private OnWeekStarRankingListener listener;
    private GiftTagAdapter menuTagAdapter;
    private RVDividerWeekStarReward rewardAnchorItemDecoration;
    private RVDividerWeekStarReward rewardUserItemDecoration;
    private RVDividerHorizontalLinear shineItemDecoration;

    public interface OnWeekStarRankingListener {
        void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i);

        void onRuleClick();
    }

    public void setListener(OnWeekStarRankingListener onWeekStarRankingListener) {
        this.listener = onWeekStarRankingListener;
    }

    public WeekStarRankingAdapter(FragmentManager fragmentManager, List<WeekStarRankingEntity> list) {
        super(list);
        this.fragmentFM = fragmentManager;
        addItemType();
    }

    private void addItemType() {
        addItemType(1, R.layout.fq_layout_week_star_shine);
        addItemType(2, R.layout.fq_layout_week_star_contest);
        addItemType(3, R.layout.fq_layout_week_star_reward);
        addItemType(4, R.layout.fq_layout_week_star_reward);
    }

    protected void convert(BaseViewHolder baseViewHolder, WeekStarRankingEntity weekStarRankingEntity) {
        int itemViewType = baseViewHolder.getItemViewType();
        RecyclerView recyclerView;
        Adapter weekStarRewardAdapter;
        if (itemViewType != 1) {
            if (itemViewType == 2) {
                weekStarRankingEntity = weekStarRankingEntity.giftLabelList;
                if (weekStarRankingEntity != null) {
                    MagicIndicator magicIndicator = (MagicIndicator) baseViewHolder.getView(R.id.magic_indicator_contest);
                    WrapContentHeightViewPager wrapContentHeightViewPager = (WrapContentHeightViewPager) baseViewHolder.getView(R.id.view_pager_contest);
                    if (this.commonNavigatorAdapter == null || this.menuTagAdapter == null) {
                        initViewPager(magicIndicator, wrapContentHeightViewPager);
                    }
                    initFragmentLabelList(weekStarRankingEntity, wrapContentHeightViewPager);
                    this.commonNavigatorAdapter.notifyDataSetChanged();
                    this.menuTagAdapter.notifyDataSetChanged();
                    wrapContentHeightViewPager.setOffscreenPageLimit(this.fragmentList.size());
                    wrapContentHeightViewPager.setCurrentItem(this.currentViewPagerIndex, false);
                    baseViewHolder.getView(R.id.tv_week_star_rule_tip).setOnClickListener(new -$$Lambda$WeekStarRankingAdapter$8o-ojyFLlST4fZqukCnK4xZ-oDA());
                }
            } else if (itemViewType == 3) {
                baseViewHolder.setText(R.id.tv_reward_title, R.string.fq_week_star_anchor_reward);
                if (weekStarRankingEntity.anchorRewardList != null) {
                    if (this.rewardAnchorItemDecoration == null) {
                        this.rewardAnchorItemDecoration = new RVDividerWeekStarReward(this.mContext, R.color.fq_colorWhite);
                    }
                    recyclerView = (RecyclerView) baseViewHolder.getView(R.id.recycler_view_reward);
                    weekStarRewardAdapter = new WeekStarRewardAdapter(R.layout.fq_item_list_week_star_reward);
                    recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
                    recyclerView.setHasFixedSize(true);
                    if (recyclerView.getItemDecorationCount() > 0) {
                        recyclerView.removeItemDecoration(this.rewardAnchorItemDecoration);
                    }
                    recyclerView.addItemDecoration(this.rewardAnchorItemDecoration);
                    recyclerView.setAdapter(weekStarRewardAdapter);
                    weekStarRewardAdapter.bindToRecyclerView(recyclerView);
                    weekStarRewardAdapter.setNewData(weekStarRankingEntity.anchorRewardList);
                }
            } else if (itemViewType == 4) {
                baseViewHolder.setText(R.id.tv_reward_title, R.string.fq_week_star_user_reward);
                if (weekStarRankingEntity.userRewardList != null) {
                    if (this.rewardUserItemDecoration == null) {
                        this.rewardUserItemDecoration = new RVDividerWeekStarReward(this.mContext, R.color.fq_colorWhite);
                    }
                    recyclerView = (RecyclerView) baseViewHolder.getView(R.id.recycler_view_reward);
                    weekStarRewardAdapter = new WeekStarRewardAdapter(R.layout.fq_item_list_week_star_reward);
                    recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
                    recyclerView.setHasFixedSize(true);
                    if (recyclerView.getItemDecorationCount() > 0) {
                        recyclerView.removeItemDecoration(this.rewardUserItemDecoration);
                    }
                    recyclerView.addItemDecoration(this.rewardUserItemDecoration);
                    recyclerView.setAdapter(weekStarRewardAdapter);
                    weekStarRewardAdapter.bindToRecyclerView(recyclerView);
                    weekStarRewardAdapter.setNewData(weekStarRankingEntity.userRewardList);
                }
            }
        } else if (weekStarRankingEntity.shineList != null) {
            if (this.shineItemDecoration == null) {
                this.shineItemDecoration = new RVDividerHorizontalLinear(this.mContext, R.color.fq_color_transparent, 10.0f);
            }
            recyclerView = (RecyclerView) baseViewHolder.getView(R.id.recycler_view_shine);
            weekStarRewardAdapter = new WeekStarShineAdapter(R.layout.fq_item_list_week_star_shine);
            LayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
            linearLayoutManager.setOrientation(0);
            if (recyclerView.getItemDecorationCount() > 0) {
                recyclerView.removeItemDecoration(this.shineItemDecoration);
            }
            recyclerView.addItemDecoration(this.shineItemDecoration);
            recyclerView.setAdapter(weekStarRewardAdapter);
            recyclerView.setLayoutManager(linearLayoutManager);
            weekStarRewardAdapter.bindToRecyclerView(recyclerView);
            weekStarRewardAdapter.setNewData(weekStarRankingEntity.shineList);
            weekStarRewardAdapter.setOnItemClickListener(new -$$Lambda$WeekStarRankingAdapter$ArgW-wusKfxUwAGRdovTzKGr6oQ());
        }
    }

    public /* synthetic */ void lambda$convert$0$WeekStarRankingAdapter(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        OnWeekStarRankingListener onWeekStarRankingListener = this.listener;
        if (onWeekStarRankingListener != null) {
            onWeekStarRankingListener.onItemClick(baseQuickAdapter, view, i);
        }
    }

    public /* synthetic */ void lambda$convert$1$WeekStarRankingAdapter(View view) {
        view = this.listener;
        if (view != null) {
            view.onRuleClick();
        }
    }

    public String getCurrentViewPagerMarkId() {
        List list = this.labelList;
        if (list != null) {
            if (!list.isEmpty()) {
                return ((GiftDownloadItemEntity) this.labelList.get(this.currentViewPagerIndex)).markId;
            }
        }
        return null;
    }

    private void initViewPager(final MagicIndicator magicIndicator, final WrapContentHeightViewPager wrapContentHeightViewPager) {
        this.menuTagAdapter = new GiftTagAdapter(this.fragmentList, this.labelList, this.fragmentFM);
        this.commonNavigator = new CommonNavigator(this.mContext);
        this.commonNavigatorAdapter = new CommonNavigatorAdapter() {
            public IPagerIndicator getIndicator(Context context) {
                return null;
            }

            public int getCount() {
                return WeekStarRankingAdapter.this.fragmentList == null ? 0 : WeekStarRankingAdapter.this.fragmentList.size();
            }

            public IPagerTitleView getTitleView(Context context, final int i) {
                GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) WeekStarRankingAdapter.this.labelList.get(i);
                if (giftDownloadItemEntity == null) {
                    return null;
                }
                Object commonPagerTitleView = new CommonPagerTitleView(context);
                context = LayoutInflater.from(context).inflate(R.layout.fq_layout_gift_tab_label_view, null);
                ImageView imageView = (ImageView) context.findViewById(R.id.iv_gift_img);
                final TextView textView = (TextView) context.findViewById(R.id.tv_gift_name);
                textView.setText(StringUtils.formatStrLen(giftDownloadItemEntity.name, 3));
                GlideUtils.loadImage(WeekStarRankingAdapter.this.mContext, imageView, giftDownloadItemEntity.imgurl, R.drawable.fq_ic_gift_default);
                commonPagerTitleView.setContentView(context);
                commonPagerTitleView.setOnPagerTitleChangeListener(new OnPagerTitleChangeListener() {
                    public void onEnter(int i, int i2, float f, boolean z) {
                    }

                    public void onLeave(int i, int i2, float f, boolean z) {
                    }

                    public void onSelected(int i, int i2) {
                        textView.setTextColor(ContextCompat.getColor(WeekStarRankingAdapter.this.mContext, R.color.fq_tab_menu_text_select_color));
                        context.setBackgroundColor(ContextCompat.getColor(WeekStarRankingAdapter.this.mContext, R.color.fq_week_star_gift_tab_selected));
                    }

                    public void onDeselected(int i, int i2) {
                        textView.setTextColor(ContextCompat.getColor(WeekStarRankingAdapter.this.mContext, R.color.fq_text_black));
                        context.setBackgroundColor(ContextCompat.getColor(WeekStarRankingAdapter.this.mContext, R.color.fq_week_star_gift_tab_normal));
                    }
                });
                commonPagerTitleView.setOnClickListener(new OnClickListener() {
                    public void onClick(View view) {
                        WeekStarRankingAdapter.this.currentViewPagerIndex = i;
                        wrapContentHeightViewPager.setCurrentItem(i, false);
                    }
                });
                return commonPagerTitleView;
            }
        };
        this.commonNavigator.setAdapter(this.commonNavigatorAdapter);
        magicIndicator.setNavigator(this.commonNavigator);
        wrapContentHeightViewPager.addOnPageChangeListener(new OnPageChangeListener() {
            public void onPageScrolled(int i, float f, int i2) {
                magicIndicator.onPageScrolled(i, f, i2);
            }

            public void onPageSelected(int i) {
                WeekStarRankingAdapter.this.currentViewPagerIndex = i;
                magicIndicator.onPageSelected(i);
                wrapContentHeightViewPager.resetHeight(i);
            }

            public void onPageScrollStateChanged(int i) {
                magicIndicator.onPageScrollStateChanged(i);
            }
        });
        wrapContentHeightViewPager.setAdapter(this.menuTagAdapter);
        wrapContentHeightViewPager.resetHeight(null);
    }

    private void initFragmentLabelList(List<GiftDownloadItemEntity> list, WrapContentHeightViewPager wrapContentHeightViewPager) {
        List list2 = this.fragmentList;
        if (list2 != null) {
            list2.clear();
        }
        list2 = this.labelList;
        if (list2 != null) {
            list2.clear();
        }
        if (list != null && list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) list.get(i);
                addFragment(RankingWeekStarAnchorFragment.newInstance(giftDownloadItemEntity.markId, false, i, wrapContentHeightViewPager), giftDownloadItemEntity.name, giftDownloadItemEntity.imgurl, giftDownloadItemEntity.markId);
            }
        }
    }

    private void addFragment(BaseFragment baseFragment, String str, String str2, String str3) {
        if (this.fragmentList == null) {
            this.fragmentList = new ArrayList();
        }
        if (this.labelList == null) {
            this.labelList = new ArrayList();
        }
        if (baseFragment != null && !baseFragment.isAdded()) {
            this.fragmentList.add(baseFragment);
            baseFragment = new GiftItemEntity();
            baseFragment.name = str;
            baseFragment.imgurl = str2;
            baseFragment.markId = str3;
            this.labelList.add(baseFragment);
        }
    }
}
