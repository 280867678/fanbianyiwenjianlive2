package com.slzhibo.library.p095ui.activity.home;

import android.content.Context;
import android.os.Bundle;
import android.support.p002v4.app.FragmentManager;
import android.support.p002v4.content.ContextCompat;
import android.support.p002v4.view.ViewPager;
import android.support.p005v7.widget.DefaultItemAnimator;
import android.support.p005v7.widget.GridLayoutManager;
import android.support.p005v7.widget.LinearLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.KeywordEvent;
import com.slzhibo.library.model.event.SearchEvent;
import com.slzhibo.library.model.p094db.SearchKeywordEntity;
import com.slzhibo.library.p095ui.adapter.HomeLiveAdapter;
import com.slzhibo.library.p095ui.adapter.MenuTabAdapter;
import com.slzhibo.library.p095ui.adapter.SearchKeywordAdapter;
import com.slzhibo.library.p095ui.fragment.SearchAllFragment;
import com.slzhibo.library.p095ui.fragment.SearchAnchorFragment;
import com.slzhibo.library.p095ui.fragment.SearchLiveFragment;
import com.slzhibo.library.p095ui.presenter.SearchPresenter;
import com.slzhibo.library.p095ui.view.divider.RVDividerLinear;
import com.slzhibo.library.p095ui.view.divider.RVDividerLive;
import com.slzhibo.library.p095ui.view.headview.SearchHistoryHeadView;
import com.slzhibo.library.p095ui.view.iview.ISearchView;
import com.slzhibo.library.p095ui.view.widget.StateView;
import com.slzhibo.library.p095ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.p095ui.view.widget.magicindicator.ViewPagerHelper;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.UIUtil;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import com.slzhibo.library.p095ui.view.widget.tagview.TagView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.EmojiFilter;
import com.slzhibo.library.utils.SoftKeyboardUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.greenrobot.eventbus.EventBus;

/* renamed from: com.slzhibo.library.ui.activity.home.SearchActivity */
public class SearchActivity extends BaseActivity<SearchPresenter> implements ISearchView, SearchAllFragment.OnFragmentInteractionListener {
    private EditText etSearch;
    private FrameLayout flKeywordBg;
    private List<BaseFragment> fragmentList;
    private SearchHistoryHeadView headView;
    private boolean isHistoryWord;
    private boolean isRecommendWord;
    private boolean isTagKey;
    private HomeLiveAdapter mAdapter;
    private LinearLayout mLLViewPagerBg;
    private RecyclerView mRecyclerView;
    private RecyclerView mRecyclerViewKeyword;
    private ViewPager mViewPager;
    private MagicIndicator magicIndicator;
    private SearchKeywordAdapter searchKeywordAdapter;

    private void initYearSkinView() {
    }

    @Override // com.slzhibo.library.base.BaseView
    public void onResultError(int i) {
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public SearchPresenter createPresenter() {
        return new SearchPresenter(this.mContext, this);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R$layout.fq_activity_search;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public View injectStateView() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setTitle(getString(R$string.fq_hit_home_search));
        this.mRecyclerView = (RecyclerView) findViewById(R$id.recycler_view);
        this.mRecyclerViewKeyword = (RecyclerView) findViewById(R$id.recycler_view_keyword);
        this.mLLViewPagerBg = (LinearLayout) findViewById(R$id.ll_view_pager);
        this.magicIndicator = (MagicIndicator) findViewById(R$id.magic_indicator);
        this.mViewPager = (ViewPager) findViewById(R$id.view_pager);
        this.etSearch = (EditText) findViewById(R$id.et_search);
        this.flKeywordBg = (FrameLayout) findViewById(R$id.fl_keyword_bg);
        initKeywordAdapter();
        initAdapter();
        ((SearchPresenter) this.mPresenter).getLiveEnjoyList(this.mStateView);
        ((SearchPresenter) this.mPresenter).getHotKeyList();
        initYearSkinView();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() {
            /* class com.slzhibo.library.p095ui.activity.home.$$Lambda$SearchActivity$epQSfplJooRBkC8nMo4cqLMPc8 */

            @Override // com.slzhibo.library.p095ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                SearchActivity.this.lambda$initListener$0$SearchActivity();
            }
        });
        findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.p095ui.activity.home.$$Lambda$SearchActivity$uyAAPHbcRqCQ4rxlp22eawtR4Q */

