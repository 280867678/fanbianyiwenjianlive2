package com.google.firebase.iid;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.firebase.iid.ab */
/* loaded from: classes.dex */
final class C4092ab {

    /* renamed from: b */
    private static final long f23137b = TimeUnit.DAYS.toMillis(7);

    /* renamed from: a */
    final String f23138a;

    /* renamed from: c */
    private final String f23139c;

    /* renamed from: d */
    private final long f23140d;

    private C4092ab(String str, String str2, long j) {
        this.f23138a = str;
        this.f23139c = str2;
        this.f23140d = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C4092ab m14018a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new C4092ab(str, null, 0L);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new C4092ab(jSONObject.getString("token"), jSONObject.getString("appVersion"), jSONObject.getLong("timestamp"));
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
    public static String m14017a(String str, String str2, long j) {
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
    public static String m14019a(@Nullable C4092ab abVar) {
        if (abVar == null) {
            return null;
        }
        return abVar.f23138a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final boolean m14016b(String str) {
        return System.currentTimeMillis() > this.f23140d + f23137b || !str.equals(this.f23139c);
    }
}
