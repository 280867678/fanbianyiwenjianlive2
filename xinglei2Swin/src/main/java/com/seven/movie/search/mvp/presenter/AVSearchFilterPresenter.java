package com.seven.movie.search.mvp.presenter;

import android.content.Context;
import android.os.Bundle;
import android.util.ArrayMap;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.common.use.util.StringUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commondata.entity.req.SearchInfoq;
import com.seven.movie.commonres.utils.FilterUtils;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import com.seven.movie.commonservice.content.bean.Yearp;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.commonservice.lvideo.service.VideoDataService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.search.R;
import com.seven.movie.search.mvp.contract.AVSearchFilterContract.Model;
import com.seven.movie.search.mvp.contract.AVSearchFilterContract.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

@FragmentScope
public class AVSearchFilterPresenter extends HLWBasePresenter<Model, View> {
    private static final int FIRST_PAGE = 1;
    private static final int OFFSET_SIZE = 2;
    public static final String SEARCH_TYPE = "type";
    private int currentPage = 1;
    private Map<Integer, List<Integer>> mMap;
    SearchInfoq mSearchInfoq;
    private List<SearchTypep> mSearchTypeps;
    VideoDataService mVideoDataService = ((VideoDataService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_DATA_SERVICE));
    private List<Yearp> mYearpList;
    private int type;

    @Inject
    public AVSearchFilterPresenter(Model model, View view) {
        super(model, view);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        this.type = bundle.getInt("type", 1);
        getTypes();
        bundle = this.type;
        String str = "筛选";
        if (bundle == 1) {
            ((View) this.mRootView).addAvHeadHeader();
            str = "AV";
        } else if (bundle == 3) {
            ((View) this.mRootView).addAvHeadHeader();
            str = "三级";
        } else if (bundle == 4) {
            ((View) this.mRootView).addAvHeadHeader();
            str = "动画";
        } else if (bundle == 2) {
            ((View) this.mRootView).addSVideoHeader();
            str = "短片";
        } else if (bundle == 21) {
            ((View) this.mRootView).addAvHeadHeader();
            this.mMap = initArea(this.mApplication);
        } else if (bundle == 22) {
            ((View) this.mRootView).addAvHeadHeader();
            this.mMap = initArea(this.mApplication);
        } else if (bundle == 23) {
            ((View) this.mRootView).addAvHeadHeader();
            this.mMap = initArea(this.mApplication);
        } else if (bundle == 24) {
            ((View) this.mRootView).addAvHeadHeader();
            this.mMap = initArea(this.mApplication);
        } else {
            str = "";
        }
        ((View) this.mRootView).setTitle(str);
        this.mSearchInfoq = new SearchInfoq();
        this.mSearchInfoq.setType(this.type);
        refreshData(true, true);
    }

    public void refreshData(boolean z, boolean z2) {
        if (z) {
            this.currentPage = 1;
            Adapter adapter = ((View) this.mRootView).getRecyclerView().getAdapter();
            if (!(adapter == null || adapter.getData() == null || adapter.getData().size() <= 0)) {
                adapter.getData().clear();
                adapter.notifyDataSetChanged();
            }
        }
        BaseReq basePageReq = new BasePageReq();
        basePageReq.setPageSize(12);
        basePageReq.setCurrentPage(this.currentPage);
        basePageReq.setData(this.mSearchInfoq);
        ((Model) this.mModel).getSearchInfo(basePageReq).compose(composeHasLoading(this.mApplication, this.mRootView, z2)).subscribe(new AVSearchFilterPresenter$1(this, this.mApplication, z));
    }

