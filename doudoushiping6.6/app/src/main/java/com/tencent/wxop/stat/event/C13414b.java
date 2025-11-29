package com.tencent.wxop.stat.event;

import android.content.Context;
import com.tencent.wxop.stat.StatServiceImpl;
import com.tencent.wxop.stat.StatSpecifyReportedInfo;
import java.util.Map;
import java.util.Properties;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.tencent.wxop.stat.event.b */
/* loaded from: classes5.dex */
public class C13414b extends AbstractC13417e {

    /* renamed from: a */
    protected C13415c f46936a = new C13415c();

    /* renamed from: m */
    private long f46937m = -1;

    public C13414b(Context context, int i, String str, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        super(context, i, statSpecifyReportedInfo);
        this.f46936a.f46938a = str;
    }

    /* renamed from: h */
    private void m26181h() {
        Properties commonKeyValueForKVEvent;
        if (!(this.f46936a.f46938a == null || (commonKeyValueForKVEvent = StatServiceImpl.getCommonKeyValueForKVEvent(this.f46936a.f46938a)) == null || commonKeyValueForKVEvent.size() <= 0)) {
            if (this.f46936a.f46940c == null || this.f46936a.f46940c.length() == 0) {
                this.f46936a.f46940c = new JSONObject(commonKeyValueForKVEvent);
                return;
            }
            for (Map.Entry entry : commonKeyValueForKVEvent.entrySet()) {
                try {
                    this.f46936a.f46940c.put(entry.getKey().toString(), entry.getValue());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @Override // com.tencent.wxop.stat.event.AbstractC13417e
    /* renamed from: a */
    public EventType mo26172a() {
        return EventType.CUSTOM;
    }

    /* renamed from: a */
    public void m26183a(long j) {
        this.f46937m = j;
    }

    @Override // com.tencent.wxop.stat.event.AbstractC13417e
    /* renamed from: a */
    public boolean mo26171a(JSONObject jSONObject) {
        String str;
        Object obj;
        jSONObject.put("ei", this.f46936a.f46938a);
        long j = this.f46937m;
        if (j > 0) {
            jSONObject.put("du", j);
        }
        if (this.f46936a.f46939b == null) {
            m26181h();
            obj = this.f46936a.f46940c;
            str = "kv";
        } else {
            obj = this.f46936a.f46939b;
            str = "ar";
        }
        jSONObject.put(str, obj);
        return true;
    }

    /* renamed from: b */
    public C13415c m26182b() {
        return this.f46936a;
    }
}
