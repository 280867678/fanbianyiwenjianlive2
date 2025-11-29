package com.android.volley;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.android.volley.AbstractC3098b;
import com.android.volley.C3112j;
import com.android.volley.C3117m;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.Map;
import kotlin.text.C19749ac;

/* loaded from: classes2.dex */
public abstract class Request<T> implements Comparable<Request<T>> {

    /* renamed from: a */
    private static final String f9258a = "UTF-8";

    /* renamed from: m */
    private static final long f9259m = 3000;

    /* renamed from: b */
    private final C3117m.C3118a f9260b;

    /* renamed from: c */
    private final int f9261c;

    /* renamed from: d */
    private final String f9262d;

    /* renamed from: e */
    private final int f9263e;

    /* renamed from: f */
    private final C3112j.AbstractC3113a f9264f;

    /* renamed from: g */
    private Integer f9265g;

    /* renamed from: h */
    private C3109i f9266h;

    /* renamed from: i */
    private boolean f9267i;

    /* renamed from: j */
    private boolean f9268j;

    /* renamed from: k */
    private boolean f9269k;

    /* renamed from: l */
    private long f9270l;

    /* renamed from: n */
    private AbstractC3116l f9271n;

    /* renamed from: o */
    private AbstractC3098b.C3099a f9272o;

    /* renamed from: p */
    private Object f9273p;

    /* loaded from: classes2.dex */
    public enum Priority {
        LOW,
        NORMAL,
        HIGH,
        IMMEDIATE
    }

    /* renamed from: com.android.volley.Request$a */
    /* loaded from: classes2.dex */
    public interface AbstractC3096a {

        /* renamed from: a */
        public static final int f9278a = -1;

        /* renamed from: b */
        public static final int f9279b = 0;

        /* renamed from: c */
        public static final int f9280c = 1;

        /* renamed from: d */
        public static final int f9281d = 2;

        /* renamed from: e */
        public static final int f9282e = 3;

        /* renamed from: f */
        public static final int f9283f = 4;

        /* renamed from: g */
        public static final int f9284g = 5;

        /* renamed from: h */
        public static final int f9285h = 6;

