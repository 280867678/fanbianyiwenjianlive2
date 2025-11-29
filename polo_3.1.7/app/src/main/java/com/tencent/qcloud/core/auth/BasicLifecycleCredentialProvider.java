package com.tencent.qcloud.core.auth;

import com.tencent.qcloud.core.common.QCloudAuthenticationException;
import com.tencent.qcloud.core.common.QCloudClientException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes2.dex */
public abstract class BasicLifecycleCredentialProvider implements QCloudCredentialProvider {
    public volatile QCloudLifecycleCredentials credentials;
    public ReentrantLock lock = new ReentrantLock();

    private synchronized QCloudLifecycleCredentials safeGetCredentials() {
        return this.credentials;
    }

    private synchronized void safeSetCredentials(QCloudLifecycleCredentials qCloudLifecycleCredentials) {
        this.credentials = qCloudLifecycleCredentials;
    }

    public abstract QCloudLifecycleCredentials fetchNewCredentials() throws QCloudClientException;

    @Override // com.tencent.qcloud.core.auth.QCloudCredentialProvider
    public QCloudCredentials getCredentials() throws QCloudClientException {
        QCloudLifecycleCredentials safeGetCredentials = safeGetCredentials();
        if (safeGetCredentials != null && safeGetCredentials.isValid()) {
            return safeGetCredentials;
        }
        refresh();
        return safeGetCredentials();
    }

    @Override // com.tencent.qcloud.core.auth.QCloudCredentialProvider
    public void refresh() throws QCloudClientException {
        boolean z = false;
        try {
            try {
                if (this.lock.tryLock(20L, TimeUnit.SECONDS)) {
                    QCloudLifecycleCredentials safeGetCredentials = safeGetCredentials();
                    if (safeGetCredentials == null || !safeGetCredentials.isValid()) {
                        safeSetCredentials(null);
                        try {
                            safeSetCredentials(fetchNewCredentials());
                        } catch (Exception e2) {
                            if (e2 instanceof QCloudClientException) {
                                throw e2;
                            }
                            throw new QCloudClientException("fetch credentials error happens: " + e2.getMessage(), new QCloudAuthenticationException(e2.getMessage()));
                        }
                    }
                    if (!z) {
                        return;
                    }
                    return;
                }
                throw new QCloudClientException(new QCloudAuthenticationException("lock timeout, no credential for sign"));
            } catch (InterruptedException e3) {
                throw new QCloudClientException("interrupt when try to get credential", new QCloudAuthenticationException(e3.getMessage()));
            }
        } finally {
            if (z) {
                this.lock.unlock();
            }
        }
    }
}
