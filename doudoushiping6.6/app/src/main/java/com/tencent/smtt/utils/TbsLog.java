package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsConfig;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public class TbsLog {
    public static final int TBSLOG_CODE_SDK_BASE = 1000;
    public static final int TBSLOG_CODE_SDK_CONFLICT_X5CORE = 993;
    public static final int TBSLOG_CODE_SDK_INIT = 999;
    public static final int TBSLOG_CODE_SDK_INVOKE_ERROR = 997;
    public static final int TBSLOG_CODE_SDK_LOAD_ERROR = 998;
    public static final int TBSLOG_CODE_SDK_NO_SHARE_X5CORE = 994;
    public static final int TBSLOG_CODE_SDK_SELF_MODE = 996;
    public static final int TBSLOG_CODE_SDK_THIRD_MODE = 995;
    public static final int TBSLOG_CODE_SDK_UNAVAIL_X5CORE = 992;
    public static final String X5LOGTAG = "x5logtag";

    /* renamed from: a */
    private static boolean f46435a = false;

    /* renamed from: b */
    private static boolean f46436b = true;

    /* renamed from: c */
    private static TbsLogClient f46437c;
    public static List<String> sTbsLogList = new LinkedList();
    public static int sLogMaxCount = 10;

    public static void addLog(int i, String str, Object... objArr) {
        synchronized (sTbsLogList) {
            try {
                if (sTbsLogList.size() > sLogMaxCount) {
                    int size = sTbsLogList.size() - sLogMaxCount;
                    while (true) {
                        size--;
                        if (size <= 0 || sTbsLogList.size() <= 0) {
                            break;
                        }
                        sTbsLogList.remove(0);
                    }
                }
                String str2 = null;
                if (str != null) {
                    try {
                        str2 = String.format(str, objArr);
                    } catch (Exception unused) {
                    }
                }
                if (str2 == null) {
                    str2 = "";
                }
                sTbsLogList.add(String.format("[%d][%d][%c][%d]%s", Long.valueOf(System.currentTimeMillis()), 1, '0', Integer.valueOf(i), str2));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void app_extra(String str, Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            String[] strArr = {TbsConfig.APP_DEMO, TbsConfig.APP_QB, "com.tencent.mm", TbsConfig.APP_QQ, TbsConfig.APP_DEMO_TEST, TbsConfig.APP_QZONE};
            String[] strArr2 = {"DEMO", "QB", "WX", "QQ", "TEST", "QZ"};
            int i = 0;
            while (true) {
                if (i >= strArr.length) {
                    break;
                } else if (applicationContext.getPackageName().contains(strArr[i])) {
                    m26595i(str, "app_extra pid:" + Process.myPid() + "; APP_TAG:" + strArr2[i] + "!");
                    break;
                } else {
                    i++;
                }
            }
            if (i == strArr.length) {
                m26595i(str, "app_extra pid:" + Process.myPid() + "; APP_TAG:OTHER!");
            }
        } catch (Throwable th) {
            m26590w(str, "app_extra exception:" + Log.getStackTraceString(th));
        }
    }

    /* renamed from: d */
    public static void m26599d(String str, String str2) {
        TbsLogClient tbsLogClient = f46437c;
        if (tbsLogClient != null) {
            tbsLogClient.m26587d(str, "TBS:" + str2);
        }
    }

    /* renamed from: d */
    public static void m26598d(String str, String str2, boolean z) {
        m26599d(str, str2);
        TbsLogClient tbsLogClient = f46437c;
        if (tbsLogClient != null && f46435a && z) {
            tbsLogClient.showLog(str + ": " + str2);
        }
    }

    /* renamed from: e */
    public static void m26597e(String str, String str2) {
        TbsLogClient tbsLogClient = f46437c;
        if (tbsLogClient != null) {
            tbsLogClient.m26586e(str, "TBS:" + str2);
            TbsLogClient tbsLogClient2 = f46437c;
            tbsLogClient2.writeLog("(E)-" + str + "-TBS:" + str2);
        }
    }

    /* renamed from: e */
    public static void m26596e(String str, String str2, boolean z) {
        m26597e(str, str2);
        TbsLogClient tbsLogClient = f46437c;
        if (tbsLogClient != null && f46435a && z) {
            tbsLogClient.showLog(str + ": " + str2);
        }
    }

    public static String getTbsLogFilePath() {
        if (TbsLogClient.f46439c != null) {
            return TbsLogClient.f46439c.getAbsolutePath();
        }
        return null;
    }

    /* renamed from: i */
    public static void m26595i(String str, String str2) {
        TbsLogClient tbsLogClient = f46437c;
        if (tbsLogClient != null) {
            tbsLogClient.m26585i(str, "TBS:" + str2);
            TbsLogClient tbsLogClient2 = f46437c;
            tbsLogClient2.writeLog("(I)-" + str + "-TBS:" + str2);
        }
    }

    /* renamed from: i */
    public static void m26594i(String str, String str2, boolean z) {
        m26595i(str, str2);
        TbsLogClient tbsLogClient = f46437c;
        if (tbsLogClient != null && f46435a && z) {
            tbsLogClient.showLog(str + ": " + str2);
        }
    }

    /* renamed from: i */
    public static void m26593i(Throwable th) {
        m26595i("handle_throwable", Log.getStackTraceString(th));
    }

    public static synchronized void initIfNeed(Context context) {
        synchronized (TbsLog.class) {
            if (f46437c == null) {
                setTbsLogClient(new TbsLogClient(context));
            }
        }
    }

    public static void setLogView(TextView textView) {
        TbsLogClient tbsLogClient;
        if (textView != null && (tbsLogClient = f46437c) != null) {
            tbsLogClient.setLogView(textView);
        }
    }

    public static boolean setTbsLogClient(TbsLogClient tbsLogClient) {
        if (tbsLogClient == null) {
            return false;
        }
        f46437c = tbsLogClient;
        TbsLogClient tbsLogClient2 = f46437c;
        TbsLogClient.setWriteLogJIT(f46436b);
        return true;
    }

    public static void setWriteLogJIT(boolean z) {
        f46436b = z;
        if (f46437c != null) {
            TbsLogClient.setWriteLogJIT(z);
        }
    }

    /* renamed from: v */
    public static void m26592v(String str, String str2) {
        TbsLogClient tbsLogClient = f46437c;
        if (tbsLogClient != null) {
            tbsLogClient.m26584v(str, "TBS:" + str2);
        }
    }

    /* renamed from: v */
    public static void m26591v(String str, String str2, boolean z) {
        m26592v(str, str2);
        TbsLogClient tbsLogClient = f46437c;
        if (tbsLogClient != null && f46435a && z) {
            tbsLogClient.showLog(str + ": " + str2);
        }
    }

    /* renamed from: w */
    public static void m26590w(String str, String str2) {
        TbsLogClient tbsLogClient = f46437c;
        if (tbsLogClient != null) {
            tbsLogClient.m26583w(str, "TBS:" + str2);
            TbsLogClient tbsLogClient2 = f46437c;
            tbsLogClient2.writeLog("(W)-" + str + "-TBS:" + str2);
        }
    }

    /* renamed from: w */
    public static void m26589w(String str, String str2, boolean z) {
        m26590w(str, str2);
        TbsLogClient tbsLogClient = f46437c;
        if (tbsLogClient != null && f46435a && z) {
            tbsLogClient.showLog(str + ": " + str2);
        }
    }

    public static synchronized void writeLogToDisk() {
        synchronized (TbsLog.class) {
            if (f46437c != null) {
                f46437c.writeLogToDisk();
            }
        }
    }
}
