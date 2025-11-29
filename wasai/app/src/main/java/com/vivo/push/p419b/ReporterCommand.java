package com.vivo.push.p419b;

import android.text.TextUtils;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.vivo.push.BundleWapper;
import com.vivo.push.PushCommand;
import com.vivo.push.p424g.C4598s;
import java.util.HashMap;

/* renamed from: com.vivo.push.b.t */
/* loaded from: classes2.dex */
public final class ReporterCommand extends PushCommand {

    /* renamed from: a */
    private HashMap<String, String> f19086a;

    /* renamed from: b */
    private long f19087b;

    public ReporterCommand() {
        super(GLMapStaticValue.AM_PARAMETERNAME_SETISSTIMAP);
    }

    public ReporterCommand(long j) {
        this();
        this.f19087b = j;
    }

    /* renamed from: a */
    public final void m5364a(HashMap<String, String> hashMap) {
        this.f19086a = hashMap;
    }

    @Override // com.vivo.push.PushCommand
    /* renamed from: a */
    public final void mo5068a(BundleWapper dVar) {
        dVar.m5323a("ReporterCommand.EXTRA_PARAMS", this.f19086a);
        dVar.m5324a("ReporterCommand.EXTRA_REPORTER_TYPE", this.f19087b);
    }

    @Override // com.vivo.push.PushCommand
    public final String toString() {
        return "ReporterCommand（" + this.f19087b + ")";
    }

    /* renamed from: a */
    public final void m5365a() {
        if (this.f19086a == null) {
            C4598s.m5122d("ReporterCommand", "reportParams is empty");
            return;
        }
        StringBuilder sb = new StringBuilder("report message reportType:");
        sb.append(this.f19087b);
        sb.append(",msgId:");
        String str = this.f19086a.get("messageID");
        if (TextUtils.isEmpty(str)) {
            str = this.f19086a.get("message_id");
        }
        sb.append(str);
        C4598s.m5122d("ReporterCommand", sb.toString());
    }
}
