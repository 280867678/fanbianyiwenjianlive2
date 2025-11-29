package com.mixpanel.android.mpmetrics;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class InAppButton implements Parcelable {
    public static final Parcelable.Creator<InAppButton> CREATOR = new Parcelable.Creator<InAppButton>() { // from class: com.mixpanel.android.mpmetrics.InAppButton.1
        /* renamed from: a */
        public InAppButton createFromParcel(Parcel parcel) {
            return new InAppButton(parcel);
        }

        /* renamed from: a */
        public InAppButton[] newArray(int i) {
            return new InAppButton[i];
        }
    };

    /* renamed from: a */
    private static final String f26724a = "MixpanelAPI.InAppButton";

    /* renamed from: b */
    private JSONObject f26725b;

    /* renamed from: c */
    private String f26726c;

    /* renamed from: d */
    private int f26727d;

    /* renamed from: e */
    private int f26728e;

    /* renamed from: f */
    private int f26729f;

    /* renamed from: g */
    private String f26730g;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public InAppButton(Parcel parcel) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject = new JSONObject(parcel.readString());
        } catch (JSONException unused) {
            Log.e(f26724a, "Error reading JSON when creating InAppButton from Parcel");
        }
        this.f26725b = jSONObject;
        this.f26726c = parcel.readString();
        this.f26727d = parcel.readInt();
        this.f26728e = parcel.readInt();
        this.f26729f = parcel.readInt();
        this.f26730g = parcel.readString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public InAppButton(JSONObject jSONObject) throws JSONException {
        this.f26725b = jSONObject;
        this.f26726c = jSONObject.getString("text");
        this.f26727d = jSONObject.getInt("text_color");
        this.f26728e = jSONObject.getInt("bg_color");
        this.f26729f = jSONObject.getInt("border_color");
        this.f26730g = jSONObject.getString("cta_url");
    }

    /* renamed from: a */
    public String m43061a() {
        return this.f26726c;
    }

    /* renamed from: b */
    public int m43060b() {
        return this.f26727d;
    }

    /* renamed from: c */
    public int m43059c() {
        return this.f26728e;
    }

    /* renamed from: d */
    public int m43058d() {
        return this.f26729f;
    }

    /* renamed from: e */
    public String m43057e() {
        return this.f26730g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f26725b.toString());
        parcel.writeString(this.f26726c);
        parcel.writeInt(this.f26727d);
        parcel.writeInt(this.f26728e);
        parcel.writeInt(this.f26729f);
        parcel.writeString(this.f26730g);
    }

    public String toString() {
        return this.f26725b.toString();
    }
}
