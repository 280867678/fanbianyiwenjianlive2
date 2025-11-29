package org.eclipse.jetty.client;

import java.io.IOException;
import org.eclipse.jetty.p561io.AbstractC20592e;

/* renamed from: org.eclipse.jetty.client.j */
/* loaded from: classes.dex */
public class C20503j implements AbstractC20502i {

    /* renamed from: a */
    AbstractC20502i f63144a;

    /* renamed from: b */
    boolean f63145b;

    /* renamed from: c */
    boolean f63146c;

    /* renamed from: d */
    boolean f63147d;

    /* renamed from: e */
    private AbstractC20592e f63148e;

    /* renamed from: f */
    private int f63149f;

    /* renamed from: g */
    private AbstractC20592e f63150g;

    public C20503j() {
        this.f63147d = true;
        this.f63144a = null;
        this.f63145b = false;
        this.f63146c = false;
    }

    public C20503j(AbstractC20502i iVar, boolean z) {
        this.f63147d = true;
        this.f63144a = iVar;
        this.f63145b = z;
        this.f63146c = z;
    }

    /* renamed from: g */
    public AbstractC20502i m5853g() {
        return this.f63144a;
    }

    /* renamed from: a */
    public void m5857a(AbstractC20502i iVar) {
        this.f63144a = iVar;
    }

    /* renamed from: h */
    public boolean m5852h() {
        return this.f63145b;
    }

    /* renamed from: i */
    public boolean m5851i() {
        return this.f63146c;
    }

    /* renamed from: a */
    public void m5856a(boolean z) {
        this.f63145b = z;
    }

    /* renamed from: b */
    public void m5855b(boolean z) {
        this.f63146c = z;
    }

    /* renamed from: c */
    public void m5854c(boolean z) {
        this.f63147d = z;
    }

    @Override // org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: a */
    public void mo5846a(Throwable th) {
        if (this.f63145b) {
            this.f63144a.mo5846a(th);
        }
    }

    @Override // org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: b */
    public void mo5842b(Throwable th) {
        if (this.f63145b || this.f63146c) {
            this.f63144a.mo5842b(th);
        }
    }

    @Override // org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: e */
    public void mo5847e() {
        if (this.f63145b || this.f63146c) {
            this.f63144a.mo5847e();
        }
    }

    @Override // org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: a */
    public void mo5850a() throws IOException {
        if (this.f63145b) {
            this.f63144a.mo5850a();
        }
    }

    @Override // org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: b */
    public void mo5843b() throws IOException {
        if (this.f63145b) {
            this.f63144a.mo5843b();
        }
    }

    @Override // org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: d */
    public void mo5841d() throws IOException {
        if (this.f63146c) {
            if (!this.f63147d) {
                this.f63144a.mo5845a(this.f63148e, this.f63149f, this.f63150g);
            }
            this.f63144a.mo5841d();
        }
    }

    @Override // org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: a */
    public void mo5849a(AbstractC20592e eVar) throws IOException {
        if (this.f63146c) {
            this.f63144a.mo5849a(eVar);
        }
    }

    @Override // org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: a */
    public void mo5844a(AbstractC20592e eVar, AbstractC20592e eVar2) throws IOException {
        if (this.f63146c) {
            this.f63144a.mo5844a(eVar, eVar2);
        }
    }

    @Override // org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: c */
    public void mo5848c() throws IOException {
        if (this.f63146c) {
            this.f63144a.mo5848c();
        }
    }

    @Override // org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: a */
    public void mo5845a(AbstractC20592e eVar, int i, AbstractC20592e eVar2) throws IOException {
        if (this.f63146c) {
            this.f63144a.mo5845a(eVar, i, eVar2);
            return;
        }
        this.f63148e = eVar;
        this.f63149f = i;
        this.f63150g = eVar2;
    }

    @Override // org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: f */
    public void mo5840f() {
        if (this.f63145b) {
            this.f63144a.mo5840f();
        }
    }
}
