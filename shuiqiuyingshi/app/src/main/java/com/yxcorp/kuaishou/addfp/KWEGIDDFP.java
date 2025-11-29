package com.yxcorp.kuaishou.addfp;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.kuaishou.weapon.p0.C0077;
import com.yxcorp.kuaishou.addfp.android.Orange;
import com.yxcorp.kuaishou.addfp.android.a.c;
import com.yxcorp.kuaishou.addfp.android.a.d;
import com.yxcorp.kuaishou.addfp.android.a.e;
import com.yxcorp.kuaishou.addfp.android.b.g;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class KWEGIDDFP {
    private static final int EGID_LENGTH = 64;
    public static final int ERROR_TYPE_ACCESS_EXPTION = -1;
    public static final int ERROR_TYPE_NULL = -3;
    public static final int ERROR_TYPE_PROCESS = -4;
    public static final int ERROR_TYPE_UNKNOW = -2;
    private static int PROCESSALLOW = -1;
    private ResponseDfpCallback mCallBack;
    private String mEgid;
    private String mLocal;
    private Context mParamContext;
    private String mPkgName;
    private boolean mUserAgree;

    private KWEGIDDFP() {
        this.mPkgName = "";
        this.mEgid = "";
        this.mLocal = "";
        this.mUserAgree = false;
    }

    public /* synthetic */ KWEGIDDFP(a aVar) {
        this();
    }

    public static String doSign(Context context, String str) {
        return Orange.getInstance().getClockWrapper(context, str.getBytes(), 20);
    }

    public void getEGid(ResponseDfpCallback responseDfpCallback) {
        try {
            getEGidImpl(new e(this.mParamContext).a());
            this.mLocal = c.c().a(this.mParamContext, responseDfpCallback, TextUtils.isEmpty(this.mEgid));
            if (responseDfpCallback == null) {
                return;
            }
            if (!TextUtils.isEmpty(this.mEgid) || (!TextUtils.isEmpty(this.mLocal) && !this.mLocal.startsWith("KWE"))) {
                responseDfpCallback.onSuccess(this.mEgid, this.mLocal);
            } else if (this.mLocal.equals("KWE_PE")) {
            } else {
                responseDfpCallback.onFailed(-2, "need check");
            }
        } catch (Throwable th) {
            if (responseDfpCallback == null) {
                return;
            }
            try {
                responseDfpCallback.onFailed(-1, g.a(th));
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    private void getEGidImpl(boolean z) {
        Object obj;
        try {
            Pair a2 = d.a(this.mParamContext).a();
            if (a2 != null && (obj = a2.second) != null) {
                String str = (String) ((ConcurrentHashMap) obj).get("cache_e");
                if (!TextUtils.isEmpty(str)) {
                    this.mEgid = str;
                }
            }
            if (!TextUtils.isEmpty(this.mEgid)) {
                return;
            }
            String str2 = null;
            if (Build.VERSION.SDK_INT < 29) {
                str2 = com.yxcorp.kuaishou.addfp.c.a.a.a(this.mParamContext, "k_w_o_d_out_dtt");
            }
            String a3 = (!TextUtils.isEmpty(str2) || !g.a(this.mParamContext, new String[]{C0077.f45, "android.permission.WRITE_EXTERNAL_STORAGE"})) ? "" : d.a(this.mParamContext).a("Lm91a2R0ZnQ=");
            if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(a3)) {
                return;
            }
            LinkedHashMap b2 = d.a(this.mParamContext).b(str2);
            if (b2 == null || b2.size() == 0) {
                b2 = d.a(this.mParamContext).b(a3);
            }
            if (b2 == null || b2.size() <= 0) {
                return;
            }
            String str3 = (String) b2.get(c.c().a());
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            this.mEgid = str3;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static KWEGIDDFP instance() {
        KWEGIDDFP kwegiddfp;
        kwegiddfp = b.f5322a;
        return kwegiddfp;
    }

    public void getEGidByCallback(Context context, boolean z, ResponseDfpCallback responseDfpCallback) {
        try {
            this.mCallBack = responseDfpCallback;
            this.mParamContext = context;
            this.mUserAgree = z;
            Thread thread = new Thread(new a(this));
            thread.setName("adsence-dfp");
            thread.start();
        } catch (Throwable th) {
            String a2 = g.a(th);
            if (responseDfpCallback == null) {
                return;
            }
            responseDfpCallback.onFailed(-1, a2);
        }
    }

    public String getEGidLocal(Context context, String str, boolean z) {
        if (!TextUtils.isEmpty(this.mEgid)) {
            return this.mEgid;
        }
        return null;
    }

    public Context getParamContext() {
        return this.mParamContext;
    }

    public boolean setEgid(Context context, String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith("DFP") || str.length() != 64) {
            return false;
        }
        d.a(context).a(str, "");
        return true;
    }

    public void setLog(boolean z) {
        g.a(z);
    }
}
