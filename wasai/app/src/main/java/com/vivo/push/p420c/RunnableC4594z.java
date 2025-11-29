package com.vivo.push.p420c;

import android.content.Context;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.vivo.push.p419b.OnNotifyArrivedReceiveCommand;
import com.vivo.push.p423f.InsideNotificationItem;
import com.vivo.push.p424g.C4596ad;
import com.vivo.push.p424g.C4598s;
import com.vivo.push.p424g.ClientReportUtil;
import com.vivo.push.p424g.ImageDownTask;
import com.vivo.push.p424g.MessageConvertUtil;
import com.vivo.push.p424g.NetUtils;
import com.vivo.push.sdk.PushMessageCallback;
import java.util.HashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OnNotificationArrivedReceiveTask.java */
/* renamed from: com.vivo.push.c.z */
/* loaded from: classes2.dex */
public final class RunnableC4594z implements Runnable {

    /* renamed from: a */
    final /* synthetic */ InsideNotificationItem f19128a;

    /* renamed from: b */
    final /* synthetic */ OnNotifyArrivedReceiveCommand f19129b;

    /* renamed from: c */
    final /* synthetic */ C4592y f19130c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4594z(C4592y yVar, InsideNotificationItem aVar, OnNotifyArrivedReceiveCommand mVar) {
        this.f19130c = yVar;
        this.f19128a = aVar;
        this.f19129b = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        Context context2;
        Context context3;
        Context context4;
        Context context5;
        Context context6;
        char c;
        Context context7;
        Context context8;
        Context context9;
        Context context10;
        PushMessageCallback aVar = this.f19130c.f19096a;
        context = this.f19130c.f19297b;
        if (aVar.m5052a(context, MessageConvertUtil.m5120a(this.f19128a))) {
            StringBuilder sb = new StringBuilder("pkg name : ");
            context7 = this.f19130c.f19297b;
            sb.append(context7.getPackageName());
            sb.append(" 应用主动拦截通知");
            C4598s.m5126b("OnNotificationArrivedTask", sb.toString());
            context8 = this.f19130c.f19297b;
            C4598s.m5127b(context8, "应用主动拦截通知，导致通知无法展示，如需打开请在onNotificationMessageArrived中返回false");
            HashMap hashMap = new HashMap();
            hashMap.put("messageID", String.valueOf(this.f19129b.m5368c()));
            context9 = this.f19130c.f19297b;
            context10 = this.f19130c.f19297b;
            String b = C4596ad.m5211b(context9, context10.getPackageName());
            if (!TextUtils.isEmpty(b)) {
                hashMap.put("remoteAppId", b);
            }
            ClientReportUtil.m5171a(2120L, hashMap);
            return;
        }
        context2 = this.f19130c.f19297b;
        InsideNotificationItem aVar2 = this.f19128a;
        long c2 = this.f19129b.m5368c();
        PushMessageCallback aVar3 = this.f19130c.f19096a;
        context3 = this.f19130c.f19297b;
        ImageDownTask pVar = new ImageDownTask(context2, aVar2, c2, aVar3.m5056a(context3), new OnNotificationArrivedReceiveTask(this));
        boolean c3 = this.f19128a.m5275c();
        String n = this.f19128a.m5251n();
        if (TextUtils.isEmpty(n)) {
            n = this.f19128a.m5254k();
        }
        if (!TextUtils.isEmpty(n)) {
            C4598s.m5123c("OnNotificationArrivedTask", "showCode=".concat(String.valueOf(c3)));
            if (!c3) {
                context5 = this.f19130c.f19297b;
                C4598s.m5134a(context5, "mobile net unshow");
                context6 = this.f19130c.f19297b;
                NetworkInfo a = NetUtils.m5118a(context6);
                if (a == null) {
                    c = 0;
                } else if (a.getState() != NetworkInfo.State.CONNECTED) {
                    c = 0;
                } else {
                    int type = a.getType();
                    c = type == 1 ? (char) 2 : type == 0 ? (char) 1 : (char) 3;
                }
                if (c == 1) {
                    n = null;
                    this.f19128a.m5246s();
                    this.f19128a.m5245t();
                }
            } else {
                context4 = this.f19130c.f19297b;
                C4598s.m5134a(context4, "mobile net show");
            }
        }
        pVar.execute(this.f19128a.m5253l(), n);
    }
}
