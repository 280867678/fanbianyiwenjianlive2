package com.coloros.ocs.base.common.p130a;

import android.os.Looper;
import android.os.Message;
import com.coloros.ocs.base.common.HandlerC4094b;
import com.coloros.ocs.base.common.p131b.C4096b;
import com.coloros.ocs.base.p128a.C4014b;
import com.coloros.ocs.base.p129b.C4036j;

/* renamed from: com.coloros.ocs.base.common.a.h */
/* loaded from: classes2.dex */
public class C4083h<T> {

    /* renamed from: a */
    private final String f11846a = C4083h.class.getSimpleName();

    /* renamed from: b */
    private Looper f11847b;

    /* renamed from: c */
    private C4036j<T> f11848c;

    /* renamed from: d */
    private int f11849d;

    /* renamed from: e */
    private AbstractC4085b<T> f11850e;

    /* renamed from: f */
    private AbstractC4084a<T> f11851f;

    /* renamed from: g */
    private C4083h<T>.HandlerC4086c f11852g;

    /* renamed from: com.coloros.ocs.base.common.a.h$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4084a<T> {
        /* renamed from: a */
        void mo56949a(C4036j<T> jVar, int i, String str);
    }

    /* renamed from: com.coloros.ocs.base.common.a.h$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4085b<T> {
        /* renamed from: a */
        void mo56948a(C4036j<T> jVar);
    }

    public C4083h(Looper looper, C4036j<T> jVar, AbstractC4085b<T> bVar, AbstractC4084a<T> aVar) {
        this.f11847b = looper;
        this.f11848c = jVar;
        this.f11850e = bVar;
        this.f11851f = aVar;
        this.f11852g = new HandlerC4086c(this.f11847b);
    }

    /* renamed from: a */
    public C4036j<T> m56955a() {
        return this.f11848c;
    }

    /* renamed from: b */
    public AbstractC4085b m56952b() {
        return this.f11850e;
    }

    /* renamed from: c */
    public AbstractC4084a<T> m56951c() {
        return this.f11851f;
    }

    /* renamed from: d */
    public Looper m56950d() {
        return this.f11847b;
    }

    /* renamed from: a */
    public void m56954a(int i) {
        this.f11849d = i;
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.arg1 = this.f11849d;
        this.f11852g.sendMessage(obtain);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.coloros.ocs.base.common.a.h$c */
    /* loaded from: classes2.dex */
    public class HandlerC4086c extends HandlerC4094b {
        public HandlerC4086c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            boolean z = true;
            if (message.what != 1) {
                z = false;
            }
            if (z) {
                C4083h.m56953a(C4083h.this, message.arg1);
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m56953a(C4083h hVar, int i) {
        C4014b.m57131c(hVar.f11846a, "errorCode ".concat(String.valueOf(i)));
        if (i != 0) {
            AbstractC4084a<T> aVar = hVar.f11851f;
            if (aVar != null) {
                aVar.mo56949a(hVar.f11848c, i, C4096b.m56919a(i));
            }
        } else if (hVar.f11850e != null) {
            C4014b.m57132b(hVar.f11846a, "notifier is not null ");
            hVar.f11850e.mo56948a(hVar.f11848c);
        }
    }
}
