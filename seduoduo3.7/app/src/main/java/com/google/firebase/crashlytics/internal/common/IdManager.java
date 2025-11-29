package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.installations.FirebaseInstallationsApi;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class IdManager implements InstallIdProvider {

    /* renamed from: a */
    public static final Pattern f27033a = Pattern.compile("[^\\p{Alnum}]");

    /* renamed from: b */
    public static final String f27034b = Pattern.quote("/");

    /* renamed from: c */
    public final InstallerPackageNameProvider f27035c;

    /* renamed from: d */
    public final Context f27036d;

    /* renamed from: e */
    public final String f27037e;

    /* renamed from: f */
    public final FirebaseInstallationsApi f27038f;

    /* renamed from: g */
    public String f27039g;

    public IdManager(Context context, String str, FirebaseInstallationsApi firebaseInstallationsApi) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        } else if (str != null) {
            this.f27036d = context;
            this.f27037e = str;
            this.f27038f = firebaseInstallationsApi;
            this.f27035c = new InstallerPackageNameProvider();
        } else {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
    }

    /* renamed from: a */
    public static String m16280a(String str) {
        if (str == null) {
            return null;
        }
        return f27033a.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    /* renamed from: b */
    public String m16277b() {
        return this.f27037e;
    }

    /* renamed from: c */
    public String m16275c() {
        return this.f27035c.m16270a(this.f27036d);
    }

    /* renamed from: d */
    public String m16274d() {
        return String.format(Locale.US, "%s/%s", m16276b(Build.MANUFACTURER), m16276b(Build.MODEL));
    }

    /* renamed from: e */
    public String m16273e() {
        return m16276b(Build.VERSION.INCREMENTAL);
    }

    /* renamed from: f */
    public String m16272f() {
        return m16276b(Build.VERSION.RELEASE);
    }

    @Override // com.google.firebase.crashlytics.internal.common.InstallIdProvider
    @NonNull
    /* renamed from: a */
    public synchronized String mo16271a() {
        String str;
        if (this.f27039g != null) {
            return this.f27039g;
        }
        SharedPreferences h = CommonUtils.m16458h(this.f27036d);
        Task<String> id = this.f27038f.getId();
        String string = h.getString("firebase.installation.id", null);
        try {
            str = (String) Utils.m16231a(id);
        } catch (Exception e) {
            Logger.m16548a().m16545a("Failed to retrieve installation id", e);
            str = string != 0 ? string : null;
        }
        if (string == null) {
            SharedPreferences d = CommonUtils.m16462d(this.f27036d);
            String string2 = d.getString("crashlytics.installation.id", null);
            Logger a = Logger.m16548a();
            a.m16546a("No cached FID; legacy id is " + string2);
            if (string2 == null) {
                this.f27039g = m16279a(str, h);
            } else {
                this.f27039g = string2;
                m16278a(string2, str, h, d);
            }
            return this.f27039g;
        }
        if (string.equals(str)) {
            this.f27039g = h.getString("crashlytics.installation.id", null);
            Logger a2 = Logger.m16548a();
            a2.m16546a("Found matching FID, using Crashlytics IID: " + this.f27039g);
            if (this.f27039g == null) {
                this.f27039g = m16279a(str, h);
            }
        } else {
            this.f27039g = m16279a(str, h);
        }
        return this.f27039g;
    }

    /* renamed from: b */
    public final String m16276b(String str) {
        return str.replaceAll(f27034b, "");
    }

    /* renamed from: a */
    public final synchronized void m16278a(String str, String str2, SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2) {
        Logger a = Logger.m16548a();
        a.m16546a("Migrating legacy Crashlytics IID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", str).putString("firebase.installation.id", str2).apply();
        sharedPreferences2.edit().remove("crashlytics.installation.id").remove("crashlytics.advertising.id").apply();
    }

    /* renamed from: a */
    public final synchronized String m16279a(String str, SharedPreferences sharedPreferences) {
        String a;
        a = m16280a(UUID.randomUUID().toString());
        Logger a2 = Logger.m16548a();
        a2.m16546a("Created new Crashlytics IID: " + a);
        sharedPreferences.edit().putString("crashlytics.installation.id", a).putString("firebase.installation.id", str).apply();
        return a;
    }
}
