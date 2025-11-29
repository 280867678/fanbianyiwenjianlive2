package com.amazonaws.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonServiceException.ErrorType;
import com.amazonaws.util.XpathUtils;
import org.w3c.dom.Node;

public class StandardErrorUnmarshaller extends AbstractErrorUnmarshaller<Node> {
    protected StandardErrorUnmarshaller(Class<? extends AmazonServiceException> cls) {
        super(cls);
    }

    public AmazonServiceException unmarshall(Node node) throws Exception {
        String parseErrorCode = parseErrorCode(node);
        String asString = XpathUtils.asString("ErrorResponse/Error/Type", node);
        String asString2 = XpathUtils.asString("ErrorResponse/RequestId", node);
        node = newException(XpathUtils.asString("ErrorResponse/Error/Message", node));
        node.setErrorCode(parseErrorCode);
        node.setRequestId(asString2);
        if (asString == null) {
            node.setErrorType(ErrorType.Unknown);
        } else if ("Receiver".equalsIgnoreCase(asString)) {
            node.setErrorType(ErrorType.Service);
        } else if ("Sender".equalsIgnoreCase(asString)) {
            node.setErrorType(ErrorType.Client);
        }
        return node;
    }

    public String parseErrorCode(Node node) throws Exception {
        return XpathUtils.asString("ErrorResponse/Error/Code", node);
    }

    public String getErrorPropertyPath(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ErrorResponse/Error/");
        stringBuilder.append(str);
        return stringBuilder.toString();
    }
}
