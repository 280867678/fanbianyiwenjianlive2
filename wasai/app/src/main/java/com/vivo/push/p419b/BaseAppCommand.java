package com.vivo.push.p419b;

import android.text.TextUtils;
import com.vivo.push.BundleWapper;
import com.vivo.push.PushCommand;

/* renamed from: com.vivo.push.b.a */
/* loaded from: classes2.dex */
public class BaseAppCommand extends PushCommand {

    /* renamed from: a */
    private String f19053a;

    /* renamed from: b */
    private String f19054b;

    /* renamed from: c */
    private int f19055c;

    /* renamed from: d */
    private int f19056d;

    /* renamed from: e */
    private String f19057e;

    @Override // com.vivo.push.PushCommand
    public String toString() {
        return "BaseAppCommand";
    }

    /* renamed from: a */
    public final int m5395a() {
        return this.f19056d;
    }

    /* renamed from: i_ */
    public final String m5394i_() {
        return this.f19053a;
    }

    @Override // com.vivo.push.PushCommand
    /* renamed from: a */
    protected void mo5068a(BundleWapper dVar) {
        dVar.m5322a("req_id", this.f19053a);
        dVar.m5322a("package_name", this.f19054b);
        dVar.m5324a("sdk_version", 800L);
        dVar.m5325a("PUSH_APP_STATUS", this.f19055c);
        if (!TextUtils.isEmpty(this.f19057e)) {
            dVar.m5322a("BaseAppCommand.EXTRA__HYBRIDVERSION", this.f19057e);
        }
    }
}
