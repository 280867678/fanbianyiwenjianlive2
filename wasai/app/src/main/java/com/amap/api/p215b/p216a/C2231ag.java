package com.amap.api.p215b.p216a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.amap.api.p215b.p216a.C2366r;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SoCrashLogProcessor.java */
/* renamed from: com.amap.api.b.a.ag */
/* loaded from: classes.dex */
public class C2231ag {

    /* renamed from: e */
    private File[] f10997e;

    /* renamed from: d */
    private static HashSet<String> f10995d = new HashSet<>();

    /* renamed from: a */
    public static byte[] f10992a = "FDF1F436161AEF5B".getBytes();

    /* renamed from: b */
    public static byte[] f10993b = "0102030405060708".getBytes();

    /* renamed from: c */
    public static String f10994c = "SOCRASH";

    /* renamed from: f */
    private static final String f10996f = f10994c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m13643a(Context context) {
        try {
            File[] b = m13637b(context);
            if (b != null) {
                this.f10997e = b;
                C2366r rVar = null;
                try {
                    rVar = new C2366r.C2368a(f10996f, "1.0", "").m13101a(new String[0]).m13105a();
                } catch (Throwable unused) {
                }
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < b.length && i < 10; i++) {
                    File file = b[i];
                    if (file != null && file.exists() && file.isFile()) {
                        byte[] b2 = m13636b(file);
                        if (!(b2 == null || b2.length == 0 || b2.length > 100000)) {
                            String a = C2364p.m13132a(b2);
                            if (!m13639a(arrayList, a) && !f10995d.contains(a)) {
                                m13641a(context, b2);
                                f10995d.add(a);
                                C2229af.m13653a(rVar, context, f10996f, C2359n.m13154b(b2));
                                m13640a(file);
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
    private File[] m13637b(Context context) {
        File file = new File(C2223ac.m13686a(context));
        if (!file.isDirectory()) {
            return null;
        }
        return file.listFiles();
    }

    /* renamed from: a */
    private void m13641a(Context context, byte[] bArr) {
        List<C2232a> b;
        if (context != null) {
            try {
                String str = new String(bArr, "ISO-8859-1");
                if (str.indexOf("{\"") > 0 && str.indexOf("\"}") > 0) {
                    JSONObject jSONObject = new JSONObject(str.substring(str.indexOf("{\""), str.lastIndexOf("\"}") + 2));
                    String optString = jSONObject.optString("ik");
                    String optString2 = jSONObject.optString("jk");
                    if (!TextUtils.isEmpty(optString2) && (b = C2232a.m13632b(optString)) != null) {
                        for (int i = 0; i < b.size(); i++) {
                            C2232a aVar = b.get(i);
                            if (optString2.contains(aVar.m13629e())) {
                                m13642a(context, aVar);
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
    private static String m13644a() {
        return C2364p.m13130b("SO_DYNAMIC_FILE_KEY");
    }

    /* renamed from: a */
    private static void m13642a(Context context, C2232a aVar) throws JSONException {
        if (!(TextUtils.isEmpty(aVar.m13633b()) || TextUtils.isEmpty(aVar.m13631c()) || TextUtils.isEmpty(aVar.m13630d()))) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(m13644a(), 0);
            JSONArray jSONArray = new JSONArray(C2369s.m13081a(C2342h.m13243b(C2369s.m13072d(sharedPreferences.getString("SO_ERROR_KEY", "")))));
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject.opt("mk").equals(aVar.m13635a()) && jSONObject.opt("ak").equals(aVar.m13633b()) && jSONObject.opt("bk").equals(aVar.m13631c()) && jSONObject.opt("ik").equals(aVar.m13630d()) && jSONObject.opt("nk").equals(aVar.m13629e())) {
                    return;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("mk", aVar.m13635a());
            jSONObject2.putOpt("ak", aVar.m13633b());
            jSONObject2.putOpt("bk", aVar.m13631c());
            jSONObject2.putOpt("ik", aVar.m13630d());
            jSONObject2.putOpt("nk", aVar.m13629e());
            jSONArray.put(jSONObject2);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putString("SO_ERROR_KEY", C2369s.m13066g(C2342h.m13244a(C2369s.m13085a(jSONArray.toString()))));
            edit.commit();
        }
    }

    /* renamed from: a */
    private void m13640a(File file) {
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private boolean m13639a(List<C2233b> list, String str) {
        if (list == null) {
            return false;
        }
        for (C2233b bVar : list) {
            if (bVar.f11004b.equals(str)) {
                bVar.f11003a++;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SoCrashLogProcessor.java */
    /* renamed from: com.amap.api.b.a.ag$b */
    /* loaded from: classes.dex */
    public static class C2233b {

        /* renamed from: a */
        private int f11003a;

        /* renamed from: b */
        private String f11004b;
    }

    /* renamed from: b */
    private byte[] m13636b(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            fileInputStream.close();
            byte[] a = C2359n.m13156a("a1f5886b7153004c5c99559f5261676f".getBytes(), bArr, "nFy1THrhajaZzz8U".getBytes());
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[a.length - 16];
            System.arraycopy(a, 0, bArr2, 0, 16);
            System.arraycopy(a, 16, bArr3, 0, a.length - 16);
            return !m13638a(C2364p.m13131a(bArr3, "MD5"), bArr2) ? new byte[0] : bArr3;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    private boolean m13638a(byte[] bArr, byte[] bArr2) {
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
    /* renamed from: com.amap.api.b.a.ag$a */
    /* loaded from: classes.dex */
    public static class C2232a {

        /* renamed from: a */
        private String f10998a;

        /* renamed from: b */
        private String f10999b;

        /* renamed from: c */
        private String f11000c;

        /* renamed from: d */
        private String f11001d;

        /* renamed from: e */
        private String f11002e;

        public C2232a(String str, String str2, String str3, String str4, String str5) {
            this.f10998a = str;
            this.f10999b = str2;
            this.f11000c = str3;
            this.f11001d = str4;
            this.f11002e = str5;
        }

        /* renamed from: a */
        public String m13635a() {
            return this.f10998a;
        }

        /* renamed from: b */
        public String m13633b() {
            return this.f10999b;
        }

        /* renamed from: c */
        public String m13631c() {
            return this.f11000c;
        }

        /* renamed from: d */
        public String m13630d() {
            return this.f11001d;
        }

        /* renamed from: e */
        public String m13629e() {
            return this.f11002e;
        }

        public C2232a() {
        }

        /* renamed from: a */
        public static C2232a m13634a(String str) {
            if (TextUtils.isEmpty(str)) {
                return new C2232a();
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new C2232a(jSONObject.optString("mk", ""), jSONObject.optString("ak", ""), jSONObject.optString("bk", ""), jSONObject.optString("ik", ""), jSONObject.optString("nk", ""));
            } catch (Throwable unused) {
                return new C2232a();
            }
        }

        /* renamed from: b */
        public static List<C2232a> m13632b(String str) {
            if (TextUtils.isEmpty(str)) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(m13634a(jSONArray.getString(i)));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return arrayList;
        }
    }
}
