package org.jdeferred.android;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import org.jdeferred.AlwaysCallback;
import org.jdeferred.Deferred;
import org.jdeferred.DoneCallback;
import org.jdeferred.FailCallback;
import org.jdeferred.ProgressCallback;
import org.jdeferred.Promise;
import org.jdeferred.impl.DeferredObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: classes3.dex */
public class AndroidDeferredObject<D, F, P> extends DeferredObject<D, F, P> {

    /* renamed from: i */
    public static final InternalHandler f44351i = new InternalHandler();

    /* renamed from: j */
    public final Logger f44352j;

    /* renamed from: k */
    public final AndroidExecutionScope f44353k;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class CallbackMessage<Callback, D, F, P> {

        /* renamed from: a */
        public final Deferred f44354a;

        /* renamed from: b */
        public final Callback f44355b;

        /* renamed from: c */
        public final D f44356c;

        /* renamed from: d */
        public final F f44357d;

        /* renamed from: e */
        public final P f44358e;

        /* renamed from: f */
        public final Promise.State f44359f;

        public CallbackMessage(Deferred deferred, Callback callback, Promise.State state, D d, F f, P p) {
            this.f44354a = deferred;
            this.f44355b = callback;
            this.f44359f = state;
            this.f44356c = d;
            this.f44357d = f;
            this.f44358e = p;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class InternalHandler extends Handler {
        public InternalHandler() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            CallbackMessage callbackMessage = (CallbackMessage) message.obj;
            int i = message.what;
            if (i == 1) {
                ((DoneCallback) callbackMessage.f44355b).mo314a(callbackMessage.f44356c);
            } else if (i == 2) {
                ((ProgressCallback) callbackMessage.f44355b).mo313a(callbackMessage.f44358e);
            } else if (i == 3) {
                ((FailCallback) callbackMessage.f44355b).mo312a(callbackMessage.f44357d);
            } else if (i == 4) {
                ((AlwaysCallback) callbackMessage.f44355b).m358a(callbackMessage.f44359f, callbackMessage.f44356c, callbackMessage.f44357d);
            }
        }
    }

    public AndroidDeferredObject(Promise<D, F, P> promise) {
        this(promise, AndroidExecutionScope.UI);
    }

    @Override // org.jdeferred.impl.AbstractPromise
    /* renamed from: a */
    public void mo345a(DoneCallback<D> doneCallback, D d) {
        if (m351g(doneCallback) == AndroidExecutionScope.UI) {
            m352a(1, doneCallback, Promise.State.RESOLVED, d, null, null);
        } else {
            super.mo345a((DoneCallback<DoneCallback<D>>) doneCallback, (DoneCallback<D>) d);
        }
    }

    /* renamed from: g */
    public AndroidExecutionScope m351g(Object obj) {
        AndroidExecutionScope a = obj instanceof AndroidExecutionScopeable ? ((AndroidExecutionScopeable) obj).m350a() : null;
        return a == null ? this.f44353k : a;
    }

    public AndroidDeferredObject(Promise<D, F, P> promise, AndroidExecutionScope androidExecutionScope) {
        this.f44352j = LoggerFactory.m285a(AndroidDeferredObject.class);
        this.f44353k = androidExecutionScope;
        promise.mo326b(new DoneCallback<D>() { // from class: org.jdeferred.android.AndroidDeferredObject.3
            @Override // org.jdeferred.DoneCallback
            /* renamed from: a */
            public void mo314a(D d) {
                AndroidDeferredObject.this.mo332a((AndroidDeferredObject) d);
            }
        }).mo327a(new ProgressCallback<P>() { // from class: org.jdeferred.android.AndroidDeferredObject.2
            @Override // org.jdeferred.ProgressCallback
            /* renamed from: a */
            public void mo313a(P p) {
                AndroidDeferredObject.this.m330f(p);
            }
        }).mo328a(new FailCallback<F>() { // from class: org.jdeferred.android.AndroidDeferredObject.1
            @Override // org.jdeferred.FailCallback
            /* renamed from: a */
            public void mo312a(F f) {
                AndroidDeferredObject.this.mo331b((AndroidDeferredObject) f);
            }
        });
    }

    @Override // org.jdeferred.impl.AbstractPromise
    /* renamed from: a */
    public void mo344a(FailCallback<F> failCallback, F f) {
        if (m351g(failCallback) == AndroidExecutionScope.UI) {
            m352a(3, failCallback, Promise.State.REJECTED, null, f, null);
        } else {
            super.mo344a((FailCallback<FailCallback<F>>) failCallback, (FailCallback<F>) f);
        }
    }

    @Override // org.jdeferred.impl.AbstractPromise
    /* renamed from: a */
    public void mo343a(ProgressCallback<P> progressCallback, P p) {
        if (m351g(progressCallback) == AndroidExecutionScope.UI) {
            m352a(2, progressCallback, Promise.State.PENDING, null, null, p);
        } else {
            super.mo343a((ProgressCallback<ProgressCallback<P>>) progressCallback, (ProgressCallback<P>) p);
        }
    }

    @Override // org.jdeferred.impl.AbstractPromise
    /* renamed from: a */
    public void mo346a(AlwaysCallback<D, F> alwaysCallback, Promise.State state, D d, F f) {
        if (m351g(alwaysCallback) == AndroidExecutionScope.UI) {
            m352a(4, alwaysCallback, state, d, f, null);
        } else {
            super.mo346a(alwaysCallback, state, d, f);
        }
    }

    /* renamed from: a */
    public <Callback> void m352a(int i, Callback callback, Promise.State state, D d, F f, P p) {
        f44351i.obtainMessage(i, new CallbackMessage(this, callback, state, d, f, p)).sendToTarget();
    }
}
