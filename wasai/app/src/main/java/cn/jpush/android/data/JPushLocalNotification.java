package cn.jpush.android.data;

import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.helper.Logger;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class JPushLocalNotification implements Serializable {
    private static final long serialVersionUID = 1472982106750878137L;

    /* renamed from: f */
    private String f6740f;

    /* renamed from: g */
    private String f6741g;

    /* renamed from: h */
    private String f6742h;

    /* renamed from: i */
    private long f6743i;

    /* renamed from: a */
    private int f6735a = 1;

    /* renamed from: b */
    private String f6736b = "";

    /* renamed from: c */
    private String f6737c = "00";

    /* renamed from: d */
    private String f6738d = "00";

    /* renamed from: e */
    private long f6739e = 0;

    /* renamed from: j */
    private long f6744j = 1;

    /* renamed from: k */
    private int f6745k = 1;

    /* renamed from: l */
    private String f6746l = "";

    /* renamed from: m */
    private String f6747m = "";

    /* renamed from: a */
    private void m18418a(String str, String str2, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str2)) {
            jSONObject.put(str, str2);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f6744j == ((JPushLocalNotification) obj).f6744j;
    }

    public long getBroadcastTime() {
        return this.f6739e;
    }

    public long getBuilderId() {
        return this.f6743i;
    }

    public String getContent() {
        return this.f6740f;
    }

    public String getExtras() {
        return this.f6742h;
    }

    public long getNotificationId() {
        return this.f6744j;
    }

    public String getTitle() {
        return this.f6741g;
    }

    public int hashCode() {
        long j = this.f6744j;
        return (int) (j ^ (j >>> 32));
    }

    public void setBroadcastTime(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i < 0 || i2 < 1 || i2 > 12 || i3 < 1 || i3 > 31 || i4 < 0 || i4 > 23 || i5 < 0 || i5 > 59 || i6 < 0 || i6 > 59) {
            Logger.m18394ee("JPushLocalNotification", "Set time fail! Please check your args!");
            return;
        }
        Calendar instance = Calendar.getInstance();
        instance.set(i, i2 - 1, i3, i4, i5, i6);
        Date time = instance.getTime();
        long currentTimeMillis = System.currentTimeMillis();
        if (time.getTime() < currentTimeMillis) {
            this.f6739e = currentTimeMillis;
        } else {
            this.f6739e = time.getTime();
        }
    }

    public void setBroadcastTime(long j) {
        this.f6739e = j;
    }

    public void setBroadcastTime(Date date) {
        this.f6739e = date.getTime();
    }

    public void setBuilderId(long j) {
        this.f6743i = j;
    }

    public void setContent(String str) {
        this.f6740f = str;
    }

    public void setExtras(String str) {
        this.f6742h = str;
    }

    public void setNotificationId(long j) {
        this.f6744j = (int) j;
    }

    public void setTitle(String str) {
        this.f6741g = str;
    }

    public String toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (!TextUtils.isEmpty(this.f6742h)) {
                jSONObject2.put("n_extras", new JSONObject(this.f6742h));
            }
            m18418a("n_content", this.f6740f, jSONObject2);
            m18418a("n_title", this.f6741g, jSONObject2);
            m18418a("n_content", this.f6740f, jSONObject2);
            jSONObject2.put("ad_t", 0);
            jSONObject.put("m_content", jSONObject2);
            m18418a(JThirdPlatFormInterface.KEY_MSG_ID, "" + this.f6744j, jSONObject);
            m18418a("content_type", this.f6747m, jSONObject);
            m18418a("override_msg_id", this.f6746l, jSONObject);
            jSONObject.put("n_only", this.f6745k);
            jSONObject.put("n_builder_id", this.f6743i);
            jSONObject.put("show_type", 3);
            jSONObject.put("notificaion_type", 1);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }
}
