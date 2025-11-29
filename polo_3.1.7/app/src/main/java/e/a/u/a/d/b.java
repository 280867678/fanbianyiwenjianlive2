package e.a.u.a.d;

import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.lzy.okgo.model.HttpHeaders;
import com.tencent.cos.xml.BeaconService;
import e.a.c;
import e.a.h;
import e.a.m.f;
import e.a.m.g;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: AbstractS3ResponseHandler.java */
/* loaded from: classes.dex */
public abstract class b<T> implements g<c<T>> {

    /* renamed from: a  reason: collision with root package name */
    public static final e.a.o.c f7766a = LogFactory.a(s.class);

    /* renamed from: b  reason: collision with root package name */
    public static final Set<String> f7767b = new HashSet();

    static {
        f7767b.add("Date");
        f7767b.add(BeaconService.EVENT_PARAMS_SERVER);
        f7767b.add("x-amz-request-id");
        f7767b.add("x-amz-id-2");
        f7767b.add("X-Amz-Cf-Id");
        f7767b.add("Connection");
    }

    public void a(f fVar, ObjectMetadata objectMetadata) {
        for (Map.Entry<String, String> entry : fVar.b().entrySet()) {
            String key = entry.getKey();
            if (key.startsWith("x-amz-meta-")) {
                objectMetadata.addUserMetadata(key.substring(11), entry.getValue());
            } else if (f7767b.contains(key)) {
                f7766a.a(String.format("%s is ignored.", key));
            } else if (key.equalsIgnoreCase(HttpHeaders.HEAD_KEY_LAST_MODIFIED)) {
                try {
                    objectMetadata.setHeader(key, d0.b(entry.getValue()));
                } catch (Exception e2) {
                    e.a.o.c cVar = f7766a;
                    cVar.b("Unable to parse last modified date: " + entry.getValue(), e2);
                }
            } else if (key.equalsIgnoreCase("Content-Length")) {
                try {
                    objectMetadata.setHeader(key, Long.valueOf(Long.parseLong(entry.getValue())));
                } catch (NumberFormatException e3) {
                    e.a.o.c cVar2 = f7766a;
                    cVar2.b("Unable to parse content length: " + entry.getValue(), e3);
                }
            } else if (key.equalsIgnoreCase(HttpHeaders.HEAD_KEY_E_TAG)) {
                objectMetadata.setHeader(key, d0.c(entry.getValue()));
            } else if (key.equalsIgnoreCase("Expires")) {
                try {
                    objectMetadata.setHttpExpiresDate(e.a.w.f.c(entry.getValue()));
                } catch (Exception e4) {
                    e.a.o.c cVar3 = f7766a;
                    cVar3.b("Unable to parse http expiration date: " + entry.getValue(), e4);
                }
            } else if (key.equalsIgnoreCase("x-amz-expiration")) {
                new h().a((h) objectMetadata, fVar);
            } else if (key.equalsIgnoreCase("x-amz-restore")) {
                new j().a((j) objectMetadata, fVar);
            } else if (key.equalsIgnoreCase("x-amz-request-charged")) {
                new u().a((u) objectMetadata, fVar);
            } else if (key.equalsIgnoreCase("x-amz-mp-parts-count")) {
                try {
                    objectMetadata.setHeader(key, Integer.valueOf(Integer.parseInt(entry.getValue())));
                } catch (NumberFormatException e5) {
                    throw new AmazonClientException("Unable to parse part count. Header x-amz-mp-parts-count has corrupted data" + e5.getMessage(), e5);
                }
            } else {
                objectMetadata.setHeader(key, entry.getValue());
            }
        }
    }

    @Override // e.a.m.g
    public boolean a() {
        return false;
    }

    public c<T> b(f fVar) {
        c<T> cVar = new c<>();
        HashMap hashMap = new HashMap();
        hashMap.put("AWS_REQUEST_ID", fVar.b().get("x-amz-request-id"));
        hashMap.put("HOST_ID", fVar.b().get("x-amz-id-2"));
        hashMap.put("CLOUD_FRONT_ID", fVar.b().get("X-Amz-Cf-Id"));
        cVar.a((h) new e.a.u.a.c(hashMap));
        return cVar;
    }
}
