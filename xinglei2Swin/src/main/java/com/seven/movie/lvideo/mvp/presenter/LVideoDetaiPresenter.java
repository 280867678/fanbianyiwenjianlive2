package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.google.gson.reflect.TypeToken;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.search.bean.SearchResultq;
import com.seven.movie.lvideo.mvp.contract.LVideoDetaiContract$Model;
import com.seven.movie.lvideo.mvp.contract.LVideoDetaiContract$View;
import com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick;
import com.seven.movie.lvideo.mvp.model.data.MultiTypeData;
import com.seven.movie.lvideo.mvp.model.data.SVideoAdDataManager;
import com.seven.movie.lvideo.mvp.ui.adapter.AttentionLVideoAdapter;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
public class LVideoDetaiPresenter extends BaseLVideoPresenter<LVideoDetaiContract$Model, LVideoDetaiContract$View, List<LVideoPage>> implements LVideoItemOnClick {
    AttentionLVideoAdapter attentionLVideoAdapter;
    List<LVideoPage> content;
    Parcelable dataEx;
    boolean isSearchContentNodata;
    private Handler mHandler = new Handler();
    private Runnable mRunnable;
    int pageSize = 10;
    private SVideoAdDataManager sVideoAdDataManager;
    String searchContent;
    String type;
    int upId;

    protected boolean loadPageBefore() {
        return true;
    }

    protected boolean whileLoadMore() {
        return true;
    }

    @Inject
    public LVideoDetaiPresenter(LVideoDetaiContract$Model lVideoDetaiContract$Model, LVideoDetaiContract$View lVideoDetaiContract$View) {
        super(lVideoDetaiContract$Model, lVideoDetaiContract$View);
        this.mPageEngine.newBuilder().setPageSize(this.pageSize).builder();
        this.sVideoAdDataManager = new SVideoAdDataManager();
    }

