package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.slzhibo.library.utils.DateUtils;
import com.tencent.smtt.sdk.TbsDownloadConfig.TbsConfigKey;
import com.tencent.smtt.sdk.TbsDownloadUpload.TbsUploadKey;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import com.tencent.smtt.sdk.TbsLogReport.EventType;
import com.tencent.smtt.sdk.TbsLogReport.TbsLogInfo;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.b;
import com.tencent.smtt.utils.f.a;
import java.io.File;
import java.util.Map;
import org.json.JSONArray;

public class TbsDownloader {
    public static final boolean DEBUG_DISABLE_DOWNLOAD = false;
    public static boolean DOWNLOAD_OVERSEA_TBS = false;
    public static final String LOGTAG = "TbsDownload";
    public static final String TBS_METADATA = "com.tencent.mm.BuildInfo.CLIENT_VERSION";
    static boolean a = false;
    private static String b = null;
    private static Context c = null;
    private static Handler d = null;
    private static String e = null;
    private static Object f = new byte[0];
    private static l g = null;
    private static HandlerThread h = null;
    private static boolean i = false;
    private static boolean j = false;
    private static boolean k = false;
    private static long l = -1;

    public interface TbsDownloaderCallback {
        void onNeedDownloadFinish(boolean z, int i);
    }

    /* renamed from: com.tencent.smtt.sdk.TbsDownloader$3 */
    static class AnonymousClass3 implements a {
        final /* synthetic */ TbsDownloadConfig a;
        final /* synthetic */ boolean b;

        AnonymousClass3(TbsDownloadConfig tbsDownloadConfig, boolean z) {
            this.a = tbsDownloadConfig;
            this.b = z;
        }

        public void a(int i) {
            long currentTimeMillis = System.currentTimeMillis();
            this.a.mSyncMap.put(TbsConfigKey.KEY_LAST_CHECK, Long.valueOf(currentTimeMillis));
            this.a.commit();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[TbsDownloader.sendRequest] httpResponseCode=");
            stringBuilder.append(i);
            TbsLog.i(TbsDownloader.LOGTAG, stringBuilder.toString());
            if (TbsShareManager.isThirdPartyApp(TbsDownloader.c) && i == 200) {
                this.a.mSyncMap.put(TbsConfigKey.KEY_LAST_REQUEST_SUCCESS, Long.valueOf(System.currentTimeMillis()));
                this.a.mSyncMap.put(TbsConfigKey.KEY_REQUEST_FAIL, Long.valueOf(0));
                this.a.mSyncMap.put(TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, Long.valueOf(0));
                this.a.commit();
            }
            if (i >= 300) {
                TbsDownloadConfig tbsDownloadConfig;
                int i2;
                if (this.b) {
                    tbsDownloadConfig = this.a;
                    i2 = -107;
                } else {
                    tbsDownloadConfig = this.a;
                    i2 = -207;
                }
                tbsDownloadConfig.setDownloadInterruptCode(i2);
            }
        }
    }

