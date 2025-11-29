package com.seven.movie.commonres.loading;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.recyclerview.HLWFooter;

public class LVFooter extends HLWFooter {
    private LVLoadingView lvLoading;
    private TextView tvTitle;
    private View viewFooterBg;

    public void stateChanged(RefreshLayout refreshLayout, RefreshState refreshState) {
    }

    public LVFooter(Context context) {
        this(context, null);
    }

    public LVFooter(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LVFooter(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    protected int getResLayoutId() {
        return R$layout.view_rc_footer_lv;
    }

    public void initView() {
        this.lvLoading = (LVLoadingView) findViewById(R$id.lv_loading_ball);
        this.tvTitle = (TextView) findViewById(R$id.tv_recycler_footer_title);
        this.viewFooterBg = findViewById(R$id.view_recycler_footer_bg);
    }

    public boolean setNoMoreData(boolean z) {
        if (z) {
            this.tvTitle.setVisibility(0);
            this.lvLoading.setVisibility(8);
        } else {
            this.tvTitle.setVisibility(8);
            this.lvLoading.setVisibility(0);
        }
        return true;
    }

    protected void onAnimationStart() {
        super.onAnimationStart();
    }

    protected void onAnimationEnd() {
        super.onAnimationEnd();
    }

    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        super.onStateChanged(refreshLayout, refreshState, refreshState2);
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        return super.onFinish(refreshLayout, z);
    }
}
