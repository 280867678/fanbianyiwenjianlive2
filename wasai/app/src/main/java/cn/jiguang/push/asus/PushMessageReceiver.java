package cn.jiguang.push.asus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import cn.jpush.android.p143c.C1349a;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public abstract class PushMessageReceiver extends BroadcastReceiver {

    /* renamed from: a */
    private static ExecutorService f6289a;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
        if (r12.equals("ups.turnOn") != false) goto L_0x00a6;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m19065a(android.content.Context r11, java.lang.String r12, long r13, org.json.JSONObject r15) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.push.asus.PushMessageReceiver.m19065a(android.content.Context, java.lang.String, long, org.json.JSONObject):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m19067a(android.content.Context r8, long r9, java.lang.String r11, java.lang.String r12) {
        /*
            r7 = this;
            java.lang.String r0 = "PushMessageReceiver"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "receive cmd:"
            r1.<init>(r2)
            r1.append(r11)
            java.lang.String r2 = ",rid:"
            r1.append(r2)
            r1.append(r9)
            java.lang.String r2 = ",content:"
            r1.append(r2)
            r1.append(r12)
            java.lang.String r1 = r1.toString()
            cn.jpush.android.p149i.C1386b.m18315a(r0, r1)
            boolean r0 = android.text.TextUtils.isEmpty(r12)
            if (r0 != 0) goto L_0x0033
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: JSONException -> 0x002f
            r0.<init>(r12)     // Catch: JSONException -> 0x002f
            goto L_0x0034
        L_0x002f:
            r12 = move-exception
            r12.printStackTrace()
        L_0x0033:
            r0 = 0
        L_0x0034:
            r6 = r0
            if (r6 != 0) goto L_0x003f
            java.lang.String r8 = "PushMessageReceiver"
            java.lang.String r9 = "handle json null"
            cn.jpush.android.p149i.C1386b.m18309g(r8, r9)
            return
        L_0x003f:
            r1 = r7
            r2 = r8
            r3 = r11
            r4 = r9
            r1.m19065a(r2, r3, r4, r6)     // Catch: Throwable -> 0x0047
            return
        L_0x0047:
            r8 = move-exception
            r8.printStackTrace()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.push.asus.PushMessageReceiver.m19067a(android.content.Context, long, java.lang.String, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m19066a(Context context, Intent intent) {
        if ("com.ups.push.PUSH_RESPONSE".equals(intent.getAction())) {
            m19067a(context, intent.getLongExtra("message_rid", -1L), intent.getStringExtra("message_cmd"), intent.getStringExtra("message_content"));
        }
    }

    /* renamed from: a */
    public abstract void mo18559a(Context context, C1349a aVar);

    /* renamed from: a */
    public abstract void mo18558a(Context context, String str);

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (f6289a == null) {
            f6289a = Executors.newSingleThreadExecutor();
        }
        f6289a.execute(new RunnableC1238a(this, context, intent));
    }
}
