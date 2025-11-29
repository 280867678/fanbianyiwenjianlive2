package com.amazonaws.cognito.clientcontext.datacollection;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.Display;
import android.view.WindowManager;
import com.umeng.socialize.net.utils.C16443b;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class DeviceDataCollector extends DataCollector {

    /* renamed from: a */
    protected static final String f6205a = "AWS.Cognito.ContextData";

    /* renamed from: b */
    protected static final String f6206b = "CognitoDeviceId";

    /* renamed from: c */
    private static final String f6207c = "ANDROID";

    /* renamed from: a */
    protected String m66048a() {
        return C16443b.f51489a;
    }

    @Override // com.amazonaws.cognito.clientcontext.datacollection.DataCollector
    /* renamed from: a */
    public Map<String, String> mo66042a(Context context) {
        HashMap hashMap = new HashMap();
        hashMap.put(DataRecordKey.f6195q, m66043d());
        hashMap.put(DataRecordKey.f6194p, f6207c);
        hashMap.put(DataRecordKey.f6193o, m66048a());
        hashMap.put(DataRecordKey.f6192n, m66046b(context));
        hashMap.put(DataRecordKey.f6198t, m66047b());
        Display c = m66044c(context);
        hashMap.put(DataRecordKey.f6196r, String.valueOf(c.getHeight()));
        hashMap.put(DataRecordKey.f6197s, String.valueOf(c.getWidth()));
        return hashMap;
    }

    /* renamed from: c */
    private Display m66044c(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
    }

    /* renamed from: b */
    protected String m66046b(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(f6205a, 0);
        if (sharedPreferences == null) {
            return null;
        }
        String string = sharedPreferences.getString(f6206b, null);
        if (string != null) {
            return string;
        }
        String str = UUID.randomUUID().toString() + C16737c.f52579I + new Date().getTime();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString(f6206b, str);
        edit.apply();
        return str;
    }

    /* renamed from: b */
    protected String m66047b() {
        return Locale.getDefault().toString();
    }

    /* renamed from: d */
    private String m66043d() {
        long rawOffset = m66045c().getRawOffset();
        long hours = TimeUnit.MILLISECONDS.toHours(rawOffset);
        long minutes = TimeUnit.MILLISECONDS.toMinutes(rawOffset) - TimeUnit.HOURS.toMinutes(hours);
        StringBuilder sb = new StringBuilder();
        sb.append(hours < 0 ? C16737c.f52603s : "");
        sb.append(String.format(Locale.US, "%02d:%02d", Long.valueOf(Math.abs(hours)), Long.valueOf(minutes)));
        return sb.toString();
    }

    /* renamed from: c */
    protected TimeZone m66045c() {
        return TimeZone.getDefault();
    }
}
