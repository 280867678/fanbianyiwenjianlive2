package com.amazonaws.services.securitytoken;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.ResponseMetadata;
import com.amazonaws.regions.Region;
import com.amazonaws.services.securitytoken.model.AssumeRoleRequest;
import com.amazonaws.services.securitytoken.model.AssumeRoleResult;
import com.amazonaws.services.securitytoken.model.AssumeRoleWithSAMLRequest;
import com.amazonaws.services.securitytoken.model.AssumeRoleWithSAMLResult;
import com.amazonaws.services.securitytoken.model.AssumeRoleWithWebIdentityRequest;
import com.amazonaws.services.securitytoken.model.AssumeRoleWithWebIdentityResult;
import com.amazonaws.services.securitytoken.model.DecodeAuthorizationMessageRequest;
import com.amazonaws.services.securitytoken.model.DecodeAuthorizationMessageResult;
import com.amazonaws.services.securitytoken.model.GetAccessKeyInfoRequest;
import com.amazonaws.services.securitytoken.model.GetAccessKeyInfoResult;
import com.amazonaws.services.securitytoken.model.GetCallerIdentityRequest;
import com.amazonaws.services.securitytoken.model.GetCallerIdentityResult;
import com.amazonaws.services.securitytoken.model.GetFederationTokenRequest;
import com.amazonaws.services.securitytoken.model.GetFederationTokenResult;
import com.amazonaws.services.securitytoken.model.GetSessionTokenRequest;
import com.amazonaws.services.securitytoken.model.GetSessionTokenResult;

/* loaded from: classes2.dex */
public interface AWSSecurityTokenService {
    /* renamed from: a */
    AssumeRoleResult mo62147a(AssumeRoleRequest assumeRoleRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AssumeRoleWithSAMLResult mo62146a(AssumeRoleWithSAMLRequest assumeRoleWithSAMLRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AssumeRoleWithWebIdentityResult mo62145a(AssumeRoleWithWebIdentityRequest assumeRoleWithWebIdentityRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    DecodeAuthorizationMessageResult mo62144a(DecodeAuthorizationMessageRequest decodeAuthorizationMessageRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GetAccessKeyInfoResult mo62143a(GetAccessKeyInfoRequest getAccessKeyInfoRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GetCallerIdentityResult mo62142a(GetCallerIdentityRequest getCallerIdentityRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GetFederationTokenResult mo62141a(GetFederationTokenRequest getFederationTokenRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GetSessionTokenResult mo62149a() throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GetSessionTokenResult mo62140a(GetSessionTokenRequest getSessionTokenRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void m62152a(Region region) throws IllegalArgumentException;

    /* renamed from: a */
    void m62151a(String str) throws IllegalArgumentException;

    /* renamed from: b */
    GetCallerIdentityResult mo62139b() throws AmazonClientException, AmazonServiceException;

    /* renamed from: e */
    void m62150e();

    /* renamed from: e_ */
    ResponseMetadata mo62137e_(AmazonWebServiceRequest amazonWebServiceRequest);
}
