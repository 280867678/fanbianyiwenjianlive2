package com.slzhibo.library.ui.activity.home;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.db.SearchKeywordEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.KeywordEvent;
import com.slzhibo.library.model.event.SearchEvent;
import com.slzhibo.library.ui.adapter.HomeLiveAdapter;
import com.slzhibo.library.ui.adapter.MenuTabAdapter;
import com.slzhibo.library.ui.adapter.SearchKeywordAdapter;
import com.slzhibo.library.ui.fragment.SearchAllFragment;
import com.slzhibo.library.ui.fragment.SearchAllFragment.OnFragmentInteractionListener;
import com.slzhibo.library.ui.fragment.SearchAnchorFragment;
import com.slzhibo.library.ui.fragment.SearchLiveFragment;
import com.slzhibo.library.ui.presenter.SearchPresenter;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.divider.RVDividerLive;
import com.slzhibo.library.ui.view.headview.SearchHistoryHeadView;
import com.slzhibo.library.ui.view.iview.ISearchView;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.ViewPagerHelper;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.UIUtil;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import com.slzhibo.library.ui.view.widget.tagview.TagView.OnTagClickListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.EmojiFilter;
import com.slzhibo.library.utils.SoftKeyboardUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.greenrobot.eventbus.EventBus;

public class SearchActivity extends BaseActivity<SearchPresenter> implements ISearchView, OnFragmentInteractionListener {
    private EditText etSearch;
    private FrameLayout flKeywordBg;
    private List<BaseFragment> fragmentList;
    private SearchHistoryHeadView headView;
    private boolean isHistoryWord;
    private boolean isRecommendWord;
    private boolean isTagKey = false;
    private HomeLiveAdapter mAdapter;
    private LinearLayout mLLViewPagerBg;
    private RecyclerView mRecyclerView;
    private RecyclerView mRecyclerViewKeyword;
    private ViewPager mViewPager;
    private MagicIndicator magicIndicator;
    private SearchKeywordAdapter searchKeywordAdapter;

    private void initYearSkinView() {
    }

    public void onResultError(int i) {
    }

