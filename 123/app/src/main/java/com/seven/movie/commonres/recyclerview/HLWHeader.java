package com.seven.movie.commonres.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.api.RefreshHeader;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.seven.movie.commonres.R;
import com.seven.movie.commonres.loading.LoadingView;
import timber.log.Timber;

/* loaded from: classes10.dex */
public class HLWHeader extends InternalAbstract implements RefreshHeader {
    private LoadingView lvLoading;

    public HLWHeader(Context context) {
        this(context, null);
    }

    public HLWHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HLWHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(getContext()).inflate(getResLayoutId(), (ViewGroup) this, true);
        initView();
    }

    public void initView() {
        this.lvLoading = (LoadingView) findViewById(R.id.lv_recycler_header);
    }

    protected int getResLayoutId() {
        return R.layout.view_recycler_header;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.listener.OnStateChangedListener
    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        super.onStateChanged(refreshLayout, refreshState, refreshState2);
        Timber.Tree tag = Timber.tag("RRR");
        tag.i("newState:" + refreshState2.name() + " isFooter:" + refreshState2.isFooter + " newState :" + refreshState2, new Object[0]);
        stateChanged(refreshState2);
    }

    public void stateChanged(RefreshState refreshState) {
        if (!refreshState.isFooter) {
            int i = AnonymousClass1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState[refreshState.ordinal()];
            if (i == 1) {
                this.lvLoading.startLoading();
            } else if (i == 2) {
                this.lvLoading.releaseLoading();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.seven.movie.commonres.recyclerview.HLWHeader$1  reason: invalid class name */
    /* loaded from: classes10.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState = new int[RefreshState.values().length];

        static {
            try {
                $SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState[RefreshState.PullDownToRefresh.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState[RefreshState.RefreshFinish.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.api.RefreshInternal
    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        return super.onFinish(refreshLayout, z);
    }
}
