package com.seven.movie.commonres.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.api.RefreshHeader;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.loading.LoadingView;
import timber.log.Timber;

public class HLWHeader extends InternalAbstract implements RefreshHeader {
    private LoadingView lvLoading;

    /* renamed from: com.seven.movie.commonres.recyclerview.HLWHeader$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState = new int[RefreshState.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = com.scwang.smartrefresh.layout.constant.RefreshState.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState = r0;
            r0 = $SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.scwang.smartrefresh.layout.constant.RefreshState.PullDownToRefresh;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.scwang.smartrefresh.layout.constant.RefreshState.RefreshFinish;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.recyclerview.HLWHeader.1.<clinit>():void");
        }
    }

    public HLWHeader(Context context) {
        this(context, null);
    }

    public HLWHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HLWHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(getContext()).inflate(getResLayoutId(), this, 1);
        initView();
    }

    public void initView() {
        this.lvLoading = (LoadingView) findViewById(R$id.lv_recycler_header);
    }

    protected int getResLayoutId() {
        return R$layout.view_recycler_header;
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
        refreshLayout.i(refreshState.toString(), new Object[0]);
        stateChanged(refreshState2);
    }

    public void stateChanged(RefreshState refreshState) {
        if (!refreshState.isFooter) {
            refreshState = AnonymousClass1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState[refreshState.ordinal()];
            if (refreshState == 1) {
                this.lvLoading.startLoading();
            } else if (refreshState == 2) {
                this.lvLoading.releaseLoading();
            }
        }
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        return super.onFinish(refreshLayout, z);
    }
}
