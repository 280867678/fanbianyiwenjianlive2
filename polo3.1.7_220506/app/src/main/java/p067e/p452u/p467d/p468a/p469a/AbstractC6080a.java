package p067e.p452u.p467d.p468a.p469a;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.qmsp.sdk.app.C3488b;
import com.tencent.qmsp.sdk.p040a.C3479a;
import com.tencent.qmsp.sdk.p041b.AbstractC3498f;
import com.tencent.qmsp.sdk.p041b.C3499g;
import com.tencent.qmsp.sdk.p042c.C3517f;
import com.tencent.qmsp.sdk.p042c.C3527h;
import com.tencent.qmsp.sdk.p045f.C3569g;
import com.tencent.qmsp.sdk.p045f.C3573k;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: e.u.d.a.a.a */
/* loaded from: classes2.dex */
public abstract class AbstractC6080a {
    public static boolean isLogin = false;
    public static String mAppID;
    public static Context mContext;
    public static String mDevID;
    public static String mQImeiVer;
    public static String mUid;
    public static volatile AtomicInteger atomCbTimeout = new AtomicInteger(C3527h.f10505a);
    public static volatile AtomicInteger atomConnTimeOut = new AtomicInteger(C3527h.f10506b);
    public static volatile AtomicInteger atomReadTimeOut = new AtomicInteger(C3527h.f10507c);
    public static volatile AtomicInteger atomUpdateInterval = new AtomicInteger(C3527h.f10508d);
    public static byte[] LOGTag = {20, 96, -3, 98, 31, 8};
    public static byte[] Txt1 = {23, 117, -93, 69, 47, 47, 114, -7, 101, 121, -67, 73, 58, 122};
    public static boolean isTaskRuning = false;

    public static int checkParam(Context context, String str, String str2, String str3, String str4) {
        if (context != null && str != null && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
            return 0;
        }
        C3569g.m12123a(C3573k.m12111a(LOGTag), 0, C3573k.m12111a(C3573k.f10638a));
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
                C3569g.m12119d(C3573k.m12111a(LOGTag), 0, C3573k.m12111a(Txt1));
                return 2;
            }
            setTaskStatus(true);
            init(context, str, str2, str3, str4);
            C3499g.m12340b().m12347a();
            C3517f.m12275i().m12278f();
            C3479a.m12393a(2, 4);
            return 0;
        } catch (Exception e) {
            C3479a.m12393a(2, 5);
            logout();
            e.printStackTrace();
            return 3;
        }
    }

    public static int login(Context context, String str, String str2, String str3, String str4, AbstractC3498f fVar) {
        try {
            if (checkParam(context, str, str2, str3, str4) != 0) {
                return 1;
            }
            if (isLogin) {
                C3569g.m12119d(C3573k.m12111a(LOGTag), 0, C3573k.m12111a(Txt1));
                return 2;
            }
            setTaskStatus(true);
            init(context, str, str2, str3, str4);
            C3499g.m12340b().m12344a(fVar);
            C3517f.m12275i().m12278f();
            C3479a.m12393a(2, 4);
            return 0;
        } catch (Exception e) {
            C3479a.m12393a(2, 5);
            logout();
            e.printStackTrace();
            return 3;
        }
    }

    public static void logout() {
        try {
            setTaskStatus(false);
            C3488b.m12362e().m12363d();
            C3517f.m12275i().m12299a();
        } catch (Exception e) {
            e.printStackTrace();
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
