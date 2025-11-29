package tencent.p684v9;

import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import org.json.JSONObject;
import tencent.p374l9.Logger;
import tencent.p467o9.C4069l;
import tencent.p622t9.FileStore;

/* renamed from: tencent.v9.a */
/* loaded from: classes.dex */
public class CachedSettingsIo {

    /* renamed from: a */
    public final File f22501a;

    public CachedSettingsIo(FileStore fVar) {
        this.f22501a = fVar.m3354a("com.crashlytics.settings.json");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* renamed from: a */
    public JSONObject m2290a() {
        Throwable th;
        Exception e;
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        Logger fVar = Logger.f13258a;
        fVar.m7187b("Checking for cached settings...");
        ?? r2 = 0;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                File file = this.f22501a;
                if (file.exists()) {
                    fileInputStream = new FileInputStream(file);
                    try {
                        jSONObject = new JSONObject(C4069l.m5395m(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        if (Logger.f13258a.m7188a(6)) {
                            Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        }
                        C4069l.m5407a(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } else {
                    fVar.m7184e("Settings file does not exist.");
                    jSONObject = null;
                }
                C4069l.m5407a(fileInputStream2, "Error while closing settings cache file.");
                return jSONObject;
            } catch (Throwable th2) {
                th = th2;
                r2 = fVar;
                C4069l.m5407a(r2, "Error while closing settings cache file.");
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            C4069l.m5407a(r2, "Error while closing settings cache file.");
            throw th;
        }
    }
}
