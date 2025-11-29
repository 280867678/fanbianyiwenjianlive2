package com.google.firebase.crashlytics.internal.ndk;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.Logger;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class BinaryImagesConverter {

    /* renamed from: a */
    public final Context f27290a;

    /* renamed from: b */
    public final FileIdStrategy f27291b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface FileIdStrategy {
        /* renamed from: a */
        String mo15883a(File file) throws IOException;
    }

    public BinaryImagesConverter(Context context, FileIdStrategy fileIdStrategy) {
        this.f27290a = context;
        this.f27291b = fileIdStrategy;
    }

    @NonNull
    /* renamed from: a */
    public byte[] m15892a(BufferedReader bufferedReader) throws IOException {
        return m15888a(m15887b(bufferedReader));
    }

    @NonNull
    /* renamed from: b */
    public final JSONArray m15887b(BufferedReader bufferedReader) throws IOException {
        JSONArray jSONArray = new JSONArray();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return jSONArray;
            }
            JSONObject b = m15886b(readLine);
            if (b != null) {
                jSONArray.put(b);
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public final File m15890a(String str) {
        File file = new File(str);
        return !file.exists() ? m15891a(file) : file;
    }

    @Nullable
    /* renamed from: b */
    public final JSONObject m15886b(String str) {
        ProcMapEntry a = ProcMapEntryParser.m15884a(str);
        if (a != null && m15893a(a)) {
            try {
                try {
                    return m15889a(this.f27291b.mo15883a(m15890a(a.f27295d)), a);
                } catch (JSONException e) {
                    Logger.m16548a().m16545a("Could not create a binary image json string", e);
                    return null;
                }
            } catch (IOException e2) {
                Logger a2 = Logger.m16548a();
                a2.m16545a("Could not generate ID for file " + a.f27295d, e2);
            }
        }
        return null;
    }

    @NonNull
    /* renamed from: a */
    public final File m15891a(File file) {
        if (Build.VERSION.SDK_INT < 9 || !file.getAbsolutePath().startsWith("/data")) {
            return file;
        }
        try {
            return new File(this.f27290a.getPackageManager().getApplicationInfo(this.f27290a.getPackageName(), 0).nativeLibraryDir, file.getName());
        } catch (PackageManager.NameNotFoundException e) {
            Logger.m16548a().m16543b("Error getting ApplicationInfo", e);
            return file;
        }
    }

    @NonNull
    /* renamed from: a */
    public static byte[] m15888a(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("binary_images", jSONArray);
            return jSONObject.toString().getBytes(Charset.forName("UTF-8"));
        } catch (JSONException e) {
            Logger.m16548a().m16539d("Binary images string is null", e);
            return new byte[0];
        }
    }

    @NonNull
    /* renamed from: a */
    public static JSONObject m15889a(String str, ProcMapEntry procMapEntry) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("base_address", procMapEntry.f27292a);
        jSONObject.put("size", procMapEntry.f27293b);
        jSONObject.put(VUserManagerService.TAG_NAME, procMapEntry.f27295d);
        jSONObject.put("uuid", str);
        return jSONObject;
    }

    /* renamed from: a */
    public static boolean m15893a(ProcMapEntry procMapEntry) {
        return (procMapEntry.f27294c.indexOf(120) == -1 || procMapEntry.f27295d.indexOf(47) == -1) ? false : true;
    }
}
