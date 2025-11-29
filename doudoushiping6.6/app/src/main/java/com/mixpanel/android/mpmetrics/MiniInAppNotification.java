package com.mixpanel.android.mpmetrics;

import android.os.Parcel;
import android.os.Parcelable;
import com.mixpanel.android.mpmetrics.InAppNotification;
import com.mixpanel.android.util.C8432d;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MiniInAppNotification extends InAppNotification {
    public static final Parcelable.Creator<MiniInAppNotification> CREATOR = new Parcelable.Creator<MiniInAppNotification>() { // from class: com.mixpanel.android.mpmetrics.MiniInAppNotification.1
        /* renamed from: a */
        public MiniInAppNotification createFromParcel(Parcel parcel) {
            return new MiniInAppNotification(parcel);
        }

        /* renamed from: a */
        public MiniInAppNotification[] newArray(int i) {
            return new MiniInAppNotification[i];
        }
    };

    /* renamed from: e */
    private final String f26794e;

    /* renamed from: f */
    private final int f26795f;

    /* renamed from: g */
    private final int f26796g;

    public MiniInAppNotification(Parcel parcel) {
        super(parcel);
        this.f26794e = parcel.readString();
        this.f26795f = parcel.readInt();
        this.f26796g = parcel.readInt();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MiniInAppNotification(JSONObject jSONObject) throws BadDecideObjectException {
        super(jSONObject);
        try {
            this.f26794e = C8432d.m42396a(jSONObject, "cta_url");
            this.f26795f = jSONObject.getInt("image_tint_color");
            this.f26796g = jSONObject.getInt("border_color");
        } catch (JSONException e) {
            throw new BadDecideObjectException("Notification JSON was unexpected or bad", e);
        }
    }

    /* renamed from: p */
    public String m43000p() {
        return this.f26794e;
    }

    /* renamed from: q */
    public int m42999q() {
        return this.f26795f;
    }

    /* renamed from: r */
    public int m42998r() {
        return this.f26796g;
    }

    @Override // com.mixpanel.android.mpmetrics.InAppNotification, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f26794e);
        parcel.writeInt(this.f26795f);
        parcel.writeInt(this.f26796g);
    }

    @Override // com.mixpanel.android.mpmetrics.InAppNotification
    /* renamed from: e */
    public InAppNotification.Type mo42914e() {
        return InAppNotification.Type.MINI;
    }
}
