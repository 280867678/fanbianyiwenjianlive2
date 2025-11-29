package com.amazonaws;

import com.amazonaws.auth.RegionAwareSigner;
import com.amazonaws.auth.Signer;
import com.amazonaws.auth.SignerFactory;
import com.amazonaws.handlers.RequestHandler;
import com.amazonaws.handlers.RequestHandler2;
import com.amazonaws.http.AmazonHttpClient;
import com.amazonaws.http.ExecutionContext;
import com.amazonaws.http.HttpClient;
import com.amazonaws.http.UrlHttpClient;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.AwsSdkMetrics;
import com.amazonaws.metrics.RequestMetricCollector;
import com.amazonaws.regions.Region;
import com.amazonaws.regions.Regions;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.AWSRequestMetrics$Field;
import com.amazonaws.util.AwsHostNameUtils;
import com.amazonaws.util.Classes;
import com.amazonaws.util.StringUtils;
import java.net.URI;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class AmazonWebServiceClient {
    private static final String AMAZON = "Amazon";
    private static final String AWS = "AWS";
    private static final Log LOG = LogFactory.getLog(AmazonWebServiceClient.class);
    public static final boolean LOGGING_AWS_REQUEST_METRIC = true;
    protected AmazonHttpClient client;
    protected ClientConfiguration clientConfiguration;
    protected volatile URI endpoint;
    protected volatile String endpointPrefix;
    private volatile Region region;
    protected final List<RequestHandler2> requestHandler2s;
    private volatile String serviceName;
    private volatile Signer signer;
    private volatile String signerRegionOverride;
    protected int timeOffset;

    @Deprecated
    protected void configSigner(String str, String str2) {
    }

    @Deprecated
    protected void configSigner(URI uri) {
    }

    protected AmazonWebServiceClient(ClientConfiguration clientConfiguration) {
        this(clientConfiguration, new UrlHttpClient(clientConfiguration));
    }

    @Deprecated
    protected AmazonWebServiceClient(ClientConfiguration clientConfiguration, RequestMetricCollector requestMetricCollector) {
        this(clientConfiguration, new UrlHttpClient(clientConfiguration), null);
    }

    protected AmazonWebServiceClient(ClientConfiguration clientConfiguration, HttpClient httpClient) {
        this.clientConfiguration = clientConfiguration;
        this.client = new AmazonHttpClient(clientConfiguration, httpClient);
        this.requestHandler2s = new CopyOnWriteArrayList();
    }

    @Deprecated
    protected AmazonWebServiceClient(ClientConfiguration clientConfiguration, HttpClient httpClient, RequestMetricCollector requestMetricCollector) {
        this.clientConfiguration = clientConfiguration;
        this.client = new AmazonHttpClient(clientConfiguration, httpClient, requestMetricCollector);
        this.requestHandler2s = new CopyOnWriteArrayList();
    }

    protected Signer getSigner() {
        return this.signer;
    }

    public void setEndpoint(String str) {
        str = toURI(str);
        Signer computeSignerByURI = computeSignerByURI(str, this.signerRegionOverride, false);
        synchronized (this) {
            this.endpoint = str;
            this.signer = computeSignerByURI;
        }
    }

    public String getEndpoint() {
        String uri;
        synchronized (this) {
            uri = this.endpoint.toString();
        }
        return uri;
    }

    public String getEndpointPrefix() {
        return this.endpointPrefix;
    }

    private URI toURI(String str) {
        Object obj = "://";
        if (!str.contains(obj)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.clientConfiguration.getProtocol().toString());
            stringBuilder.append(obj);
            stringBuilder.append(str);
            str = stringBuilder.toString();
        }
        try {
            return new URI(str);
        } catch (String str2) {
            throw new IllegalArgumentException(str2);
        }
    }

    @Deprecated
    public void setEndpoint(String str, String str2, String str3) {
        str = toURI(str);
        str2 = computeSignerByServiceRegion(str2, str3, str3, true);
        synchronized (this) {
            this.signer = str2;
            this.endpoint = str;
            this.signerRegionOverride = str3;
        }
    }

    public Signer getSignerByURI(URI uri) {
        return computeSignerByURI(uri, this.signerRegionOverride, true);
    }

    private Signer computeSignerByURI(URI uri, String str, boolean z) {
        if (uri != null) {
            String serviceNameIntern = getServiceNameIntern();
            return computeSignerByServiceRegion(serviceNameIntern, AwsHostNameUtils.parseRegionName(uri.getHost(), serviceNameIntern), str, z);
        }
        throw new IllegalArgumentException("Endpoint is not set. Use setEndpoint to set an endpoint before performing any request.");
    }

    private Signer computeSignerByServiceRegion(String str, String str2, String str3, boolean z) {
        String signerOverride = this.clientConfiguration.getSignerOverride();
        if (signerOverride == null) {
            str = SignerFactory.getSigner(str, str2);
        } else {
            str = SignerFactory.getSignerByTypeAndService(signerOverride, str);
        }
        if (str instanceof RegionAwareSigner) {
            RegionAwareSigner regionAwareSigner = (RegionAwareSigner) str;
            if (str3 != null) {
                regionAwareSigner.setRegionName(str3);
            } else if (str2 != null && z) {
                regionAwareSigner.setRegionName(str2);
            }
        }
        synchronized (this) {
            this.region = Region.getRegion(str2);
        }
        return str;
    }

    public void setRegion(Region region) {
        if (region != null) {
            String serviceEndpoint;
            String serviceNameIntern = getServiceNameIntern();
            if (region.isServiceSupported(serviceNameIntern)) {
                serviceEndpoint = region.getServiceEndpoint(serviceNameIntern);
                int indexOf = serviceEndpoint.indexOf("://");
                if (indexOf >= 0) {
                    serviceEndpoint = serviceEndpoint.substring(indexOf + 3);
                }
            } else {
                serviceEndpoint = String.format("%s.%s.%s", new Object[]{getEndpointPrefix(), region.getName(), region.getDomain()});
            }
            URI toURI = toURI(serviceEndpoint);
            region = computeSignerByServiceRegion(serviceNameIntern, region.getName(), this.signerRegionOverride, false);
            synchronized (this) {
                this.endpoint = toURI;
                this.signer = region;
            }
            return;
        }
        throw new IllegalArgumentException("No region provided");
    }

    public Regions getRegions() {
        Regions fromName;
        synchronized (this) {
            fromName = Regions.fromName(this.region.getName());
        }
        return fromName;
    }

    @Deprecated
    public void setConfiguration(ClientConfiguration clientConfiguration) {
        RequestMetricCollector requestMetricCollector;
        AmazonHttpClient amazonHttpClient = this.client;
        if (amazonHttpClient != null) {
            requestMetricCollector = amazonHttpClient.getRequestMetricCollector();
            amazonHttpClient.shutdown();
        } else {
            requestMetricCollector = null;
        }
        this.clientConfiguration = clientConfiguration;
        this.client = new AmazonHttpClient(clientConfiguration, requestMetricCollector);
    }

    public void shutdown() {
        this.client.shutdown();
    }

    @Deprecated
    public void addRequestHandler(RequestHandler requestHandler) {
        this.requestHandler2s.add(RequestHandler2.adapt(requestHandler));
    }

    public void addRequestHandler(RequestHandler2 requestHandler2) {
        this.requestHandler2s.add(requestHandler2);
    }

    @Deprecated
    public void removeRequestHandler(RequestHandler requestHandler) {
        this.requestHandler2s.remove(RequestHandler2.adapt(requestHandler));
    }

    public void removeRequestHandler(RequestHandler2 requestHandler2) {
        this.requestHandler2s.remove(requestHandler2);
    }

    protected ExecutionContext createExecutionContext(AmazonWebServiceRequest amazonWebServiceRequest) {
        if (isRequestMetricsEnabled(amazonWebServiceRequest) == null) {
            if (isProfilingEnabled() == null) {
                amazonWebServiceRequest = null;
                return new ExecutionContext(this.requestHandler2s, amazonWebServiceRequest, this);
            }
        }
        amazonWebServiceRequest = true;
        return new ExecutionContext(this.requestHandler2s, amazonWebServiceRequest, this);
    }

    protected final ExecutionContext createExecutionContext(Request<?> request) {
        return createExecutionContext(request.getOriginalRequest());
    }

    @Deprecated
    protected final ExecutionContext createExecutionContext() {
        boolean z;
        if (!isRMCEnabledAtClientOrSdkLevel()) {
            if (!isProfilingEnabled()) {
                z = false;
                return new ExecutionContext(this.requestHandler2s, z, this);
            }
        }
        z = true;
        return new ExecutionContext(this.requestHandler2s, z, this);
    }

    @Deprecated
    protected static boolean isProfilingEnabled() {
        return System.getProperty(SDKGlobalConfiguration.PROFILING_SYSTEM_PROPERTY) != null;
    }

    @Deprecated
    protected final boolean isRequestMetricsEnabled(AmazonWebServiceRequest amazonWebServiceRequest) {
        amazonWebServiceRequest = amazonWebServiceRequest.getRequestMetricCollector();
        if (amazonWebServiceRequest == null || amazonWebServiceRequest.isEnabled() == null) {
            return isRMCEnabledAtClientOrSdkLevel();
        }
        return true;
    }

    @Deprecated
    private boolean isRMCEnabledAtClientOrSdkLevel() {
        RequestMetricCollector requestMetricCollector = requestMetricCollector();
        return requestMetricCollector != null && requestMetricCollector.isEnabled();
    }

    public void setTimeOffset(int i) {
        this.timeOffset = i;
    }

    public AmazonWebServiceClient withTimeOffset(int i) {
        setTimeOffset(i);
        return this;
    }

    public int getTimeOffset() {
        return this.timeOffset;
    }

    @Deprecated
    public RequestMetricCollector getRequestMetricsCollector() {
        return this.client.getRequestMetricCollector();
    }

    @Deprecated
    protected RequestMetricCollector requestMetricCollector() {
        RequestMetricCollector requestMetricCollector = this.client.getRequestMetricCollector();
        return requestMetricCollector == null ? AwsSdkMetrics.getRequestMetricCollector() : requestMetricCollector;
    }

    @Deprecated
    protected final RequestMetricCollector findRequestMetricCollector(Request<?> request) {
        request = request.getOriginalRequest().getRequestMetricCollector();
        if (request != null) {
            return request;
        }
        request = getRequestMetricsCollector();
        if (request == null) {
            request = AwsSdkMetrics.getRequestMetricCollector();
        }
        return request;
    }

    @Deprecated
    protected final void endClientExecution(AWSRequestMetrics aWSRequestMetrics, Request<?> request, Response<?> response) {
        endClientExecution(aWSRequestMetrics, request, response, false);
    }

    @Deprecated
    protected final void endClientExecution(AWSRequestMetrics aWSRequestMetrics, Request<?> request, Response<?> response, boolean z) {
        if (request != null) {
            aWSRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            aWSRequestMetrics.getTimingInfo().endTiming();
            findRequestMetricCollector(request).collectMetrics(request, response);
        }
        if (z) {
            aWSRequestMetrics.log();
        }
    }

    @Deprecated
    protected String getServiceAbbreviation() {
        return getServiceNameIntern();
    }

    public String getServiceName() {
        return getServiceNameIntern();
    }

    protected String getServiceNameIntern() {
        if (this.serviceName == null) {
            synchronized (this) {
                if (this.serviceName == null) {
                    this.serviceName = computeServiceName();
                    String str = this.serviceName;
                    return str;
                }
            }
        }
        return this.serviceName;
    }

    public final void setServiceNameIntern(String str) {
        this.serviceName = str;
    }

    private String computeServiceName() {
        String simpleName = Classes.childClassOf(AmazonWebServiceClient.class, this).getSimpleName();
        String serviceName = ServiceNameFactory.getServiceName(simpleName);
        if (serviceName != null) {
            return serviceName;
        }
        int indexOf = simpleName.indexOf("JavaClient");
        if (indexOf == -1) {
            indexOf = simpleName.indexOf("Client");
            if (indexOf == -1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unrecognized suffix for the AWS http client class name ");
                stringBuilder.append(simpleName);
                throw new IllegalStateException(stringBuilder.toString());
            }
        }
        int indexOf2 = simpleName.indexOf(AMAZON);
        if (indexOf2 == -1) {
            indexOf2 = simpleName.indexOf(AWS);
            if (indexOf2 != -1) {
                int i = 3;
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append("Unrecognized prefix for the AWS http client class name ");
                stringBuilder.append(simpleName);
                throw new IllegalStateException(stringBuilder.toString());
            }
        }
        i = 6;
        if (indexOf2 < indexOf) {
            return StringUtils.lowerCase(simpleName.substring(indexOf2 + i, indexOf));
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("Unrecognized AWS http client class name ");
        stringBuilder.append(simpleName);
        throw new IllegalStateException(stringBuilder.toString());
    }

    public final String getSignerRegionOverride() {
        return this.signerRegionOverride;
    }

    public final void setSignerRegionOverride(String str) {
        Signer computeSignerByURI = computeSignerByURI(this.endpoint, str, true);
        synchronized (this) {
            this.signer = computeSignerByURI;
            this.signerRegionOverride = str;
        }
    }
}
