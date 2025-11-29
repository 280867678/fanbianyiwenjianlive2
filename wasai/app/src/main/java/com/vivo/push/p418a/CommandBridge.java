package com.vivo.push.p418a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.vivo.push.BundleWapper;
import com.vivo.push.IPCManager;
import com.vivo.push.PushCommand;
import com.vivo.push.p424g.AESParseManager;
import com.vivo.push.p424g.C4598s;
import com.vivo.push.p424g.PushPackageUtils;
import java.util.List;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: com.vivo.push.a.a */
/* loaded from: classes2.dex */
public final class CommandBridge {
    /* renamed from: a */
    public static void m5397a(Context context, String str, PushCommand mVar) {
        boolean b = mVar.mo5067b();
        IPCManager a = IPCManager.m5290a(context, b ? "com.vivo.vms.upstageservice" : "com.vivo.vms.aidlservice");
        boolean a2 = a.m5292a();
        if (TextUtils.isEmpty(mVar.m5062g())) {
            mVar.m5064b(context.getPackageName());
        }
        if (a2 && !"com.vivo.pushservice".equals(context.getPackageName())) {
            BundleWapper dVar = new BundleWapper(mVar.m5062g(), str, new Bundle());
            mVar.m5065b(dVar);
            if (!a.m5289a(dVar.m5327a())) {
                C4598s.m5126b("CommandBridge", "send command error by aidl");
                C4598s.m5124c(context, "send command error by aidl");
            } else {
                return;
            }
        }
        Intent intent = new Intent("com.vivo.pushservice.action.METHOD");
        intent.setPackage(str);
        intent.setClassName(str, b ? "com.vivo.push.sdk.service.UpstageService" : "com.vivo.push.sdk.service.PushService");
        mVar.m5069a(intent);
        try {
            m5399a(context, intent);
        } catch (Exception e) {
            C4598s.m5132a("CommandBridge", "CommandBridge startService exception: ", e);
        }
    }

    /* renamed from: a */
    private static void m5399a(Context context, Intent intent) throws Exception {
        if (context != null) {
            try {
                context.startService(intent);
            } catch (Exception e) {
                C4598s.m5132a("CommandBridge", "start service error", e);
                intent.setComponent(null);
                context.sendBroadcast(intent);
            }
        } else {
            C4598s.m5122d("CommandBridge", "enter startService context is null");
            throw new Exception("context is null");
        }
    }

    /* renamed from: a */
    public static void m5398a(Context context, PushCommand mVar, String str) {
        try {
            boolean c = PushPackageUtils.m5109c(context, str);
            String str2 = c ? "com.vivo.pushservice.action.RECEIVE" : "com.vivo.pushclient.action.RECEIVE";
            if (TextUtils.isEmpty(str)) {
                C4598s.m5124c(context, "消息接受者包名为空！");
                throw new Exception("消息接受者包名为空！");
            } else if (c || m5396a(context, str2, str)) {
                if (TextUtils.isEmpty(mVar.m5062g())) {
                    mVar.m5064b(context.getPackageName());
                }
                Intent intent = new Intent();
                intent.setFlags(NTLMConstants.FLAG_UNIDENTIFIED_4);
                if (!TextUtils.isEmpty(str2)) {
                    intent.setAction(str2);
                }
                intent.setPackage(str);
                intent.setClassName(str, c ? "com.vivo.push.sdk.service.CommandService" : "com.vivo.push.sdk.service.CommandClientService");
                intent.putExtra("security_avoid_pull", AESParseManager.m5188a(context).m5187a("com.vivo.pushservice"));
                mVar.m5066b(intent);
                intent.putExtra("command_type", "reflect_receiver");
                m5399a(context, intent);
            }
        } catch (Exception e) {
            C4598s.m5132a("CommandBridge", "CommandBridge sendCommandToClient exception", e);
        }
    }

    /* renamed from: a */
    private static boolean m5396a(Context context, String str, String str2) {
        Intent intent = new Intent(str);
        intent.setPackage(str2);
        try {
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 576);
            if (queryBroadcastReceivers != null && queryBroadcastReceivers.size() > 0) {
                return true;
            }
            C4598s.m5126b("CommandBridge", "action check error：action>>" + str + ";pkgname>>" + str2);
            return false;
        } catch (Exception unused) {
            C4598s.m5126b("CommandBridge", "queryBroadcastReceivers error");
            return false;
        }
    }
}
