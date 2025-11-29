package com.crashlytics.android.core;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.p117c.p118a.p119a.C3858bk;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.crashlytics.android.core.c */
/* loaded from: classes2.dex */
class C4224c {

    /* renamed from: a */
    private static final String f12350a = "/data";

    /* renamed from: b */
    private final Context f12351b;

    /* renamed from: c */
    private final AbstractC4225a f12352c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.crashlytics.android.core.c$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4225a {
        /* renamed from: a */
        String mo56489a(File file) throws IOException;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4224c(Context context, AbstractC4225a aVar) {
        this.f12351b = context;
        this.f12352c = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public byte[] m56497a(String str) throws IOException {
        return m56495a(m56493b(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public byte[] m56499a(BufferedReader bufferedReader) throws IOException {
        return m56495a(m56494b(bufferedReader));
    }

    /* renamed from: b */
    private JSONArray m56494b(BufferedReader bufferedReader) throws IOException {
        JSONArray jSONArray = new JSONArray();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return jSONArray;
            }
            JSONObject c = m56491c(readLine);
            if (c != null) {
                jSONArray.put(c);
            }
        }
    }

    /* renamed from: b */
    private JSONArray m56493b(String str) {
        JSONArray jSONArray = new JSONArray();
        try {
            for (String str2 : m56492b(new JSONObject(str).getJSONArray("maps")).split("\\|")) {
                JSONObject c = m56491c(str2);
                if (c != null) {
                    jSONArray.put(c);
                }
            }
            return jSONArray;
        } catch (JSONException e) {
            C17558d.m18063i().mo17994d(C4287m.f12538a, "Unable to parse proc maps string", e);
            return jSONArray;
        }
    }

    /* renamed from: c */
    private JSONObject m56491c(String str) {
        C4201al a = C4202am.m56558a(str);
        if (a != null && m56500a(a)) {
            try {
                try {
                    return m56496a(this.f12352c.mo56489a(m56490d(a.f12312d)), a);
                } catch (JSONException e) {
                    C17558d.m18063i().mo18000a(C4287m.f12538a, "Could not create a binary image json string", e);
                    return null;
                }
            } catch (IOException e2) {
                AbstractC17571l i = C17558d.m18063i();
                i.mo18000a(C4287m.f12538a, "Could not generate ID for file " + a.f12312d, e2);
            }
        }
        return null;
    }

    /* renamed from: d */
    private File m56490d(String str) {
        File file = new File(str);
        return !file.exists() ? m56498a(file) : file;
    }

    /* renamed from: a */
    private File m56498a(File file) {
        if (Build.VERSION.SDK_INT < 9 || !file.getAbsolutePath().startsWith(f12350a)) {
            return file;
        }
        try {
            return new File(this.f12351b.getPackageManager().getApplicationInfo(this.f12351b.getPackageName(), 0).nativeLibraryDir, file.getName());
        } catch (PackageManager.NameNotFoundException e) {
            C17558d.m18063i().mo17992e(C4287m.f12538a, "Error getting ApplicationInfo", e);
            return file;
        }
    }

    /* renamed from: a */
    private static byte[] m56495a(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("binary_images", jSONArray);
            return jSONObject.toString().getBytes();
        } catch (JSONException e) {
            C17558d.m18063i().mo17994d(C4287m.f12538a, "Binary images string is null", e);
            return new byte[0];
        }
    }

    /* renamed from: a */
    private static JSONObject m56496a(String str, C4201al alVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("base_address", alVar.f12309a);
        jSONObject.put("size", alVar.f12310b);
        jSONObject.put("name", alVar.f12312d);
        jSONObject.put(C3858bk.f11338b, str);
        return jSONObject;
    }

    /* renamed from: b */
    private static String m56492b(JSONArray jSONArray) throws JSONException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < jSONArray.length(); i++) {
            sb.append(jSONArray.getString(i));
        }
        return sb.toString();
    }

    /* renamed from: a */
    private static boolean m56500a(C4201al alVar) {
        return (alVar.f12311c.indexOf(120) == -1 || alVar.f12312d.indexOf(47) == -1) ? false : true;
    }
}
