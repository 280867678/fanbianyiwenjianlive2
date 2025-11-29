package com.seven.movie.search.mvp.presenter;

import android.content.Context;
import android.os.Bundle;
import android.util.ArrayMap;
import android.util.Log;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commondata.entity.req.SearchInfoq;
import com.seven.movie.commonres.utils.FilterUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import com.seven.movie.commonservice.content.bean.Yearp;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.commonservice.lvideo.service.VideoDataService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.search.C5441R;
import com.seven.movie.search.mvp.contract.AVSearchFilterContract;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes3.dex */
public class AVSearchFilterPresenter extends HLWBasePresenter<AVSearchFilterContract.Model, AVSearchFilterContract.View> {
    private static final int FIRST_PAGE = 1;
    private static final int OFFSET_SIZE = 2;
    public static final String SEARCH_TYPE = "type";
    private Map<Integer, List<Integer>> mMap;
    SearchInfoq mSearchInfoq;
    private List<SearchTypep> mSearchTypeps;
    private List<Yearp> mYearpList;
    private int type;
    private int currentPage = 1;
    VideoDataService mVideoDataService = (VideoDataService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_DATA_SERVICE);

    static /* synthetic */ int access$108(AVSearchFilterPresenter aVSearchFilterPresenter) {
        int i = aVSearchFilterPresenter.currentPage;
        aVSearchFilterPresenter.currentPage = i + 1;
        return i;
    }

    @Inject
    public AVSearchFilterPresenter(AVSearchFilterContract.Model model, AVSearchFilterContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.type = bundle.getInt("type", 1);
        getTypes();
        int i = this.type;
        String str = "筛选";
        if (i == 1) {
            ((AVSearchFilterContract.View) this.mRootView).addAvHeadHeader();
            str = "AV";
        } else if (i == 3) {
            ((AVSearchFilterContract.View) this.mRootView).addAvHeadHeader();
            str = "三级";
        } else if (i == 4) {
            ((AVSearchFilterContract.View) this.mRootView).addAvHeadHeader();
            str = "动画";
        } else if (i == 2) {
            ((AVSearchFilterContract.View) this.mRootView).addSVideoHeader();
            str = "短片";
        } else if (i == 21) {
            ((AVSearchFilterContract.View) this.mRootView).addAvHeadHeader();
            this.mMap = initArea(this.mApplication);
        } else if (i == 22) {
            ((AVSearchFilterContract.View) this.mRootView).addAvHeadHeader();
            this.mMap = initArea(this.mApplication);
        } else if (i == 23) {
            ((AVSearchFilterContract.View) this.mRootView).addAvHeadHeader();
            this.mMap = initArea(this.mApplication);
        } else if (i == 24) {
            ((AVSearchFilterContract.View) this.mRootView).addAvHeadHeader();
            this.mMap = initArea(this.mApplication);
        } else {
            str = "";
        }
        ((AVSearchFilterContract.View) this.mRootView).setTitle(str);
        this.mSearchInfoq = new SearchInfoq();
        this.mSearchInfoq.setType(this.type);
        refreshData(true, true);
    }

