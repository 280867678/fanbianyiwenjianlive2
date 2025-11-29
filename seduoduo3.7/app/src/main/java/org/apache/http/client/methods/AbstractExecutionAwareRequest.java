package org.apache.http.client.methods;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.apache.http.HttpRequest;
import org.apache.http.client.utils.CloneUtils;
import org.apache.http.concurrent.Cancellable;
import org.apache.http.conn.ClientConnectionRequest;
import org.apache.http.conn.ConnectionReleaseTrigger;
import org.apache.http.message.AbstractHttpMessage;
import org.apache.http.message.HeaderGroup;
import org.apache.http.params.HttpParams;

/* loaded from: classes3.dex */
public abstract class AbstractExecutionAwareRequest extends AbstractHttpMessage implements HttpExecutionAware, AbortableHttpRequest, Cloneable, HttpRequest {

    /* renamed from: c */
    public final AtomicMarkableReference<Cancellable> f42709c = new AtomicMarkableReference<>(null, false);

    @Override // org.apache.http.client.methods.AbortableHttpRequest
    @Deprecated
    /* renamed from: a */
    public void mo2007a(final ClientConnectionRequest clientConnectionRequest) {
        mo2005a(new Cancellable() { // from class: org.apache.http.client.methods.AbstractExecutionAwareRequest.1
            @Override // org.apache.http.concurrent.Cancellable
            public boolean cancel() {
                clientConnectionRequest.mo907a();
                return true;
            }
        });
    }

    public void abort() {
        while (!this.f42709c.isMarked()) {
            Cancellable reference = this.f42709c.getReference();
            if (this.f42709c.compareAndSet(reference, reference, false, true) && reference != null) {
                reference.cancel();
            }
        }
    }

    public Object clone() throws CloneNotSupportedException {
        AbstractExecutionAwareRequest abstractExecutionAwareRequest = (AbstractExecutionAwareRequest) super.clone();
        abstractExecutionAwareRequest.f44062a = (HeaderGroup) CloneUtils.m1956a(this.f44062a);
        abstractExecutionAwareRequest.f44063b = (HttpParams) CloneUtils.m1956a(this.f44063b);
        return abstractExecutionAwareRequest;
    }

    @Override // org.apache.http.client.methods.HttpExecutionAware
    /* renamed from: g */
    public boolean mo1434g() {
        return this.f42709c.isMarked();
    }

    @Override // org.apache.http.client.methods.AbortableHttpRequest
    @Deprecated
    /* renamed from: a */
    public void mo2006a(final ConnectionReleaseTrigger connectionReleaseTrigger) {
        mo2005a(new Cancellable() { // from class: org.apache.http.client.methods.AbstractExecutionAwareRequest.2
            @Override // org.apache.http.concurrent.Cancellable
            public boolean cancel() {
                try {
                    connectionReleaseTrigger.mo834a();
                    return true;
                } catch (IOException unused) {
                    return false;
                }
            }
        });
    }

    @Override // org.apache.http.client.methods.HttpExecutionAware
    /* renamed from: a */
    public void mo2005a(Cancellable cancellable) {
        if (!this.f42709c.compareAndSet(this.f42709c.getReference(), cancellable, false, false)) {
            cancellable.cancel();
        }
    }
}
