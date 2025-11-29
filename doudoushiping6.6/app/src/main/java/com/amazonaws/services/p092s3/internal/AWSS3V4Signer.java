package com.amazonaws.services.p092s3.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.Request;
import com.amazonaws.auth.AWS4Signer;
import com.amazonaws.auth.AwsChunkedEncodingInputStream;
import com.amazonaws.services.p092s3.model.PutObjectRequest;
import com.amazonaws.services.p092s3.model.UploadPartRequest;
import com.amazonaws.util.BinaryUtils;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.amazonaws.services.s3.internal.AWSS3V4Signer */
/* loaded from: classes2.dex */
public class AWSS3V4Signer extends AWS4Signer {

    /* renamed from: i */
    private static final String f8333i = "STREAMING-AWS4-HMAC-SHA256-PAYLOAD";

    /* renamed from: j */
    private static final int f8334j = 4096;

    @Override // com.amazonaws.auth.AWS4Signer
    /* renamed from: f */
    protected String mo63338f(Request<?> request) {
        return "UNSIGNED-PAYLOAD";
    }

    public AWSS3V4Signer() {
        super(false);
    }

    @Override // com.amazonaws.auth.AWS4Signer
    /* renamed from: a */
    protected void mo63340a(Request<?> request, AWS4Signer.HeaderSigningResult headerSigningResult) {
        if (m63336p(request)) {
            request.mo66332a(new AwsChunkedEncodingInputStream(request.mo66316h(), headerSigningResult.m66278c(), headerSigningResult.m66280a(), headerSigningResult.m66279b(), BinaryUtils.m61970a(headerSigningResult.m66277d()), this));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.amazonaws.auth.AWS4Signer
    /* renamed from: e */
    public String mo63339e(Request<?> request) {
        long o;
        request.mo66330a("x-amz-content-sha256", "required");
        if (!m63336p(request)) {
            return super.mo63339e(request);
        }
        String str = request.mo66326b().get("Content-Length");
        if (str != null) {
            o = Long.parseLong(str);
        } else {
            try {
                o = m63337o(request);
            } catch (IOException e) {
                throw new AmazonClientException("Cannot get the content-lenght of the request content.", e);
            }
        }
        request.mo66330a("x-amz-decoded-content-length", Long.toString(o));
        request.mo66330a("Content-Length", Long.toString(AwsChunkedEncodingInputStream.m66234a(o)));
        return f8333i;
    }

    /* renamed from: p */
    private static boolean m63336p(Request<?> request) {
        return (request.mo66336a() instanceof PutObjectRequest) || (request.mo66336a() instanceof UploadPartRequest);
    }

    /* renamed from: o */
    static long m63337o(Request<?> request) throws IOException {
        InputStream h = request.mo66316h();
        if (h.markSupported()) {
            long j = 0;
            byte[] bArr = new byte[4096];
            h.mark(-1);
            while (true) {
                int read = h.read(bArr);
                if (read != -1) {
                    j += read;
                } else {
                    h.reset();
                    return j;
                }
            }
        } else {
            throw new AmazonClientException("Failed to get content length");
        }
    }
}
