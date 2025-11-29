package com.amap.api.p213a.p214a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.amap.api.p213a.p214a.SDKInfo;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.amap.api.a.a.hb */
/* loaded from: classes.dex */
public class SoCrashLogProcessor {

    /* renamed from: e */
    private File[] f10036e;

    /* renamed from: d */
    private static HashSet<String> f10034d = new HashSet<>();

    /* renamed from: a */
    public static byte[] f10031a = "FDF1F436161AEF5B".getBytes();

    /* renamed from: b */
    public static byte[] f10032b = "0102030405060708".getBytes();

    /* renamed from: c */
    public static String f10033c = "SOCRASH";

    /* renamed from: f */
    private static final String f10035f = f10033c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14769a(Context context) {
        try {
            File[] b = m14763b(context);
            if (b != null) {
                this.f10036e = b;
                SDKInfo glVar = null;
                try {
                    glVar = new SDKInfo.C2108a(f10035f, "1.0", "").m14898a(new String[0]).m14901a();
                } catch (Throwable unused) {
                }
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < b.length && i < 10; i++) {
                    File file = b[i];
                    if (file != null && file.exists() && file.isFile()) {
                        byte[] b2 = m14762b(file);
                        if (!(b2 == null || b2.length == 0 || b2.length > 100000)) {
                            String a = MD5.m14933a(b2);
                            if (!m14765a(arrayList, a) && !f10034d.contains(a)) {
                                m14767a(context, b2);
                                f10034d.add(a);
                                ErrorLogManager.m14779a(glVar, context, f10035f, Encrypt.m14970b(b2));
                                m14766a(file);
                            }
                            file.delete();
                        }
                        file.delete();
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: b */
    private File[] m14763b(Context context) {
        File file = new File(Log.m14830a(context));
        if (!file.isDirectory()) {
            return null;
        }
        return file.listFiles();
    }

    /* renamed from: a */
    private void m14767a(Context context, byte[] bArr) {
        List<C2115a> b;
        if (context != null) {
            try {
                String str = new String(bArr, "ISO-8859-1");
                if (str.indexOf("{\"") > 0 && str.indexOf("\"}") > 0) {
                    JSONObject jSONObject = new JSONObject(str.substring(str.indexOf("{\""), str.lastIndexOf("\"}") + 2));
                    String optString = jSONObject.optString("ik");
                    String optString2 = jSONObject.optString("jk");
                    if (!TextUtils.isEmpty(optString2) && (b = C2115a.m14758b(optString)) != null) {
                        for (int i = 0; i < b.size(); i++) {
                            C2115a aVar = b.get(i);
                            if (optString2.contains(aVar.m14755e())) {
                                m14768a(context, aVar);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private static String m14770a() {
        return MD5.m14931b("SO_DYNAMIC_FILE_KEY");
    }

    /* renamed from: a */
    private static void m14768a(Context context, C2115a aVar) throws JSONException {
        if (!(TextUtils.isEmpty(aVar.m14759b()) || TextUtils.isEmpty(aVar.m14757c()) || TextUtils.isEmpty(aVar.m14756d()))) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(m14770a(), 0);
            JSONArray jSONArray = new JSONArray(C2109gm.m14878a(AESMD5Util.m15069b(C2109gm.m14865e(sharedPreferences.getString("SO_ERROR_KEY", "")))));
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject.opt("mk").equals(aVar.m14761a()) && jSONObject.opt("ak").equals(aVar.m14759b()) && jSONObject.opt("bk").equals(aVar.m14757c()) && jSONObject.opt("ik").equals(aVar.m14756d()) && jSONObject.opt("nk").equals(aVar.m14755e())) {
                    return;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("mk", aVar.m14761a());
            jSONObject2.putOpt("ak", aVar.m14759b());
            jSONObject2.putOpt("bk", aVar.m14757c());
            jSONObject2.putOpt("ik", aVar.m14756d());
            jSONObject2.putOpt("nk", aVar.m14755e());
            jSONArray.put(jSONObject2);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putString("SO_ERROR_KEY", C2109gm.m14860g(AESMD5Util.m15070a(C2109gm.m14882a(jSONArray.toString()))));
            edit.commit();
        }
    }

    /* renamed from: a */
    private void m14766a(File file) {
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private boolean m14765a(List<C2116b> list, String str) {
        if (list == null) {
            return false;
        }
        for (C2116b bVar : list) {
            if (bVar.f10043b.equals(str)) {
                bVar.f10042a++;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SoCrashLogProcessor.java */
    /* renamed from: com.amap.api.a.a.hb$b */
    /* loaded from: classes.dex */
    public static class C2116b {

        /* renamed from: a */
        private int f10042a;

        /* renamed from: b */
        private String f10043b;
    }

    /* renamed from: b */
    private byte[] m14762b(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            fileInputStream.close();
            byte[] a = Encrypt.m14972a("a1f5886b7153004c5c99559f5261676f".getBytes(), bArr, "nFy1THrhajaZzz8U".getBytes());
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[a.length - 16];
            System.arraycopy(a, 0, bArr2, 0, 16);
            System.arraycopy(a, 16, bArr3, 0, a.length - 16);
            return !m14764a(MD5.m14932a(bArr3, "MD5"), bArr2) ? new byte[0] : bArr3;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    private boolean m14764a(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0 || bArr.length != bArr2.length) {
            return false;
        }
        for (int i = 0; i < bArr.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SoCrashLogProcessor.java */
    /* renamed from: com.amap.api.a.a.hb$a */
    /* loaded from: classes.dex */
    public static class C2115a {

        /* renamed from: a */
        private String f10037a;

        /* renamed from: b */
        private String f10038b;

        /* renamed from: c */
        private String f10039c;

        /* renamed from: d */
        private String f10040d;

        /* renamed from: e */
        private String f10041e;

        public C2115a(String str, String str2, String str3, String str4, String str5) {
            this.f10037a = str;
            this.f10038b = str2;
            this.f10039c = str3;
            this.f10040d = str4;
            this.f10041e = str5;
        }

        /* renamed from: a */
        public String m14761a() {
            return this.f10037a;
        }

        /* renamed from: b */
        public String m14759b() {
            return this.f10038b;
        }

        /* renamed from: c */
        public String m14757c() {
            return this.f10039c;
        }

        /* renamed from: d */
        public String m14756d() {
            return this.f10040d;
        }

        /* renamed from: e */
        public String m14755e() {
            return this.f10041e;
        }

        public C2115a() {
        }

        /* renamed from: a */
        public static C2115a m14760a(String str) {
            if (TextUtils.isEmpty(str)) {
                return new C2115a();
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new C2115a(jSONObject.optString("mk", ""), jSONObject.optString("ak", ""), jSONObject.optString("bk", ""), jSONObject.optString("ik", ""), jSONObject.optString("nk", ""));
            } catch (Throwable unused) {
                return new C2115a();
            }
        }

        /* renamed from: b */
        public static List<C2115a> m14758b(String str) {
            if (TextUtils.isEmpty(str)) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(m14760a(jSONArray.getString(i)));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return arrayList;
        }
    }
}
