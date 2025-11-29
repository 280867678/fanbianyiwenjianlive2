package cn.jpush.android.p161u;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JPushMessage;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.cache.C1352a;
import cn.jpush.android.helper.C1382g;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p138aa.C1304c;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p159s.C1438g;
import com.tencent.imsdk.BaseConstants;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: cn.jpush.android.u.d */
/* loaded from: classes.dex */
public class C1489d {

    /* renamed from: a */
    private static C1489d f7151a;

    /* renamed from: b */
    private int f7152b = 1;

    /* renamed from: c */
    private long f7153c = BaseConstants.DEFAULT_MSG_TIMEOUT;

    /* renamed from: d */
    private int f7154d = 0;

    /* renamed from: e */
    private long f7155e = 0;

    /* renamed from: f */
    private ConcurrentHashMap<Long, Integer> f7156f = new ConcurrentHashMap<>();

    /* renamed from: a */
    public static C1489d m17761a() {
        if (f7151a == null) {
            synchronized (C1489d.class) {
                if (f7151a == null) {
                    f7151a = new C1489d();
                }
            }
        }
        return f7151a;
    }

    /* renamed from: a */
    private void m17760a(Context context, int i, int i2) {
        if (context == null) {
            try {
                context = JPushConstants.mApplicationContext;
            } catch (Throwable th) {
                Logger.m18388w("InAppPullTaskHelper", "send pull result to user by broadcast, code: " + i2 + ", error: " + th.getMessage());
                return;
            }
        }
        if (context != null) {
            String messageReceiverClass = JPushConstants.getMessageReceiverClass(context);
            Intent intent = new Intent();
            if (!TextUtils.isEmpty(messageReceiverClass)) {
                intent = new Intent(context, Class.forName(messageReceiverClass));
                intent.setAction("in_app_pull_result");
                intent.putExtra("sequence", i);
                intent.putExtra(JThirdPlatFormInterface.KEY_CODE, i2);
            } else {
                Logger.m18398d("InAppPullTaskHelper", "not found messageReceiver");
            }
            context.sendBroadcast(intent);
        }
    }

    /* renamed from: a */
    private void m17759a(Context context, long j, int i) {
        if (this.f7156f.size() > 0) {
            Integer remove = this.f7156f.remove(Long.valueOf(j));
            Logger.m18398d("InAppPullTaskHelper", "sequence:" + remove + ", code: " + i);
            if (remove != null) {
                if (i != 0) {
                    switch (i) {
                        case BaseConstants.ERR_SDK_MSG_BODY_SIZE_LIMIT /* 8001 */:
                            i = 6029;
                            break;
                        case BaseConstants.ERR_SDK_MSG_KEY_REQ_DIFFER_RSP /* 8002 */:
                            i = 6030;
                            break;
                        case 8003:
                            i = 6032;
                            break;
                        case 8004:
                            i = 6033;
                            break;
                        case 8005:
                            i = 6034;
                            break;
                    }
                } else {
                    i = BaseConstants.ERR_OUT_OF_MEMORY;
                }
                m17760a(context, remove.intValue(), i);
                return;
            }
            Logger.m18398d("InAppPullTaskHelper", "#unexcepted, do not find in app request cache");
        }
    }

    /* renamed from: a */
    public JPushMessage m17757a(Context context, Intent intent) {
        JPushMessage jPushMessage = new JPushMessage();
        if (intent != null) {
            try {
                Logger.m18398d("InAppPullTaskHelper", "[parseInAppResponse2JPushMessage] process: " + C1320a.m18647d(context));
                int intExtra = intent.getIntExtra("sequence", -1);
                int intExtra2 = intent.getIntExtra(JThirdPlatFormInterface.KEY_CODE, -1);
                jPushMessage.setSequence(intExtra);
                jPushMessage.setErrorCode(intExtra2);
            } catch (Throwable th) {
                Logger.m18388w("InAppPullTaskHelper", "parese in app response to JPushMessage failed, error:" + th);
            }
        }
        return jPushMessage;
    }

    /* renamed from: a */
    public void m17758a(Context context, long j, int i, int i2, long j2) {
        try {
            if (i != JPushInterface.ErrorCode.TIMEOUT) {
                this.f7152b = Math.max(i2, 0);
                this.f7153c = Math.max(j2, 0L) * 1000;
                Logger.m18398d("InAppPullTaskHelper", "[onPullInAppCallBack],reqId:" + j + ",code:" + i + ",reqLmtCount:" + this.f7152b + ", reqTimeInterval:" + this.f7153c);
            }
            m17759a(context, j, i);
        } catch (Throwable th) {
            Logger.m18387ww("InAppPullTaskHelper", "[onPullInAppCallBack] error:" + th);
        }
    }

    /* renamed from: a */
    public synchronized void m17756a(Context context, Bundle bundle) {
        try {
        } catch (Throwable th) {
            Logger.m18388w("InAppPullTaskHelper", "pull in app data in service process failed. " + th.getMessage());
        }
        if (bundle == null) {
            Logger.m18387ww("InAppPullTaskHelper", "[pullInAppMessage] bundle is bull");
            return;
        }
        int i = bundle.getInt("sequence", 0);
        int i2 = bundle.getInt("type", 0);
        int i3 = 1;
        if (C1352a.m18481b(context) == 1) {
            m17760a(context, i, JPushInterface.ErrorCode.PUSH_STOPED);
        } else if (C1438g.m18004d(context)) {
            Logger.m18398d("InAppPullTaskHelper", "can not pull in-message in black page");
            m17760a(context, i, 6035);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.f7155e > this.f7153c) {
                this.f7154d = 0;
            }
            Logger.m18398d("InAppPullTaskHelper", "[onPushServicePullInAppAction] process: " + C1320a.m18647d(context));
            if (this.f7154d >= this.f7152b) {
                Logger.m18388w("InAppPullTaskHelper", "in app message request limit, limit code: " + this.f7152b + ", hasReqCount: " + this.f7154d + ", srvTimeInterval: " + this.f7153c + ", reqTimeInterval: " + (currentTimeMillis - this.f7155e));
                m17760a(context, i, 6031);
                return;
            }
            long a = C1382g.m18350a();
            Logger.m18398d("InAppPullTaskHelper", "start request in-app message, reqCount: " + this.f7152b + ", reqTimeInterval: " + this.f7153c + ", hasReqCount: " + this.f7154d + ", cmd: 34, ver: 2, type: " + i2);
            this.f7156f.put(Long.valueOf(a), Integer.valueOf(i));
            JCoreHelper.sendRequest(context, JPushConstants.SDK_TYPE, 34, 2, a, 20000L, C1304c.m18780a(i2));
            if (currentTimeMillis - this.f7155e <= this.f7153c) {
                i3 = 1 + this.f7154d;
                this.f7154d = i3;
            }
            this.f7154d = i3;
            this.f7155e = currentTimeMillis;
            Logger.m18398d("InAppPullTaskHelper", "after user request count: " + this.f7154d + ", userReqTime: " + this.f7155e);
        }
    }
}
