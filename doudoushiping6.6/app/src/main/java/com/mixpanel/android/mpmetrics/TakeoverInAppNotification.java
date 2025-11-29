package com.mixpanel.android.mpmetrics;

import android.os.Parcel;
import android.os.Parcelable;
import com.mixpanel.android.mpmetrics.InAppNotification;
import com.mixpanel.android.util.C8432d;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TakeoverInAppNotification extends InAppNotification {
    public static final Parcelable.Creator<TakeoverInAppNotification> CREATOR = new Parcelable.Creator<TakeoverInAppNotification>() { // from class: com.mixpanel.android.mpmetrics.TakeoverInAppNotification.1
        /* renamed from: a */
        public TakeoverInAppNotification createFromParcel(Parcel parcel) {
            return new TakeoverInAppNotification(parcel);
        }

        /* renamed from: a */
        public TakeoverInAppNotification[] newArray(int i) {
            return new TakeoverInAppNotification[i];
        }
    };

    /* renamed from: e */
    private final ArrayList<InAppButton> f26871e;

    /* renamed from: f */
    private final int f26872f;

    /* renamed from: g */
    private final String f26873g;

    /* renamed from: h */
    private final int f26874h;

    /* renamed from: i */
    private final boolean f26875i;

    public TakeoverInAppNotification(Parcel parcel) {
        super(parcel);
        this.f26871e = parcel.createTypedArrayList(InAppButton.CREATOR);
        this.f26872f = parcel.readInt();
        this.f26873g = parcel.readString();
        this.f26874h = parcel.readInt();
        this.f26875i = parcel.readByte() != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TakeoverInAppNotification(JSONObject jSONObject) throws BadDecideObjectException {
        super(jSONObject);
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("buttons");
            this.f26871e = new ArrayList<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                this.f26871e.add(new InAppButton((JSONObject) jSONArray.get(i)));
            }
            this.f26872f = jSONObject.getInt("close_color");
            this.f26873g = C8432d.m42396a(jSONObject, "title");
            this.f26874h = jSONObject.optInt("title_color");
            this.f26875i = m43029o().getBoolean("image_fade");
        } catch (JSONException e) {
            throw new BadDecideObjectException("Notification JSON was unexpected or bad", e);
        }
    }

    /* renamed from: p */
    public boolean m42913p() {
        return this.f26873g != null;
    }

    /* renamed from: q */
    public String m42912q() {
        return this.f26873g;
    }

    /* renamed from: r */
    public int m42911r() {
        return this.f26874h;
    }

    /* renamed from: s */
    public int m42910s() {
        return this.f26872f;
    }

    /* renamed from: a */
    public InAppButton m42915a(int i) {
        if (this.f26871e.size() > i) {
            return this.f26871e.get(i);
        }
        return null;
    }

    /* renamed from: t */
    public int m42909t() {
        return this.f26871e.size();
    }

    /* renamed from: u */
    public boolean m42908u() {
        return this.f26875i;
    }

    @Override // com.mixpanel.android.mpmetrics.InAppNotification, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.f26871e);
        parcel.writeInt(this.f26872f);
        parcel.writeString(this.f26873g);
        parcel.writeInt(this.f26874h);
        parcel.writeByte(this.f26875i ? (byte) 1 : (byte) 0);
    }

    @Override // com.mixpanel.android.mpmetrics.InAppNotification
    /* renamed from: e */
    public InAppNotification.Type mo42914e() {
        return InAppNotification.Type.TAKEOVER;
    }
}
