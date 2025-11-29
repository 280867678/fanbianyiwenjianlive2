package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsConfig;
import java.io.File;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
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
    public static boolean f1961a = false;

    /* renamed from: b */
    public static boolean f1962b = true;

    /* renamed from: c */
    public static TbsLogClient f1963c;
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
            String[] strArr = {TbsConfig.APP_DEMO, TbsConfig.APP_QB, TbsConfig.APP_WX, TbsConfig.APP_QQ, TbsConfig.APP_DEMO_TEST, TbsConfig.APP_QZONE};
            String[] strArr2 = {"DEMO", "QB", "WX", "QQ", "TEST", "QZ"};
            int i = 0;
            while (true) {
                if (i >= 6) {
                    break;
                } else if (applicationContext.getPackageName().contains(strArr[i])) {
                    m215i(str, "app_extra pid:" + Process.myPid() + "; APP_TAG:" + strArr2[i] + "!");
                    break;
                } else {
                    i++;
                }
            }
            if (i == 6) {
                m215i(str, "app_extra pid:" + Process.myPid() + "; APP_TAG:OTHER!");
            }
        } catch (Throwable th) {
            m208w(str, "app_extra exception:" + Log.getStackTraceString(th));
        }
    }

    /* renamed from: d */
    public static void m221d(String str, String str2) {
        m220d(str, "", str2);
    }

    /* renamed from: d */
    public static void m220d(String str, String str2, String str3) {
        TbsLogClient tbsLogClient = f1963c;
        if (tbsLogClient != null) {
            tbsLogClient.m204d(str, "TBS:" + str2 + " " + str3);
        }
    }

    /* renamed from: d */
    public static void m219d(String str, String str2, boolean z) {
        m221d(str, str2);
        TbsLogClient tbsLogClient = f1963c;
        if (tbsLogClient != null && f1961a && z) {
            tbsLogClient.showLog(str + ": " + str2);
        }
    }

    /* renamed from: e */
    public static void m218e(String str, String str2) {
        m217e(str, "", str2);
    }

    /* renamed from: e */
    public static void m217e(String str, String str2, String str3) {
        TbsLogClient tbsLogClient = f1963c;
        if (tbsLogClient != null) {
            tbsLogClient.m203e(str, "TBS:" + str2 + " " + str3);
            TbsLogClient tbsLogClient2 = f1963c;
            tbsLogClient2.writeLog("(E)-" + str + "-TBS:" + str2 + " " + str3);
        }
    }

    /* renamed from: e */
    public static void m216e(String str, String str2, boolean z) {
        m218e(str, str2);
        TbsLogClient tbsLogClient = f1963c;
        if (tbsLogClient != null && f1961a && z) {
            tbsLogClient.showLog(str + ": " + str2);
        }
    }

    public static String getTbsLogFilePath() {
        File file = TbsLogClient.f1965c;
        if (file != null) {
            return file.getAbsolutePath();
        }
        return null;
    }

    /* renamed from: i */
    public static void m215i(String str, String str2) {
        m214i(str, "", str2);
    }

    /* renamed from: i */
    public static void m214i(String str, String str2, String str3) {
        TbsLogClient tbsLogClient = f1963c;
        if (tbsLogClient != null) {
            tbsLogClient.m202i(str, "TBS:" + str2 + " " + str3);
            TbsLogClient tbsLogClient2 = f1963c;
            tbsLogClient2.writeLog("(I)-" + str + "-TBS:" + str2 + " " + str3);
        }
    }

    /* renamed from: i */
    public static void m213i(String str, String str2, boolean z) {
        m215i(str, str2);
        TbsLogClient tbsLogClient = f1963c;
        if (tbsLogClient != null && f1961a && z) {
            tbsLogClient.showLog(str + ": " + str2);
        }
    }

    /* renamed from: i */
    public static void m212i(Throwable th) {
        m215i("handle_throwable", Log.getStackTraceString(th));
    }

    public static synchronized void initIfNeed(Context context) {
        synchronized (TbsLog.class) {
            if (f1963c == null) {
                setTbsLogClient(new TbsLogClient(context));
            }
        }
    }

    public static void setLogView(TextView textView) {
        TbsLogClient tbsLogClient;
        if (textView != null && (tbsLogClient = f1963c) != null) {
            tbsLogClient.setLogView(textView);
        }
    }

    public static boolean setTbsLogClient(TbsLogClient tbsLogClient) {
        if (tbsLogClient == null) {
            return false;
        }
        f1963c = tbsLogClient;
        TbsLogClient.setWriteLogJIT(f1962b);
        return true;
    }

    public static void setWriteLogJIT(boolean z) {
        f1962b = z;
        if (f1963c != null) {
            TbsLogClient.setWriteLogJIT(z);
        }
    }

    /* renamed from: v */
    public static void m211v(String str, String str2) {
        m210v(str, "", str2);
    }

    /* renamed from: v */
    public static void m210v(String str, String str2, String str3) {
        TbsLogClient tbsLogClient = f1963c;
        if (tbsLogClient != null) {
            tbsLogClient.m201v(str, "TBS:" + str2 + " " + str3);
        }
    }

    /* renamed from: v */
    public static void m209v(String str, String str2, boolean z) {
        m211v(str, str2);
        TbsLogClient tbsLogClient = f1963c;
        if (tbsLogClient != null && f1961a && z) {
            tbsLogClient.showLog(str + ": " + str2);
        }
    }

    /* renamed from: w */
    public static void m208w(String str, String str2) {
        m207w(str, "", str2);
    }

    /* renamed from: w */
    public static void m207w(String str, String str2, String str3) {
        TbsLogClient tbsLogClient = f1963c;
        if (tbsLogClient != null) {
            tbsLogClient.m200w(str, "TBS:" + str2 + " " + str3);
            TbsLogClient tbsLogClient2 = f1963c;
            tbsLogClient2.writeLog("(W)-" + str + "-TBS:" + str2 + " " + str3);
        }
    }

    /* renamed from: w */
    public static void m206w(String str, String str2, boolean z) {
        m208w(str, str2);
        TbsLogClient tbsLogClient = f1963c;
        if (tbsLogClient != null && f1961a && z) {
            tbsLogClient.showLog(str + ": " + str2);
        }
    }

    public static synchronized void writeLogToDisk() {
        synchronized (TbsLog.class) {
            if (f1963c != null) {
                f1963c.writeLogToDisk();
            }
        }
    }
}
