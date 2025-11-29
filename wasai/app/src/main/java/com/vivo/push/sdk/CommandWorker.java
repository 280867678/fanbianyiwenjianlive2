package com.vivo.push.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Message;
import android.text.TextUtils;
import com.vivo.push.Worker;
import com.vivo.push.p424g.AESParseManager;
import com.vivo.push.p424g.C4598s;
import com.vivo.push.p424g.ContextDelegate;
import com.vivo.push.p424g.PushPackageUtils;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.vivo.push.sdk.b */
/* loaded from: classes2.dex */
public final class CommandWorker extends Worker {

    /* renamed from: c */
    private static CommandWorker f19317c;

    /* renamed from: e */
    private static final List<Integer> f19318e = Arrays.asList(3);

    /* renamed from: d */
    private String f19319d;

    /* renamed from: f */
    private String f19320f = "";

    /* renamed from: g */
    private long f19321g;

    private CommandWorker() {
    }

    /* renamed from: a */
    public static synchronized CommandWorker m5043a() {
        CommandWorker bVar;
        synchronized (CommandWorker.class) {
            if (f19317c == null) {
                f19317c = new CommandWorker();
            }
            bVar = f19317c;
        }
        return bVar;
    }

    /* renamed from: b */
    public final void m5039b() {
        this.f19319d = null;
    }

    /* renamed from: a */
    public final void m5040a(String str) {
        this.f19320f = str;
    }

    /* renamed from: a */
    public final void m5041a(Intent intent) {
        if (intent == null || this.f19308a == null) {
            C4598s.m5122d("CommandWorker", " sendMessage error: intent : " + intent + ", mContext: " + this.f19308a);
            return;
        }
        Message obtain = Message.obtain();
        obtain.obj = intent;
        m5058a(obtain);
    }

    @Override // com.vivo.push.Worker
    /* renamed from: b */
    public final void mo5037b(Message message) {
        String stringExtra;
        Intent intent = (Intent) message.obj;
        if (intent == null || this.f19308a == null) {
            C4598s.m5122d("CommandWorker", " handleMessage error: intent : " + intent + ", mContext: " + this.f19308a);
        } else if (TextUtils.isEmpty(this.f19320f) || !this.f19320f.contains("CommandService") || m5038b(intent)) {
            String packageName = this.f19308a.getPackageName();
            try {
                stringExtra = intent.getStringExtra("command_type");
            } catch (Exception e) {
                C4598s.m5131a("CommandWorker", e);
            }
            if (!TextUtils.isEmpty(stringExtra) && stringExtra.equals("reflect_receiver")) {
                int intExtra = intent.getIntExtra("command", -1);
                if (intExtra < 0) {
                    intExtra = intent.getIntExtra("method", -1);
                }
                if (!f19318e.contains(Integer.valueOf(intExtra)) || !PushPackageUtils.m5111b(this.f19308a, packageName) || PushPackageUtils.m5110c(this.f19308a)) {
                    String action = intent.getAction();
                    if (TextUtils.isEmpty(this.f19319d)) {
                        this.f19319d = m5042a(this.f19308a, packageName, action);
                        if (TextUtils.isEmpty(this.f19319d)) {
                            C4598s.m5122d("CommandWorker", " reflectReceiver error: receiver for: " + action + " not found, package: " + packageName);
                            intent.setPackage(packageName);
                            this.f19308a.sendBroadcast(intent);
                            return;
                        }
                    }
                    try {
                        Class<?> cls = Class.forName(this.f19319d);
                        Object newInstance = cls.getConstructor(new Class[0]).newInstance(new Object[0]);
                        Method method = cls.getMethod("onReceive", Context.class, Intent.class);
                        intent.setClassName(packageName, this.f19319d);
                        method.invoke(newInstance, ContextDelegate.m5205a(this.f19308a).getApplicationContext(), intent);
                        return;
                    } catch (Exception e2) {
                        C4598s.m5125b("CommandWorker", "reflect e: ", e2);
                        return;
                    }
                } else {
                    C4598s.m5133a("CommandWorker", "METHOD_ON_MESSAGE is not support");
                    return;
                }
            }
            C4598s.m5133a("CommandWorker", "commandTypeStr is not satisfy == ".concat(String.valueOf(stringExtra)));
        } else {
            C4598s.m5133a("CommandWorker", " !checkIntentIsSecurity(intent)");
        }
    }

    /* renamed from: a */
    private static String m5042a(Context context, String str, String str2) {
        List<ResolveInfo> queryBroadcastReceivers;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        Intent intent = new Intent(str2);
        intent.setPackage(str);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 64)) == null || queryBroadcastReceivers.size() <= 0) {
                return null;
            }
            return queryBroadcastReceivers.get(0).activityInfo.name;
        } catch (Exception e) {
            C4598s.m5133a("CommandWorker", "error  " + e.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    private boolean m5038b(Intent intent) {
        if (intent == null) {
            return false;
        }
        PackageManager packageManager = this.f19308a.getPackageManager();
        if (this.f19321g <= 0) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo("com.vivo.pushservice", 0);
                if (packageInfo != null) {
                    this.f19321g = packageInfo.versionCode;
                    C4598s.m5133a("CommandWorker", "push service version:" + this.f19321g);
                }
            } catch (Exception e) {
                C4598s.m5133a("CommandWorker", "getPackageInfo exception:" + e.getMessage());
            }
        }
        if (this.f19321g < 4040000) {
            return true;
        }
        String stringExtra = intent.getStringExtra("security_avoid_pull");
        if (TextUtils.isEmpty(stringExtra)) {
            C4598s.m5133a("CommandWorker", "checkIntentIsSecurityTextUtils.isEmpty");
            return false;
        }
        try {
            String b = AESParseManager.m5188a(this.f19308a).m5185b(stringExtra);
            if ("com.vivo.pushservice".equals(b)) {
                return true;
            }
            C4598s.m5133a("CommandWorker", "!decrypt.equals, so decrypt == ".concat(String.valueOf(b)));
            return false;
        } catch (Exception e2) {
            C4598s.m5133a("CommandWorker", "checkIntentIsSecurity Exception: " + e2.getMessage());
            return false;
        }
    }
}
