package com.google.firebase.iid;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.firebase.iid.ab */
/* loaded from: classes2.dex */
final class C4455ab {

    /* renamed from: b */
    private static final long f25163b = TimeUnit.DAYS.toMillis(7);

    /* renamed from: a */
    final String f25164a;

    /* renamed from: c */
    private final String f25165c;

    /* renamed from: d */
    private final long f25166d;

    private C4455ab(String str, String str2, long j) {
        this.f25164a = str;
        this.f25165c = str2;
        this.f25166d = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C4455ab m16603a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new C4455ab(str, null, 0L);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new C4455ab(jSONObject.getString("token"), jSONObject.getString("appVersion"), jSONObject.getLong("timestamp"));
        } catch (JSONException e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 23);
            sb.append("Failed to parse token: ");
            sb.append(valueOf);
            Log.w("FirebaseInstanceId", sb.toString());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m16602a(String str, String str2, long j) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", str);
            jSONObject.put("appVersion", str2);
            jSONObject.put("timestamp", j);
            return jSONObject.toString();
        } catch (JSONException e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 24);
            sb.append("Failed to encode token: ");
            sb.append(valueOf);
            Log.w("FirebaseInstanceId", sb.toString());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m16604a(@Nullable C4455ab abVar) {
        if (abVar == null) {
            return null;
        }
        return abVar.f25164a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final boolean m16601b(String str) {
        return System.currentTimeMillis() > this.f25166d + f25163b || !str.equals(this.f25165c);
    }
}
