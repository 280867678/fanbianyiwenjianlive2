package com.amazonaws.services.s3.internal;

import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.http.HttpResponse;
import com.amazonaws.services.s3.Headers;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.S3ObjectInputStream;
import java.util.Map;

public class S3ObjectResponseHandler extends AbstractS3ResponseHandler<S3Object> {
    public boolean needsConnectionLeftOpen() {
        return true;
    }

    public AmazonWebServiceResponse<S3Object> handle(HttpResponse httpResponse) throws Exception {
        S3Object s3Object = new S3Object();
        AmazonWebServiceResponse<S3Object> parseResponseMetadata = parseResponseMetadata(httpResponse);
        Map headers = httpResponse.getHeaders();
        String str = Headers.REDIRECT_LOCATION;
        if (headers.get(str) != null) {
            s3Object.setRedirectLocation((String) httpResponse.getHeaders().get(str));
        }
        if (httpResponse.getHeaders().get(Headers.REQUESTER_CHARGED_HEADER) != null) {
            s3Object.setRequesterCharged(true);
        }
        headers = httpResponse.getHeaders();
        str = Headers.S3_TAGGING_COUNT;
        if (headers.get(str) != null) {
            s3Object.setTaggingCount(Integer.valueOf(Integer.parseInt((String) httpResponse.getHeaders().get(str))));
        }
        populateObjectMetadata(httpResponse, s3Object.getObjectMetadata());
        s3Object.setObjectContent(new S3ObjectInputStream(httpResponse.getContent()));
        parseResponseMetadata.setResult(s3Object);
        return parseResponseMetadata;
    }
}
