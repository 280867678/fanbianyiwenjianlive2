package p067e.p119e.p120a.p121a.p123d.p124c;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.coloros.ocs.base.common.AuthResult;
import p067e.p119e.p120a.p121a.p122c.C4264b;
import p067e.p119e.p120a.p121a.p123d.p124c.C4269a.AbstractC4273d;
import p067e.p119e.p120a.p121a.p126e.C4298a;

/* renamed from: e.e.a.a.d.c.a */
/* loaded from: classes.dex */
public class C4269a<O extends AbstractC4273d> {

    /* renamed from: a */
    public AbstractC4270a<?, O> f13089a;

    /* renamed from: b */
    public C4276g<?> f13090b;

    /* renamed from: e.e.a.a.d.c.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4270a<T extends AbstractC4275f, O> extends AbstractC4274e<T, O> {
        /* renamed from: a */
        public abstract T mo9263a(Context context, Looper looper, C4298a aVar, O o);
    }

    /* renamed from: e.e.a.a.d.c.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC4271b {
    }

    /* renamed from: e.e.a.a.d.c.a$c */
    /* loaded from: classes.dex */
    public static class C4272c<C extends AbstractC4271b> {
    }

    /* renamed from: e.e.a.a.d.c.a$d */
    /* loaded from: classes.dex */
    public interface AbstractC4273d {
    }

    /* renamed from: e.e.a.a.d.c.a$e */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4274e<T extends AbstractC4271b, O> {
    }

    /* renamed from: e.e.a.a.d.c.a$f */
    /* loaded from: classes.dex */
    public interface AbstractC4275f extends AbstractC4271b {
        /* renamed from: a */
        AuthResult mo9324a();

        /* renamed from: a */
        void mo9319a(AbstractC4284f fVar, Handler handler);

        /* renamed from: a */
        <T> void mo9318a(C4285g<T> gVar);

        /* renamed from: a */
        void mo9316a(AbstractC4295l lVar);

        void connect();

        void disconnect();

        boolean isConnected();
    }

    /* renamed from: e.e.a.a.d.c.a$g */
    /* loaded from: classes.dex */
    public static class C4276g<C extends AbstractC4275f> extends C4272c<C> {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <C extends AbstractC4275f> C4269a(String str, AbstractC4270a<C, O> aVar, C4276g<C> gVar) {
        C4264b.m9332a(aVar, "can not construct whit the null AbstractClientBuilder");
        C4264b.m9332a(gVar, "can not construct with the null ClientKey");
        this.f13089a = aVar;
        this.f13090b = gVar;
    }

    /* renamed from: a */
    public AbstractC4270a<?, O> m9326a() {
        C4264b.m9330a(this.f13089a != null, "The ClientBuilder is null");
        return this.f13089a;
    }

    /* renamed from: b */
    public C4276g<?> m9325b() {
        C4276g<?> gVar = this.f13090b;
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalStateException("This API was constructed with null clientKey.");
    }
}
