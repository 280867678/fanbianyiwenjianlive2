package tencent.p188f9;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.qq.ssw6.R;
import java.util.Arrays;
import java.util.Objects;
import tencent.p186f7.C1883i;
import tencent.p279i7.C2387f;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.f9.j */
/* loaded from: classes.dex */
public final class FirebaseOptions {

    /* renamed from: a */
    public final String f9164a;

    /* renamed from: b */
    public final String f9165b;

    /* renamed from: c */
    public final String f9166c;

    /* renamed from: d */
    public final String f9167d;

    /* renamed from: e */
    public final String f9168e;

    /* renamed from: f */
    public final String f9169f;

    /* renamed from: g */
    public final String f9170g;

    public FirebaseOptions(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        C5817h0.m2420u(!C2387f.m8129a(str), "ApplicationId must be set.");
        this.f9165b = str;
        this.f9164a = str2;
        this.f9166c = str3;
        this.f9167d = str4;
        this.f9168e = str5;
        this.f9169f = str6;
        this.f9170g = str7;
    }

    /* renamed from: a */
    public static FirebaseOptions m8599a(Context context) {
        Objects.requireNonNull(context, "null reference");
        Resources resources = context.getResources();
        String resourcePackageName = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
        int identifier = resources.getIdentifier("google_app_id", "string", resourcePackageName);
        String str = null;
        String string = identifier == 0 ? null : resources.getString(identifier);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        int identifier2 = resources.getIdentifier("google_api_key", "string", resourcePackageName);
        String string2 = identifier2 == 0 ? null : resources.getString(identifier2);
        int identifier3 = resources.getIdentifier("firebase_database_url", "string", resourcePackageName);
        String string3 = identifier3 == 0 ? null : resources.getString(identifier3);
        int identifier4 = resources.getIdentifier("ga_trackingId", "string", resourcePackageName);
        String string4 = identifier4 == 0 ? null : resources.getString(identifier4);
        int identifier5 = resources.getIdentifier("gcm_defaultSenderId", "string", resourcePackageName);
        String string5 = identifier5 == 0 ? null : resources.getString(identifier5);
        int identifier6 = resources.getIdentifier("google_storage_bucket", "string", resourcePackageName);
        String string6 = identifier6 == 0 ? null : resources.getString(identifier6);
        int identifier7 = resources.getIdentifier("project_id", "string", resourcePackageName);
        if (identifier7 != 0) {
            str = resources.getString(identifier7);
        }
        return new FirebaseOptions(string, string2, string3, string4, string5, string6, str);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FirebaseOptions)) {
            return false;
        }
        FirebaseOptions jVar = (FirebaseOptions) obj;
        return C5817h0.m2515G(this.f9165b, jVar.f9165b) && C5817h0.m2515G(this.f9164a, jVar.f9164a) && C5817h0.m2515G(this.f9166c, jVar.f9166c) && C5817h0.m2515G(this.f9167d, jVar.f9167d) && C5817h0.m2515G(this.f9168e, jVar.f9168e) && C5817h0.m2515G(this.f9169f, jVar.f9169f) && C5817h0.m2515G(this.f9170g, jVar.f9170g);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9165b, this.f9164a, this.f9166c, this.f9167d, this.f9168e, this.f9169f, this.f9170g});
    }

    public String toString() {
        C1883i iVar = new C1883i(this);
        iVar.m8668a("applicationId", this.f9165b);
        iVar.m8668a("apiKey", this.f9164a);
        iVar.m8668a("databaseUrl", this.f9166c);
        iVar.m8668a("gcmSenderId", this.f9168e);
        iVar.m8668a("storageBucket", this.f9169f);
        iVar.m8668a("projectId", this.f9170g);
        return iVar.toString();
    }
}
