package com.vivo.push;

import android.content.Intent;
import android.os.Bundle;
import com.vivo.push.p424g.C4598s;

/* renamed from: com.vivo.push.m */
/* loaded from: classes2.dex */
public abstract class PushCommand {

    /* renamed from: a */
    private int f19302a;

    /* renamed from: b */
    private String f19303b;

    /* renamed from: a */
    protected abstract void mo5068a(BundleWapper dVar);

    /* renamed from: b */
    public boolean mo5067b() {
        return false;
    }

    public PushCommand(int i) {
        this.f19302a = -1;
        if (i >= 0) {
            this.f19302a = i;
            return;
        }
        throw new IllegalArgumentException("PushCommand: the value of command must > 0.");
    }

    /* renamed from: g */
    public final String m5062g() {
        return this.f19303b;
    }

    /* renamed from: b */
    public final void m5064b(String str) {
        this.f19303b = str;
    }

    /* renamed from: h */
    public final int m5061h() {
        return this.f19302a;
    }

    /* renamed from: a */
    public final void m5069a(Intent intent) {
        BundleWapper a = BundleWapper.m5326a(intent);
        if (a == null) {
            C4598s.m5126b("PushCommand", "bundleWapper is null");
            return;
        }
        m5065b(a);
        Bundle a2 = a.m5327a();
        if (a2 != null) {
            intent.putExtras(a2);
        }
    }

    /* renamed from: b */
    public final void m5065b(BundleWapper dVar) {
        String a = PushConstants.m5060a(this.f19302a);
        if (a == null) {
            a = "";
        }
        dVar.m5322a("method", a);
        m5063c(dVar);
    }

    /* renamed from: b */
    public final void m5066b(Intent intent) {
        BundleWapper a = BundleWapper.m5326a(intent);
        if (a == null) {
            C4598s.m5126b("PushCommand", "bundleWapper is null");
            return;
        }
        a.m5325a("method", this.f19302a);
        m5063c(a);
        Bundle a2 = a.m5327a();
        if (a2 != null) {
            intent.putExtras(a2);
        }
    }

    /* renamed from: c */
    private void m5063c(BundleWapper dVar) {
        dVar.m5325a("command", this.f19302a);
        dVar.m5322a("client_pkgname", this.f19303b);
        mo5068a(dVar);
    }

    public String toString() {
        return getClass().getSimpleName();
    }
}
