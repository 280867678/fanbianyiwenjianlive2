package io.reactivex.p464a.p466b;

import android.os.Handler;
import android.os.Looper;
import io.reactivex.AbstractC17743ah;
import io.reactivex.p464a.p465a.C17728a;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.a.b.a */
/* loaded from: classes3.dex */
public final class C17730a {

    /* renamed from: a */
    private static final AbstractC17743ah f56369a = C17728a.m17315a(new Callable<AbstractC17743ah>() { // from class: io.reactivex.a.b.a.1
        /* renamed from: a */
        public AbstractC17743ah call() throws Exception {
            return C17732a.f56370a;
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: io.reactivex.a.b.a$a */
    /* loaded from: classes.dex */
    public static final class C17732a {

        /* renamed from: a */
        static final AbstractC17743ah f56370a = new C17733b(new Handler(Looper.getMainLooper()));

        private C17732a() {
        }
    }

    /* renamed from: a */
    public static AbstractC17743ah m17310a() {
        return C17728a.m17319a(f56369a);
    }

    /* renamed from: a */
    public static AbstractC17743ah m17309a(Looper looper) {
        if (looper != null) {
            return new C17733b(new Handler(looper));
        }
        throw new NullPointerException("looper == null");
    }

    private C17730a() {
        throw new AssertionError("No instances.");
    }
}
