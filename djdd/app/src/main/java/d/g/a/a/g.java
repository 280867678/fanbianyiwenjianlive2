package d.g.a.a;

import android.util.Log;
import org.apache.http.Header;

/* compiled from: BaseJsonHttpResponseHandler.java */
/* loaded from: classes.dex */
public abstract class g<JSON_TYPE> extends a0 {
    private static final String p = "BaseJsonHttpResponseHandler";

    /* compiled from: BaseJsonHttpResponseHandler.java */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f9435a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f9436b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Header[] f9437c;

        /* compiled from: BaseJsonHttpResponseHandler.java */
        /* renamed from: d.g.a.a.g$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0278a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Object f9439a;

            RunnableC0278a(Object obj) {
                this.f9439a = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                g.this.a(aVar.f9436b, aVar.f9437c, aVar.f9435a, (String) this.f9439a);
            }
        }

        /* compiled from: BaseJsonHttpResponseHandler.java */
        /* loaded from: classes.dex */
        class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Throwable f9441a;

            b(Throwable th) {
                this.f9441a = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                g.this.a(aVar.f9436b, aVar.f9437c, this.f9441a, aVar.f9435a, null);
            }
        }

        a(String str, int i2, Header[] headerArr) {
            this.f9435a = str;
            this.f9436b = i2;
            this.f9437c = headerArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                g.this.a(new RunnableC0278a(g.this.a(this.f9435a, false)));
            } catch (Throwable th) {
                Log.d(g.p, "parseResponse thrown an problem", th);
                g.this.a(new b(th));
            }
        }
    }

    /* compiled from: BaseJsonHttpResponseHandler.java */
    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f9443a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f9444b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Header[] f9445c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Throwable f9446d;

        /* compiled from: BaseJsonHttpResponseHandler.java */
        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Object f9448a;

            a(Object obj) {
                this.f9448a = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                b bVar = b.this;
                g.this.a(bVar.f9444b, bVar.f9445c, bVar.f9446d, bVar.f9443a, this.f9448a);
            }
        }

        /* compiled from: BaseJsonHttpResponseHandler.java */
        /* renamed from: d.g.a.a.g$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0279b implements Runnable {
            RunnableC0279b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b bVar = b.this;
                g.this.a(bVar.f9444b, bVar.f9445c, bVar.f9446d, bVar.f9443a, null);
            }
        }

        b(String str, int i2, Header[] headerArr, Throwable th) {
            this.f9443a = str;
            this.f9444b = i2;
            this.f9445c = headerArr;
            this.f9446d = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                g.this.a(new a(g.this.a(this.f9443a, true)));
            } catch (Throwable th) {
                Log.d(g.p, "parseResponse thrown an problem", th);
                g.this.a(new RunnableC0279b());
            }
        }
    }

    public g() {
        this("UTF-8");
    }

    protected abstract JSON_TYPE a(String str, boolean z) throws Throwable;

    @Override // d.g.a.a.a0
    public final void a(int i2, Header[] headerArr, String str) {
        if (i2 != 204) {
            a aVar = new a(str, i2, headerArr);
            if (!b()) {
                new Thread(aVar).start();
            } else {
                aVar.run();
            }
        } else {
            a(i2, headerArr, (String) null, (String) null);
        }
    }

    public abstract void a(int i2, Header[] headerArr, String str, JSON_TYPE json_type);

    public abstract void a(int i2, Header[] headerArr, Throwable th, String str, JSON_TYPE json_type);

    public g(String str) {
        super(str);
    }

    @Override // d.g.a.a.a0
    public final void a(int i2, Header[] headerArr, String str, Throwable th) {
        if (str != null) {
            b bVar = new b(str, i2, headerArr, th);
            if (!b()) {
                new Thread(bVar).start();
            } else {
                bVar.run();
            }
        } else {
            a(i2, headerArr, th, null, null);
        }
    }
}