        /* renamed from: i */
        public static final int f9286i = 7;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public VolleyError m61759a(VolleyError volleyError) {
        return volleyError;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract C3112j<T> mo61587a(C3108h hVar);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public abstract void mo61586b(T t);

    /* renamed from: p */
    protected Map<String, String> m61736p() throws AuthFailureError {
        return null;
    }

    /* renamed from: q */
    protected String m61735q() {
        return "UTF-8";
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object obj) {
        return m61760a((Request) ((Request) obj));
    }

    @Deprecated
    public Request(String str, C3112j.AbstractC3113a aVar) {
        this(-1, str, aVar);
    }

    public Request(int i, String str, C3112j.AbstractC3113a aVar) {
        this.f9260b = C3117m.C3118a.f9345a ? new C3117m.C3118a() : null;
        this.f9267i = true;
        this.f9268j = false;
        this.f9269k = false;
        this.f9270l = 0L;
        this.f9272o = null;
        this.f9261c = i;
        this.f9262d = str;
        this.f9264f = aVar;
        m61756a((AbstractC3116l) new C3102d());
        this.f9263e = m61746c(str);
    }

    /* renamed from: a */
    public int m61762a() {
        return this.f9261c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public Request<?> m61755a(Object obj) {
        this.f9273p = obj;
        return this;
    }

    /* renamed from: b */
    public Object m61751b() {
        return this.f9273p;
    }

    /* renamed from: c */
    public C3112j.AbstractC3113a m61747c() {
        return this.f9264f;
    }

    /* renamed from: d */
    public int m61745d() {
        return this.f9263e;
    }

    /* renamed from: c */
    private static int m61746c(String str) {
        Uri parse;
        String host;
        if (TextUtils.isEmpty(str) || (parse = Uri.parse(str)) == null || (host = parse.getHost()) == null) {
            return 0;
        }
        return host.hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public Request<?> m61756a(AbstractC3116l lVar) {
        this.f9271n = lVar;
        return this;
    }

    /* renamed from: a */
    public void m61754a(String str) {
        if (C3117m.C3118a.f9345a) {
            this.f9260b.m61692a(str, Thread.currentThread().getId());
        } else if (this.f9270l == 0) {
            this.f9270l = SystemClock.elapsedRealtime();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m61748b(final String str) {
        C3109i iVar = this.f9266h;
        if (iVar != null) {
            iVar.m61715b(this);
        }
        if (C3117m.C3118a.f9345a) {
            final long id = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.android.volley.Request.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Request.this.f9260b.m61692a(str, id);
                        Request.this.f9260b.m61693a(toString());
                    }
                });
                return;
            }
            this.f9260b.m61692a(str, id);
            this.f9260b.m61693a(toString());
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f9270l;
        if (elapsedRealtime >= f9259m) {
            C3117m.m61699b("%d ms: %s", Long.valueOf(elapsedRealtime), toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public Request<?> m61757a(C3109i iVar) {
        this.f9266h = iVar;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final Request<?> m61761a(int i) {
        this.f9265g = Integer.valueOf(i);
        return this;
    }

    /* renamed from: e */
    public final int m61744e() {
        Integer num = this.f9265g;
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("getSequence called before setSequence");
    }

    /* renamed from: f */
    public String m61743f() {
        return this.f9262d;
    }

    /* renamed from: g */
    public String m61742g() {
        return m61743f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public Request<?> m61758a(AbstractC3098b.C3099a aVar) {
        this.f9272o = aVar;
        return this;
    }

    /* renamed from: h */
    public AbstractC3098b.C3099a m61741h() {
        return this.f9272o;
    }

    /* renamed from: i */
    public void m61740i() {
        this.f9268j = true;
    }

    /* renamed from: j */
    public boolean mo61673j() {
        return this.f9268j;
    }

    /* renamed from: k */
    public Map<String, String> m61739k() throws AuthFailureError {
        return Collections.emptyMap();
    }

    @Deprecated
    /* renamed from: l */
    protected Map<String, String> m61738l() throws AuthFailureError {
        return m61736p();
    }

    @Deprecated
    /* renamed from: m */
    protected String m61737m() {
        return m61735q();
    }

    @Deprecated
    /* renamed from: n */
    public String mo61603n() {
        return mo61601r();
    }

    @Deprecated
    /* renamed from: o */
    public byte[] mo61602o() throws AuthFailureError {
        Map<String, String> l = m61738l();
        if (l == null || l.size() <= 0) {
            return null;
        }
        return m61753a(l, m61737m());
    }

    /* renamed from: r */
    public String mo61601r() {
        return "application/x-www-form-urlencoded; charset=" + m61735q();
    }

    /* renamed from: s */
    public byte[] mo61600s() throws AuthFailureError {
        Map<String, String> p = m61736p();
        if (p == null || p.size() <= 0) {
            return null;
        }
        return m61753a(p, m61735q());
    }

    /* renamed from: a */
    private byte[] m61753a(Map<String, String> map, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append(URLEncoder.encode(entry.getKey(), str));
                sb.append('=');
                sb.append(URLEncoder.encode(entry.getValue(), str));
                sb.append(C19749ac.f60353c);
            }
            return sb.toString().getBytes(str);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Encoding not supported: " + str, e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final Request<?> m61752a(boolean z) {
        this.f9267i = z;
        return this;
    }

    /* renamed from: t */
    public final boolean m61734t() {
        return this.f9267i;
    }

    /* renamed from: u */
    public Priority mo61604u() {
        return Priority.NORMAL;
    }

    /* renamed from: v */
    public final int m61733v() {
        return this.f9271n.mo61705a();
    }

    /* renamed from: w */
    public AbstractC3116l m61732w() {
        return this.f9271n;
    }

    /* renamed from: x */
    public void m61731x() {
        this.f9269k = true;
    }

    /* renamed from: y */
    public boolean m61730y() {
        return this.f9269k;
    }

    /* renamed from: b */
    public void m61749b(VolleyError volleyError) {
        C3112j.AbstractC3113a aVar = this.f9264f;
        if (aVar != null) {
            aVar.mo61590a(volleyError);
        }
    }

    /* renamed from: a */
    public int m61760a(Request<T> request) {
        Priority u = mo61604u();
        Priority u2 = request.mo61604u();
        return u == u2 ? this.f9265g.intValue() - request.f9265g.intValue() : u2.ordinal() - u.ordinal();
    }

    public String toString() {
        String str = "0x" + Integer.toHexString(m61745d());
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9268j ? "[X] " : "[ ] ");
        sb.append(m61743f());
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(str);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(mo61604u());
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(this.f9265g);
        return sb.toString();
    }
}
