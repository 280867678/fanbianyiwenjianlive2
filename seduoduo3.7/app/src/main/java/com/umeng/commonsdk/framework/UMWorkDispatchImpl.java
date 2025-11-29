package com.umeng.commonsdk.framework;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.ULog;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.framework.c */
/* loaded from: classes2.dex */
public class UMWorkDispatchImpl {

    /* renamed from: a */
    public static HandlerThread f34439a;

    /* renamed from: b */
    public static Handler f34440b;

    /* renamed from: c */
    public static UMNetWorkSender f34441c;

    /* renamed from: d */
    public static Object f34442d = new Object();

    /* renamed from: c */
    public static void m7026c() {
        JSONObject a;
        ULog.m6607a("--->>> delayProcess Enter...");
        UMRTLog.m7104c("MobclickRT", "--->>> delayProcess Enter...");
        Context a2 = UMModuleRegister.m7073a();
        if (a2 != null && UMFrUtils.m7079i(a2)) {
            long d = UMEnvelopeBuild.m7096d(a2);
            UMLogDataProtocol a3 = UMModuleRegister.m7069a("analytics");
            JSONObject jSONObject = null;
            if (a3 != null) {
                try {
                    jSONObject = a3.mo7020a(d);
                    if (jSONObject == null) {
                        UMRTLog.m7104c("MobclickRT", "--->>> analyticsCB.setupReportData() return null");
                        return;
                    }
                } catch (Throwable th) {
                    UMCrashManager.m7016a(a2, th);
                    return;
                }
            }
            if (jSONObject != null && jSONObject.length() > 0) {
                JSONObject jSONObject2 = (JSONObject) jSONObject.opt(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
                JSONObject jSONObject3 = (JSONObject) jSONObject.opt("content");
                if (a2 != null && jSONObject2 != null && jSONObject3 != null && (a = UMEnvelopeBuild.m7099a(a2, jSONObject2, jSONObject3)) != null) {
                    try {
                        if (a.has("exception")) {
                            UMRTLog.m7104c("MobclickRT", "--->>> autoProcess: Build envelope error code: " + a.getInt("exception"));
                        }
                    } catch (Throwable unused) {
                    }
                    UMRTLog.m7104c("MobclickRT", "--->>> autoProcess: removeCacheData ... ");
                    a3.mo7019a(a);
                }
            }
        }
    }

    /* renamed from: d */
    public static synchronized void m7025d() {
        synchronized (UMWorkDispatchImpl.class) {
            ULog.m6607a("--->>> Dispatch: init Enter...");
            if (f34439a == null) {
                f34439a = new HandlerThread("work_thread");
                f34439a.start();
                if (f34440b == null) {
                    f34440b = new Handler(f34439a.getLooper()) { // from class: com.umeng.commonsdk.framework.c.1
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            int i = message.what;
                            if (i != 784) {
                                switch (i) {
                                    case 768:
                                        UMWorkDispatchImpl.m7027b(message);
                                        return;
                                    case 769:
                                    default:
                                        return;
                                    case 770:
                                        UMWorkDispatchImpl.m7026c();
                                        return;
                                }
                            } else {
                                UMWorkDispatchImpl.m7023f();
                            }
                        }
                    };
                }
            }
            ULog.m6607a("--->>> Dispatch: init Exit...");
        }
    }

    /* renamed from: e */
    public static void m7024e() {
        if (f34439a != null) {
            f34439a = null;
        }
        if (f34440b != null) {
            f34440b = null;
        }
        if (f34441c != null) {
            f34441c = null;
        }
    }

    /* renamed from: f */
    public static void m7023f() {
        if (f34441c != null && f34439a != null) {
            UMNetWorkSender.m7049c();
            ULog.m6607a("--->>> handleQuit: Quit dispatch thread.");
            f34439a.quit();
            m7024e();
        }
    }

    /* renamed from: b */
    public static void m7027b(Message message) {
        int i = message.arg1;
        Object obj = message.obj;
        UMLogDataProtocol a = UMModuleRegister.m7069a(UMModuleRegister.m7072a(i));
        if (a != null) {
            ULog.m6607a("--->>> dispatch:handleEvent: call back workEvent with msg type [ 0x" + Integer.toHexString(i) + "]");
            a.mo7018a(obj, i);
        }
    }

    /* renamed from: a */
    public static void m7029a(UMSenderStateNotify uMSenderStateNotify) {
        if (f34441c != null) {
            UMNetWorkSender.m7053a(uMSenderStateNotify);
        }
    }

    /* renamed from: a */
    public static void m7031a(Context context, int i, UMLogDataProtocol uMLogDataProtocol, Object obj) {
        if (context == null || uMLogDataProtocol == null) {
            ULog.m6607a("--->>> Context or UMLogDataProtocol parameter cannot be null!");
            return;
        }
        UMModuleRegister.m7070a(context.getApplicationContext());
        if (UMModuleRegister.m7071a(i, uMLogDataProtocol)) {
            if (f34439a == null || f34440b == null) {
                m7025d();
            }
            try {
                if (f34440b != null) {
                    if (UMGlobalContext.m6794b().m6793b(context)) {
                        synchronized (f34442d) {
                            if (f34441c == null) {
                                UMFrUtils.m7078j(context);
                                f34441c = new UMNetWorkSender(context, f34440b);
                            }
                        }
                    }
                    Message obtainMessage = f34440b.obtainMessage();
                    obtainMessage.what = 768;
                    obtainMessage.arg1 = i;
                    obtainMessage.obj = obj;
                    f34440b.sendMessage(obtainMessage);
                }
            } catch (Throwable th) {
                UMCrashManager.m7016a(UMModuleRegister.m7073a(), th);
            }
        }
    }

    /* renamed from: a */
    public static void m7032a(long j) {
        Handler handler = f34440b;
        if (handler == null) {
            return;
        }
        if (handler.hasMessages(770)) {
            UMRTLog.m7104c("MobclickRT", "--->>> MSG_DELAY_PROCESS has exist. do nothing.");
            return;
        }
        UMRTLog.m7104c("MobclickRT", "--->>> MSG_DELAY_PROCESS not exist. send it.");
        Message obtainMessage = f34440b.obtainMessage();
        obtainMessage.what = 770;
        f34440b.sendMessageDelayed(obtainMessage, j);
    }

    /* renamed from: a */
    public static synchronized boolean m7033a(int i) {
        synchronized (UMWorkDispatchImpl.class) {
            if (f34440b == null) {
                return false;
            }
            return f34440b.hasMessages(i);
        }
    }
}
