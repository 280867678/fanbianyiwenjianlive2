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

public class AmazonHttpClient {
    private static final String HEADER_SDK_RETRY_INFO = "aws-sdk-retry";
    private static final String HEADER_SDK_TRANSACTION_ID = "aws-sdk-invocation-id";
    private static final String HEADER_USER_AGENT = "User-Agent";
    private static final int HTTP_STATUS_MULTIPLE_CHOICES = 300;
    private static final int HTTP_STATUS_OK = 200;
    private static final int HTTP_STATUS_REQ_TOO_LONG = 413;
    private static final int HTTP_STATUS_SERVICE_UNAVAILABLE = 503;
    private static final int HTTP_STATUS_TEMP_REDIRECT = 307;
    private static final Log REQUEST_LOG = LogFactory.getLog("com.amazonaws.request");
    private static final int TIME_MILLISEC = 1000;
    static final Log log = LogFactory.getLog(AmazonHttpClient.class);
    final ClientConfiguration config;
    final HttpClient httpClient;
    private final HttpRequestFactory requestFactory;
    private final RequestMetricCollector requestMetricCollector;

    @Deprecated
    public ResponseMetadata getResponseMetadataForRequest(AmazonWebServiceRequest amazonWebServiceRequest) {
        return null;
    }

    public AmazonHttpClient(ClientConfiguration clientConfiguration) {
        this(clientConfiguration, new UrlHttpClient(clientConfiguration));
    }

    @Deprecated
    public AmazonHttpClient(ClientConfiguration clientConfiguration, RequestMetricCollector requestMetricCollector2) {
        this(clientConfiguration, new UrlHttpClient(clientConfiguration), requestMetricCollector2);
    }

    public AmazonHttpClient(ClientConfiguration clientConfiguration, HttpClient httpClient2) {
        this.requestFactory = new HttpRequestFactory();
        this.config = clientConfiguration;
        this.httpClient = httpClient2;
        this.requestMetricCollector = null;
    }

