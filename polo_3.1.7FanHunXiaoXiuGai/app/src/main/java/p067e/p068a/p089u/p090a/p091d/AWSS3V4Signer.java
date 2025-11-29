package p067e.p068a.p089u.p090a.p091d;

import com.amazonaws.AmazonClientException;
import com.amazonaws.services.p010s3.model.PutObjectRequest;
import com.amazonaws.services.p010s3.model.UploadPartRequest;
import java.io.IOException;
import java.io.InputStream;
import p067e.p068a.Request;
import p067e.p068a.p069j.AWS4Signer;
import p067e.p068a.p069j.AwsChunkedEncodingInputStream;
import p067e.p068a.p097w.BinaryUtils;

/* renamed from: e.a.u.a.d.a */
/* loaded from: classes.dex */
public class AWSS3V4Signer extends AWS4Signer {
    public AWSS3V4Signer() {
        super(false);
    }

    /* renamed from: l */
    public static long m10618l(Request<?> fVar) throws IOException {
        InputStream g = fVar.mo10970g();
        if (g.markSupported()) {
            long j = 0;
            byte[] bArr = new byte[4096];
            g.mark(-1);
            while (true) {
                int read = g.read(bArr);
                if (read != -1) {
                    j += read;
                } else {
                    g.reset();
                    return j;
                }
            }
        } else {
            throw new AmazonClientException("Failed to get content length");
        }
    }

    /* renamed from: m */
    public static boolean m10617m(Request<?> fVar) {
        return (fVar.mo10973d() instanceof PutObjectRequest) || (fVar.mo10973d() instanceof UploadPartRequest);
    }

    @Override // p067e.p068a.p069j.AWS4Signer
    /* renamed from: a */
    public void mo10620a(Request<?> fVar, AWS4Signer.C3913a aVar) {
        if (m10617m(fVar)) {
            fVar.mo10983a(new AwsChunkedEncodingInputStream(fVar.mo10970g(), aVar.m10943b(), aVar.m10944a(), aVar.m10942c(), BinaryUtils.m10494b(aVar.m10941d()), this));
        }
    }

    @Override // p067e.p068a.p069j.AWS4Signer
    /* renamed from: h */
    public String mo10619h(Request<?> fVar) {
        long l;
        fVar.mo10976b("x-amz-content-sha256", "required");
        if (!m10617m(fVar)) {
            return super.mo10619h(fVar);
        }
        String str = fVar.getHeaders().get("Content-Length");
        if (str != null) {
            l = Long.parseLong(str);
        } else {
            try {
                l = m10618l(fVar);
            } catch (IOException e) {
                throw new AmazonClientException("Cannot get the content-lenght of the request content.", e);
            }
        }
        fVar.mo10976b("x-amz-decoded-content-length", Long.toString(l));
        fVar.mo10976b("Content-Length", Long.toString(AwsChunkedEncodingInputStream.m10916b(l)));
        return "STREAMING-AWS4-HMAC-SHA256-PAYLOAD";
    }
}
