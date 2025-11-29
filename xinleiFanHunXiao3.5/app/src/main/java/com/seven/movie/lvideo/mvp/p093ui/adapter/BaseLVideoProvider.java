package com.seven.movie.lvideo.mvp.p093ui.adapter;

import android.os.Bundle;
import android.util.Log;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.operation.service.OperationManager;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick;
import com.seven.movie.lvideo.mvp.model.data.MultiTypeData;
import com.seven.movie.lvideo.mvp.p093ui.widget.LVideoPageView;
import com.seven.movie.player.mvp.p099ui.widget.log.RecordPlayerLog;
import com.shuyu.gsyvideoplayer.GSYVideoManager;

/* renamed from: com.seven.movie.lvideo.mvp.ui.adapter.BaseLVideoProvider */
/* loaded from: classes14.dex */
public class BaseLVideoProvider extends BaseItemProvider<MultiTypeData, HLWBaseViewHolder> {
    boolean hideOperate;
    private LVideoItemOnClick mLVideoItemOnClick;
    private String searchKey;

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 1;
    }

    public BaseLVideoProvider() {
    }

    public BaseLVideoProvider(LVideoItemOnClick lVideoItemOnClick) {
        this.mLVideoItemOnClick = lVideoItemOnClick;
    }

    public BaseLVideoProvider(LVideoItemOnClick lVideoItemOnClick, String str) {
        this.mLVideoItemOnClick = lVideoItemOnClick;
        this.searchKey = str;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return getLayoutId();
    }

    public void hideOperate(boolean z) {
        this.hideOperate = z;
    }

    public void setSearchKey(String str) {
        this.searchKey = str;
    }

    protected int getLayoutId() {
        return C4717R.C4724layout.adapter_little_video;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypeData multiTypeData, int i) {
        if (multiTypeData.getData() instanceof LVideoPage) {
            final LVideoPage lVideoPage = (LVideoPage) multiTypeData.getData();
            Log.i("VVV", "id: " + lVideoPage.getId());
            final LVideoPageView lVideoPageView = (LVideoPageView) hLWBaseViewHolder.getView(C4717R.C4722id.lv_dv_detail);
            if (this.hideOperate || lVideoPage.getShowState() != 0) {
                lVideoPageView.showVideoAd(false);
                lVideoPageView.showError(false);
                lVideoPageView.setImgThumb(lVideoPage.getCoverAddr());
                lVideoPageView.setLikeImage(lVideoPage.isLike() ? C4717R.mipmap.iv_ic_like_red : C4717R.mipmap.iv_ic_like_gray);
                lVideoPageView.setLikeText(NumberUtils.formatNumberToW(lVideoPage.getLikeCount()));
                lVideoPageView.setCommetText(NumberUtils.formatNumberToW(lVideoPage.getCommentCount()));
                lVideoPageView.setShareText(NumberUtils.formatNumberToW(lVideoPage.getShareCount()));
                lVideoPageView.setDescText(lVideoPage.getTitle(), "");
                lVideoPageView.setLenText(lVideoPage.getFullDuration(), lVideoPage.getFeeType(), lVideoPage.getUpUser());
                lVideoPageView.setUpUser(lVideoPage.getUpUser());
                lVideoPageView.setPrice(lVideoPage.getPrice());
                lVideoPageView.setSearchKey(this.searchKey);
                if (lVideoPage.getUpUser() != null) {
                    lVideoPageView.setSvipIcon(lVideoPage.getUpUser().getUserType());
                }
                lVideoPageView.setTagList(lVideoPage.getVodTagMaps(), this.hideOperate);
                if (lVideoPage.getpBootADs() != null) {
                    lVideoPageView.setTextAd(lVideoPage.getpBootADs());
                    lVideoPageView.showTextAd(true);
                }
                lVideoPageView.setmLVideoPageOnClick(new LVideoPageView.LVideoPageOnClick() { // from class: com.seven.movie.lvideo.mvp.ui.adapter.BaseLVideoProvider.1
                    @Override // com.seven.movie.lvideo.mvp.p093ui.widget.LVideoPageView.LVideoPageOnClick
                    public void onLike(boolean z) {
                        if (BaseLVideoProvider.this.mLVideoItemOnClick != null) {
                            BaseLVideoProvider.this.mLVideoItemOnClick.onLike(lVideoPage, z);
                        }
                    }

                    @Override // com.seven.movie.lvideo.mvp.p093ui.widget.LVideoPageView.LVideoPageOnClick
                    public void onNotice() {
                        if (BaseLVideoProvider.this.mLVideoItemOnClick != null) {
                            BaseLVideoProvider.this.mLVideoItemOnClick.onNotice(lVideoPage);
                        }
                    }

                    @Override // com.seven.movie.lvideo.mvp.p093ui.widget.LVideoPageView.LVideoPageOnClick
                    public void onShare() {
                        if (BaseLVideoProvider.this.mLVideoItemOnClick != null) {
                            BaseLVideoProvider.this.mLVideoItemOnClick.onShare(lVideoPage, lVideoPageView);
                        }
                    }

                    @Override // com.seven.movie.lvideo.mvp.p093ui.widget.LVideoPageView.LVideoPageOnClick
                    public void onReport() {
                        Bundle bundle = new Bundle();
                        bundle.putInt(ApiConstant.VIDEO_ID, lVideoPage.getId());
                        bundle.putInt(ApiConstant.DATA, lVideoPage.getUpUser().getUpUid());
                        bundle.putString("title", lVideoPage.getTitle());
                        bundle.putBoolean(ApiConstant.IS_JUMP_ACTIVITY, false);
                        bundle.putBoolean(ApiConstant.IS_VIDEO, true);
                        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_REPORT_ACTIVITY, bundle);
                    }

                    @Override // com.seven.movie.lvideo.mvp.p093ui.widget.LVideoPageView.LVideoPageOnClick
                    public void onUserInfo() {
                        if (BaseLVideoProvider.this.mLVideoItemOnClick != null) {
                            BaseLVideoProvider.this.mLVideoItemOnClick.onUserInfo(lVideoPage);
                        }
                    }

                    @Override // com.seven.movie.lvideo.mvp.p093ui.widget.LVideoPageView.LVideoPageOnClick
                    public void onVip() {
                        if (BaseLVideoProvider.this.mLVideoItemOnClick != null) {
                            BaseLVideoProvider.this.mLVideoItemOnClick.onVip(lVideoPage);
                        }
                    }

                    @Override // com.seven.movie.lvideo.mvp.p093ui.widget.LVideoPageView.LVideoPageOnClick
                    public void onComment() {
                        if (BaseLVideoProvider.this.mLVideoItemOnClick != null) {
                            BaseLVideoProvider.this.mLVideoItemOnClick.onComment(lVideoPage);
                        }
                    }

                    @Override // com.seven.movie.lvideo.mvp.p093ui.widget.LVideoPageView.LVideoPageOnClick
                    public void onCompletion(boolean z) {
                        if (z && BaseLVideoProvider.this.mLVideoItemOnClick != null) {
                            BaseLVideoProvider.this.mLVideoItemOnClick.onCompletion(lVideoPage);
                        }
                        if (!lVideoPage.isPaidVideo() || (lVideoPageView.isHasBuy() != null && lVideoPageView.isHasBuy().booleanValue())) {
                            OperationManager.getInstance().recordPlayLog(lVideoPage.toPlayLog(GSYVideoManager.instance().playRecord().getPlayDuration(), GSYVideoManager.instance().playRecord().getStartTime(), BaseLVideoProvider.this.searchKey));
                        }
                    }

                    @Override // com.seven.movie.lvideo.mvp.p093ui.widget.LVideoPageView.LVideoPageOnClick
                    public void showCatonUserLine() {
                        if (BaseLVideoProvider.this.mLVideoItemOnClick != null) {
                            BaseLVideoProvider.this.mLVideoItemOnClick.showCationUserLine(lVideoPage, lVideoPageView);
                        }
                    }

                    @Override // com.seven.movie.lvideo.mvp.p093ui.widget.LVideoPageView.LVideoPageOnClick
                    public void onPlayError() {
                        RecordPlayerLog.INSTANCE.recordPlayerLog(lVideoPage.getId(), lVideoPage.toString());
                    }

                    @Override // com.seven.movie.lvideo.mvp.p093ui.widget.LVideoPageView.LVideoPageOnClick
                    public void onReloadAndPlay() {
                        if (BaseLVideoProvider.this.mLVideoItemOnClick != null) {
                            BaseLVideoProvider.this.mLVideoItemOnClick.onReloadAdrAndPlay(lVideoPage);
                        }
                    }
                });
                return;
            }
            lVideoPageView.showError(true);
        }
    }
}
