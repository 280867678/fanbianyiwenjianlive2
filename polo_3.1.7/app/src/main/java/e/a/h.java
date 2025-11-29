package e.a;

import java.util.Map;

/* compiled from: ResponseMetadata.java */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, String> f7543a;

    public h(Map<String, String> map) {
        this.f7543a = map;
    }

    public String a() {
        return this.f7543a.get("AWS_REQUEST_ID");
    }

    public String toString() {
        Map<String, String> map = this.f7543a;
        return map == null ? "{}" : map.toString();
    }
}
