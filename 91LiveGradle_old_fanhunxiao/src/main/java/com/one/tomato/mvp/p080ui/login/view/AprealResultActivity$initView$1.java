package com.one.tomato.mvp.p080ui.login.view;

import android.view.View;
import com.one.tomato.entity.ApprealBean;
import com.one.tomato.entity.HtmlConfig;
import com.one.tomato.p083ui.webview.HtmlShowActivity;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.utils.AppUtil;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.login.view.AprealResultActivity$initView$1 */
/* compiled from: AprealResultActivity.kt */
final class AprealResultActivity$initView$1 implements View.OnClickListener {
    final /* synthetic */ AprealResultActivity this$0;

    AprealResultActivity$initView$1(AprealResultActivity aprealResultActivity) {
        this.this$0 = aprealResultActivity;
    }

    public final void onClick(View view) {
        HtmlConfig htmlConfig = new HtmlConfig();
        htmlConfig.setTitle(AppUtil.getString(R.string.login_apreal_account));
        StringBuilder sb = new StringBuilder();
        DomainServer instance = DomainServer.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
        sb.append(instance.getH5Url());
        sb.append("/h5/AccountAppeal");
        sb.append("?isAndroid=1&account=");
        sb.append(this.this$0.account);
        sb.append("&memberId=");
        ApprealBean apprealBean = this.this$0.apprealBean;
        sb.append(apprealBean != null ? Integer.valueOf(apprealBean.getMemberId()) : null);
        htmlConfig.setUrl(sb.toString());
        HtmlShowActivity.startActivity(this.this$0.getMContext(), htmlConfig);
    }
}
