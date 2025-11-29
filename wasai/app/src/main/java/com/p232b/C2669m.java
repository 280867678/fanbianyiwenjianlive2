package com.p232b;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.p232b.C2651dn;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SoCrashLogProcessor.java */
/* renamed from: com.b.m */
/* loaded from: classes.dex */
public final class C2669m {

    /* renamed from: e */
    private File[] f13312e;

    /* renamed from: d */
    private static HashSet<String> f13310d = new HashSet<>();

    /* renamed from: a */
    public static byte[] f13307a = "FDF1F436161AEF5B".getBytes();

    /* renamed from: b */
    public static byte[] f13308b = "0102030405060708".getBytes();

    /* renamed from: c */
    public static String f13309c = "SOCRASH";

    /* renamed from: f */
    private static final String f13311f = "SOCRASH";

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SoCrashLogProcessor.java */
    /* renamed from: com.b.m$a */
    /* loaded from: classes.dex */
    public static class C2670a {

        /* renamed from: a */
        private String f13313a;

        /* renamed from: b */
        private String f13314b;

        /* renamed from: c */
        private String f13315c;

        /* renamed from: d */
        private String f13316d;

        /* renamed from: e */
        private String f13317e;

        public C2670a() {
        }

        private C2670a(String str, String str2, String str3, String str4, String str5) {
            this.f13313a = str;
            this.f13314b = str2;
            this.f13315c = str3;
            this.f13316d = str4;
            this.f13317e = str5;
        }

        /* renamed from: a */
        public static List<C2670a> m11648a(String str) {
            if (TextUtils.isEmpty(str)) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(m11646b(jSONArray.getString(i)));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return arrayList;
        }

        /* renamed from: b */
        private static C2670a m11646b(String str) {
            if (TextUtils.isEmpty(str)) {
                return new C2670a();
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new C2670a(jSONObject.optString("mk", ""), jSONObject.optString("ak", ""), jSONObject.optString("bk", ""), jSONObject.optString("ik", ""), jSONObject.optString("nk", ""));
            } catch (Throwable unused) {
                return new C2670a();
            }
        }

        /* renamed from: a */
        public final String m11649a() {
            return this.f13313a;
        }

        /* renamed from: b */
        public final String m11647b() {
            return this.f13314b;
        }

        /* renamed from: c */
        public final String m11645c() {
            return this.f13315c;
        }

        /* renamed from: d */
        public final String m11644d() {
            return this.f13316d;
        }

        /* renamed from: e */
        public final String m11643e() {
            return this.f13317e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SoCrashLogProcessor.java */
    /* renamed from: com.b.m$b */
    /* loaded from: classes.dex */
    public static class C2671b {

        /* renamed from: a */
        private int f13318a;

        /* renamed from: b */
        private String f13319b;
    }

    /* renamed from: a */
    private static void m11654a(Context context, C2670a aVar) throws JSONException {
        if (!(TextUtils.isEmpty(aVar.m11647b()) || TextUtils.isEmpty(aVar.m11645c()) || TextUtils.isEmpty(aVar.m11644d()))) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(C2647dk.m11768b("SO_DYNAMIC_FILE_KEY"), 0);
            JSONArray jSONArray = new JSONArray(C2653do.m11720a(C2654dp.m11701b(C2653do.m11711d(sharedPreferences.getString("SO_ERROR_KEY", "")))));
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject.opt("mk").equals(aVar.m11649a()) && jSONObject.opt("ak").equals(aVar.m11647b()) && jSONObject.opt("bk").equals(aVar.m11645c()) && jSONObject.opt("ik").equals(aVar.m11644d()) && jSONObject.opt("nk").equals(aVar.m11643e())) {
                    return;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("mk", aVar.m11649a());
            jSONObject2.putOpt("ak", aVar.m11647b());
            jSONObject2.putOpt("bk", aVar.m11645c());
            jSONObject2.putOpt("ik", aVar.m11644d());
            jSONObject2.putOpt("nk", aVar.m11643e());
            jSONArray.put(jSONObject2);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putString("SO_ERROR_KEY", C2653do.m11704g(C2654dp.m11702a(C2653do.m11724a(jSONArray.toString()))));
            edit.commit();
        }
    }

    /* renamed from: a */
    private static void m11653a(Context context, byte[] bArr) {
        List<C2670a> a;
        if (context != null) {
            try {
                String str = new String(bArr, "ISO-8859-1");
                if (str.indexOf("{\"") > 0 && str.indexOf("\"}") > 0) {
                    JSONObject jSONObject = new JSONObject(str.substring(str.indexOf("{\""), str.lastIndexOf("\"}") + 2));
                    String optString = jSONObject.optString("ik");
                    String optString2 = jSONObject.optString("jk");
                    if (!TextUtils.isEmpty(optString2) && (a = C2670a.m11648a(optString)) != null) {
                        for (int i = 0; i < a.size(); i++) {
                            C2670a aVar = a.get(i);
                            if (optString2.contains(aVar.m11643e())) {
                                m11654a(context, aVar);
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
    private static boolean m11651a(List<C2671b> list, String str) {
        if (list == null) {
            return false;
        }
        for (C2671b bVar : list) {
            if (bVar.f13319b.equals(str)) {
                bVar.f13318a++;
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m11650a(byte[] bArr, byte[] bArr2) {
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

    /* renamed from: a */
    private static byte[] m11652a(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            fileInputStream.close();
            byte[] a = C2643di.m11790a("a1f5886b7153004c5c99559f5261676f".getBytes(), bArr, "nFy1THrhajaZzz8U".getBytes());
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[a.length - 16];
            System.arraycopy(a, 0, bArr2, 0, 16);
            System.arraycopy(a, 16, bArr3, 0, a.length - 16);
            return !m11650a(C2647dk.m11769a(bArr3, "MD5"), bArr2) ? new byte[0] : bArr3;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m11655a(Context context) {
        try {
            File file = new File(C2661i.m11692a(context));
            C2651dn dnVar = null;
            File[] listFiles = !file.isDirectory() ? null : file.listFiles();
            if (listFiles != null) {
                this.f13312e = listFiles;
                try {
                    dnVar = new C2651dn.C2652a(f13311f, "1.0", "").m11740a(new String[0]).m11743a();
                } catch (Throwable unused) {
                }
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < listFiles.length && i < 10; i++) {
                    File file2 = listFiles[i];
                    if (file2 != null && file2.exists() && file2.isFile()) {
                        byte[] a = m11652a(file2);
                        if (!(a == null || a.length == 0 || a.length > 100000)) {
                            String a2 = C2647dk.m11770a(a);
                            if (!m11651a(arrayList, a2) && !f13310d.contains(a2)) {
                                m11653a(context, a);
                                f13310d.add(a2);
                                C2667l.m11662a(dnVar, context, f13311f, C2643di.m11788b(a));
                                if (file2 != null) {
                                    try {
                                        file2.delete();
                                    } catch (Exception unused2) {
                                    }
                                }
                            }
                        }
                        file2.delete();
                    }
                }
            }
        } catch (Throwable unused3) {
        }
    }
}
