package com.wasai.apk.p432g;

import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.wasai.apk.p432g.PageRequester;

/* renamed from: com.wasai.apk.g.h */
/* loaded from: classes2.dex */
public class RefreshPageListener implements PageRequester.AbstractC6007b {

    /* renamed from: a */
    RefreshLayout f22962a;

    public RefreshPageListener(RefreshLayout iVar) {
        this.f22962a = iVar;
    }

    @Override // com.wasai.apk.p432g.PageRequester.AbstractC6007b
    /* renamed from: a */
    public void mo4009a() {
        RefreshLayout iVar = this.f22962a;
        if (iVar != null) {
            iVar.mo6523o();
        }
    }

    @Override // com.wasai.apk.p432g.PageRequester.AbstractC6007b
    /* renamed from: c */
    public void mo4007c() {
        RefreshLayout iVar = this.f22962a;
        if (iVar != null) {
            iVar.mo6524n();
        }
    }

    @Override // com.wasai.apk.p432g.PageRequester.AbstractC6007b
    /* renamed from: b */
    public void mo4008b() {
        RefreshLayout iVar = this.f22962a;
        if (iVar != null) {
            iVar.mo6525m();
        }
    }

    @Override // com.wasai.apk.p432g.PageRequester.AbstractC6007b
    /* renamed from: d */
    public void mo4006d() {
        RefreshLayout iVar = this.f22962a;
        if (iVar != null) {
            iVar.mo6527i(true);
            this.f22962a.mo6528h(false);
        }
    }
}
