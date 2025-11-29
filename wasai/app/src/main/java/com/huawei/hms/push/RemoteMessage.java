package com.huawei.hms.push;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.push.p334a.C3422a;
import com.huawei.hms.support.p344d.HMSLog;
import com.tencent.open.SocialConstants;
import com.tencent.qcloud.tim.uikit.utils.TUIKitConstants;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.push.b */
/* loaded from: classes.dex */
public final class RemoteMessage implements Parcelable {

    /* renamed from: i */
    private Bundle f16059i;

    /* renamed from: j */
    private C3425a f16060j;

    /* renamed from: a */
    private static final String[] f16051a = new String[0];

    /* renamed from: b */
    private static final int[] f16052b = new int[0];

    /* renamed from: c */
    private static final long[] f16053c = new long[0];

    /* renamed from: d */
    private static final HashMap<String, Object> f16054d = new HashMap<>(6);

    /* renamed from: e */
    private static final HashMap<String, Object> f16055e = new HashMap<>(8);

    /* renamed from: f */
    private static final HashMap<String, Object> f16056f = new HashMap<>(8);

    /* renamed from: g */
    private static final HashMap<String, Object> f16057g = new HashMap<>(8);

    /* renamed from: h */
    private static final HashMap<String, Object> f16058h = new HashMap<>(3);
    public static final Parcelable.Creator<RemoteMessage> CREATOR = new Parcelable.Creator<RemoteMessage>() { // from class: com.huawei.hms.push.b.1
        /* renamed from: a */
        public RemoteMessage createFromParcel(Parcel parcel) {
            return new RemoteMessage(parcel);
        }

        /* renamed from: a */
        public RemoteMessage[] newArray(int i) {
            return new RemoteMessage[i];
        }
    };

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    static {
        f16054d.put(TUIKitConstants.ProfileType.FROM, "");
        f16054d.put("collapseKey", "");
        f16054d.put("sendTime", "");
        f16054d.put("ttl", 86400);
        f16054d.put("urgency", 2);
        f16054d.put("oriUrgency", 2);
        f16054d.put("sendMode", 0);
        f16054d.put("receiptMode", 0);
        f16055e.put("title_loc_key", "");
        f16055e.put("body_loc_key", "");
        f16055e.put("notifyIcon", "");
        f16055e.put("title_loc_args", f16051a);
        f16055e.put("body_loc_args", f16051a);
        f16055e.put("ticker", "");
        f16055e.put("notifyTitle", "");
        f16055e.put("content", "");
        f16056f.put("icon", "");
        f16056f.put("color", "");
        f16056f.put("sound", "");
        f16056f.put("defaultLightSettings", 1);
        f16056f.put("lightSettings", f16052b);
        f16056f.put("defaultSound", 1);
        f16056f.put("defaultVibrateTimings", 1);
        f16056f.put("vibrateTimings", f16053c);
        f16057g.put("tag", "");
        f16057g.put("when", "");
        f16057g.put("localOnly", 1);
        f16057g.put("badgeSetNum", "");
        f16057g.put("priority", "");
        f16057g.put("autoCancel", 1);
        f16057g.put("visibility", "");
        f16057g.put("channelId", "");
        f16058h.put("acn", "");
        f16058h.put("intentUri", "");
        f16058h.put(SocialConstants.PARAM_URL, "");
    }

    public RemoteMessage(Bundle bundle) {
        this.f16059i = m8193a(bundle);
    }

    public RemoteMessage(Parcel parcel) {
        this.f16059i = parcel.readBundle();
        this.f16060j = (C3425a) parcel.readSerializable();
    }

    /* renamed from: a */
    private Bundle m8193a(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        JSONObject b = m8189b(bundle);
        JSONObject a = m8192a(b);
        String a2 = C3422a.m8202a(a, "data", (String) null);
        bundle2.putString("device_token", bundle.getString("device_token"));
        JSONObject b2 = m8188b(a);
        JSONObject c = m8187c(b2);
        JSONObject d = m8186d(b2);
        if (bundle.getInt("inputType") != 1 || !AbstractC3434v.m8072a(a, b2, a2)) {
            String string = bundle.getString("to");
            String string2 = bundle.getString("message_type");
            String a3 = C3422a.m8202a(a, "msgId", (String) null);
            bundle2.putString("to", string);
            bundle2.putString("data", a2);
            bundle2.putString("msgId", a3);
            bundle2.putString("message_type", string2);
            C3422a.m8205a(b, bundle2, f16054d);
            bundle2.putBundle("notification", m8191a(b, a, b2, c, d));
            return bundle2;
        }
        bundle2.putString("data", AbstractC3427e.m8177a(bundle.getByteArray("message_body")));
        return bundle2;
    }

