package com.crashlytics.android.core;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import io.fabric.sdk.android.k;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BinaryImagesConverter.java */
/* loaded from: classes.dex */
class c {
    private final Context a;
    private final a b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BinaryImagesConverter.java */
    /* loaded from: classes.dex */
    public interface a {
        String a(File file) throws IOException;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context, a aVar) {
        this.a = context;
        this.b = aVar;
    }

    private JSONArray b(BufferedReader bufferedReader) throws IOException {
        JSONArray jSONArray = new JSONArray();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return jSONArray;
            }
            JSONObject c = c(readLine);
            if (c != null) {
                jSONArray.put(c);
            }
        }
    }

    private JSONObject c(String str) {
        i0 a2 = j0.a(str);
        if (a2 != null && a(a2)) {
            try {
                try {
                    return a(this.b.a(b(a2.d)), a2);
                } catch (JSONException e) {
                    io.fabric.sdk.android.c.f().c("CrashlyticsCore", "Could not create a binary image json string", e);
                    return null;
                }
            } catch (IOException e2) {
                k f = io.fabric.sdk.android.c.f();
                f.c("CrashlyticsCore", "Could not generate ID for file " + a2.d, e2);
            }
        }
        return null;
    }

    private JSONArray d(String str) {
        JSONArray jSONArray = new JSONArray();
        try {
            for (String str2 : b(new JSONObject(str).getJSONArray("maps")).split("\\|")) {
                JSONObject c = c(str2);
                if (c != null) {
                    jSONArray.put(c);
                }
            }
            return jSONArray;
        } catch (JSONException e) {
            io.fabric.sdk.android.c.f().a("CrashlyticsCore", "Unable to parse proc maps string", e);
            return jSONArray;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] a(String str) throws IOException {
        return a(d(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] a(BufferedReader bufferedReader) throws IOException {
        return a(b(bufferedReader));
    }

    private File a(File file) {
        if (Build.VERSION.SDK_INT < 9 || !file.getAbsolutePath().startsWith("/data")) {
            return file;
        }
        try {
            return new File(this.a.getPackageManager().getApplicationInfo(this.a.getPackageName(), 0).nativeLibraryDir, file.getName());
        } catch (PackageManager.NameNotFoundException e) {
            io.fabric.sdk.android.c.f().b("CrashlyticsCore", "Error getting ApplicationInfo", e);
            return file;
        }
    }

    private File b(String str) {
        File file = new File(str);
        return !file.exists() ? a(file) : file;
    }

    private static String b(JSONArray jSONArray) throws JSONException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < jSONArray.length(); i++) {
            sb.append(jSONArray.getString(i));
        }
        return sb.toString();
    }

    private static byte[] a(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("binary_images", jSONArray);
            return jSONObject.toString().getBytes();
        } catch (JSONException e) {
            io.fabric.sdk.android.c.f().a("CrashlyticsCore", "Binary images string is null", e);
            return new byte[0];
        }
    }

    private static JSONObject a(String str, i0 i0Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("base_address", i0Var.a);
        jSONObject.put("size", i0Var.b);
        jSONObject.put("name", i0Var.d);
        jSONObject.put("uuid", str);
        return jSONObject;
    }

    private static boolean a(i0 i0Var) {
        return (i0Var.c.indexOf(120) == -1 || i0Var.d.indexOf(47) == -1) ? false : true;
    }
}
