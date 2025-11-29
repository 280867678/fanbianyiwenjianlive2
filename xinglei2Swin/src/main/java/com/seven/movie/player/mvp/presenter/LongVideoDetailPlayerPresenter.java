package com.seven.movie.player.mvp.presenter;

import android.content.Intent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.content.bean.PublicVideoPage;
import com.seven.movie.player.mvp.contract.LongVideoDetailPlayerContract.Model;
import com.seven.movie.player.mvp.contract.LongVideoDetailPlayerContract.View;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
public class LongVideoDetailPlayerPresenter extends HLWBasePresenter<Model, View> {
    private String ipfsAdr;
    private PublicVideoPage mPublicVideoPage;
    private int rotate;
    private int videoId;
    private String videoUrl;

    @Inject
    public LongVideoDetailPlayerPresenter(Model model, View view) {
        super(model, view);
    }

    public void init(Intent intent) {
        super.init(intent);
        this.mPublicVideoPage = (PublicVideoPage) intent.getParcelableExtra(ApiConstant.DATA);
        videoPlayer(this.mPublicVideoPage);
    }

    public void videoPlayer(PublicVideoPage publicVideoPage) {
        this.videoId = publicVideoPage.getId();
        List createVideoList = publicVideoPage.getM3u8FormatMap().createVideoList(publicVideoPage.getSizeMap());
        if (createVideoList.isEmpty()) {
            ((View) this.mRootView).showEmptyView();
            return;
        }
        this.videoUrl = ((ResourceEntity) createVideoList.get(0)).getUrl();
        this.ipfsAdr = "";
        this.rotate = publicVideoPage.getRotate();
        ((View) this.mRootView).playVideo(this.videoUrl, this.rotate, this.ipfsAdr, this.videoId);
        ((View) this.mRootView).playInfo(publicVideoPage.getName());
    }
}
