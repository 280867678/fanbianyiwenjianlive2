package com.seven.movie.actress.mvp.presenter;

import android.content.Context;
import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.R;
import com.seven.movie.actress.mvp.contract.ActressInfoNewContract$View;
import com.seven.movie.actress.mvp.ui.adapter.MovieAvatarNewAdapter;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonres.utils.FilterUtils;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonsdk.core.RouterHub.ContentComponent;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.content.bean.McnInfop;
import com.seven.movie.commonservice.content.bean.McnInfoq;
import com.seven.movie.commonservice.content.service.ContentModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.player.mvp.model.VideoModel;
import com.seven.movie.player.mvp.model.entity.req.AvQueryBean;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

@FragmentScope
public class ActressInfoNewPresenter extends HLWBasePagePresenter<VideoModel, ActressInfoNewContract$View, List> {
    private static final int TYPE_SELECTION_AGE = 1;
    private static final int TYPE_SELECTION_CLASSIFY = 0;
    private static final int TYPE_SELECTION_CUP = 2;
    private int distance;
    public MovieAvatarNewAdapter mAvAvatarNewAdapter;
    private ContentModelService mContentModelService = ((ContentModelService) ARouterUtils.convertServiceForUri(ContentComponent.CONTENT_SERVICE));
    private AvQueryBean mQuery;
    private Map<Integer, String> map;
    private McnInfoq mcnInfoq;
    private int moduleId;
    private int type;
    boolean visible = null;

    protected boolean loadPageBefore() {
        return true;
    }

    @Inject
    public ActressInfoNewPresenter(VideoModel videoModel, ActressInfoNewContract$View actressInfoNewContract$View) {
        super(videoModel, actressInfoNewContract$View);
        this.mPageEngine.newBuilder().setPageSize(38).builder();
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        this.type = bundle.getInt("type");
        String string = bundle.getString("title");
        this.moduleId = bundle.getInt(ApiConstant.MODULE_ID);
        ((ActressInfoNewContract$View) this.mRootView).setTitle(string);
        initData();
    }

    protected BaseQuickAdapter providerAdapter() {
        this.mAvAvatarNewAdapter = new MovieAvatarNewAdapter();
        ((ActressInfoNewContract$View) this.mRootView).addHeader();
        return this.mAvAvatarNewAdapter;
    }

    protected Observable exePageRequest() {
        this.mAvAvatarNewAdapter.setType(this.type);
        if (this.type == 2) {
            AvQueryBean avQueryBean = this.mQuery;
            if (avQueryBean != null) {
                this.mPageEngine.setParam(avQueryBean);
            }
            this.mPageEngine.setCurrentPage(this.mCurrentPage);
            return ((VideoModel) this.mModel).queryFemaleByParams(this.mPageEngine.getmPage());
        }
        McnInfoq mcnInfoq = this.mcnInfoq;
        if (mcnInfoq != null) {
            this.mPageEngine.setParam(mcnInfoq);
        }
        return this.mContentModelService.queryModulePage(this.mPageEngine.getmPage());
    }

    public void initData() {
        int i = this.type;
        if (i == 2) {
            initAvBean();
        } else if (i == 8 || i == 9) {
            initMcnBean();
        }
        refreshData(((ActressInfoNewContract$View) this.mRootView).getHActivity());
    }

