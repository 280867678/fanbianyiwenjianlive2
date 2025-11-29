package com.one.tomato.mvp.p080ui.cinema.view;

import android.content.Context;
import android.view.View;
import com.one.tomato.entity.HtmlConfig;
import com.one.tomato.entity.p079db.UserInfo;
import com.one.tomato.mvp.p080ui.cinema.view.LfHtmlActivity;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.utils.DBUtil;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaHomeHeadView$initView$2 */
/* compiled from: CinemaHomeHeadView.kt */
public final class CinemaHomeHeadView$initView$2 implements View.OnClickListener {
    final /* synthetic */ CinemaHomeHeadView this$0;

    CinemaHomeHeadView$initView$2(CinemaHomeHeadView cinemaHomeHeadView) {
        this.this$0 = cinemaHomeHeadView;
    }

    public final void onClick(View view) {
        StringBuilder sb = new StringBuilder();
        sb.append(DBUtil.getSystemParam().lfDomain);
        sb.append("?u=");
        sb.append(DBUtil.getMemberId());
        sb.append("&type=1");
        sb.append("&appid=fq");
        sb.append("&token=");
        sb.append(DBUtil.getToken());
        sb.append("&nickname=");
        UserInfo userInfo = DBUtil.getUserInfo();
        Intrinsics.checkExpressionValueIsNotNull(userInfo, "DBUtil.getUserInfo()");
        sb.append(userInfo.getName());
        sb.append("&avatar=");
        DomainServer instance = DomainServer.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
        sb.append(instance.getTtViewPicture());
        UserInfo userInfo2 = DBUtil.getUserInfo();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "DBUtil.getUserInfo()");
        sb.append(userInfo2.getAvatar());
        String sb2 = sb.toString();
        HtmlConfig htmlConfig = new HtmlConfig();
        htmlConfig.setUrl(sb2);
        htmlConfig.setDynamicTitle(true);
        LfHtmlActivity.Companion companion = LfHtmlActivity.Companion;
        Context context = this.this$0.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        companion.startActivity(context, htmlConfig);
    }
}
