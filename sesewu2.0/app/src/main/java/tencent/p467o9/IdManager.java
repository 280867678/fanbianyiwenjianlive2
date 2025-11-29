package tencent.p467o9;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
import tencent.p251ha.FirebaseInstallationsApi;
import tencent.p374l9.Logger;
import tencent.p583s1.outline;

/* renamed from: tencent.o9.k0 */
/* loaded from: classes.dex */
public class IdManager implements InstallIdProvider {

    /* renamed from: g */
    public static final Pattern f16272g = Pattern.compile("[^\\p{Alnum}]");

    /* renamed from: h */
    public static final String f16273h = Pattern.quote("/");

    /* renamed from: a */
    public final InstallerPackageNameProvider f16274a;

    /* renamed from: b */
    public final Context f16275b;

    /* renamed from: c */
    public final String f16276c;

    /* renamed from: d */
    public final FirebaseInstallationsApi f16277d;

    /* renamed from: e */
    public final DataCollectionArbiter f16278e;

    /* renamed from: f */
    public String f16279f;

    public IdManager(Context context, String str, FirebaseInstallationsApi fVar, DataCollectionArbiter g0Var) {
        if (str != null) {
            this.f16275b = context;
            this.f16276c = str;
            this.f16277d = fVar;
            this.f16278e = g0Var;
            this.f16274a = new InstallerPackageNameProvider();
            return;
        }
        throw new IllegalArgumentException("appIdentifier must not be null");
    }

    /* renamed from: b */
    public static String m5411b() {
        StringBuilder T = outline.m3646T("SYN_");
        T.append(UUID.randomUUID().toString());
        return T.toString();
    }

    /* renamed from: a */
    public final synchronized String m5412a(String str, SharedPreferences sharedPreferences) {
        String lowerCase;
        String uuid = UUID.randomUUID().toString();
        lowerCase = uuid == null ? null : f16272g.matcher(uuid).replaceAll("").toLowerCase(Locale.US);
        Logger fVar = Logger.f13258a;
        fVar.m7184e("Created new Crashlytics installation ID: " + lowerCase + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    /* renamed from: c */
    public synchronized String m5410c() {
        String str;
        String str2 = this.f16279f;
        if (str2 != null) {
            return str2;
        }
        Logger fVar = Logger.f13258a;
        fVar.m7184e("Determining Crashlytics installation ID...");
        SharedPreferences g = C4069l.m5401g(this.f16275b);
        String string = g.getString("firebase.installation.id", null);
        fVar.m7184e("Cached Firebase Installation ID: " + string);
        if (this.f16278e.m5419a()) {
            try {
                str = (String) C4077q0.m5384a(this.f16277d.getId());
            } catch (Exception e) {
                if (Logger.f13258a.m7188a(5)) {
                    Log.w("FirebaseCrashlytics", "Failed to retrieve Firebase Installations ID.", e);
                }
                str = null;
            }
            Logger.f13258a.m7184e("Fetched Firebase Installation ID: " + str);
            if (str == null) {
                str = string == null ? m5411b() : string;
            }
            if (str.equals(string)) {
                this.f16279f = g.getString("crashlytics.installation.id", null);
            } else {
                this.f16279f = m5412a(str, g);
            }
        } else {
            if (string != null && string.startsWith("SYN_")) {
                this.f16279f = g.getString("crashlytics.installation.id", null);
            } else {
                this.f16279f = m5412a(m5411b(), g);
            }
        }
        if (this.f16279f == null) {
            Logger.f13258a.m7183f("Unable to determine Crashlytics Install Id, creating a new one.");
            this.f16279f = m5412a(m5411b(), g);
        }
        Logger.f13258a.m7184e("Crashlytics installation ID: " + this.f16279f);
        return this.f16279f;
    }

    /* renamed from: d */
    public String m5409d() {
        String str;
        InstallerPackageNameProvider m0Var = this.f16274a;
        Context context = this.f16275b;
        synchronized (m0Var) {
            if (m0Var.f16298a == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                m0Var.f16298a = installerPackageName;
            }
            str = "".equals(m0Var.f16298a) ? null : m0Var.f16298a;
        }
        return str;
    }

    /* renamed from: e */
    public final String m5408e(String str) {
        return str.replaceAll(f16273h, "");
    }
}
