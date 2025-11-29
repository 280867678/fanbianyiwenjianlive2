package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class ListTagsForResourceRequest extends AmazonWebServiceRequest implements Serializable {
    private String resourceArn;

    public String getResourceArn() {
        return this.resourceArn;
    }

    public void setResourceArn(String str) {
        this.resourceArn = str;
    }

    public ListTagsForResourceRequest withResourceArn(String str) {
        this.resourceArn = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getResourceArn() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ResourceArn: ");
            stringBuilder2.append(getResourceArn());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        return 31 + (getResourceArn() == null ? 0 : getResourceArn().hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListTagsForResourceRequest)) {
            return false;
        }
        ListTagsForResourceRequest listTagsForResourceRequest = (ListTagsForResourceRequest) obj;
        if (((listTagsForResourceRequest.getResourceArn() == null ? 1 : 0) ^ (getResourceArn() == null ? 1 : 0)) != 0) {
            return false;
        }
        return listTagsForResourceRequest.getResourceArn() == null || listTagsForResourceRequest.getResourceArn().equals(getResourceArn()) != null;
    }
}
