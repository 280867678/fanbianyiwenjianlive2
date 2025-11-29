package cn.jpush.android.b;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JCoreInterface;
import cn.jiguang.api.MultiSpHelper;
import cn.jiguang.api.utils.OutputDataUtil;
import cn.jpush.android.a;
import cn.jpush.android.api.JPushMessage;
import cn.jpush.android.api.b;
import cn.jpush.android.e.i;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes.dex */
public final class g {
    private static ConcurrentLinkedQueue<Long> a = new ConcurrentLinkedQueue<>();
    private static final Object c = new Object();
    private static g d;
    private ConcurrentHashMap<Long, h> b = new ConcurrentHashMap<>();

    public static JPushMessage a(Intent intent) {
        if (intent == null) {
            return null;
        }
        try {
            int intExtra = intent.getIntExtra("sequence", -1);
            int intExtra2 = intent.getIntExtra("code", -1);
            String stringExtra = intent.getStringExtra("mobile_number");
            JPushMessage jPushMessage = new JPushMessage();
            try {
                jPushMessage.setSequence(intExtra);
                jPushMessage.setErrorCode(intExtra2);
                jPushMessage.setMobileNumber(stringExtra);
            } catch (Throwable unused) {
            }
            return jPushMessage;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static synchronized g a() {
        g gVar;
        synchronized (g.class) {
            if (d == null) {
                synchronized (c) {
                    if (d == null) {
                        d = new g();
                    }
                }
            }
            gVar = d;
        }
        return gVar;
    }

    public static void a(Context context, int i, int i2, String str) {
        try {
            Intent intent = new Intent();
            intent.addCategory(a.c);
            intent.setAction("cn.jpush.android.intent.RECEIVE_MESSAGE");
            intent.setPackage(context.getPackageName());
            intent.putExtra("message_type", 3);
            intent.putExtra("sequence", i);
            intent.putExtra("code", i2);
            intent.putExtra("mobile_number", str);
            context.sendBroadcast(intent);
        } catch (Throwable th) {
            cn.jpush.android.e.g.c("MobileNumberHelper", "onResult error:" + th);
        }
    }

    public final void a(Context context, long j, int i) {
        h remove;
        if (this.b.size() != 0 && (remove = this.b.remove(Long.valueOf(j))) != null) {
            if (i == 0) {
                MultiSpHelper.commitString(context, "mobile_number", remove.b);
            } else if (i == 11) {
                i = b.y;
            } else if (i == 10) {
                i = b.x;
            }
            a(context, remove.a, i, remove.b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Context context, Bundle bundle) {
        char c2;
        int i = bundle.getInt("sequence", 0);
        String string = bundle.getString("mobile_number");
        String string2 = MultiSpHelper.getString(context, "mobile_number", null);
        if (string2 == null || !TextUtils.equals(string, string2)) {
            if (string2 != null) {
                MultiSpHelper.commitString(context, "mobile_number", null);
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (a.size() >= 3) {
                long longValue = currentTimeMillis - a.element().longValue();
                if (longValue < 0) {
                    a.clear();
                    c2 = 2;
                } else if (longValue > 10000) {
                    while (a.size() >= 3) {
                        a.poll();
                    }
                } else {
                    c2 = 1;
                }
                if (c2 == 0) {
                    a(context, i, c2 == 1 ? b.l : b.n, string);
                    return;
                }
                int c3 = i.c(string);
                if (c3 != 0) {
                    cn.jpush.android.e.g.a("MobileNumberHelper", "Invalid mobile number: " + string + ", will not set mobile number this time.");
                    a(context, i, c3, string);
                    return;
                }
                long nextRid = JCoreInterface.getNextRid();
                long uid = JCoreInterface.getUid();
                int sid = JCoreInterface.getSid();
                OutputDataUtil outputDataUtil = new OutputDataUtil(20480);
                outputDataUtil.writeU16(0);
                outputDataUtil.writeU8(1);
                outputDataUtil.writeU8(26);
                outputDataUtil.writeU64(nextRid);
                outputDataUtil.writeU32(sid);
                outputDataUtil.writeU64(uid);
                outputDataUtil.writeU8(7);
                outputDataUtil.writeU8(1);
                outputDataUtil.writeByteArrayincludeLength(string != null ? cn.jpush.a.a.a.a(string) : new byte[0]);
                outputDataUtil.writeU16At(outputDataUtil.current(), 0);
                byte[] byteArray = outputDataUtil.toByteArray();
                this.b.put(Long.valueOf(nextRid), new h(this, i, string));
                JCoreInterface.sendRequestData(context, a.a, 20000, byteArray);
                return;
            }
            a.offer(Long.valueOf(currentTimeMillis));
            c2 = 0;
            if (c2 == 0) {
            }
        } else {
            cn.jpush.android.e.g.a("MobileNumberHelper", "already set this mobile number");
            a(context, i, b.a, string);
        }
    }
}
