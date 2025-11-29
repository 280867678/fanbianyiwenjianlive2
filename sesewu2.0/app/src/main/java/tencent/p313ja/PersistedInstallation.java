package tencent.p313ja;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;
import tencent.p188f9.FirebaseApp;
import tencent.p313ja.AutoValue_PersistedInstallationEntry;

/* renamed from: tencent.ja.c */
/* loaded from: classes.dex */
public class PersistedInstallation {

    /* renamed from: a */
    public File f11751a;

    /* renamed from: b */
    public final FirebaseApp f11752b;

    /* compiled from: PersistedInstallation.java */
    /* renamed from: tencent.ja.c$a */
    /* loaded from: classes.dex */
    public enum EnumC2638a {
        ATTEMPT_MIGRATION,
        NOT_GENERATED,
        UNREGISTERED,
        REGISTERED,
        REGISTER_ERROR
    }

    public PersistedInstallation(FirebaseApp hVar) {
        this.f11752b = hVar;
    }

    /* renamed from: a */
    public final File m7738a() {
        if (this.f11751a == null) {
            synchronized (this) {
                if (this.f11751a == null) {
                    FirebaseApp hVar = this.f11752b;
                    hVar.m8608a();
                    File filesDir = hVar.f9151a.getFilesDir();
                    this.f11751a = new File(filesDir, "PersistedInstallation." + this.f11752b.m8606c() + ".json");
                }
            }
        }
        return this.f11751a;
    }

    /* renamed from: b */
    public PersistedInstallationEntry m7737b(PersistedInstallationEntry dVar) {
        File createTempFile;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", dVar.mo7733c());
            jSONObject.put("Status", dVar.mo7730f().ordinal());
            jSONObject.put("AuthToken", dVar.mo7735a());
            jSONObject.put("RefreshToken", dVar.mo7731e());
            jSONObject.put("TokenCreationEpochInSecs", dVar.mo7729g());
            jSONObject.put("ExpiresInSecs", dVar.mo7734b());
            jSONObject.put("FisError", dVar.mo7732d());
            FirebaseApp hVar = this.f11752b;
            hVar.m8608a();
            createTempFile = File.createTempFile("PersistedInstallation", "tmp", hVar.f9151a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
        } catch (IOException | JSONException unused) {
        }
        if (createTempFile.renameTo(m7738a())) {
            return dVar;
        }
        throw new IOException("unable to rename the tmpfile to PersistedInstallation");
    }

    /* renamed from: c */
    public PersistedInstallationEntry m7736c() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(m7738a());
            while (true) {
                int read = fileInputStream.read(bArr, 0, 16384);
                if (read < 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String optString = jSONObject.optString("Fid", null);
        EnumC2638a aVar = EnumC2638a.ATTEMPT_MIGRATION;
        int optInt = jSONObject.optInt("Status", 0);
        String optString2 = jSONObject.optString("AuthToken", null);
        String optString3 = jSONObject.optString("RefreshToken", null);
        long optLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String optString4 = jSONObject.optString("FisError", null);
        int i = PersistedInstallationEntry.f11759a;
        AutoValue_PersistedInstallationEntry.C2637b bVar = new AutoValue_PersistedInstallationEntry.C2637b();
        bVar.m7740d(0L);
        bVar.mo7724b(aVar);
        bVar.m7741c(0L);
        bVar.f11741a = optString;
        bVar.mo7724b(EnumC2638a.values()[optInt]);
        bVar.f11743c = optString2;
        bVar.f11744d = optString3;
        bVar.m7740d(optLong);
        bVar.m7741c(optLong2);
        bVar.f11747g = optString4;
        return bVar.mo7725a();
    }
}
