package com.mixpanel.android.mpmetrics;

import android.os.Parcel;
import android.os.Parcelable;
import com.mixpanel.android.mpmetrics.C8341a;
import com.mixpanel.android.util.C8435f;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class DisplayTrigger implements Parcelable {
    public static final Parcelable.Creator<DisplayTrigger> CREATOR = new Parcelable.Creator<DisplayTrigger>() { // from class: com.mixpanel.android.mpmetrics.DisplayTrigger.1
        /* renamed from: a */
        public DisplayTrigger createFromParcel(Parcel parcel) {
            return new DisplayTrigger(parcel);
        }

        /* renamed from: a */
        public DisplayTrigger[] newArray(int i) {
            return new DisplayTrigger[i];
        }
    };

    /* renamed from: a */
    private static final String f26717a = "MixpanelAPI.DisplayTrigger";

    /* renamed from: b */
    private static final String f26718b = "$any_event";

    /* renamed from: c */
    private static final String f26719c = "event";

    /* renamed from: d */
    private static final String f26720d = "selector";

    /* renamed from: e */
    private final String f26721e;

    /* renamed from: f */
    private final JSONObject f26722f;

    /* renamed from: g */
    private final SelectorEvaluator f26723g;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DisplayTrigger(JSONObject jSONObject) throws BadDecideObjectException {
        try {
            this.f26721e = jSONObject.getString("event");
            this.f26722f = jSONObject.optJSONObject(f26720d);
            this.f26723g = this.f26722f != null ? new SelectorEvaluator(this.f26722f) : null;
        } catch (JSONException e) {
            throw new BadDecideObjectException("Event triggered notification JSON was unexpected or bad", e);
        }
    }

    public DisplayTrigger(Parcel parcel) {
        JSONObject jSONObject;
        this.f26721e = parcel.readString();
        SelectorEvaluator selectorEvaluator = null;
        try {
            jSONObject = new JSONObject(parcel.readString());
        } catch (JSONException e) {
            C8435f.m42384e(f26717a, "Error parsing selector from display_trigger", e);
            jSONObject = null;
        }
        this.f26722f = jSONObject;
        JSONObject jSONObject2 = this.f26722f;
        this.f26723g = jSONObject2 != null ? new SelectorEvaluator(jSONObject2) : selectorEvaluator;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f26721e);
        parcel.writeString(this.f26722f.toString());
    }

    /* renamed from: a */
    public boolean m43064a(C8341a.C8342a aVar) {
        if (aVar == null || (!this.f26721e.equals(f26718b) && !aVar.m42862a().equals(this.f26721e))) {
            return false;
        }
        SelectorEvaluator selectorEvaluator = this.f26723g;
        if (selectorEvaluator == null) {
            return true;
        }
        try {
            return selectorEvaluator.m42933b(aVar.m42861b());
        } catch (Exception e) {
            C8435f.m42384e(f26717a, "Error evaluating selector", e);
            return false;
        }
    }
}
