package e.a;

/* compiled from: AmazonWebServiceResponse.java */
/* loaded from: classes.dex */
public class c<T> {

    /* renamed from: a  reason: collision with root package name */
    public T f7522a;

    /* renamed from: b  reason: collision with root package name */
    public h f7523b;

    public void a(T t) {
        this.f7522a = t;
    }

    public T b() {
        return this.f7522a;
    }

    public void a(h hVar) {
        this.f7523b = hVar;
    }

    public String a() {
        h hVar = this.f7523b;
        if (hVar == null) {
            return null;
        }
        return hVar.a();
    }
}
