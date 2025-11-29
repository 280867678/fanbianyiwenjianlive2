package com.seven.movie.commonres.loading;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.TextViewCompat;
import com.common.use.delayclick.HOnClickListener;
import com.flyco.roundview.RoundFrameLayout;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;

/* loaded from: classes10.dex */
public class LVStateView extends FrameLayout {
    private ImageView ivLvState;
    private LVLoadingView mLVLoadingViewBall;
    private Runnable mRetryTask;
    private RoundFrameLayout rflLvBtn;
    private TextView tvLvBtn;
    private TextView tvLvRefresh;
    private TextView tvLvState;
    private TextView tvLvTitle;

    public LVStateView(@NonNull Context context) {
        super(context);
        init();
    }

    public LVStateView(@NonNull Context context, Runnable runnable) {
        super(context);
        this.mRetryTask = runnable;
        init();
    }

    public LVStateView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    private void init() {
        LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.view_lv_state, (ViewGroup) this, true);
        this.mLVLoadingViewBall = (LVLoadingView) findViewById(C4053R.C4058id.lv_loading_ball);
        this.tvLvTitle = (TextView) findViewById(C4053R.C4058id.tv_lv_title);
        this.ivLvState = (ImageView) findViewById(C4053R.C4058id.iv_lv_state);
        this.tvLvState = (TextView) findViewById(C4053R.C4058id.tv_lv_state);
        this.rflLvBtn = (RoundFrameLayout) findViewById(C4053R.C4058id.rfl_lv_btn_click);
        this.tvLvBtn = (TextView) findViewById(C4053R.C4058id.tv_lv_btn);
        this.tvLvRefresh = (TextView) findViewById(C4053R.C4058id.tv_g_refresh);
        this.rflLvBtn.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.loading.LVStateView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (LVStateView.this.mRetryTask != null) {
                    LVStateView.this.mRetryTask.run();
                }
            }
        });
    }

    public void setEmptyMsg(String str) {
        this.tvLvState.setText(str);
    }

    public void setStatus(int i) {
        if (i == 1) {
            showLoading();
        } else if (i == 2) {
            showSuccess();
        } else if (i == 3) {
            showError();
        } else if (i == 4) {
            showEmpty();
        } else if (i == 6) {
            hiddenStateView();
        } else if (i == 7) {
            showGoDownload();
        }
    }

    private void showLoading() {
        displayStateView();
        this.mLVLoadingViewBall.setVisibility(0);
        this.ivLvState.setVisibility(8);
        this.tvLvState.setVisibility(8);
        this.rflLvBtn.setVisibility(8);
        this.tvLvTitle.setVisibility(8);
        this.tvLvRefresh.setVisibility(8);
    }

    private void showEmpty() {
        displayStateView();
        this.mLVLoadingViewBall.setVisibility(8);
        this.rflLvBtn.setVisibility(8);
        this.ivLvState.setVisibility(0);
        this.tvLvState.setVisibility(0);
    }

    private void showSuccess() {
        hiddenStateView();
    }

    private void showError() {
        displayStateView();
        this.mLVLoadingViewBall.setVisibility(8);
        this.ivLvState.setVisibility(0);
        this.tvLvState.setVisibility(0);
        this.rflLvBtn.setVisibility(0);
        this.tvLvState.setText("加载数据失败");
        this.ivLvState.setImageResource(C4053R.mipmap.empty_net_black);
        this.rflLvBtn.setCornerBackgroundColor(ArmsUtils.getColor(getContext(), C4053R.C4056color.white_transparent_20));
        this.tvLvBtn.setTextColor(ArmsUtils.getColor(getContext(), C4053R.C4056color.white));
    }

    public void showGoDownload() {
        displayStateView();
        this.mLVLoadingViewBall.setVisibility(8);
        this.ivLvState.setVisibility(0);
        this.tvLvTitle.setVisibility(0);
        this.tvLvState.setVisibility(0);
        this.rflLvBtn.setVisibility(0);
        this.tvLvRefresh.setVisibility(0);
        this.rflLvBtn.setCornerBackgroundColor(ArmsUtils.getColor(getContext(), C4053R.C4056color.color_theme2));
        TextViewCompat.setTextAppearance(this.tvLvBtn, C4053R.C4061style.text_btn_14_regular);
        this.ivLvState.setImageResource(C4053R.mipmap.empty_goto_download_black);
        this.tvLvTitle.setText("当前无网路连接，要看看离线缓存吗？");
        this.tvLvState.setText("观看已下载的视频，或挑选想要下载到媒体库的新视频。");
        this.tvLvBtn.setText("转到“离线缓存”");
        this.rflLvBtn.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.loading.LVStateView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.CacheComponent.CACHE_MY_CACHE);
            }
        });
        this.tvLvRefresh.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.loading.LVStateView.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (LVStateView.this.mRetryTask != null) {
                    LVStateView.this.mRetryTask.run();
                }
            }
        });
    }

    private void hiddenStateView() {
        setVisibility(8);
    }

    private void displayStateView() {
        setVisibility(0);
    }
}
