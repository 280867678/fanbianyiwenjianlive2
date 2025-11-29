package com.amazonaws.http;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonServiceException.ErrorType;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.IOUtils;
import com.amazonaws.util.XpathUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.List;
import org.w3c.dom.Node;

public class DefaultErrorResponseHandler implements HttpResponseHandler<AmazonServiceException> {
    private static final Log log = LogFactory.getLog(DefaultErrorResponseHandler.class);
    private List<Unmarshaller<AmazonServiceException, Node>> unmarshallerList;

    public boolean needsConnectionLeftOpen() {
        return false;
    }

    public DefaultErrorResponseHandler(List<Unmarshaller<AmazonServiceException, Node>> list) {
        this.unmarshallerList = list;
    }

    public AmazonServiceException handle(HttpResponse httpResponse) throws Exception {
        try {
            String iOUtils = IOUtils.toString(httpResponse.getContent());
            try {
                iOUtils = XpathUtils.documentFrom(iOUtils);
                for (Unmarshaller unmarshall : this.unmarshallerList) {
                    AmazonServiceException amazonServiceException = (AmazonServiceException) unmarshall.unmarshall(iOUtils);
                    if (amazonServiceException != null) {
                        amazonServiceException.setStatusCode(httpResponse.getStatusCode());
                        return amazonServiceException;
                    }
                }
                throw new AmazonClientException("Unable to unmarshall error response from service");
            } catch (Exception e) {
                return newAmazonServiceException(String.format("Unable to unmarshall error response (%s)", new Object[]{iOUtils}), httpResponse, e);
            }
        } catch (Throwable e2) {
            if (log.isDebugEnabled()) {
                log.debug("Failed in reading the error response", e2);
            }
            return newAmazonServiceException("Unable to unmarshall error response", httpResponse, e2);
        }
    }

    private AmazonServiceException newAmazonServiceException(String str, HttpResponse httpResponse, Exception exception) {
        AmazonServiceException amazonServiceException = new AmazonServiceException(str, exception);
        str = httpResponse.getStatusCode();
        exception = new StringBuilder();
        exception.append(str);
        exception.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        exception.append(httpResponse.getStatusText());
        amazonServiceException.setErrorCode(exception.toString());
        amazonServiceException.setErrorType(ErrorType.Unknown);
        amazonServiceException.setStatusCode(str);
        return amazonServiceException;
    }
}
