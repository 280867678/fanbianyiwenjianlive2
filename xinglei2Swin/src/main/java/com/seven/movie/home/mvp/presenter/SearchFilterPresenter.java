package com.seven.movie.home.mvp.presenter;

import android.content.Context;
import android.os.Bundle;
import android.util.ArrayMap;
import com.common.use.util.StringUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commondata.entity.req.SearchInfoq;
import com.seven.movie.commonres.utils.FilterUtils;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.bean.Yearp;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.home.R;
import com.seven.movie.home.mvp.contract.SearchFilterContract$Model;
import com.seven.movie.home.mvp.contract.SearchFilterContract$View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

@FragmentScope
public class SearchFilterPresenter extends HLWBasePresenter<SearchFilterContract$Model, SearchFilterContract$View> {
    private static final int FIRST_PAGE = 1;
    private static final int OFFSET_SIZE = 2;
    public static final String SEARCH_TYPE = "type";
    private int currentPage = 1;
    private Map<Integer, List<Integer>> mMap;
    SearchInfoq mSearchInfoq;
    private List<SearchTypep> mSearchTypeps;
    private List<Yearp> mYearpList;
    private int type;

    @Inject
    public SearchFilterPresenter(SearchFilterContract$Model searchFilterContract$Model, SearchFilterContract$View searchFilterContract$View) {
        super(searchFilterContract$Model, searchFilterContract$View);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        this.type = bundle.getInt("type", 1);
        getTypes();
        bundle = this.type;
        if (bundle == 1) {
            ((SearchFilterContract$View) this.mRootView).addAvHeadHeader();
            bundle = "AV";
        } else if (bundle == 3) {
            ((SearchFilterContract$View) this.mRootView).addAvHeadHeader();
            bundle = "三级";
        } else if (bundle == 4) {
            ((SearchFilterContract$View) this.mRootView).addAvHeadHeader();
            bundle = "动画";
        } else if (bundle == 2) {
            ((SearchFilterContract$View) this.mRootView).addSVideoHeader();
            bundle = "短片";
        } else if (bundle == 21) {
            ((SearchFilterContract$View) this.mRootView).addAvHeadHeader();
            this.mMap = initArea(this.mApplication);
            bundle = "电影";
        } else if (bundle == 22) {
            ((SearchFilterContract$View) this.mRootView).addAvHeadHeader();
            this.mMap = initArea(this.mApplication);
            bundle = "电视剧";
        } else if (bundle == 23) {
            ((SearchFilterContract$View) this.mRootView).addAvHeadHeader();
            this.mMap = initArea(this.mApplication);
            bundle = "动漫";
        } else if (bundle == 24) {
            ((SearchFilterContract$View) this.mRootView).addAvHeadHeader();
            this.mMap = initArea(this.mApplication);
            bundle = "综艺";
        } else {
            bundle = "";
        }
        ((SearchFilterContract$View) this.mRootView).setTitle(bundle);
        this.mSearchInfoq = new SearchInfoq();
        this.mSearchInfoq.setType(this.type);
        refreshData(true, true);
    }

