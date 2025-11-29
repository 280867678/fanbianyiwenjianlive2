package cn.jpush.android.p158r;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p141ad.C1324c;
import cn.jpush.android.p141ad.C1333i;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.r.c */
/* loaded from: classes.dex */
public class C1414c {

    /* renamed from: a */
    private static String f6909a = "apk_res";

    /* renamed from: b */
    private static String f6910b = "";

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
        if (r1 != null) goto L_0x001f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
        if (r1 != null) goto L_0x001f;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m18163a() {
        /*
            java.lang.String r0 = cn.jpush.android.p158r.C1414c.f6910b
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x000b
            java.lang.String r0 = cn.jpush.android.p158r.C1414c.f6910b
            return r0
        L_0x000b:
            java.lang.String r0 = ""
            android.content.Context r1 = cn.jpush.android.local.JPushConstants.mApplicationContext     // Catch: Throwable -> 0x0057
            if (r1 == 0) goto L_0x0057
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: Throwable -> 0x0057
            r3 = 24
            if (r2 >= r3) goto L_0x0024
            java.lang.String r2 = "jpush_apks"
            java.io.File r1 = r1.getExternalFilesDir(r2)     // Catch: Throwable -> 0x0057
            if (r1 == 0) goto L_0x0057
        L_0x001f:
            java.lang.String r0 = r1.getAbsolutePath()     // Catch: Throwable -> 0x0057
            goto L_0x0057
        L_0x0024:
            android.content.pm.ProviderInfo r2 = cn.jpush.android.p141ad.C1320a.m18635j(r1)     // Catch: Throwable -> 0x0057
            if (r2 == 0) goto L_0x002e
            java.lang.String r0 = m18161a(r1, r2)     // Catch: Throwable -> 0x0057
        L_0x002e:
            boolean r3 = android.text.TextUtils.isEmpty(r0)     // Catch: Throwable -> 0x0057
            if (r3 == 0) goto L_0x0057
            if (r2 == 0) goto L_0x004e
            java.lang.String r2 = "InAppDownloadConfig"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: Throwable -> 0x0057
            r3.<init>()     // Catch: Throwable -> 0x0057
            java.lang.String r4 = "parse xml download file path failed, buildVersion: "
            r3.append(r4)     // Catch: Throwable -> 0x0057
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: Throwable -> 0x0057
            r3.append(r4)     // Catch: Throwable -> 0x0057
            java.lang.String r3 = r3.toString()     // Catch: Throwable -> 0x0057
            cn.jpush.android.helper.Logger.m18388w(r2, r3)     // Catch: Throwable -> 0x0057
        L_0x004e:
            java.lang.String r2 = "jpush_apks"
            java.io.File r1 = r1.getExternalFilesDir(r2)     // Catch: Throwable -> 0x0057
            if (r1 == 0) goto L_0x0057
            goto L_0x001f
        L_0x0057:
            java.lang.String r1 = "InAppDownloadConfig"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "download path: "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            cn.jpush.android.helper.Logger.m18398d(r1, r2)
            cn.jpush.android.p158r.C1414c.f6910b = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p158r.C1414c.m18163a():java.lang.String");
    }

    /* renamed from: a */
    private static String m18161a(Context context, ProviderInfo providerInfo) {
        String str;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Logger.m18388w("InAppDownloadConfig", "[parseXmlFileMetaData] getPackageManager pm is null");
                return "";
            }
            ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(providerInfo.authority, 128);
            if (resolveContentProvider == null) {
                Logger.m18387ww("InAppDownloadConfig", "[resolveContentProvider] provider info is null");
                return "";
            } else if (resolveContentProvider.metaData == null) {
                Logger.m18387ww("InAppDownloadConfig", "get metaData from resolveContentProvider is null");
                return "";
            } else {
                XmlResourceParser loadXmlMetaData = resolveContentProvider.loadXmlMetaData(packageManager, "android.support.FILE_PROVIDER_PATHS");
                if (loadXmlMetaData == null) {
                    Logger.m18387ww("InAppDownloadConfig", "Missing android.support.FILE_PROVIDER_PATHS meta-data");
                    return "";
                }
                HashMap hashMap = new HashMap();
                File file = null;
                while (true) {
                    int next = loadXmlMetaData.next();
                    boolean z = true;
                    if (next == 1) {
                        break;
                    } else if (next == 2) {
                        String name = loadXmlMetaData.getName();
                        String attributeValue = loadXmlMetaData.getAttributeValue(null, "name");
                        String attributeValue2 = loadXmlMetaData.getAttributeValue(null, "path");
                        if (!"root-path".equals(name)) {
                            if ("files-path".equals(name)) {
                                file = context.getFilesDir();
                            } else if ("cache-path".equals(name)) {
                                file = context.getCacheDir();
                            } else if ("external-path".equals(name)) {
                                file = Environment.getExternalStorageDirectory();
                            } else if ("external-files-path".equals(name)) {
                                file = context.getExternalFilesDir(attributeValue2);
                                z = false;
                            } else if ("external-cache-path".equals(name)) {
                                file = context.getExternalCacheDir();
                            } else if (Build.VERSION.SDK_INT >= 21 && "external-media-path".equals(name)) {
                                File[] externalMediaDirs = context.getExternalMediaDirs();
                                if (externalMediaDirs.length > 0) {
                                    file = externalMediaDirs[0];
                                }
                            }
                        }
                        if (file != null) {
                            if (z) {
                                str = file.getAbsolutePath() + File.separator + attributeValue2;
                            } else {
                                str = file.getAbsolutePath();
                            }
                            if (!attributeValue2.equals("jpush_apks")) {
                                str = str + File.separator + "jpush_apks";
                            }
                            Logger.m18398d("InAppDownloadConfig", "tag: " + name + ", name: " + attributeValue + ", userPath: " + attributeValue2 + ", apkPath: " + str);
                            hashMap.put(name, str);
                        }
                    }
                }
                if (hashMap.size() <= 0) {
                    return "";
                }
                String str2 = (String) hashMap.get("external-files-path");
                if (TextUtils.isEmpty(str2)) {
                    str2 = (String) hashMap.get("external-cache-path");
                    if (TextUtils.isEmpty(str2)) {
                        str2 = (String) hashMap.get("external-media-path");
                        if (TextUtils.isEmpty(str2)) {
                            str2 = (String) hashMap.get("files-path");
                            if (TextUtils.isEmpty(str2)) {
                                str2 = (String) hashMap.get("cache-path");
                                if (TextUtils.isEmpty(str2)) {
                                    str2 = (String) hashMap.get("external-path");
                                }
                            }
                        }
                    }
                }
                Logger.m18398d("InAppDownloadConfig", "apk download path: " + str2);
                return str2;
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadConfig", "parse provider meta-data failed, " + th.getMessage());
            return "";
        }
    }

