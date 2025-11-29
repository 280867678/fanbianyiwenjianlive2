package com.amazonaws.services.s3.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.Request;
import com.amazonaws.auth.AWS4Signer;
import com.amazonaws.auth.AWS4Signer.HeaderSigningResult;
import com.amazonaws.auth.AwsChunkedEncodingInputStream;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.UploadPartRequest;
import com.amazonaws.util.BinaryUtils;
import java.io.IOException;

public class AWSS3V4Signer extends AWS4Signer {
    private static final String CONTENT_SHA_256 = "STREAMING-AWS4-HMAC-SHA256-PAYLOAD";
    private static final int DEFAULT_BYTE_LENGTH = 4096;

    protected String calculateContentHashPresign(Request<?> request) {
        return "UNSIGNED-PAYLOAD";
    }

    public AWSS3V4Signer() {
        super(false);
    }

    protected void processRequestPayload(Request<?> request, HeaderSigningResult headerSigningResult) {
        if (useChunkEncoding(request)) {
            request.setContent(new AwsChunkedEncodingInputStream(request.getContent(), headerSigningResult.getKSigning(), headerSigningResult.getDateTime(), headerSigningResult.getScope(), BinaryUtils.toHex(headerSigningResult.getSignature()), this));
        }
    }

    protected String calculateContentHash(Request<?> request) {
        request.addHeader("x-amz-content-sha256", "required");
        if (!useChunkEncoding(request)) {
            return super.calculateContentHash(request);
        }
        long parseLong;
        String str = "Content-Length";
        String str2 = (String) request.getHeaders().get(str);
        if (str2 != null) {
            parseLong = Long.parseLong(str2);
        } else {
            try {
                parseLong = getContentLength(request);
            } catch (Request<?> request2) {
                throw new AmazonClientException("Cannot get the content-lenght of the request content.", request2);
            }
        }
        request2.addHeader("x-amz-decoded-content-length", Long.toString(parseLong));
        request2.addHeader(str, Long.toString(AwsChunkedEncodingInputStream.calculateStreamContentLength(parseLong)));
        return CONTENT_SHA_256;
    }

    private static boolean useChunkEncoding(Request<?> request) {
        if (!(request.getOriginalRequest() instanceof PutObjectRequest)) {
            if ((request.getOriginalRequest() instanceof UploadPartRequest) == null) {
                return null;
            }
        }
        return true;
    }

    static long getContentLength(Request<?> request) throws IOException {
        request = request.getContent();
        if (request.markSupported()) {
            long j = 0;
            byte[] bArr = new byte[4096];
            request.mark(-1);
            while (true) {
                int read = request.read(bArr);
                if (read != -1) {
                    j += (long) read;
                } else {
                    request.reset();
                    return j;
                }
            }
        }
        throw new AmazonClientException("Failed to get content length");
    }
}
