package cn.jiguang.p094b;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p116f.C1180a;
import org.json.JSONObject;

/* renamed from: cn.jiguang.b.f */
/* loaded from: classes.dex */
public class C1011f {

    /* renamed from: a */
    private static boolean f5528a = false;

    /* renamed from: b */
    private static Handler f5529b;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jiguang.b.f$a */
    /* loaded from: classes.dex */
    public static class HandlerC1013a extends Handler {

        /* renamed from: a */
        private Context f5530a;

        public HandlerC1013a(Context context) {
            super(Looper.getMainLooper());
            this.f5530a = context.getApplicationContext();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            try {
                if (1 == message.what) {
                    C1011f.m20481c(this.f5530a);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m20483a(Context context) {
        boolean equals;
        synchronized (C1011f.class) {
            try {
                equals = context.getPackageName().equals(C1180a.m19505a(context));
                C1037c.m20344c("ScreenRegister", "registerReceiver isCurProcess:" + equals);
            } catch (Throwable unused) {
            }
            if (equals) {
                if (!f5528a) {
                    f5528a = true;
                    f5529b = new HandlerC1013a(context);
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.SCREEN_OFF");
                    intentFilter.addAction("android.intent.action.USER_PRESENT");
                    context.getApplicationContext().registerReceiver(new BroadcastReceiver() { // from class: cn.jiguang.b.f.1
                        @Override // android.content.BroadcastReceiver
                        public void onReceive(Context context2, Intent intent) {
                            if (intent != null) {
                                try {
                                    String action = intent.getAction();
                                    C1037c.m20344c("ScreenRegister", "onReceive Action:" + action);
                                    if (C1011f.f5529b != null) {
                                        C1011f.f5529b.removeMessages(1);
                                        C1011f.f5529b.sendEmptyMessageDelayed(1, 2000L);
                                    }
                                } catch (Throwable unused2) {
                                }
                            }
                        }
                    }, intentFilter);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m20481c(Context context) {
        boolean isScreenOn = ((PowerManager) context.getSystemService("power")).isScreenOn();
        C1037c.m20344c("ScreenRegister", "onReceive isScreenOn:" + isScreenOn);
        boolean inKeyguardRestrictedInputMode = ((KeyguardManager) context.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        C1037c.m20344c("ScreenRegister", "onReceive flag:" + inKeyguardRestrictedInputMode);
        boolean z = isScreenOn && !inKeyguardRestrictedInputMode;
        StringBuilder sb = new StringBuilder();
        sb.append("onReceive status:");
        sb.append(z ? "开" : "锁");
        C1037c.m20344c("ScreenRegister", sb.toString());
        JSONObject jSONObject = new JSONObject();
        JSONObject a = C1170a.m19593a(context, jSONObject, "sc_status");
        jSONObject.put("status", z);
        C1037c.m20344c("ScreenRegister", "onReceive jsonObject:" + a);
        C1170a.m19595a(context, a);
    }
}
