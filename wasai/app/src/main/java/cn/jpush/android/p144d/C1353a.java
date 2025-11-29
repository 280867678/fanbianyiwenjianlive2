package cn.jpush.android.p144d;

import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.d.a */
/* loaded from: classes.dex */
public class C1353a implements Serializable {
    private static final long serialVersionUID = -942487107643335186L;

    /* renamed from: a */
    public String f6613a;

    /* renamed from: b */
    public String f6614b;

    public C1353a() {
    }

    public C1353a(C1356d dVar) {
        this.f6613a = dVar.f6711c;
        this.f6614b = dVar.f6715g;
    }

    public C1353a(String str, String str2) {
        this.f6613a = str;
        this.f6614b = str2;
    }

    /* renamed from: a */
    public static C1353a m18445a(JSONObject jSONObject) {
        return new C1353a(jSONObject.optString(JThirdPlatFormInterface.KEY_MSG_ID), jSONObject.optString("override_msg_id"));
    }

    /* renamed from: a */
    public JSONObject m18446a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(JThirdPlatFormInterface.KEY_MSG_ID, this.f6613a);
            jSONObject.put("override_msg_id", this.f6614b);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1353a)) {
            return false;
        }
        C1353a aVar = (C1353a) obj;
        if (TextUtils.isEmpty(this.f6613a) || TextUtils.isEmpty(aVar.f6613a) || !TextUtils.equals(this.f6613a, aVar.f6613a)) {
            return false;
        }
        if (!TextUtils.isEmpty(this.f6614b) || !TextUtils.isEmpty(aVar.f6614b)) {
            return !TextUtils.isEmpty(this.f6614b) && !TextUtils.isEmpty(aVar.f6614b) && TextUtils.equals(this.f6614b, aVar.f6614b);
        }
        return true;
    }

    public String toString() {
        return "msg_id = " + this.f6613a + ",  override_msg_id = " + this.f6614b;
    }
}
