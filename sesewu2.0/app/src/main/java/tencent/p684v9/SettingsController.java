package tencent.p684v9;

import android.content.SharedPreferences;
import android.util.Log;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p374l9.Logger;
import tencent.p467o9.C4069l;
import tencent.p591s9.HttpGetRequest;
import tencent.p591s9.HttpRequestFactory;
import tencent.p620t7.AbstractC5414g;
import tencent.p620t7.AbstractC5415h;
import tencent.p620t7.C5416i;
import tencent.p681v6.C5817h0;
import tencent.p715w9.AppSettingsData;
import tencent.p715w9.SettingsData;
import tencent.p715w9.SettingsRequest;
import tencent.p746x9.DefaultSettingsSpiCall;

/* renamed from: tencent.v9.d */
/* loaded from: classes.dex */
public class SettingsController implements AbstractC5414g<Void, Void> {
    public final /* synthetic */ C5853e this$0;

    public SettingsController(C5853e eVar) {
        this.this$0 = eVar;
    }

    @Override // tencent.p620t7.AbstractC5414g
    /* renamed from: a */
    public AbstractC5415h<Void> mo2287a(Void r11) {
        JSONObject jSONObject;
        FileWriter fileWriter;
        Exception e;
        C5853e eVar = this.this$0;
        DefaultSettingsSpiCall aVar = eVar.f22511f;
        SettingsRequest fVar = eVar.f22507b;
        Objects.requireNonNull(aVar);
        FileWriter fileWriter2 = null;
        try {
            Map<String, String> c = aVar.m1257c(fVar);
            HttpRequestFactory bVar = aVar.f25353b;
            String str = aVar.f25352a;
            Objects.requireNonNull(bVar);
            HttpGetRequest aVar2 = new HttpGetRequest(str, c);
            aVar2.f20196c.put("User-Agent", "Crashlytics Android SDK/18.2.9");
            aVar2.f20196c.put("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
            aVar.m1259a(aVar2, fVar);
            Logger fVar2 = Logger.f13258a;
            fVar2.m7187b("Requesting settings from " + aVar.f25352a);
            fVar2.m7184e("Settings query params were: " + c);
            jSONObject = aVar.m1256d(aVar2.m3536b());
        } catch (IOException e2) {
            if (Logger.f13258a.m7188a(6)) {
                Log.e("FirebaseCrashlytics", "Settings request failed.", e2);
            }
            jSONObject = null;
        }
        if (jSONObject != null) {
            SettingsData a = this.this$0.f22508c.m2283a(jSONObject);
            CachedSettingsIo aVar3 = this.this$0.f22510e;
            long j = a.f23669d;
            Objects.requireNonNull(aVar3);
            Logger.f13258a.m7184e("Writing settings to cache file...");
            try {
                jSONObject.put("expires_at", j);
                fileWriter = new FileWriter(aVar3.f22501a);
                try {
                    try {
                        fileWriter.write(jSONObject.toString());
                        fileWriter.flush();
                    } catch (Exception e3) {
                        e = e3;
                        try {
                            if (Logger.f13258a.m7188a(6)) {
                                Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                            }
                            C4069l.m5407a(fileWriter, "Failed to close settings writer.");
                            this.this$0.m2284c(jSONObject, "Loaded settings: ");
                            C5853e eVar2 = this.this$0;
                            String str2 = eVar2.f22507b.f23675f;
                            SharedPreferences.Editor edit = C4069l.m5401g(eVar2.f22506a).edit();
                            edit.putString("existing_instance_identifier", str2);
                            edit.apply();
                            this.this$0.f22513h.set(a);
                            this.this$0.f22514i.get().m3367b(a.f23666a);
                            C5416i<AppSettingsData> iVar = new C5416i<>();
                            iVar.m3367b(a.f23666a);
                            this.this$0.f22514i.set(iVar);
                            return C5817h0.m2513H(null);
                        } catch (Throwable th) {
                            th = th;
                            fileWriter2 = fileWriter;
                            fileWriter = fileWriter2;
                            C4069l.m5407a(fileWriter, "Failed to close settings writer.");
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    C4069l.m5407a(fileWriter, "Failed to close settings writer.");
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                fileWriter = null;
            } catch (Throwable th3) {
                th = th3;
                fileWriter = fileWriter2;
                C4069l.m5407a(fileWriter, "Failed to close settings writer.");
                throw th;
            }
            C4069l.m5407a(fileWriter, "Failed to close settings writer.");
            this.this$0.m2284c(jSONObject, "Loaded settings: ");
            C5853e eVar22 = this.this$0;
            String str22 = eVar22.f22507b.f23675f;
            SharedPreferences.Editor edit2 = C4069l.m5401g(eVar22.f22506a).edit();
            edit2.putString("existing_instance_identifier", str22);
            edit2.apply();
            this.this$0.f22513h.set(a);
            this.this$0.f22514i.get().m3367b(a.f23666a);
            C5416i<AppSettingsData> iVar2 = new C5416i<>();
            iVar2.m3367b(a.f23666a);
            this.this$0.f22514i.set(iVar2);
        }
        return C5817h0.m2513H(null);
    }
}
