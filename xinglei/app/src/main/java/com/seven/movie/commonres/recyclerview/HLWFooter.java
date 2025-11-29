package com.seven.movie.commonres.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.api.RefreshFooter;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.seven.movie.commonres.R;
import com.seven.movie.commonres.loading.LoadingView;

/* loaded from: classes10.dex */
public class HLWFooter extends InternalAbstract implements RefreshFooter {
    private LoadingView lvLoading;
    private TextView tvTitle;
    private View viewFooterBg;

    public HLWFooter(Context context) {
        this(context, null);
    }

    public HLWFooter(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HLWFooter(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(getContext()).inflate(getResLayoutId(), (ViewGroup) this, true);
        initView();
    }

    public void initView() {
        this.lvLoading = (LoadingView) findViewById(R.id.lv_recycler_footer);
        this.tvTitle = (TextView) findViewById(R.id.tv_recycler_footer_title);
        this.viewFooterBg = findViewById(R.id.view_recycler_footer_bg);
    }

    protected int getResLayoutId() {
        return R.layout.view_recycler_footer;
    }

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

    public void setFooterBG(int i) {
        this.viewFooterBg.setBackgroundResource(i);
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
        stateChanged(refreshLayout, refreshState2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.seven.movie.commonres.recyclerview.HLWFooter$1  reason: invalid class name */
    /* loaded from: classes10.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState = new int[RefreshState.values().length];

        static {
            try {
                $SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState[RefreshState.PullUpToLoad.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState[RefreshState.RefreshFinish.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public void stateChanged(RefreshLayout refreshLayout, RefreshState refreshState) {
        int i = AnonymousClass1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState[refreshState.ordinal()];
        if (i == 1) {
            this.lvLoading.startLoading();
        } else if (i == 2) {
            this.lvLoading.releaseLoading();
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.api.RefreshInternal
    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        return super.onFinish(refreshLayout, z);
    }
}
