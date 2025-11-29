package com.gen.p172mh.webapps.utils;

import com.gen.p172mh.webapps.listener.UploadListener;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.AbstractC19973ac;
import okhttp3.AbstractC19999e;
import okhttp3.AbstractC20001f;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20160x;
import okhttp3.C20161y;
import okhttp3.C20164z;
import okio.AbstractC20177d;
import okio.AbstractC20180g;
import okio.C20173c;
import okio.C20188o;
import org.fourthline.cling.model.types.BytesRange;
import org.jsoup.helper.C21214b;

/* renamed from: com.gen.mh.webapps.utils.UploadUtils */
/* loaded from: classes4.dex */
public class UploadUtils {
    public static final int CONNECT_TIMEOUT = 60;
    public static final int READ_TIMEOUT = 100;
    public static final int WRITE_TIMEOUT = 60;
    Map<String, AbstractC19999e> callMap;
    C20164z okHttpClient;

    private UploadUtils() {
        this.callMap = new HashMap();
        this.okHttpClient = new C20164z();
    }

    public boolean cancelRequest(String str) {
        AbstractC19999e eVar = this.callMap.get(str);
        if (eVar == null) {
            return false;
        }
        eVar.mo8428c();
        return true;
    }

    /* renamed from: com.gen.mh.webapps.utils.UploadUtils$UploadUtilInstance */
    /* loaded from: classes4.dex */
    private static class UploadUtilInstance {
        private static final UploadUtils INSTANCE = new UploadUtils();

        private UploadUtilInstance() {
        }
    }

    public C20164z.C20166a getBuilder() {
        return this.okHttpClient.m7599B();
    }

    public static UploadUtils getInstance() {
        return UploadUtilInstance.INSTANCE;
    }

    public void upload(String str, File file, String str2, Object obj, Object obj2, Object obj3, final String str3, final UploadListener uploadListener) {
        this.okHttpClient.m7599B().m7531b(obj3 != null ? ((Number) obj3).intValue() : 60, TimeUnit.SECONDS).m7524c(100L, TimeUnit.SECONDS).m7521d(60L, TimeUnit.SECONDS).m7525c();
        C20161y.C20162a aVar = new C20161y.C20162a();
        aVar.m7608a(C20161y.f62305e);
        aVar.m7611a(str2, file.getName(), AbstractC19973ac.create(C20160x.m7622b(C21214b.f65834d), file));
        if (obj2 != null) {
            Map map = (Map) obj2;
            for (String str4 : map.keySet()) {
                aVar.m7612a(str4, (String) map.get(str4));
            }
        }
        UploadRequestBody uploadRequestBody = new UploadRequestBody(aVar.m7613a());
        uploadRequestBody.setUploadListener(uploadListener);
        C19971ab.C19972a aVar2 = new C19971ab.C19972a();
        if (obj != null) {
            Map map2 = (Map) obj;
            for (String str5 : map2.keySet()) {
                aVar2.m8548b(str5, (String) map2.get(str5));
            }
        }
        AbstractC19999e a = this.okHttpClient.mo7596a(aVar2.m8558a(str).m8554a((AbstractC19973ac) uploadRequestBody).m8544d());
        this.callMap.put(str3, a);
        a.mo8430a(new AbstractC20001f() { // from class: com.gen.mh.webapps.utils.UploadUtils.1
            @Override // okhttp3.AbstractC20001f
            public void onFailure(AbstractC19999e eVar, IOException iOException) {
                iOException.printStackTrace();
            }

            @Override // okhttp3.AbstractC20001f
            public void onResponse(AbstractC19999e eVar, C19977ad adVar) throws IOException {
                if (adVar.m8535d()) {
                    UploadUtils.this.callMap.remove(str3);
                }
                uploadListener.onResponse(adVar);
            }
        });
    }

    public void upload2(String str, File file, Object obj, Object obj2, String str2, String str3, final String str4, final UploadListener uploadListener) {
        this.okHttpClient.m7599B().m7531b(obj2 != null ? ((Number) obj2).intValue() : 60, TimeUnit.SECONDS).m7524c(100L, TimeUnit.SECONDS).m7521d(60L, TimeUnit.SECONDS).m7525c();
        C19971ab.C19972a aVar = new C19971ab.C19972a();
        aVar.m8548b("RANGE", BytesRange.PREFIX + str3 + C16737c.f52603s);
        if (obj != null) {
            Map map = (Map) obj;
            for (String str5 : map.keySet()) {
                aVar.m8548b(str5, (String) map.get(str5));
            }
        }
        AbstractC19999e a = this.okHttpClient.mo7596a(aVar.m8558a(str).m8556a(str2, new UploadRequestBody(AbstractC19973ac.create(C20160x.m7622b("application/octet-stream"), file))).m8544d());
        this.callMap.put(str4, a);
        a.mo8430a(new AbstractC20001f() { // from class: com.gen.mh.webapps.utils.UploadUtils.2
            @Override // okhttp3.AbstractC20001f
            public void onFailure(AbstractC19999e eVar, IOException iOException) {
                iOException.printStackTrace();
            }

            @Override // okhttp3.AbstractC20001f
            public void onResponse(AbstractC19999e eVar, C19977ad adVar) throws IOException {
                if (adVar.m8535d()) {
                    UploadUtils.this.callMap.remove(str4);
                }
                uploadListener.onResponse(adVar);
            }
        });
    }

    /* renamed from: com.gen.mh.webapps.utils.UploadUtils$UploadRequestBody */
    /* loaded from: classes4.dex */
    class UploadRequestBody extends AbstractC19973ac {
        private int mCurrentLength;
        private AbstractC19973ac requestBody;
        private UploadListener uploadListener;

        public void setUploadListener(UploadListener uploadListener) {
            this.uploadListener = uploadListener;
        }

        public UploadRequestBody(AbstractC19973ac acVar) {
            this.requestBody = acVar;
        }

        @Override // okhttp3.AbstractC19973ac
        public long contentLength() throws IOException {
            return this.requestBody.contentLength();
        }

        @Override // okhttp3.AbstractC19973ac
        public C20160x contentType() {
            return this.requestBody.contentType();
        }

        @Override // okhttp3.AbstractC19973ac
        public void writeTo(AbstractC20177d dVar) throws IOException {
            final long contentLength = contentLength();
            AbstractC20177d a = C20188o.m7402a(new AbstractC20180g(dVar) { // from class: com.gen.mh.webapps.utils.UploadUtils.UploadRequestBody.1
                @Override // okio.AbstractC20180g, okio.AbstractC20203v
                public void write(C20173c cVar, long j) throws IOException {
                    UploadRequestBody uploadRequestBody = UploadRequestBody.this;
                    uploadRequestBody.mCurrentLength = (int) (uploadRequestBody.mCurrentLength + j);
                    if (UploadRequestBody.this.uploadListener != null) {
                        UploadRequestBody.this.uploadListener.onProgress(UploadRequestBody.this.mCurrentLength, contentLength);
                    }
                    super.write(cVar, j);
                }
            });
            this.requestBody.writeTo(a);
            a.flush();
        }
    }
}