    public void refreshData(final boolean z, boolean z2) {
        if (z) {
            this.currentPage = 1;
            BaseQuickAdapter adapter = ((AVSearchFilterContract.View) this.mRootView).getRecyclerView().getAdapter();
            if (!(adapter == null || adapter.getData() == null || adapter.getData().size() <= 0)) {
                adapter.getData().clear();
                adapter.notifyDataSetChanged();
            }
        }
        BasePageReq<SearchInfoq> basePageReq = new BasePageReq<>();
        basePageReq.setPageSize(12);
        basePageReq.setCurrentPage(this.currentPage);
        basePageReq.setData(this.mSearchInfoq);
        ((AVSearchFilterContract.Model) this.mModel).getSearchInfo(basePageReq).compose(composeHasLoading(this.mApplication, this.mRootView, z2)).subscribe(new ResultHandleSubscriber<List<PVideoPage>>(this.mApplication) { // from class: com.seven.movie.search.mvp.presenter.AVSearchFilterPresenter.1
            public void onSuccessHandler(List<PVideoPage> list) {
                if (list == null || list.size() <= 0) {
                    if (z) {
                        ((AVSearchFilterContract.View) ((BasePresenter) AVSearchFilterPresenter.this).mRootView).setData(new ArrayList());
                    } else {
                        ((AVSearchFilterContract.View) ((BasePresenter) AVSearchFilterPresenter.this).mRootView).setMoreData(new ArrayList());
                    }
                } else if (z) {
                    ((AVSearchFilterContract.View) ((BasePresenter) AVSearchFilterPresenter.this).mRootView).setData(list);
                    if (list.size() == 12) {
                        AVSearchFilterPresenter.access$108(AVSearchFilterPresenter.this);
                    }
                } else {
                    ((AVSearchFilterContract.View) ((BasePresenter) AVSearchFilterPresenter.this).mRootView).setMoreData(list);
                    AVSearchFilterPresenter.access$108(AVSearchFilterPresenter.this);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                if (z) {
                    ((AVSearchFilterContract.View) ((BasePresenter) AVSearchFilterPresenter.this).mRootView).setData(new ArrayList());
                    ((AVSearchFilterContract.View) ((BasePresenter) AVSearchFilterPresenter.this).mRootView).showErrorView();
                    return;
                }
                ((AVSearchFilterContract.View) ((BasePresenter) AVSearchFilterPresenter.this).mRootView).setMoreData(new ArrayList());
            }
        });
    }

    public void refreshAVData(Context context) {
        List asList = Arrays.asList(context.getResources().getStringArray(C5441R.array.filter_area));
        List asList2 = Arrays.asList(context.getResources().getStringArray(C5441R.array.filter_mosaic));
        List asList3 = Arrays.asList(context.getResources().getStringArray(C5441R.array.filter_chinese));
        List asList4 = Arrays.asList(context.getResources().getStringArray(C5441R.array.filter_publish_filter));
        List asList5 = Arrays.asList(context.getResources().getStringArray(C5441R.array.filter_time_long));
        ArrayList arrayList = new ArrayList();
        arrayList.add(asList);
        arrayList.add(asList2);
        arrayList.add(asList3);
        arrayList.add(asList4);
        arrayList.add(asList5);
        ((AVSearchFilterContract.View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void refreshThirdLevelData(Context context) {
        List asList = Arrays.asList(context.getResources().getStringArray(C5441R.array.filter_area));
        List asList2 = Arrays.asList(context.getResources().getStringArray(C5441R.array.filter_publish_filter));
        List asList3 = Arrays.asList(context.getResources().getStringArray(C5441R.array.filter_time_long));
        ArrayList arrayList = new ArrayList();
        arrayList.add(asList);
        arrayList.add(asList2);
        arrayList.add(asList3);
        ((AVSearchFilterContract.View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void refreshSVedioData(Context context, List<String> list) {
        List asList = Arrays.asList(context.getResources().getStringArray(C5441R.array.filter_area));
        List asList2 = Arrays.asList(context.getResources().getStringArray(C5441R.array.filter_publish_filter));
        List asList3 = Arrays.asList(context.getResources().getStringArray(C5441R.array.filter_time_short));
        ArrayList arrayList = new ArrayList();
        arrayList.add(asList);
        arrayList.add(asList2);
        arrayList.add(asList3);
        ((AVSearchFilterContract.View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void refreshPMData(Context context, int i, List<String> list, List<String> list2) {
        List arrayList = new ArrayList();
        if (i == 21) {
            arrayList = Arrays.asList(context.getResources().getStringArray(C5441R.array.filter_area_movie));
        } else if (i == 22) {
            arrayList = Arrays.asList(context.getResources().getStringArray(C5441R.array.filter_area_tv));
        } else if (i == 23) {
            arrayList = Arrays.asList(context.getResources().getStringArray(C5441R.array.filter_area_anime));
        } else if (i == 24) {
            arrayList = Arrays.asList(context.getResources().getStringArray(C5441R.array.filter_area_variety));
        }
        List asList = Arrays.asList(context.getResources().getStringArray(C5441R.array.filter_more_type));
        ArrayList arrayList2 = new ArrayList();
        if (arrayList.size() > 0) {
            arrayList2.add(arrayList);
        }
        arrayList2.add(list2);
        arrayList2.add(list);
        arrayList2.add(asList);
        ((AVSearchFilterContract.View) this.mRootView).refreshTabDataSuccess(arrayList2);
    }

    public void getTypes() {
        ((AVSearchFilterContract.Model) this.mModel).getSearchTypes(this.type).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<List<SearchTypep>>() { // from class: com.seven.movie.search.mvp.presenter.AVSearchFilterPresenter.2
            public void onSuccessHandler(List<SearchTypep> list) throws Exception {
                if (list == null || list.size() <= 0) {
                    if (AVSearchFilterPresenter.this.type == 1 || AVSearchFilterPresenter.this.type == 4) {
                        AVSearchFilterPresenter aVSearchFilterPresenter = AVSearchFilterPresenter.this;
                        aVSearchFilterPresenter.refreshAVData(((HLWBasePresenter) aVSearchFilterPresenter).mApplication);
                        ((AVSearchFilterContract.View) ((BasePresenter) AVSearchFilterPresenter.this).mRootView).showTypeError(false);
                    } else if (AVSearchFilterPresenter.this.type == 3) {
                        AVSearchFilterPresenter aVSearchFilterPresenter2 = AVSearchFilterPresenter.this;
                        aVSearchFilterPresenter2.refreshThirdLevelData(((HLWBasePresenter) aVSearchFilterPresenter2).mApplication);
                        ((AVSearchFilterContract.View) ((BasePresenter) AVSearchFilterPresenter.this).mRootView).showTypeError(false);
                    } else if (AVSearchFilterPresenter.this.type == 2) {
                        AVSearchFilterPresenter aVSearchFilterPresenter3 = AVSearchFilterPresenter.this;
                        aVSearchFilterPresenter3.refreshSVedioData(((HLWBasePresenter) aVSearchFilterPresenter3).mApplication, AVSearchFilterPresenter.this.changeSVedioTypeData(list));
                        ((AVSearchFilterContract.View) ((BasePresenter) AVSearchFilterPresenter.this).mRootView).showTypeError(false);
                    }
                } else if (AVSearchFilterPresenter.this.type == 1 || AVSearchFilterPresenter.this.type == 4) {
                    AVSearchFilterPresenter aVSearchFilterPresenter4 = AVSearchFilterPresenter.this;
                    aVSearchFilterPresenter4.refreshAVData(((HLWBasePresenter) aVSearchFilterPresenter4).mApplication);
                    ((AVSearchFilterContract.View) ((BasePresenter) AVSearchFilterPresenter.this).mRootView).setClassificationDatas(list);
                    ((AVSearchFilterContract.View) ((BasePresenter) AVSearchFilterPresenter.this).mRootView).showTypeError(false);
                } else if (AVSearchFilterPresenter.this.type == 3) {
                    AVSearchFilterPresenter aVSearchFilterPresenter5 = AVSearchFilterPresenter.this;
                    aVSearchFilterPresenter5.refreshThirdLevelData(((HLWBasePresenter) aVSearchFilterPresenter5).mApplication);
                    ((AVSearchFilterContract.View) ((BasePresenter) AVSearchFilterPresenter.this).mRootView).setClassificationDatas(list);
                    ((AVSearchFilterContract.View) ((BasePresenter) AVSearchFilterPresenter.this).mRootView).showTypeError(false);
                } else if (AVSearchFilterPresenter.this.type == 2) {
                    AVSearchFilterPresenter aVSearchFilterPresenter6 = AVSearchFilterPresenter.this;
                    aVSearchFilterPresenter6.refreshSVedioData(((HLWBasePresenter) aVSearchFilterPresenter6).mApplication, AVSearchFilterPresenter.this.changeSVedioTypeData(list));
                    ((AVSearchFilterContract.View) ((BasePresenter) AVSearchFilterPresenter.this).mRootView).setClassificationDatas(list);
                    ((AVSearchFilterContract.View) ((BasePresenter) AVSearchFilterPresenter.this).mRootView).showTypeError(false);
                } else if (AVSearchFilterPresenter.this.type == 21 || AVSearchFilterPresenter.this.type == 22 || AVSearchFilterPresenter.this.type == 23 || AVSearchFilterPresenter.this.type == 24 || AVSearchFilterPresenter.this.type == 25) {
                    AVSearchFilterPresenter.this.searchYearType(list);
                    AVSearchFilterPresenter.this.mSearchTypeps = list;
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((AVSearchFilterContract.View) ((BasePresenter) AVSearchFilterPresenter.this).mRootView).showTypeError(true);
            }
        });
    }

    public void searchYearType(final List<SearchTypep> list) {
        ((AVSearchFilterContract.Model) this.mModel).searchYearType().compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<List<Yearp>>() { // from class: com.seven.movie.search.mvp.presenter.AVSearchFilterPresenter.3
            public void onSuccessHandler(List<Yearp> list2) throws Exception {
                AVSearchFilterPresenter aVSearchFilterPresenter = AVSearchFilterPresenter.this;
                aVSearchFilterPresenter.refreshPMData(((HLWBasePresenter) aVSearchFilterPresenter).mApplication, AVSearchFilterPresenter.this.type, AVSearchFilterPresenter.this.changeYearData(list2), AVSearchFilterPresenter.this.changeSVedioTypeData(list));
                list2.add(0, new Yearp());
                AVSearchFilterPresenter.this.mYearpList = list2;
                ((AVSearchFilterContract.View) ((BasePresenter) AVSearchFilterPresenter.this).mRootView).showTypeError(false);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((AVSearchFilterContract.View) ((BasePresenter) AVSearchFilterPresenter.this).mRootView).showTypeError(true);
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
        } else if (i != 1) {
            if (i == 2) {
                this.mSearchInfoq.setYearId(this.mYearpList.get(i2).getId());
            } else if (i == 3) {
                if (i2 == 1) {
                    this.mSearchInfoq.setQueryType(i2);
                } else {
                    this.mSearchInfoq.setQueryType(i2 + 2);
                }
            }
        } else if (i2 > 0) {
            this.mSearchInfoq.setTypeIdList(Arrays.asList(Integer.valueOf(this.mSearchTypeps.get(i2 - 1).getId())));
        } else {
            this.mSearchInfoq.setTypeIdList(new ArrayList());
        }
        ((AVSearchFilterContract.View) this.mRootView).setFilterInfo(i, str);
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
        ((AVSearchFilterContract.View) this.mRootView).setFilterInfo(i, str);
        Log.e("xxx", "setSearchAvInfo AV 或者 动漫 itemPosition === " + i2);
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
        ((AVSearchFilterContract.View) this.mRootView).setFilterInfo(i, str);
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
        ((AVSearchFilterContract.View) this.mRootView).setFilterInfo(i, str);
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
        List<Integer> changeInteger = changeInteger(context.getResources().getIntArray(C5441R.array.filter_area_movie_type));
        List<Integer> changeInteger2 = changeInteger(context.getResources().getIntArray(C5441R.array.filter_area_tv_type));
        List<Integer> changeInteger3 = changeInteger(context.getResources().getIntArray(C5441R.array.filter_area_anime_type));
        List<Integer> changeInteger4 = changeInteger(context.getResources().getIntArray(C5441R.array.filter_area_variety_type));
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

    public List<VideoDataBean> getPvideoPage(List<PVideoPage> list) {
        return this.mVideoDataService.getPvideoPage(list);
    }
}
