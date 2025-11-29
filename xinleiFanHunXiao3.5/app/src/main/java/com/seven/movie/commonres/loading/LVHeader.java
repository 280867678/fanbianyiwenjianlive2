package com.seven.movie.commonres.loading;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.recyclerview.HLWHeader;
import timber.log.Timber;

/* loaded from: classes10.dex */
public class LVHeader extends HLWHeader {
    @Override // com.seven.movie.commonres.recyclerview.HLWHeader
    public void initView() {
    }

    @Override // com.seven.movie.commonres.recyclerview.HLWHeader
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

    @Override // com.seven.movie.commonres.recyclerview.HLWHeader
    protected int getResLayoutId() {
        return C4053R.C4060layout.view_rc_header_lv;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.commonres.recyclerview.HLWHeader, android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.commonres.recyclerview.HLWHeader, android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
    }

    @Override // com.seven.movie.commonres.recyclerview.HLWHeader, com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.listener.OnStateChangedListener
    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        super.onStateChanged(refreshLayout, refreshState, refreshState2);
        Timber.Tree tag = Timber.tag("RRR");
        tag.mo18i("newState:" + refreshState2.name() + " isFooter:" + refreshState2.isFooter + " newState :" + refreshState2, new Object[0]);
    }

    @Override // com.seven.movie.commonres.recyclerview.HLWHeader, com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.api.RefreshInternal
    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        return super.onFinish(refreshLayout, z);
    }
}
