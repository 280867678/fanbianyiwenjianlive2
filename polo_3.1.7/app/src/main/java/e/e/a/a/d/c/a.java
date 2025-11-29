package e.e.a.a.d.c;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.coloros.ocs.base.common.AuthResult;
import e.e.a.a.d.c.a.d;

/* loaded from: classes.dex */
public class a<O extends d> {

    /* renamed from: a  reason: collision with root package name */
    public AbstractC0082a<?, O> f8625a;

    /* renamed from: b  reason: collision with root package name */
    public g<?> f8626b;

    /* renamed from: e.e.a.a.d.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0082a<T extends f, O> extends e<T, O> {
        public abstract T a(Context context, Looper looper, e.e.a.a.e.a aVar, O o);
    }

    /* loaded from: classes.dex */
    public interface b {
    }

    /* loaded from: classes.dex */
    public static class c<C extends b> {
    }

    /* loaded from: classes.dex */
    public interface d {
    }

    /* loaded from: classes.dex */
    public static abstract class e<T extends b, O> {
    }

    /* loaded from: classes.dex */
    public interface f extends b {
        AuthResult a();

        void a(e.e.a.a.d.c.f fVar, Handler handler);

        <T> void a(e.e.a.a.d.c.g<T> gVar);

        void a(l lVar);

        void connect();

        void disconnect();

        boolean isConnected();
    }

    /* loaded from: classes.dex */
    public static class g<C extends f> extends c<C> {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <C extends f> a(String str, AbstractC0082a<C, O> aVar, g<C> gVar) {
        e.e.a.a.c.b.a(aVar, "can not construct whit the null AbstractClientBuilder");
        e.e.a.a.c.b.a(gVar, "can not construct with the null ClientKey");
        this.f8625a = aVar;
        this.f8626b = gVar;
    }

    public AbstractC0082a<?, O> a() {
        e.e.a.a.c.b.a(this.f8625a != null, "The ClientBuilder is null");
        return this.f8625a;
    }

    public g<?> b() {
        g<?> gVar = this.f8626b;
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalStateException("This API was constructed with null clientKey.");
    }
}
