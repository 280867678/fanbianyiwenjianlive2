package cn.jiguang.p121k;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p111bq.C1150d;
import cn.jiguang.p125o.AbstractRunnableC1233e;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p136z.C1290a;
import cn.jiguang.p136z.C1295c;
import cn.jiguang.p136z.C1298f;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.huawei.hms.framework.common.ContainerUtils;
import com.wasai.apk.socket.ConnectManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;
import org.json.JSONObject;

/* renamed from: cn.jiguang.k.e */
/* loaded from: classes.dex */
public class C1215e {

    /* renamed from: g */
    private static String f6206g;

    /* renamed from: b */
    private static final String f6201b = C1290a.m18826b(new byte[]{85, 118, 97, 33, 60, 84, 32, 0, 98, 46, 73, 85, 85, 116, 18, 44});

    /* renamed from: c */
    private static final String f6202c = C1290a.m18826b(new byte[]{88, 84, 109, 120, 101, 43, 31, 15, 122, 109, 37, 116, 7, 21, 125, 61, 56, 123, 64, 85, 106, 96, 56, 114, 94, 15, 110, 97, 57, 96, SocksProxyConstants.V4_REPLY_REQUEST_GRANTED, 17, 33, 103, 102});

    /* renamed from: a */
    public static String f6200a = "";

    /* renamed from: d */
    private static long f6203d = 0;

    /* renamed from: e */
    private static long f6204e = 43200;

    /* renamed from: f */
    private static String f6205f = "";

    /* renamed from: h */
    private static boolean f6207h = false;

    /* renamed from: cn.jiguang.k.e$a */
    /* loaded from: classes.dex */
    public static class C1216a extends AbstractRunnableC1233e {

        /* renamed from: a */
        private Context f6208a;

        C1216a(Context context) {
            this.f6208a = context;
            this.f6278b = "FolderMapConfAction";
        }

