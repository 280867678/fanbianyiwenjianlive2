package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.delayclick.AntiShake;
import com.common.use.util.GsonUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoListContract;
import com.seven.movie.lvideo.mvp.p093ui.adapter.BaseCardAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes14.dex */
public class LVideoInfoListPresenter extends HLWBasePagePresenter<LVideoInfoListContract.Model, LVideoInfoListContract.View, List<LVideoPage>> {
    int showType = 3;
    String titleType;
    int upId;

    @Inject
    public LVideoInfoListPresenter(LVideoInfoListContract.Model model, LVideoInfoListContract.View view) {
        super(model, view);
        this.mPageEngine.newBuilder().setPageSize(18).builder();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(Bundle bundle) {
        super.initParameter(bundle);
        if (bundle != null) {
            this.showType = bundle.getInt("type");
            this.titleType = bundle.getString("title");
            this.upId = bundle.getInt(ApiConstant.DATA);
        }
    }

    public int getShowType() {
        return this.showType;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new BaseCardAdapter(this.showType, true, true);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        this.mPageEngine.setParam(Integer.valueOf(this.upId));
        String str = this.titleType;
        if (str == "worksVideoList") {
            return ((LVideoInfoListContract.Model) this.mModel).worksVideoList(this.mPageEngine.getmPage());
        }
        if (str == "likesVideoList") {
            return ((LVideoInfoListContract.Model) this.mModel).likesVideoList(this.mPageEngine.getmPage());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public List convertPageHiddenData(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((LVideoPage) list.get(size)).getShowState() == 0) {
                list.remove(size);
            }
        }
        return list;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.lvideo.mvp.presenter.-$$Lambda$LVideoInfoListPresenter$Mppl3qdcKj957u2mohYdDibILbY
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                LVideoInfoListPresenter.this.lambda$init$0$LVideoInfoListPresenter(baseQuickAdapter, view, i);
            }
        });
    }

    public /* synthetic */ void lambda$init$0$LVideoInfoListPresenter(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        int id = view.getId();
        if (!AntiShake.check(Integer.valueOf(id)) && id == C4717R.C4722id.layout_main) {
            Bundle bundle = new Bundle();
            bundle.putInt(ApiConstant.VIDEO_ID, ((LVideoPage) this.mAdapter.getData().get(i)).getId());
            bundle.putString("type", this.titleType);
            bundle.putInt(ApiConstant.DATA, this.upId);
            SessionManager.getDefault().putCommonCache(ApiConstant.TAG_LIST, GsonUtils.toJson(this.mAdapter.getData()));
            Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_INFO_ACTIVITY, bundle);
        }
    }

    public void refreshUpState(ShortAuthorRep shortAuthorRep) {
        if ("worksVideoList".equals(this.titleType)) {
            for (int i = 0; i < this.mAdapter.getData().size(); i++) {
                LVideoPage lVideoPage = (LVideoPage) this.mAdapter.getData().get(i);
                if (lVideoPage.getUpUser() != null) {
                    lVideoPage.getUpUser().setRelation(shortAuthorRep.getRelation());
                }
            }
        }
    }
}
