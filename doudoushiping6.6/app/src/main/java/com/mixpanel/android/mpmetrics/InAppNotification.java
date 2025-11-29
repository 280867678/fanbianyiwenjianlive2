package com.mixpanel.android.mpmetrics;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.mixpanel.android.mpmetrics.C8341a;
import com.mixpanel.android.util.C8432d;
import com.mixpanel.android.util.C8435f;
import com.xiaomi.mipush.sdk.C16770w;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class InAppNotification implements Parcelable {

    /* renamed from: e */
    private static final String f26748e = "MixpanelAPI.InAppNotif";

    /* renamed from: f */
    private static final Pattern f26749f = Pattern.compile("(\\.[^./]+$)");

    /* renamed from: a */
    protected final JSONObject f26750a;

    /* renamed from: b */
    protected final JSONObject f26751b;

    /* renamed from: c */
    protected final int f26752c;

    /* renamed from: d */
    protected final int f26753d;

    /* renamed from: g */
    private final int f26754g;

    /* renamed from: h */
    private final String f26755h;

    /* renamed from: i */
    private final int f26756i;

    /* renamed from: j */
    private final String f26757j;

    /* renamed from: k */
    private final List<DisplayTrigger> f26758k;

    /* renamed from: l */
    private Bitmap f26759l;

    /* loaded from: classes3.dex */
    public enum Type {
        UNKNOWN { // from class: com.mixpanel.android.mpmetrics.InAppNotification.Type.1
            @Override // java.lang.Enum
            public String toString() {
                return "*unknown_type*";
            }
        },
        MINI { // from class: com.mixpanel.android.mpmetrics.InAppNotification.Type.2
            @Override // java.lang.Enum
            public String toString() {
                return "mini";
            }
        },
        TAKEOVER { // from class: com.mixpanel.android.mpmetrics.InAppNotification.Type.3
            @Override // java.lang.Enum
            public String toString() {
                return "takeover";
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public abstract Type mo42914e();

    public InAppNotification() {
        this.f26750a = null;
        this.f26751b = null;
        this.f26752c = 0;
        this.f26753d = 0;
        this.f26754g = 0;
        this.f26755h = null;
        this.f26756i = 0;
        this.f26757j = null;
        this.f26758k = null;
    }

    public InAppNotification(Parcel parcel) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject = new JSONObject(parcel.readString());
            try {
                jSONObject2 = new JSONObject(parcel.readString());
            } catch (JSONException unused) {
                C8435f.m42385e(f26748e, "Error reading JSON when creating InAppNotification from Parcel");
                jSONObject2 = jSONObject4;
                this.f26750a = jSONObject;
                this.f26751b = jSONObject2;
                this.f26752c = parcel.readInt();
                this.f26753d = parcel.readInt();
                this.f26754g = parcel.readInt();
                this.f26755h = parcel.readString();
                this.f26756i = parcel.readInt();
                this.f26757j = parcel.readString();
                this.f26759l = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
                this.f26758k = new ArrayList();
                parcel.readList(this.f26758k, null);
            }
        } catch (JSONException unused2) {
            jSONObject = jSONObject3;
        }
        this.f26750a = jSONObject;
        this.f26751b = jSONObject2;
        this.f26752c = parcel.readInt();
        this.f26753d = parcel.readInt();
        this.f26754g = parcel.readInt();
        this.f26755h = parcel.readString();
        this.f26756i = parcel.readInt();
        this.f26757j = parcel.readString();
        this.f26759l = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
        this.f26758k = new ArrayList();
        parcel.readList(this.f26758k, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public InAppNotification(JSONObject jSONObject) throws BadDecideObjectException {
        this.f26758k = new ArrayList();
        try {
            this.f26750a = jSONObject;
            this.f26751b = jSONObject.getJSONObject("extras");
            this.f26752c = jSONObject.getInt("id");
            this.f26753d = jSONObject.getInt("message_id");
            this.f26754g = jSONObject.getInt("bg_color");
            this.f26755h = C8432d.m42396a(jSONObject, C6639b.f21507c);
            this.f26756i = jSONObject.optInt("body_color");
            this.f26757j = jSONObject.getString("image_url");
            this.f26759l = Bitmap.createBitmap(500, 500, Bitmap.Config.ARGB_8888);
            JSONArray optJSONArray = jSONObject.optJSONArray("display_triggers");
            int i = 0;
            while (optJSONArray != null) {
                if (i < optJSONArray.length()) {
                    this.f26758k.add(new DisplayTrigger(optJSONArray.getJSONObject(i)));
                    i++;
                } else {
                    return;
                }
            }
        } catch (JSONException e) {
            throw new BadDecideObjectException("Notification JSON was unexpected or bad", e);
        }
    }

    /* renamed from: a */
    String m43045a() {
        return this.f26750a.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public JSONObject m43041b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("campaign_id", m43040c());
            jSONObject.put("message_id", m43039d());
            jSONObject.put(C16770w.f52683a, "inapp");
            jSONObject.put("message_subtype", mo42914e().toString());
        } catch (JSONException e) {
            C8435f.m42384e(f26748e, "Impossible JSON Exception", e);
        }
        return jSONObject;
    }

    /* renamed from: c */
    public int m43040c() {
        return this.f26752c;
    }

    /* renamed from: d */
    public int m43039d() {
        return this.f26753d;
    }

    /* renamed from: f */
    public int m43038f() {
        return this.f26754g;
    }

    /* renamed from: g */
    public boolean m43037g() {
        return this.f26755h != null;
    }

    /* renamed from: h */
    public String m43036h() {
        return this.f26755h;
    }

    /* renamed from: i */
    public int m43035i() {
        return this.f26756i;
    }

    /* renamed from: j */
    public String m43034j() {
        return this.f26757j;
    }

    /* renamed from: k */
    public String m43033k() {
        return m43042a(this.f26757j, "@2x");
    }

    /* renamed from: l */
    public String m43032l() {
        return m43042a(this.f26757j, "@4x");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m43044a(Bitmap bitmap) {
        this.f26759l = bitmap;
    }

    /* renamed from: m */
    public Bitmap m43031m() {
        return this.f26759l;
    }

    /* renamed from: n */
    public boolean m43030n() {
        List<DisplayTrigger> list = this.f26758k;
        return list != null && !list.isEmpty();
    }

    /* renamed from: a */
    public boolean m43043a(C8341a.C8342a aVar) {
        if (!m43030n()) {
            return false;
        }
        for (DisplayTrigger displayTrigger : this.f26758k) {
            if (displayTrigger.m43064a(aVar)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    static String m43042a(String str, String str2) {
        Matcher matcher = f26749f.matcher(str);
        if (!matcher.find()) {
            return str;
        }
        return matcher.replaceFirst(str2 + "$1");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public JSONObject m43029o() {
        return this.f26751b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f26750a.toString());
        parcel.writeString(this.f26751b.toString());
        parcel.writeInt(this.f26752c);
        parcel.writeInt(this.f26753d);
        parcel.writeInt(this.f26754g);
        parcel.writeString(this.f26755h);
        parcel.writeInt(this.f26756i);
        parcel.writeString(this.f26757j);
        parcel.writeParcelable(this.f26759l, i);
        parcel.writeList(this.f26758k);
    }

    public String toString() {
        return this.f26750a.toString();
    }
}
