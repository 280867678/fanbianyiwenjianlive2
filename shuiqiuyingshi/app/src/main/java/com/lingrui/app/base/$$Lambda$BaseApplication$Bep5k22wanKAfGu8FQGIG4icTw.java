package com.lingrui.app.base;

import android.content.Context;
import com.scwang.smartrefresh.layout.api.DefaultRefreshFooterCreator;
import com.scwang.smartrefresh.layout.api.RefreshFooter;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;

/* compiled from: lambda */
/* renamed from: com.lingrui.app.base.-$$Lambda$BaseApplication$Bep5k22wanKAfGu8FQGIG-4icTw  reason: invalid class name */
/* loaded from: classes6.dex */
public final /* synthetic */ class $$Lambda$BaseApplication$Bep5k22wanKAfGu8FQGIG4icTw implements DefaultRefreshFooterCreator {
    public static final /* synthetic */ $$Lambda$BaseApplication$Bep5k22wanKAfGu8FQGIG4icTw INSTANCE = new $$Lambda$BaseApplication$Bep5k22wanKAfGu8FQGIG4icTw();

    private /* synthetic */ $$Lambda$BaseApplication$Bep5k22wanKAfGu8FQGIG4icTw() {
    }

    @Override // com.scwang.smartrefresh.layout.api.DefaultRefreshFooterCreator
    public final RefreshFooter createRefreshFooter(Context context, RefreshLayout refreshLayout) {
        RefreshFooter drawableSize;
        drawableSize = new ClassicsFooter(context).setDrawableSize(20.0f);
        return drawableSize;
    }
}