    @Deprecated
    public AmazonHttpClient(ClientConfiguration clientConfiguration, HttpClient httpClient2, RequestMetricCollector requestMetricCollector2) {
        this.requestFactory = new HttpRequestFactory();
        this.config = clientConfiguration;
        this.httpClient = httpClient2;
        this.requestMetricCollector = requestMetricCollector2;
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

    /* access modifiers changed from: package-private */
    public void afterError(Request<?> request, Response<?> response, List<RequestHandler2> list, AmazonClientException amazonClientException) {
        for (RequestHandler2 requestHandler2 : list) {
            requestHandler2.afterError(request, response, amazonClientException);
        }
    }

    /* access modifiers changed from: package-private */
    public <T> void afterResponse(Request<?> request, List<RequestHandler2> list, Response<T> response, TimingInfo timingInfo) {
        for (RequestHandler2 requestHandler2 : list) {
            requestHandler2.afterResponse(request, response);
        }
    }

    /* access modifiers changed from: package-private */
    public List<RequestHandler2> requestHandler2s(Request<?> request, ExecutionContext executionContext) {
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

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x022f, code lost:
        r20 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0231, code lost:
        r19 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x030d, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x030e, code lost:
        r24 = r2;
        r20 = r2;
        r9 = "Cannot close the response content.";
        r25 = r20;
        r12 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x031a, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x031b, code lost:
        r20 = r2;
        r9 = "Cannot close the response content.";
        r25 = r20;
        r12 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x0322, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x0323, code lost:
        r9 = "Cannot close the response content.";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x0327, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x0328, code lost:
        r9 = "Cannot close the response content.";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x0330, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x0339, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x033b, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x033c, code lost:
        r9 = "Cannot close the response content.";
        r25 = r20;
        r12 = r6;
        r20 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x0342, code lost:
        r11 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00e1, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00e2, code lost:
        r1 = r0;
        r9 = "Cannot close the response content.";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00e6, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00e7, code lost:
        r9 = "Cannot close the response content.";
        r15 = r11;
        r22 = r12;
        r25 = r20;
        r20 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0140, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01b9, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x01ba, code lost:
        r19 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x022c, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x022e, code lost:
        r0 = e;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x0322 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:35:0x00fa] */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x0327 A[ExcHandler: Error (e java.lang.Error), PHI: r17 
      PHI: (r17v7 boolean) = (r17v1 boolean), (r17v1 boolean), (r17v1 boolean), (r17v1 boolean), (r17v1 boolean), (r17v1 boolean), (r17v1 boolean), (r17v1 boolean), (r17v1 boolean), (r17v1 boolean), (r17v1 boolean), (r17v18 boolean), (r17v1 boolean), (r17v1 boolean), (r17v1 boolean), (r17v1 boolean), (r17v1 boolean), (r17v1 boolean) binds: [B:35:0x00fa, B:36:?, B:56:0x0144, B:57:?, B:61:0x016e, B:62:?, B:83:0x01c3, B:84:?, B:86:0x01d3, B:87:?, B:68:0x0184, B:69:?, B:46:0x012a, B:47:?, B:38:0x0115, B:39:?, B:17:0x00b2, B:18:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:17:0x00b2] */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x0330 A[Catch:{ IOException -> 0x022c, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1, all -> 0x0339 }, ExcHandler: RuntimeException (e java.lang.RuntimeException), Splitter:B:17:0x00b2] */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x034d  */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x03ab  */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x03e5 A[Catch:{ IOException -> 0x03ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x03d7 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00e1 A[ExcHandler: all (r0v94 'th' java.lang.Throwable A[CUSTOM_DECLARE]), PHI: r17 
      PHI: (r17v22 boolean) = (r17v1 boolean), (r17v1 boolean), (r17v1 boolean), (r17v1 boolean), (r17v1 boolean), (r17v18 boolean), (r17v1 boolean), (r17v1 boolean), (r17v1 boolean), (r17v1 boolean), (r17v1 boolean), (r17v1 boolean) binds: [B:83:0x01c3, B:84:?, B:86:0x01d3, B:87:?, B:68:0x0184, B:69:?, B:46:0x012a, B:47:?, B:38:0x0115, B:39:?, B:17:0x00b2, B:18:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:17:0x00b2] */
    public <T> Response<T> executeHelper(Request<?> request, HttpResponseHandler<AmazonWebServiceResponse<T>> httpResponseHandler, HttpResponseHandler<AmazonServiceException> httpResponseHandler2, ExecutionContext executionContext) {
        HttpRequest httpRequest;
        int i;
        long j;
        Throwable th;
        int i2;
        long j2;
        Signer signer;
        HttpResponse httpResponse;
        IOException e;
        AmazonClientException amazonClientException;
        RuntimeException e2;
        Error e3;
        HttpRequest httpRequest2;
        ExecutionContext executionContext2;
        AmazonServiceException handleErrorResponse;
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
        int i3 = 0;
        long j3 = 0;
        AmazonClientException amazonClientException2 = null;
        Signer signer2 = null;
        HttpResponse httpResponse2 = null;
        HttpRequest httpRequest3 = null;
        URI uri = null;
        boolean z = false;
        while (true) {
            httpRequest = httpRequest3;
            i = i3 + 1;
            j = j3;
            awsRequestMetrics.setCounter(AWSRequestMetrics.Field.RequestCount, (long) i);
            if (i > 1) {
                request.setParameters(linkedHashMap);
                request.setHeaders(hashMap);
                request.setContent(content);
            }
            if (uri != null && request.getEndpoint() == null && request.getResourcePath() == null) {
                request.setEndpoint(URI.create(uri.getScheme() + "://" + uri.getAuthority()));
                request.setResourcePath(uri.getPath());
            }
            if (i > 1) {
                try {
                    awsRequestMetrics.startEvent(AWSRequestMetrics.Field.RetryPauseTime);
                    try {
                        j = pauseBeforeNextRetry(request.getOriginalRequest(), amazonClientException2, i, this.config.getRetryPolicy());
                        awsRequestMetrics.endEvent(AWSRequestMetrics.Field.RetryPauseTime);
                        InputStream content2 = request.getContent();
                        if (content2 != null && content2.markSupported()) {
                            content2.reset();
                        }
                    } catch (Throwable th2) {
                        awsRequestMetrics.endEvent(AWSRequestMetrics.Field.RetryPauseTime);
                        throw th2;
                    }
                } catch (IOException e4) {
                    e = e4;
                    signer = signer2;
                } catch (RuntimeException e5) {
                } catch (Error e6) {
                } catch (Throwable th3) {
                }
            }
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            HashMap hashMap2 = hashMap;
            StringBuilder sb = new StringBuilder();
            sb.append(i - 1);
            sb.append("/");
            sb.append(j);
            request.addHeader(HEADER_SDK_RETRY_INFO, sb.toString());
            if (signer2 == null) {
                signer2 = executionContext3.getSignerByURI(request.getEndpoint());
            }
            if (!(signer2 == null || credentials == null)) {
                awsRequestMetrics.startEvent(AWSRequestMetrics.Field.RequestSigningTime);
                try {
                    signer2.sign(request, credentials);
                } finally {
                    awsRequestMetrics.endEvent(AWSRequestMetrics.Field.RequestSigningTime);
                }
            }
            if (REQUEST_LOG.isDebugEnabled()) {
                REQUEST_LOG.debug("Sending Request: " + request.toString());
            }
            HttpRequest createHttpRequest = this.requestFactory.createHttpRequest(request, this.config, executionContext3);
            awsRequestMetrics.startEvent(AWSRequestMetrics.Field.HttpRequestTime);
            try {
                httpResponse2 = this.httpClient.execute(createHttpRequest);
                try {
                    awsRequestMetrics.endEvent(AWSRequestMetrics.Field.HttpRequestTime);
                    if (isRequestSuccessful(httpResponse2)) {
                        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.StatusCode, Integer.valueOf(httpResponse2.getStatusCode()));
                        z = httpResponseHandler.needsConnectionLeftOpen();
                        Response<T> response = new Response<>(handleResponse(request, httpResponseHandler, httpResponse2, executionContext3), httpResponse2);
                        if (!z && httpResponse2 != null) {
                            try {
                                if (httpResponse2.getRawContent() != null) {
                                    httpResponse2.getRawContent().close();
                                }
                            } catch (IOException e7) {
                                log.warn("Cannot close the response content.", e7);
                            }
                        }
                        return response;
                    }
                    if (isTemporaryRedirect(httpResponse2)) {
                        String str = httpResponse2.getHeaders().get(HttpHeader.LOCATION);
                        Log log2 = log;
                        signer = signer2;
                        StringBuilder sb2 = new StringBuilder();
                        executionContext2 = "Cannot close the response content.";
                        try {
                            sb2.append("Redirecting to: ");
                            sb2.append(str);
                            log2.debug(sb2.toString());
                            uri = URI.create(str);
                            request.setEndpoint(null);
                            request.setResourcePath(null);
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.StatusCode, Integer.valueOf(httpResponse2.getStatusCode()));
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.RedirectLocation, str);
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                            httpRequest2 = createHttpRequest;
                            j2 = j;
                            executionContext3 = executionContext2;
                            amazonClientException2 = null;
                            httpResponse = httpResponse2;
                            i2 = i;
                        } catch (IOException e8) {
                            e = e8;
                            httpRequest = createHttpRequest;
                            j2 = j;
                            executionContext3 = executionContext2;
                            httpResponse = httpResponse2;
                            i2 = i;
                            try {
                                if (log.isDebugEnabled()) {
                                }
                                awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                                awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                                awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                                amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i2, this.config.getRetryPolicy())) {
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                httpResponse2 = httpResponse;
                                try {
                                    if (httpResponse2.getRawContent() != null) {
                                    }
                                } catch (IOException e9) {
                                    log.warn(executionContext3, e9);
                                }
                                throw th;
                            }
                        } catch (RuntimeException e10) {
                            e2 = e10;
                            throw ((RuntimeException) handleUnexpectedFailure(e2, awsRequestMetrics));
                        } catch (Error e11) {
                            e3 = e11;
                            executionContext3 = executionContext2;
                            throw ((Error) handleUnexpectedFailure(e3, awsRequestMetrics));
                        } catch (Throwable th5) {
                            th = th5;
                            executionContext3 = executionContext2;
                            if (httpResponse2.getRawContent() != null) {
                            }
                            throw th;
                        }
                    } else {
                        signer = signer2;
                        executionContext2 = "Cannot close the response content.";
                        try {
                            z = httpResponseHandler2.needsConnectionLeftOpen();
                            handleErrorResponse = handleErrorResponse(request, httpResponseHandler2, httpResponse2);
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, handleErrorResponse.getRequestId());
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSErrorCode, handleErrorResponse.getErrorCode());
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.StatusCode, Integer.valueOf(handleErrorResponse.getStatusCode()));
                            httpRequest2 = createHttpRequest;
                            executionContext3 = executionContext2;
                            j2 = j;
                            httpResponse = httpResponse2;
                            i2 = i;
                        } catch (IOException e12) {
                            e = e12;
                            httpRequest2 = createHttpRequest;
                            j2 = j;
                            executionContext3 = executionContext2;
                            httpResponse = httpResponse2;
                            i2 = i;
                            httpRequest = httpRequest2;
                            if (log.isDebugEnabled()) {
                            }
                            awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                            amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                            if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i2, this.config.getRetryPolicy())) {
                            }
                        } catch (RuntimeException e13) {
                            e2 = e13;
                            throw ((RuntimeException) handleUnexpectedFailure(e2, awsRequestMetrics));
                        } catch (Error e14) {
                            e3 = e14;
                            executionContext3 = executionContext2;
                            throw ((Error) handleUnexpectedFailure(e3, awsRequestMetrics));
                        } catch (Throwable th6) {
                            th = th6;
                            executionContext3 = executionContext2;
                            th = th;
                            if (httpResponse2.getRawContent() != null) {
                            }
                            throw th;
                        }
                        try {
                            if (shouldRetry(request.getOriginalRequest(), createHttpRequest.getContent(), handleErrorResponse, i, this.config.getRetryPolicy())) {
                                if (RetryUtils.isClockSkewError(handleErrorResponse)) {
                                    SDKGlobalConfiguration.setGlobalTimeOffset(parseClockSkewOffset(httpResponse, handleErrorResponse));
                                }
                                resetRequestAfterError(request, handleErrorResponse);
                                amazonClientException2 = handleErrorResponse;
                            } else {
                                throw handleErrorResponse;
                            }
                        } catch (IOException e15) {
                            e = e15;
                            httpRequest = httpRequest2;
                            if (log.isDebugEnabled()) {
                            }
                            awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                            awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                            amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                            if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i2, this.config.getRetryPolicy())) {
                            }
                        } catch (RuntimeException e16) {
                            e2 = e16;
                            throw ((RuntimeException) handleUnexpectedFailure(e2, awsRequestMetrics));
                        } catch (Error e17) {
                            e3 = e17;
                            httpResponse2 = httpResponse;
                            throw ((Error) handleUnexpectedFailure(e3, awsRequestMetrics));
                        }
                    }
                    if (!z && httpResponse != null) {
                        try {
                            if (httpResponse.getRawContent() != null) {
                                httpResponse.getRawContent().close();
                            }
                        } catch (IOException e18) {
                            log.warn(executionContext3, e18);
                        }
                    }
                    httpResponse2 = httpResponse;
                    signer2 = signer;
                    httpRequest3 = httpRequest2;
                    j3 = j2;
                    executionContext3 = executionContext;
                    i3 = i2;
                    linkedHashMap = linkedHashMap2;
                    hashMap = hashMap2;
                } catch (IOException e19) {
                    e = e19;
                    httpRequest2 = createHttpRequest;
                    signer = signer2;
                    executionContext3 = "Cannot close the response content.";
                    j2 = j;
                    httpResponse = httpResponse2;
                    i2 = i;
                    httpRequest = httpRequest2;
                    if (log.isDebugEnabled()) {
                        log.debug("Unable to execute HTTP request: " + e.getMessage(), e);
                    }
                    awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                    awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                    awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                    amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                    if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i2, this.config.getRetryPolicy())) {
                        resetRequestAfterError(request, e);
                        if (!z && httpResponse != null) {
                            try {
                                if (httpResponse.getRawContent() != null) {
                                    httpResponse.getRawContent().close();
                                }
                            } catch (IOException e20) {
                                log.warn(executionContext3, e20);
                            }
                        }
                        httpResponse2 = httpResponse;
                        httpRequest3 = httpRequest;
                        signer2 = signer;
                        amazonClientException2 = amazonClientException;
                        j3 = j2;
                        executionContext3 = executionContext;
                        i3 = i2;
                        linkedHashMap = linkedHashMap2;
                        hashMap = hashMap2;
                    } else {
                        throw amazonClientException;
                    }
                } catch (RuntimeException e21) {
                    e2 = e21;
                    throw ((RuntimeException) handleUnexpectedFailure(e2, awsRequestMetrics));
                } catch (Error e22) {
                    e3 = e22;
                    executionContext3 = "Cannot close the response content.";
                    throw ((Error) handleUnexpectedFailure(e3, awsRequestMetrics));
                } catch (Throwable th7) {
                    th = th7;
                    executionContext3 = "Cannot close the response content.";
                    th = th;
                    if (!z && httpResponse2 != null) {
                        if (httpResponse2.getRawContent() != null) {
                            httpResponse2.getRawContent().close();
                        }
                    }
                    throw th;
                }
            } catch (IOException e23) {
                e = e23;
                httpResponse = httpResponse2;
                httpRequest = httpRequest2;
                if (log.isDebugEnabled()) {
                }
                awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
                awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
                awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i2, this.config.getRetryPolicy())) {
                }
            } catch (RuntimeException e24) {
                e2 = e24;
                throw ((RuntimeException) handleUnexpectedFailure(e2, awsRequestMetrics));
            } catch (Error e25) {
                e3 = e25;
                throw ((Error) handleUnexpectedFailure(e3, awsRequestMetrics));
            } catch (Throwable th8) {
                httpRequest2 = createHttpRequest;
                signer = signer2;
                executionContext3 = "Cannot close the response content.";
                j2 = j;
                i2 = i;
                awsRequestMetrics.endEvent(AWSRequestMetrics.Field.HttpRequestTime);
                throw th8;
            }
        }
        signer = signer2;
        executionContext3 = "Cannot close the response content.";
        j2 = j;
        httpResponse = httpResponse2;
        i2 = i;
        if (log.isDebugEnabled()) {
        }
        awsRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, e);
        awsRequestMetrics.addProperty(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
        amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
        if (!shouldRetry(request.getOriginalRequest(), httpRequest.getContent(), amazonClientException, i2, this.config.getRetryPolicy())) {
        }
    }

    private <T extends Throwable> T handleUnexpectedFailure(T t, AWSRequestMetrics aWSRequestMetrics) {
        aWSRequestMetrics.incrementCounter(AWSRequestMetrics.Field.Exception);
        aWSRequestMetrics.addProperty(AWSRequestMetrics.Field.Exception, t);
        return t;
    }

    /* access modifiers changed from: package-private */
    public void resetRequestAfterError(Request<?> request, Exception exc) {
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

    /* access modifiers changed from: package-private */
    public void setUserAgent(Request<?> request) {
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
        String str = httpResponse.getHeaders().get(HttpHeader.LOCATION);
        return statusCode == 307 && str != null && !str.isEmpty();
    }

    private boolean isRequestSuccessful(HttpResponse httpResponse) {
        int statusCode = httpResponse.getStatusCode();
        return statusCode >= 200 && statusCode < 300;
    }

    /* access modifiers changed from: package-private */
    public <T> T handleResponse(Request<?> request, HttpResponseHandler<AmazonWebServiceResponse<T>> httpResponseHandler, HttpResponse httpResponse, ExecutionContext executionContext) throws IOException {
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

    /* access modifiers changed from: package-private */
    public AmazonServiceException handleErrorResponse(Request<?> request, HttpResponseHandler<AmazonServiceException> httpResponseHandler, HttpResponse httpResponse) throws IOException {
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

    /* access modifiers changed from: package-private */
    public int parseClockSkewOffset(HttpResponse httpResponse, AmazonServiceException amazonServiceException) {
        Date date;
        RuntimeException e;
        Date date2 = new Date();
        String str = httpResponse.getHeaders().get("Date");
        String str2 = null;
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    try {
                        date = DateUtils.parseRFC822Date(str);
                        return (int) ((date2.getTime() - date.getTime()) / 1000);
                    } catch (RuntimeException e2) {
                        e = e2;
                        str2 = str;
                    }
                }
            } catch (RuntimeException e3) {
                e = e3;
                Log log2 = log;
                log2.warn("Unable to parse clock skew offset from response: " + str2, e);
                return 0;
            }
        }
        date = DateUtils.parseCompressedISO8601Date(getServerDateFromException(amazonServiceException.getMessage()));
        return (int) ((date2.getTime() - date.getTime()) / 1000);
    }

    /* access modifiers changed from: protected */
    public void finalize() throws Throwable {
        shutdown();
        super.finalize();
    }

    public RequestMetricCollector getRequestMetricCollector() {
        return this.requestMetricCollector;
    }
}
