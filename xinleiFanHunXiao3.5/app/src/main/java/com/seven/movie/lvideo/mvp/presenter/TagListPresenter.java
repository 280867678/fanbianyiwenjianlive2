package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.GsonUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.TagListContract;
import com.seven.movie.lvideo.mvp.model.data.SVideoAdDataManager;
import com.seven.movie.lvideo.mvp.model.entity.SortRule;
import com.seven.movie.lvideo.mvp.p093ui.adapter.BaseCardAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes14.dex */
public class TagListPresenter extends HLWBasePagePresenter<TagListContract.Model, TagListContract.View, List<LVideoPage>> {
    private SVideoAdDataManager sVideoAdDataManager;
    String tagName;
    int type;

    @Inject
    public TagListPresenter(TagListContract.Model model, TagListContract.View view) {
        super(model, view);
        this.mPageEngine.newBuilder().setPageSize(10).builder();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new BaseCardAdapter(2, true);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        this.mPageEngine.setParam(new SortRule(this.type, this.tagName));
        return ((TagListContract.Model) this.mModel).tagVideoList(this.mPageEngine.getmPage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public List convertPageHiddenData(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((LVideoPage) list.get(size)).getShowState() == 0) {
                list.remove(size);
            }
        }
        return this.sVideoAdDataManager.getLVideoAdsVideoData(list);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        this.sVideoAdDataManager = new SVideoAdDataManager();
        if (bundle != null) {
            this.type = bundle.getInt("type");
            this.tagName = bundle.getString(ApiConstant.DATA);
        }
        super.init(bundle);
        this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.lvideo.mvp.presenter.-$$Lambda$TagListPresenter$waz3c6p2QNmd_uVPWgZOMRNtbyI
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                TagListPresenter.this.lambda$init$0$TagListPresenter(baseQuickAdapter, view, i);
            }
        });
    }

    public /* synthetic */ void lambda$init$0$TagListPresenter(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (view.getId() == C4717R.C4722id.layout_main) {
            Bundle bundle = new Bundle();
            bundle.putInt(ApiConstant.VIDEO_ID, ((LVideoPage) this.mAdapter.getData().get(i)).getId());
            bundle.putString("type", "tagVideoList");
            bundle.putInt("position", i);
            bundle.putParcelable(ApiConstant.DATA_EX, new SortRule(this.type, this.tagName));
            SessionManager.getDefault().putCommonCache(ApiConstant.TAG_LIST, GsonUtils.toJson(this.mAdapter.getData()));
            Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_INFO_ACTIVITY, bundle);
        }
    }
}
