package com.seven.movie.player.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.content.bean.PublicVideoPage;
import com.seven.movie.commonservice.p069ad.bean.ResourceEntity;
import com.seven.movie.player.mvp.contract.LongVideoDetailPlayerContract;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes3.dex */
public class LongVideoDetailPlayerPresenter extends HLWBasePresenter<LongVideoDetailPlayerContract.Model, LongVideoDetailPlayerContract.View> {
    private String ipfsAdr;
    private PublicVideoPage mPublicVideoPage;
    private int rotate;
    private int videoId;
    private String videoUrl;

    @Inject
    public LongVideoDetailPlayerPresenter(LongVideoDetailPlayerContract.Model model, LongVideoDetailPlayerContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        this.mPublicVideoPage = (PublicVideoPage) intent.getParcelableExtra(ApiConstant.DATA);
        videoPlayer(this.mPublicVideoPage);
    }

    public void videoPlayer(PublicVideoPage publicVideoPage) {
        this.videoId = publicVideoPage.getId();
        List<ResourceEntity> createVideoList = publicVideoPage.getM3u8FormatMap().createVideoList(publicVideoPage.getSizeMap());
        if (createVideoList.isEmpty()) {
            ((LongVideoDetailPlayerContract.View) this.mRootView).showEmptyView();
            return;
        }
        this.videoUrl = createVideoList.get(0).getUrl();
        this.ipfsAdr = "";
        this.rotate = publicVideoPage.getRotate();
        ((LongVideoDetailPlayerContract.View) this.mRootView).playVideo(this.videoUrl, this.rotate, this.ipfsAdr, this.videoId);
        ((LongVideoDetailPlayerContract.View) this.mRootView).playInfo(publicVideoPage.getName());
    }
}
