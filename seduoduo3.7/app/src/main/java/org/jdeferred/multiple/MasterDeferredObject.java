package org.jdeferred.multiple;

import java.util.concurrent.atomic.AtomicInteger;
import org.jdeferred.DoneCallback;
import org.jdeferred.FailCallback;
import org.jdeferred.ProgressCallback;
import org.jdeferred.Promise;
import org.jdeferred.impl.DeferredObject;

/* loaded from: classes3.dex */
public class MasterDeferredObject extends DeferredObject<MultipleResults, OneReject, MasterProgress> implements Promise<MultipleResults, OneReject, MasterProgress> {

    /* renamed from: i */
    public final int f44390i;

    /* renamed from: j */
    public final AtomicInteger f44391j;

    /* renamed from: k */
    public final AtomicInteger f44392k;

    /* renamed from: l */
    public final MultipleResults f44393l;

    /* renamed from: org.jdeferred.multiple.MasterDeferredObject$1 */
    /* loaded from: classes3.dex */
    public class C53661 implements DoneCallback {

        /* renamed from: a */
        public final /* synthetic */ int f44394a;

        /* renamed from: b */
        public final /* synthetic */ Promise f44395b;
        public final /* synthetic */ MasterDeferredObject this$0;

        @Override // org.jdeferred.DoneCallback
        /* renamed from: a */
        public void mo314a(Object obj) {
            synchronized (this.this$0) {
                if (this.this$0.m341b()) {
                    this.this$0.f44393l.m308a(this.f44394a, new OneResult(this.f44394a, this.f44395b, obj));
                    int incrementAndGet = this.this$0.f44391j.incrementAndGet();
                    this.this$0.m330f(new MasterProgress(incrementAndGet, this.this$0.f44392k.get(), this.this$0.f44390i));
                    if (incrementAndGet == this.this$0.f44390i) {
                        this.this$0.mo332a((MasterDeferredObject) this.this$0.f44393l);
                    }
                }
            }
        }
    }

    /* renamed from: org.jdeferred.multiple.MasterDeferredObject$2 */
    /* loaded from: classes3.dex */
    public class C53672 implements ProgressCallback {

        /* renamed from: a */
        public final /* synthetic */ int f44396a;

        /* renamed from: b */
        public final /* synthetic */ Promise f44397b;
        public final /* synthetic */ MasterDeferredObject this$0;

        @Override // org.jdeferred.ProgressCallback
        /* renamed from: a */
        public void mo313a(Object obj) {
            synchronized (this.this$0) {
                if (this.this$0.m341b()) {
                    this.this$0.m330f(new OneProgress(this.this$0.f44391j.get(), this.this$0.f44392k.get(), this.this$0.f44390i, this.f44396a, this.f44397b, obj));
                }
            }
        }
    }

    /* renamed from: org.jdeferred.multiple.MasterDeferredObject$3 */
    /* loaded from: classes3.dex */
    public class C53683 implements FailCallback<Object> {

        /* renamed from: a */
        public final /* synthetic */ int f44398a;

        /* renamed from: b */
        public final /* synthetic */ Promise f44399b;
        public final /* synthetic */ MasterDeferredObject this$0;

        @Override // org.jdeferred.FailCallback
        /* renamed from: a */
        public void mo312a(Object obj) {
            synchronized (this.this$0) {
                if (this.this$0.m341b()) {
                    this.this$0.m330f(new MasterProgress(this.this$0.f44391j.get(), this.this$0.f44392k.incrementAndGet(), this.this$0.f44390i));
                    this.this$0.mo331b((MasterDeferredObject) new OneReject(this.f44398a, this.f44399b, obj));
                }
            }
        }
    }
}