    public void refreshData(boolean z, boolean z2) {
        if (z) {
            this.currentPage = true;
            z = ((SearchFilterContract$View) this.mRootView).getRecyclerView().getAdapter();
            if (z && z.getData() != null && z.getData().size() > 0) {
                z.getData().clear();
                z.notifyDataSetChanged();
            }
        }
        z = new BasePageReq();
        z.setPageSize(12);
        z.setCurrentPage(this.currentPage);
        z.setData(this.mSearchInfoq);
        ((SearchFilterContract$Model) this.mModel).getSearchInfo(z).compose(composeHasLoading(this.mApplication, this.mRootView, z2)).subscribe(new ResultHandleSubscriber<List<PVideoPage>>(this.mApplication) {
            public void onSuccessHandler(List<PVideoPage> list) {
                if (list == null || list.size() <= 0) {
                    if (SearchFilterPresenter.this.currentPage == 1) {
                        ((SearchFilterContract$View) SearchFilterPresenter.this.mRootView).setData(new ArrayList());
                    } else {
                        ((SearchFilterContract$View) SearchFilterPresenter.this.mRootView).setMoreData(new ArrayList());
                    }
                } else if (SearchFilterPresenter.this.currentPage == 1) {
                    ((SearchFilterContract$View) SearchFilterPresenter.this.mRootView).setData(list);
                    if (list.size() == 12) {
                        SearchFilterPresenter.this.currentPage = SearchFilterPresenter.this.currentPage + 1;
                    }
                } else {
                    ((SearchFilterContract$View) SearchFilterPresenter.this.mRootView).setMoreData(list);
                    SearchFilterPresenter.this.currentPage = SearchFilterPresenter.this.currentPage + 1;
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                if (SearchFilterPresenter.this.currentPage == 1) {
                    ((SearchFilterContract$View) SearchFilterPresenter.this.mRootView).setData(new ArrayList());
                    ((SearchFilterContract$View) SearchFilterPresenter.this.mRootView).showErrorView();
                    return;
                }
                ((SearchFilterContract$View) SearchFilterPresenter.this.mRootView).setMoreData(new ArrayList());
            }
        });
    }

    public void refreshAVData(Context context) {
        List asList = Arrays.asList(context.getResources().getStringArray(R.array.filter_area));
        List mosaic = Values.getInstance().getMosaic();
        List asList2 = Arrays.asList(context.getResources().getStringArray(R.array.filter_chinese));
        context = Arrays.asList(context.getResources().getStringArray(R.array.filter_publish_filter));
        List arrayList = new ArrayList();
        arrayList.add(asList);
        arrayList.add(mosaic);
        arrayList.add(asList2);
        arrayList.add(context);
        ((SearchFilterContract$View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void refreshThirdLevelData(Context context) {
        List asList = Arrays.asList(context.getResources().getStringArray(R.array.filter_area));
        context = Arrays.asList(context.getResources().getStringArray(R.array.filter_publish_filter));
        List arrayList = new ArrayList();
        arrayList.add(asList);
        arrayList.add(context);
        ((SearchFilterContract$View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void refreshSVedioData(Context context, List<String> list) {
        List asList = Arrays.asList(context.getResources().getStringArray(R.array.filter_area));
        context = Arrays.asList(context.getResources().getStringArray(R.array.filter_publish_filter));
        List arrayList = new ArrayList();
        arrayList.add(context);
        arrayList.add(list);
        arrayList.add(asList);
        ((SearchFilterContract$View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void refreshPMData(Context context, int i, List<String> list) {
        List arrayList = new ArrayList();
        if (i == 21) {
            arrayList = Arrays.asList(context.getResources().getStringArray(R.array.filter_area_movie));
        } else if (i == 22) {
            arrayList = Arrays.asList(context.getResources().getStringArray(R.array.filter_area_tv));
        } else if (i == 23) {
            arrayList = Arrays.asList(context.getResources().getStringArray(R.array.filter_area_anime));
        } else if (i == 24) {
            arrayList = Arrays.asList(context.getResources().getStringArray(R.array.filter_area_variety));
        }
        context = Arrays.asList(context.getResources().getStringArray(R.array.filter_more_type));
        i = new ArrayList();
        if (arrayList.size() > 0) {
            i.add(arrayList);
        }
        i.add(list);
        i.add(context);
        ((SearchFilterContract$View) this.mRootView).refreshTabDataSuccess(i);
    }

    public void getTypes() {
        ((SearchFilterContract$Model) this.mModel).getSearchTypes(this.type).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<List<SearchTypep>>() {
            public void onSuccessHandler(List<SearchTypep> list) throws Exception {
                if (list != null && list.size() > 0) {
                    SearchFilterPresenter searchFilterPresenter;
                    if (SearchFilterPresenter.this.type != 1) {
                        if (SearchFilterPresenter.this.type != 4) {
                            if (SearchFilterPresenter.this.type == 3) {
                                searchFilterPresenter = SearchFilterPresenter.this;
                                searchFilterPresenter.refreshThirdLevelData(searchFilterPresenter.mApplication);
                                ((SearchFilterContract$View) SearchFilterPresenter.this.mRootView).setClassificationDatas(list);
                                ((SearchFilterContract$View) SearchFilterPresenter.this.mRootView).showTypeError(false);
                                return;
                            } else if (SearchFilterPresenter.this.type == 2) {
                                searchFilterPresenter = SearchFilterPresenter.this;
                                searchFilterPresenter.refreshSVedioData(searchFilterPresenter.mApplication, SearchFilterPresenter.this.changeSVedioTypeData(list));
                                list.add(0, new SearchTypep());
                                SearchFilterPresenter.this.mSearchTypeps = list;
                                ((SearchFilterContract$View) SearchFilterPresenter.this.mRootView).setClassificationDatas(list);
                                ((SearchFilterContract$View) SearchFilterPresenter.this.mRootView).showTypeError(false);
                                return;
                            } else if (SearchFilterPresenter.this.type == 21 || SearchFilterPresenter.this.type == 22 || SearchFilterPresenter.this.type == 23 || SearchFilterPresenter.this.type == 24 || SearchFilterPresenter.this.type == 25) {
                                SearchFilterPresenter.this.searchYearType(list);
                                return;
                            } else {
                                return;
                            }
                        }
                    }
                    searchFilterPresenter = SearchFilterPresenter.this;
                    searchFilterPresenter.refreshAVData(searchFilterPresenter.mApplication);
                    ((SearchFilterContract$View) SearchFilterPresenter.this.mRootView).setClassificationDatas(list);
                    ((SearchFilterContract$View) SearchFilterPresenter.this.mRootView).showTypeError(false);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((SearchFilterContract$View) SearchFilterPresenter.this.mRootView).showTypeError(true);
            }
        });
    }

    public void searchYearType(final List<SearchTypep> list) {
        ((SearchFilterContract$Model) this.mModel).searchYearType().compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<List<Yearp>>() {
            public void onSuccessHandler(List<Yearp> list) throws Exception {
                SearchFilterPresenter searchFilterPresenter = SearchFilterPresenter.this;
                searchFilterPresenter.refreshPMData(searchFilterPresenter.mApplication, SearchFilterPresenter.this.type, SearchFilterPresenter.this.changeYearData(list));
                list.add(0, new Yearp());
                SearchFilterPresenter.this.mYearpList = list;
                ((SearchFilterContract$View) SearchFilterPresenter.this.mRootView).setClassificationDatas(list);
                ((SearchFilterContract$View) SearchFilterPresenter.this.mRootView).showTypeError(false);
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((SearchFilterContract$View) SearchFilterPresenter.this.mRootView).showTypeError(true);
            }
        });
    }

    public void searchOnClick(int i, int i2, String str) {
        int i3 = this.type;
        if (i3 != 1) {
            if (i3 != 4) {
                if (i3 == 3) {
                    setThirdLevelInfo(i, i2, str);
                    return;
                } else if (i3 == 2) {
                    setSearchSVedioInfo(i, i2, str);
                    return;
                } else if (i3 == 21 || i3 == 22 || i3 == 23 || i3 == 24 || i3 == 25) {
                    setSearchPMInfo(i, i2, str);
                    return;
                } else {
                    return;
                }
            }
        }
        setSearchAvInfo(i, i2, str);
    }

    public void setSearchPMInfo(int i, int i2, String str) {
        if (i == 0) {
            this.mSearchInfoq.setArea(((Integer) ((List) this.mMap.get(Integer.valueOf(this.type))).get(i2)).intValue());
        } else if (i == 1) {
            this.mSearchInfoq.setYearId(((Yearp) this.mYearpList.get(i2)).getId());
        } else if (i == 2) {
            this.mSearchInfoq.setQueryType(i2 + 2);
        }
        ((SearchFilterContract$View) this.mRootView).setFilterInfo(i, str);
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
        ((SearchFilterContract$View) this.mRootView).setFilterInfo(i, str);
        refreshData(true, true);
    }

    public void setThirdLevelInfo(int i, int i2, String str) {
        if (i == 0) {
            this.mSearchInfoq.setArea(i2);
        } else if (i == 1) {
            this.mSearchInfoq.setQueryType(i2 == 0 ? 2 : 1);
        }
        ((SearchFilterContract$View) this.mRootView).setFilterInfo(i, str);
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
            this.mSearchInfoq.setTypeIdList(Arrays.asList(new Integer[]{Integer.valueOf(((SearchTypep) this.mSearchTypeps.get(i2)).getId())}));
        } else {
            this.mSearchInfoq.setTypeIdList(new ArrayList());
        }
        ((SearchFilterContract$View) this.mRootView).setFilterInfo(i, str);
        refreshData(true, true);
    }

    public List<String> changeSVedioTypeData(List<SearchTypep> list) {
        List<String> arrayList = new ArrayList();
        arrayList.add("所有分类");
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(StringUtils.emptyString(((SearchTypep) list.get(i)).getName()));
        }
        return arrayList;
    }

    public List<String> changeYearData(List<Yearp> list) {
        List<String> arrayList = new ArrayList();
        arrayList.add("全部年份");
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(StringUtils.emptyString(((Yearp) list.get(i)).getName()));
        }
        return arrayList;
    }

    public void setClassificationValue(List<SearchTypep> list) {
        this.mSearchInfoq.setTypeIdList(FilterUtils.getTypeIds(list));
    }

    public Map<Integer, List<Integer>> initArea(Context context) {
        Map<Integer, List<Integer>> arrayMap = new ArrayMap();
        List changeInteger = changeInteger(context.getResources().getIntArray(R.array.filter_area_movie_type));
        List changeInteger2 = changeInteger(context.getResources().getIntArray(R.array.filter_area_tv_type));
        List changeInteger3 = changeInteger(context.getResources().getIntArray(R.array.filter_area_anime_type));
        context = changeInteger(context.getResources().getIntArray(R.array.filter_area_variety_type));
        arrayMap.put(Integer.valueOf(21), changeInteger);
        arrayMap.put(Integer.valueOf(22), changeInteger2);
        arrayMap.put(Integer.valueOf(23), changeInteger3);
        arrayMap.put(Integer.valueOf(24), context);
        return arrayMap;
    }

    public List<Integer> changeInteger(int[] iArr) {
        List<Integer> arrayList = new ArrayList();
        for (int valueOf : iArr) {
            arrayList.add(Integer.valueOf(valueOf));
        }
        return arrayList;
    }
}
