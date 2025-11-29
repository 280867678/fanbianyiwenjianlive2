package p067e.p068a;

/* renamed from: e.a.c */
/* loaded from: classes.dex */
public class AmazonWebServiceResponse<T> {

    /* renamed from: a */
    public T f11731a;

    /* renamed from: b */
    public ResponseMetadata f11732b;

    /* renamed from: a */
    public void m11004a(T t) {
        this.f11731a = t;
    }

    /* renamed from: b */
    public T m11003b() {
        return this.f11731a;
    }

    /* renamed from: a */
    public void m11005a(ResponseMetadata hVar) {
        this.f11732b = hVar;
    }

    /* renamed from: a */
    public String m11006a() {
        ResponseMetadata hVar = this.f11732b;
        if (hVar == null) {
            return null;
        }
        return hVar.m10965a();
    }
}
