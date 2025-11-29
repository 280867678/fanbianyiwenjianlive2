package com.amazonaws.services.kms.model.transform;

import android.support.constraint.Constraints;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.kms.model.CreateGrantRequest;
import com.amazonaws.services.kms.model.GrantConstraints;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.List;

/* loaded from: classes2.dex */
public class CreateGrantRequestMarshaller implements Marshaller<Request<CreateGrantRequest>, CreateGrantRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<CreateGrantRequest> mo62079a(CreateGrantRequest createGrantRequest) {
        if (createGrantRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(createGrantRequest, "AWSKMS");
            defaultRequest.mo66330a("X-Amz-Target", "TrentService.CreateGrant");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (createGrantRequest.getKeyId() != null) {
                    String keyId = createGrantRequest.getKeyId();
                    a.mo61786a("KeyId");
                    a.mo61781b(keyId);
                }
                if (createGrantRequest.getGranteePrincipal() != null) {
                    String granteePrincipal = createGrantRequest.getGranteePrincipal();
                    a.mo61786a("GranteePrincipal");
                    a.mo61781b(granteePrincipal);
                }
                if (createGrantRequest.getRetiringPrincipal() != null) {
                    String retiringPrincipal = createGrantRequest.getRetiringPrincipal();
                    a.mo61786a("RetiringPrincipal");
                    a.mo61781b(retiringPrincipal);
                }
                if (createGrantRequest.getOperations() != null) {
                    List<String> operations = createGrantRequest.getOperations();
                    a.mo61786a("Operations");
                    a.mo61790a();
                    for (String str : operations) {
                        if (str != null) {
                            a.mo61781b(str);
                        }
                    }
                    a.mo61782b();
                }
                if (createGrantRequest.getConstraints() != null) {
                    GrantConstraints constraints = createGrantRequest.getConstraints();
                    a.mo61786a(Constraints.f407a);
                    GrantConstraintsJsonMarshaller.m63674a().m63673a(constraints, a);
                }
                if (createGrantRequest.getGrantTokens() != null) {
                    List<String> grantTokens = createGrantRequest.getGrantTokens();
                    a.mo61786a("GrantTokens");
                    a.mo61790a();
                    for (String str2 : grantTokens) {
                        if (str2 != null) {
                            a.mo61781b(str2);
                        }
                    }
                    a.mo61782b();
                }
                if (createGrantRequest.getName() != null) {
                    String name = createGrantRequest.getName();
                    a.mo61786a("Name");
                    a.mo61781b(name);
                }
                a.mo61779d();
                a.mo61776g();
                String stringWriter2 = stringWriter.toString();
                byte[] bytes = stringWriter2.getBytes(StringUtils.f9201a);
                defaultRequest.mo66332a(new StringInputStream(stringWriter2));
                defaultRequest.mo66330a("Content-Length", Integer.toString(bytes.length));
                if (!defaultRequest.mo66326b().containsKey("Content-Type")) {
                    defaultRequest.mo66330a("Content-Type", "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (Throwable th) {
                throw new AmazonClientException("Unable to marshall request to JSON: " + th.getMessage(), th);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(CreateGrantRequest)");
        }
    }
}
