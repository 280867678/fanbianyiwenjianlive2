package com.slzhibo.library.ui.activity.home;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJProductDetailEntity;
import com.slzhibo.library.model.HJProductUrlEntity;
import com.slzhibo.library.model.ReportTypeEntity;
import com.slzhibo.library.ui.presenter.VodPlayerPresenter;
import com.slzhibo.library.ui.view.iview.IVodPlayerView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener;
import com.slzhibo.library.utils.live.vod.widget.PlayerView;
import java.util.ArrayList;
import java.util.List;

public class VodPlayerActivity extends BaseActivity<VodPlayerPresenter> implements IVodPlayerView {
    private String imageUrl;
    private boolean isMLVideoType = false;
    private boolean isReport;
    private PlayerView player;
    private String productId;
    private String productItemId;
    private TextView tvFileName;
    private TextView tvTime;

    public void onResultError(int i) {
    }

    protected VodPlayerPresenter createPresenter() {
        return new VodPlayerPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_hj_simple_player_view_player;
    }

    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionBar.statusBarDarkFont(false).init();
    }

    public void initView(Bundle bundle) {
        String str;
        this.tvFileName = (TextView) this.rootView.findViewById(R.id.tv_video_name);
        this.tvTime = (TextView) this.rootView.findViewById(R.id.tv_video_time);
        this.isMLVideoType = getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, false);
        HJProductDetailEntity hJProductDetailEntity = (HJProductDetailEntity) getIntent().getParcelableExtra(ConstantUtils.RESULT_ITEM);
        Object obj = "";
        if (hJProductDetailEntity != null) {
            this.productItemId = hJProductDetailEntity.id;
            this.productId = hJProductDetailEntity.productId;
            obj = hJProductDetailEntity.fileName;
            str = hJProductDetailEntity.createTime;
            this.imageUrl = hJProductDetailEntity.imgUrl;
        } else {
            str = obj;
        }
        this.tvFileName.setText(obj);
        this.tvTime.setText(DateUtils.formatSecondToDateFormat(str, DateUtils.C_TIME_PATTON_DEFAULT));
        sendVideoPlayerUrlRequest(true);
        this.player = new PlayerView(this.mActivity, this.rootView, 1, this.isMLVideoType).setTitle(obj).setScaleType(2).showThumbnail(new OnPlayVodListener() {
            public void onShowThumbnail(ImageView imageView) {
                if (VodPlayerActivity.this.isMLVideoType) {
                    GlideUtils.loadImage(VodPlayerActivity.this.mContext, imageView, VodPlayerActivity.this.imageUrl, R.drawable.fq_hj_video_default_bg);
                } else {
                    GlideUtils.loadImage(VodPlayerActivity.this.mContext, imageView, VodPlayerActivity.this.imageUrl, R.drawable.fq_hj_video_default_bg, true);
                }
            }

            public void onSubmitReport(View view, String str) {
                ((VodPlayerPresenter) VodPlayerActivity.this.mPresenter).sendSubmitReportRequest(VodPlayerActivity.this.isMLVideoType, view, VodPlayerActivity.this.productId, VodPlayerActivity.this.productItemId, str);
            }

            public void onProgressChange(int i) {
                if (i >= 500 && VodPlayerActivity.this.isReport == 0) {
                    VodPlayerActivity.this.isReport = true;
                    ((VodPlayerPresenter) VodPlayerActivity.this.mPresenter).sendAddWatchTimeRequest(VodPlayerActivity.this.isMLVideoType, VodPlayerActivity.this.productItemId);
                }
            }

            public void onLineUrlError() {
                VodPlayerActivity.this.showToast(R.string.fq_hj_can_not_play);
                VodPlayerActivity.this.sendVideoPlayerUrlRequest(true);
            }
        });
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

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        PlayerView playerView = this.player;
        if (playerView != null) {
            playerView.onConfigurationChanged(configuration);
        }
    }

    public void onBackPressed() {
        PlayerView playerView = this.player;
        if (playerView == null || !playerView.onBackPressed()) {
            super.onBackPressed();
        }
    }

    public void onVideoPlayerUrlSuccess(List<HJProductUrlEntity> list, boolean z) {
        this.player.setPlaySource(list);
        ((VodPlayerPresenter) this.mPresenter).sendIsReportStatusRequest(this.isMLVideoType, this.productItemId);
        list = new ArrayList();
        z = getResources().getStringArray(R.array.fq_hj_report_type_names);
        for (int i = 0; i < z.length; i++) {
            ReportTypeEntity reportTypeEntity = new ReportTypeEntity();
            reportTypeEntity.code = String.valueOf(i + 2);
            reportTypeEntity.desc = z[i];
            list.add(reportTypeEntity);
        }
        this.player.setReportData(list);
    }

    public void alreadyReportSuccess() {
        PlayerView playerView = this.player;
        if (playerView != null) {
            playerView.setReportEnable(false);
        }
    }

    public void onVideoPlayerUrlFail() {
        finish();
    }

    private void sendVideoPlayerUrlRequest(boolean z) {
        ((VodPlayerPresenter) this.mPresenter).sendVideoPlayerUrlRequest(this.isMLVideoType, this.productItemId, z);
    }
}
