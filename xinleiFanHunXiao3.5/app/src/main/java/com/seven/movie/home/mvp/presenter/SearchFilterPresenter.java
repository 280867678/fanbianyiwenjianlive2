package com.seven.movie.home.mvp.presenter;

import android.content.Context;
import android.os.Bundle;
import android.util.ArrayMap;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commondata.entity.req.SearchInfoq;
import com.seven.movie.commonres.utils.FilterUtils;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.bean.Yearp;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.home.C4541R;
import com.seven.movie.home.mvp.contract.SearchFilterContract;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes12.dex */
public class SearchFilterPresenter extends HLWBasePresenter<SearchFilterContract.Model, SearchFilterContract.View> {
    private static final int FIRST_PAGE = 1;
    private static final int OFFSET_SIZE = 2;
    public static final String SEARCH_TYPE = "type";
    private int currentPage = 1;
    private Map<Integer, List<Integer>> mMap;
    SearchInfoq mSearchInfoq;
    private List<SearchTypep> mSearchTypeps;
    private List<Yearp> mYearpList;
    private int type;

    static /* synthetic */ int access$008(SearchFilterPresenter searchFilterPresenter) {
        int i = searchFilterPresenter.currentPage;
        searchFilterPresenter.currentPage = i + 1;
        return i;
    }

    @Inject
    public SearchFilterPresenter(SearchFilterContract.Model model, SearchFilterContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        String str;
        super.init(bundle);
        this.type = bundle.getInt("type", 1);
        getTypes();
        int i = this.type;
        if (i == 1) {
            ((SearchFilterContract.View) this.mRootView).addAvHeadHeader();
            str = "AV";
        } else if (i == 3) {
            ((SearchFilterContract.View) this.mRootView).addAvHeadHeader();
            str = "三级";
        } else if (i == 4) {
            ((SearchFilterContract.View) this.mRootView).addAvHeadHeader();
            str = "动画";
        } else if (i == 2) {
            ((SearchFilterContract.View) this.mRootView).addSVideoHeader();
            str = "短片";
        } else if (i == 21) {
            ((SearchFilterContract.View) this.mRootView).addAvHeadHeader();
            this.mMap = initArea(this.mApplication);
            str = "电影";
        } else if (i == 22) {
            ((SearchFilterContract.View) this.mRootView).addAvHeadHeader();
            this.mMap = initArea(this.mApplication);
            str = "电视剧";
        } else if (i == 23) {
            ((SearchFilterContract.View) this.mRootView).addAvHeadHeader();
            this.mMap = initArea(this.mApplication);
            str = "动漫";
        } else if (i == 24) {
            ((SearchFilterContract.View) this.mRootView).addAvHeadHeader();
            this.mMap = initArea(this.mApplication);
            str = "综艺";
        } else {
            str = "";
        }
        ((SearchFilterContract.View) this.mRootView).setTitle(str);
        this.mSearchInfoq = new SearchInfoq();
        this.mSearchInfoq.setType(this.type);
        refreshData(true, true);
    }

