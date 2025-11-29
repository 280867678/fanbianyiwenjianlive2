package com.slzhibo.library.ui.activity.shelf;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.blankj.utilcode.util.BarUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.model.HJProductUrlEntity;
import com.slzhibo.library.ui.presenter.VodPlayerPresenter;
import com.slzhibo.library.ui.view.iview.IVodPlayerView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener;
import com.slzhibo.library.utils.live.vod.widget.PlayerView;
import java.util.List;

public class VodPlayerFragment extends BaseFragment<VodPlayerPresenter> implements IVodPlayerView {
    private HJProductContentEntity entity;
    private boolean isMLPreviewMode;
    private PlayerView player;

    public void alreadyReportSuccess() {
    }

    public void onResultError(int i) {
    }

    public void onVideoPlayerUrlFail() {
    }

    public static VodPlayerFragment newInstance(boolean z, HJProductContentEntity hJProductContentEntity) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, hJProductContentEntity);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        z = new VodPlayerFragment();
        z.setArguments(bundle);
        return z;
    }

    protected VodPlayerPresenter createPresenter() {
        return new VodPlayerPresenter(this.mContext, this);
    }

    public int getLayoutId() {
        return R.layout.fq_hj_simple_player_view_player;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.entity = (HJProductContentEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.isMLPreviewMode = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    public void initView(View view, @Nullable Bundle bundle) {
        BarUtils.setNavBarVisibility(this.mActivity, false);
        this.player = new PlayerView(this.mActivity, this.mFragmentRootView, 0, this.isMLPreviewMode).setBottomTitle(TextUtils.isEmpty(this.entity.fileName) ? this.entity.displayName : this.entity.fileName).showThumbnail(new OnPlayVodListener() {
            public void onProgressChange(int i) {
            }

            public void onSubmitReport(View view, String str) {
            }

            public void onShowThumbnail(ImageView imageView) {
                if (VodPlayerFragment.this.entity.isOnlineTranscodingSucBoolean()) {
                    GlideUtils.loadImage(VodPlayerFragment.this.mContext, imageView, VodPlayerFragment.this.entity.imgUrl, R.drawable.fq_hj_video_default_bg, true);
                } else {
                    GlideUtils.loadLocalImage(VodPlayerFragment.this.mContext, imageView, VodPlayerFragment.this.entity.getUri() != null ? VodPlayerFragment.this.entity.getUri() : VodPlayerFragment.this.entity.path);
                }
            }

            public void onLineUrlError() {
                VodPlayerFragment.this.showToast(R.string.fq_hj_can_not_play);
                if (VodPlayerFragment.this.entity.isOnlineTranscodingSucBoolean()) {
                    VodPlayerFragment vodPlayerFragment = VodPlayerFragment.this;
                    vodPlayerFragment.sendVideoPlayerUrlRequest(vodPlayerFragment.entity.id, true);
                }
            }
        });
        if (this.entity.isOnlineTranscodingSucBoolean() != null) {
            sendVideoPlayerUrlRequest(this.entity.id, false);
        } else {
            this.player.setPlaySource(this.entity.path);
        }
    }

    public void onPause() {
        super.onPause();
        PlayerView playerView = this.player;
        if (playerView != null) {
            playerView.onPause();
        }
    }

    public void onResume() {
        super.onResume();
        PlayerView playerView = this.player;
        if (playerView != null) {
            playerView.onResume();
        }
    }

    public void onDestroy() {
        super.onDestroy();
        PlayerView playerView = this.player;
        if (playerView != null) {
            playerView.onDestroy();
        }
    }

    public void reset() {
        PlayerView playerView = this.player;
        if (playerView != null) {
            playerView.stopPlay();
        }
    }

    public void onVideoPlayerUrlSuccess(List<HJProductUrlEntity> list, boolean z) {
        this.player.setPlaySource(list);
        if (z) {
            this.player.startPlay();
        }
    }

    private void sendVideoPlayerUrlRequest(String str, boolean z) {
        ((VodPlayerPresenter) this.mPresenter).sendVideoPlayerUrlRequest(this.isMLPreviewMode, str, z);
    }
}
