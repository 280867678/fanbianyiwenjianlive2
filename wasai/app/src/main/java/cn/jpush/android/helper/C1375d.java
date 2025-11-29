package cn.jpush.android.helper;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JPushMessage;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.cache.C1352a;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p138aa.C1304c;
import cn.jpush.android.p141ad.C1330f;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: cn.jpush.android.helper.d */
/* loaded from: classes.dex */
public class C1375d {

    /* renamed from: a */
    private static ConcurrentLinkedQueue<Long> f6783a = new ConcurrentLinkedQueue<>();

    /* renamed from: c */
    private static final Object f6784c = new Object();

    /* renamed from: d */
    private static C1375d f6785d;

    /* renamed from: b */
    private ConcurrentHashMap<Long, C1376a> f6786b = new ConcurrentHashMap<>();

    /* renamed from: cn.jpush.android.helper.d$a */
    /* loaded from: classes.dex */
    private class C1376a {

        /* renamed from: a */
        public int f6787a;

        /* renamed from: b */
        public String f6788b;

        public C1376a(int i, String str) {
            this.f6787a = i;
            this.f6788b = str;
        }

        public String toString() {
            return "MobileBean{sequence=" + this.f6787a + ", mobileNumber='" + this.f6788b + "'}";
        }
    }

    /* renamed from: a */
    private static int m18372a(long j) {
        if (f6783a.size() >= 3) {
            long longValue = j - f6783a.element().longValue();
            if (longValue < 0) {
                f6783a.clear();
                return 2;
            } else if (longValue <= 10000) {
                return 1;
            } else {
                while (f6783a.size() >= 3) {
                    f6783a.poll();
                }
            }
        }
        f6783a.offer(Long.valueOf(j));
        return 0;
    }

    /* renamed from: a */
    public static synchronized C1375d m18373a() {
        C1375d dVar;
        synchronized (C1375d.class) {
            if (f6785d == null) {
                synchronized (f6784c) {
                    if (f6785d == null) {
                        f6785d = new C1375d();
                    }
                }
            }
            dVar = f6785d;
        }
        return dVar;
    }

    /* renamed from: a */
    public JPushMessage m18368a(Context context, Intent intent) {
        Throwable th;
        int intExtra;
        int intExtra2;
        String stringExtra;
        JPushMessage jPushMessage;
        JPushMessage jPushMessage2 = null;
        if (intent == null) {
            return null;
        }
        try {
            intExtra = intent.getIntExtra("sequence", -1);
            intExtra2 = intent.getIntExtra(JThirdPlatFormInterface.KEY_CODE, -1);
            stringExtra = intent.getStringExtra("mobile");
            jPushMessage = new JPushMessage();
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            jPushMessage.setSequence(intExtra);
            jPushMessage.setErrorCode(intExtra2);
            jPushMessage.setMobileNumber(stringExtra);
            return jPushMessage;
        } catch (Throwable th3) {
            th = th3;
            jPushMessage2 = jPushMessage;
            Logger.m18388w("MobileNumberHelper", "parese mobile number response to JPushMessage failed, error:" + th);
            return jPushMessage2;
        }
    }

    /* renamed from: a */
    public void m18371a(Context context, int i, int i2, String str) {
        try {
            Logger.m18398d("MobileNumberHelper", "Action - onResult,sequence:" + i + ",code:" + i2 + ",mobileNumber:" + str);
            String messageReceiverClass = JPushConstants.getMessageReceiverClass(context);
            Intent intent = new Intent();
            if (!TextUtils.isEmpty(messageReceiverClass)) {
                intent = new Intent(context, Class.forName(messageReceiverClass));
                intent.setAction("mobile_result");
                intent.putExtra("sequence", i);
                intent.putExtra(JThirdPlatFormInterface.KEY_CODE, i2);
                intent.putExtra("mobile", str);
            } else {
                Logger.m18398d("MobileNumberHelper", "not found messageReceiver");
            }
            context.sendBroadcast(intent);
        } catch (Throwable th) {
            Logger.m18387ww("MobileNumberHelper", "onResult error:" + th);
        }
    }

    /* renamed from: a */
    public void m18370a(Context context, int i, String str) {
        Logger.m18397dd("MobileNumberHelper", "action - setMobileNubmer, sequence:" + i + ",mobileNumber:" + str);
        Bundle bundle = new Bundle();
        bundle.putInt("sequence", i);
        bundle.putString("mobile", str);
        JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "set_mobile", bundle);
    }

    /* renamed from: a */
    public void m18369a(Context context, long j, int i) {
        if (this.f6786b.size() != 0) {
            C1376a remove = this.f6786b.remove(Long.valueOf(j));
            Logger.m18398d("MobileNumberHelper", "mobileBean:" + remove);
            if (remove != null) {
                if (i == 0) {
                    C1352a.m18484a(context, remove.f6788b);
                } else if (i == 11) {
                    i = JPushInterface.ErrorCode.ERROR_CODE_INTERNEL_SERVER_ERROR;
                } else if (i == 10) {
                    i = JPushInterface.ErrorCode.ERROR_CODE_INVALID_MOBILENUMBER;
                }
                m18371a(context, remove.f6787a, i, remove.f6788b);
                return;
            }
            Logger.m18398d("MobileNumberHelper", "#unexcepted, do not find mobile number request cache");
        }
    }

    /* renamed from: a */
    public void m18367a(Context context, Bundle bundle) {
        String str;
        String str2;
        if (bundle == null) {
            Logger.m18387ww("MobileNumberHelper", "[setMobileNum] bundle is bull");
            return;
        }
        int i = bundle.getInt("sequence", 0);
        String string = bundle.getString("mobile");
        String e = C1352a.m18467e(context);
        Logger.m18397dd("MobileNumberHelper", "action:setMobileNum sequence:" + i + ",mobileNumber:" + string + ",lastMobileNumber:" + e);
        if (e != null && TextUtils.equals(string, e)) {
            Logger.m18397dd("MobileNumberHelper", "already set this mobile number");
            m18371a(context, i, JPushInterface.ErrorCode.SUCCESS, string);
        } else if (C1352a.m18481b(context) == 1) {
            m18371a(context, i, JPushInterface.ErrorCode.PUSH_STOPED, string);
        } else {
            if (e != null) {
                C1352a.m18484a(context, (String) null);
            }
            int a = m18372a(System.currentTimeMillis());
            if (a != 0) {
                if (a == 1) {
                    str2 = "MobileNumberHelper";
                    str = "set mobile number too soon,over 3 times in 10s";
                } else {
                    str2 = "MobileNumberHelper";
                    str = "set mobile number failed,time shaft error，please try again";
                }
                Logger.m18388w(str2, str);
                m18371a(context, i, a == 1 ? JPushInterface.ErrorCode.INVOKE_TOO_SOON : JPushInterface.ErrorCode.INCORRECT_TIME, string);
                return;
            }
            int c = C1330f.m18596c(string);
            if (c != 0) {
                Logger.m18397dd("MobileNumberHelper", "Invalid mobile number: " + string + ", will not set mobile number this time.");
                m18371a(context, i, c, string);
                return;
            }
            byte[] a2 = C1304c.m18777a(string);
            long a3 = C1382g.m18350a();
            this.f6786b.put(Long.valueOf(a3), new C1376a(i, string));
            JCoreHelper.sendRequest(context, JPushConstants.SDK_TYPE, 26, 1, a3, 0L, a2);
        }
    }
}
