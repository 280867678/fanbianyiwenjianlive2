package com.amazonaws.internal;

import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;

/* loaded from: classes2.dex */
public class StaticCredentialsProvider implements AWSCredentialsProvider {

    /* renamed from: a */
    private final AWSCredentials f6357a;

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    /* renamed from: b */
    public void mo65615b() {
    }

    public StaticCredentialsProvider(AWSCredentials aWSCredentials) {
        this.f6357a = aWSCredentials;
    }

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    /* renamed from: a */
    public AWSCredentials mo65666a() {
        return this.f6357a;
    }
}
