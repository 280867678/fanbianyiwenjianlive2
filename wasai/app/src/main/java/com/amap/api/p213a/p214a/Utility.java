package com.amap.api.p213a.p214a;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import com.tencent.imsdk.BaseConstants;
import com.tencent.open.SocialConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.amap.api.a.a.bf */
/* loaded from: classes.dex */
public class Utility {
    /* renamed from: a */
    public static void m15975a(String str) {
    }

    /* renamed from: a */
    public static long m15978a() {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return 0L;
        }
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return statFs.getFreeBlocks() * statFs.getBlockSize();
    }

    /* renamed from: a */
    public static List<OfflineMapProvince> m15974a(String str, Context context) throws JSONException {
        if (str == null || "".equals(str)) {
            return new ArrayList();
        }
        return m15972a(new JSONObject(str), context);
    }

    /* renamed from: a */
    public static List<OfflineMapProvince> m15972a(JSONObject jSONObject, Context context) throws JSONException {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        ArrayList arrayList = new ArrayList();
        if (!jSONObject.has("result")) {
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("result", new JSONObject().put("offlinemap_with_province_vfour", jSONObject));
                m15964c(jSONObject4.toString(), context);
                jSONObject2 = jSONObject4.optJSONObject("result");
            } catch (JSONException e) {
                JSONObject optJSONObject = jSONObject.optJSONObject("result");
                SDKLogHandler.m14807c(e, "Utility", "parseJson");
                e.printStackTrace();
                jSONObject2 = optJSONObject;
            }
        } else {
            jSONObject2 = jSONObject.optJSONObject("result");
        }
        if (jSONObject2 != null) {
            JSONObject optJSONObject2 = jSONObject2.optJSONObject("offlinemap_with_province_vfour");
            if (optJSONObject2 == null) {
                return arrayList;
            }
            jSONObject3 = optJSONObject2.optJSONObject("offlinemapinfo_with_province");
        } else {
            jSONObject3 = jSONObject.optJSONObject("offlinemapinfo_with_province");
        }
        if (jSONObject3 == null) {
            return arrayList;
        }
        if (jSONObject3.has("version")) {
            OfflineDownloadManager.f8635d = m15971a(jSONObject3, "version");
        }
        JSONArray optJSONArray = jSONObject3.optJSONArray("provinces");
        if (optJSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            JSONObject optJSONObject3 = optJSONArray.optJSONObject(i);
            if (optJSONObject3 != null) {
                arrayList.add(m15973a(optJSONObject3));
            }
        }
        JSONArray optJSONArray2 = jSONObject3.optJSONArray("others");
        JSONObject jSONObject5 = null;
        if (optJSONArray2 != null && optJSONArray2.length() > 0) {
            jSONObject5 = optJSONArray2.getJSONObject(0);
        }
        if (jSONObject5 == null) {
            return arrayList;
        }
        arrayList.add(m15973a(jSONObject5));
        return arrayList;
    }

    /* renamed from: a */
    public static OfflineMapProvince m15973a(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        OfflineMapProvince offlineMapProvince = new OfflineMapProvince();
        offlineMapProvince.setUrl(m15971a(jSONObject, SocialConstants.PARAM_URL));
        offlineMapProvince.setProvinceName(m15971a(jSONObject, "name"));
        offlineMapProvince.setJianpin(m15971a(jSONObject, "jianpin"));
        offlineMapProvince.setPinyin(m15971a(jSONObject, "pinyin"));
        offlineMapProvince.setProvinceCode(m15962d(m15971a(jSONObject, "adcode")));
        offlineMapProvince.setVersion(m15971a(jSONObject, "version"));
        offlineMapProvince.setSize(Long.parseLong(m15971a(jSONObject, "size")));
        offlineMapProvince.setCityList(m15967b(jSONObject));
        return offlineMapProvince;
    }

    /* renamed from: d */
    private static String m15962d(String str) {
        return "000001".equals(str) ? "100000" : str;
    }

    /* renamed from: b */
    public static ArrayList<OfflineMapCity> m15967b(JSONObject jSONObject) throws JSONException {
        JSONArray optJSONArray = jSONObject.optJSONArray("cities");
        ArrayList<OfflineMapCity> arrayList = new ArrayList<>();
        if (optJSONArray == null) {
            return arrayList;
        }
        if (optJSONArray.length() == 0) {
            arrayList.add(m15963c(jSONObject));
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                arrayList.add(m15963c(optJSONObject));
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static OfflineMapCity m15963c(JSONObject jSONObject) throws JSONException {
        OfflineMapCity offlineMapCity = new OfflineMapCity();
        offlineMapCity.setAdcode(m15962d(m15971a(jSONObject, "adcode")));
        offlineMapCity.setUrl(m15971a(jSONObject, SocialConstants.PARAM_URL));
        offlineMapCity.setCity(m15971a(jSONObject, "name"));
        offlineMapCity.setCode(m15971a(jSONObject, "citycode"));
        offlineMapCity.setPinyin(m15971a(jSONObject, "pinyin"));
        offlineMapCity.setJianpin(m15971a(jSONObject, "jianpin"));
        offlineMapCity.setVersion(m15971a(jSONObject, "version"));
        offlineMapCity.setSize(Long.parseLong(m15971a(jSONObject, "size")));
        return offlineMapCity;
    }

    /* renamed from: a */
    public static long m15976a(File file) {
        long j;
        if (!file.isDirectory()) {
            return file.length();
        }
        long j2 = 0;
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return 0L;
        }
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                j = m15976a(file2);
            } else {
                j = file2.length();
            }
            j2 += j;
        }
        return j2;
    }

    /* renamed from: b */
    public static boolean m15970b(File file) throws IOException, Exception {
        if (file == null || !file.exists()) {
            return false;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (int i = 0; i < listFiles.length; i++) {
                if (listFiles[i].isFile()) {
                    if (!listFiles[i].delete()) {
                        return false;
                    }
                } else if (!m15970b(listFiles[i])) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* renamed from: a */
    public static String m15977a(Context context, String str) {
        try {
            return C2044en.m15408a(ResourcesUtil.m15467a(context).open(str));
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "MapDownloadManager", "readOfflineAsset");
            th.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* renamed from: c */
    public static String m15966c(File file) {
        FileInputStream fileInputStream;
        Throwable th;
        BufferedReader bufferedReader;
        FileNotFoundException e;
        IOException e2;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            try {
                try {
                    fileInputStream = new FileInputStream((File) file);
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (FileNotFoundException e3) {
                e = e3;
                bufferedReader = null;
                fileInputStream = null;
            } catch (IOException e4) {
                e2 = e4;
                bufferedReader = null;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                file = 0;
                fileInputStream = null;
            }
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, "utf-8"));
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        stringBuffer.append(readLine);
                    } catch (FileNotFoundException e5) {
                        e = e5;
                        SDKLogHandler.m14807c(e, "MapDownloadManager", "readOfflineSD filenotfound");
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                            }
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return null;
                    } catch (IOException e7) {
                        e2 = e7;
                        SDKLogHandler.m14807c(e2, "MapDownloadManager", "readOfflineSD io");
                        e2.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e8) {
                                e8.printStackTrace();
                            }
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return null;
                    }
                }
                String stringBuffer2 = stringBuffer.toString();
                try {
                    bufferedReader.close();
                } catch (IOException e9) {
                    e9.printStackTrace();
                }
                try {
                    fileInputStream.close();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
                return stringBuffer2;
            } catch (FileNotFoundException e11) {
                e = e11;
                bufferedReader = null;
            } catch (IOException e12) {
                e2 = e12;
                bufferedReader = null;
            } catch (Throwable th4) {
                th = th4;
                file = 0;
                if (file != 0) {
                    try {
                        file.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                }
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e15) {
            e15.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m15968b(String str, Context context) throws IOException, Exception {
        File[] listFiles = new File(C2044en.m15379c(context)).listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                if (file.exists() && file.getName().contains(str)) {
                    m15970b(file);
                }
            }
            m15969b(C2044en.m15379c(context));
        }
    }

    /* renamed from: b */
    public static void m15969b(String str) {
        File[] listFiles;
        File file = new File(str);
        if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (file2.exists() && file2.isDirectory()) {
                    String[] list = file2.list();
                    if (list == null) {
                        file2.delete();
                    } else if (list.length == 0) {
                        file2.delete();
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static String m15971a(JSONObject jSONObject, String str) throws JSONException {
        return (jSONObject != null && jSONObject.has(str) && !"[]".equals(jSONObject.getString(str))) ? jSONObject.optString(str).trim() : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* renamed from: c */
    public static void m15964c(String str, Context context) {
        FileNotFoundException e;
        IOException e2;
        FileOutputStream fileOutputStream;
        if (!"".equals(C2044en.m15379c(context))) {
            File file = new File(C2044en.m15379c(context) + "offlinemapv4.png");
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (IOException e3) {
                    SDKLogHandler.m14807c(e3, "OfflineUpdateCityHandlerAbstract", "writeSD dirCreate");
                    e3.printStackTrace();
                }
            }
            if (m15978a() > BaseConstants.MEGA) {
                FileOutputStream fileOutputStream2 = 0;
                try {
                    try {
                        try {
                            fileOutputStream = new FileOutputStream(file);
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    } catch (FileNotFoundException e5) {
                        e = e5;
                    } catch (IOException e6) {
                        e2 = e6;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    String str2 = "utf-8";
                    fileOutputStream.write(str.getBytes(str2));
                    fileOutputStream.close();
                    fileOutputStream2 = str2;
                } catch (FileNotFoundException e7) {
                    e = e7;
                    fileOutputStream2 = fileOutputStream;
                    SDKLogHandler.m14807c(e, "OfflineUpdateCityHandlerAbstract", "writeSD filenotfound");
                    e.printStackTrace();
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                        fileOutputStream2 = fileOutputStream2;
                    }
                } catch (IOException e8) {
                    e2 = e8;
                    fileOutputStream2 = fileOutputStream;
                    SDKLogHandler.m14807c(e2, "OfflineUpdateCityHandlerAbstract", "writeSD io");
                    e2.printStackTrace();
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                        fileOutputStream2 = fileOutputStream2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException e9) {
                            e9.printStackTrace();
                        }
                    }
                    throw th;
                }
            }
        }
    }

    /* renamed from: c */
    public static String m15965c(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return str.substring(str.lastIndexOf("/") + 1, str.indexOf(".zip"));
            }
            return null;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "Utility", "getZipFileNameFromUrl");
            return null;
        }
    }
}