    protected SearchPresenter createPresenter() {
        return new SearchPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_search;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initView(Bundle bundle) {
        setTitle(getString(R.string.fq_hit_home_search));
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mRecyclerViewKeyword = (RecyclerView) findViewById(R.id.recycler_view_keyword);
        this.mLLViewPagerBg = (LinearLayout) findViewById(R.id.ll_view_pager);
        this.magicIndicator = (MagicIndicator) findViewById(R.id.magic_indicator);
        this.mViewPager = (ViewPager) findViewById(R.id.view_pager);
        this.etSearch = (EditText) findViewById(R.id.et_search);
        this.flKeywordBg = (FrameLayout) findViewById(R.id.fl_keyword_bg);
        initKeywordAdapter();
        initAdapter();
        ((SearchPresenter) this.mPresenter).getLiveEnjoyList(this.mStateView);
        ((SearchPresenter) this.mPresenter).getHotKeyList();
        initYearSkinView();
    }

    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new -$$Lambda$SearchActivity$epQSfplJooRBkC8-nMo4cqLMPc8());
        findViewById(R.id.tv_cancel).setOnClickListener(new -$$Lambda$SearchActivity$uy-AAPHbcRqCQ4rxlp22eawtR4Q());
        this.headView.setOnTagClickListener(new OnTagClickListener() {
            public void onSelectedTagDrag(int i, String str) {
            }

            public void onTagCrossClick(int i) {
            }

            public void onTagLongClick(int i, String str) {
            }

            public void onTagClick(int i, String str) {
                SearchActivity.this.isTagKey = true;
                SearchActivity.this.isRecommendWord = true;
                SearchActivity.this.isHistoryWord = false;
                SearchActivity.this.setSearchText(str);
            }
        }, new OnTagClickListener() {
            public void onSelectedTagDrag(int i, String str) {
            }

            public void onTagCrossClick(int i) {
            }

            public void onTagLongClick(int i, String str) {
            }

            public void onTagClick(int i, String str) {
                SearchActivity.this.isTagKey = true;
                SearchActivity.this.isHistoryWord = true;
                SearchActivity.this.isRecommendWord = false;
                SearchActivity.this.setSearchText(str);
            }
        });
        this.headView.findViewById(R.id.tv_clear).setOnClickListener(new -$$Lambda$SearchActivity$dnvwYSRhbwx-OunBHSG3xULVlBc());
        this.etSearch.setOnClickListener(-$$Lambda$SearchActivity$Em1n-xYvBgMOQ0VMGTt43eFqF7w.INSTANCE);
        this.etSearch.setOnEditorActionListener(new -$$Lambda$SearchActivity$t4l10KXvt9-SRVbTvxODfpGN0fU());
        this.searchKeywordAdapter.setOnItemClickListener(new -$$Lambda$SearchActivity$RnYwWdCbQn6CrXJKKXMF5b7NACQ());
        this.mAdapter.setOnItemClickListener(new -$$Lambda$SearchActivity$8PuogcqbIvLzRlfIQ1dCuEwQv_8());
    }

    public /* synthetic */ void lambda$initListener$0$SearchActivity() {
        ((SearchPresenter) this.mPresenter).getLiveEnjoyList(this.mStateView);
        ((SearchPresenter) this.mPresenter).getHotKeyList();
    }

    public /* synthetic */ void lambda$initListener$1$SearchActivity(View view) {
        SoftKeyboardUtils.hideSoftKeyboard(this.mActivity);
        onBackPressed();
    }

    public /* synthetic */ void lambda$initListener$2$SearchActivity(View view) {
        DBUtils.deleteAll(SearchKeywordEntity.class);
        this.headView.initHistoryTagList(new ArrayList());
    }

    public /* synthetic */ boolean lambda$initListener$4$SearchActivity(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 3) {
            i = this.etSearch.getText().toString().trim();
            if (EmojiFilter.containsEmoji(i) != null) {
                showToast(R.string.fq_no_emoji_search);
                return true;
            } else if (TextUtils.isEmpty(i) != null) {
                showToast(R.string.fq_text_search_content);
                return false;
            } else {
                SoftKeyboardUtils.hideSoftKeyboard(this.mActivity);
                DBUtils.saveOrUpdateKeyword(i);
                this.isHistoryWord = false;
                this.isRecommendWord = false;
                postSearch(i);
            }
        }
        return true;
    }

    public /* synthetic */ void lambda$initListener$5$SearchActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LabelEntity labelEntity = (LabelEntity) this.searchKeywordAdapter.getItem(i);
        if (labelEntity != null && TextUtils.isEmpty(labelEntity.keyword) == null) {
            this.isHistoryWord = false;
            this.isRecommendWord = false;
            postSearch(labelEntity.keyword);
        }
    }

    public /* synthetic */ void lambda$initListener$6$SearchActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (liveEntity != null) {
            SoftKeyboardUtils.hideSoftKeyboard(this.mActivity);
            AppUtils.startSLLiveActivityBySearch(this.mContext, liveEntity);
        }
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.headView = new SearchHistoryHeadView(this.mContext);
        this.mAdapter = new HomeLiveAdapter(R.layout.fq_item_list_live_view_new);
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.mRecyclerView.setHasFixedSize(true);
        this.mRecyclerView.addItemDecoration(new RVDividerLive(this.mContext, R.color.fq_colorWhite, true, false));
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.addHeaderView(this.headView);
        this.headView.initHistoryTagList(DBUtils.findAllWithOrder(SearchKeywordEntity.class, "insertTime desc"));
    }

    private void initKeywordAdapter() {
        this.mRecyclerViewKeyword.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerViewKeyword.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_view_divider_color));
        this.searchKeywordAdapter = new SearchKeywordAdapter(R.layout.fq_item_list_search_keyword);
        this.mRecyclerViewKeyword.setAdapter(this.searchKeywordAdapter);
        this.searchKeywordAdapter.bindToRecyclerView(this.mRecyclerViewKeyword);
    }

    private void initFragmentList() {
        this.fragmentList = new ArrayList();
        this.fragmentList.add(SearchAllFragment.newInstance());
        this.fragmentList.add(SearchAnchorFragment.newInstance());
        this.fragmentList.add(SearchLiveFragment.newInstance());
    }

    private void setSearchText(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.etSearch.setText(str);
            this.etSearch.setSelection(str.length());
            DBUtils.saveOrUpdateKeyword(str);
            postSearch(str);
        }
    }

    private void postSearch(String str) {
        if (this.fragmentList == null) {
            initFragmentList();
            initMagicIndicator(this.mContext, getSupportFragmentManager(), this.magicIndicator, this.mViewPager, this.fragmentList, Arrays.asList(this.mContext.getResources().getStringArray(R.array.fq_search_tab_menu)), 0);
        }
        int i = 4;
        this.flKeywordBg.setVisibility(4);
        this.mLLViewPagerBg.setVisibility(TextUtils.isEmpty(str) ? 4 : 0);
        ViewGroup viewGroup = this.mRecyclerView;
        if (TextUtils.isEmpty(str)) {
            i = 0;
        }
        viewGroup.setVisibility(i);
        EventBus.getDefault().postSticky(new SearchEvent(str, this.isRecommendWord, this.isHistoryWord));
    }

    private void initMagicIndicator(Context context, FragmentManager fragmentManager, MagicIndicator magicIndicator, final ViewPager viewPager, final List<BaseFragment> list, final List<String> list2, int i) {
        magicIndicator.setBackgroundColor(ContextCompat.getColor(context, R.color.fq_colorWhite));
        viewPager.setAdapter(new MenuTabAdapter(list, list2, fragmentManager));
        fragmentManager = new CommonNavigator(context);
        fragmentManager.setAdapter(new CommonNavigatorAdapter() {
            public int getCount() {
                List list = list;
                return list == null ? 0 : list.size();
            }

            public IPagerTitleView getTitleView(Context context, int i) {
                Object simplePagerTitleView = new SimplePagerTitleView(context);
                simplePagerTitleView.setText((CharSequence) list2.get(i));
                simplePagerTitleView.setTextSize(18.0f);
                simplePagerTitleView.setNormalColor(ContextCompat.getColor(context, R.color.fq_tab_menu_text_color));
                simplePagerTitleView.setSelectedColor(ContextCompat.getColor(context, R.color.fq_tab_menu_text_select_color));
                simplePagerTitleView.setOnClickListener(new -$$Lambda$SearchActivity$3$8KjNSe-hLWCknALbEcpMixhdUgs(viewPager, i));
                return simplePagerTitleView;
            }

            public IPagerIndicator getIndicator(Context context) {
                IPagerIndicator linePagerIndicator = new LinePagerIndicator(context);
                linePagerIndicator.setColors(new Integer[]{Integer.valueOf(ContextCompat.getColor(context, R.color.fq_tab_menu_text_select_color))});
                linePagerIndicator.setLineHeight((float) ConvertUtils.dp2px(2.0f));
                linePagerIndicator.setRoundRadius((float) UIUtil.dip2px(context, 3.0d));
                linePagerIndicator.setLineWidth((float) ConvertUtils.dp2px(18.0f));
                linePagerIndicator.setMode(2);
                return linePagerIndicator;
            }
        });
        magicIndicator.setNavigator(fragmentManager);
        ViewPagerHelper.bind(magicIndicator, viewPager);
        viewPager.setOffscreenPageLimit(list.size());
        viewPager.setCurrentItem(i);
    }

    public void onPagerSelectedListener(int i) {
        if (i >= 0) {
            this.mViewPager.setCurrentItem(i);
        }
    }

    public void onLiveListSuccess(List<LiveEntity> list) {
        this.mAdapter.setNewData(list);
    }

    public void onHotKeyListSuccess(List<LabelEntity> list) {
        this.headView.initHotTagList(list);
    }

    public void onAutoKeyListSuccess(String str, List<LabelEntity> list) {
        this.flKeywordBg.setVisibility(TextUtils.isEmpty(str) ? 4 : 0);
        this.searchKeywordAdapter.setKeyWord(str);
        this.searchKeywordAdapter.setNewData(list);
    }

    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if ((baseEvent instanceof KeywordEvent) != null) {
            this.headView.initHistoryTagList(DBUtils.findAllWithOrder(SearchKeywordEntity.class, "insertTime desc"));
        }
    }
}
