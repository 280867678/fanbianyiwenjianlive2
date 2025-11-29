package com.amazonaws.auth;

import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.util.LinkedList;
import java.util.List;

public class AWSCredentialsProviderChain implements AWSCredentialsProvider {
    private static final Log log = LogFactory.getLog(AWSCredentialsProviderChain.class);
    private List<AWSCredentialsProvider> credentialsProviders = new LinkedList();
    private AWSCredentialsProvider lastUsedProvider;
    private boolean reuseLastProvider = true;

    public AWSCredentialsProviderChain(AWSCredentialsProvider... aWSCredentialsProviderArr) {
        if (aWSCredentialsProviderArr == null || aWSCredentialsProviderArr.length == 0) {
            throw new IllegalArgumentException("No credential providers specified");
        }
        for (Object add : aWSCredentialsProviderArr) {
            this.credentialsProviders.add(add);
        }
    }

    public boolean getReuseLastProvider() {
        return this.reuseLastProvider;
    }

    public void setReuseLastProvider(boolean z) {
        this.reuseLastProvider = z;
    }

    public AWSCredentials getCredentials() {
        if (this.reuseLastProvider) {
            AWSCredentialsProvider aWSCredentialsProvider = this.lastUsedProvider;
            if (aWSCredentialsProvider != null) {
                return aWSCredentialsProvider.getCredentials();
            }
        }
        for (AWSCredentialsProvider aWSCredentialsProvider2 : this.credentialsProviders) {
            Log log;
            StringBuilder stringBuilder;
            try {
                AWSCredentials credentials = aWSCredentialsProvider2.getCredentials();
                if (!(credentials.getAWSAccessKeyId() == null || credentials.getAWSSecretKey() == null)) {
                    log = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Loading credentials from ");
                    stringBuilder.append(aWSCredentialsProvider2.toString());
                    log.debug(stringBuilder.toString());
                    this.lastUsedProvider = aWSCredentialsProvider2;
                    return credentials;
                }
            } catch (Exception e) {
                log = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to load credentials from ");
                stringBuilder.append(aWSCredentialsProvider2.toString());
                stringBuilder.append(": ");
                stringBuilder.append(e.getMessage());
                log.debug(stringBuilder.toString());
            }
        }
        throw new AmazonClientException("Unable to load AWS credentials from any provider in the chain");
    }

    public void refresh() {
        for (AWSCredentialsProvider refresh : this.credentialsProviders) {
            refresh.refresh();
        }
    }
}
