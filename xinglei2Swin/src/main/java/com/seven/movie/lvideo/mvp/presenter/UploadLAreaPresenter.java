package com.seven.movie.lvideo.mvp.presenter;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.delayclick.AntiShake;
import com.common.use.util.GsonUtils;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.contract.UploadLAreaContract$Model;
import com.seven.movie.lvideo.mvp.contract.UploadLAreaContract$View;
import com.seven.movie.lvideo.mvp.model.entity.SortAreaRule;
import com.seven.movie.lvideo.mvp.ui.adapter.BaseCardAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
public class UploadLAreaPresenter extends HLWBasePagePresenter<UploadLAreaContract$Model, UploadLAreaContract$View, List<LVideoPage>> {
    int index = null;

    @Inject
    public UploadLAreaPresenter(UploadLAreaContract$Model uploadLAreaContract$Model, UploadLAreaContract$View uploadLAreaContract$View) {
        super(uploadLAreaContract$Model, uploadLAreaContract$View);
        this.mPageEngine.newBuilder().setPageSize(18).builder();
    }

    protected BaseQuickAdapter providerAdapter() {
        return new BaseCardAdapter(2, true);
    }

    protected Observable exePageRequest() {
        this.mPageEngine.setParam(new SortAreaRule(this.index));
        return ((UploadLAreaContract$Model) this.mModel).queryUserUploadArea(this.mPageEngine.getmPage());
    }

    protected List convertPageHiddenData(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((LVideoPage) list.get(size)).getShowState() == 0) {
                list.remove(size);
            }
        }
        return list;
    }

    public void init(Intent intent) {
        super.init(intent);
        this.mAdapter.setOnItemChildClickListener(new -$$Lambda$UploadLAreaPresenter$37_Vz2SYGl-U_e8A9YazbSL90kA());
    }

    public /* synthetic */ void lambda$init$0$UploadLAreaPresenter(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        baseQuickAdapter = view.getId();
        if (AntiShake.check(Integer.valueOf(baseQuickAdapter)) == null && baseQuickAdapter == R.id.layout_main) {
            baseQuickAdapter = new Bundle();
            baseQuickAdapter.putInt(ApiConstant.VIDEO_ID, ((LVideoPage) this.mAdapter.getData().get(i)).getId());
            baseQuickAdapter.putString("type", "queryUserUploadArea");
            baseQuickAdapter.putParcelable(ApiConstant.DATA_EX, new SortAreaRule(this.index));
            SessionManager.getDefault().putCommonCache(ApiConstant.TAG_LIST, GsonUtils.toJson(this.mAdapter.getData()));
            Utils.navigation(AppManager.getAppManager().getTopActivity(), LVideo.LVIDEO_INFO_ACTIVITY, baseQuickAdapter);
        }
    }

    public void onRefresh() {
        this.index = (this.index + 1) % 5;
        super.onRefresh();
    }
}
