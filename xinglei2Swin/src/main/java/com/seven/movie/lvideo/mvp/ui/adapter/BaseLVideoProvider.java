package com.seven.movie.lvideo.mvp.ui.adapter;

import android.os.Bundle;
import android.util.Log;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.operation.service.OperationManager;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick;
import com.seven.movie.lvideo.mvp.model.data.MultiTypeData;
import com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView;
import com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView$LVideoPageOnClick;
import com.seven.movie.player.mvp.ui.widget.log.RecordPlayerLog;
import com.shuyu.gsyvideoplayer.GSYVideoManager;

public class BaseLVideoProvider extends BaseItemProvider<MultiTypeData, HLWBaseViewHolder> {
    boolean hideOperate;
    private LVideoItemOnClick mLVideoItemOnClick;
    private String searchKey;

    public int viewType() {
        return 1;
    }

    public BaseLVideoProvider(LVideoItemOnClick lVideoItemOnClick) {
        this.mLVideoItemOnClick = lVideoItemOnClick;
    }

    public BaseLVideoProvider(LVideoItemOnClick lVideoItemOnClick, String str) {
        this.mLVideoItemOnClick = lVideoItemOnClick;
        this.searchKey = str;
    }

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
        return R.layout.adapter_little_video;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypeData multiTypeData, int i) {
        if ((multiTypeData.getData() instanceof LVideoPage) != 0) {
            final LVideoPage lVideoPage = (LVideoPage) multiTypeData.getData();
            i = new StringBuilder();
            i.append("id: ");
            i.append(lVideoPage.getId());
            Log.i("VVV", i.toString());
            final LVideoPageView lVideoPageView = (LVideoPageView) hLWBaseViewHolder.getView(R.id.lv_dv_detail);
            if (this.hideOperate == 0 && lVideoPage.getShowState() == 0) {
                lVideoPageView.showError(true);
                return;
            }
            lVideoPageView.showVideoAd(false);
            lVideoPageView.showError(false);
            lVideoPageView.setImgThumb(lVideoPage.getCoverAddr());
            lVideoPageView.setLikeImage(lVideoPage.isLike() != 0 ? R.mipmap.iv_ic_like_red : R.mipmap.iv_ic_like_gray);
            lVideoPageView.setLikeText(NumberUtils.formatNumberToW(lVideoPage.getLikeCount()));
            lVideoPageView.setCommetText(NumberUtils.formatNumberToW(lVideoPage.getCommentCount()));
            lVideoPageView.setShareText(NumberUtils.formatNumberToW(lVideoPage.getShareCount()));
            lVideoPageView.setDescText(lVideoPage.getTitle(), "");
            lVideoPageView.setLenText(lVideoPage.getFullDuration(), lVideoPage.getFeeType(), lVideoPage.getUpUser());
            lVideoPageView.setUpUser(lVideoPage.getUpUser());
            lVideoPageView.setPrice(lVideoPage.getPrice());
            lVideoPageView.setSearchKey(this.searchKey);
            if (lVideoPage.getUpUser() != 0) {
                lVideoPageView.setSvipIcon(lVideoPage.getUpUser().getUserType());
            }
            lVideoPageView.setTagList(lVideoPage.getVodTagMaps(), this.hideOperate);
            if (lVideoPage.getpBootADs() != 0) {
                lVideoPageView.setTextAd(lVideoPage.getpBootADs());
                lVideoPageView.showTextAd(true);
            }
            lVideoPageView.setmLVideoPageOnClick(new LVideoPageView$LVideoPageOnClick() {
                public void onLike(boolean z) {
                    if (BaseLVideoProvider.this.mLVideoItemOnClick != null) {
                        BaseLVideoProvider.this.mLVideoItemOnClick.onLike(lVideoPage, z);
                    }
                }

                public void onNotice() {
                    if (BaseLVideoProvider.this.mLVideoItemOnClick != null) {
                        BaseLVideoProvider.this.mLVideoItemOnClick.onNotice(lVideoPage);
                    }
                }

                public void onShare() {
                    if (BaseLVideoProvider.this.mLVideoItemOnClick != null) {
                        BaseLVideoProvider.this.mLVideoItemOnClick.onShare(lVideoPage, lVideoPageView);
                    }
                }

                public void onReport() {
                    Bundle bundle = new Bundle();
                    bundle.putInt(ApiConstant.VIDEO_ID, lVideoPage.getId());
                    bundle.putInt(ApiConstant.DATA, lVideoPage.getUpUser().getUpUid());
                    bundle.putString("title", lVideoPage.getTitle());
                    Utils.navigation(AppManager.getAppManager().getTopActivity(), LVideo.LVIDEO_REPORT_ACTIVITY, bundle);
                }

                public void onUserInfo() {
                    if (BaseLVideoProvider.this.mLVideoItemOnClick != null) {
                        BaseLVideoProvider.this.mLVideoItemOnClick.onUserInfo(lVideoPage);
                    }
                }

                public void onVip() {
                    if (BaseLVideoProvider.this.mLVideoItemOnClick != null) {
                        BaseLVideoProvider.this.mLVideoItemOnClick.onVip(lVideoPage);
                    }
                }

                public void onComment() {
                    if (BaseLVideoProvider.this.mLVideoItemOnClick != null) {
                        BaseLVideoProvider.this.mLVideoItemOnClick.onComment(lVideoPage);
                    }
                }

                public void onCompletion(boolean z) {
                    if (z && BaseLVideoProvider.this.mLVideoItemOnClick) {
                        BaseLVideoProvider.this.mLVideoItemOnClick.onCompletion(lVideoPage);
                    }
                    if (!lVideoPage.isPaidVideo() || (lVideoPageView.isHasBuy() && lVideoPageView.isHasBuy().booleanValue())) {
                        OperationManager.getInstance().recordPlayLog(lVideoPage.toPlayLog((long) GSYVideoManager.instance().playRecord().getPlayDuration(), GSYVideoManager.instance().playRecord().getStartTime(), BaseLVideoProvider.this.searchKey));
                    }
                }

                public void showCatonUserLine() {
                    if (BaseLVideoProvider.this.mLVideoItemOnClick != null) {
                        BaseLVideoProvider.this.mLVideoItemOnClick.showCationUserLine(lVideoPage, lVideoPageView);
                    }
                }

                public void onPlayError() {
                    RecordPlayerLog.INSTANCE.recordPlayerLog(lVideoPage.getId(), lVideoPage.toString());
                }
            });
        }
    }
}
