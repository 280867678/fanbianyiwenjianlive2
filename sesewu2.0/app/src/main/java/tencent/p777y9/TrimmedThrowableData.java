package tencent.p777y9;

/* renamed from: tencent.y9.e */
/* loaded from: classes.dex */
public class TrimmedThrowableData {

    /* renamed from: a */
    public final String f26429a;

    /* renamed from: b */
    public final String f26430b;

    /* renamed from: c */
    public final StackTraceElement[] f26431c;

    /* renamed from: d */
    public final TrimmedThrowableData f26432d;

    public TrimmedThrowableData(Throwable th, StackTraceTrimmingStrategy dVar) {
        this.f26429a = th.getLocalizedMessage();
        this.f26430b = th.getClass().getName();
        this.f26431c = dVar.mo554a(th.getStackTrace());
        Throwable cause = th.getCause();
        this.f26432d = cause != null ? new TrimmedThrowableData(cause, dVar) : null;
    }
}
