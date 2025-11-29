package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.LiveLoadingAnimationView;
import com.slzhibo.library.utils.RxViewUtils;

public class LiveLoadingView extends RelativeLayout {
    public static final int CHANGE_LINE_TYPE_1 = 1;
    public static final int CHANGE_LINE_TYPE_2 = 2;
    public static final int CHANGE_LINE_TYPE_3 = 3;
    public static final int RELOAD_TYPE_ROOM = 1;
    public static final int RELOAD_TYPE_VIDEO = 2;
    private LinearLayout llContentBg;
    private LinearLayout llLineReloadBg;
    private LinearLayout llPlayLoadingBg;
    private LinearLayout llReloadPartBg;
    private LiveLoadingAnimationView loadingView;
    private OnLiveLoadingListener onLiveLoadingListener;
    private int reloadType = 1;
    private TextView tvFailTips;

    public interface OnLiveLoadingListener {
        void onChangeLineClickListener(int i);

        void onReloadClickListener(int i);
    }

    public LiveLoadingView(Context context) {
        super(context);
        initView(context);
    }

    public LiveLoadingView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        RelativeLayout.inflate(context, R.layout.fq_layout_live_loading_view, this);
        this.loadingView = (LiveLoadingAnimationView) findViewById(R.id.iv_play_loading);
        this.tvFailTips = (TextView) findViewById(R.id.tv_fail_tips);
        this.llContentBg = (LinearLayout) findViewById(R.id.ll_content_bg);
        this.llReloadPartBg = (LinearLayout) findViewById(R.id.ll_reload_part_bg);
        this.llLineReloadBg = (LinearLayout) findViewById(R.id.ll_line_reload_bg);
        this.llPlayLoadingBg = (LinearLayout) findViewById(R.id.ll_play_loading_bg);
        RxViewUtils.getInstance().throttleFirst(findViewById(R.id.tv_reload_btn), 500, new -$$Lambda$LiveLoadingView$r1bjF9j75SXGT6qcOweTOQQ7vQU());
        RxViewUtils.getInstance().throttleFirst(findViewById(R.id.tv_line_1), 500, new -$$Lambda$LiveLoadingView$zWJTCBUmKd3VwpsKUHNIwfkRneY());
        RxViewUtils.getInstance().throttleFirst(findViewById(R.id.tv_line_2), 500, new -$$Lambda$LiveLoadingView$Hc7DAPcwQVM34dDPOmfRhwUhYJ8());
        RxViewUtils.getInstance().throttleFirst(findViewById(R.id.tv_line_3), 500, new -$$Lambda$LiveLoadingView$ydOoyiSO-ru9VpnFn3JH2H-lOIM());
    }

    public /* synthetic */ void lambda$initView$0$LiveLoadingView(Object obj) {
        obj = this.onLiveLoadingListener;
        if (obj != null) {
            obj.onReloadClickListener(this.reloadType);
        }
    }

    public /* synthetic */ void lambda$initView$1$LiveLoadingView(Object obj) {
        obj = this.onLiveLoadingListener;
        if (obj != null) {
            obj.onChangeLineClickListener(1);
        }
    }

    public /* synthetic */ void lambda$initView$2$LiveLoadingView(Object obj) {
        obj = this.onLiveLoadingListener;
        if (obj != null) {
            obj.onChangeLineClickListener(2);
        }
    }

    public /* synthetic */ void lambda$initView$3$LiveLoadingView(Object obj) {
        obj = this.onLiveLoadingListener;
        if (obj != null) {
            obj.onChangeLineClickListener(3);
        }
    }

    public void setOnLiveLoadingListener(OnLiveLoadingListener onLiveLoadingListener) {
        this.onLiveLoadingListener = onLiveLoadingListener;
    }

    public void showLoadingView() {
        this.llPlayLoadingBg.setVisibility(0);
        this.llContentBg.setVisibility(4);
        this.loadingView.showLoading();
    }

    public void showReloadView(int i) {
        this.reloadType = i;
        stopLoadingViewAnimation();
        int i2 = 0;
        this.llContentBg.setVisibility(0);
        this.llReloadPartBg.setVisibility(0);
        LinearLayout linearLayout = this.llLineReloadBg;
        if (i != 2) {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
        this.tvFailTips.setText(i == 1 ? R.string.fq_room_info_fail : R.string.fq_video_load_fail);
    }

    public void showReloadLineView() {
        this.loadingView.setVisibility(4);
        this.llContentBg.setVisibility(0);
        this.llReloadPartBg.setVisibility(0);
        this.llLineReloadBg.setVisibility(0);
    }

    public void stopLoadingViewAnimation() {
        this.llPlayLoadingBg.setVisibility(4);
        this.loadingView.stopLoading();
    }

    public void onDestroy() {
        this.loadingView.release();
    }
}