    public void refreshTabData(Context context) {
        List asList = Arrays.asList(context.getResources().getStringArray(R.array.filter_publish));
        context = Arrays.asList(context.getResources().getStringArray(R.array.filter_age));
        List cups = Values.getInstance().getCups();
        List arrayList = new ArrayList();
        arrayList.add(asList);
        arrayList.add(context);
        arrayList.add(cups);
        ((ActressInfoNewContract$View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void refreshUpTabData(Context context) {
        context = Arrays.asList(context.getResources().getStringArray(R.array.filter_up));
        List arrayList = new ArrayList();
        arrayList.add(context);
        ((ActressInfoNewContract$View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void refreshMSNTabData(Context context) {
        context = Arrays.asList(context.getResources().getStringArray(R.array.filter_mcn));
        List arrayList = new ArrayList();
        arrayList.add(context);
        ((ActressInfoNewContract$View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void refreshData(Context context) {
        int i = this.type;
        if (i == 2) {
            refreshTabData(context);
        } else if (i == 8) {
            refreshMSNTabData(context);
        } else if (i == 9) {
            refreshUpTabData(context);
        }
    }

    public void initAvBean() {
        AvQueryBean avQueryBean = new AvQueryBean();
        avQueryBean.setQueryType(Integer.valueOf(1));
        avQueryBean.setAgeRange(Integer.valueOf(0));
        avQueryBean.setCup("");
        setQuery(avQueryBean);
        ((ActressInfoNewContract$View) this.mRootView).getFilterView().setOnTabClickListener(new -$$Lambda$ActressInfoNewPresenter$QimvAYdbNQGkNDxTxesxbDOPBjI());
    }

    public /* synthetic */ void lambda$initAvBean$0$ActressInfoNewPresenter(int i, int i2, String str) {
        onFilterOnClick(i, i2, str);
    }

    public void initMcnBean() {
        McnInfoq mcnInfoq = new McnInfoq();
        mcnInfoq.setModuleId(this.moduleId);
        mcnInfoq.setQueryType(1);
        setMcnInfo(mcnInfoq);
        ((ActressInfoNewContract$View) this.mRootView).getFilterView().setOnTabClickListener(new -$$Lambda$ActressInfoNewPresenter$hQmA4awBhrwbqLXM6H3VDTS0Ids());
    }

    public /* synthetic */ void lambda$initMcnBean$1$ActressInfoNewPresenter(int i, int i2, String str) {
        onFilterOnClickMSC(i, i2, str);
    }

    public void setQuery(AvQueryBean avQueryBean) {
        this.mQuery = avQueryBean;
        loadFirstData();
    }

    public void setQueryType(Integer num) {
        this.mQuery.setQueryType(num);
        loadFirstData();
    }

    public void setAgeRange(Integer num) {
        this.mQuery.setAgeRange(num);
        loadFirstData();
    }

    public void setCup(String str) {
        this.mQuery.setCup(str);
        loadFirstData();
    }

    public AvQueryBean getQuery() {
        return this.mQuery;
    }

    public void setMcnInfo(McnInfoq mcnInfoq) {
        this.mcnInfoq = mcnInfoq;
        loadFirstData();
    }

    public void setMcnQueryType(int i) {
        this.mcnInfoq.setQueryType(i);
        loadFirstData();
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        this.mStatusViewUse.showNoNextPage(5);
    }

    public void loadFirstData() {
        if (this.mAdapter != null) {
            this.mAvAvatarNewAdapter.setNewData(new ArrayList());
        }
        super.loadFirstData();
    }

    protected List convertPageData(List list) {
        if (list != null && list.size() > 0) {
            if (list.get(0) instanceof PActress) {
                return list;
            }
            if (list.get(0) instanceof McnInfop) {
                return handleMcnInfo(list);
            }
        }
        return super.convertPageData(list);
    }

    public List<PActress> handleMcnInfo(List<McnInfop> list) {
        List arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(((McnInfop) list.get(i)).toPActress(this.type));
        }
        return arrayList;
    }

    public void setDistance(int i) {
        this.distance = i;
    }

    public void onScrollChange(int i, int i2) {
        try {
            i = (float) this.mAdapter.getHeaderLayout().getHeight();
            this.distance += i2;
            if (((float) this.distance) > i && this.visible == 0) {
                this.visible = true;
                ((ActressInfoNewContract$View) this.mRootView).showFilterText(true);
                ((ActressInfoNewContract$View) this.mRootView).setStartAlphaAnimation();
            } else if (((float) this.distance) < i && this.visible != 0) {
                this.visible = false;
                ((ActressInfoNewContract$View) this.mRootView).showFilterText(false);
                ((ActressInfoNewContract$View) this.mRootView).setStopAlphaAnimation();
            }
        } catch (int i3) {
            i3.printStackTrace();
        }
    }

    public void onFilterOnClick(int i, int i2, String str) {
        if (i == 0) {
            setQueryType(Integer.valueOf(i2 + 1));
        } else if (i == 1) {
            setAgeRange(Integer.valueOf(i2));
        } else if (i == 2) {
            if (i2 == 0) {
                setCup("");
            } else {
                setCup(str);
            }
        }
        setFilterInfo(i, str);
    }

    public void onFilterOnClickMSC(int i, int i2, String str) {
        setMcnQueryType(i2 + 1);
        setFilterInfo(i, str);
    }

    public void initMap(List<List<String>> list) {
        this.map = new HashMap();
        for (int i = 0; i < list.size(); i++) {
            this.map.put(Integer.valueOf(i), ((List) list.get(i)).get(0));
        }
        ((ActressInfoNewContract$View) this.mRootView).setFilterText(FilterUtils.getFilterValue(this.map));
    }

    public void setFilterText() {
        ((ActressInfoNewContract$View) this.mRootView).setFilterText(FilterUtils.getFilterValue(this.map));
    }

    public void setFilterInfo(int i, String str) {
        this.map.put(Integer.valueOf(i), str);
        setFilterText();
    }
}