    /* renamed from: a */
    private Bundle m8191a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5) {
        Bundle bundle = new Bundle();
        C3422a.m8205a(jSONObject3, bundle, f16055e);
        C3422a.m8205a(jSONObject4, bundle, f16056f);
        C3422a.m8205a(jSONObject, bundle, f16057g);
        C3422a.m8205a(jSONObject5, bundle, f16058h);
        bundle.putInt("notifyId", C3422a.m8204a(jSONObject2, "notifyId", 0));
        return bundle;
    }

    /* renamed from: a */
    public Map<String, String> m8194a() {
        HashMap hashMap = new HashMap();
        String string = this.f16059i.getString("data");
        if (string != null && !string.trim().isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String valueOf = String.valueOf(keys.next());
                    hashMap.put(valueOf, String.valueOf(jSONObject.get(valueOf)));
                }
            } catch (JSONException unused) {
                HMSLog.m7976c("RemoteMessage", "JSONException: get data from map failed");
            }
        }
        return hashMap;
    }

    /* renamed from: b */
    public C3425a m8190b() {
        Bundle bundle = this.f16059i.getBundle("notification");
        if (this.f16060j == null && bundle != null) {
            this.f16060j = new C3425a(bundle);
        }
        if (this.f16060j == null) {
            this.f16060j = new C3425a(new Bundle());
        }
        return this.f16060j;
    }

    /* compiled from: RemoteMessage.java */
    /* renamed from: com.huawei.hms.push.b$a */
    /* loaded from: classes.dex */
    public static class C3425a implements Serializable {

        /* renamed from: A */
        private final long[] f16061A;

        /* renamed from: B */
        private final String f16062B;

        /* renamed from: a */
        private final String f16063a;

        /* renamed from: b */
        private final String f16064b;

        /* renamed from: c */
        private final String[] f16065c;

        /* renamed from: d */
        private final String f16066d;

        /* renamed from: e */
        private final String f16067e;

        /* renamed from: f */
        private final String[] f16068f;

        /* renamed from: g */
        private final String f16069g;

        /* renamed from: h */
        private final String f16070h;

        /* renamed from: i */
        private final String f16071i;

        /* renamed from: j */
        private final String f16072j;

        /* renamed from: k */
        private final String f16073k;

        /* renamed from: l */
        private final String f16074l;

        /* renamed from: m */
        private final String f16075m;

        /* renamed from: n */
        private final Uri f16076n;

        /* renamed from: o */
        private final int f16077o;

        /* renamed from: p */
        private final String f16078p;

        /* renamed from: q */
        private final int f16079q;

        /* renamed from: r */
        private final int f16080r;

        /* renamed from: s */
        private final int f16081s;

        /* renamed from: t */
        private final int[] f16082t;

        /* renamed from: u */
        private final String f16083u;

        /* renamed from: v */
        private final int f16084v;

        /* renamed from: w */
        private final String f16085w;

        /* renamed from: x */
        private final int f16086x;

        /* renamed from: y */
        private final String f16087y;

        /* renamed from: z */
        private final String f16088z;

        private C3425a(Bundle bundle) {
            this.f16063a = bundle.getString("notifyTitle");
            this.f16066d = bundle.getString("content");
            this.f16064b = bundle.getString("title_loc_key");
            this.f16067e = bundle.getString("body_loc_key");
            this.f16065c = bundle.getStringArray("title_loc_args");
            this.f16068f = bundle.getStringArray("body_loc_args");
            this.f16069g = bundle.getString("icon");
            this.f16072j = bundle.getString("color");
            this.f16070h = bundle.getString("sound");
            this.f16071i = bundle.getString("tag");
            this.f16075m = bundle.getString("channelId");
            this.f16073k = bundle.getString("acn");
            this.f16074l = bundle.getString("intentUri");
            this.f16077o = bundle.getInt("notifyId");
            String string = bundle.getString(SocialConstants.PARAM_URL);
            this.f16076n = !TextUtils.isEmpty(string) ? Uri.parse(string) : null;
            this.f16078p = bundle.getString("notifyIcon");
            this.f16079q = bundle.getInt("defaultLightSettings");
            this.f16080r = bundle.getInt("defaultSound");
            this.f16081s = bundle.getInt("defaultVibrateTimings");
            this.f16082t = bundle.getIntArray("lightSettings");
            this.f16083u = bundle.getString("when");
            this.f16084v = bundle.getInt("localOnly");
            this.f16085w = bundle.getString("badgeSetNum", null);
            this.f16086x = bundle.getInt("autoCancel");
            this.f16087y = bundle.getString("priority", null);
            this.f16088z = bundle.getString("ticker");
            this.f16061A = bundle.getLongArray("vibrateTimings");
            this.f16062B = bundle.getString("visibility", null);
        }

        /* renamed from: a */
        public String m8183a() {
            return this.f16074l;
        }

        /* renamed from: b */
        public int m8182b() {
            return this.f16077o;
        }
    }

    /* renamed from: b */
    private static JSONObject m8189b(Bundle bundle) {
        try {
            return new JSONObject(AbstractC3427e.m8177a(bundle.getByteArray("message_body")));
        } catch (JSONException unused) {
            HMSLog.m7976c("RemoteMessage", "JSONException:parse message body failed.");
            return null;
        }
    }

    /* renamed from: a */
    private static JSONObject m8192a(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject("msgContent");
        }
        return null;
    }

    /* renamed from: b */
    private static JSONObject m8188b(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject("psContent");
        }
        return null;
    }

    /* renamed from: c */
    private static JSONObject m8187c(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject("notifyDetail");
        }
        return null;
    }

    /* renamed from: d */
    private static JSONObject m8186d(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject("param");
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.f16059i);
        parcel.writeSerializable(this.f16060j);
    }
}