        @Override // cn.jiguang.p125o.AbstractRunnableC1233e
        /* renamed from: a */
        public void mo18816a() {
            JSONObject c;
            Context context = this.f6208a;
            if (context == null) {
                C0972a.m20675e("JActFolderConfManager", "request folder map config, context is null");
            } else if (!C1215e.m19248e(context)) {
                C0972a.m20678b("JActFolderConfManager", "not config request business time.");
            } else {
                String f = C1215e.m19247f(this.f6208a);
                if (!TextUtils.isEmpty(f) && (c = C1215e.m19251c(this.f6208a, f)) != null) {
                    long optLong = c.optLong("req_gap");
                    String optString = c.optString("af");
                    String optString2 = c.optString("sign", "");
                    C1215e.m19258b(this.f6208a, optLong);
                    if (TextUtils.isEmpty(optString) || "null".equals(optString)) {
                        C0972a.m20678b("JActFolderConfManager", "recv config data is null");
                    } else if ("-1".equals(optString)) {
                        C1295c.m18806d(this.f6208a, "afm.cache");
                        String unused = C1215e.f6205f = "";
                    } else {
                        if (TextUtils.isEmpty(C1215e.f6206g)) {
                            String unused2 = C1215e.f6205f = optString;
                        } else {
                            HashMap<String, List<String>> hashMap = new HashMap<>();
                            if (!C1215e.f6207h) {
                                hashMap = C1215e.m19264a(C1215e.m19259b(this.f6208a));
                            }
                            hashMap.putAll(C1215e.m19264a(optString));
                            String unused3 = C1215e.f6205f = C1215e.m19254b(hashMap);
                        }
                        C1295c.m18814a(this.f6208a, "afm.cache", C1150d.m19736a(C1215e.f6205f));
                        C1215e.m19249d(this.f6208a, optString2);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static String m19263a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            byte[] decode = Base64.decode(str, 2);
            if (z) {
                decode = C1298f.m18796b(decode);
            }
            return new String(C1150d.m19729a(decode, f6201b, f6201b, false));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static String m19261a(List<String> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i != list.size() - 1) {
                sb.append(ContainerUtils.FIELD_DELIMITER);
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static HashMap<String, List<String>> m19264a(String str) {
        HashMap<String, List<String>> hashMap = new HashMap<>();
        try {
        } catch (Throwable th) {
            C0972a.m20675e("JActFolderConfManager", "parse package folder map data config failed, " + th.getMessage());
        }
        if (TextUtils.isEmpty(str)) {
            return hashMap;
        }
        for (String str2 : str.split("&&")) {
            String[] split = str2.split(ContainerUtils.FIELD_DELIMITER);
            String str3 = split[0];
            String str4 = split[1];
            if (!TextUtils.isEmpty(str3)) {
                hashMap.put(str4, Arrays.asList(str3.split("@")));
            }
        }
        C0972a.m20678b("JActFolderConfManager", "parse package folder config, data: " + str + ", folder size: " + hashMap.size());
        return hashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018 A[Catch: Throwable -> 0x005a, TryCatch #0 {Throwable -> 0x005a, blocks: (B:2:0x0000, B:4:0x000a, B:10:0x0018, B:12:0x0027, B:15:0x002e), top: B:20:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    @android.annotation.TargetApi(16)
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static org.json.JSONObject m19265a(android.content.Context r5, java.lang.String r6, long r7) {
        /*
            java.lang.String r0 = "android.permission.READ_EXTERNAL_STORAGE"
            boolean r0 = cn.jiguang.p125o.C1232d.m19125a(r5, r0)     // Catch: Throwable -> 0x005a
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L_0x0015
            java.lang.String r0 = "android.permission.WRITE_EXTERNAL_STORAGE"
            boolean r0 = cn.jiguang.p125o.C1232d.m19125a(r5, r0)     // Catch: Throwable -> 0x005a
            if (r0 == 0) goto L_0x0013
            goto L_0x0015
        L_0x0013:
            r0 = 0
            goto L_0x0016
        L_0x0015:
            r0 = 1
        L_0x0016:
            if (r2 != r0) goto L_0x0025
            cn.jiguang.common.app.helper.a r3 = cn.jiguang.common.app.helper.C1166a.m19647a()     // Catch: Throwable -> 0x005a
            java.util.List r3 = r3.m19637d(r5)     // Catch: Throwable -> 0x005a
            java.lang.String r3 = m19261a(r3)     // Catch: Throwable -> 0x005a
            goto L_0x0027
        L_0x0025:
            java.lang.String r3 = ""
        L_0x0027:
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: Throwable -> 0x005a
            if (r4 != 0) goto L_0x002e
            r1 = 1
        L_0x002e:
            cn.jiguang.p121k.C1215e.f6207h = r1     // Catch: Throwable -> 0x005a
            m19246g(r5)     // Catch: Throwable -> 0x005a
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: Throwable -> 0x005a
            r5.<init>()     // Catch: Throwable -> 0x005a
            java.lang.String r1 = "appkey"
            r5.put(r1, r6)     // Catch: Throwable -> 0x005a
            java.lang.String r6 = "uid"
            r5.put(r6, r7)     // Catch: Throwable -> 0x005a
            java.lang.String r6 = "can_read"
            r5.put(r6, r0)     // Catch: Throwable -> 0x005a
            java.lang.String r6 = "sign"
            java.lang.String r7 = cn.jiguang.p121k.C1215e.f6206g     // Catch: Throwable -> 0x005a
            r5.put(r6, r7)     // Catch: Throwable -> 0x005a
            java.lang.String r6 = "al"
            r5.put(r6, r3)     // Catch: Throwable -> 0x005a
            java.lang.String r6 = "ver"
            r7 = 2
            r5.put(r6, r7)     // Catch: Throwable -> 0x005a
            return r5
        L_0x005a:
            r5 = move-exception
            java.lang.String r6 = "JActFolderConfManager"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "package app list probe req data failed, "
            r7.append(r8)
            java.lang.String r5 = r5.getMessage()
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            cn.jiguang.p085ar.C0972a.m20675e(r6, r5)
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p121k.C1215e.m19265a(android.content.Context, java.lang.String, long):org.json.JSONObject");
    }

    /* renamed from: a */
    public static void m19268a(Context context) {
        C1232d.m19109b(new C1216a(context));
    }

    /* renamed from: b */
    public static synchronized String m19259b(Context context) {
        synchronized (C1215e.class) {
            if (!TextUtils.isEmpty(f6205f)) {
                return f6205f;
            }
            String c = C1295c.m18807c(context, "afm.cache");
            if (!TextUtils.isEmpty(c)) {
                f6205f = C1150d.m19727b(c);
            }
            return f6205f;
        }
    }

    /* renamed from: b */
    private static String m19255b(String str, boolean z) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            if (z) {
                bytes = C1298f.m18798a(bytes);
            }
            return Base64.encodeToString(C1150d.m19729a(bytes, f6201b, f6201b, true), 2);
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m19254b(HashMap<String, List<String>> hashMap) {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList(hashMap.keySet());
        for (int i = 0; i < arrayList.size(); i++) {
            String str = (String) arrayList.get(i);
            List<String> list = hashMap.get(str);
            if (list != null && !list.isEmpty()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    sb.append(list.get(i2));
                    if (i2 != list.size() - 1) {
                        sb.append("@");
                    }
                }
                sb.append(ContainerUtils.FIELD_DELIMITER);
                sb.append(str);
                if (i != arrayList.size() - 1) {
                    sb.append("&&");
                }
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m19258b(Context context, long j) {
        f6203d = System.currentTimeMillis();
        long max = Math.max(600L, j);
        SharedPreferences sharedPreferences = context.getSharedPreferences("cn.jiguang.common", 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong("fd_last_time", f6203d).putLong("fd_internal_time", max).apply();
        }
        f6204e = max;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static JSONObject m19251c(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String a = m19263a(str, true);
            JSONObject jSONObject = new JSONObject(a);
            C0972a.m20678b("JActFolderConfManager", "decode success, server active Config:" + a);
            int optInt = jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE);
            String optString = jSONObject.optString(ConnectManager.MESSAGE);
            if (optInt == 2000) {
                JSONObject optJSONObject = jSONObject.optJSONObject("data");
                if (optJSONObject == null) {
                    return null;
                }
                long optLong = optJSONObject.optLong("req_gap");
                String optString2 = optJSONObject.optString("af");
                String optString3 = optJSONObject.optString("sign", "");
                C0972a.m20678b("JActFolderConfManager", "server folder config, internal: " + optLong + ", content: " + optString2 + ", sign: " + optString3);
                return optJSONObject;
            }
            C0972a.m20678b("JActFolderConfManager", "[refreshConfigData] data config code:" + optInt + " msg:" + optString);
            return null;
        } catch (Throwable unused) {
            C0972a.m20675e("JActFolderConfManager", "[refreshConfigData] refreshConfigData failed, errMsg: " + str);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m19249d(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("cn.jiguang.common", 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("req_sign", str).apply();
        }
        f6206g = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static boolean m19248e(Context context) {
        SharedPreferences sharedPreferences;
        if (f6203d == 0 && (sharedPreferences = context.getSharedPreferences("cn.jiguang.common", 0)) != null) {
            f6203d = sharedPreferences.getLong("fd_last_time", 0L);
            f6204e = sharedPreferences.getLong("fd_internal_time", 43200L);
        }
        return System.currentTimeMillis() - f6203d >= f6204e * 1000;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:53:0x019a
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static java.lang.String m19247f(android.content.Context r8) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p121k.C1215e.m19247f(android.content.Context):java.lang.String");
    }

    /* renamed from: g */
    private static void m19246g(Context context) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(f6206g) && (sharedPreferences = context.getSharedPreferences("cn.jiguang.common", 0)) != null) {
            f6206g = sharedPreferences.getString("req_sign", "");
        }
    }
}
