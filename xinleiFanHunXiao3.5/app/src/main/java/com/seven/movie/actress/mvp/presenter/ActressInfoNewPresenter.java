package com.seven.movie.actress.mvp.presenter;

import android.content.Context;
import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.actress.C3623R;
import com.seven.movie.actress.mvp.contract.ActressInfoNewContract;
import com.seven.movie.actress.mvp.p059ui.adapter.MovieAvatarNewAdapter;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonres.utils.FilterUtils;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonres.widget.filter.FilterLabelAdapter;
import com.seven.movie.commonsdk.core.RouterHub;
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
/* loaded from: classes8.dex */
public class ActressInfoNewPresenter extends HLWBasePagePresenter<VideoModel, ActressInfoNewContract.View, List> {
    private static final int TYPE_SELECTION_AGE = 1;
    private static final int TYPE_SELECTION_CLASSIFY = 0;
    private static final int TYPE_SELECTION_CUP = 2;
    private int distance;
    public MovieAvatarNewAdapter mAvAvatarNewAdapter;
    private AvQueryBean mQuery;
    private Map<Integer, String> map;
    private McnInfoq mcnInfoq;
    private int moduleId;
    private int type;
    boolean visible = false;
    private boolean isAllAv = false;
    private ContentModelService mContentModelService = (ContentModelService) ARouterUtils.convertServiceForUri(RouterHub.ContentComponent.CONTENT_SERVICE);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        return true;
    }

    @Inject
    public ActressInfoNewPresenter(VideoModel videoModel, ActressInfoNewContract.View view) {
        super(videoModel, view);
        this.mPageEngine.newBuilder().setPageSize(38).builder();
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.type = bundle.getInt("type");
        this.isAllAv = bundle.getBoolean(ApiConstant.IS_ALL_AV);
        String string = bundle.getString("title");
        this.moduleId = bundle.getInt(ApiConstant.MODULE_ID);
        ((ActressInfoNewContract.View) this.mRootView).setTitle(string);
        initData();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        this.mAvAvatarNewAdapter = new MovieAvatarNewAdapter();
        ((ActressInfoNewContract.View) this.mRootView).addHeader();
        return this.mAvAvatarNewAdapter;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        this.mAvAvatarNewAdapter.setType(this.type);
        if (!this.isAllAv && this.type == 2) {
            AvQueryBean avQueryBean = this.mQuery;
            if (avQueryBean != null) {
                this.mPageEngine.setParam(avQueryBean);
            }
            return ((VideoModel) this.mModel).queryFemaleByModuleParams(this.mPageEngine.getmPage());
        } else if (this.type == 2) {
            AvQueryBean avQueryBean2 = this.mQuery;
            if (avQueryBean2 != null) {
                this.mPageEngine.setParam(avQueryBean2);
            }
            this.mPageEngine.setCurrentPage(this.mCurrentPage);
            return ((VideoModel) this.mModel).queryFemaleByParams(this.mPageEngine.getmPage());
        } else {
            McnInfoq mcnInfoq = this.mcnInfoq;
            if (mcnInfoq != null) {
                this.mPageEngine.setParam(mcnInfoq);
            }
            return this.mContentModelService.queryModulePage(this.mPageEngine.getmPage());
        }
    }

    public void handlerResponse(int i, List list) {
        super.handlerResponse(i, (int) list);
        if (!this.netHasNextPage && this.isAllAv && this.type == 2) {
            this.mStatusViewUse.showNoNextPage(i);
        }
    }

    public void initData() {
        int i = this.type;
        if (i != 2) {
            if (i == 8 || i == 9) {
                initMcnBean();
            }
        } else if (this.isAllAv) {
            initAvBean();
        } else {
            initAllAvBean();
        }
        refreshData(((ActressInfoNewContract.View) this.mRootView).getHActivity());
    }

    public void refreshTabData(Context context) {
        List asList = Arrays.asList(context.getResources().getStringArray(C3623R.array.filter_publish));
        List asList2 = Arrays.asList(context.getResources().getStringArray(C3623R.array.filter_age));
        List<String> cups = Values.getInstance().getCups();
        ArrayList arrayList = new ArrayList();
        arrayList.add(asList);
        arrayList.add(asList2);
        arrayList.add(cups);
        ((ActressInfoNewContract.View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void refreshIsAllAvTabData(Context context) {
        List asList = Arrays.asList(context.getResources().getStringArray(C3623R.array.filter_publish));
        ArrayList arrayList = new ArrayList();
        arrayList.add(asList);
        ((ActressInfoNewContract.View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void refreshUpTabData(Context context) {
        List asList = Arrays.asList(context.getResources().getStringArray(C3623R.array.filter_up));
        ArrayList arrayList = new ArrayList();
        arrayList.add(asList);
        ((ActressInfoNewContract.View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void refreshMSNTabData(Context context) {
        List asList = Arrays.asList(context.getResources().getStringArray(C3623R.array.filter_mcn));
        ArrayList arrayList = new ArrayList();
        arrayList.add(asList);
        ((ActressInfoNewContract.View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void refreshData(Context context) {
        int i = this.type;
        if (i != 2) {
            if (i == 8) {
                refreshMSNTabData(context);
            } else if (i == 9) {
                refreshUpTabData(context);
            }
        } else if (this.isAllAv) {
            refreshTabData(context);
        } else {
            refreshIsAllAvTabData(context);
        }
    }

    public void initAvBean() {
        AvQueryBean avQueryBean = new AvQueryBean();
        avQueryBean.setQueryType(1);
        avQueryBean.setAgeRange(0);
        avQueryBean.setCup("");
        avQueryBean.setModuleId(null);
        setQuery(avQueryBean);
        ((ActressInfoNewContract.View) this.mRootView).getFilterView().setOnTabClickListener(new FilterLabelAdapter.ClickListener() { // from class: com.seven.movie.actress.mvp.presenter.-$$Lambda$ActressInfoNewPresenter$QimvAYdbNQGkNDxTxesxbDOPBjI
            @Override // com.seven.movie.commonres.widget.filter.FilterLabelAdapter.ClickListener
            public final void onItemCLickListener(int i, int i2, String str) {
                ActressInfoNewPresenter.this.lambda$initAvBean$0$ActressInfoNewPresenter(i, i2, str);
            }
        });
    }

    public void initAllAvBean() {
        AvQueryBean avQueryBean = new AvQueryBean();
        avQueryBean.setQueryType(1);
        avQueryBean.setModuleId(Integer.valueOf(this.moduleId));
        avQueryBean.setCup(null);
        avQueryBean.setAgeRange(null);
        setQuery(avQueryBean);
        ((ActressInfoNewContract.View) this.mRootView).getFilterView().setOnTabClickListener(new FilterLabelAdapter.ClickListener() { // from class: com.seven.movie.actress.mvp.presenter.-$$Lambda$ActressInfoNewPresenter$w7giO0YllIJu0vO-y2J-dURNBuQ
            @Override // com.seven.movie.commonres.widget.filter.FilterLabelAdapter.ClickListener
            public final void onItemCLickListener(int i, int i2, String str) {
                ActressInfoNewPresenter.this.lambda$initAllAvBean$1$ActressInfoNewPresenter(i, i2, str);
            }
        });
    }

    public void initMcnBean() {
        McnInfoq mcnInfoq = new McnInfoq();
        mcnInfoq.setModuleId(this.moduleId);
        mcnInfoq.setQueryType(1);
        setMcnInfo(mcnInfoq);
        ((ActressInfoNewContract.View) this.mRootView).getFilterView().setOnTabClickListener(new FilterLabelAdapter.ClickListener() { // from class: com.seven.movie.actress.mvp.presenter.-$$Lambda$ActressInfoNewPresenter$Eax4Q-OAGyLDCwlMVcVqL09zzVM
            @Override // com.seven.movie.commonres.widget.filter.FilterLabelAdapter.ClickListener
            public final void onItemCLickListener(int i, int i2, String str) {
                ActressInfoNewPresenter.this.lambda$initMcnBean$2$ActressInfoNewPresenter(i, i2, str);
            }
        });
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        this.mStatusViewUse.showNoNextPage(5);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void loadFirstData() {
        if (this.mAdapter != null) {
            this.mAvAvatarNewAdapter.setNewData(new ArrayList());
        }
        super.loadFirstData();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List list) {
        if (list != null && list.size() > 0) {
            if (list.get(0) instanceof PActress) {
                return list;
            }
            if (list.get(0) instanceof McnInfop) {
                return handleMcnInfo(list);
            }
        }
        return super.convertPageData((ActressInfoNewPresenter) list);
    }

    public List<PActress> handleMcnInfo(List<McnInfop> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(list.get(i).toPActress(this.type));
        }
        return arrayList;
    }

    public void setDistance(int i) {
        this.distance = i;
    }

    public void onScrollChange(int i, int i2) {
        try {
            float height = this.mAdapter.getHeaderLayout().getHeight();
            this.distance += i2;
            if (this.distance > height && !this.visible) {
                this.visible = true;
                ((ActressInfoNewContract.View) this.mRootView).showFilterText(true);
                ((ActressInfoNewContract.View) this.mRootView).setStartAlphaAnimation();
            } else if (this.distance < height && this.visible) {
                this.visible = false;
                ((ActressInfoNewContract.View) this.mRootView).showFilterText(false);
                ((ActressInfoNewContract.View) this.mRootView).setStopAlphaAnimation();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: onFilterOnClick */
    public void lambda$initAvBean$0$ActressInfoNewPresenter(int i, int i2, String str) {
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
        if (this.isAllAv) {
            if (i != 1) {
                if (i == 2) {
                    if (i2 == 0) {
                        str = "所有" + str;
                    } else {
                        str = str + "罩杯";
                    }
                }
            } else if (i2 > 1) {
                str = str + "岁";
            }
        }
        setFilterInfo(i, str);
    }

    /* renamed from: onFilterOnClickMSC */
    public void lambda$initMcnBean$2$ActressInfoNewPresenter(int i, int i2, String str) {
        setMcnQueryType(i2 + 1);
        setFilterInfo(i, str);
    }

    public void initMap(List<List<String>> list) {
        this.map = new HashMap();
        for (int i = 0; i < list.size(); i++) {
            if (!this.isAllAv || i != 2) {
                this.map.put(Integer.valueOf(i), list.get(i).get(0));
            } else {
                Map<Integer, String> map = this.map;
                Integer valueOf = Integer.valueOf(i);
                map.put(valueOf, "全部" + list.get(i).get(0));
            }
        }
        ((ActressInfoNewContract.View) this.mRootView).setFilterText(FilterUtils.getFilterValue(this.map));
    }

    public void setFilterText() {
        ((ActressInfoNewContract.View) this.mRootView).setFilterText(FilterUtils.getFilterValue(this.map));
    }

    public void setFilterInfo(int i, String str) {
        this.map.put(Integer.valueOf(i), str);
        setFilterText();
    }

    public int getType() {
        return this.type;
    }
}
