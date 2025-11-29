package tencent.p498p9;

import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;
import tencent.p374l9.Logger;
import tencent.p467o9.C4069l;
import tencent.p622t9.FileStore;

/* renamed from: tencent.p9.d */
/* loaded from: classes.dex */
public class MetaDataStore {

    /* renamed from: a */
    public final FileStore f17157a;

    static {
        Charset.forName("UTF-8");
    }

    public MetaDataStore(FileStore fVar) {
        this.f17157a = fVar;
    }

    /* renamed from: a */
    public static Map<String, String> m4935a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            String str2 = null;
            if (!jSONObject.isNull(next)) {
                str2 = jSONObject.optString(next, null);
            }
            hashMap.put(next, str2);
        }
        return hashMap;
    }

    /* renamed from: b */
    public Map<String, String> m4934b(String str, boolean z) {
        File file;
        Throwable th;
        Exception e;
        FileInputStream fileInputStream;
        if (z) {
            file = this.f17157a.m3349f(str, "internal-keys");
        } else {
            file = this.f17157a.m3349f(str, "keys");
        }
        if (!file.exists()) {
            return Collections.emptyMap();
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            Map<String, String> a = m4935a(C4069l.m5395m(fileInputStream));
            C4069l.m5407a(fileInputStream, "Failed to close user metadata file.");
            return a;
        } catch (Exception e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            if (Logger.f13258a.m7188a(6)) {
                Log.e("FirebaseCrashlytics", "Error deserializing user metadata.", e);
            }
            C4069l.m5407a(fileInputStream2, "Failed to close user metadata file.");
            return Collections.emptyMap();
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            C4069l.m5407a(fileInputStream2, "Failed to close user metadata file.");
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* renamed from: c */
    public String m4933c(String str) {
        Throwable th;
        Exception e;
        FileInputStream fileInputStream;
        File f = this.f17157a.m3349f(str, "user-data");
        ?? exists = f.exists();
        Closeable closeable = null;
        try {
            if (exists == 0) {
                Logger.f13258a.m7187b("No userId set for session " + str);
                return null;
            }
            try {
                fileInputStream = new FileInputStream(f);
                try {
                    JSONObject jSONObject = new JSONObject(C4069l.m5395m(fileInputStream));
                    String optString = !jSONObject.isNull("userId") ? jSONObject.optString("userId", null) : null;
                    Logger.f13258a.m7187b("Loaded userId " + optString + " for session " + str);
                    C4069l.m5407a(fileInputStream, "Failed to close user metadata file.");
                    return optString;
                } catch (Exception e2) {
                    e = e2;
                    if (Logger.f13258a.m7188a(6)) {
                        Log.e("FirebaseCrashlytics", "Error deserializing user metadata.", e);
                    }
                    C4069l.m5407a(fileInputStream, "Failed to close user metadata file.");
                    return null;
                }
            } catch (Exception e3) {
                e = e3;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                C4069l.m5407a(closeable, "Failed to close user metadata file.");
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            closeable = exists;
        }
    }
}
