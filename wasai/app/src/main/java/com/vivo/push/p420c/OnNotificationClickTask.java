package com.vivo.push.p420c;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.text.TextUtils;
import cn.jpush.android.local.JPushConstants;
import com.vivo.push.PushClientManager;
import com.vivo.push.PushCommand;
import com.vivo.push.p419b.OnNotificationClickReceiveCommand;
import com.vivo.push.p419b.ReporterCommand;
import com.vivo.push.p423f.InsideNotificationItem;
import com.vivo.push.p423f.UPSNotificationMessage;
import com.vivo.push.p424g.C4596ad;
import com.vivo.push.p424g.C4598s;
import com.vivo.push.p424g.MessageConvertUtil;
import com.vivo.push.p424g.NotifyAdapterUtil;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.vivo.push.c.ab */
/* loaded from: classes2.dex */
final class OnNotificationClickTask extends OnReceiveTask {
    /* JADX INFO: Access modifiers changed from: package-private */
    public OnNotificationClickTask(PushCommand mVar) {
        super(mVar);
    }

    @Override // com.vivo.push.PushClientTask
    /* renamed from: a */
    protected final void mo5073a(PushCommand mVar) {
        OnNotificationClickReceiveCommand lVar = (OnNotificationClickReceiveCommand) mVar;
        InsideNotificationItem c = lVar.m5378c();
        if (c == null) {
            C4598s.m5122d("OnNotificationClickTask", "current notification item is null");
            return;
        }
        UPSNotificationMessage a = MessageConvertUtil.m5120a(c);
        boolean equals = this.f19297b.getPackageName().equals(lVar.m5379a());
        if (equals) {
            NotifyAdapterUtil.m5201a(this.f19297b);
        }
        if (equals) {
            ReporterCommand tVar = new ReporterCommand(1030L);
            HashMap<String, String> hashMap = new HashMap<>();
            hashMap.put("type", "2");
            hashMap.put("messageID", String.valueOf(lVar.m5377n_()));
            hashMap.put("platform", this.f19297b.getPackageName());
            String b = C4596ad.m5211b(this.f19297b, this.f19297b.getPackageName());
            if (!TextUtils.isEmpty(b)) {
                hashMap.put("remoteAppId", b);
            }
            tVar.m5364a(hashMap);
            PushClientManager.m5098a().m5095a(tVar);
            C4598s.m5122d("OnNotificationClickTask", "notification is clicked by skip type[" + a.m5248q() + "]");
            boolean z = true;
            switch (a.m5248q()) {
                case 1:
                    new Thread(new RunnableC4581ac(this, this.f19297b, a.m5244u())).start();
                    return;
                case 2:
                    String p = a.m5249p();
                    if (!p.startsWith(JPushConstants.HTTP_PRE) && !p.startsWith(JPushConstants.HTTPS_PRE)) {
                        z = false;
                    }
                    if (z) {
                        Uri parse = Uri.parse(p);
                        Intent intent = new Intent("android.intent.action.VIEW", parse);
                        intent.setFlags(268435456);
                        m5360b(intent, a.m5244u());
                        try {
                            this.f19297b.startActivity(intent);
                            return;
                        } catch (Exception unused) {
                            C4598s.m5133a("OnNotificationClickTask", "startActivity error : ".concat(String.valueOf(parse)));
                            return;
                        }
                    } else {
                        C4598s.m5133a("OnNotificationClickTask", "url not legal");
                        return;
                    }
                case 3:
                case 4:
                    String p2 = a.m5249p();
                    try {
                        Intent parseUri = Intent.parseUri(p2, 1);
                        String str = parseUri.getPackage();
                        if (TextUtils.isEmpty(str) || this.f19297b.getPackageName().equals(str)) {
                            String packageName = parseUri.getComponent() == null ? null : parseUri.getComponent().getPackageName();
                            if (TextUtils.isEmpty(packageName) || this.f19297b.getPackageName().equals(packageName)) {
                                parseUri.setSelector(null);
                                parseUri.setPackage(this.f19297b.getPackageName());
                                parseUri.addFlags(335544320);
                                m5360b(parseUri, a.m5244u());
                                ActivityInfo resolveActivityInfo = parseUri.resolveActivityInfo(this.f19297b.getPackageManager(), 65536);
                                if (resolveActivityInfo == null || resolveActivityInfo.exported) {
                                    this.f19297b.startActivity(parseUri);
                                    return;
                                }
                                C4598s.m5133a("OnNotificationClickTask", "activity is not exported : " + resolveActivityInfo.toString());
                                return;
                            }
                            C4598s.m5133a("OnNotificationClickTask", "open activity component error : local pkgName is " + this.f19297b.getPackageName() + "; but remote pkgName is " + parseUri.getPackage());
                            return;
                        }
                        C4598s.m5133a("OnNotificationClickTask", "open activity error : local pkgName is " + this.f19297b.getPackageName() + "; but remote pkgName is " + parseUri.getPackage());
                        return;
                    } catch (Exception e) {
                        C4598s.m5132a("OnNotificationClickTask", "open activity error : ".concat(String.valueOf(p2)), e);
                        return;
                    }
                default:
                    C4598s.m5133a("OnNotificationClickTask", "illegitmacy skip type error : " + a.m5248q());
                    return;
            }
        } else {
            C4598s.m5133a("OnNotificationClickTask", "notify is " + a + " ; isMatch is " + equals);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static Intent m5360b(Intent intent, Map<String, String> map) {
        if (map == null || map.entrySet() == null) {
            return intent;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!(entry == null || entry.getKey() == null)) {
                intent.putExtra(entry.getKey(), entry.getValue());
            }
        }
        return intent;
    }
}
