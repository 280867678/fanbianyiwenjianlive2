package e.u.d.a.a;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.qmsp.sdk.app.b;
import com.tencent.qmsp.sdk.c.f;
import com.tencent.qmsp.sdk.c.h;
import com.tencent.qmsp.sdk.f.g;
import com.tencent.qmsp.sdk.f.k;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public abstract class a {
    public static boolean isLogin = false;
    public static String mAppID;
    public static Context mContext;
    public static String mDevID;
    public static String mQImeiVer;
    public static String mUid;
    public static volatile AtomicInteger atomCbTimeout = new AtomicInteger(h.f6505a);
    public static volatile AtomicInteger atomConnTimeOut = new AtomicInteger(h.f6506b);
    public static volatile AtomicInteger atomReadTimeOut = new AtomicInteger(h.f6507c);
    public static volatile AtomicInteger atomUpdateInterval = new AtomicInteger(h.f6508d);
    public static byte[] LOGTag = {20, 96, -3, 98, 31, 8};
    public static byte[] Txt1 = {23, 117, -93, 69, 47, 47, 114, -7, 101, 121, -67, 73, 58, 122};
    public static boolean isTaskRuning = false;

    public static int checkParam(Context context, String str, String str2, String str3, String str4) {
        if (context != null && str != null && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
            return 0;
        }
        g.a(k.a(LOGTag), 0, k.a(k.f6621a));
        return -1;
    }

    public static String getAppID() {
        return mAppID;
    }

    public static AtomicInteger getAtomCbTimeout() {
        return atomCbTimeout;
    }

    public static AtomicInteger getAtomConnTimeOut() {
        return atomConnTimeOut;
    }

    public static AtomicInteger getAtomReadTimeOut() {
        return atomReadTimeOut;
    }

    public static AtomicInteger getAtomUpdateInterval() {
        return atomUpdateInterval;
    }

    public static Context getContext() {
        return mContext;
    }

    public static String getDevId() {
        return mDevID;
    }

    public static String getQImeiVer() {
        return mQImeiVer;
    }

    public static boolean getTaskStatus() {
        return isTaskRuning & isLogin;
    }

    public static String getUid() {
        return mUid;
    }

    public static void init(Context context, String str, String str2, String str3, String str4) {
        mContext = context;
        mUid = str;
        mDevID = str2;
        mAppID = str3;
        mQImeiVer = str4;
    }

    public static int login(Context context, String str, String str2, String str3, String str4) {
        try {
            if (checkParam(context, str, str2, str3, str4) != 0) {
                return 1;
            }
            if (isLogin) {
                g.d(k.a(LOGTag), 0, k.a(Txt1));
                return 2;
            }
            setTaskStatus(true);
            init(context, str, str2, str3, str4);
            com.tencent.qmsp.sdk.b.g.b().a();
            f.i().f();
            com.tencent.qmsp.sdk.a.a.a(2, 4);
            return 0;
        } catch (Exception e2) {
            com.tencent.qmsp.sdk.a.a.a(2, 5);
            logout();
            e2.printStackTrace();
            return 3;
        }
    }

    public static int login(Context context, String str, String str2, String str3, String str4, com.tencent.qmsp.sdk.b.f fVar) {
        try {
            if (checkParam(context, str, str2, str3, str4) != 0) {
                return 1;
            }
            if (isLogin) {
                g.d(k.a(LOGTag), 0, k.a(Txt1));
                return 2;
            }
            setTaskStatus(true);
            init(context, str, str2, str3, str4);
            com.tencent.qmsp.sdk.b.g.b().a(fVar);
            f.i().f();
            com.tencent.qmsp.sdk.a.a.a(2, 4);
            return 0;
        } catch (Exception e2) {
            com.tencent.qmsp.sdk.a.a.a(2, 5);
            logout();
            e2.printStackTrace();
            return 3;
        }
    }

    public static void logout() {
        try {
            setTaskStatus(false);
            b.e().d();
            f.i().a();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void reset() {
        mContext = null;
        mUid = null;
        mDevID = null;
        mAppID = null;
        isLogin = false;
        mQImeiVer = null;
    }

    public static void setTaskStatus(boolean z) {
        isTaskRuning = z;
        isLogin = z;
    }

    public static void setmUid(String str) {
        mUid = str;
    }
}
