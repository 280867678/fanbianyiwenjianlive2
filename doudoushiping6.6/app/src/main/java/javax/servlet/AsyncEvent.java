package javax.servlet;

/* loaded from: classes.dex */
public class AsyncEvent {

    /* renamed from: a */
    private AsyncContext f59313a;

    /* renamed from: b */
    private ServletRequest f59314b;

    /* renamed from: c */
    private ServletResponse f59315c;

    /* renamed from: d */
    private Throwable f59316d;

    public AsyncEvent(AsyncContext asyncContext) {
        this(asyncContext, null, null, null);
    }

    public AsyncEvent(AsyncContext asyncContext, ServletRequest servletRequest, ServletResponse servletResponse) {
        this(asyncContext, servletRequest, servletResponse, null);
    }

    public AsyncEvent(AsyncContext asyncContext, Throwable th) {
        this(asyncContext, null, null, th);
    }

    public AsyncEvent(AsyncContext asyncContext, ServletRequest servletRequest, ServletResponse servletResponse, Throwable th) {
        this.f59313a = asyncContext;
        this.f59314b = servletRequest;
        this.f59315c = servletResponse;
        this.f59316d = th;
    }

    /* renamed from: a */
    public AsyncContext m14990a() {
        return this.f59313a;
    }

    /* renamed from: b */
    public ServletRequest m14989b() {
        return this.f59314b;
    }

    /* renamed from: c */
    public ServletResponse m14988c() {
        return this.f59315c;
    }

    /* renamed from: d */
    public Throwable m14987d() {
        return this.f59316d;
    }
}