    protected static File a(int i) {
        File file = null;
        for (String str : TbsShareManager.getCoreProviderAppList()) {
            String str2;
            if (!str2.equals(c.getApplicationInfo().packageName)) {
                file = new File(FileUtil.a(c, str2, 4, false), getOverSea(c) ? "x5.oversea.tbs.org" : getBackupFileName(false));
                boolean exists = file.exists();
                String str3 = LOGTAG;
                if (!exists) {
                    str2 = "can not find local backup core file";
                } else if (com.tencent.smtt.utils.a.a(c, file) == i) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("local tbs version fond,path = ");
                    stringBuilder.append(file.getAbsolutePath());
                    TbsLog.i(str3, stringBuilder.toString());
                    break;
                } else {
                    str2 = "version is not match";
                }
                TbsLog.i(str3, str2);
            }
        }
        return file;
    }

    private static String a(String str) {
        return str == null ? "" : str;
    }

    private static JSONArray a(boolean z) {
        JSONArray jSONArray = new JSONArray();
        for (String a : TbsShareManager.getCoreProviderAppList()) {
            File file;
            String a2 = FileUtil.a(c, a2, 4, false);
            if (z) {
                String backupFileName = getOverSea(c) ? "x5.oversea.tbs.org" : getBackupFileName(false);
                file = new File(a2, backupFileName);
            } else {
                file = new File(a2, "x5.tbs.decouple");
            }
            if (file.exists()) {
                long a3 = (long) com.tencent.smtt.utils.a.a(c, file);
                if (a3 > 0) {
                    Object obj;
                    for (int i = 0; i < jSONArray.length(); i++) {
                        if (((long) jSONArray.optInt(i)) == a3) {
                            obj = 1;
                            break;
                        }
                    }
                    obj = null;
                    if (obj == null) {
                        jSONArray.put(a3);
                    }
                }
            }
        }
        return jSONArray;
    }

    private static org.json.JSONObject a(boolean r16, boolean r17, boolean r18) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = r16;
        r2 = r17;
        r3 = r18;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r4 = "[TbsDownloader.postJsonData]isQuery: ";
        r0.append(r4);
        r0.append(r1);
        r4 = " forDecoupleCore is ";
        r0.append(r4);
        r0.append(r3);
        r0 = r0.toString();
        r4 = "TbsDownload";
        com.tencent.smtt.utils.TbsLog.i(r4, r0);
        r0 = c;
        r5 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r0);
        r0 = c;
        r6 = b(r0);
        r0 = c;
        r7 = com.tencent.smtt.utils.b.g(r0);
        r0 = c;
        r8 = com.tencent.smtt.utils.b.f(r0);
        r0 = c;
        r9 = com.tencent.smtt.utils.b.i(r0);
        r0 = java.util.TimeZone.getDefault();
        r10 = r0.getID();
        r11 = "";
        if (r10 == 0) goto L_0x0050;
    L_0x004e:
        r12 = r10;
        goto L_0x0051;
    L_0x0050:
        r12 = r11;
    L_0x0051:
        r0 = c;	 Catch:{ Exception -> 0x0063 }
        r13 = "phone";	 Catch:{ Exception -> 0x0063 }
        r0 = r0.getSystemService(r13);	 Catch:{ Exception -> 0x0063 }
        r0 = (android.telephony.TelephonyManager) r0;	 Catch:{ Exception -> 0x0063 }
        if (r0 == 0) goto L_0x0067;	 Catch:{ Exception -> 0x0063 }
    L_0x005d:
        r0 = r0.getSimCountryIso();	 Catch:{ Exception -> 0x0063 }
        r10 = r0;
        goto L_0x0067;
    L_0x0063:
        r0 = move-exception;
        r0.printStackTrace();
    L_0x0067:
        if (r10 == 0) goto L_0x006a;
    L_0x0069:
        goto L_0x006b;
    L_0x006a:
        r10 = r11;
    L_0x006b:
        r0 = new org.json.JSONObject;
        r0.<init>();
        r11 = c;	 Catch:{ Exception -> 0x02cf }
        r11 = com.tencent.smtt.sdk.m.a(r11);	 Catch:{ Exception -> 0x02cf }
        r13 = "tpatch_num";	 Catch:{ Exception -> 0x02cf }
        r11 = r11.c(r13);	 Catch:{ Exception -> 0x02cf }
        r13 = 5;
        r14 = "REQUEST_TPATCH";
        r15 = 0;
        if (r11 >= r13) goto L_0x0087;
    L_0x0082:
        r11 = 1;
        r0.put(r14, r11);	 Catch:{ Exception -> 0x02cf }
        goto L_0x008a;	 Catch:{ Exception -> 0x02cf }
    L_0x0087:
        r0.put(r14, r15);	 Catch:{ Exception -> 0x02cf }
    L_0x008a:
        r11 = "TIMEZONEID";	 Catch:{ Exception -> 0x02cf }
        r0.put(r11, r12);	 Catch:{ Exception -> 0x02cf }
        r11 = "COUNTRYISO";	 Catch:{ Exception -> 0x02cf }
        r0.put(r11, r10);	 Catch:{ Exception -> 0x02cf }
        r10 = com.tencent.smtt.utils.b.d();	 Catch:{ Exception -> 0x02cf }
        if (r10 == 0) goto L_0x00a1;	 Catch:{ Exception -> 0x02cf }
    L_0x009a:
        r10 = "REQUEST_64";	 Catch:{ Exception -> 0x02cf }
        r11 = 1;	 Catch:{ Exception -> 0x02cf }
        r0.put(r10, r11);	 Catch:{ Exception -> 0x02cf }
        goto L_0x00a2;	 Catch:{ Exception -> 0x02cf }
    L_0x00a1:
        r11 = 1;	 Catch:{ Exception -> 0x02cf }
    L_0x00a2:
        r10 = "PROTOCOLVERSION";	 Catch:{ Exception -> 0x02cf }
        r0.put(r10, r11);	 Catch:{ Exception -> 0x02cf }
        r10 = c;	 Catch:{ Exception -> 0x02cf }
        r10 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r10);	 Catch:{ Exception -> 0x02cf }
        if (r10 == 0) goto L_0x00cb;	 Catch:{ Exception -> 0x02cf }
    L_0x00af:
        r10 = com.tencent.smtt.sdk.QbSdk.c;	 Catch:{ Exception -> 0x02cf }
        if (r10 == 0) goto L_0x00bb;	 Catch:{ Exception -> 0x02cf }
    L_0x00b3:
        r10 = c;	 Catch:{ Exception -> 0x02cf }
        r10 = com.tencent.smtt.sdk.TbsShareManager.a(r10, r15);	 Catch:{ Exception -> 0x02cf }
        goto L_0x015e;	 Catch:{ Exception -> 0x02cf }
    L_0x00bb:
        r10 = c;	 Catch:{ Exception -> 0x02cf }
        r10 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r10);	 Catch:{ Exception -> 0x02cf }
        r10 = r10.mPreferences;	 Catch:{ Exception -> 0x02cf }
        r11 = "tbs_download_version";	 Catch:{ Exception -> 0x02cf }
        r10 = r10.getInt(r11, r15);	 Catch:{ Exception -> 0x02cf }
        goto L_0x015e;	 Catch:{ Exception -> 0x02cf }
    L_0x00cb:
        if (r3 == 0) goto L_0x00d8;	 Catch:{ Exception -> 0x02cf }
    L_0x00cd:
        r10 = com.tencent.smtt.sdk.o.a();	 Catch:{ Exception -> 0x02cf }
        r11 = c;	 Catch:{ Exception -> 0x02cf }
        r10 = r10.i(r11);	 Catch:{ Exception -> 0x02cf }
        goto L_0x00e2;	 Catch:{ Exception -> 0x02cf }
    L_0x00d8:
        r10 = com.tencent.smtt.sdk.o.a();	 Catch:{ Exception -> 0x02cf }
        r11 = c;	 Catch:{ Exception -> 0x02cf }
        r10 = r10.m(r11);	 Catch:{ Exception -> 0x02cf }
    L_0x00e2:
        if (r10 != 0) goto L_0x0132;	 Catch:{ Exception -> 0x02cf }
    L_0x00e4:
        r11 = com.tencent.smtt.sdk.o.a();	 Catch:{ Exception -> 0x02cf }
        r12 = c;	 Catch:{ Exception -> 0x02cf }
        r11 = r11.l(r12);	 Catch:{ Exception -> 0x02cf }
        if (r11 == 0) goto L_0x0132;	 Catch:{ Exception -> 0x02cf }
    L_0x00f0:
        r10 = -1;	 Catch:{ Exception -> 0x02cf }
        r11 = "com.tencent.mobileqq";	 Catch:{ Exception -> 0x02cf }
        r12 = c;	 Catch:{ Exception -> 0x02cf }
        r12 = r12.getApplicationInfo();	 Catch:{ Exception -> 0x02cf }
        r12 = r12.packageName;	 Catch:{ Exception -> 0x02cf }
        r11 = r11.equals(r12);	 Catch:{ Exception -> 0x02cf }
        if (r11 == 0) goto L_0x0132;	 Catch:{ Exception -> 0x02cf }
    L_0x0101:
        com.tencent.smtt.sdk.TbsDownloadUpload.clear();	 Catch:{ Exception -> 0x02cf }
        r11 = c;	 Catch:{ Exception -> 0x02cf }
        r11 = com.tencent.smtt.sdk.TbsDownloadUpload.getInstance(r11);	 Catch:{ Exception -> 0x02cf }
        r12 = r11.a;	 Catch:{ Exception -> 0x02cf }
        r13 = "tbs_local_core_version";	 Catch:{ Exception -> 0x02cf }
        r14 = java.lang.Integer.valueOf(r10);	 Catch:{ Exception -> 0x02cf }
        r12.put(r13, r14);	 Catch:{ Exception -> 0x02cf }
        r11.commit();	 Catch:{ Exception -> 0x02cf }
        com.tencent.smtt.sdk.TbsPVConfig.releaseInstance();	 Catch:{ Exception -> 0x02cf }
        r11 = c;	 Catch:{ Exception -> 0x02cf }
        r11 = com.tencent.smtt.sdk.TbsPVConfig.getInstance(r11);	 Catch:{ Exception -> 0x02cf }
        r11 = r11.getLocalCoreVersionMoreTimes();	 Catch:{ Exception -> 0x02cf }
        r12 = 1;	 Catch:{ Exception -> 0x02cf }
        if (r11 != r12) goto L_0x0132;	 Catch:{ Exception -> 0x02cf }
    L_0x0128:
        r10 = com.tencent.smtt.sdk.o.a();	 Catch:{ Exception -> 0x02cf }
        r11 = c;	 Catch:{ Exception -> 0x02cf }
        r10 = r10.i(r11);	 Catch:{ Exception -> 0x02cf }
    L_0x0132:
        r11 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x02cf }
        r11.<init>();	 Catch:{ Exception -> 0x02cf }
        r12 = "[TbsDownloader.postJsonData] tbsLocalVersion=";	 Catch:{ Exception -> 0x02cf }
        r11.append(r12);	 Catch:{ Exception -> 0x02cf }
        r11.append(r10);	 Catch:{ Exception -> 0x02cf }
        r12 = " isDownloadForeground=";	 Catch:{ Exception -> 0x02cf }
        r11.append(r12);	 Catch:{ Exception -> 0x02cf }
        r11.append(r2);	 Catch:{ Exception -> 0x02cf }
        r11 = r11.toString();	 Catch:{ Exception -> 0x02cf }
        com.tencent.smtt.utils.TbsLog.i(r4, r11);	 Catch:{ Exception -> 0x02cf }
        if (r2 == 0) goto L_0x015e;	 Catch:{ Exception -> 0x02cf }
    L_0x0150:
        r11 = com.tencent.smtt.sdk.o.a();	 Catch:{ Exception -> 0x02cf }
        r12 = c;	 Catch:{ Exception -> 0x02cf }
        r11 = r11.l(r12);	 Catch:{ Exception -> 0x02cf }
        if (r11 == 0) goto L_0x015d;
    L_0x015c:
        goto L_0x015e;
    L_0x015d:
        r10 = 0;
    L_0x015e:
        r11 = "FUNCTION";
        if (r1 == 0) goto L_0x0167;
    L_0x0162:
        r12 = 2;
        r0.put(r11, r12);	 Catch:{ Exception -> 0x02cf }
        goto L_0x016f;	 Catch:{ Exception -> 0x02cf }
    L_0x0167:
        if (r10 != 0) goto L_0x016b;	 Catch:{ Exception -> 0x02cf }
    L_0x0169:
        r12 = 0;	 Catch:{ Exception -> 0x02cf }
        goto L_0x016c;	 Catch:{ Exception -> 0x02cf }
    L_0x016b:
        r12 = 1;	 Catch:{ Exception -> 0x02cf }
    L_0x016c:
        r0.put(r11, r12);	 Catch:{ Exception -> 0x02cf }
    L_0x016f:
        r11 = c;	 Catch:{ Exception -> 0x02cf }
        r11 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r11);	 Catch:{ Exception -> 0x02cf }
        if (r11 == 0) goto L_0x0199;	 Catch:{ Exception -> 0x02cf }
    L_0x0177:
        r1 = g();	 Catch:{ Exception -> 0x02cf }
        r11 = "TBSVLARR";	 Catch:{ Exception -> 0x02cf }
        r0.put(r11, r1);	 Catch:{ Exception -> 0x02cf }
        r11 = r5.mSyncMap;	 Catch:{ Exception -> 0x02cf }
        r12 = "last_thirdapp_sendrequest_coreversion";	 Catch:{ Exception -> 0x02cf }
        r1 = r1.toString();	 Catch:{ Exception -> 0x02cf }
        r11.put(r12, r1);	 Catch:{ Exception -> 0x02cf }
        r5.commit();	 Catch:{ Exception -> 0x02cf }
        r1 = com.tencent.smtt.sdk.QbSdk.c;	 Catch:{ Exception -> 0x02cf }
        if (r1 == 0) goto L_0x01b5;	 Catch:{ Exception -> 0x02cf }
    L_0x0192:
        r1 = "THIRDREQ";	 Catch:{ Exception -> 0x02cf }
        r11 = 1;	 Catch:{ Exception -> 0x02cf }
        r0.put(r1, r11);	 Catch:{ Exception -> 0x02cf }
        goto L_0x01b5;	 Catch:{ Exception -> 0x02cf }
    L_0x0199:
        r11 = a(r18);	 Catch:{ Exception -> 0x02cf }
        r12 = c;	 Catch:{ Exception -> 0x02cf }
        r12 = com.tencent.smtt.utils.Apn.getApnType(r12);	 Catch:{ Exception -> 0x02cf }
        r13 = 3;	 Catch:{ Exception -> 0x02cf }
        if (r12 == r13) goto L_0x01b5;	 Catch:{ Exception -> 0x02cf }
    L_0x01a6:
        r12 = r11.length();	 Catch:{ Exception -> 0x02cf }
        if (r12 == 0) goto L_0x01b5;	 Catch:{ Exception -> 0x02cf }
    L_0x01ac:
        if (r10 != 0) goto L_0x01b5;	 Catch:{ Exception -> 0x02cf }
    L_0x01ae:
        if (r1 == 0) goto L_0x01b5;	 Catch:{ Exception -> 0x02cf }
    L_0x01b0:
        r1 = "TBSBACKUPARR";	 Catch:{ Exception -> 0x02cf }
        r0.put(r1, r11);	 Catch:{ Exception -> 0x02cf }
    L_0x01b5:
        r1 = c;	 Catch:{ Exception -> 0x02cf }
        r1 = r1.getPackageName();	 Catch:{ Exception -> 0x02cf }
        r11 = "APPN";	 Catch:{ Exception -> 0x02cf }
        r0.put(r11, r1);	 Catch:{ Exception -> 0x02cf }
        r1 = "APPVN";	 Catch:{ Exception -> 0x02cf }
        r11 = r5.mPreferences;	 Catch:{ Exception -> 0x02cf }
        r12 = "app_versionname";	 Catch:{ Exception -> 0x02cf }
        r13 = 0;	 Catch:{ Exception -> 0x02cf }
        r11 = r11.getString(r12, r13);	 Catch:{ Exception -> 0x02cf }
        r11 = a(r11);	 Catch:{ Exception -> 0x02cf }
        r0.put(r1, r11);	 Catch:{ Exception -> 0x02cf }
        r1 = "APPVC";	 Catch:{ Exception -> 0x02cf }
        r11 = r5.mPreferences;	 Catch:{ Exception -> 0x02cf }
        r12 = "app_versioncode";	 Catch:{ Exception -> 0x02cf }
        r11 = r11.getInt(r12, r15);	 Catch:{ Exception -> 0x02cf }
        r0.put(r1, r11);	 Catch:{ Exception -> 0x02cf }
        r1 = "APPMETA";	 Catch:{ Exception -> 0x02cf }
        r11 = r5.mPreferences;	 Catch:{ Exception -> 0x02cf }
        r12 = "app_metadata";	 Catch:{ Exception -> 0x02cf }
        r11 = r11.getString(r12, r13);	 Catch:{ Exception -> 0x02cf }
        r11 = a(r11);	 Catch:{ Exception -> 0x02cf }
        r0.put(r1, r11);	 Catch:{ Exception -> 0x02cf }
        r1 = "TBSSDKV";	 Catch:{ Exception -> 0x02cf }
        r11 = 43967; // 0xabbf float:6.1611E-41 double:2.17226E-319;	 Catch:{ Exception -> 0x02cf }
        r0.put(r1, r11);	 Catch:{ Exception -> 0x02cf }
        r1 = "TBSV";	 Catch:{ Exception -> 0x02cf }
        r0.put(r1, r10);	 Catch:{ Exception -> 0x02cf }
        r1 = "DOWNLOADDECOUPLECORE";	 Catch:{ Exception -> 0x02cf }
        if (r3 == 0) goto L_0x0203;	 Catch:{ Exception -> 0x02cf }
    L_0x0201:
        r11 = 1;	 Catch:{ Exception -> 0x02cf }
        goto L_0x0204;	 Catch:{ Exception -> 0x02cf }
    L_0x0203:
        r11 = 0;	 Catch:{ Exception -> 0x02cf }
    L_0x0204:
        r0.put(r1, r11);	 Catch:{ Exception -> 0x02cf }
        r1 = r5.mSyncMap;	 Catch:{ Exception -> 0x02cf }
        r11 = "tbs_downloaddecouplecore";	 Catch:{ Exception -> 0x02cf }
        if (r3 == 0) goto L_0x020f;	 Catch:{ Exception -> 0x02cf }
    L_0x020d:
        r12 = 1;	 Catch:{ Exception -> 0x02cf }
        goto L_0x0210;	 Catch:{ Exception -> 0x02cf }
    L_0x020f:
        r12 = 0;	 Catch:{ Exception -> 0x02cf }
    L_0x0210:
        r12 = java.lang.Integer.valueOf(r12);	 Catch:{ Exception -> 0x02cf }
        r1.put(r11, r12);	 Catch:{ Exception -> 0x02cf }
        r5.commit();	 Catch:{ Exception -> 0x02cf }
        if (r10 == 0) goto L_0x0227;	 Catch:{ Exception -> 0x02cf }
    L_0x021c:
        r1 = "TBSBACKUPV";	 Catch:{ Exception -> 0x02cf }
        r5 = g;	 Catch:{ Exception -> 0x02cf }
        r3 = r5.c(r3);	 Catch:{ Exception -> 0x02cf }
        r0.put(r1, r3);	 Catch:{ Exception -> 0x02cf }
    L_0x0227:
        r1 = "CPU";	 Catch:{ Exception -> 0x02cf }
        r3 = e;	 Catch:{ Exception -> 0x02cf }
        r0.put(r1, r3);	 Catch:{ Exception -> 0x02cf }
        r1 = "UA";	 Catch:{ Exception -> 0x02cf }
        r0.put(r1, r6);	 Catch:{ Exception -> 0x02cf }
        r1 = "IMSI";	 Catch:{ Exception -> 0x02cf }
        r3 = a(r7);	 Catch:{ Exception -> 0x02cf }
        r0.put(r1, r3);	 Catch:{ Exception -> 0x02cf }
        r1 = "IMEI";	 Catch:{ Exception -> 0x02cf }
        r3 = a(r8);	 Catch:{ Exception -> 0x02cf }
        r0.put(r1, r3);	 Catch:{ Exception -> 0x02cf }
        r1 = "ANDROID_ID";	 Catch:{ Exception -> 0x02cf }
        r3 = a(r9);	 Catch:{ Exception -> 0x02cf }
        r0.put(r1, r3);	 Catch:{ Exception -> 0x02cf }
        r1 = "GUID";	 Catch:{ Exception -> 0x02cf }
        r3 = c;	 Catch:{ Exception -> 0x02cf }
        r3 = com.tencent.smtt.utils.b.e(r3);	 Catch:{ Exception -> 0x02cf }
        r0.put(r1, r3);	 Catch:{ Exception -> 0x02cf }
        r1 = c;	 Catch:{ Exception -> 0x02cf }
        r1 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r1);	 Catch:{ Exception -> 0x02cf }
        if (r1 != 0) goto L_0x0286;
    L_0x0261:
        r1 = "STATUS";
        if (r10 == 0) goto L_0x0274;
    L_0x0265:
        r3 = c;	 Catch:{ Exception -> 0x02cf }
        r3 = com.tencent.smtt.sdk.QbSdk.a(r3, r10);	 Catch:{ Exception -> 0x02cf }
        if (r3 == 0) goto L_0x026f;	 Catch:{ Exception -> 0x02cf }
    L_0x026d:
        r3 = 0;	 Catch:{ Exception -> 0x02cf }
        goto L_0x0270;	 Catch:{ Exception -> 0x02cf }
    L_0x026f:
        r3 = 1;	 Catch:{ Exception -> 0x02cf }
    L_0x0270:
        r0.put(r1, r3);	 Catch:{ Exception -> 0x02cf }
        goto L_0x0277;	 Catch:{ Exception -> 0x02cf }
    L_0x0274:
        r0.put(r1, r15);	 Catch:{ Exception -> 0x02cf }
    L_0x0277:
        r1 = "TBSDV";	 Catch:{ Exception -> 0x02cf }
        r3 = com.tencent.smtt.sdk.o.a();	 Catch:{ Exception -> 0x02cf }
        r5 = c;	 Catch:{ Exception -> 0x02cf }
        r3 = r3.h(r5);	 Catch:{ Exception -> 0x02cf }
        r0.put(r1, r3);	 Catch:{ Exception -> 0x02cf }
    L_0x0286:
        r1 = c;	 Catch:{ Exception -> 0x02cf }
        r1 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r1);	 Catch:{ Exception -> 0x02cf }
        r1 = r1.mPreferences;	 Catch:{ Exception -> 0x02cf }
        r3 = "request_full_package";	 Catch:{ Exception -> 0x02cf }
        r1 = r1.getBoolean(r3, r15);	 Catch:{ Exception -> 0x02cf }
        r3 = c;	 Catch:{ Exception -> 0x02cf }
        r5 = "can_unlzma";	 Catch:{ Exception -> 0x02cf }
        r3 = com.tencent.smtt.sdk.QbSdk.a(r3, r5, r13);	 Catch:{ Exception -> 0x02cf }
        if (r3 == 0) goto L_0x02a9;	 Catch:{ Exception -> 0x02cf }
    L_0x029e:
        r5 = r3 instanceof java.lang.Boolean;	 Catch:{ Exception -> 0x02cf }
        if (r5 == 0) goto L_0x02a9;	 Catch:{ Exception -> 0x02cf }
    L_0x02a2:
        r3 = (java.lang.Boolean) r3;	 Catch:{ Exception -> 0x02cf }
        r3 = r3.booleanValue();	 Catch:{ Exception -> 0x02cf }
        goto L_0x02aa;	 Catch:{ Exception -> 0x02cf }
    L_0x02a9:
        r3 = 0;	 Catch:{ Exception -> 0x02cf }
    L_0x02aa:
        if (r3 == 0) goto L_0x02b0;	 Catch:{ Exception -> 0x02cf }
    L_0x02ac:
        r3 = 1;	 Catch:{ Exception -> 0x02cf }
        r15 = r1 ^ 1;	 Catch:{ Exception -> 0x02cf }
        goto L_0x02b1;	 Catch:{ Exception -> 0x02cf }
    L_0x02b0:
        r3 = 1;	 Catch:{ Exception -> 0x02cf }
    L_0x02b1:
        if (r15 == 0) goto L_0x02b8;	 Catch:{ Exception -> 0x02cf }
    L_0x02b3:
        r1 = "REQUEST_LZMA";	 Catch:{ Exception -> 0x02cf }
        r0.put(r1, r3);	 Catch:{ Exception -> 0x02cf }
    L_0x02b8:
        r1 = c;	 Catch:{ Exception -> 0x02cf }
        r1 = getOverSea(r1);	 Catch:{ Exception -> 0x02cf }
        if (r1 == 0) goto L_0x02c7;	 Catch:{ Exception -> 0x02cf }
    L_0x02c0:
        r1 = "OVERSEA";	 Catch:{ Exception -> 0x02cf }
        r3 = 1;	 Catch:{ Exception -> 0x02cf }
        r0.put(r1, r3);	 Catch:{ Exception -> 0x02cf }
        goto L_0x02c8;	 Catch:{ Exception -> 0x02cf }
    L_0x02c7:
        r3 = 1;	 Catch:{ Exception -> 0x02cf }
    L_0x02c8:
        if (r2 == 0) goto L_0x02cf;	 Catch:{ Exception -> 0x02cf }
    L_0x02ca:
        r1 = "DOWNLOAD_FOREGROUND";	 Catch:{ Exception -> 0x02cf }
        r0.put(r1, r3);	 Catch:{ Exception -> 0x02cf }
    L_0x02cf:
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "[TbsDownloader.postJsonData] jsonData=";
        r1.append(r2);
        r2 = r0.toString();
        r1.append(r2);
        r1 = r1.toString();
        com.tencent.smtt.utils.TbsLog.i(r4, r1);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.a(boolean, boolean, boolean):org.json.JSONObject");
    }

    private static void a(JSONArray jSONArray) {
        String[] f = f();
        int length = f.length;
        int i = 0;
        while (true) {
            String str = "host check failed,packageName = ";
            String str2 = LOGTAG;
            boolean z = true;
            if (i >= length) {
                break;
            }
            Context packageContext;
            String str3 = f[i];
            int sharedTbsCoreVersion = TbsShareManager.getSharedTbsCoreVersion(c, str3);
            if (sharedTbsCoreVersion > 0) {
                packageContext = TbsShareManager.getPackageContext(c, str3, true);
                if (packageContext != null && !o.a().f(packageContext)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(str3);
                    TbsLog.e(str2, stringBuilder.toString());
                } else if (a(c, sharedTbsCoreVersion)) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("add CoreVersionToJsonData,version+");
                    stringBuilder2.append(sharedTbsCoreVersion);
                    stringBuilder2.append(" is in black list");
                    TbsLog.i(str2, stringBuilder2.toString());
                } else {
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        if (jSONArray.optInt(i2) == sharedTbsCoreVersion) {
                            break;
                        }
                    }
                    z = false;
                    if (!z) {
                        jSONArray.put(sharedTbsCoreVersion);
                    }
                }
            }
            i++;
        }
        for (String str32 : f()) {
            sharedTbsCoreVersion = TbsShareManager.getCoreShareDecoupleCoreVersion(c, str32);
            if (sharedTbsCoreVersion > 0) {
                packageContext = TbsShareManager.getPackageContext(c, str32, true);
                if (packageContext == null || o.a().f(packageContext)) {
                    Object obj;
                    for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                        if (jSONArray.optInt(i3) == sharedTbsCoreVersion) {
                            obj = 1;
                            break;
                        }
                    }
                    obj = null;
                    if (obj == null) {
                        jSONArray.put(sharedTbsCoreVersion);
                    }
                } else {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(str);
                    stringBuilder3.append(str32);
                    TbsLog.e(str2, stringBuilder3.toString());
                }
            }
        }
    }

    private static void a(boolean z, TbsDownloaderCallback tbsDownloaderCallback, boolean z2) {
        TbsLog.i(LOGTAG, "[TbsDownloader.queryConfig]");
        d.removeMessages(100);
        Message obtain = Message.obtain(d, 100);
        if (tbsDownloaderCallback != null) {
            obtain.obj = tbsDownloaderCallback;
        }
        obtain.arg1 = 0;
        obtain.arg1 = z;
        obtain.arg2 = z2;
        obtain.sendToTarget();
    }

    static boolean a(Context context) {
        return TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1;
    }

    static boolean a(Context context, int i) {
        return VERSION.SDK_INT > 28 && context.getApplicationInfo().targetSdkVersion > 28 && i > 0 && i < 45114;
    }

    private static boolean a(android.content.Context r1, boolean r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.TbsDownloader.a(android.content.Context, boolean):boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r6);
        r1 = android.os.Build.VERSION.SDK_INT;
        r2 = 0;
        r3 = 8;
        if (r1 >= r3) goto L_0x0011;
        r6 = -102; // 0xffffffffffffff9a float:NaN double:NaN;
        r0.setDownloadInterruptCode(r6);
        return r2;
        r1 = com.tencent.smtt.sdk.QbSdk.c;
        if (r1 != 0) goto L_0x0024;
        r1 = c;
        r1 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r1);
        if (r1 == 0) goto L_0x0024;
        r1 = c();
        if (r1 != 0) goto L_0x0024;
        return r2;
        r1 = r0.mPreferences;
        r3 = "is_oversea";
        r1 = r1.contains(r3);
        r4 = "TbsDownload";
        if (r1 != 0) goto L_0x0068;
        if (r7 == 0) goto L_0x0046;
        r1 = r6.getApplicationInfo();
        r1 = r1.packageName;
        r5 = "com.tencent.mm";
        r1 = r5.equals(r1);
        if (r1 != 0) goto L_0x0046;
        r7 = "needDownload-oversea is true, but not WX";
        com.tencent.smtt.utils.TbsLog.i(r4, r7);
        r7 = 0;
        r1 = r0.mSyncMap;
        r5 = java.lang.Boolean.valueOf(r7);
        r1.put(r3, r5);
        r0.commit();
        j = r7;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r3 = "needDownload-first-called--isoversea = ";
        r1.append(r3);
        r1.append(r7);
        r7 = r1.toString();
        com.tencent.smtt.utils.TbsLog.i(r4, r7);
        r6 = getOverSea(r6);
        if (r6 == 0) goto L_0x009b;
        r6 = android.os.Build.VERSION.SDK_INT;
        r7 = 16;
        if (r6 == r7) goto L_0x009b;
        r7 = 17;
        if (r6 == r7) goto L_0x009b;
        r7 = 18;
        if (r6 == r7) goto L_0x009b;
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r7 = "needDownload- return false,  because of  version is ";
        r6.append(r7);
        r7 = android.os.Build.VERSION.SDK_INT;
        r6.append(r7);
        r7 = ", and overea";
        r6.append(r7);
        r6 = r6.toString();
        com.tencent.smtt.utils.TbsLog.i(r4, r6);
        r6 = -103; // 0xffffffffffffff99 float:NaN double:NaN;
        goto L_0x000d;
        r6 = r0.mPreferences;
        r7 = 0;
        r1 = "device_cpuabi";
        r6 = r6.getString(r1, r7);
        e = r6;
        r6 = e;
        r6 = android.text.TextUtils.isEmpty(r6);
        if (r6 != 0) goto L_0x00cd;
        r6 = "i686|mips|x86_64";
        r6 = java.util.regex.Pattern.compile(r6);
        r1 = e;
        r7 = r6.matcher(r1);
        goto L_0x00bc;
        if (r7 == 0) goto L_0x00cd;
        r6 = r7.find();
        if (r6 == 0) goto L_0x00cd;
        r6 = "can not support x86 devices!!";
        com.tencent.smtt.utils.TbsLog.e(r4, r6);
        r6 = -104; // 0xffffffffffffff98 float:NaN double:NaN;
        goto L_0x000d;
        r6 = 1;
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.a(android.content.Context, boolean):boolean");
    }

    private static boolean a(Context context, boolean z, boolean z2) {
        String str;
        boolean z3;
        final TbsDownloadConfig instance = TbsDownloadConfig.getInstance(context);
        e.a().a(1000, new e.a() {
            public void a(String str) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Execute command [1000](");
                stringBuilder.append(str);
                stringBuilder.append("), force tbs downloader request");
                Log.e("TBSEmergency", stringBuilder.toString());
                Editor edit = instance.mPreferences.edit();
                edit.putLong(TbsConfigKey.KEY_LAST_CHECK, 0);
                edit.apply();
                edit.commit();
            }
        });
        if (z) {
            str = null;
            z3 = true;
        } else {
            boolean z4;
            String string = instance.mPreferences.getString(TbsConfigKey.KEY_APP_VERSIONNAME, null);
            int i = instance.mPreferences.getInt(TbsConfigKey.KEY_APP_VERSIONCODE, 0);
            String string2 = instance.mPreferences.getString(TbsConfigKey.KEY_APP_METADATA, null);
            String c = b.c(c);
            int d = b.d(c);
            String a = b.a(c, TBS_METADATA);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[TbsDownloader.needSendQueryRequest] appVersionName=");
            stringBuilder.append(c);
            stringBuilder.append(" oldAppVersionName=");
            stringBuilder.append(string);
            stringBuilder.append(" appVersionCode=");
            stringBuilder.append(d);
            stringBuilder.append(" oldAppVersionCode=");
            stringBuilder.append(i);
            stringBuilder.append(" appMetadata=");
            stringBuilder.append(a);
            stringBuilder.append(" oldAppVersionMetadata=");
            stringBuilder.append(string2);
            String stringBuilder2 = stringBuilder.toString();
            String str2 = LOGTAG;
            TbsLog.i(str2, stringBuilder2);
            long currentTimeMillis = System.currentTimeMillis();
            SharedPreferences sharedPreferences = instance.mPreferences;
            String str3 = TbsConfigKey.KEY_LAST_CHECK;
            String str4 = string2;
            long j = sharedPreferences.getLong(str3, 0);
            stringBuilder = new StringBuilder();
            stringBuilder.append("[TbsDownloader.needSendQueryRequest] timeLastCheck=");
            stringBuilder.append(j);
            stringBuilder.append(" timeNow=");
            stringBuilder.append(currentTimeMillis);
            TbsLog.i(str2, stringBuilder.toString());
            if (z2) {
                boolean contains = instance.mPreferences.contains(str3);
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("[TbsDownloader.needSendQueryRequest] hasLaskCheckKey=");
                stringBuilder3.append(contains);
                TbsLog.i(str2, stringBuilder3.toString());
                if (contains && j == 0) {
                    j = currentTimeMillis;
                }
            }
            long j2 = instance.mPreferences.getLong(TbsConfigKey.KEY_LAST_REQUEST_SUCCESS, 0);
            int i2 = i;
            long j3 = instance.mPreferences.getLong(TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0);
            long retryInterval = instance.getRetryInterval();
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("retryInterval = ");
            stringBuilder4.append(retryInterval);
            stringBuilder4.append(" s");
            TbsLog.i(str2, stringBuilder4.toString());
            TbsPVConfig.releaseInstance();
            int emergentCoreVersion = TbsPVConfig.getInstance(c).getEmergentCoreVersion();
            i = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            j = currentTimeMillis - j;
            retryInterval *= 1000;
            if (j <= retryInterval) {
                if (emergentCoreVersion <= o.a().i(c) || emergentCoreVersion <= i) {
                    if (!TbsShareManager.isThirdPartyApp(c) || j2 <= 0 || currentTimeMillis - j2 <= retryInterval || j3 >= 11) {
                        if (TbsShareManager.isThirdPartyApp(c) && TbsShareManager.findCoreForThirdPartyApp(c) == 0 && !e()) {
                            o.a().d(c);
                        } else {
                            if (c == null || d == 0 || a == null) {
                                str = str4;
                                emergentCoreVersion = i2;
                                if (TbsShareManager.isThirdPartyApp(c)) {
                                    StringBuilder stringBuilder5 = new StringBuilder();
                                    stringBuilder5.append("timeNow - timeLastCheck is ");
                                    stringBuilder5.append(j);
                                    stringBuilder5.append(" TbsShareManager.findCoreForThirdPartyApp(sAppContext) is ");
                                    stringBuilder5.append(TbsShareManager.findCoreForThirdPartyApp(c));
                                    stringBuilder5.append(" sendRequestWithSameHostCoreVersion() is ");
                                    stringBuilder5.append(e());
                                    stringBuilder5.append(" appVersionName is ");
                                    stringBuilder5.append(c);
                                    stringBuilder5.append(" appVersionCode is ");
                                    stringBuilder5.append(d);
                                    stringBuilder5.append(" appMetadata is ");
                                    stringBuilder5.append(a);
                                    stringBuilder5.append(" oldAppVersionName is ");
                                    stringBuilder5.append(string);
                                    stringBuilder5.append(" oldAppVersionCode is ");
                                    stringBuilder5.append(emergentCoreVersion);
                                    stringBuilder5.append(" oldAppVersionMetadata is ");
                                    stringBuilder5.append(str);
                                    str = stringBuilder5.toString();
                                    z4 = false;
                                    z3 = z4;
                                }
                            } else if (c.equals(string) && d == i2) {
                                if (!a.equals(str4)) {
                                }
                            }
                            str = null;
                            z4 = false;
                            z3 = z4;
                        }
                    }
                }
            }
            str = null;
            z4 = true;
            z3 = z4;
        }
        if (!z3 && TbsShareManager.isThirdPartyApp(c)) {
            TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(c).tbsLogInfo();
            tbsLogInfo.setErrorCode(-119);
            tbsLogInfo.setFailDetail(str);
            TbsLogReport.getInstance(c).eventReport(EventType.TYPE_DOWNLOAD, tbsLogInfo);
        }
        return z3;
    }

    @android.annotation.TargetApi(11)
    private static boolean a(java.lang.String r1, int r2, boolean r3, boolean r4, boolean r5) throws java.lang.Exception {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.TbsDownloader.a(java.lang.String, int, boolean, boolean, boolean):boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = r33;
        r1 = r34;
        r2 = r35;
        r3 = r36;
        r4 = r37;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r6 = "[TbsDownloader.readResponse] response=";
        r5.append(r6);
        r5.append(r0);
        r6 = "isNeedInstall=";
        r5.append(r6);
        r5.append(r4);
        r5 = r5.toString();
        r6 = "TbsDownload";
        com.tencent.smtt.utils.TbsLog.i(r6, r5);
        r5 = c;
        r5 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r5);
        r6 = android.text.TextUtils.isEmpty(r33);
        r7 = 0;
        r8 = java.lang.Integer.valueOf(r7);
        r9 = java.lang.Boolean.valueOf(r7);
        if (r6 == 0) goto L_0x004f;
        if (r2 == 0) goto L_0x0042;
        r0 = -108; // 0xffffffffffffff94 float:NaN double:NaN;
        goto L_0x0044;
        r0 = -208; // 0xffffffffffffff30 float:NaN double:NaN;
        r5.setDownloadInterruptCode(r0);
        r0 = "TbsDownload";
        r1 = "[TbsDownloader.readResponse] return #1,response is empty...";
        com.tencent.smtt.utils.TbsLog.i(r0, r1);
        return r7;
        r6 = new org.json.JSONObject;
        r6.<init>(r0);
        r0 = "RET";
        r0 = r6.getInt(r0);
        if (r0 == 0) goto L_0x007d;
        if (r2 == 0) goto L_0x0061;
        r1 = -109; // 0xffffffffffffff93 float:NaN double:NaN;
        goto L_0x0063;
        r1 = -209; // 0xffffffffffffff2f float:NaN double:NaN;
        r5.setDownloadInterruptCode(r1);
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "[TbsDownloader.readResponse] return #2,returnCode=";
        r1.append(r2);
        r1.append(r0);
        r0 = r1.toString();
        r1 = "TbsDownload";
        com.tencent.smtt.utils.TbsLog.i(r1, r0);
        return r7;
        r0 = "RESPONSECODE";
        r10 = r6.getInt(r0);
        r0 = "DOWNLOADURL";
        r11 = r6.getString(r0);
        r0 = "URLLIST";
        r12 = "";
        r12 = r6.optString(r0, r12);
        r0 = "TBSAPKSERVERVERSION";
        r13 = r6.getInt(r0);
        r0 = "DOWNLOADMAXFLOW";
        r14 = r6.getInt(r0);
        r0 = "DOWNLOAD_MIN_FREE_SPACE";
        r15 = r6.getInt(r0);
        r0 = "DOWNLOAD_SUCCESS_MAX_RETRYTIMES";
        r16 = r6.getInt(r0);
        r0 = "DOWNLOAD_FAILED_MAX_RETRYTIMES";
        r17 = r6.getInt(r0);
        r0 = "DOWNLOAD_SINGLE_TIMEOUT";
        r18 = r6.getLong(r0);
        r0 = "TBSAPKFILESIZE";
        r20 = r6.getLong(r0);
        r22 = r8;
        r7 = 0;
        r0 = "RETRY_INTERVAL";
        r23 = r6.optLong(r0, r7);
        r0 = -1;
        r7 = "FLOWCTR";
        r7 = r6.optInt(r7, r0);
        r0 = "USEBBACKUPVER";
        r0 = r6.getInt(r0);
        goto L_0x00d4;
    L_0x00d3:
        r0 = 0;
        r8 = r5.mSyncMap;
        r0 = java.lang.Integer.valueOf(r0);
        r4 = "use_backup_version";
        r8.put(r4, r0);
        if (r2 == 0) goto L_0x0128;
        r0 = com.tencent.smtt.sdk.QbSdk.i;
        if (r0 == 0) goto L_0x0128;
        r0 = c;
        r0 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r0);
        if (r0 == 0) goto L_0x0128;
        r0 = "BUGLY";
        r8 = 0;
        r0 = r6.optInt(r0, r8);
        r8 = com.tencent.smtt.sdk.TbsExtensionFunctionManager.getInstance();
        r4 = c;
        r3 = "bugly_switch.txt";
        r25 = r15;
        r15 = 1;
        if (r0 != r15) goto L_0x0103;
        r0 = 1;
        goto L_0x0104;
        r0 = 0;
        r8.setFunctionEnable(r4, r3, r0);
        goto L_0x012a;
    L_0x0108:
        r0 = move-exception;
        goto L_0x010d;
    L_0x010a:
        r0 = move-exception;
        r25 = r15;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "throwable:";
        r3.append(r4);
        r0 = r0.toString();
        r3.append(r0);
        r0 = r3.toString();
        r3 = "qbsdk";
        com.tencent.smtt.utils.TbsLog.i(r3, r0);
        goto L_0x012a;
        r25 = r15;
        if (r2 == 0) goto L_0x01f5;
        r0 = "TEMPLATESWITCH";
        r3 = 0;
        r0 = r6.optInt(r0, r3);
        r3 = r0 & 1;
        if (r3 == 0) goto L_0x0139;
        r3 = 1;
        goto L_0x013a;
        r3 = 0;
        r4 = com.tencent.smtt.sdk.TbsExtensionFunctionManager.getInstance();
        r8 = c;
        r15 = "cookie_switch.txt";
        r4.setFunctionEnable(r8, r15, r3);
        r4 = "TbsDownload";
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r15 = "useCookieCompatiable:";
        r8.append(r15);
        r8.append(r3);
        r3 = r8.toString();
        com.tencent.smtt.utils.TbsLog.w(r4, r3);
        r3 = r0 & 2;
        if (r3 == 0) goto L_0x0161;
        r3 = 1;
        goto L_0x0162;
        r3 = 0;
        r4 = com.tencent.smtt.sdk.TbsExtensionFunctionManager.getInstance();
        r8 = c;
        r15 = "disable_get_apk_version_switch.txt";
        r4.setFunctionEnable(r8, r15, r3);
        r4 = "TbsDownload";
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r15 = "disableGetApkVersionByReadFile:";
        r8.append(r15);
        r8.append(r3);
        r3 = r8.toString();
        com.tencent.smtt.utils.TbsLog.w(r4, r3);
        r3 = r0 & 4;
        if (r3 == 0) goto L_0x0189;
        r3 = 1;
        goto L_0x018a;
        r3 = 0;
        r4 = com.tencent.smtt.sdk.TbsExtensionFunctionManager.getInstance();
        r8 = c;
        r15 = "disable_unpreinit.txt";
        r4.setFunctionEnable(r8, r15, r3);
        com.tencent.smtt.sdk.QbSdk.setDisableUnpreinitBySwitch(r3);
        r4 = "TbsDownload";
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r15 = "disableUnpreinitBySwitch:";
        r8.append(r15);
        r8.append(r3);
        r3 = r8.toString();
        com.tencent.smtt.utils.TbsLog.i(r4, r3);
        r0 = r0 & 8;
        if (r0 == 0) goto L_0x01b4;
        r0 = 1;
        goto L_0x01b5;
        r0 = 0;
        r3 = com.tencent.smtt.sdk.TbsExtensionFunctionManager.getInstance();
        r4 = c;
        r8 = "disable_use_host_backup_core.txt";
        r3.setFunctionEnable(r4, r8, r0);
        com.tencent.smtt.sdk.QbSdk.setDisableUseHostBackupCoreBySwitch(r0);
        r3 = "TbsDownload";
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r8 = "disableUseHostBackupCoreBySwitch:";
        r4.append(r8);
        r4.append(r0);
        r0 = r4.toString();
        com.tencent.smtt.utils.TbsLog.i(r3, r0);
        goto L_0x01f5;
    L_0x01da:
        r0 = move-exception;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "throwable:";
        r3.append(r4);
        r0 = r0.toString();
        r3.append(r0);
        r0 = r3.toString();
        r3 = "qbsdk";
        com.tencent.smtt.utils.TbsLog.i(r3, r0);
        r0 = "";
        r4 = "PKGMD5";
        r4 = r6.getString(r4);
        r8 = "RESETX5";
        r8 = r6.getInt(r8);
        r15 = "UPLOADLOG";
        r15 = r6.getInt(r15);
        r3 = "RESETTOKEN";
        r3 = r6.has(r3);
        if (r3 == 0) goto L_0x021f;
        r3 = "RESETTOKEN";
        r3 = r6.getInt(r3);
        if (r3 == 0) goto L_0x021b;
        r3 = 1;
        goto L_0x021c;
        r3 = 0;
        r26 = r0;
        goto L_0x0222;
        r26 = r0;
        r3 = 0;
        r0 = "SETTOKEN";
        r0 = r6.has(r0);
        if (r0 == 0) goto L_0x0232;
        r0 = "SETTOKEN";
        r0 = r6.getString(r0);
        r26 = r0;
        r0 = "ENABLE_LOAD_RENAME_FILE_LOCK";
        r0 = r6.has(r0);
        if (r0 == 0) goto L_0x0248;
        r0 = "ENABLE_LOAD_RENAME_FILE_LOCK";
        r0 = r6.getInt(r0);
        if (r0 == 0) goto L_0x0244;
        r0 = 1;
        goto L_0x0245;
        r0 = 0;
        r27 = r0;
        goto L_0x024a;
        r27 = 1;
        r0 = "ENABLE_LOAD_RENAME_FILE_LOCK_WAIT";
        r0 = r6.has(r0);
        if (r0 == 0) goto L_0x025d;
        r0 = "ENABLE_LOAD_RENAME_FILE_LOCK_WAIT";
        r0 = r6.getInt(r0);
        if (r0 == 0) goto L_0x025b;
        goto L_0x025d;
        r0 = 0;
        goto L_0x025e;
        r0 = 1;
        r28 = r4;
        r4 = r27;
        r27 = r12;
        r32 = r14;
        r14 = r0;
        r0 = r26;
        r26 = r32;
        goto L_0x028b;
    L_0x026c:
        r26 = r0;
        r3 = 0;
        goto L_0x027e;
    L_0x0270:
        r26 = r0;
        r3 = 0;
        goto L_0x027d;
    L_0x0274:
        r26 = r0;
        r3 = 0;
        goto L_0x027c;
    L_0x0278:
        r26 = r0;
        r3 = 0;
        r4 = 0;
        r8 = 0;
        r15 = 0;
    L_0x027e:
        r27 = 1;
    L_0x0280:
        r28 = r4;
        r0 = r26;
        r4 = r27;
        r27 = r12;
        r26 = r14;
        r14 = 1;
        r12 = "RESETDECOUPLECORE";
        r12 = r6.getInt(r12);
        goto L_0x0293;
    L_0x0292:
        r12 = 0;
        r1 = "RESETTODECOUPLECORE";
        r1 = r6.getInt(r1);
        goto L_0x029b;
    L_0x029a:
        r1 = 0;
        r29 = f;
        monitor-enter(r29);
        if (r3 == 0) goto L_0x02ae;
        r3 = r5.mSyncMap;
        r30 = r10;
        r10 = "tbs_deskey_token";
        r31 = r13;
        r13 = "";
        r3.put(r10, r13);
        goto L_0x02b2;
        r30 = r10;
        r31 = r13;
        r3 = android.text.TextUtils.isEmpty(r0);
        if (r3 != 0) goto L_0x02df;
        r3 = r0.length();
        r10 = 96;
        if (r3 != r10) goto L_0x02df;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r3.append(r0);
        r0 = "&";
        r3.append(r0);
        r0 = com.tencent.smtt.utils.g.c();
        r3.append(r0);
        r0 = r3.toString();
        r3 = r5.mSyncMap;
        r10 = "tbs_deskey_token";
        r3.put(r10, r0);
        monitor-exit(r29);
        r3 = 1;
        if (r8 != r3) goto L_0x030f;
        if (r2 == 0) goto L_0x02e8;
        r0 = -110; // 0xffffffffffffff92 float:NaN double:NaN;
        goto L_0x02ea;
        r0 = -210; // 0xffffffffffffff2e float:NaN double:NaN;
        r5.setDownloadInterruptCode(r0);
        r0 = c;
        if (r1 != r3) goto L_0x02f3;
        r1 = 1;
        goto L_0x02f4;
        r1 = 0;
        com.tencent.smtt.sdk.QbSdk.reset(r0, r1);
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "[TbsDownloader.readResponse] return #3,needResetTbs=1,isQuery=";
        r0.append(r1);
        r0.append(r2);
        r0 = r0.toString();
        r1 = "TbsDownload";
        com.tencent.smtt.utils.TbsLog.i(r1, r0);
        r1 = 0;
        return r1;
        if (r4 != 0) goto L_0x0314;
        r5.setTbsCoreLoadRenameFileLockEnable(r4);
        if (r14 != 0) goto L_0x0319;
        r5.setTbsCoreLoadRenameFileLockWaitEnable(r14);
        r1 = 1;
        if (r12 != r1) goto L_0x0321;
        r0 = c;
        com.tencent.smtt.sdk.QbSdk.resetDecoupleCore(r0);
        if (r15 != r1) goto L_0x0333;
        r0 = d;
        r3 = 104; // 0x68 float:1.46E-43 double:5.14E-322;
        r0.removeMessages(r3);
        r0 = d;
        r0 = android.os.Message.obtain(r0, r3);
        r0.sendToTarget();
        r3 = 86400; // 0x15180 float:1.21072E-40 double:4.26873E-319;
        if (r7 != r1) goto L_0x0349;
        r0 = 604800; // 0x93a80 float:8.47505E-40 double:2.98811E-318;
        r7 = (r23 > r0 ? 1 : (r23 == r0 ? 0 : -1));
        if (r7 <= 0) goto L_0x0340;
        goto L_0x0342;
        r0 = r23;
        r7 = 0;
        r10 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1));
        if (r10 <= 0) goto L_0x034b;
        goto L_0x034c;
        r7 = 0;
        r0 = r3;
        r3 = getRetryIntervalInSeconds();
        r10 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1));
        if (r10 < 0) goto L_0x0358;
        r0 = getRetryIntervalInSeconds();
        r3 = r5.mSyncMap;
        r0 = java.lang.Long.valueOf(r0);
        r1 = "retry_interval";
        r3.put(r1, r0);
        if (r2 == 0) goto L_0x036d;
        r0 = "DECOUPLECOREVERSION";
        r0 = r6.getInt(r0);
        r7 = r0;
        goto L_0x037e;
        r0 = c;
        r0 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r0);
        r0 = r0.mPreferences;
        r1 = "tbs_decouplecoreversion";
        r3 = 0;
        r0 = r0.getInt(r1, r3);
        goto L_0x036b;
    L_0x037d:
        r7 = 0;
        r0 = c;
        r0 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r0);
        r0 = r0.mPreferences;
        r1 = "tbs_downloaddecouplecore";
        r3 = 0;
        r0 = r0.getInt(r1, r3);
        goto L_0x038f;
    L_0x038e:
        r0 = 0;
        if (r2 == 0) goto L_0x03a5;
        r1 = c;
        r1 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r1);
        if (r1 != 0) goto L_0x03a5;
        if (r7 != 0) goto L_0x03a5;
        r1 = com.tencent.smtt.sdk.o.a();
        r3 = c;
        r7 = r1.h(r3);
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r3 = "in response decoupleCoreVersion is ";
        r1.append(r3);
        r1.append(r7);
        r1 = r1.toString();
        r3 = "TbsDownload";
        com.tencent.smtt.utils.TbsLog.i(r3, r1);
        r1 = r5.mSyncMap;
        r3 = java.lang.Integer.valueOf(r7);
        r4 = "tbs_decouplecoreversion";
        r1.put(r4, r3);
        r1 = r5.mSyncMap;
        r3 = java.lang.Integer.valueOf(r0);
        r4 = "tbs_downloaddecouplecore";
        r1.put(r4, r3);
        r1 = c;
        r1 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r1);
        if (r1 != 0) goto L_0x040e;
        if (r7 <= 0) goto L_0x03fd;
        r1 = com.tencent.smtt.sdk.o.a();
        r3 = c;
        r1 = r1.h(r3);
        if (r7 == r1) goto L_0x03fd;
        r1 = com.tencent.smtt.sdk.o.a();
        r3 = c;
        r1 = r1.i(r3);
        if (r7 != r1) goto L_0x03fd;
        r1 = com.tencent.smtt.sdk.o.a();
        r3 = c;
        r1.n(r3);
        goto L_0x040e;
        if (r7 != 0) goto L_0x040e;
        r1 = com.tencent.smtt.sdk.o.a();
        r3 = c;
        r1 = r1.p(r3);
        com.tencent.smtt.utils.FileUtil.b(r1);
        goto L_0x040e;
        r1 = android.text.TextUtils.isEmpty(r11);
        if (r1 == 0) goto L_0x043a;
        r1 = c;
        r1 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r1);
        if (r1 == 0) goto L_0x043a;
        r0 = r5.mSyncMap;
        r1 = "tbs_needdownload";
        r0.put(r1, r9);
        r5.commit();
        if (r2 == 0) goto L_0x0431;
        r0 = c;
        r1 = r31;
        r2 = 0;
        com.tencent.smtt.sdk.TbsShareManager.writeCoreInfoForThirdPartyApp(r0, r1, r2);
        goto L_0x0432;
        r2 = 0;
        r0 = "TbsDownload";
        r1 = "[TbsDownloader.readResponse] return #4,current app is third app...";
        com.tencent.smtt.utils.TbsLog.i(r0, r1);
        return r2;
        r1 = r31;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "in response responseCode is ";
        r3.append(r4);
        r4 = r30;
        r3.append(r4);
        r3 = r3.toString();
        r7 = "TbsDownload";
        com.tencent.smtt.utils.TbsLog.i(r7, r3);
        if (r4 != 0) goto L_0x049d;
        r0 = r5.mSyncMap;
        r1 = java.lang.Integer.valueOf(r4);
        r3 = "tbs_responsecode";
        r0.put(r3, r1);
        r0 = r5.mSyncMap;
        r1 = "tbs_needdownload";
        r0.put(r1, r9);
        r0 = r5.mSyncMap;
        if (r2 == 0) goto L_0x0478;
        r1 = -111; // 0xffffffffffffff91 float:NaN double:NaN;
        r1 = java.lang.Integer.valueOf(r1);
        r2 = "tbs_download_interrupt_code_reason";
        r0.put(r2, r1);
        goto L_0x0486;
        r1 = -211; // 0xffffffffffffff2d float:NaN double:NaN;
        r2 = java.lang.Integer.valueOf(r1);
        r3 = "tbs_download_interrupt_code_reason";
        r0.put(r3, r2);
        r5.setDownloadInterruptCode(r1);
        r5.commit();
        r0 = c;
        r0 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r0);
        if (r0 != 0) goto L_0x0494;
        startDecoupleCoreIfNeeded();
        r0 = "TbsDownload";
        r1 = "[TbsDownloader.readResponse] return #5,responseCode=0";
        com.tencent.smtt.utils.TbsLog.i(r0, r1);
        r3 = 0;
        return r3;
        r3 = 0;
        r7 = c;
        r7 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r7);
        r7 = r7.mPreferences;
        r8 = "tbs_download_version";
        r7 = r7.getInt(r8, r3);
        if (r7 <= r1) goto L_0x04bc;
        r3 = g;
        r3.c();
        r3 = com.tencent.smtt.sdk.o.a();
        r8 = c;
        r3.o(r8);
        r3 = c;
        r3 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r3);
        if (r3 != 0) goto L_0x04f5;
        r3 = com.tencent.smtt.sdk.o.a();
        r8 = c;
        r10 = 0;
        r3 = r3.e(r8, r10);
        if (r3 < r1) goto L_0x04d3;
        r8 = 1;
        goto L_0x04d4;
        r8 = 0;
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r12 = "tmpCoreVersion is ";
        r10.append(r12);
        r10.append(r3);
        r3 = " tbsDownloadVersion is";
        r10.append(r3);
        r10.append(r1);
        r3 = r10.toString();
        r10 = "TbsDownload";
        com.tencent.smtt.utils.TbsLog.i(r10, r3);
        r3 = r34;
        goto L_0x04f8;
        r3 = r34;
        r8 = 0;
        if (r3 >= r1) goto L_0x0502;
        r10 = android.text.TextUtils.isEmpty(r11);
        if (r10 != 0) goto L_0x0502;
        if (r8 == 0) goto L_0x057d;
        r8 = 1;
        if (r0 == r8) goto L_0x057d;
        r0 = r5.mSyncMap;
        r4 = "tbs_needdownload";
        r0.put(r4, r9);
        if (r2 == 0) goto L_0x0531;
        r0 = android.text.TextUtils.isEmpty(r11);
        if (r0 == 0) goto L_0x0522;
        r0 = r5.mSyncMap;
        r2 = -124; // 0xffffffffffffff84 float:NaN double:NaN;
        r2 = java.lang.Integer.valueOf(r2);
        r4 = "tbs_download_interrupt_code_reason";
        r0.put(r4, r2);
        goto L_0x0553;
        r0 = r5.mSyncMap;
        if (r1 > 0) goto L_0x0529;
        r2 = -125; // 0xffffffffffffff83 float:NaN double:NaN;
        goto L_0x0518;
        if (r3 < r1) goto L_0x052e;
        r2 = -127; // 0xffffffffffffff81 float:NaN double:NaN;
        goto L_0x0518;
        r2 = -112; // 0xffffffffffffff90 float:NaN double:NaN;
        goto L_0x0518;
        r0 = -212; // 0xffffffffffffff2c float:NaN double:NaN;
        r2 = android.text.TextUtils.isEmpty(r11);
        if (r2 == 0) goto L_0x053c;
        r0 = -217; // 0xffffffffffffff27 float:NaN double:NaN;
        goto L_0x0545;
        if (r1 > 0) goto L_0x0541;
        r0 = -218; // 0xffffffffffffff26 float:NaN double:NaN;
        goto L_0x0545;
        if (r3 < r1) goto L_0x0545;
        r0 = -219; // 0xffffffffffffff25 float:NaN double:NaN;
        r2 = r5.mSyncMap;
        r4 = java.lang.Integer.valueOf(r0);
        r6 = "tbs_download_interrupt_code_reason";
        r2.put(r6, r4);
        r5.setDownloadInterruptCode(r0);
        r5.commit();
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r2 = "version error or downloadUrl empty ,return ahead tbsLocalVersion=";
        r0.append(r2);
        r0.append(r3);
        r2 = " tbsDownloadVersion=";
        r0.append(r2);
        r0.append(r1);
        r1 = " tbsLastDownloadVersion=";
        r0.append(r1);
        r0.append(r7);
        r1 = " downloadUrl=";
        r0.append(r1);
        r0.append(r11);
        goto L_0x0304;
        r3 = r5.mPreferences;
        r7 = "tbs_downloadurl";
        r8 = 0;
        r3 = r3.getString(r7, r8);
        r3 = r11.equals(r3);
        if (r3 != 0) goto L_0x05a2;
        r3 = g;
        r3.c();
        r3 = r5.mSyncMap;
        r7 = "tbs_download_failed_retrytimes";
        r8 = r22;
        r3.put(r7, r8);
        r3 = r5.mSyncMap;
        r7 = "tbs_download_success_retrytimes";
        r3.put(r7, r8);
        goto L_0x05a4;
        r8 = r22;
        r3 = r5.mSyncMap;
        r7 = java.lang.Integer.valueOf(r1);
        r10 = "tbs_download_version";
        r3.put(r10, r7);
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r7 = "put KEY_TBS_DOWNLOAD_V is ";
        r3.append(r7);
        r3.append(r1);
        r3 = r3.toString();
        r7 = "TbsDownload";
        com.tencent.smtt.utils.TbsLog.i(r7, r3);
        if (r1 <= 0) goto L_0x05f3;
        r3 = 1;
        if (r0 != r3) goto L_0x05d6;
        r7 = r5.mSyncMap;
        r8 = java.lang.Integer.valueOf(r3);
        r3 = "tbs_download_version_type";
        r7.put(r3, r8);
        goto L_0x05dd;
        r3 = r5.mSyncMap;
        r7 = "tbs_download_version_type";
        r3.put(r7, r8);
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r7 = "put KEY_TBS_DOWNLOAD_V_TYPE is ";
        r3.append(r7);
        r3.append(r0);
        r0 = r3.toString();
        r3 = "TbsDownload";
        com.tencent.smtt.utils.TbsLog.i(r3, r0);
        r0 = r5.mSyncMap;
        r3 = "tbs_downloadurl";
        r0.put(r3, r11);
        r0 = r5.mSyncMap;
        r3 = "tbs_downloadurl_list";
        r7 = r27;
        r0.put(r3, r7);
        r0 = r5.mSyncMap;
        r3 = java.lang.Integer.valueOf(r4);
        r7 = "tbs_responsecode";
        r0.put(r7, r3);
        r0 = r5.mSyncMap;
        r3 = java.lang.Integer.valueOf(r26);
        r7 = "tbs_download_maxflow";
        r0.put(r7, r3);
        r0 = r5.mSyncMap;
        r3 = java.lang.Integer.valueOf(r25);
        r7 = "tbs_download_min_free_space";
        r0.put(r7, r3);
        r0 = r5.mSyncMap;
        r3 = java.lang.Integer.valueOf(r16);
        r7 = "tbs_download_success_max_retrytimes";
        r0.put(r7, r3);
        r0 = r5.mSyncMap;
        r3 = java.lang.Integer.valueOf(r17);
        r7 = "tbs_download_failed_max_retrytimes";
        r0.put(r7, r3);
        r0 = r5.mSyncMap;
        r3 = java.lang.Long.valueOf(r18);
        r7 = "tbs_single_timeout";
        r0.put(r7, r3);
        r0 = r5.mSyncMap;
        r3 = java.lang.Long.valueOf(r20);
        r7 = "tbs_apkfilesize";
        r0.put(r7, r3);
        r5.commit();
        r0 = r28;
        if (r0 == 0) goto L_0x065e;
        r3 = r5.mSyncMap;
        r7 = "tbs_apk_md5";
        r3.put(r7, r0);
        r3 = r36;
        if (r3 != 0) goto L_0x069f;
        if (r37 == 0) goto L_0x069f;
        r0 = com.tencent.smtt.sdk.o.a();
        r7 = c;
        r0 = r0.b(r7, r1);
        if (r0 == 0) goto L_0x069f;
        r0 = r5.mSyncMap;
        if (r2 == 0) goto L_0x0680;
        r1 = -113; // 0xffffffffffffff8f float:NaN double:NaN;
        r1 = java.lang.Integer.valueOf(r1);
        r2 = "tbs_download_interrupt_code_reason";
        r0.put(r2, r1);
        goto L_0x068e;
        r1 = -213; // 0xffffffffffffff2b float:NaN double:NaN;
        r2 = java.lang.Integer.valueOf(r1);
        r3 = "tbs_download_interrupt_code_reason";
        r0.put(r3, r2);
        r5.setDownloadInterruptCode(r1);
        r0 = r5.mSyncMap;
        r1 = "tbs_needdownload";
        r0.put(r1, r9);
        r0 = "TbsDownload";
        r1 = "[TbsDownloader.readResponse] ##6 set needDownload=false";
        com.tencent.smtt.utils.TbsLog.i(r0, r1);
        r1 = 1;
        goto L_0x0786;
        r0 = 100;
        if (r3 != 0) goto L_0x0704;
        if (r37 == 0) goto L_0x0704;
        r1 = g;
        r7 = 1;
        if (r4 == r7) goto L_0x06b0;
        r7 = 2;
        if (r4 != r7) goto L_0x06ae;
        goto L_0x06b0;
        r4 = 0;
        goto L_0x06b1;
        r4 = 1;
        r1 = r1.a(r3, r4);
        if (r1 == 0) goto L_0x0704;
        r1 = r5.mSyncMap;
        r2 = "tbs_needdownload";
        r1.put(r2, r9);
        r1 = c;
        r1 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r1);
        r1 = r1.tbsLogInfo();
        r1.setErrorCode(r0);
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r2 = "use local backup apk in needDownload";
        r0.append(r2);
        r2 = g;
        r2 = r2.a;
        r0.append(r2);
        r0 = r0.toString();
        r1.setFailDetail(r0);
        r0 = c;
        r0 = a(r0);
        if (r0 == 0) goto L_0x06f4;
        r0 = c;
        r0 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r0);
        r2 = com.tencent.smtt.sdk.TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
        goto L_0x06fc;
        r0 = c;
        r0 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r0);
        r2 = com.tencent.smtt.sdk.TbsLogReport.EventType.TYPE_DOWNLOAD;
        r0.eventReport(r2, r1);
        r0 = "TbsDownload";
        r1 = "[TbsDownloader.readResponse] ##7 set needDownload=false";
        goto L_0x0699;
        r1 = c;
        r1 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r1);
        r1 = r1.mPreferences;
        r3 = "tbs_download_version_type";
        r4 = 0;
        r1 = r1.getInt(r3, r4);
        r3 = 1;
        if (r1 != r3) goto L_0x076c;
        r1 = g;
        r1 = r1.a();
        if (r1 == 0) goto L_0x076c;
        r1 = r5.mSyncMap;
        r2 = "tbs_needdownload";
        r1.put(r2, r9);
        r1 = c;
        r1 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r1);
        r1 = r1.tbsLogInfo();
        r1.setErrorCode(r0);
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r2 = "installDecoupleCoreFromBackup";
        r0.append(r2);
        r2 = g;
        r2 = r2.a;
        r0.append(r2);
        r0 = r0.toString();
        r1.setFailDetail(r0);
        r0 = c;
        r0 = a(r0);
        if (r0 == 0) goto L_0x075b;
        r0 = c;
        r0 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r0);
        r2 = com.tencent.smtt.sdk.TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
        goto L_0x0763;
        r0 = c;
        r0 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r0);
        r2 = com.tencent.smtt.sdk.TbsLogReport.EventType.TYPE_DOWNLOAD;
        r0.eventReport(r2, r1);
        r0 = "TbsDownload";
        r1 = "[TbsDownloader.readResponse] ##8 set needDownload=false";
        goto L_0x0699;
        if (r2 != 0) goto L_0x0773;
        r0 = -216; // 0xffffffffffffff28 float:NaN double:NaN;
        r5.setDownloadInterruptCode(r0);
        r0 = r5.mSyncMap;
        r1 = 1;
        r2 = java.lang.Boolean.valueOf(r1);
        r3 = "tbs_needdownload";
        r0.put(r3, r2);
        r0 = "TbsDownload";
        r2 = "[TbsDownloader.readResponse] ##9 set needDownload=true";
        com.tencent.smtt.utils.TbsLog.i(r0, r2);
        r0 = "stop_pre_oat";
        r2 = 0;
        r0 = r6.optInt(r0, r2);
        if (r0 != r1) goto L_0x079a;
        r0 = r5.mSyncMap;
        r2 = java.lang.Boolean.valueOf(r1);
        r3 = "tbs_stop_preoat";
        r0.put(r3, r2);
        r5.commit();
        return r1;
    L_0x079e:
        r0 = move-exception;
        monitor-exit(r29);
        goto L_0x07a2;
        throw r0;
        goto L_0x07a1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.a(java.lang.String, int, boolean, boolean, boolean):boolean");
    }

    protected static File b(int i) {
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        int length = coreProviderAppList.length;
        File file = null;
        int i2 = 0;
        while (i2 < length) {
            StringBuilder stringBuilder;
            String str = coreProviderAppList[i2];
            File file2 = new File(FileUtil.a(c, str, 4, false), getOverSea(c) ? "x5.oversea.tbs.org" : getBackupFileName(false));
            boolean exists = file2.exists();
            String str2 = "local tbs version fond,path = ";
            String str3 = LOGTAG;
            if (exists && com.tencent.smtt.utils.a.a(c, file2) == i) {
                stringBuilder = new StringBuilder();
            } else {
                file2 = new File(FileUtil.a(c, str, 4, false), "x5.tbs.decouple");
                if (file2.exists() && com.tencent.smtt.utils.a.a(c, file2) == i) {
                    stringBuilder = new StringBuilder();
                } else {
                    i2++;
                    file = file2;
                }
            }
            stringBuilder.append(str2);
            stringBuilder.append(file2.getAbsolutePath());
            TbsLog.i(str3, stringBuilder.toString());
            return file2;
        }
        return file;
    }

    static java.lang.String b(android.content.Context r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.TbsDownloader.b(android.content.Context):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r6 = "ISO8859-1";
        r0 = "UTF-8";
        r1 = b;
        r1 = android.text.TextUtils.isEmpty(r1);
        if (r1 != 0) goto L_0x000f;
        r6 = b;
        return r6;
        r1 = java.util.Locale.getDefault();
        r2 = new java.lang.StringBuffer;
        r2.<init>();
        r3 = android.os.Build.VERSION.RELEASE;
        r4 = new java.lang.String;
        r5 = r3.getBytes(r0);
        r4.<init>(r5, r6);
        r3 = r4;
        goto L_0x0026;
        r4 = "1.0";
        if (r3 != 0) goto L_0x002e;
        r2.append(r4);
        goto L_0x0037;
        r5 = r3.length();
        if (r5 <= 0) goto L_0x002a;
        r2.append(r3);
        r3 = "; ";
        r2.append(r3);
        r4 = r1.getLanguage();
        if (r4 == 0) goto L_0x0059;
        r4 = r4.toLowerCase();
        r2.append(r4);
        r1 = r1.getCountry();
        if (r1 == 0) goto L_0x005e;
        r4 = "-";
        r2.append(r4);
        r1 = r1.toLowerCase();
        goto L_0x005b;
        r1 = "en";
        r2.append(r1);
        r1 = android.os.Build.VERSION.CODENAME;
        r4 = "REL";
        r1 = r4.equals(r1);
        if (r1 == 0) goto L_0x0088;
        r1 = android.os.Build.MODEL;
        r4 = new java.lang.String;
        r0 = r1.getBytes(r0);
        r4.<init>(r0, r6);
        r1 = r4;
        goto L_0x0076;
        if (r1 != 0) goto L_0x007c;
        r2.append(r3);
        goto L_0x0088;
        r6 = r1.length();
        if (r6 <= 0) goto L_0x0088;
        r2.append(r3);
        r2.append(r1);
        r6 = android.os.Build.ID;
        r0 = "";
        if (r6 != 0) goto L_0x008f;
        r6 = r0;
        r1 = "[一-龥]";
        r6 = r6.replaceAll(r1, r0);
        r0 = " Build/";
        if (r6 != 0) goto L_0x00a2;
        r2.append(r0);
        r6 = "00";
        r2.append(r6);
        goto L_0x00ac;
        r1 = r6.length();
        if (r1 <= 0) goto L_0x00ac;
        r2.append(r0);
        goto L_0x009e;
        r6 = 1;
        r6 = new java.lang.Object[r6];
        r0 = 0;
        r6[r0] = r2;
        r0 = "Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1";
        r6 = java.lang.String.format(r0, r6);
        b = r6;
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.b(android.content.Context):java.lang.String");
    }

    private static void b(JSONArray jSONArray) {
        if (TbsShareManager.getHostCorePathAppDefined() != null) {
            int a = o.a().a(TbsShareManager.getHostCorePathAppDefined());
            Object obj = null;
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.optInt(i) == a) {
                    obj = 1;
                    break;
                }
            }
            if (obj == null) {
                jSONArray.put(a);
            }
        }
    }

    private static boolean b(boolean r1, boolean r2, boolean r3, boolean r4) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.TbsDownloader.b(boolean, boolean, boolean, boolean):boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r1 = r25;
        r0 = r27;
        r2 = "tbs_startdownload_code";
        r3 = "tbs_needdownload_code";
        if (r1 == 0) goto L_0x001f;
        r4 = c;
        r4 = com.tencent.smtt.sdk.TbsDownloadUpload.getInstance(r4);
        r5 = r4.a;
        r6 = 144; // 0x90 float:2.02E-43 double:7.1E-322;
        r6 = java.lang.Integer.valueOf(r6);
        r5.put(r3, r6);
        r4.commit();
        goto L_0x0033;
        if (r0 != 0) goto L_0x0033;
        r4 = c;
        r4 = com.tencent.smtt.sdk.TbsDownloadUpload.getInstance(r4);
        r5 = r4.a;
        r6 = 164; // 0xa4 float:2.3E-43 double:8.1E-322;
        r6 = java.lang.Integer.valueOf(r6);
        r5.put(r2, r6);
        goto L_0x001b;
        r4 = com.tencent.smtt.sdk.QbSdk.n;
        r5 = "TbsDownload";
        r6 = 0;
        if (r4 == 0) goto L_0x0081;
        r7 = "SET_SENDREQUEST_AND_UPLOAD";
        r4 = r4.containsKey(r7);
        if (r4 == 0) goto L_0x0081;
        r4 = com.tencent.smtt.sdk.QbSdk.n;
        r4 = r4.get(r7);
        r7 = "false";
        r4 = r4.equals(r7);
        if (r4 == 0) goto L_0x0081;
        r4 = "[TbsDownloader.sendRequest] -- SET_SENDREQUEST_AND_UPLOAD is false";
        com.tencent.smtt.utils.TbsLog.i(r5, r4);
        if (r1 == 0) goto L_0x006c;
        r0 = c;
        r0 = com.tencent.smtt.sdk.TbsDownloadUpload.getInstance(r0);
        r1 = r0.a;
        r2 = 145; // 0x91 float:2.03E-43 double:7.16E-322;
        r2 = java.lang.Integer.valueOf(r2);
        r1.put(r3, r2);
        r0.commit();
        goto L_0x0080;
        if (r0 != 0) goto L_0x0080;
        r0 = c;
        r0 = com.tencent.smtt.sdk.TbsDownloadUpload.getInstance(r0);
        r1 = r0.a;
        r3 = 165; // 0xa5 float:2.31E-43 double:8.15E-322;
        r3 = java.lang.Integer.valueOf(r3);
        r1.put(r2, r3);
        goto L_0x0068;
        return r6;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r7 = "[TbsDownloader.sendRequest]isQuery: ";
        r4.append(r7);
        r4.append(r1);
        r7 = " forDecoupleCore is ";
        r4.append(r7);
        r4.append(r0);
        r4 = r4.toString();
        com.tencent.smtt.utils.TbsLog.i(r5, r4);
        r4 = com.tencent.smtt.sdk.o.a();
        r7 = c;
        r4 = r4.c(r7);
        if (r4 == 0) goto L_0x00da;
        r4 = "[TbsDownloader.sendRequest] -- isTbsLocalInstalled!";
        com.tencent.smtt.utils.TbsLog.i(r5, r4);
        if (r1 == 0) goto L_0x00c5;
        r0 = c;
        r0 = com.tencent.smtt.sdk.TbsDownloadUpload.getInstance(r0);
        r1 = r0.a;
        r2 = 146; // 0x92 float:2.05E-43 double:7.2E-322;
        r2 = java.lang.Integer.valueOf(r2);
        r1.put(r3, r2);
        r0.commit();
        goto L_0x00d9;
        if (r0 != 0) goto L_0x00d9;
        r0 = c;
        r0 = com.tencent.smtt.sdk.TbsDownloadUpload.getInstance(r0);
        r1 = r0.a;
        r3 = 166; // 0xa6 float:2.33E-43 double:8.2E-322;
        r3 = java.lang.Integer.valueOf(r3);
        r1.put(r2, r3);
        goto L_0x00c1;
        return r6;
        r4 = c;
        r4 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r4);
        r7 = new java.io.File;
        r8 = c;
        r9 = 1;
        r8 = com.tencent.smtt.utils.FileUtil.a(r8, r9);
        r10 = c;
        r10 = getOverSea(r10);
        r11 = "x5.oversea.tbs.org";
        if (r10 == 0) goto L_0x00f5;
        r10 = r11;
        goto L_0x00f9;
        r10 = getBackupFileName(r6);
        r7.<init>(r8, r10);
        r8 = new java.io.File;
        r10 = c;
        r12 = 2;
        r10 = com.tencent.smtt.utils.FileUtil.a(r10, r12);
        r12 = c;
        r12 = getOverSea(r12);
        if (r12 == 0) goto L_0x010f;
        r12 = r11;
        goto L_0x0113;
        r12 = getBackupFileName(r6);
        r8.<init>(r10, r12);
        r10 = new java.io.File;
        r12 = c;
        r13 = 3;
        r12 = com.tencent.smtt.utils.FileUtil.a(r12, r13);
        r13 = c;
        r13 = getOverSea(r13);
        if (r13 == 0) goto L_0x0129;
        r13 = r11;
        goto L_0x012d;
        r13 = getBackupFileName(r6);
        r10.<init>(r12, r13);
        r12 = new java.io.File;
        r13 = c;
        r14 = 4;
        r13 = com.tencent.smtt.utils.FileUtil.a(r13, r14);
        r14 = c;
        r14 = getOverSea(r14);
        if (r14 == 0) goto L_0x0142;
        goto L_0x0146;
        r11 = getBackupFileName(r6);
        r12.<init>(r13, r11);
        r11 = r12.exists();
        if (r11 != 0) goto L_0x016c;
        r11 = r10.exists();
        if (r11 == 0) goto L_0x0159;
        r10.renameTo(r12);
        goto L_0x016c;
        r10 = r8.exists();
        if (r10 == 0) goto L_0x0163;
        r8.renameTo(r12);
        goto L_0x016c;
        r8 = r7.exists();
        if (r8 == 0) goto L_0x016c;
        r7.renameTo(r12);
        r7 = e;
        if (r7 != 0) goto L_0x0182;
        r7 = com.tencent.smtt.utils.b.b();
        e = r7;
        r7 = r4.mSyncMap;
        r8 = e;
        r10 = "device_cpuabi";
        r7.put(r10, r8);
        r4.commit();
        r7 = e;
        r7 = android.text.TextUtils.isEmpty(r7);
        if (r7 != 0) goto L_0x01f8;
        r7 = 0;
        r8 = "i686|mips|x86_64";
        r8 = java.util.regex.Pattern.compile(r8);
        r10 = e;
        r7 = r8.matcher(r10);
        goto L_0x0199;
        if (r7 == 0) goto L_0x01f8;
        r7 = r7.find();
        if (r7 == 0) goto L_0x01f8;
        r7 = c;
        r7 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r7);
        r8 = -104; // 0xffffffffffffff98 float:NaN double:NaN;
        r10 = -205; // 0xffffffffffffff33 float:NaN double:NaN;
        if (r7 == 0) goto L_0x01ed;
        r7 = "don't support x86 devices,skip send request";
        com.tencent.smtt.utils.TbsLog.e(r5, r7);
        r7 = c;
        r7 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r7);
        r7 = r7.tbsLogInfo();
        if (r1 == 0) goto L_0x01c5;
        r4.setDownloadInterruptCode(r8);
        r7.setErrorCode(r8);
        goto L_0x01cb;
        r4.setDownloadInterruptCode(r10);
        r7.setErrorCode(r10);
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r10 = "mycpu is ";
        r8.append(r10);
        r10 = e;
        r8.append(r10);
        r8 = r8.toString();
        r7.setFailDetail(r8);
        r8 = c;
        r8 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r8);
        r10 = com.tencent.smtt.sdk.TbsLogReport.EventType.TYPE_DOWNLOAD;
        r8.eventReport(r10, r7);
        goto L_0x01f6;
        if (r1 == 0) goto L_0x01f3;
        r4.setDownloadInterruptCode(r8);
        goto L_0x01f6;
        r4.setDownloadInterruptCode(r10);
        r7 = 1;
        goto L_0x01f9;
        r7 = 0;
        r8 = r4.mSyncMap;
        r10 = c;
        r10 = com.tencent.smtt.utils.b.c(r10);
        r11 = "app_versionname";
        r8.put(r11, r10);
        r8 = r4.mSyncMap;
        r10 = c;
        r10 = com.tencent.smtt.utils.b.d(r10);
        r10 = java.lang.Integer.valueOf(r10);
        r12 = "app_versioncode";
        r8.put(r12, r10);
        r4.commit();
        r8 = a(r25, r26, r27);
        r10 = -1;
        r13 = "TBSV";
        r13 = r8.getInt(r13);
        goto L_0x0227;
        r13 = -1;
        if (r7 != 0) goto L_0x0231;
        if (r13 == r10) goto L_0x022c;
        goto L_0x0231;
        r20 = r8;
        r6 = -1;
        goto L_0x02da;
        r14 = java.lang.System.currentTimeMillis();
        r16 = c;
        r16 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r16);
        r9 = "request_fail";
        if (r16 == 0) goto L_0x0272;
        r10 = r4.mPreferences;
        r17 = r7;
        r6 = 0;
        r18 = r10.getLong(r9, r6);
        r10 = r4.mPreferences;
        r20 = r8;
        r8 = "count_request_fail_in_24hours";
        r6 = r10.getLong(r8, r6);
        r18 = r14 - r18;
        r21 = r4.getRetryInterval();
        r23 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
        r21 = r21 * r23;
        r10 = (r18 > r21 ? 1 : (r18 == r21 ? 0 : -1));
        if (r10 >= 0) goto L_0x0266;
        r18 = 1;
        r6 = r6 + r18;
        goto L_0x0268;
        r6 = 1;
        r10 = r4.mSyncMap;
        r6 = java.lang.Long.valueOf(r6);
        r10.put(r8, r6);
        goto L_0x0276;
        r17 = r7;
        r20 = r8;
        r6 = r4.mSyncMap;
        r7 = java.lang.Long.valueOf(r14);
        r6.put(r9, r7);
        r6 = r4.mSyncMap;
        r7 = c;
        r7 = com.tencent.smtt.utils.b.c(r7);
        r6.put(r11, r7);
        r6 = r4.mSyncMap;
        r7 = c;
        r7 = com.tencent.smtt.utils.b.d(r7);
        r7 = java.lang.Integer.valueOf(r7);
        r6.put(r12, r7);
        r6 = r4.mSyncMap;
        r7 = c;
        r8 = "com.tencent.mm.BuildInfo.CLIENT_VERSION";
        r7 = com.tencent.smtt.utils.b.a(r7, r8);
        r8 = "app_metadata";
        r6.put(r8, r7);
        r4.commit();
        if (r17 == 0) goto L_0x022e;
        if (r1 == 0) goto L_0x02c4;
        r0 = c;
        r0 = com.tencent.smtt.sdk.TbsDownloadUpload.getInstance(r0);
        r1 = r0.a;
        r2 = 147; // 0x93 float:2.06E-43 double:7.26E-322;
        r2 = java.lang.Integer.valueOf(r2);
        r1.put(r3, r2);
        r0.commit();
        goto L_0x02d8;
        if (r0 != 0) goto L_0x02d8;
        r0 = c;
        r0 = com.tencent.smtt.sdk.TbsDownloadUpload.getInstance(r0);
        r1 = r0.a;
        r3 = 167; // 0xa7 float:2.34E-43 double:8.25E-322;
        r3 = java.lang.Integer.valueOf(r3);
        r1.put(r2, r3);
        goto L_0x02c0;
        r1 = 0;
        return r1;
        if (r13 != r6) goto L_0x030d;
        if (r0 == 0) goto L_0x02df;
        goto L_0x030d;
        if (r1 == 0) goto L_0x02f6;
        r0 = c;
        r0 = com.tencent.smtt.sdk.TbsDownloadUpload.getInstance(r0);
        r1 = r0.a;
        r2 = 149; // 0x95 float:2.09E-43 double:7.36E-322;
        r2 = java.lang.Integer.valueOf(r2);
        r1.put(r3, r2);
        r0.commit();
        goto L_0x030a;
        if (r0 != 0) goto L_0x030a;
        r0 = c;
        r0 = com.tencent.smtt.sdk.TbsDownloadUpload.getInstance(r0);
        r1 = r0.a;
        r3 = 169; // 0xa9 float:2.37E-43 double:8.35E-322;
        r3 = java.lang.Integer.valueOf(r3);
        r1.put(r2, r3);
        goto L_0x02f2;
        r3 = 0;
        goto L_0x03a7;
        r6 = c;
        r6 = com.tencent.smtt.utils.m.a(r6);
        r6 = r6.d();
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r8 = "[TbsDownloader.sendRequest] postUrl=";
        r7.append(r8);
        r7.append(r6);
        r7 = r7.toString();
        com.tencent.smtt.utils.TbsLog.i(r5, r7);
        if (r1 == 0) goto L_0x0353;
        r0 = c;
        r0 = com.tencent.smtt.sdk.TbsDownloadUpload.getInstance(r0);
        r2 = r0.a;
        r7 = 148; // 0x94 float:2.07E-43 double:7.3E-322;
        r7 = java.lang.Integer.valueOf(r7);
        r2.put(r3, r7);
        r2 = r0.a;
        r3 = "tbs_needdownload_sent";
        r7 = 1;
        r7 = java.lang.Integer.valueOf(r7);
        r2.put(r3, r7);
        r0.commit();
        r0 = "sendRequest query 148";
        com.tencent.smtt.utils.TbsLog.i(r5, r0);
        goto L_0x0378;
        if (r0 != 0) goto L_0x0378;
        r0 = c;
        r0 = com.tencent.smtt.sdk.TbsDownloadUpload.getInstance(r0);
        r3 = r0.a;
        r7 = 168; // 0xa8 float:2.35E-43 double:8.3E-322;
        r7 = java.lang.Integer.valueOf(r7);
        r3.put(r2, r7);
        r2 = r0.a;
        r3 = "tbs_startdownload_sent";
        r7 = 1;
        r7 = java.lang.Integer.valueOf(r7);
        r2.put(r3, r7);
        r0.commit();
        r0 = "sendRequest download 168";
        goto L_0x034f;
        r0 = r20.toString();
        r2 = "utf-8";
        r0 = r0.getBytes(r2);
        r2 = new com.tencent.smtt.sdk.TbsDownloader$3;
        r2.<init>(r4, r1);
        r3 = 0;
        r0 = com.tencent.smtt.utils.f.a(r6, r0, r2, r3);
        r2 = r26;
        r5 = r28;
        r6 = a(r0, r13, r1, r2, r5);
        r3 = r6;
        goto L_0x03a7;
        r0 = move-exception;
        goto L_0x039a;
        r0 = move-exception;
        r3 = 0;
        r0.printStackTrace();
        if (r1 == 0) goto L_0x03a2;
        r0 = -106; // 0xffffffffffffff96 float:NaN double:NaN;
        goto L_0x03a4;
        r0 = -206; // 0xffffffffffffff32 float:NaN double:NaN;
        r4.setDownloadInterruptCode(r0);
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.b(boolean, boolean, boolean, boolean):boolean");
    }

    @TargetApi(11)
    static void c(Context context) {
        TbsDownloadConfig.getInstance(context).clear();
        TbsLogReport.getInstance(context).clear();
        l.c(context);
        String str = "tbs_extension_config";
        (VERSION.SDK_INT >= 11 ? context.getSharedPreferences(str, 4) : context.getSharedPreferences(str, 0)).edit().clear().commit();
        str = "tbs_preloadx5_check_cfg_file";
        (VERSION.SDK_INT >= 11 ? context.getSharedPreferences(str, 4) : context.getSharedPreferences(str, 0)).edit().clear().commit();
    }

    private static void c(JSONArray jSONArray) {
        if (!TbsPVConfig.getInstance(c).isDisableHostBackupCore()) {
            for (String str : f()) {
                Context packageContext;
                StringBuilder stringBuilder;
                int backupCoreVersion = TbsShareManager.getBackupCoreVersion(c, str);
                String str2 = "host check failed,packageName = ";
                String str3 = LOGTAG;
                Object obj = 1;
                if (backupCoreVersion > 0) {
                    packageContext = TbsShareManager.getPackageContext(c, str, false);
                    if (packageContext != null && !o.a().f(packageContext)) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str2);
                        stringBuilder.append(str);
                        TbsLog.e(str3, stringBuilder.toString());
                    } else if (a(c, backupCoreVersion)) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("add addBackupVersionToJsonData,version+");
                        stringBuilder2.append(backupCoreVersion);
                        stringBuilder2.append(" is in black list");
                        TbsLog.i(str3, stringBuilder2.toString());
                    } else {
                        Object obj2;
                        for (int i = 0; i < jSONArray.length(); i++) {
                            if (jSONArray.optInt(i) == backupCoreVersion) {
                                obj2 = 1;
                                break;
                            }
                        }
                        obj2 = null;
                        if (obj2 == null) {
                            jSONArray.put(backupCoreVersion);
                        }
                    }
                }
                backupCoreVersion = TbsShareManager.getBackupDecoupleCoreVersion(c, str);
                if (backupCoreVersion > 0) {
                    packageContext = TbsShareManager.getPackageContext(c, str, false);
                    if (packageContext == null || o.a().f(packageContext)) {
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            if (jSONArray.optInt(i2) == backupCoreVersion) {
                                break;
                            }
                        }
                        obj = null;
                        if (obj == null) {
                            jSONArray.put(backupCoreVersion);
                        }
                    } else {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str2);
                        stringBuilder.append(str);
                        TbsLog.e(str3, stringBuilder.toString());
                    }
                }
            }
        }
    }

    private static boolean c() {
        try {
            for (String sharedTbsCoreVersion : TbsShareManager.getCoreProviderAppList()) {
                if (TbsShareManager.getSharedTbsCoreVersion(c, sharedTbsCoreVersion) > 0) {
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private static synchronized void d() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = com.tencent.smtt.sdk.TbsDownloader.class;
        monitor-enter(r0);
        r1 = h;	 Catch:{ all -> 0x0032 }
        if (r1 != 0) goto L_0x0030;	 Catch:{ all -> 0x0032 }
    L_0x0007:
        r1 = com.tencent.smtt.sdk.n.a();	 Catch:{ all -> 0x0032 }
        h = r1;	 Catch:{ all -> 0x0032 }
        r1 = new com.tencent.smtt.sdk.l;	 Catch:{ Exception -> 0x0024 }
        r2 = c;	 Catch:{ Exception -> 0x0024 }
        r1.<init>(r2);	 Catch:{ Exception -> 0x0024 }
        g = r1;	 Catch:{ Exception -> 0x0024 }
        r1 = new com.tencent.smtt.sdk.TbsDownloader$2;	 Catch:{ all -> 0x0032 }
        r2 = h;	 Catch:{ all -> 0x0032 }
        r2 = r2.getLooper();	 Catch:{ all -> 0x0032 }
        r1.<init>(r2);	 Catch:{ all -> 0x0032 }
        d = r1;	 Catch:{ all -> 0x0032 }
        goto L_0x0030;	 Catch:{ all -> 0x0032 }
    L_0x0024:
        r1 = 1;	 Catch:{ all -> 0x0032 }
        i = r1;	 Catch:{ all -> 0x0032 }
        r1 = "TbsDownload";	 Catch:{ all -> 0x0032 }
        r2 = "TbsApkDownloader init has Exception";	 Catch:{ all -> 0x0032 }
        com.tencent.smtt.utils.TbsLog.e(r1, r2);	 Catch:{ all -> 0x0032 }
        monitor-exit(r0);
        return;
    L_0x0030:
        monitor-exit(r0);
        return;
    L_0x0032:
        r1 = move-exception;
        monitor-exit(r0);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.d():void");
    }

    private static boolean e() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = g();	 Catch:{ Exception -> 0x001d }
        r1 = c;	 Catch:{ Exception -> 0x001d }
        r1 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r1);	 Catch:{ Exception -> 0x001d }
        r1 = r1.mPreferences;	 Catch:{ Exception -> 0x001d }
        r2 = "last_thirdapp_sendrequest_coreversion";	 Catch:{ Exception -> 0x001d }
        r3 = "";	 Catch:{ Exception -> 0x001d }
        r1 = r1.getString(r2, r3);	 Catch:{ Exception -> 0x001d }
        r0 = r0.toString();	 Catch:{ Exception -> 0x001d }
        r0 = r1.equals(r0);	 Catch:{ Exception -> 0x001d }
        return r0;
    L_0x001d:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.e():boolean");
    }

    private static String[] f() {
        if (QbSdk.getOnlyDownload()) {
            return new String[]{c.getApplicationContext().getPackageName()};
        }
        Object coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        String packageName = c.getApplicationContext().getPackageName();
        if (!packageName.equals(TbsShareManager.f(c))) {
            return coreProviderAppList;
        }
        int length = coreProviderAppList.length;
        Object obj = new String[(length + 1)];
        System.arraycopy(coreProviderAppList, 0, obj, 0, length);
        obj[length] = packageName;
        return obj;
    }

    private static JSONArray g() {
        if (!TbsShareManager.isThirdPartyApp(c)) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        a(jSONArray);
        c(jSONArray);
        b(jSONArray);
        return jSONArray;
    }

    public static String getBackupFileName(boolean z) {
        return z ? b.d() ? "x5.tbs.decouple.64" : "x5.tbs.decouple" : b.d() ? "x5.tbs.org.64" : "x5.tbs.org";
    }

    public static int getCoreShareDecoupleCoreVersion() {
        return o.a().h(c);
    }

    public static int getCoreShareDecoupleCoreVersionByContext(Context context) {
        return o.a().h(context);
    }

    public static synchronized boolean getOverSea(Context context) {
        boolean z;
        synchronized (TbsDownloader.class) {
            if (!k) {
                String str;
                StringBuilder stringBuilder;
                k = true;
                TbsDownloadConfig instance = TbsDownloadConfig.getInstance(context);
                if (instance.mPreferences.contains(TbsConfigKey.KEY_IS_OVERSEA)) {
                    j = instance.mPreferences.getBoolean(TbsConfigKey.KEY_IS_OVERSEA, false);
                    str = LOGTAG;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("[TbsDownloader.getOverSea]  first called. sOverSea = ");
                    stringBuilder.append(j);
                    TbsLog.i(str, stringBuilder.toString());
                }
                str = LOGTAG;
                stringBuilder = new StringBuilder();
                stringBuilder.append("[TbsDownloader.getOverSea]  sOverSea = ");
                stringBuilder.append(j);
                TbsLog.i(str, stringBuilder.toString());
            }
            z = j;
        }
        return z;
    }

    public static long getRetryIntervalInSeconds() {
        return l;
    }

    public static HandlerThread getsTbsHandlerThread() {
        return h;
    }

    private static boolean h() {
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(c);
        int i = instance.mPreferences.getInt(TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, 0);
        int downloadSuccessMaxRetrytimes = instance.getDownloadSuccessMaxRetrytimes();
        String str = LOGTAG;
        if (i >= downloadSuccessMaxRetrytimes) {
            TbsLog.i(str, "[TbsDownloader.needStartDownload] out of success retrytimes", true);
            i = -115;
        } else if (instance.mPreferences.getInt(TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, 0) >= instance.getDownloadFailedMaxRetrytimes()) {
            TbsLog.i(str, "[TbsDownloader.needStartDownload] out of failed retrytimes", true);
            i = -116;
        } else if (FileUtil.b(c)) {
            if (System.currentTimeMillis() - instance.mPreferences.getLong(TbsConfigKey.KEY_TBSDOWNLOAD_STARTTIME, 0) <= DateUtils.ONE_DAY_MILLIONS) {
                long j = instance.mPreferences.getLong(TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, 0);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("[TbsDownloader.needStartDownload] downloadFlow=");
                stringBuilder.append(j);
                TbsLog.i(str, stringBuilder.toString());
                if (j >= instance.getDownloadMaxflow()) {
                    TbsLog.i(str, "[TbsDownloader.needStartDownload] failed because you exceeded max flow!", true);
                    i = -120;
                }
            }
            return true;
        } else {
            TbsLog.i(str, "[TbsDownloader.needStartDownload] local rom freespace limit", true);
            i = -117;
        }
        instance.setDownloadInterruptCode(i);
        return false;
    }

    public static boolean isDownloadForeground() {
        l lVar = g;
        return lVar != null && lVar.d();
    }

    public static synchronized boolean isDownloading() {
        boolean z;
        synchronized (TbsDownloader.class) {
            String str = LOGTAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[TbsDownloader.isDownloading] is ");
            stringBuilder.append(a);
            TbsLog.i(str, stringBuilder.toString());
            z = a;
        }
        return z;
    }

    public static boolean needDownload(Context context, boolean z) {
        return needDownload(context, z, false, true, null);
    }

    public static boolean needDownload(Context context, boolean z, boolean z2, TbsDownloaderCallback tbsDownloaderCallback) {
        return needDownload(context, z, z2, true, tbsDownloaderCallback);
    }

    public static boolean needDownload(Context context, boolean z, boolean z2, boolean z3, TbsDownloaderCallback tbsDownloaderCallback) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("needDownload,process=");
        stringBuilder.append(QbSdk.getCurrentProcessName(context));
        stringBuilder.append("stack=");
        stringBuilder.append(Log.getStackTraceString(new Throwable()));
        String stringBuilder2 = stringBuilder.toString();
        String str = LOGTAG;
        TbsLog.i(str, stringBuilder2);
        TbsDownloadUpload.clear();
        TbsDownloadUpload instance = TbsDownloadUpload.getInstance(context);
        Map map = instance.a;
        Integer valueOf = Integer.valueOf(ErrorCode.NEEDDOWNLOAD_1);
        String str2 = TbsUploadKey.KEY_NEEDDOWNLOAD_CODE;
        map.put(str2, valueOf);
        instance.commit();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("[TbsDownloader.needDownload] oversea=");
        stringBuilder3.append(z);
        stringBuilder3.append(",isDownloadForeground=");
        stringBuilder3.append(z2);
        TbsLog.i(str, stringBuilder3.toString());
        TbsLog.initIfNeed(context);
        boolean z4 = o.b;
        String str3 = TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN;
        if (z4) {
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("[TbsDownloader.needDownload]#1,return ");
            stringBuilder4.append(false);
            TbsLog.i(str, stringBuilder4.toString());
            instance.a.put(str3, Integer.valueOf(ErrorCode.NEEDDOWNLOAD_FALSE_1));
            instance.commit();
            return false;
        }
        TbsLog.app_extra(str, context);
        c = context.getApplicationContext();
        TbsDownloadConfig instance2 = TbsDownloadConfig.getInstance(c);
        instance2.setDownloadInterruptCode(-100);
        if (a(c, z)) {
            d();
            if (i) {
                if (tbsDownloaderCallback != null) {
                    tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
                }
                instance2.setDownloadInterruptCode(-105);
                stringBuilder4 = new StringBuilder();
                stringBuilder4.append("[TbsDownloader.needDownload]#3,return ");
                stringBuilder4.append(false);
                TbsLog.i(str, stringBuilder4.toString());
                instance.a.put(str2, Integer.valueOf(ErrorCode.NEEDDOWNLOAD_3));
                instance.commit();
                instance.a.put(str3, Integer.valueOf(ErrorCode.NEEDDOWNLOAD_FALSE_3));
                instance.commit();
                if (tbsDownloaderCallback != null) {
                    tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
                }
                return false;
            }
            boolean z5;
            StringBuilder stringBuilder5;
            int m;
            Message obtain;
            StringBuilder stringBuilder6;
            z = a(c, z2, false);
            StringBuilder stringBuilder7 = new StringBuilder();
            stringBuilder7.append("[TbsDownloader.needDownload],needSendRequest=");
            stringBuilder7.append(z);
            TbsLog.i(str, stringBuilder7.toString());
            if (z) {
                a(z2, tbsDownloaderCallback, z3);
                instance2.setDownloadInterruptCode(-114);
            } else {
                instance.a.put(str2, Integer.valueOf(ErrorCode.NEEDDOWNLOAD_4));
                instance.commit();
            }
            d.removeMessages(102);
            Message.obtain(d, 102).sendToTarget();
            if (!QbSdk.c) {
                if (TbsShareManager.isThirdPartyApp(context)) {
                    z5 = false;
                    z2 = false;
                    stringBuilder5 = new StringBuilder();
                    stringBuilder5.append("[TbsDownloader.needDownload]#4,needDownload=");
                    stringBuilder5.append(z5);
                    stringBuilder5.append(",hasNeedDownloadKey=");
                    stringBuilder5.append(z2);
                    TbsLog.i(str, stringBuilder5.toString());
                    if (z5) {
                        m = o.a().m(c);
                        stringBuilder5 = new StringBuilder();
                        stringBuilder5.append("[TbsDownloader.needDownload]#7,tbsLocalVersion=");
                        stringBuilder5.append(m);
                        stringBuilder5.append(",needSendRequest=");
                        stringBuilder5.append(z);
                        TbsLog.i(str, stringBuilder5.toString());
                        if (!z) {
                            if (m <= 0) {
                                m = -119;
                                instance2.setDownloadInterruptCode(m);
                            }
                        }
                        d.removeMessages(103);
                        obtain = (m <= 0 || z) ? Message.obtain(d, 103, 1, 0, c) : Message.obtain(d, 103, 0, 0, c);
                        obtain.sendToTarget();
                        m = -121;
                        instance2.setDownloadInterruptCode(m);
                    } else if (h()) {
                        TbsLog.i(str, "[TbsDownloader.needDownload]#5,set needDownload = false");
                        z5 = false;
                    } else {
                        instance2.setDownloadInterruptCode(-118);
                        TbsLog.i(str, "[TbsDownloader.needDownload]#6");
                    }
                    if (!(z || tbsDownloaderCallback == null)) {
                        tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
                    }
                    stringBuilder6 = new StringBuilder();
                    stringBuilder6.append("[TbsDownloader.needDownload] needDownload=");
                    stringBuilder6.append(z5);
                    TbsLog.i(str, stringBuilder6.toString());
                    instance.a.put(str3, Integer.valueOf(z5 ? ErrorCode.NEEDDOWNLOAD_TRUE : ErrorCode.NEEDDOWNLOAD_FALSE_4));
                    instance.commit();
                    return z5;
                }
            }
            SharedPreferences sharedPreferences = instance2.mPreferences;
            str2 = TbsConfigKey.KEY_NEEDDOWNLOAD;
            z2 = sharedPreferences.contains(str2);
            stringBuilder7 = new StringBuilder();
            stringBuilder7.append("[TbsDownloader.needDownload] hasNeedDownloadKey=");
            stringBuilder7.append(z2);
            TbsLog.i(str, stringBuilder7.toString());
            z5 = (z2 || TbsShareManager.isThirdPartyApp(context)) ? instance2.mPreferences.getBoolean(str2, false) : true;
            stringBuilder5 = new StringBuilder();
            stringBuilder5.append("[TbsDownloader.needDownload]#4,needDownload=");
            stringBuilder5.append(z5);
            stringBuilder5.append(",hasNeedDownloadKey=");
            stringBuilder5.append(z2);
            TbsLog.i(str, stringBuilder5.toString());
            if (z5) {
                m = o.a().m(c);
                stringBuilder5 = new StringBuilder();
                stringBuilder5.append("[TbsDownloader.needDownload]#7,tbsLocalVersion=");
                stringBuilder5.append(m);
                stringBuilder5.append(",needSendRequest=");
                stringBuilder5.append(z);
                TbsLog.i(str, stringBuilder5.toString());
                if (z) {
                    if (m <= 0) {
                        m = -119;
                        instance2.setDownloadInterruptCode(m);
                    }
                }
                d.removeMessages(103);
                if (m <= 0) {
                }
                obtain.sendToTarget();
                m = -121;
                instance2.setDownloadInterruptCode(m);
            } else if (h()) {
                instance2.setDownloadInterruptCode(-118);
                TbsLog.i(str, "[TbsDownloader.needDownload]#6");
            } else {
                TbsLog.i(str, "[TbsDownloader.needDownload]#5,set needDownload = false");
                z5 = false;
            }
            tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            stringBuilder6 = new StringBuilder();
            stringBuilder6.append("[TbsDownloader.needDownload] needDownload=");
            stringBuilder6.append(z5);
            TbsLog.i(str, stringBuilder6.toString());
            if (z5) {
            }
            instance.a.put(str3, Integer.valueOf(z5 ? ErrorCode.NEEDDOWNLOAD_TRUE : ErrorCode.NEEDDOWNLOAD_FALSE_4));
            instance.commit();
            return z5;
        }
        stringBuilder4 = new StringBuilder();
        stringBuilder4.append("[TbsDownloader.needDownload]#2,return ");
        stringBuilder4.append(false);
        TbsLog.i(str, stringBuilder4.toString());
        instance.a.put(str2, Integer.valueOf(ErrorCode.NEEDDOWNLOAD_2));
        instance.commit();
        instance.a.put(str3, Integer.valueOf(ErrorCode.NEEDDOWNLOAD_FALSE_2));
        instance.commit();
        if (tbsDownloaderCallback != null) {
            tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
        }
        return false;
    }

    public static boolean needDownloadDecoupleCore() {
        if (TbsShareManager.isThirdPartyApp(c) || a(c)) {
            return false;
        }
        if (System.currentTimeMillis() - TbsDownloadConfig.getInstance(c).mPreferences.getLong(TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, 0) < TbsDownloadConfig.getInstance(c).getRetryInterval() * 1000) {
            return false;
        }
        int i = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
        return (i <= 0 || i == o.a().h(c) || TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) == i) ? false : true;
    }

    public static boolean needSendRequest(Context context, boolean z) {
        c = context.getApplicationContext();
        TbsLog.initIfNeed(context);
        if (!a(c, z)) {
            return false;
        }
        int m = o.a().m(context);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[TbsDownloader.needSendRequest] localTbsVersion=");
        stringBuilder.append(m);
        String stringBuilder2 = stringBuilder.toString();
        String str = LOGTAG;
        TbsLog.i(str, stringBuilder2);
        if (m > 0) {
            return false;
        }
        z = true;
        if (a(c, false, true)) {
            return true;
        }
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(c);
        SharedPreferences sharedPreferences = instance.mPreferences;
        String str2 = TbsConfigKey.KEY_NEEDDOWNLOAD;
        boolean contains = sharedPreferences.contains(str2);
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("[TbsDownloader.needSendRequest] hasNeedDownloadKey=");
        stringBuilder3.append(contains);
        TbsLog.i(str, stringBuilder3.toString());
        boolean z2 = !contains ? true : instance.mPreferences.getBoolean(str2, false);
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("[TbsDownloader.needSendRequest] needDownload=");
        stringBuilder4.append(z2);
        TbsLog.i(str, stringBuilder4.toString());
        if (!z2 || !h()) {
            z = false;
        }
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append("[TbsDownloader.needSendRequest] ret=");
        stringBuilder5.append(z);
        TbsLog.i(str, stringBuilder5.toString());
        return z;
    }

    public static void pauseDownload() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("called pauseDownload,downloader=");
        stringBuilder.append(g);
        TbsLog.i(LOGTAG, stringBuilder.toString());
        l lVar = g;
        if (lVar != null) {
            lVar.e();
        }
    }

    public static void resumeDownload() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("called resumeDownload,downloader=");
        stringBuilder.append(g);
        TbsLog.i(LOGTAG, stringBuilder.toString());
        Handler handler = d;
        if (handler != null) {
            handler.removeMessages(109);
            d.sendEmptyMessage(109);
        }
    }

    public static void setAppContext(Context context) {
        if (context != null && context.getApplicationContext() != null) {
            c = context.getApplicationContext();
        }
    }

    public static void setRetryIntervalInSeconds(Context context, long j) {
        if (context != null) {
            if (context.getApplicationInfo().packageName.equals("com.tencent.qqlive")) {
                l = j;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("mRetryIntervalInSeconds is ");
            stringBuilder.append(l);
            TbsLog.i(LOGTAG, stringBuilder.toString());
        }
    }

    public static boolean startDecoupleCoreIfNeeded() {
        String str = LOGTAG;
        TbsLog.i(str, "startDecoupleCoreIfNeeded ");
        if (TbsShareManager.isThirdPartyApp(c)) {
            return false;
        }
        TbsLog.i(str, "startDecoupleCoreIfNeeded #1");
        if (a(c) || d == null) {
            return false;
        }
        TbsLog.i(str, "startDecoupleCoreIfNeeded #2");
        SharedPreferences sharedPreferences = TbsDownloadConfig.getInstance(c).mPreferences;
        String str2 = TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE;
        long j = sharedPreferences.getLong(str2, 0);
        if (System.currentTimeMillis() - j < TbsDownloadConfig.getInstance(c).getRetryInterval() * 1000) {
            return false;
        }
        StringBuilder stringBuilder;
        TbsLog.i(str, "startDecoupleCoreIfNeeded #3");
        int i = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
        if (i <= 0 || i == o.a().h(c)) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("startDecoupleCoreIfNeeded no need, deCoupleCoreVersion is ");
            stringBuilder.append(i);
            stringBuilder.append(" getTbsCoreShareDecoupleCoreVersion is ");
            i = o.a().h(c);
        } else {
            SharedPreferences sharedPreferences2 = TbsDownloadConfig.getInstance(c).mPreferences;
            String str3 = TbsConfigKey.KEY_TBS_DOWNLOAD_V;
            if (sharedPreferences2.getInt(str3, 0) == i) {
                sharedPreferences2 = TbsDownloadConfig.getInstance(c).mPreferences;
                String str4 = TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE;
                if (sharedPreferences2.getInt(str4, 0) != 1) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("startDecoupleCoreIfNeeded no need, KEY_TBS_DOWNLOAD_V is ");
                    stringBuilder.append(TbsDownloadConfig.getInstance(c).mPreferences.getInt(str3, 0));
                    stringBuilder.append(" deCoupleCoreVersion is ");
                    stringBuilder.append(i);
                    stringBuilder.append(" KEY_TBS_DOWNLOAD_V_TYPE is ");
                    i = TbsDownloadConfig.getInstance(c).mPreferences.getInt(str4, 0);
                }
            }
            TbsLog.i(str, "startDecoupleCoreIfNeeded #4");
            a = true;
            d.removeMessages(108);
            Message obtain = Message.obtain(d, 108, QbSdk.m);
            obtain.arg1 = 0;
            obtain.sendToTarget();
            TbsDownloadConfig.getInstance(c).mSyncMap.put(str2, Long.valueOf(System.currentTimeMillis()));
            return true;
        }
        stringBuilder.append(i);
        TbsLog.i(str, stringBuilder.toString());
        return false;
    }

    public static void startDownload(Context context) {
        startDownload(context, false);
    }

    public static synchronized void startDownload(Context context, boolean z) {
        synchronized (TbsDownloader.class) {
            TbsDownloadUpload instance = TbsDownloadUpload.getInstance(context);
            instance.a.put(TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf(ErrorCode.STARTDOWNLOAD_1));
            instance.commit();
            String str = LOGTAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[TbsDownloader.startDownload] sAppContext=");
            stringBuilder.append(c);
            TbsLog.i(str, stringBuilder.toString());
            if (o.b) {
                instance.a.put(TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf(161));
                instance.commit();
                return;
            }
            int i = 1;
            a = true;
            c = context.getApplicationContext();
            TbsDownloadConfig.getInstance(c).setDownloadInterruptCode(-200);
            if (VERSION.SDK_INT < 8) {
                QbSdk.m.onDownloadFinish(110);
                TbsDownloadConfig.getInstance(c).setDownloadInterruptCode(-201);
                instance.a.put(TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf(162));
                instance.commit();
                return;
            }
            d();
            if (i) {
                QbSdk.m.onDownloadFinish(121);
                TbsDownloadConfig.getInstance(c).setDownloadInterruptCode(-202);
                instance.a.put(TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf(163));
                instance.commit();
                return;
            }
            if (z) {
                stopDownload();
            }
            d.removeMessages(101);
            d.removeMessages(100);
            Message obtain = Message.obtain(d, 101, QbSdk.m);
            if (!z) {
                i = 0;
            }
            obtain.arg1 = i;
            obtain.sendToTarget();
        }
    }

    public static void stopDownload() {
        if (!i) {
            TbsLog.i(LOGTAG, "[TbsDownloader.stopDownload]");
            l lVar = g;
            if (lVar != null) {
                lVar.b();
            }
            Handler handler = d;
            if (handler != null) {
                handler.removeMessages(100);
                d.removeMessages(101);
                d.removeMessages(108);
            }
        }
    }
}