            public final void onClick(View view) {
                SearchActivity.this.lambda$initListener$1$SearchActivity(view);
            }
        });
        this.headView.setOnTagClickListener(new TagView.OnTagClickListener() {
            /* class com.slzhibo.library.p095ui.activity.home.SearchActivity.C29051 */

            @Override // com.slzhibo.library.p095ui.view.widget.tagview.TagView.OnTagClickListener
            public void onSelectedTagDrag(int i, String str) {
            }

            @Override // com.slzhibo.library.p095ui.view.widget.tagview.TagView.OnTagClickListener
            public void onTagCrossClick(int i) {
            }

            @Override // com.slzhibo.library.p095ui.view.widget.tagview.TagView.OnTagClickListener
            public void onTagLongClick(int i, String str) {
            }

            @Override // com.slzhibo.library.p095ui.view.widget.tagview.TagView.OnTagClickListener
            public void onTagClick(int i, String str) {
                SearchActivity.this.isTagKey = true;
                SearchActivity.this.isRecommendWord = true;
                SearchActivity.this.isHistoryWord = false;
                SearchActivity.this.setSearchText(str);
            }
        }, new TagView.OnTagClickListener() {
            /* class com.slzhibo.library.p095ui.activity.home.SearchActivity.C29062 */

            @Override // com.slzhibo.library.p095ui.view.widget.tagview.TagView.OnTagClickListener
            public void onSelectedTagDrag(int i, String str) {
            }

            @Override // com.slzhibo.library.p095ui.view.widget.tagview.TagView.OnTagClickListener
            public void onTagCrossClick(int i) {
            }

            @Override // com.slzhibo.library.p095ui.view.widget.tagview.TagView.OnTagClickListener
            public void onTagLongClick(int i, String str) {
            }

            @Override // com.slzhibo.library.p095ui.view.widget.tagview.TagView.OnTagClickListener
            public void onTagClick(int i, String str) {
                SearchActivity.this.isTagKey = true;
                SearchActivity.this.isHistoryWord = true;
                SearchActivity.this.isRecommendWord = false;
                SearchActivity.this.setSearchText(str);
            }
        });
        this.headView.findViewById(R$id.tv_clear).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.p095ui.activity.home.$$Lambda$SearchActivity$dnvwYSRhbwxOunBHSG3xULVlBc */

            public final void onClick(View view) {
                SearchActivity.this.lambda$initListener$2$SearchActivity(view);
            }
        });
        this.etSearch.setOnClickListener($$Lambda$SearchActivity$Em1nxYvBgMOQ0VMGTt43eFqF7w.INSTANCE);
        this.etSearch.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            /* class com.slzhibo.library.p095ui.activity.home.$$Lambda$SearchActivity$t4l10KXvt9SRVbTvxODfpGN0fU */

            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return SearchActivity.this.lambda$initListener$4$SearchActivity(textView, i, keyEvent);
            }
        });
        this.searchKeywordAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.p095ui.activity.home.$$Lambda$SearchActivity$RnYwWdCbQn6CrXJKKXMF5b7NACQ */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SearchActivity.this.lambda$initListener$5$SearchActivity(baseQuickAdapter, view, i);
            }
        });
        this.mAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.p095ui.activity.home.$$Lambda$SearchActivity$8PuogcqbIvLzRlfIQ1dCuEwQv_8 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SearchActivity.this.lambda$initListener$6$SearchActivity(baseQuickAdapter, view, i);
            }
        });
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
            String trim = this.etSearch.getText().toString().trim();
            if (EmojiFilter.containsEmoji(trim)) {
                showToast(R$string.fq_no_emoji_search);
                return true;
            } else if (TextUtils.isEmpty(trim)) {
                showToast(R$string.fq_text_search_content);
                return false;
            } else {
                SoftKeyboardUtils.hideSoftKeyboard(this.mActivity);
                DBUtils.saveOrUpdateKeyword(trim);
                this.isHistoryWord = false;
                this.isRecommendWord = false;
                postSearch(trim);
            }
        }
        return true;
    }

    public /* synthetic */ void lambda$initListener$5$SearchActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LabelEntity labelEntity = (LabelEntity) this.searchKeywordAdapter.getItem(i);
        if (labelEntity != null && !TextUtils.isEmpty(labelEntity.keyword)) {
            this.isHistoryWord = false;
            this.isRecommendWord = false;
            postSearch(labelEntity.keyword);
        }
    }

    public /* synthetic */ void lambda$initListener$6$SearchActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (liveEntity != null) {
            SoftKeyboardUtils.hideSoftKeyboard(this.mActivity);
            AppUtils.startSLLiveActivity(this.mContext, liveEntity, "2", getString(R$string.fq_live_enter_source_search));
        }
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.headView = new SearchHistoryHeadView(this.mContext);
        this.mAdapter = new HomeLiveAdapter(R$layout.fq_item_list_live_view_new);
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.mRecyclerView.setHasFixedSize(true);
        this.mRecyclerView.addItemDecoration(new RVDividerLive(this.mContext, R$color.fq_colorWhite, true, false));
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.addHeaderView(this.headView);
        this.headView.initHistoryTagList(DBUtils.findAllWithOrder(SearchKeywordEntity.class, "insertTime desc"));
    }

    private void initKeywordAdapter() {
        this.mRecyclerViewKeyword.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerViewKeyword.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_view_divider_color));
        this.searchKeywordAdapter = new SearchKeywordAdapter(R$layout.fq_item_list_search_keyword);
        this.mRecyclerViewKeyword.setAdapter(this.searchKeywordAdapter);
        this.searchKeywordAdapter.bindToRecyclerView(this.mRecyclerViewKeyword);
    }

    private void initFragmentList() {
        this.fragmentList = new ArrayList();
        this.fragmentList.add(SearchAllFragment.newInstance());
        this.fragmentList.add(SearchAnchorFragment.newInstance());
        this.fragmentList.add(SearchLiveFragment.newInstance());
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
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
            initMagicIndicator(this.mContext, getSupportFragmentManager(), this.magicIndicator, this.mViewPager, this.fragmentList, Arrays.asList(this.mContext.getResources().getStringArray(R$array.fq_search_tab_menu)), 0);
        }
        int i = 4;
        this.flKeywordBg.setVisibility(4);
        this.mLLViewPagerBg.setVisibility(TextUtils.isEmpty(str) ? 4 : 0);
        RecyclerView recyclerView = this.mRecyclerView;
        if (TextUtils.isEmpty(str)) {
            i = 0;
        }
        recyclerView.setVisibility(i);
        EventBus.getDefault().postSticky(new SearchEvent(str, this.isRecommendWord, this.isHistoryWord));
    }

    private void initMagicIndicator(Context context, FragmentManager fragmentManager, MagicIndicator magicIndicator2, final ViewPager viewPager, final List<BaseFragment> list, final List<String> list2, int i) {
        magicIndicator2.setBackgroundColor(ContextCompat.getColor(context, R$color.fq_colorWhite));
        viewPager.setAdapter(new MenuTabAdapter(list, list2, fragmentManager));
        CommonNavigator commonNavigator = new CommonNavigator(context);
        commonNavigator.setAdapter(new CommonNavigatorAdapter(this) {
            /* class com.slzhibo.library.p095ui.activity.home.SearchActivity.C29073 */

            @Override // com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public int getCount() {
                List list = list;
                if (list == null) {
                    return 0;
                }
                return list.size();
            }

            @Override // com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public IPagerTitleView getTitleView(Context context, int i) {
                SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
                simplePagerTitleView.setText((CharSequence) list2.get(i));
                simplePagerTitleView.setTextSize(18.0f);
                simplePagerTitleView.setNormalColor(ContextCompat.getColor(context, R$color.fq_tab_menu_text_color));
                simplePagerTitleView.setSelectedColor(ContextCompat.getColor(context, R$color.fq_tab_menu_text_select_color));
                simplePagerTitleView.setOnClickListener(new View.OnClickListener(i) {
                    /* class com.slzhibo.library.p095ui.activity.home.$$Lambda$SearchActivity$3$oDg8pcEEvju0Mxo7qg0gSSIYF4 */
                    private final /* synthetic */ int f$1;

                    {
                        this.f$1 = r2;
                    }

                    public final void onClick(View view) {
                        ViewPager.this.setCurrentItem(this.f$1);
                    }
                });
                return simplePagerTitleView;
            }

            @Override // com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public IPagerIndicator getIndicator(Context context) {
                LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
                linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(context, R$color.fq_tab_menu_text_select_color)));
                linePagerIndicator.setLineHeight((float) ConvertUtils.dp2px(2.0f));
                linePagerIndicator.setRoundRadius((float) UIUtil.dip2px(context, 3.0d));
                linePagerIndicator.setLineWidth((float) ConvertUtils.dp2px(18.0f));
                linePagerIndicator.setMode(2);
                return linePagerIndicator;
            }
        });
        magicIndicator2.setNavigator(commonNavigator);
        ViewPagerHelper.bind(magicIndicator2, viewPager);
        viewPager.setOffscreenPageLimit(list.size());
        viewPager.setCurrentItem(i);
    }

    @Override // com.slzhibo.library.p095ui.fragment.SearchAllFragment.OnFragmentInteractionListener
    public void onPagerSelectedListener(int i) {
        if (i >= 0) {
            this.mViewPager.setCurrentItem(i);
        }
    }

    @Override // com.slzhibo.library.p095ui.view.iview.ISearchView
    public void onLiveListSuccess(List<LiveEntity> list) {
        this.mAdapter.setNewData(list);
    }

    @Override // com.slzhibo.library.p095ui.view.iview.ISearchView
    public void onHotKeyListSuccess(List<LabelEntity> list) {
        this.headView.initHotTagList(list);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if (baseEvent instanceof KeywordEvent) {
            this.headView.initHistoryTagList(DBUtils.findAllWithOrder(SearchKeywordEntity.class, "insertTime desc"));
        }
    }
}
