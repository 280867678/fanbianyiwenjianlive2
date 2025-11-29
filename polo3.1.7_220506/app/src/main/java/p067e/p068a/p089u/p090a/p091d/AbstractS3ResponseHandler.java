package p067e.p068a.p089u.p090a.p091d;

import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p010s3.model.ObjectMetadata;
import com.lzy.okgo.model.HttpHeaders;
import com.tencent.cos.xml.BeaconService;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p067e.p068a.AmazonWebServiceResponse;
import p067e.p068a.ResponseMetadata;
import p067e.p068a.p072m.HttpResponse;
import p067e.p068a.p072m.HttpResponseHandler;
import p067e.p068a.p075o.Log;
import p067e.p068a.p089u.p090a.S3ResponseMetadata;
import p067e.p068a.p097w.DateUtils;

/* renamed from: e.a.u.a.d.b */
/* loaded from: classes.dex */
public abstract class AbstractS3ResponseHandler<T> implements HttpResponseHandler<AmazonWebServiceResponse<T>> {

    /* renamed from: a */
    public static final Log f12008a = LogFactory.m21444a(S3MetadataResponseHandler.class);

    /* renamed from: b */
    public static final Set<String> f12009b = new HashSet();

    static {
        f12009b.add("Date");
        f12009b.add(BeaconService.EVENT_PARAMS_SERVER);
        f12009b.add("x-amz-request-id");
        f12009b.add("x-amz-id-2");
        f12009b.add("X-Amz-Cf-Id");
        f12009b.add("Connection");
    }

    /* renamed from: a */
    public void m10616a(HttpResponse fVar, ObjectMetadata objectMetadata) {
        for (Map.Entry<String, String> entry : fVar.m10836b().entrySet()) {
            String key = entry.getKey();
            if (key.startsWith("x-amz-meta-")) {
                objectMetadata.addUserMetadata(key.substring(11), entry.getValue());
            } else if (f12009b.contains(key)) {
                f12008a.mo10792a(String.format("%s is ignored.", key));
            } else if (key.equalsIgnoreCase(HttpHeaders.HEAD_KEY_LAST_MODIFIED)) {
                try {
                    objectMetadata.setHeader(key, ServiceUtils.m10605b(entry.getValue()));
                } catch (Exception e) {
                    Log cVar = f12008a;
                    cVar.mo10788b("Unable to parse last modified date: " + entry.getValue(), e);
                }
            } else if (key.equalsIgnoreCase("Content-Length")) {
                try {
                    objectMetadata.setHeader(key, Long.valueOf(Long.parseLong(entry.getValue())));
                } catch (NumberFormatException e2) {
                    Log cVar2 = f12008a;
                    cVar2.mo10788b("Unable to parse content length: " + entry.getValue(), e2);
                }
            } else if (key.equalsIgnoreCase(HttpHeaders.HEAD_KEY_E_TAG)) {
                objectMetadata.setHeader(key, ServiceUtils.m10604c(entry.getValue()));
            } else if (key.equalsIgnoreCase("Expires")) {
                try {
                    objectMetadata.setHttpExpiresDate(DateUtils.m10486c(entry.getValue()));
                } catch (Exception e3) {
                    Log cVar3 = f12008a;
                    cVar3.mo10788b("Unable to parse http expiration date: " + entry.getValue(), e3);
                }
            } else if (key.equalsIgnoreCase("x-amz-expiration")) {
                new ObjectExpirationHeaderHandler().m10595a((ObjectExpirationHeaderHandler) objectMetadata, fVar);
            } else if (key.equalsIgnoreCase("x-amz-restore")) {
                new ObjectRestoreHeaderHandler().m10592a((ObjectRestoreHeaderHandler) objectMetadata, fVar);
            } else if (key.equalsIgnoreCase("x-amz-request-charged")) {
                new S3RequesterChargedHeaderHandler().m10581a((S3RequesterChargedHeaderHandler) objectMetadata, fVar);
            } else if (key.equalsIgnoreCase("x-amz-mp-parts-count")) {
                try {
                    objectMetadata.setHeader(key, Integer.valueOf(Integer.parseInt(entry.getValue())));
                } catch (NumberFormatException e4) {
                    throw new AmazonClientException("Unable to parse part count. Header x-amz-mp-parts-count has corrupted data" + e4.getMessage(), e4);
                }
            } else {
                objectMetadata.setHeader(key, entry.getValue());
            }
        }
    }

    @Override // p067e.p068a.p072m.HttpResponseHandler
    /* renamed from: a */
    public boolean mo10582a() {
        return false;
    }

    /* renamed from: b */
    public AmazonWebServiceResponse<T> m10615b(HttpResponse fVar) {
        AmazonWebServiceResponse<T> cVar = new AmazonWebServiceResponse<>();
        HashMap hashMap = new HashMap();
        hashMap.put("AWS_REQUEST_ID", fVar.m10836b().get("x-amz-request-id"));
        hashMap.put("HOST_ID", fVar.m10836b().get("x-amz-id-2"));
        hashMap.put("CLOUD_FRONT_ID", fVar.m10836b().get("X-Amz-Cf-Id"));
        cVar.m11005a((ResponseMetadata) new S3ResponseMetadata(hashMap));
        return cVar;
    }
}
