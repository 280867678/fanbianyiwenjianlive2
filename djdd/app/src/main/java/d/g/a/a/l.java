package d.g.a.a;

import android.util.Log;
import org.apache.http.Header;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* compiled from: JsonHttpResponseHandler.java */
/* loaded from: classes.dex */
public class l extends a0 {
    private static final String p = "JsonHttpResponseHandler";

    /* compiled from: JsonHttpResponseHandler.java */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ byte[] f9451a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f9452b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Header[] f9453c;

        /* compiled from: JsonHttpResponseHandler.java */
        /* renamed from: d.g.a.a.l$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0280a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Object f9455a;

            RunnableC0280a(Object obj) {
                this.f9455a = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                Object obj = this.f9455a;
                if (obj instanceof JSONObject) {
                    a aVar = a.this;
                    l.this.a(aVar.f9452b, aVar.f9453c, (JSONObject) obj);
                } else if (obj instanceof JSONArray) {
                    a aVar2 = a.this;
                    l.this.a(aVar2.f9452b, aVar2.f9453c, (JSONArray) obj);
                } else if (obj instanceof String) {
                    a aVar3 = a.this;
                    l.this.a(aVar3.f9452b, aVar3.f9453c, (String) obj, new JSONException("Response cannot be parsed as JSON data"));
                } else {
                    a aVar4 = a.this;
                    l lVar = l.this;
                    int i2 = aVar4.f9452b;
                    Header[] headerArr = aVar4.f9453c;
                    lVar.a(i2, headerArr, new JSONException("Unexpected response type " + this.f9455a.getClass().getName()), (JSONObject) null);
                }
            }
        }

        /* compiled from: JsonHttpResponseHandler.java */
        /* loaded from: classes.dex */
        class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ JSONException f9457a;

            b(JSONException jSONException) {
                this.f9457a = jSONException;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                l.this.a(aVar.f9452b, aVar.f9453c, this.f9457a, (JSONObject) null);
            }
        }

        a(byte[] bArr, int i2, Header[] headerArr) {
            this.f9451a = bArr;
            this.f9452b = i2;
            this.f9453c = headerArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                l.this.a(new RunnableC0280a(l.this.a(this.f9451a)));
            } catch (JSONException e2) {
                l.this.a(new b(e2));
            }
        }
    }

    /* compiled from: JsonHttpResponseHandler.java */
    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ byte[] f9459a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f9460b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Header[] f9461c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Throwable f9462d;

        /* compiled from: JsonHttpResponseHandler.java */
        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Object f9464a;

            a(Object obj) {
                this.f9464a = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                Object obj = this.f9464a;
                if (obj instanceof JSONObject) {
                    b bVar = b.this;
                    l.this.a(bVar.f9460b, bVar.f9461c, bVar.f9462d, (JSONObject) obj);
                } else if (obj instanceof JSONArray) {
                    b bVar2 = b.this;
                    l.this.a(bVar2.f9460b, bVar2.f9461c, bVar2.f9462d, (JSONArray) obj);
                } else if (obj instanceof String) {
                    b bVar3 = b.this;
                    l.this.a(bVar3.f9460b, bVar3.f9461c, (String) obj, bVar3.f9462d);
                } else {
                    b bVar4 = b.this;
                    l lVar = l.this;
                    int i2 = bVar4.f9460b;
                    Header[] headerArr = bVar4.f9461c;
                    lVar.a(i2, headerArr, new JSONException("Unexpected response type " + this.f9464a.getClass().getName()), (JSONObject) null);
                }
            }
        }

        /* compiled from: JsonHttpResponseHandler.java */
        /* renamed from: d.g.a.a.l$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0281b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ JSONException f9466a;

            RunnableC0281b(JSONException jSONException) {
                this.f9466a = jSONException;
            }

            @Override // java.lang.Runnable
            public void run() {
                b bVar = b.this;
                l.this.a(bVar.f9460b, bVar.f9461c, this.f9466a, (JSONObject) null);
            }
        }

        b(byte[] bArr, int i2, Header[] headerArr, Throwable th) {
            this.f9459a = bArr;
            this.f9460b = i2;
            this.f9461c = headerArr;
            this.f9462d = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                l.this.a(new a(l.this.a(this.f9459a)));
            } catch (JSONException e2) {
                l.this.a(new RunnableC0281b(e2));
            }
        }
    }

    public l() {
        super("UTF-8");
    }

    protected Object a(byte[] bArr) throws JSONException {
        Object obj = null;
        if (bArr == null) {
            return null;
        }
        String a2 = a0.a(bArr, g());
        if (a2 != null) {
            a2 = a2.trim();
            if (a2.startsWith("{") || a2.startsWith("[")) {
                obj = new JSONTokener(a2).nextValue();
            }
        }
        return obj == null ? a2 : obj;
    }

    @Override // d.g.a.a.a0
    public void a(int i2, Header[] headerArr, String str) {
    }

    @Override // d.g.a.a.a0
    public void a(int i2, Header[] headerArr, String str, Throwable th) {
    }

    public void a(int i2, Header[] headerArr, Throwable th, JSONArray jSONArray) {
    }

    public void a(int i2, Header[] headerArr, Throwable th, JSONObject jSONObject) {
    }

    public void a(int i2, Header[] headerArr, JSONArray jSONArray) {
    }

    public void a(int i2, Header[] headerArr, JSONObject jSONObject) {
    }

    @Override // d.g.a.a.a0, d.g.a.a.c
    public final void b(int i2, Header[] headerArr, byte[] bArr) {
        if (i2 != 204) {
            a aVar = new a(bArr, i2, headerArr);
            if (!b()) {
                new Thread(aVar).start();
            } else {
                aVar.run();
            }
        } else {
            a(i2, headerArr, new JSONObject());
        }
    }

    public l(String str) {
        super(str);
    }

    @Override // d.g.a.a.a0, d.g.a.a.c
    public final void b(int i2, Header[] headerArr, byte[] bArr, Throwable th) {
        if (bArr != null) {
            b bVar = new b(bArr, i2, headerArr, th);
            if (!b()) {
                new Thread(bVar).start();
            } else {
                bVar.run();
            }
        } else {
            Log.v(p, "response body is null, calling onFailure(Throwable, JSONObject)");
            a(i2, headerArr, th, (JSONObject) null);
        }
    }
}
