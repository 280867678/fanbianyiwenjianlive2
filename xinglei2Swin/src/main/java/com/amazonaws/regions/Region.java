package com.amazonaws.regions;

import com.amazonaws.AmazonWebServiceClient;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.auth.AWSCredentialsProvider;
import java.util.HashMap;
import java.util.Map;

public final class Region {
    private static final String DEFAULT_DOMAIN = "amazonaws.com";
    private final String domain;
    private final Map<String, Boolean> httpSupport = new HashMap();
    private final Map<String, Boolean> httpsSupport = new HashMap();
    private final String name;
    private final Map<String, String> serviceEndpoints = new HashMap();

    Region(String str, String str2) {
        this.name = str;
        if (str2 != null) {
            if (str2.isEmpty() == null) {
                this.domain = str2;
                return;
            }
        }
        this.domain = DEFAULT_DOMAIN;
    }

    public static Region getRegion(Regions regions) {
        return RegionUtils.getRegion(regions.getName());
    }

    public static Region getRegion(String str) {
        return RegionUtils.getRegion(str);
    }

    public String getName() {
        return this.name;
    }

    public String getDomain() {
        return this.domain;
    }

    Map<String, String> getServiceEndpoints() {
        return this.serviceEndpoints;
    }

    Map<String, Boolean> getHttpSupport() {
        return this.httpSupport;
    }

    Map<String, Boolean> getHttpsSupport() {
        return this.httpsSupport;
    }

    public String getServiceEndpoint(String str) {
        return (String) this.serviceEndpoints.get(str);
    }

    public boolean isServiceSupported(String str) {
        return this.serviceEndpoints.containsKey(str);
    }

    public boolean hasHttpsEndpoint(String str) {
        return (!this.httpsSupport.containsKey(str) || ((Boolean) this.httpsSupport.get(str)).booleanValue() == null) ? null : true;
    }

    public boolean hasHttpEndpoint(String str) {
        return (!this.httpSupport.containsKey(str) || ((Boolean) this.httpSupport.get(str)).booleanValue() == null) ? null : true;
    }

    public <T extends AmazonWebServiceClient> T createClient(Class<T> cls, AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration) {
        Class cls2 = AWSCredentialsProvider.class;
        Class cls3 = ClientConfiguration.class;
        if (aWSCredentialsProvider == null && clientConfiguration == null) {
            try {
                aWSCredentialsProvider = (AmazonWebServiceClient) cls.getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (AWSCredentialsProvider aWSCredentialsProvider2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Couldn't instantiate instance of ");
                stringBuilder.append(cls);
                throw new RuntimeException(stringBuilder.toString(), aWSCredentialsProvider2);
            }
        } else if (aWSCredentialsProvider2 == null) {
            aWSCredentialsProvider2 = (AmazonWebServiceClient) cls.getConstructor(new Class[]{cls3}).newInstance(new Object[]{clientConfiguration});
        } else if (clientConfiguration == null) {
            aWSCredentialsProvider2 = (AmazonWebServiceClient) cls.getConstructor(new Class[]{cls2}).newInstance(new Object[]{aWSCredentialsProvider2});
        } else {
            aWSCredentialsProvider2 = (AmazonWebServiceClient) cls.getConstructor(new Class[]{cls2, cls3}).newInstance(new Object[]{aWSCredentialsProvider2, clientConfiguration});
        }
        aWSCredentialsProvider2.setRegion(this);
        return aWSCredentialsProvider2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Region)) {
            return null;
        }
        return getName().equals(((Region) obj).getName());
    }

    public int hashCode() {
        return getName().hashCode();
    }

    public String toString() {
        return getName();
    }
}
