package com.google.firebase.installations.local;

import androidx.annotation.NonNull;
import com.google.firebase.FirebaseApp;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class PersistedInstallation {

    /* renamed from: a */
    public final File f27572a;
    @NonNull

    /* renamed from: b */
    public final FirebaseApp f27573b;

    /* loaded from: classes2.dex */
    public enum RegistrationStatus {
        ATTEMPT_MIGRATION,
        NOT_GENERATED,
        UNREGISTERED,
        REGISTERED,
        REGISTER_ERROR
    }

    public PersistedInstallation(@NonNull FirebaseApp firebaseApp) {
        File filesDir = firebaseApp.m16685c().getFilesDir();
        this.f27572a = new File(filesDir, "PersistedInstallation." + firebaseApp.m16681g() + ".json");
        this.f27573b = firebaseApp;
    }

    /* renamed from: a */
    public final JSONObject m15546a() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[SKWinNTUtils.MEM_DECOMMIT];
        try {
            FileInputStream fileInputStream = new FileInputStream(this.f27572a);
            while (true) {
                int read = fileInputStream.read(bArr, 0, bArr.length);
                if (read < 0) {
                    JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString());
                    fileInputStream.close();
                    return jSONObject;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (IOException | JSONException unused) {
            return new JSONObject();
        }
    }

    @NonNull
    /* renamed from: b */
    public PersistedInstallationEntry m15544b() {
        JSONObject a = m15546a();
        String optString = a.optString("Fid", null);
        int optInt = a.optInt("Status", RegistrationStatus.ATTEMPT_MIGRATION.ordinal());
        String optString2 = a.optString("AuthToken", null);
        String optString3 = a.optString("RefreshToken", null);
        long optLong = a.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = a.optLong("ExpiresInSecs", 0L);
        return PersistedInstallationEntry.m15543a().mo15518b(optString).mo15521a(RegistrationStatus.values()[optInt]).mo15520a(optString2).mo15516d(optString3).mo15519b(optLong).mo15522a(optLong2).mo15517c(a.optString("FisError", null)).mo15523a();
    }

    @NonNull
    /* renamed from: a */
    public PersistedInstallationEntry m15545a(@NonNull PersistedInstallationEntry persistedInstallationEntry) {
        File createTempFile;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", persistedInstallationEntry.mo15536d());
            jSONObject.put("Status", persistedInstallationEntry.mo15533g().ordinal());
            jSONObject.put("AuthToken", persistedInstallationEntry.mo15539b());
            jSONObject.put("RefreshToken", persistedInstallationEntry.mo15534f());
            jSONObject.put("TokenCreationEpochInSecs", persistedInstallationEntry.mo15532h());
            jSONObject.put("ExpiresInSecs", persistedInstallationEntry.mo15537c());
            jSONObject.put("FisError", persistedInstallationEntry.mo15535e());
            createTempFile = File.createTempFile("PersistedInstallation", "tmp", this.f27573b.m16685c().getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
        } catch (IOException | JSONException unused) {
        }
        if (createTempFile.renameTo(this.f27572a)) {
            return persistedInstallationEntry;
        }
        throw new IOException("unable to rename the tmpfile to PersistedInstallation");
    }
}
