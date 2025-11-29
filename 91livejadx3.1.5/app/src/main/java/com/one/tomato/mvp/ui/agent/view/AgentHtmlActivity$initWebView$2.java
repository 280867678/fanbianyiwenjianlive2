package com.one.tomato.mvp.ui.agent.view;

import android.view.View;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AgentHtmlActivity.kt */
/* loaded from: classes3.dex */
final class AgentHtmlActivity$initWebView$2 implements View.OnClickListener {
    public static final AgentHtmlActivity$initWebView$2 INSTANCE = new AgentHtmlActivity$initWebView$2();

    AgentHtmlActivity$initWebView$2() {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        StringBuilder sb = new StringBuilder();
        DomainServer domainServer = DomainServer.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(domainServer, "DomainServer.getInstance()");
        sb.append(domainServer.getH5Url());
        sb.append("/h5/ProxyShare");
        sb.append("/");
        sb.append(DBUtil.getUserInfo().getInviteCode());
        sb.append('/');
        BaseApplication baseApplication = BaseApplication.instance;
        Intrinsics.checkExpressionValueIsNotNull(baseApplication, "BaseApplication.instance");
        sb.append(baseApplication.getApkChannelId());
        AppUtil.copyShareText(sb.toString(), "代理推广链接复制成功");
    }
}
