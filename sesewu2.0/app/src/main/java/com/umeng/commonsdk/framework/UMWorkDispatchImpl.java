package com.umeng.commonsdk.framework;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.ULog;
import org.json.JSONObject;
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.framework.c */
/* loaded from: classes.dex */
public class UMWorkDispatchImpl {

    /* renamed from: a */
    public static final String f4051a = "content";

    /* renamed from: b */
    public static final String f4052b = "header";

    /* renamed from: c */
    public static final String f4053c = "exception";

    /* renamed from: d */
    private static HandlerThread f4054d = null;

    /* renamed from: e */
    private static Handler f4055e = null;

    /* renamed from: f */
    private static UMNetWorkSender f4056f = null;

    /* renamed from: g */
    private static Object f4057g = new Object();

    /* renamed from: h */
    private static final int f4058h = 768;

    /* renamed from: i */
    private static final int f4059i = 769;

    /* renamed from: j */
    private static final int f4060j = 770;

    /* renamed from: k */
    private static final int f4061k = 784;

    private UMWorkDispatchImpl() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m10937d() {
        JSONObject buildEnvelopeWithExtHeader;
        ULog.m10340d("--->>> delayProcess Enter...");
        UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> delayProcess Enter...");
        Context appContext = UMModuleRegister.getAppContext();
        if (appContext != null && UMFrUtils.isOnline(appContext)) {
            long maxDataSpace = UMEnvelopeBuild.maxDataSpace(appContext);
            UMLogDataProtocol callbackFromModuleName = UMModuleRegister.getCallbackFromModuleName("analytics");
            JSONObject jSONObject = null;
            if (callbackFromModuleName != null) {
                try {
                    jSONObject = callbackFromModuleName.setupReportData(maxDataSpace);
                    if (jSONObject == null) {
                        UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> analyticsCB.setupReportData() return null");
                        return;
                    }
                } catch (Throwable th) {
                    UMCrashManager.reportCrash(appContext, th);
                    return;
                }
            }
            if (jSONObject != null && jSONObject.length() > 0) {
                JSONObject jSONObject2 = (JSONObject) jSONObject.opt("header");
                JSONObject jSONObject3 = (JSONObject) jSONObject.opt("content");
                if (jSONObject2 != null && jSONObject3 != null && (buildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(appContext, jSONObject2, jSONObject3)) != null) {
                    try {
                        if (buildEnvelopeWithExtHeader.has("exception")) {
                            UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> autoProcess: Build envelope error code: " + buildEnvelopeWithExtHeader.getInt("exception"));
                        }
                    } catch (Throwable unused) {
                    }
                    UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> autoProcess: removeCacheData ... ");
                    callbackFromModuleName.removeCacheData(buildEnvelopeWithExtHeader);
                }
            }
        }
    }

    /* renamed from: e */
    private static synchronized void m10936e() {
        synchronized (UMWorkDispatchImpl.class) {
            ULog.m10340d("--->>> Dispatch: init Enter...");
            if (f4054d == null) {
                HandlerThread handlerThread = new HandlerThread("work_thread");
                f4054d = handlerThread;
                handlerThread.start();
                if (f4055e == null) {
                    f4055e = new Handler(f4054d.getLooper()) { // from class: com.umeng.commonsdk.framework.c.1
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            int i = message.what;
                            if (i == UMWorkDispatchImpl.f4058h) {
                                UMWorkDispatchImpl.m10939b(message);
                            } else if (i == UMWorkDispatchImpl.f4060j) {
                                UMWorkDispatchImpl.m10937d();
                            } else if (i == UMWorkDispatchImpl.f4061k) {
                                UMWorkDispatchImpl.m10934g();
                            }
                        }
                    };
                }
            }
            ULog.m10340d("--->>> Dispatch: init Exit...");
        }
    }

    /* renamed from: f */
    private static void m10935f() {
        if (f4054d != null) {
            f4054d = null;
        }
        if (f4055e != null) {
            f4055e = null;
        }
        if (f4056f != null) {
            f4056f = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static void m10934g() {
        if (f4056f != null && f4054d != null) {
            UMNetWorkSender.m10962c();
            ULog.m10340d("--->>> handleQuit: Quit dispatch thread.");
            f4054d.quit();
            m10935f();
        }
    }

    /* renamed from: a */
    public static void m10941a(UMSenderStateNotify uMSenderStateNotify) {
        if (f4056f != null) {
            UMNetWorkSender.m10966a(uMSenderStateNotify);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m10939b(Message message) {
        int i = message.arg1;
        Object obj = message.obj;
        UMLogDataProtocol callbackFromModuleName = UMModuleRegister.getCallbackFromModuleName(UMModuleRegister.eventType2ModuleName(i));
        if (callbackFromModuleName != null) {
            StringBuilder T = outline.m3646T("--->>> dispatch:handleEvent: call back workEvent with msg type [ 0x");
            T.append(Integer.toHexString(i));
            T.append("]");
            ULog.m10340d(T.toString());
            callbackFromModuleName.workEvent(obj, i);
        }
    }

    /* renamed from: a */
    public static void m10943a(Context context, int i, UMLogDataProtocol uMLogDataProtocol, Object obj) {
        if (context == null || uMLogDataProtocol == null) {
            ULog.m10340d("--->>> Context or UMLogDataProtocol parameter cannot be null!");
            return;
        }
        UMModuleRegister.registerAppContext(context.getApplicationContext());
        if (UMModuleRegister.registerCallback(i, uMLogDataProtocol)) {
            if (f4054d == null || f4055e == null) {
                m10936e();
            }
            try {
                if (f4055e != null) {
                    if (UMGlobalContext.getInstance().isMainProcess(context)) {
                        synchronized (f4057g) {
                            if (f4056f == null) {
                                UMFrUtils.syncLegacyEnvelopeIfNeeded(context);
                                f4056f = new UMNetWorkSender(context, f4055e);
                            }
                        }
                    }
                    Message obtainMessage = f4055e.obtainMessage();
                    obtainMessage.what = f4058h;
                    obtainMessage.arg1 = i;
                    obtainMessage.obj = obj;
                    f4055e.sendMessage(obtainMessage);
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(UMModuleRegister.getAppContext(), th);
            }
        }
    }

    /* renamed from: a */
    public static void m10944a(long j) {
        Handler handler = f4055e;
        if (handler == null) {
            return;
        }
        if (handler.hasMessages(f4060j)) {
            UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> MSG_DELAY_PROCESS has exist. do nothing.");
            return;
        }
        UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> MSG_DELAY_PROCESS not exist. send it.");
        Message obtainMessage = f4055e.obtainMessage();
        obtainMessage.what = f4060j;
        f4055e.sendMessageDelayed(obtainMessage, j);
    }

    /* renamed from: a */
    public static synchronized boolean m10945a(int i) {
        synchronized (UMWorkDispatchImpl.class) {
            Handler handler = f4055e;
            if (handler == null) {
                return false;
            }
            return handler.hasMessages(i);
        }
    }

    /* renamed from: a */
    public static void m10946a() {
        Handler handler = f4055e;
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage();
            obtainMessage.what = f4061k;
            f4055e.sendMessage(obtainMessage);
        }
    }
}
