package com.tencent.wxop.stat.event;

import android.content.Context;
import com.tencent.wxop.stat.StatConfig;
import com.tencent.wxop.stat.StatSpecifyReportedInfo;
import com.tencent.wxop.stat.common.C13394b;
import com.tencent.wxop.stat.common.C13410r;
import java.io.PrintWriter;
import java.io.StringWriter;
import org.json.JSONObject;

/* renamed from: com.tencent.wxop.stat.event.d */
/* loaded from: classes5.dex */
public class C13416d extends AbstractC13417e {

    /* renamed from: a */
    private String f46941a;

    /* renamed from: m */
    private int f46942m;

    /* renamed from: n */
    private int f46943n;

    /* renamed from: o */
    private Thread f46944o;

    public C13416d(Context context, int i, int i2, Throwable th, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        super(context, i, statSpecifyReportedInfo);
        this.f46943n = 100;
        this.f46944o = null;
        m26180a(i2, th);
    }

    public C13416d(Context context, int i, int i2, Throwable th, Thread thread, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        super(context, i, statSpecifyReportedInfo);
        this.f46943n = 100;
        this.f46944o = null;
        m26180a(i2, th);
        this.f46944o = thread;
    }

    public C13416d(Context context, int i, String str, int i2, int i3, Thread thread, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        super(context, i, statSpecifyReportedInfo);
        this.f46943n = 100;
        this.f46944o = null;
        if (str != null) {
            i3 = i3 <= 0 ? StatConfig.getMaxReportEventLength() : i3;
            if (str.length() <= i3) {
                this.f46941a = str;
            } else {
                this.f46941a = str.substring(0, i3);
            }
        }
        this.f46944o = thread;
        this.f46942m = i2;
    }

    /* renamed from: a */
    private void m26180a(int i, Throwable th) {
        if (th != null) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            this.f46941a = stringWriter.toString();
            this.f46942m = i;
            printWriter.close();
        }
    }

    @Override // com.tencent.wxop.stat.event.AbstractC13417e
    /* renamed from: a */
    public EventType mo26172a() {
        return EventType.ERROR;
    }

    @Override // com.tencent.wxop.stat.event.AbstractC13417e
    /* renamed from: a */
    public boolean mo26171a(JSONObject jSONObject) {
        C13410r.m26195a(jSONObject, "er", this.f46941a);
        jSONObject.put("ea", this.f46942m);
        int i = this.f46942m;
        if (i != 2 && i != 3) {
            return true;
        }
        new C13394b(this.f46956l).m26275a(jSONObject, this.f46944o);
        return true;
    }
}