    public void refreshAVData(Context context) {
        List asList = Arrays.asList(context.getResources().getStringArray(R.array.filter_area));
        List asList2 = Arrays.asList(context.getResources().getStringArray(R.array.filter_mosaic));
        List asList3 = Arrays.asList(context.getResources().getStringArray(R.array.filter_chinese));
        List asList4 = Arrays.asList(context.getResources().getStringArray(R.array.filter_publish_filter));
        context = Arrays.asList(context.getResources().getStringArray(R.array.filter_time_long));
        List arrayList = new ArrayList();
        arrayList.add(asList);
        arrayList.add(asList2);
        arrayList.add(asList3);
        arrayList.add(asList4);
        arrayList.add(context);
        ((View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void refreshThirdLevelData(Context context) {
        List asList = Arrays.asList(context.getResources().getStringArray(R.array.filter_area));
        List asList2 = Arrays.asList(context.getResources().getStringArray(R.array.filter_publish_filter));
        context = Arrays.asList(context.getResources().getStringArray(R.array.filter_time_long));
        List arrayList = new ArrayList();
        arrayList.add(asList);
        arrayList.add(asList2);
        arrayList.add(context);
        ((View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void refreshSVedioData(Context context, List<String> list) {
        list = Arrays.asList(context.getResources().getStringArray(R.array.filter_area));
        List asList = Arrays.asList(context.getResources().getStringArray(R.array.filter_publish_filter));
        context = Arrays.asList(context.getResources().getStringArray(R.array.filter_time_short));
        List arrayList = new ArrayList();
        arrayList.add(list);
        arrayList.add(asList);
        arrayList.add(context);
        ((View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void refreshPMData(Context context, int i, List<String> list, List<String> list2) {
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
        i.add(list2);
        i.add(list);
        i.add(context);
        ((View) this.mRootView).refreshTabDataSuccess(i);
    }

    public void getTypes() {
        ((Model) this.mModel).getSearchTypes(this.type).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new AVSearchFilterPresenter$2(this));
    }

    public void searchYearType(List<SearchTypep> list) {
        ((Model) this.mModel).searchYearType().compose(compose(this.mApplication, this.mRootView)).subscribe(new AVSearchFilterPresenter$3(this, list));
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
        } else if (i != 1) {
            if (i == 2) {
                this.mSearchInfoq.setYearId(((Yearp) this.mYearpList.get(i2)).getId());
            } else if (i == 3) {
                if (i2 == 1) {
                    this.mSearchInfoq.setQueryType(i2);
                } else {
                    this.mSearchInfoq.setQueryType(i2 + 2);
                }
            }
        } else if (i2 > 0) {
            this.mSearchInfoq.setTypeIdList(Arrays.asList(new Integer[]{Integer.valueOf(((SearchTypep) this.mSearchTypeps.get(i2 - 1)).getId())}));
        } else {
            this.mSearchInfoq.setTypeIdList(new ArrayList());
        }
        ((View) this.mRootView).setFilterInfo(i, str);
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
            } else if (i == 4) {
                this.mSearchInfoq.setDurationRange(i2);
            }
        } else {
            this.mSearchInfoq.setIsMosaic(i2);
        }
        ((View) this.mRootView).setFilterInfo(i, str);
        i = new StringBuilder();
        i.append("setSearchAvInfo AV 或者 动漫 itemPosition === ");
        i.append(i2);
        Log.e("xxx", i.toString());
        refreshData(true, true);
    }

    public void setThirdLevelInfo(int i, int i2, String str) {
        if (i != 0) {
            int i3 = 2;
            if (i == 1) {
                SearchInfoq searchInfoq = this.mSearchInfoq;
                if (i2 != 0) {
                    i3 = 1;
                }
                searchInfoq.setQueryType(i3);
            } else if (i == 2) {
                this.mSearchInfoq.setDurationRange(i2);
            }
        } else {
            this.mSearchInfoq.setArea(i2);
        }
        ((View) this.mRootView).setFilterInfo(i, str);
        refreshData(true, true);
    }

    public void setSearchSVedioInfo(int i, int i2, String str) {
        int i3 = 2;
        if (this.mSearchInfoq == null) {
            this.mSearchInfoq = new SearchInfoq();
            this.mSearchInfoq.setType(2);
        }
        if (i == 0) {
            this.mSearchInfoq.setArea(i2);
        } else if (i == 1) {
            SearchInfoq searchInfoq = this.mSearchInfoq;
            if (i2 != 0) {
                i3 = 1;
            }
            searchInfoq.setQueryType(i3);
        } else if (i == 2) {
            this.mSearchInfoq.setDurationRange(i2);
        }
        ((View) this.mRootView).setFilterInfo(i, str);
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

    public List<VideoDataBean> getPvideoPage(List<PVideoPage> list) {
        return this.mVideoDataService.getPvideoPage(list);
    }
}
