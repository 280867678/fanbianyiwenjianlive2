package com.one.tomato.mvp.p080ui.agent.view;

import android.view.View;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.agent.view.AgentHtmlActivity$initWebView$2 */
/* compiled from: AgentHtmlActivity.kt */
final class AgentHtmlActivity$initWebView$2 implements View.OnClickListener {
    public static final AgentHtmlActivity$initWebView$2 INSTANCE = new AgentHtmlActivity$initWebView$2();

    AgentHtmlActivity$initWebView$2() {
    }

    public final void onClick(View view) {
        StringBuilder sb = new StringBuilder();
        DomainServer instance = DomainServer.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
        sb.append(instance.getH5Url());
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