    /* renamed from: a */
    public static LinkedHashMap<String, C1416d> m18162a(Context context) {
        Throwable th;
        LinkedHashMap<String, C1416d> linkedHashMap = new LinkedHashMap<>();
        if (context == null) {
            Logger.m18388w("InAppDownloadConfig", "unexcepted , context is null");
            return linkedHashMap;
        }
        FileInputStream fileInputStream = null;
        try {
            File a = C1324c.m18618a(context, "dl.cfg.cache");
            if (a != null && a.exists()) {
                FileInputStream fileInputStream2 = new FileInputStream(a);
                try {
                    JSONObject jSONObject = new JSONObject(new String(C1333i.m18577a((InputStream) fileInputStream2)));
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        C1416d a2 = C1416d.m18156a(jSONObject.getJSONObject(keys.next()).toString());
                        if (a2 != null) {
                            linkedHashMap.put(C1320a.m18645d(a2.f6912b), a2);
                        }
                    }
                    Logger.m18398d("InAppDownloadConfig", "[readDownloadConfig] config json: " + jSONObject.toString());
                    fileInputStream = fileInputStream2;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    try {
                        Logger.m18388w("InAppDownloadConfig", "load objects error:" + th.getMessage());
                        return linkedHashMap;
                    } finally {
                        C1333i.m18578a((Closeable) fileInputStream);
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static LinkedHashMap<String, C1416d> m18159a(LinkedHashMap<String, C1416d> linkedHashMap) {
        LinkedHashMap<String, C1416d> linkedHashMap2 = new LinkedHashMap<>();
        try {
            ArrayList<Map.Entry> arrayList = new ArrayList(linkedHashMap.entrySet());
            Collections.sort(arrayList, new Comparator<Map.Entry<String, C1416d>>() { // from class: cn.jpush.android.r.c.1
                /* renamed from: a */
                public int compare(Map.Entry<String, C1416d> entry, Map.Entry<String, C1416d> entry2) {
                    if (entry2.getValue().f6923m > entry.getValue().f6923m) {
                        return 1;
                    }
                    return entry2.getValue().f6923m < entry.getValue().f6923m ? -1 : 0;
                }
            });
            for (Map.Entry entry : arrayList) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadConfig", "sort file map filed. error: " + th.getMessage());
        }
        return linkedHashMap2;
    }

    /* renamed from: a */
    public static void m18160a(Context context, LinkedHashMap<String, C1416d> linkedHashMap) {
        try {
            File a = C1324c.m18618a(context, "dl.cfg.cache");
            if (a != null) {
                JSONObject jSONObject = new JSONObject();
                int i = 0;
                if (linkedHashMap.values().size() >= 3) {
                    linkedHashMap = m18159a(linkedHashMap);
                }
                for (Map.Entry<String, C1416d> entry : linkedHashMap.entrySet()) {
                    C1416d value = entry.getValue();
                    if (i < 3) {
                        jSONObject.put(entry.getKey(), new JSONObject(value.m18152e()));
                    } else {
                        String b = value.m18155b();
                        File file = new File(b);
                        if (file.exists() && file.isFile()) {
                            file.delete();
                            Logger.m18398d("InAppDownloadConfig", "exceed max template cache count, delete old template file: " + b + ", maxCacheCount: 3");
                        }
                    }
                    i++;
                }
                Logger.m18398d("InAppDownloadConfig", "[saveDownloadConfig] cache config info: " + jSONObject.toString() + ", size: " + linkedHashMap.values().size());
                C1324c.m18612a(a.getAbsolutePath(), jSONObject.toString());
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadConfig", "save download config to file failed. error: " + th.getMessage());
        }
    }
}