    public void refreshData(boolean z, boolean z2) {
        if (z) {
            this.currentPage = 1;
            BaseQuickAdapter adapter = ((SearchFilterContract.View) this.mRootView).getRecyclerView().getAdapter();
            if (!(adapter == null || adapter.getData() == null || adapter.getData().size() <= 0)) {
                adapter.getData().clear();
                adapter.notifyDataSetChanged();
            }
        }
        BasePageReq<SearchInfoq> basePageReq = new BasePageReq<>();
        basePageReq.setPageSize(12);
        basePageReq.setCurrentPage(this.currentPage);
        basePageReq.setData(this.mSearchInfoq);
        ((SearchFilterContract.Model) this.mModel).getSearchInfo(basePageReq).compose(composeHasLoading(this.mApplication, this.mRootView, z2)).subscribe(new ResultHandleSubscriber<List<PVideoPage>>(this.mApplication) { // from class: com.seven.movie.home.mvp.presenter.SearchFilterPresenter.1
            public void onSuccessHandler(List<PVideoPage> list) {
                if (list == null || list.size() <= 0) {
                    if (SearchFilterPresenter.this.currentPage == 1) {
                        ((SearchFilterContract.View) ((BasePresenter) SearchFilterPresenter.this).mRootView).setData(new ArrayList());
                    } else {
                        ((SearchFilterContract.View) ((BasePresenter) SearchFilterPresenter.this).mRootView).setMoreData(new ArrayList());
                    }
                } else if (SearchFilterPresenter.this.currentPage == 1) {
                    ((SearchFilterContract.View) ((BasePresenter) SearchFilterPresenter.this).mRootView).setData(list);
                    if (list.size() == 12) {
                        SearchFilterPresenter.access$008(SearchFilterPresenter.this);
                    }
                } else {
                    ((SearchFilterContract.View) ((BasePresenter) SearchFilterPresenter.this).mRootView).setMoreData(list);
                    SearchFilterPresenter.access$008(SearchFilterPresenter.this);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                if (SearchFilterPresenter.this.currentPage == 1) {
                    ((SearchFilterContract.View) ((BasePresenter) SearchFilterPresenter.this).mRootView).setData(new ArrayList());
                    ((SearchFilterContract.View) ((BasePresenter) SearchFilterPresenter.this).mRootView).showErrorView();
                    return;
                }
                ((SearchFilterContract.View) ((BasePresenter) SearchFilterPresenter.this).mRootView).setMoreData(new ArrayList());
            }
        });
    }

    public void refreshAVData(Context context) {
        List asList = Arrays.asList(context.getResources().getStringArray(C4541R.array.filter_area));
        List<String> mosaic = Values.getInstance().getMosaic();
        List asList2 = Arrays.asList(context.getResources().getStringArray(C4541R.array.filter_chinese));
        List asList3 = Arrays.asList(context.getResources().getStringArray(C4541R.array.filter_publish_filter));
        ArrayList arrayList = new ArrayList();
        arrayList.add(asList);
        arrayList.add(mosaic);
        arrayList.add(asList2);
        arrayList.add(asList3);
        ((SearchFilterContract.View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void refreshThirdLevelData(Context context) {
        List asList = Arrays.asList(context.getResources().getStringArray(C4541R.array.filter_area));
        List asList2 = Arrays.asList(context.getResources().getStringArray(C4541R.array.filter_publish_filter));
        ArrayList arrayList = new ArrayList();
        arrayList.add(asList);
        arrayList.add(asList2);
        ((SearchFilterContract.View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void refreshSVedioData(Context context, List<String> list) {
        List asList = Arrays.asList(context.getResources().getStringArray(C4541R.array.filter_area));
        List asList2 = Arrays.asList(context.getResources().getStringArray(C4541R.array.filter_publish_filter));
        ArrayList arrayList = new ArrayList();
        arrayList.add(asList2);
        arrayList.add(list);
        arrayList.add(asList);
        ((SearchFilterContract.View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void refreshPMData(Context context, int i, List<String> list) {
        List arrayList = new ArrayList();
        if (i == 21) {
            arrayList = Arrays.asList(context.getResources().getStringArray(C4541R.array.filter_area_movie));
        } else if (i == 22) {
            arrayList = Arrays.asList(context.getResources().getStringArray(C4541R.array.filter_area_tv));
        } else if (i == 23) {
            arrayList = Arrays.asList(context.getResources().getStringArray(C4541R.array.filter_area_anime));
        } else if (i == 24) {
            arrayList = Arrays.asList(context.getResources().getStringArray(C4541R.array.filter_area_variety));
        }
        List asList = Arrays.asList(context.getResources().getStringArray(C4541R.array.filter_more_type));
        ArrayList arrayList2 = new ArrayList();
        if (arrayList.size() > 0) {
            arrayList2.add(arrayList);
        }
        arrayList2.add(list);
        arrayList2.add(asList);
        ((SearchFilterContract.View) this.mRootView).refreshTabDataSuccess(arrayList2);
    }

    public void getTypes() {
        ((SearchFilterContract.Model) this.mModel).getSearchTypes(this.type).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<List<SearchTypep>>() { // from class: com.seven.movie.home.mvp.presenter.SearchFilterPresenter.2
            public void onSuccessHandler(List<SearchTypep> list) throws Exception {
                if (list != null && list.size() > 0) {
                    if (SearchFilterPresenter.this.type == 1 || SearchFilterPresenter.this.type == 4) {
                        SearchFilterPresenter searchFilterPresenter = SearchFilterPresenter.this;
                        searchFilterPresenter.refreshAVData(((HLWBasePresenter) searchFilterPresenter).mApplication);
                        ((SearchFilterContract.View) ((BasePresenter) SearchFilterPresenter.this).mRootView).setClassificationDatas(list);
                        ((SearchFilterContract.View) ((BasePresenter) SearchFilterPresenter.this).mRootView).showTypeError(false);
                    } else if (SearchFilterPresenter.this.type == 3) {
                        SearchFilterPresenter searchFilterPresenter2 = SearchFilterPresenter.this;
                        searchFilterPresenter2.refreshThirdLevelData(((HLWBasePresenter) searchFilterPresenter2).mApplication);
                        ((SearchFilterContract.View) ((BasePresenter) SearchFilterPresenter.this).mRootView).setClassificationDatas(list);
                        ((SearchFilterContract.View) ((BasePresenter) SearchFilterPresenter.this).mRootView).showTypeError(false);
                    } else if (SearchFilterPresenter.this.type == 2) {
                        SearchFilterPresenter searchFilterPresenter3 = SearchFilterPresenter.this;
                        searchFilterPresenter3.refreshSVedioData(((HLWBasePresenter) searchFilterPresenter3).mApplication, SearchFilterPresenter.this.changeSVedioTypeData(list));
                        list.add(0, new SearchTypep());
                        SearchFilterPresenter.this.mSearchTypeps = list;
                        ((SearchFilterContract.View) ((BasePresenter) SearchFilterPresenter.this).mRootView).setClassificationDatas(list);
                        ((SearchFilterContract.View) ((BasePresenter) SearchFilterPresenter.this).mRootView).showTypeError(false);
                    } else if (SearchFilterPresenter.this.type == 21 || SearchFilterPresenter.this.type == 22 || SearchFilterPresenter.this.type == 23 || SearchFilterPresenter.this.type == 24 || SearchFilterPresenter.this.type == 25) {
                        SearchFilterPresenter.this.searchYearType(list);
                    }
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((SearchFilterContract.View) ((BasePresenter) SearchFilterPresenter.this).mRootView).showTypeError(true);
            }
        });
    }

    public void searchYearType(final List<SearchTypep> list) {
        ((SearchFilterContract.Model) this.mModel).searchYearType().compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<List<Yearp>>() { // from class: com.seven.movie.home.mvp.presenter.SearchFilterPresenter.3
            public void onSuccessHandler(List<Yearp> list2) throws Exception {
                SearchFilterPresenter searchFilterPresenter = SearchFilterPresenter.this;
                searchFilterPresenter.refreshPMData(((HLWBasePresenter) searchFilterPresenter).mApplication, SearchFilterPresenter.this.type, SearchFilterPresenter.this.changeYearData(list2));
                list2.add(0, new Yearp());
                SearchFilterPresenter.this.mYearpList = list2;
                ((SearchFilterContract.View) ((BasePresenter) SearchFilterPresenter.this).mRootView).setClassificationDatas(list);
                ((SearchFilterContract.View) ((BasePresenter) SearchFilterPresenter.this).mRootView).showTypeError(false);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((SearchFilterContract.View) ((BasePresenter) SearchFilterPresenter.this).mRootView).showTypeError(true);
            }
        });
    }

    public void searchOnClick(int i, int i2, String str) {
        int i3 = this.type;
        if (i3 == 1 || i3 == 4) {
            setSearchAvInfo(i, i2, str);
        } else if (i3 == 3) {
            setThirdLevelInfo(i, i2, str);
        } else if (i3 == 2) {
            setSearchSVedioInfo(i, i2, str);
        } else if (i3 == 21 || i3 == 22 || i3 == 23 || i3 == 24 || i3 == 25) {
            setSearchPMInfo(i, i2, str);
        }
    }

    public void setSearchPMInfo(int i, int i2, String str) {
        if (i == 0) {
            this.mSearchInfoq.setArea(this.mMap.get(Integer.valueOf(this.type)).get(i2).intValue());
        } else if (i == 1) {
            this.mSearchInfoq.setYearId(this.mYearpList.get(i2).getId());
        } else if (i == 2) {
            this.mSearchInfoq.setQueryType(i2 + 2);
        }
        ((SearchFilterContract.View) this.mRootView).setFilterInfo(i, str);
        refreshData(true, true);
    }

    public void setSearchAvInfo(int i, int i2, String str) {
        if (i == 0) {
            this.mSearchInfoq.setArea(i2);
        } else if (i != 1) {
            int i3 = 2;
            if (i == 2) {
                this.mSearchInfoq.setChineseSubtitle(i2);
            } else if (i == 3) {
                SearchInfoq searchInfoq = this.mSearchInfoq;
                if (i2 != 0) {
                    i3 = 1;
                }
                searchInfoq.setQueryType(i3);
            }
        } else {
            this.mSearchInfoq.setIsMosaic(i2);
        }
        ((SearchFilterContract.View) this.mRootView).setFilterInfo(i, str);
        refreshData(true, true);
    }

    public void setThirdLevelInfo(int i, int i2, String str) {
        if (i == 0) {
            this.mSearchInfoq.setArea(i2);
        } else if (i == 1) {
            this.mSearchInfoq.setQueryType(i2 == 0 ? 2 : 1);
        }
        ((SearchFilterContract.View) this.mRootView).setFilterInfo(i, str);
        refreshData(true, true);
    }

    public void setSearchSVedioInfo(int i, int i2, String str) {
        int i3 = 2;
        if (this.mSearchInfoq == null) {
            this.mSearchInfoq = new SearchInfoq();
            this.mSearchInfoq.setType(2);
        }
        if (i == 0) {
            SearchInfoq searchInfoq = this.mSearchInfoq;
            if (i2 != 0) {
                i3 = 1;
            }
            searchInfoq.setQueryType(i3);
        } else if (i != 1) {
            if (i == 2) {
                this.mSearchInfoq.setArea(i2);
            }
        } else if (i2 > 0) {
            this.mSearchInfoq.setTypeIdList(Arrays.asList(Integer.valueOf(this.mSearchTypeps.get(i2).getId())));
        } else {
            this.mSearchInfoq.setTypeIdList(new ArrayList());
        }
        ((SearchFilterContract.View) this.mRootView).setFilterInfo(i, str);
        refreshData(true, true);
    }

    public List<String> changeSVedioTypeData(List<SearchTypep> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("所有分类");
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(StringUtils.emptyString(list.get(i).getName()));
        }
        return arrayList;
    }

    public List<String> changeYearData(List<Yearp> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("全部年份");
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(StringUtils.emptyString(list.get(i).getName()));
        }
        return arrayList;
    }

    public void setClassificationValue(List<SearchTypep> list) {
        this.mSearchInfoq.setTypeIdList(FilterUtils.getTypeIds(list));
    }

    public Map<Integer, List<Integer>> initArea(Context context) {
        ArrayMap arrayMap = new ArrayMap();
        List<Integer> changeInteger = changeInteger(context.getResources().getIntArray(C4541R.array.filter_area_movie_type));
        List<Integer> changeInteger2 = changeInteger(context.getResources().getIntArray(C4541R.array.filter_area_tv_type));
        List<Integer> changeInteger3 = changeInteger(context.getResources().getIntArray(C4541R.array.filter_area_anime_type));
        List<Integer> changeInteger4 = changeInteger(context.getResources().getIntArray(C4541R.array.filter_area_variety_type));
        arrayMap.put(21, changeInteger);
        arrayMap.put(22, changeInteger2);
        arrayMap.put(23, changeInteger3);
        arrayMap.put(24, changeInteger4);
        return arrayMap;
    }

    public List<Integer> changeInteger(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }
}
