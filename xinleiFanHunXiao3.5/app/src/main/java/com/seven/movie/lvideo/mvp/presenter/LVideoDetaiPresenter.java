package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.google.gson.reflect.TypeToken;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.search.bean.SearchResultq;
import com.seven.movie.lvideo.mvp.contract.LVideoDetaiContract;
import com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick;
import com.seven.movie.lvideo.mvp.model.data.MultiTypeData;
import com.seven.movie.lvideo.mvp.model.data.SVideoAdDataManager;
import com.seven.movie.lvideo.mvp.p093ui.adapter.AttentionLVideoAdapter;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes14.dex */
public class LVideoDetaiPresenter extends BaseLVideoPresenter<LVideoDetaiContract.Model, LVideoDetaiContract.View, List<LVideoPage>> implements LVideoItemOnClick {
    AttentionLVideoAdapter attentionLVideoAdapter;
    List<LVideoPage> content;
    Parcelable dataEx;
    boolean isSearchContentNodata;
    private Runnable mRunnable;
    String searchContent;
    String type;
    int upId;
    int pageSize = 10;
    private Handler mHandler = new Handler();
    private SVideoAdDataManager sVideoAdDataManager = new SVideoAdDataManager();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        return true;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected boolean whileLoadMore() {
        return true;
    }

