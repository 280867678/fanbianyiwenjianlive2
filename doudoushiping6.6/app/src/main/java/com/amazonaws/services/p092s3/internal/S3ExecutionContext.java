package com.amazonaws.services.p092s3.internal;

import com.amazonaws.AmazonWebServiceClient;
import com.amazonaws.auth.Signer;
import com.amazonaws.handlers.RequestHandler2;
import com.amazonaws.http.ExecutionContext;
import java.net.URI;
import java.util.List;

/* renamed from: com.amazonaws.services.s3.internal.S3ExecutionContext */
/* loaded from: classes2.dex */
public class S3ExecutionContext extends ExecutionContext {

    /* renamed from: a */
    private Signer f8423a;

    public S3ExecutionContext(List<RequestHandler2> list, boolean z, AmazonWebServiceClient amazonWebServiceClient) {
        super(list, z, amazonWebServiceClient);
    }

    @Override // com.amazonaws.http.ExecutionContext
    /* renamed from: a */
    public void mo63271a(Signer signer) {
        this.f8423a = signer;
    }

    @Override // com.amazonaws.http.ExecutionContext
    /* renamed from: a */
    public Signer mo63270a(URI uri) {
        return this.f8423a;
    }
}
