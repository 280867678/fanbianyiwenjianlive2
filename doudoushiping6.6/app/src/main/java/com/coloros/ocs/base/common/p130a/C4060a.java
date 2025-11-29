package com.coloros.ocs.base.common.p130a;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.coloros.ocs.base.common.AuthResult;
import com.coloros.ocs.base.common.p130a.C4060a.AbstractC4064d;
import com.coloros.ocs.base.internal.C4098a;
import com.coloros.ocs.base.p128a.C4015c;

/* renamed from: com.coloros.ocs.base.common.a.a */
/* loaded from: classes2.dex */
public class C4060a<O extends AbstractC4064d> {

    /* renamed from: a */
    private AbstractC4061a<?, O> f11809a;

    /* renamed from: b */
    private C4071g<?> f11810b;

    /* renamed from: c */
    private String f11811c;

    /* renamed from: com.coloros.ocs.base.common.a.a$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC4061a<T extends AbstractC4070f, O> extends AbstractC4069e<T, O> {
        /* renamed from: a */
        public abstract T mo57025a(Context context, Looper looper, C4098a aVar, O o);
    }

    /* renamed from: com.coloros.ocs.base.common.a.a$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4062b {
    }

    /* renamed from: com.coloros.ocs.base.common.a.a$c */
    /* loaded from: classes2.dex */
    public static class C4063c<C extends AbstractC4062b> {
    }

    /* renamed from: com.coloros.ocs.base.common.a.a$e */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC4069e<T extends AbstractC4062b, O> {

        /* renamed from: a */
        public static final int f11812a = 1;

        /* renamed from: b */
        public static final int f11813b = 2;

        /* renamed from: c */
        public static final int f11814c = Integer.MAX_VALUE;

        /* renamed from: a */
        public int m57024a() {
            return Integer.MAX_VALUE;
        }
    }

    /* renamed from: com.coloros.ocs.base.common.a.a$f */
    /* loaded from: classes2.dex */
    public interface AbstractC4070f extends AbstractC4062b {
        /* renamed from: a */
        void mo57017a();

        /* renamed from: a */
        void mo57012a(AbstractC4081f fVar, @Nullable Handler handler);

        /* renamed from: a */
        void mo57011a(AbstractC4082g gVar, @Nullable Handler handler);

        /* renamed from: a */
        <T> void mo57010a(C4083h<T> hVar);

        /* renamed from: a */
        void mo57008a(AbstractC4093m mVar);

        /* renamed from: b */
        void mo57006b();

        /* renamed from: c */
        boolean mo57002c();

        /* renamed from: d */
        Looper mo57000d();

        /* renamed from: e */
        boolean mo56998e();

        /* renamed from: f */
        boolean mo57023f();

        /* renamed from: g */
        String mo56995g();

        /* renamed from: h */
        int mo56993h();

        /* renamed from: i */
        IBinder mo56992i();

        /* renamed from: j */
        AuthResult mo56991j();
    }

    /* renamed from: com.coloros.ocs.base.common.a.a$g */
    /* loaded from: classes2.dex */
    public static class C4071g<C extends AbstractC4070f> extends C4063c<C> {
    }

    /* renamed from: com.coloros.ocs.base.common.a.a$h */
    /* loaded from: classes2.dex */
    public interface AbstractC4072h<T extends IInterface> extends AbstractC4062b {
        /* renamed from: a */
        T m57020a(IBinder iBinder);

        /* renamed from: a */
        String m57022a();

        /* renamed from: a */
        void m57021a(int i, T t);

        /* renamed from: b */
        String m57019b();

        /* renamed from: c */
        Context m57018c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <C extends AbstractC4070f> C4060a(String str, AbstractC4061a<C, O> aVar, C4071g<C> gVar) {
        C4015c.m57128a(aVar, "can not construct whit the null AbstractClientBuilder");
        C4015c.m57128a(gVar, "can not construct with the null ClientKey");
        this.f11811c = str;
        this.f11809a = aVar;
        this.f11810b = gVar;
    }

    /* renamed from: a */
    public AbstractC4069e<?, O> m57029a() {
        return this.f11809a;
    }

    /* renamed from: b */
    public AbstractC4061a<?, O> m57028b() {
        C4015c.m57126a(this.f11809a != null, "The ClientBuilder is null");
        return this.f11809a;
    }

    /* renamed from: c */
    public C4071g<?> m57027c() {
        C4071g<?> gVar = this.f11810b;
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalStateException("This API was constructed with null clientKey.");
    }

    /* renamed from: d */
    public String m57026d() {
        return this.f11811c;
    }

    /* renamed from: com.coloros.ocs.base.common.a.a$d */
    /* loaded from: classes2.dex */
    public interface AbstractC4064d {

        /* renamed from: com.coloros.ocs.base.common.a.a$d$a */
        /* loaded from: classes2.dex */
        public interface AbstractC4065a extends AbstractC4064d {
        }

        /* renamed from: com.coloros.ocs.base.common.a.a$d$c */
        /* loaded from: classes2.dex */
        public interface AbstractC4067c extends AbstractC4064d {
        }

        /* renamed from: com.coloros.ocs.base.common.a.a$d$d */
        /* loaded from: classes2.dex */
        public interface AbstractC4068d extends AbstractC4065a, AbstractC4067c {
        }

        /* renamed from: com.coloros.ocs.base.common.a.a$d$b */
        /* loaded from: classes2.dex */
        public static class C4066b implements AbstractC4067c {
            private C4066b() {
            }
        }
    }
}
