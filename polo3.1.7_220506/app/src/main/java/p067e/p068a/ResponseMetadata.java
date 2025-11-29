package p067e.p068a;

import java.util.Map;

/* renamed from: e.a.h */
/* loaded from: classes.dex */
public class ResponseMetadata {

    /* renamed from: a */
    public final Map<String, String> f11757a;

    public ResponseMetadata(Map<String, String> map) {
        this.f11757a = map;
    }

    /* renamed from: a */
    public String m10965a() {
        return this.f11757a.get("AWS_REQUEST_ID");
    }

    public String toString() {
        Map<String, String> map = this.f11757a;
        return map == null ? "{}" : map.toString();
    }
}
