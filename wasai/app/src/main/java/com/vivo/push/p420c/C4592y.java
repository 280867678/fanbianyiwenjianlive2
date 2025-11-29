package com.vivo.push.p420c;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.vivo.push.PushClientManager;
import com.vivo.push.PushClientThread;
import com.vivo.push.PushCommand;
import com.vivo.push.p419b.MsgArriveCommand;
import com.vivo.push.p419b.OnNotifyArrivedReceiveCommand;
import com.vivo.push.p419b.ReporterCommand;
import com.vivo.push.p421d.ClientConfigManagerImpl;
import com.vivo.push.p423f.InsideNotificationItem;
import com.vivo.push.p424g.C4596ad;
import com.vivo.push.p424g.C4598s;
import com.vivo.push.p424g.ClientReportUtil;
import com.vivo.push.p424g.PushPackageUtils;
import java.util.HashMap;

/* compiled from: OnNotificationArrivedReceiveTask.java */
/* renamed from: com.vivo.push.c.y */
/* loaded from: classes2.dex */
public final class C4592y extends OnReceiveTask {

    /* compiled from: OnNotificationArrivedReceiveTask.java */
    /* renamed from: com.vivo.push.c.y$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4593a {
        /* renamed from: a */
        void mo5329a();

        /* renamed from: b */
        void mo5328b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4592y(PushCommand mVar) {
        super(mVar);
    }

    @Override // com.vivo.push.PushClientTask
    /* renamed from: a */
    protected final void mo5073a(PushCommand mVar) {
        if (mVar == null) {
            C4598s.m5133a("OnNotificationArrivedTask", "command is null");
            return;
        }
        boolean a = ClientConfigManagerImpl.m5316a(this.f19297b).m5318a();
        OnNotifyArrivedReceiveCommand mVar2 = (OnNotifyArrivedReceiveCommand) mVar;
        if (!PushPackageUtils.m5109c(this.f19297b, this.f19297b.getPackageName())) {
            ReporterCommand tVar = new ReporterCommand(2101L);
            HashMap<String, String> hashMap = new HashMap<>();
            hashMap.put("messageID", String.valueOf(mVar2.m5368c()));
            String b = C4596ad.m5211b(this.f19297b, this.f19297b.getPackageName());
            if (!TextUtils.isEmpty(b)) {
                hashMap.put("remoteAppId", b);
            }
            tVar.m5364a(hashMap);
            PushClientManager.m5098a().m5095a(tVar);
            return;
        }
        PushClientManager.m5098a().m5095a(new MsgArriveCommand(String.valueOf(mVar2.m5368c())));
        C4598s.m5122d("OnNotificationArrivedTask", "PushMessageReceiver " + this.f19297b.getPackageName() + " isEnablePush :" + a);
        if (!a) {
            ReporterCommand tVar2 = new ReporterCommand(1020L);
            HashMap<String, String> hashMap2 = new HashMap<>();
            hashMap2.put("messageID", String.valueOf(mVar2.m5368c()));
            String b2 = C4596ad.m5211b(this.f19297b, this.f19297b.getPackageName());
            if (!TextUtils.isEmpty(b2)) {
                hashMap2.put("remoteAppId", b2);
            }
            tVar2.m5364a(hashMap2);
            PushClientManager.m5098a().m5095a(tVar2);
        } else if (!PushClientManager.m5098a().m5082e() || m5358a(C4596ad.m5208c(this.f19297b), mVar2.m5375o_(), mVar2.m5367f())) {
            if (Build.VERSION.SDK_INT >= 24) {
                NotificationManager notificationManager = (NotificationManager) this.f19297b.getSystemService("notification");
                if (notificationManager != null && !notificationManager.areNotificationsEnabled()) {
                    C4598s.m5126b("OnNotificationArrivedTask", "pkg name : " + this.f19297b.getPackageName() + " notify switch is false");
                    C4598s.m5127b(this.f19297b, "通知开关关闭，导致通知无法展示，请到设置页打开应用通知开关");
                    ReporterCommand tVar3 = new ReporterCommand(2104L);
                    HashMap<String, String> hashMap3 = new HashMap<>();
                    hashMap3.put("messageID", String.valueOf(mVar2.m5368c()));
                    String b3 = C4596ad.m5211b(this.f19297b, this.f19297b.getPackageName());
                    if (!TextUtils.isEmpty(b3)) {
                        hashMap3.put("remoteAppId", b3);
                    }
                    tVar3.m5364a(hashMap3);
                    PushClientManager.m5098a().m5095a(tVar3);
                    return;
                } else if (Build.VERSION.SDK_INT >= 26 && notificationManager != null) {
                    try {
                        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("vivo_push_channel");
                        if (notificationChannel != null && notificationChannel.getImportance() == 0) {
                            C4598s.m5126b("OnNotificationArrivedTask", "pkg name : " + this.f19297b.getPackageName() + " notify channel switch is false");
                            C4598s.m5127b(this.f19297b, "通知通道开关关闭，导致通知无法展示，请到设置页打开应用通知开关");
                            HashMap hashMap4 = new HashMap();
                            hashMap4.put("messageID", String.valueOf(mVar2.m5368c()));
                            String b4 = C4596ad.m5211b(this.f19297b, this.f19297b.getPackageName());
                            if (!TextUtils.isEmpty(b4)) {
                                hashMap4.put("remoteAppId", b4);
                            }
                            ClientReportUtil.m5171a(2121L, hashMap4);
                            return;
                        }
                    } catch (Exception unused) {
                        C4598s.m5126b("OnNotificationArrivedTask", "判断通知通道出现系统错误");
                    }
                }
            }
            InsideNotificationItem a2 = mVar2.m5376a();
            if (a2 != null) {
                int i = a2.m5256i();
                String h = a2.m5257h();
                C4598s.m5122d("OnNotificationArrivedTask", "tragetType is " + i + " ; target is " + h);
                PushClientThread.m5071a(new RunnableC4594z(this, a2, mVar2));
                return;
            }
            C4598s.m5133a("OnNotificationArrivedTask", "notify is null");
            Context context = this.f19297b;
            C4598s.m5124c(context, "通知内容为空，" + mVar2.m5368c());
            ClientReportUtil.m5170a(this.f19297b, mVar2.m5368c(), 1027L);
        } else {
            ReporterCommand tVar4 = new ReporterCommand(1021L);
            HashMap<String, String> hashMap5 = new HashMap<>();
            hashMap5.put("messageID", String.valueOf(mVar2.m5368c()));
            String b5 = C4596ad.m5211b(this.f19297b, this.f19297b.getPackageName());
            if (!TextUtils.isEmpty(b5)) {
                hashMap5.put("remoteAppId", b5);
            }
            tVar4.m5364a(hashMap5);
            PushClientManager.m5098a().m5095a(tVar4);
        }
    }
}
