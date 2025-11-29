package javax.servlet;

/* loaded from: classes.dex */
public class HttpMethodConstraintElement extends HttpConstraintElement {

    /* renamed from: a */
    private String f59321a;

    public HttpMethodConstraintElement(String str) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("invalid HTTP method name");
        }
        this.f59321a = str;
    }

    public HttpMethodConstraintElement(String str, HttpConstraintElement httpConstraintElement) {
        super(httpConstraintElement.m14986a(), httpConstraintElement.m14985b(), httpConstraintElement.m14984c());
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("invalid HTTP method name");
        }
        this.f59321a = str;
    }

    /* renamed from: d */
    public String m14983d() {
        return this.f59321a;
    }
}
