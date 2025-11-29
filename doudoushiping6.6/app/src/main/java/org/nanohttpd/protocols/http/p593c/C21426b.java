package org.nanohttpd.protocols.http.p593c;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import org.nanohttpd.protocols.http.NanoHTTPD;

/* renamed from: org.nanohttpd.protocols.http.c.b */
/* loaded from: classes.dex */
public class C21426b implements AbstractC21429e {

    /* renamed from: a */
    private final File f66221a = new File(System.getProperty("java.io.tmpdir"));

    /* renamed from: b */
    private final List<AbstractC21428d> f66222b;

    public C21426b() {
        if (!this.f66221a.exists()) {
            this.f66221a.mkdirs();
        }
        this.f66222b = new ArrayList();
    }

    @Override // org.nanohttpd.protocols.http.p593c.AbstractC21429e
    /* renamed from: a */
    public void mo1570a() {
        for (AbstractC21428d dVar : this.f66222b) {
            try {
                dVar.mo1573a();
            } catch (Exception e) {
                NanoHTTPD.f66165k.log(Level.WARNING, "could not delete file ", (Throwable) e);
            }
        }
        this.f66222b.clear();
    }

    @Override // org.nanohttpd.protocols.http.p593c.AbstractC21429e
    /* renamed from: a */
    public AbstractC21428d mo1569a(String str) throws Exception {
        C21425a aVar = new C21425a(this.f66221a);
        this.f66222b.add(aVar);
        return aVar;
    }
}
