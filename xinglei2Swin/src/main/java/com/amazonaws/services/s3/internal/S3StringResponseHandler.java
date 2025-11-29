package com.amazonaws.services.s3.internal;

import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.http.HttpResponse;
import com.amazonaws.util.StringUtils;

public class S3StringResponseHandler extends AbstractS3ResponseHandler<String> {
    private static final int DEFAULT_BYTE_SIZE = 1024;

    public AmazonWebServiceResponse<String> handle(HttpResponse httpResponse) throws Exception {
        AmazonWebServiceResponse<String> parseResponseMetadata = parseResponseMetadata(httpResponse);
        byte[] bArr = new byte[1024];
        StringBuilder stringBuilder = new StringBuilder();
        httpResponse = httpResponse.getContent();
        while (true) {
            int read = httpResponse.read(bArr);
            if (read > 0) {
                stringBuilder.append(new String(bArr, 0, read, StringUtils.UTF8));
            } else {
                parseResponseMetadata.setResult(stringBuilder.toString());
                return parseResponseMetadata;
            }
        }
    }
}
