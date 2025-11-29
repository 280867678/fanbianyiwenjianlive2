package com.seven.movie.commonres.loading;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.recyclerview.HLWHeader;
import timber.log.Timber;

public class LVHeader extends HLWHeader {
    public void initView() {
    }

    public void stateChanged(RefreshState refreshState) {
    }

    public LVHeader(Context context) {
        this(context, null);
    }

    public LVHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public LVHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    protected int getResLayoutId() {
        return R$layout.view_rc_header_lv;
    }

    protected void onAnimationStart() {
        super.onAnimationStart();
    }

    protected void onAnimationEnd() {
        super.onAnimationEnd();
    }

    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        super.onStateChanged(refreshLayout, refreshState, refreshState2);
        refreshLayout = Timber.tag("RRR");
        refreshState = new StringBuilder();
        refreshState.append("newState:");
        refreshState.append(refreshState2.name());
        refreshState.append(" isFooter:");
        refreshState.append(refreshState2.isFooter);
        refreshState.append(" newState :");
        refreshState.append(refreshState2);
        refreshLayout.i(refreshState.toString(), new Object[null]);
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        return super.onFinish(refreshLayout, z);
    }
}
