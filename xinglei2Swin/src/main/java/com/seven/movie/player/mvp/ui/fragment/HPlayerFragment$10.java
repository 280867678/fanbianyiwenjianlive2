package com.seven.movie.player.mvp.ui.fragment;

import androidx.fragment.app.Fragment;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonservice.ad.bean.VideoType;
import com.seven.movie.commonservice.cache.service.PermissionCheckInterface;
import com.seven.movie.player.mvp.ui.widget.dialog.DownLoadDialog;
import com.seven.movie.player.presenter.HPlayerNewPresenter;
import java.util.List;

class HPlayerFragment$10 implements PermissionCheckInterface {
    final /* synthetic */ HPlayerFragment this$0;

    HPlayerFragment$10(HPlayerFragment hPlayerFragment) {
        this.this$0 = hPlayerFragment;
    }

    public void permissionSuccess() {
        if (this.this$0.videoDetail.isIsDownload()) {
            Fragment fragment = this.this$0;
            if (fragment.downLoadDialog == null) {
                fragment.downLoadDialog = new DownLoadDialog(fragment.getContext());
            }
            VideoType videoType = new VideoType();
            videoType.convertEmptyValue();
            List createVideoList = videoType.createVideoList(((HPlayerNewPresenter) HPlayerFragment.access$700(this.this$0)).getVideoDetail().getSizeMap());
            if (createVideoList.size() <= 0) {
                ToastUtils.showShort("影片数据错误");
                return;
            }
            this.this$0.downLoadDialog.setResolutionType(videoType.choiceResolution(createVideoList, this.this$0.videoDetail.getDefaultSharpness()));
            this.this$0.downLoadDialog.refreshData(createVideoList);
            this.this$0.downLoadDialog.show();
        } else {
            ToastUtils.showShort("应版权方要求，暂不支持缓存");
        }
    }
}