    @Inject
    public LVideoDetaiPresenter(LVideoDetaiContract.Model model, LVideoDetaiContract.View view) {
        super(model, view);
        this.mPageEngine.newBuilder().setPageSize(this.pageSize).builder();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        this.attentionLVideoAdapter = new AttentionLVideoAdapter(this);
        return this.attentionLVideoAdapter;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        if (this.dataEx != null) {
            this.mPageEngine.getmPage().setData(this.dataEx);
        } else if (!TextUtils.isEmpty(this.searchContent) && !this.isSearchContentNodata) {
            SearchResultq searchResultq = new SearchResultq();
            searchResultq.setContent(this.searchContent);
            this.mPageEngine.getmPage().setData(searchResultq);
        } else if (this.isSearchContentNodata) {
            return null;
        } else {
            this.mPageEngine.getmPage().setData(Integer.valueOf(this.upId));
        }
        return ((LVideoDetaiContract.Model) this.mModel).queryNextPage(this.type, this.mPageEngine.getmPage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public List convertPageHiddenData(List list) {
        if (this.isSearchContentNodata) {
            int i = this.requestDataType;
            if (i == 1 || i == 2) {
                return getData(this.content);
            }
            return new ArrayList();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((LVideoPage) list.get(size)).getShowState() == 0) {
                list.remove(size);
            }
        }
        return getData(list);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public List<MultiTypeData> getData(List<LVideoPage> list) {
        char c;
        String str = this.type;
        switch (str.hashCode()) {
            case -2130964768:
                if (str.equals("queryShortRank")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -1787143593:
                if (str.equals("worksVideoList")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1767320739:
                if (str.equals("likesVideoList")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -223820862:
                if (str.equals("upInfoVerify")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 341969063:
                if (str.equals("shortVideoBuy")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1977009848:
                if (str.equals("uploadVideoList")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0 || c == 1 || c == 2 || c == 3 || c == 4 || c == 5) {
            return this.sVideoAdDataManager.getNoAdsVideoData(list);
        }
        if (this.requestDataType == 1) {
            return this.sVideoAdDataManager.getFirstVideoData(list);
        }
        return this.sVideoAdDataManager.getVideoData(list);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean isAdsList() {
        char c;
        String str = this.type;
        switch (str.hashCode()) {
            case -2130964768:
                if (str.equals("queryShortRank")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -1787143593:
                if (str.equals("worksVideoList")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1767320739:
                if (str.equals("likesVideoList")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -223820862:
                if (str.equals("upInfoVerify")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 341969063:
                if (str.equals("shortVideoBuy")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1977009848:
                if (str.equals("uploadVideoList")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        return (c == 0 || c == 1 || c == 2 || c == 3 || c == 4 || c == 5) ? false : true;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        if (bundle != null) {
            int i = bundle.getInt(ApiConstant.VIDEO_ID, 0);
            int i2 = bundle.getInt("position", 0);
            this.upId = bundle.getInt(ApiConstant.DATA, 0);
            this.type = bundle.getString("type");
            this.playType = getPlayType();
            this.attentionLVideoAdapter.setHideOperate("uploadVideoList".equals(this.type));
            this.dataEx = bundle.getParcelable(ApiConstant.DATA_EX);
            this.isSearchContentNodata = bundle.getBoolean(ApiConstant.SEARCH_RESULT_DATA);
            this.searchContent = bundle.getString(ApiConstant.SEARCH_CONTENT_DATA);
            this.attentionLVideoAdapter.setSearchKey(this.searchContent);
            this.content = (List) GsonUtils.fromJson(StringUtils.emptyString(SessionManager.getDefault().getCommonCache(ApiConstant.TAG_LIST)), new TypeToken<List<LVideoPage>>() { // from class: com.seven.movie.lvideo.mvp.presenter.LVideoDetaiPresenter.1
            }.getType());
            int i3 = bundle.getInt(ApiConstant.CODE_NUM, 0);
            if (i3 > 0) {
                this.pageSize = i3;
                this.mPageEngine.getmPage().setPageSize(this.pageSize);
            }
            this.mPageEngine.getmPage().setCurrentPage((int) Math.ceil(this.content.size() / this.pageSize));
            setRequestDataType(1);
            handlerResponse(1, this.content);
            ((LVideoDetaiContract.View) this.mRootView).selectPos(getSelectPosition(i, i2));
        }
    }

    public int getSelectPosition(int i, int i2) {
        List<MultiTypeData> data;
        if (isAdsList()) {
            return i2;
        }
        AttentionLVideoAdapter attentionLVideoAdapter = this.attentionLVideoAdapter;
        if (attentionLVideoAdapter == null || (data = attentionLVideoAdapter.getData()) == null) {
            return 0;
        }
        for (int i3 = 0; i3 < data.size(); i3++) {
            if ((data.get(i3).getData() instanceof LVideoPage) && i == ((LVideoPage) data.get(i3).getData()).getId()) {
                return i3;
            }
        }
        return 0;
    }

    @Override // com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter, com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick
    public void onUserInfo(LVideoPage lVideoPage) {
        LVideoPage lVideoPage2 = this.curLVideoPage;
        if (lVideoPage2 != null && lVideoPage2.getUpUser() != null) {
            if (this.curLVideoPage.getUpUser().getUpUid() != this.upId || !this.type.equals("worksVideoList")) {
                super.onUserInfo(lVideoPage);
            } else {
                ((LVideoDetaiContract.View) this.mRootView).onBack();
            }
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void onRefresh() {
        super.onRefresh();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter, com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        initRunable();
        this.mHandler.postDelayed(this.mRunnable, 1000L);
        if (getRequestDataType() == 2) {
            ((LVideoDetaiContract.View) this.mRootView).selectPos(0);
        }
        if (this.isSearchContentNodata) {
            this.mStatusViewUse.showNoNextPage(4);
        }
    }

    public void initRunable() {
        if (this.mRunnable == null) {
            this.mRunnable = new Runnable() { // from class: com.seven.movie.lvideo.mvp.presenter.-$$Lambda$LVideoDetaiPresenter$Fb-gnd_7N_jCCy1fH75Zpxgagew
                @Override // java.lang.Runnable
                public final void run() {
                    LVideoDetaiPresenter.this.lambda$initRunable$0$LVideoDetaiPresenter();
                }
            };
        }
    }

    public /* synthetic */ void lambda$initRunable$0$LVideoDetaiPresenter() {
        ((LVideoDetaiContract.View) this.mRootView).showCurrentPosition();
    }

    @Override // com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter, com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        Runnable runnable;
        super.onDestroy();
        Handler handler = this.mHandler;
        if (handler != null && (runnable = this.mRunnable) != null) {
            handler.removeCallbacks(runnable);
        }
    }

    public int getPlayType() {
        if (this.type.equals("worksVideoList")) {
            return 2;
        }
        if (this.type.equals("likesVideoList")) {
            return 0;
        }
        if (this.type.equals("tagVideoList")) {
            return 5;
        }
        if (this.type.equals("queryShortRank")) {
            return 3;
        }
        return (!this.type.equals("queryUserUploadArea") && !this.type.equals("uploadVideoList") && !this.type.equals("shortVideoBuy") && this.type.equals("searchShortVodOptScoll")) ? 4 : 0;
    }
}
