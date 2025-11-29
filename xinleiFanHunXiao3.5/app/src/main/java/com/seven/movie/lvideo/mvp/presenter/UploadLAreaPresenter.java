package com.seven.movie.lvideo.mvp.presenter;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.delayclick.AntiShake;
import com.common.use.util.GsonUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.UploadLAreaContract;
import com.seven.movie.lvideo.mvp.model.entity.SortAreaRule;
import com.seven.movie.lvideo.mvp.p093ui.adapter.BaseCardAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes14.dex */
public class UploadLAreaPresenter extends HLWBasePagePresenter<UploadLAreaContract.Model, UploadLAreaContract.View, List<LVideoPage>> {
    int index = 0;

    @Inject
    public UploadLAreaPresenter(UploadLAreaContract.Model model, UploadLAreaContract.View view) {
        super(model, view);
        this.mPageEngine.newBuilder().setPageSize(18).builder();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new BaseCardAdapter(2, true);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        this.mPageEngine.setParam(new SortAreaRule(this.index));
        return ((UploadLAreaContract.Model) this.mModel).queryUserUploadArea(this.mPageEngine.getmPage());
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
    public void init(Intent intent) {
        super.init(intent);
        this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.lvideo.mvp.presenter.-$$Lambda$UploadLAreaPresenter$37_Vz2SYGl-U_e8A9YazbSL90kA
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                UploadLAreaPresenter.this.lambda$init$0$UploadLAreaPresenter(baseQuickAdapter, view, i);
            }
        });
    }

    public /* synthetic */ void lambda$init$0$UploadLAreaPresenter(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        int id = view.getId();
        if (!AntiShake.check(Integer.valueOf(id)) && id == C4717R.C4722id.layout_main) {
            Bundle bundle = new Bundle();
            bundle.putInt(ApiConstant.VIDEO_ID, ((LVideoPage) this.mAdapter.getData().get(i)).getId());
            bundle.putString("type", "queryUserUploadArea");
            bundle.putParcelable(ApiConstant.DATA_EX, new SortAreaRule(this.index));
            SessionManager.getDefault().putCommonCache(ApiConstant.TAG_LIST, GsonUtils.toJson(this.mAdapter.getData()));
            Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_INFO_ACTIVITY, bundle);
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void onRefresh() {
        this.index = (this.index + 1) % 5;
        super.onRefresh();
    }
}
