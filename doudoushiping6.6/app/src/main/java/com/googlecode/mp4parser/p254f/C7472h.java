package com.googlecode.mp4parser.p254f;

import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.googlecode.mp4parser.f.h */
/* loaded from: classes4.dex */
public class C7472h extends AbstractC7475j {

    /* renamed from: a */
    Logger f24945a;

    public C7472h(String str) {
        this.f24945a = Logger.getLogger(str);
    }

    @Override // com.googlecode.mp4parser.p254f.AbstractC7475j
    /* renamed from: a */
    public void mo45116a(String str) {
        this.f24945a.log(Level.FINE, str);
    }

    @Override // com.googlecode.mp4parser.p254f.AbstractC7475j
    /* renamed from: b */
    public void mo45115b(String str) {
        this.f24945a.log(Level.WARNING, str);
    }

    @Override // com.googlecode.mp4parser.p254f.AbstractC7475j
    /* renamed from: c */
    public void mo45114c(String str) {
        this.f24945a.log(Level.SEVERE, str);
    }
}
