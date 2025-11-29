package com.seven.movie.commonres.loading;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.recyclerview.HLWFooter;

/* loaded from: classes10.dex */
public class LVFooter extends HLWFooter {
    private LVLoadingView lvLoading;
    private TextView tvTitle;
    private View viewFooterBg;

    @Override // com.seven.movie.commonres.recyclerview.HLWFooter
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

    @Override // com.seven.movie.commonres.recyclerview.HLWFooter
    protected int getResLayoutId() {
        return C4053R.C4060layout.view_rc_footer_lv;
    }

    @Override // com.seven.movie.commonres.recyclerview.HLWFooter
    public void initView() {
        this.lvLoading = (LVLoadingView) findViewById(C4053R.C4058id.lv_loading_ball);
        this.tvTitle = (TextView) findViewById(C4053R.C4058id.tv_recycler_footer_title);
        this.viewFooterBg = findViewById(C4053R.C4058id.view_recycler_footer_bg);
    }

    @Override // com.seven.movie.commonres.recyclerview.HLWFooter, com.scwang.smartrefresh.layout.api.RefreshFooter
    public boolean setNoMoreData(boolean z) {
        if (z) {
            this.tvTitle.setVisibility(0);
            this.lvLoading.setVisibility(8);
            return true;
        }
        this.tvTitle.setVisibility(8);
        this.lvLoading.setVisibility(0);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.commonres.recyclerview.HLWFooter, android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.commonres.recyclerview.HLWFooter, android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
    }

    @Override // com.seven.movie.commonres.recyclerview.HLWFooter, com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.listener.OnStateChangedListener
    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        super.onStateChanged(refreshLayout, refreshState, refreshState2);
    }

    @Override // com.seven.movie.commonres.recyclerview.HLWFooter, com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.api.RefreshInternal
    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        return super.onFinish(refreshLayout, z);
    }
}
