package com.seven.movie.commonres.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.api.RefreshFooter;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.loading.LoadingView;

public class HLWFooter extends InternalAbstract implements RefreshFooter {
    private LoadingView lvLoading;
    private TextView tvTitle;
    private View viewFooterBg;

    /* renamed from: com.seven.movie.commonres.recyclerview.HLWFooter$1 */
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
            r1 = com.scwang.smartrefresh.layout.constant.RefreshState.PullUpToLoad;	 Catch:{ NoSuchFieldError -> 0x0014 }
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
            throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.recyclerview.HLWFooter.1.<clinit>():void");
        }
    }

    public HLWFooter(Context context) {
        this(context, null);
    }

    public HLWFooter(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HLWFooter(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(getContext()).inflate(getResLayoutId(), this, 1);
        initView();
    }

    public void initView() {
        this.lvLoading = (LoadingView) findViewById(R$id.lv_recycler_footer);
        this.tvTitle = (TextView) findViewById(R$id.tv_recycler_footer_title);
        this.viewFooterBg = findViewById(R$id.view_recycler_footer_bg);
    }

    protected int getResLayoutId() {
        return R$layout.view_recycler_footer;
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

    public void setFooterBG(int i) {
        this.viewFooterBg.setBackgroundResource(i);
    }

    protected void onAnimationStart() {
        super.onAnimationStart();
    }

    protected void onAnimationEnd() {
        super.onAnimationEnd();
    }

    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        super.onStateChanged(refreshLayout, refreshState, refreshState2);
        stateChanged(refreshLayout, refreshState2);
    }

    public void stateChanged(RefreshLayout refreshLayout, RefreshState refreshState) {
        refreshLayout = AnonymousClass1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState[refreshState.ordinal()];
        if (refreshLayout == 1) {
            this.lvLoading.startLoading();
        } else if (refreshLayout == 2) {
            this.lvLoading.releaseLoading();
        }
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        return super.onFinish(refreshLayout, z);
    }
}
