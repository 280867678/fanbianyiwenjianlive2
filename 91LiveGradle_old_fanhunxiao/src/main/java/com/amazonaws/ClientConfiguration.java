package com.amazonaws;

import com.amazonaws.retry.PredefinedRetryPolicies;
import com.amazonaws.retry.RetryPolicy;
import com.amazonaws.util.VersionInfoUtils;
import javax.net.ssl.TrustManager;

public class ClientConfiguration {
    public static final RetryPolicy DEFAULT_RETRY_POLICY = PredefinedRetryPolicies.DEFAULT;
    public static final String DEFAULT_USER_AGENT = VersionInfoUtils.getUserAgent();
    private int connectionTimeout = 15000;
    private boolean curlLogging = false;
    private boolean enableGzip = false;
    private int maxErrorRetry = -1;
    private Protocol protocol = Protocol.HTTPS;
    private RetryPolicy retryPolicy = DEFAULT_RETRY_POLICY;
    private String signerOverride;
    private int socketTimeout = 15000;
    private TrustManager trustManager = null;
    private String userAgent = DEFAULT_USER_AGENT;

    public void setMaxConnections(int i) {
    }

    public Protocol getProtocol() {
        return this.protocol;
    }

    public void setProtocol(Protocol protocol2) {
        this.protocol = protocol2;
    }

    public String getUserAgent() {
        return this.userAgent;
    }

    public RetryPolicy getRetryPolicy() {
        return this.retryPolicy;
    }

    public int getMaxErrorRetry() {
        return this.maxErrorRetry;
    }

    public void setMaxErrorRetry(int i) {
        if (i >= 0) {
            this.maxErrorRetry = i;
            return;
        }
        throw new IllegalArgumentException("maxErrorRetry shoud be non-negative");
    }

    public int getSocketTimeout() {
        return this.socketTimeout;
    }

    public void setSocketTimeout(int i) {
        this.socketTimeout = i;
    }

    public int getConnectionTimeout() {
        return this.connectionTimeout;
    }

    public void setConnectionTimeout(int i) {
        this.connectionTimeout = i;
    }

    public String getSignerOverride() {
        return this.signerOverride;
    }

    public TrustManager getTrustManager() {
        return this.trustManager;
    }

    public boolean isCurlLogging() {
        return this.curlLogging;
    }

    public void setCurlLogging(boolean z) {
        this.curlLogging = z;
    }

    public boolean isEnableGzip() {
        return this.enableGzip;
    }
}
