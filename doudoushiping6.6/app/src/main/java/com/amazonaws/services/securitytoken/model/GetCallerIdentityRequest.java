package com.amazonaws.services.securitytoken.model;

import com.alipay.sdk.util.C2794j;
import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class GetCallerIdentityRequest extends AmazonWebServiceRequest implements Serializable {
    public int hashCode() {
        return 1;
    }

    public String toString() {
        return "{" + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof GetCallerIdentityRequest)) {
            return false;
        }
        GetCallerIdentityRequest getCallerIdentityRequest = (GetCallerIdentityRequest) obj;
        return true;
    }
}
