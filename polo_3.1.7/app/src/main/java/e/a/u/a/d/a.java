package e.a.u.a.d;

import com.amazonaws.AmazonClientException;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.UploadPartRequest;
import e.a.f;
import e.a.j.b;
import e.a.j.h;
import e.a.w.d;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: AWSS3V4Signer.java */
/* loaded from: classes.dex */
public class a extends b {
    public a() {
        super(false);
    }

    public static long l(f<?> fVar) throws IOException {
        InputStream g2 = fVar.g();
        if (g2.markSupported()) {
            long j = 0;
            byte[] bArr = new byte[4096];
            g2.mark(-1);
            while (true) {
                int read = g2.read(bArr);
                if (read != -1) {
                    j += read;
                } else {
                    g2.reset();
                    return j;
                }
            }
        } else {
            throw new AmazonClientException("Failed to get content length");
        }
    }

    public static boolean m(f<?> fVar) {
        return (fVar.d() instanceof PutObjectRequest) || (fVar.d() instanceof UploadPartRequest);
    }

    @Override // e.a.j.b
    public void a(f<?> fVar, b.a aVar) {
        if (m(fVar)) {
            fVar.a(new h(fVar.g(), aVar.b(), aVar.a(), aVar.c(), d.b(aVar.d()), this));
        }
    }

    @Override // e.a.j.b
    public String h(f<?> fVar) {
        long l;
        fVar.b("x-amz-content-sha256", "required");
        if (!m(fVar)) {
            return super.h(fVar);
        }
        String str = fVar.getHeaders().get("Content-Length");
        if (str != null) {
            l = Long.parseLong(str);
        } else {
            try {
                l = l(fVar);
            } catch (IOException e2) {
                throw new AmazonClientException("Cannot get the content-lenght of the request content.", e2);
            }
        }
        fVar.b("x-amz-decoded-content-length", Long.toString(l));
        fVar.b("Content-Length", Long.toString(h.b(l)));
        return "STREAMING-AWS4-HMAC-SHA256-PAYLOAD";
    }
}