    protected BaseQuickAdapter providerAdapter() {
        this.attentionLVideoAdapter = new AttentionLVideoAdapter(this);
        return this.attentionLVideoAdapter;
    }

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
        return ((LVideoDetaiContract$Model) this.mModel).queryNextPage(this.type, this.mPageEngine.getmPage());
    }

    protected List convertPageHiddenData(List list) {
        if (this.isSearchContentNodata) {
            list = this.requestDataType;
            if (list != 1) {
                if (list != 2) {
                    return new ArrayList();
                }
            }
            return getData(this.content);
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((LVideoPage) list.get(size)).getShowState() == 0) {
                list.remove(size);
            }
        }
        return getData(list);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<com.seven.movie.lvideo.mvp.model.data.MultiTypeData> getData(java.util.List<com.seven.movie.commonservice.content.bean.LVideoPage> r8) {
        /*
        r7 = this;
        r0 = r7.type;
        r1 = r0.hashCode();
        r2 = 5;
        r3 = 4;
        r4 = 3;
        r5 = 2;
        r6 = 1;
        switch(r1) {
            case -2130964768: goto L_0x0041;
            case -1787143593: goto L_0x0037;
            case -1767320739: goto L_0x002d;
            case -223820862: goto L_0x0023;
            case 341969063: goto L_0x0019;
            case 1977009848: goto L_0x000f;
            default: goto L_0x000e;
        };
    L_0x000e:
        goto L_0x004b;
    L_0x000f:
        r1 = "uploadVideoList";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x004b;
    L_0x0017:
        r0 = 3;
        goto L_0x004c;
    L_0x0019:
        r1 = "shortVideoBuy";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x004b;
    L_0x0021:
        r0 = 1;
        goto L_0x004c;
    L_0x0023:
        r1 = "upInfoVerify";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x004b;
    L_0x002b:
        r0 = 4;
        goto L_0x004c;
    L_0x002d:
        r1 = "likesVideoList";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x004b;
    L_0x0035:
        r0 = 0;
        goto L_0x004c;
    L_0x0037:
        r1 = "worksVideoList";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x004b;
    L_0x003f:
        r0 = 2;
        goto L_0x004c;
    L_0x0041:
        r1 = "queryShortRank";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x004b;
    L_0x0049:
        r0 = 5;
        goto L_0x004c;
    L_0x004b:
        r0 = -1;
    L_0x004c:
        if (r0 == 0) goto L_0x006a;
    L_0x004e:
        if (r0 == r6) goto L_0x006a;
    L_0x0050:
        if (r0 == r5) goto L_0x006a;
    L_0x0052:
        if (r0 == r4) goto L_0x006a;
    L_0x0054:
        if (r0 == r3) goto L_0x006a;
    L_0x0056:
        if (r0 == r2) goto L_0x006a;
    L_0x0058:
        r0 = r7.requestDataType;
        if (r0 != r6) goto L_0x0063;
    L_0x005c:
        r0 = r7.sVideoAdDataManager;
        r8 = r0.getFirstVideoData(r8);
        return r8;
    L_0x0063:
        r0 = r7.sVideoAdDataManager;
        r8 = r0.getVideoData(r8);
        return r8;
    L_0x006a:
        r0 = r7.sVideoAdDataManager;
        r8 = r0.getNoAdsVideoData(r8);
        return r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.lvideo.mvp.presenter.LVideoDetaiPresenter.getData(java.util.List):java.util.List<com.seven.movie.lvideo.mvp.model.data.MultiTypeData>");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isAdsList() {
        /*
        r8 = this;
        r0 = r8.type;
        r1 = r0.hashCode();
        r2 = 0;
        r3 = 5;
        r4 = 4;
        r5 = 3;
        r6 = 2;
        r7 = 1;
        switch(r1) {
            case -2130964768: goto L_0x0042;
            case -1787143593: goto L_0x0038;
            case -1767320739: goto L_0x002e;
            case -223820862: goto L_0x0024;
            case 341969063: goto L_0x001a;
            case 1977009848: goto L_0x0010;
            default: goto L_0x000f;
        };
    L_0x000f:
        goto L_0x004c;
    L_0x0010:
        r1 = "uploadVideoList";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x004c;
    L_0x0018:
        r0 = 3;
        goto L_0x004d;
    L_0x001a:
        r1 = "shortVideoBuy";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x004c;
    L_0x0022:
        r0 = 1;
        goto L_0x004d;
    L_0x0024:
        r1 = "upInfoVerify";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x004c;
    L_0x002c:
        r0 = 4;
        goto L_0x004d;
    L_0x002e:
        r1 = "likesVideoList";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x004c;
    L_0x0036:
        r0 = 0;
        goto L_0x004d;
    L_0x0038:
        r1 = "worksVideoList";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x004c;
    L_0x0040:
        r0 = 2;
        goto L_0x004d;
    L_0x0042:
        r1 = "queryShortRank";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x004c;
    L_0x004a:
        r0 = 5;
        goto L_0x004d;
    L_0x004c:
        r0 = -1;
    L_0x004d:
        if (r0 == 0) goto L_0x005a;
    L_0x004f:
        if (r0 == r7) goto L_0x005a;
    L_0x0051:
        if (r0 == r6) goto L_0x005a;
    L_0x0053:
        if (r0 == r5) goto L_0x005a;
    L_0x0055:
        if (r0 == r4) goto L_0x005a;
    L_0x0057:
        if (r0 == r3) goto L_0x005a;
    L_0x0059:
        return r7;
    L_0x005a:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.lvideo.mvp.presenter.LVideoDetaiPresenter.isAdsList():boolean");
    }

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
            this.content = (List) GsonUtils.fromJson(StringUtils.emptyString(SessionManager.getDefault().getCommonCache(ApiConstant.TAG_LIST)), new TypeToken<List<LVideoPage>>() {
            }.getType());
            bundle = bundle.getInt(ApiConstant.CODE_NUM, 0);
            if (bundle > null) {
                this.pageSize = bundle;
                this.mPageEngine.getmPage().setPageSize(this.pageSize);
            }
            this.mPageEngine.getmPage().setCurrentPage((int) Math.ceil((double) (((float) this.content.size()) / ((float) this.pageSize))));
            setRequestDataType(1);
            handlerResponse(1, this.content);
            ((LVideoDetaiContract$View) this.mRootView).selectPos(getSelectPosition(i, i2));
        }
    }

    public int getSelectPosition(int i, int i2) {
        if (isAdsList()) {
            return i2;
        }
        i2 = this.attentionLVideoAdapter;
        if (i2 != 0) {
            i2 = i2.getData();
            if (i2 == 0) {
                return 0;
            }
            int i3 = 0;
            while (i3 < i2.size()) {
                if ((((MultiTypeData) i2.get(i3)).getData() instanceof LVideoPage) && i == ((LVideoPage) ((MultiTypeData) i2.get(i3)).getData()).getId()) {
                    return i3;
                }
                i3++;
            }
        }
        return 0;
    }

    public void onUserInfo(LVideoPage lVideoPage) {
        LVideoPage lVideoPage2 = this.curLVideoPage;
        if (lVideoPage2 != null) {
            if (lVideoPage2.getUpUser() != null) {
                if (this.curLVideoPage.getUpUser().getUpUid() == this.upId && this.type.equals("worksVideoList")) {
                    ((LVideoDetaiContract$View) this.mRootView).onBack();
                    return;
                }
                super.onUserInfo(lVideoPage);
            }
        }
    }

    public void onRefresh() {
        super.onRefresh();
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        initRunable();
        this.mHandler.postDelayed(this.mRunnable, 1000);
        if (getRequestDataType() == 2) {
            ((LVideoDetaiContract$View) this.mRootView).selectPos(0);
        }
        if (this.isSearchContentNodata) {
            this.mStatusViewUse.showNoNextPage(4);
        }
    }

    public void initRunable() {
        if (this.mRunnable == null) {
            this.mRunnable = new -$$Lambda$LVideoDetaiPresenter$Fb-gnd_7N_jCCy1fH75Zpxgagew(this);
        }
    }

    public /* synthetic */ void lambda$initRunable$0$LVideoDetaiPresenter() {
        ((LVideoDetaiContract$View) this.mRootView).showCurrentPosition();
    }

    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.mHandler;
        if (handler != null) {
            Runnable runnable = this.mRunnable;
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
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
        if (this.type.equals("queryUserUploadArea") || this.type.equals("uploadVideoList") || this.type.equals("shortVideoBuy") || !this.type.equals("searchShortVodOptScoll")) {
            return 0;
        }
        return 4;
    }
}
