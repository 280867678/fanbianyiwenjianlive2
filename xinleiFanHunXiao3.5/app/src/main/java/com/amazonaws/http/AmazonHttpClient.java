package com.amazonaws.http;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.Request;
import com.amazonaws.RequestClientOptions;
import com.amazonaws.Response;
import com.amazonaws.ResponseMetadata;
import com.amazonaws.SDKGlobalConfiguration;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.Signer;
import com.amazonaws.handlers.CredentialsRequestHandler;
import com.amazonaws.handlers.RequestHandler2;
import com.amazonaws.internal.CRC32MismatchException;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.RequestMetricCollector;
import com.amazonaws.retry.RetryPolicy;
import com.amazonaws.retry.RetryUtils;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.DateUtils;
import com.amazonaws.util.TimingInfo;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public class AmazonHttpClient {
    private static final String HEADER_SDK_RETRY_INFO = "aws-sdk-retry";
    private static final String HEADER_SDK_TRANSACTION_ID = "aws-sdk-invocation-id";
    private static final String HEADER_USER_AGENT = "User-Agent";
    private static final int HTTP_STATUS_MULTIPLE_CHOICES = 300;
    private static final int HTTP_STATUS_OK = 200;
    private static final int HTTP_STATUS_REQ_TOO_LONG = 413;
    private static final int HTTP_STATUS_SERVICE_UNAVAILABLE = 503;
    private static final int HTTP_STATUS_TEMP_REDIRECT = 307;
    private static final int TIME_MILLISEC = 1000;
    final ClientConfiguration config;
    final HttpClient httpClient;
    private final HttpRequestFactory requestFactory;
    private final RequestMetricCollector requestMetricCollector;
    private static final Log REQUEST_LOG = LogFactory.getLog("com.amazonaws.request");
    static final Log log = LogFactory.getLog(AmazonHttpClient.class);

    @Deprecated
    public ResponseMetadata getResponseMetadataForRequest(AmazonWebServiceRequest amazonWebServiceRequest) {
        return null;
    }

    public AmazonHttpClient(ClientConfiguration clientConfiguration) {
        this(clientConfiguration, new UrlHttpClient(clientConfiguration));
    }

    @Deprecated
    public AmazonHttpClient(ClientConfiguration clientConfiguration, RequestMetricCollector requestMetricCollector) {
        this(clientConfiguration, new UrlHttpClient(clientConfiguration), requestMetricCollector);
    }

    public AmazonHttpClient(ClientConfiguration clientConfiguration, HttpClient httpClient) {
        this.requestFactory = new HttpRequestFactory();
        this.config = clientConfiguration;
        this.httpClient = httpClient;
        this.requestMetricCollector = null;
    }

    @Deprecated
    public AmazonHttpClient(ClientConfiguration clientConfiguration, HttpClient httpClient, RequestMetricCollector requestMetricCollector) {
        this.requestFactory = new HttpRequestFactory();
        this.config = clientConfiguration;
        this.httpClient = httpClient;
        this.requestMetricCollector = requestMetricCollector;
    }

    public <T> Response<T> execute(Request<?> request, HttpResponseHandler<AmazonWebServiceResponse<T>> httpResponseHandler, HttpResponseHandler<AmazonServiceException> httpResponseHandler2, ExecutionContext executionContext) {
        if (executionContext != null) {
            List<RequestHandler2> requestHandler2s = requestHandler2s(request, executionContext);
            AWSRequestMetrics awsRequestMetrics = executionContext.getAwsRequestMetrics();
            Response<T> response = null;
            try {
                response = executeHelper(request, httpResponseHandler, httpResponseHandler2, executionContext);
                afterResponse(request, requestHandler2s, response, awsRequestMetrics.getTimingInfo().endTiming());
                return response;
            } catch (AmazonClientException e) {
                afterError(request, response, requestHandler2s, e);
                throw e;
            }
        } else {
            throw new AmazonClientException("Internal SDK Error: No execution context parameter specified.");
        }
    }

    void afterError(Request<?> request, Response<?> response, List<RequestHandler2> list, AmazonClientException amazonClientException) {
        for (RequestHandler2 requestHandler2 : list) {
            requestHandler2.afterError(request, response, amazonClientException);
        }
    }

    <T> void afterResponse(Request<?> request, List<RequestHandler2> list, Response<T> response, TimingInfo timingInfo) {
        for (RequestHandler2 requestHandler2 : list) {
            requestHandler2.afterResponse(request, response);
        }
    }

    List<RequestHandler2> requestHandler2s(Request<?> request, ExecutionContext executionContext) {
        List<RequestHandler2> requestHandler2s = executionContext.getRequestHandler2s();
        if (requestHandler2s == null) {
            return Collections.emptyList();
        }
        for (RequestHandler2 requestHandler2 : requestHandler2s) {
            if (requestHandler2 instanceof CredentialsRequestHandler) {
                ((CredentialsRequestHandler) requestHandler2).setCredentials(executionContext.getCredentials());
            }
            requestHandler2.beforeRequest(request);
        }
        return requestHandler2s;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x034d A[Catch: all -> 0x03d8, TRY_ENTER, TryCatch #36 {all -> 0x03d8, blocks: (B:92:0x0281, B:94:0x0287, B:96:0x028d, B:97:0x0294, B:107:0x02bb, B:160:0x0343, B:163:0x034d, B:164:0x0365, B:166:0x03ab, B:176:0x03d7), top: B:216:0x0281 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03ab A[Catch: all -> 0x03d8, TRY_LEAVE, TryCatch #36 {all -> 0x03d8, blocks: (B:92:0x0281, B:94:0x0287, B:96:0x028d, B:97:0x0294, B:107:0x02bb, B:160:0x0343, B:163:0x034d, B:164:0x0365, B:166:0x03ab, B:176:0x03d7), top: B:216:0x0281 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03dd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03e5 A[Catch: IOException -> 0x03ed, TRY_LEAVE, TryCatch #7 {IOException -> 0x03ed, blocks: (B:181:0x03df, B:183:0x03e5), top: B:194:0x03df }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03d7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    <T> Response<T> executeHelper(Request<?> request, HttpResponseHandler<AmazonWebServiceResponse<T>> httpResponseHandler, HttpResponseHandler<AmazonServiceException> httpResponseHandler2, ExecutionContext executionContext) {
        Throwable th;
        AmazonClientException amazonClientException;
        HttpRequest createHttpRequest;
        String str;
        Log log2;
        StringBuilder sb;
        ExecutionContext executionContext2;
        ExecutionContext executionContext3 = executionContext;
        AWSRequestMetrics awsRequestMetrics = executionContext.getAwsRequestMetrics();
        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.ServiceName, request.getServiceName());
        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.ServiceEndpoint, request.getEndpoint());
        setUserAgent(request);
        request.addHeader(HEADER_SDK_TRANSACTION_ID, UUID.randomUUID().toString());
        LinkedHashMap linkedHashMap = new LinkedHashMap(request.getParameters());
        HashMap hashMap = new HashMap(request.getHeaders());
        InputStream content = request.getContent();
        if (content != null && content.markSupported()) {
            content.mark(-1);
        }
        AWSCredentials credentials = executionContext.getCredentials();
        int i = 0;
        long j = 0;
        AmazonClientException amazonClientException2 = null;
        Signer signer = null;
        HttpResponse httpResponse = null;
        HttpRequest httpRequest = null;
        URI uri = null;
        boolean z = false;
        while (true) {
            int i2 = i + 1;
            awsRequestMetrics.setCounter(AWSRequestMetrics.Field.RequestCount, i2);
            if (i2 > 1) {
                request.setParameters(linkedHashMap);
                request.setHeaders(hashMap);
                request.setContent(content);
            }
            if (uri != null && request.getEndpoint() == null && request.getResourcePath() == null) {
                request.setEndpoint(URI.create(uri.getScheme() + "://" + uri.getAuthority()));
                request.setResourcePath(uri.getPath());
            }
            try {
                if (i2 > 1) {
                    try {
                        try {
                            try {
                                awsRequestMetrics.startEvent(AWSRequestMetrics.Field.RetryPauseTime);
                                try {
                                    j = pauseBeforeNextRetry(request.getOriginalRequest(), amazonClientException2, i2, this.config.getRetryPolicy());
                                    awsRequestMetrics.endEvent(AWSRequestMetrics.Field.RetryPauseTime);
                                    InputStream content2 = request.getContent();
                                    if (content2 != null && content2.markSupported()) {
                                        content2.reset();
                                    }
                                } catch (Throwable th2) {
                                    awsRequestMetrics.endEvent(AWSRequestMetrics.Field.RetryPauseTime);
                                    throw th2;
                                    break;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                executionContext3 = "Cannot close the response content.";
                                if (!z && httpResponse != null) {
                                    try {
                                        if (httpResponse.getRawContent() != null) {
                                            httpResponse.getRawContent().close();
                                        }
                                    } catch (IOException e) {
                                        log.warn(executionContext3, e);
                                    }
                                }
                                throw th;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            executionContext3 = "Cannot close the response content.";
                            linkedHashMap = linkedHashMap;
                            hashMap = hashMap;
                            j = j;
                            signer = signer;
                            i = i2;
                            if (log.isDebugEnabled()) {
                            }
                            awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                            amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                            if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i, this.config.getRetryPolicy())) {
                            }
                        }
                    } catch (Error e3) {
                        e = e3;
                        throw ((Error) handleUnexpectedFailure(e, awsRequestMetrics));
                    } catch (RuntimeException e4) {
                        e = e4;
                        throw ((RuntimeException) handleUnexpectedFailure(e, awsRequestMetrics));
                    }
                }
                linkedHashMap = linkedHashMap;
                hashMap = hashMap;
                try {
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(i2 - 1);
                        sb2.append("/");
                        sb2.append(j);
                        request.addHeader(HEADER_SDK_RETRY_INFO, sb2.toString());
                        if (signer == null) {
                            try {
                                signer = executionContext3.getSignerByURI(request.getEndpoint());
                            } catch (IOException e5) {
                                e = e5;
                                signer = signer;
                                executionContext3 = "Cannot close the response content.";
                                j = j;
                                i = i2;
                                if (log.isDebugEnabled()) {
                                }
                                awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                                awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                                awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                                amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i, this.config.getRetryPolicy())) {
                                }
                            }
                        }
                        if (!(signer == null || credentials == null)) {
                            try {
                                awsRequestMetrics.startEvent(AWSRequestMetrics.Field.RequestSigningTime);
                                try {
                                    signer.sign(request, credentials);
                                    awsRequestMetrics.endEvent(AWSRequestMetrics.Field.RequestSigningTime);
                                } catch (Throwable th4) {
                                    awsRequestMetrics.endEvent(AWSRequestMetrics.Field.RequestSigningTime);
                                    throw th4;
                                    break;
                                }
                            } catch (IOException e6) {
                                e = e6;
                                signer = signer;
                                executionContext3 = "Cannot close the response content.";
                                j = j;
                                i = i2;
                                if (log.isDebugEnabled()) {
                                }
                                awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                                awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                                awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                                amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i, this.config.getRetryPolicy())) {
                                }
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        executionContext3 = "Cannot close the response content.";
                    }
                } catch (IOException e7) {
                    e = e7;
                    executionContext3 = "Cannot close the response content.";
                    j = j;
                    i = i2;
                    signer = signer;
                }
                try {
                    if (REQUEST_LOG.isDebugEnabled()) {
                        Log log3 = REQUEST_LOG;
                        log3.debug("Sending Request: " + request.toString());
                    }
                    createHttpRequest = this.requestFactory.createHttpRequest(request, this.config, executionContext3);
                    try {
                        awsRequestMetrics.startEvent(AWSRequestMetrics.Field.HttpRequestTime);
                        try {
                            httpResponse = this.httpClient.execute(createHttpRequest);
                            try {
                                awsRequestMetrics.endEvent(AWSRequestMetrics.Field.HttpRequestTime);
                            } catch (IOException e8) {
                                e = e8;
                                httpRequest = createHttpRequest;
                                signer = signer;
                                executionContext3 = "Cannot close the response content.";
                                j = j;
                            } catch (Error e9) {
                                e = e9;
                            } catch (RuntimeException e10) {
                                e = e10;
                            } catch (Throwable th6) {
                                th = th6;
                                executionContext3 = "Cannot close the response content.";
                            }
                        } catch (Throwable th7) {
                            httpRequest = createHttpRequest;
                            signer = signer;
                            executionContext3 = "Cannot close the response content.";
                            j = j;
                            i = i2;
                            try {
                                awsRequestMetrics.endEvent(AWSRequestMetrics.Field.HttpRequestTime);
                                throw th7;
                                break;
                            } catch (IOException e11) {
                                e = e11;
                                httpResponse = httpResponse;
                                if (log.isDebugEnabled()) {
                                }
                                awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                                awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                                awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                                amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i, this.config.getRetryPolicy())) {
                                }
                            } catch (Error e12) {
                                e = e12;
                                throw ((Error) handleUnexpectedFailure(e, awsRequestMetrics));
                            } catch (RuntimeException e13) {
                                e = e13;
                                throw ((RuntimeException) handleUnexpectedFailure(e, awsRequestMetrics));
                            }
                        }
                    } catch (IOException e14) {
                        e = e14;
                        httpRequest = createHttpRequest;
                        signer = signer;
                        executionContext3 = "Cannot close the response content.";
                        j = j;
                        i = i2;
                    }
                } catch (IOException e15) {
                    e = e15;
                    signer = signer;
                    executionContext3 = "Cannot close the response content.";
                    j = j;
                    i = i2;
                    httpResponse = httpResponse;
                    if (log.isDebugEnabled()) {
                    }
                    awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                    awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                    awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                    amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                    if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i, this.config.getRetryPolicy())) {
                    }
                }
                if (isRequestSuccessful(httpResponse)) {
                    try {
                        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.StatusCode, Integer.valueOf(httpResponse.getStatusCode()));
                        z = httpResponseHandler.needsConnectionLeftOpen();
                        Response<T> response = new Response<>(handleResponse(request, httpResponseHandler, httpResponse, executionContext3), httpResponse);
                        if (!z && httpResponse != null) {
                            try {
                                if (httpResponse.getRawContent() != null) {
                                    httpResponse.getRawContent().close();
                                }
                            } catch (IOException e16) {
                                log.warn("Cannot close the response content.", e16);
                            }
                        }
                        return response;
                    } catch (IOException e17) {
                        e = e17;
                        httpRequest = createHttpRequest;
                        signer = signer;
                        executionContext3 = "Cannot close the response content.";
                        j = j;
                        i = i2;
                        if (log.isDebugEnabled()) {
                            Log log4 = log;
                            log4.debug("Unable to execute HTTP request: " + e.getMessage(), e);
                        }
                        awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                        amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                        if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i, this.config.getRetryPolicy())) {
                            resetRequestAfterError(request, e);
                            if (!z && httpResponse != null) {
                                try {
                                    if (httpResponse.getRawContent() != null) {
                                        httpResponse.getRawContent().close();
                                    }
                                } catch (IOException e18) {
                                    log.warn(executionContext3, e18);
                                }
                            }
                            httpResponse = httpResponse;
                            httpRequest = httpRequest;
                            amazonClientException2 = amazonClientException;
                            executionContext3 = executionContext;
                        } else {
                            throw amazonClientException;
                        }
                    }
                } else {
                    if (isTemporaryRedirect(httpResponse)) {
                        try {
                            str = httpResponse.getHeaders().get("Location");
                            log2 = log;
                            signer = signer;
                        } catch (IOException e19) {
                            e = e19;
                            signer = signer;
                        }
                        try {
                            sb = new StringBuilder();
                            executionContext2 = "Cannot close the response content.";
                        } catch (IOException e20) {
                            e = e20;
                            httpRequest = createHttpRequest;
                            executionContext3 = "Cannot close the response content.";
                            j = j;
                            i = i2;
                            if (log.isDebugEnabled()) {
                            }
                            awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                            amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                            if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i, this.config.getRetryPolicy())) {
                            }
                        }
                        try {
                            sb.append("Redirecting to: ");
                            sb.append(str);
                            log2.debug(sb.toString());
                            uri = URI.create(str);
                            request.setEndpoint(null);
                            request.setResourcePath(null);
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.StatusCode, Integer.valueOf(httpResponse.getStatusCode()));
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.RedirectLocation, str);
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                            httpRequest = createHttpRequest;
                            j = j;
                            executionContext3 = executionContext2;
                            amazonClientException2 = null;
                            httpResponse = httpResponse;
                            i = i2;
                        } catch (IOException e21) {
                            e = e21;
                            httpRequest = createHttpRequest;
                            j = j;
                            executionContext3 = executionContext2;
                            i = i2;
                            if (log.isDebugEnabled()) {
                            }
                            awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                            amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                            if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i, this.config.getRetryPolicy())) {
                            }
                        } catch (Error e22) {
                            e = e22;
                            throw ((Error) handleUnexpectedFailure(e, awsRequestMetrics));
                        } catch (RuntimeException e23) {
                            e = e23;
                            throw ((RuntimeException) handleUnexpectedFailure(e, awsRequestMetrics));
                        } catch (Throwable th8) {
                            th = th8;
                            executionContext3 = executionContext2;
                            if (!z) {
                            }
                            throw th;
                        }
                    } else {
                        signer = signer;
                        executionContext2 = "Cannot close the response content.";
                        try {
                            z = httpResponseHandler2.needsConnectionLeftOpen();
                            AmazonServiceException handleErrorResponse = handleErrorResponse(request, httpResponseHandler2, httpResponse);
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, handleErrorResponse.getRequestId());
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSErrorCode, handleErrorResponse.getErrorCode());
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.StatusCode, Integer.valueOf(handleErrorResponse.getStatusCode()));
                            httpRequest = createHttpRequest;
                            executionContext3 = executionContext2;
                            j = j;
                            httpResponse = httpResponse;
                            i = i2;
                            try {
                                try {
                                    if (!shouldRetry(request.getOriginalRequest(), createHttpRequest.getContent(), handleErrorResponse, i2, this.config.getRetryPolicy())) {
                                        throw handleErrorResponse;
                                        break;
                                    }
                                    if (RetryUtils.isClockSkewError(handleErrorResponse)) {
                                        SDKGlobalConfiguration.setGlobalTimeOffset(parseClockSkewOffset(httpResponse, handleErrorResponse));
                                    }
                                    resetRequestAfterError(request, handleErrorResponse);
                                    amazonClientException2 = handleErrorResponse;
                                } catch (Throwable th9) {
                                    th = th9;
                                    httpResponse = httpResponse;
                                    if (!z) {
                                        if (httpResponse.getRawContent() != null) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (IOException e24) {
                                e = e24;
                                if (log.isDebugEnabled()) {
                                }
                                awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                                awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                                awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                                amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i, this.config.getRetryPolicy())) {
                                }
                            } catch (Error e25) {
                                e = e25;
                                throw ((Error) handleUnexpectedFailure(e, awsRequestMetrics));
                            } catch (RuntimeException e26) {
                                e = e26;
                                throw ((RuntimeException) handleUnexpectedFailure(e, awsRequestMetrics));
                            }
                        } catch (IOException e27) {
                            e = e27;
                            httpRequest = createHttpRequest;
                            j = j;
                            executionContext3 = executionContext2;
                            httpResponse = httpResponse;
                            i = i2;
                            if (log.isDebugEnabled()) {
                            }
                            awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                            amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                            if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i, this.config.getRetryPolicy())) {
                            }
                        } catch (Error e28) {
                            e = e28;
                            throw ((Error) handleUnexpectedFailure(e, awsRequestMetrics));
                        } catch (RuntimeException e29) {
                            e = e29;
                            throw ((RuntimeException) handleUnexpectedFailure(e, awsRequestMetrics));
                        } catch (Throwable th10) {
                            th = th10;
                            executionContext3 = executionContext2;
                            if (!z) {
                            }
                            throw th;
                        }
                    }
                    if (!z && httpResponse != null) {
                        try {
                            if (httpResponse.getRawContent() != null) {
                                httpResponse.getRawContent().close();
                            }
                        } catch (IOException e30) {
                            log.warn(executionContext3, e30);
                        }
                    }
                    httpResponse = httpResponse;
                    executionContext3 = executionContext;
                }
            } catch (Throwable th11) {
                th = th11;
            }
        }
    }

    private <T extends Throwable> T handleUnexpectedFailure(T t, AWSRequestMetrics aWSRequestMetrics) {
        aWSRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
        aWSRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, t);
        return t;
    }

    void resetRequestAfterError(Request<?> request, Exception exc) {
        if (request.getContent() != null) {
            if (request.getContent().markSupported()) {
                try {
                    request.getContent().reset();
                } catch (IOException unused) {
                    throw new AmazonClientException("Encountered an exception and couldn't reset the stream to retry", exc);
                }
            } else {
                throw new AmazonClientException("Encountered an exception and stream is not resettable", exc);
            }
        }
    }

    void setUserAgent(Request<?> request) {
        RequestClientOptions requestClientOptions;
        String clientMarker;
        String str = ClientConfiguration.DEFAULT_USER_AGENT;
        AmazonWebServiceRequest originalRequest = request.getOriginalRequest();
        if (!(originalRequest == null || (requestClientOptions = originalRequest.getRequestClientOptions()) == null || (clientMarker = requestClientOptions.getClientMarker(RequestClientOptions.Marker.USER_AGENT)) == null)) {
            str = createUserAgentString(str, clientMarker);
        }
        if (!ClientConfiguration.DEFAULT_USER_AGENT.equals(this.config.getUserAgent())) {
            str = createUserAgentString(str, this.config.getUserAgent());
        }
        request.addHeader("User-Agent", str);
    }

    static String createUserAgentString(String str, String str2) {
        if (str.contains(str2)) {
            return str;
        }
        return str.trim() + ConstantUtils.PLACEHOLDER_STR_ONE + str2.trim();
    }

    public void shutdown() {
        this.httpClient.shutdown();
    }

    private boolean shouldRetry(AmazonWebServiceRequest amazonWebServiceRequest, InputStream inputStream, AmazonClientException amazonClientException, int i, RetryPolicy retryPolicy) {
        int i2 = i - 1;
        int maxErrorRetry = this.config.getMaxErrorRetry();
        if (maxErrorRetry < 0 || !retryPolicy.isMaxErrorRetryInClientConfigHonored()) {
            maxErrorRetry = retryPolicy.getMaxErrorRetry();
        }
        if (i2 >= maxErrorRetry) {
            return false;
        }
        if (inputStream == null || inputStream.markSupported()) {
            return retryPolicy.getRetryCondition().shouldRetry(amazonWebServiceRequest, amazonClientException, i2);
        }
        if (log.isDebugEnabled()) {
            log.debug("Content not repeatable");
        }
        return false;
    }

    private static boolean isTemporaryRedirect(HttpResponse httpResponse) {
        int statusCode = httpResponse.getStatusCode();
        String str = httpResponse.getHeaders().get("Location");
        return statusCode == 307 && str != null && !str.isEmpty();
    }

    private boolean isRequestSuccessful(HttpResponse httpResponse) {
        int statusCode = httpResponse.getStatusCode();
        return statusCode >= 200 && statusCode < 300;
    }

    <T> T handleResponse(Request<?> request, HttpResponseHandler<AmazonWebServiceResponse<T>> httpResponseHandler, HttpResponse httpResponse, ExecutionContext executionContext) throws IOException {
        try {
            AWSRequestMetrics awsRequestMetrics = executionContext.getAwsRequestMetrics();
            awsRequestMetrics.startEvent(AWSRequestMetrics.Field.ResponseProcessingTime);
            try {
                AmazonWebServiceResponse<T> handle = httpResponseHandler.handle(httpResponse);
                if (handle != null) {
                    if (REQUEST_LOG.isDebugEnabled()) {
                        Log log2 = REQUEST_LOG;
                        log2.debug("Received successful response: " + httpResponse.getStatusCode() + ", AWS Request ID: " + handle.getRequestId());
                    }
                    awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, handle.getRequestId());
                    return handle.getResult();
                }
                throw new RuntimeException("Unable to unmarshall response metadata. Response Code: " + httpResponse.getStatusCode() + ", Response Text: " + httpResponse.getStatusText());
            } finally {
                awsRequestMetrics.endEvent(AWSRequestMetrics.Field.ResponseProcessingTime);
            }
        } catch (CRC32MismatchException e) {
            throw e;
        } catch (IOException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new AmazonClientException("Unable to unmarshall response (" + e3.getMessage() + "). Response Code: " + httpResponse.getStatusCode() + ", Response Text: " + httpResponse.getStatusText(), e3);
        }
    }

    AmazonServiceException handleErrorResponse(Request<?> request, HttpResponseHandler<AmazonServiceException> httpResponseHandler, HttpResponse httpResponse) throws IOException {
        AmazonServiceException amazonServiceException;
        int statusCode = httpResponse.getStatusCode();
        try {
            amazonServiceException = httpResponseHandler.handle(httpResponse);
            Log log2 = REQUEST_LOG;
            log2.debug("Received error response: " + amazonServiceException.toString());
        } catch (Exception e) {
            if (statusCode == 413) {
                amazonServiceException = new AmazonServiceException("Request entity too large");
                amazonServiceException.setServiceName(request.getServiceName());
                amazonServiceException.setStatusCode(413);
                amazonServiceException.setErrorType(AmazonServiceException.ErrorType.Client);
                amazonServiceException.setErrorCode("Request entity too large");
            } else if (statusCode == 503 && "Service Unavailable".equalsIgnoreCase(httpResponse.getStatusText())) {
                amazonServiceException = new AmazonServiceException("Service unavailable");
                amazonServiceException.setServiceName(request.getServiceName());
                amazonServiceException.setStatusCode(503);
                amazonServiceException.setErrorType(AmazonServiceException.ErrorType.Service);
                amazonServiceException.setErrorCode("Service unavailable");
            } else if (e instanceof IOException) {
                throw ((IOException) e);
            } else {
                throw new AmazonClientException("Unable to unmarshall error response (" + e.getMessage() + "). Response Code: " + statusCode + ", Response Text: " + httpResponse.getStatusText() + ", Response Headers: " + httpResponse.getHeaders(), e);
            }
        }
        amazonServiceException.setStatusCode(statusCode);
        amazonServiceException.setServiceName(request.getServiceName());
        amazonServiceException.fillInStackTrace();
        return amazonServiceException;
    }

    private long pauseBeforeNextRetry(AmazonWebServiceRequest amazonWebServiceRequest, AmazonClientException amazonClientException, int i, RetryPolicy retryPolicy) {
        int i2 = (i - 1) - 1;
        long delayBeforeNextRetry = retryPolicy.getBackoffStrategy().delayBeforeNextRetry(amazonWebServiceRequest, amazonClientException, i2);
        if (log.isDebugEnabled()) {
            log.debug("Retriable error detected, will retry in " + delayBeforeNextRetry + "ms, attempt number: " + i2);
        }
        try {
            Thread.sleep(delayBeforeNextRetry);
            return delayBeforeNextRetry;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new AmazonClientException(e.getMessage(), e);
        }
    }

    private String getServerDateFromException(String str) {
        int i;
        int indexOf = str.indexOf("(");
        if (str.contains(" + 15")) {
            i = str.indexOf(" + 15");
        } else {
            i = str.indexOf(" - 15");
        }
        return str.substring(indexOf + 1, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String] */
    int parseClockSkewOffset(HttpResponse httpResponse, AmazonServiceException amazonServiceException) {
        RuntimeException e;
        Date parseRFC822Date;
        Date date = new Date();
        String str = httpResponse.getHeaders().get("Date");
        str = 0;
        try {
            if (str != 0) {
                try {
                    if (!str.isEmpty()) {
                        parseRFC822Date = DateUtils.parseRFC822Date(str);
                        str = (int) ((date.getTime() - parseRFC822Date.getTime()) / 1000);
                        return str;
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    Log log2 = log;
                    log2.warn("Unable to parse clock skew offset from response: " + str, e);
                    return 0;
                }
            }
            parseRFC822Date = DateUtils.parseCompressedISO8601Date(getServerDateFromException(amazonServiceException.getMessage()));
            str = (int) ((date.getTime() - parseRFC822Date.getTime()) / 1000);
            return str;
        } catch (RuntimeException e3) {
            e = e3;
        }
    }

    protected void finalize() throws Throwable {
        shutdown();
        super.finalize();
    }

    public RequestMetricCollector getRequestMetricCollector() {
        return this.requestMetricCollector;
    }
}
