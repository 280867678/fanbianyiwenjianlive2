package com.amazonaws.http;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonServiceException.ErrorType;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.Request;
import com.amazonaws.RequestClientOptions;
import com.amazonaws.RequestClientOptions.Marker;
import com.amazonaws.Response;
import com.amazonaws.ResponseMetadata;
import com.amazonaws.handlers.CredentialsRequestHandler;
import com.amazonaws.handlers.RequestHandler2;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.RequestMetricCollector;
import com.amazonaws.retry.RetryPolicy;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.AWSRequestMetrics$Field;
import com.amazonaws.util.DateUtils;
import com.amazonaws.util.TimingInfo;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Date;
import java.util.List;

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
            List requestHandler2s = requestHandler2s(request, executionContext);
            AWSRequestMetrics awsRequestMetrics = executionContext.getAwsRequestMetrics();
            Response response = null;
            try {
                response = executeHelper(request, httpResponseHandler, httpResponseHandler2, executionContext);
                afterResponse(request, requestHandler2s, response, awsRequestMetrics.getTimingInfo().endTiming());
                return response;
            } catch (HttpResponseHandler<AmazonWebServiceResponse<T>> httpResponseHandler3) {
                afterError(request, response, requestHandler2s, httpResponseHandler3);
                throw httpResponseHandler3;
            }
        }
        throw new AmazonClientException("Internal SDK Error: No execution context parameter specified.");
    }

    void afterError(Request<?> request, Response<?> response, List<RequestHandler2> list, AmazonClientException amazonClientException) {
        for (RequestHandler2 afterError : list) {
            afterError.afterError(request, response, amazonClientException);
        }
    }

    <T> void afterResponse(Request<?> request, List<RequestHandler2> list, Response<T> response, TimingInfo timingInfo) {
        for (RequestHandler2 afterResponse : list) {
            afterResponse.afterResponse(request, response);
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

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    <T> com.amazonaws.Response<T> executeHelper(com.amazonaws.Request<?> r28, com.amazonaws.http.HttpResponseHandler<com.amazonaws.AmazonWebServiceResponse<T>> r29, com.amazonaws.http.HttpResponseHandler<com.amazonaws.AmazonServiceException> r30, com.amazonaws.http.ExecutionContext r31) {
        /*
        r27 = this;
        r7 = r27;
        r8 = r28;
        r9 = r31;
        r10 = r31.getAwsRequestMetrics();
        r0 = com.amazonaws.util.AWSRequestMetrics$Field.ServiceName;
        r1 = r28.getServiceName();
        r10.addProperty(r0, r1);
        r0 = com.amazonaws.util.AWSRequestMetrics$Field.ServiceEndpoint;
        r1 = r28.getEndpoint();
        r10.addProperty(r0, r1);
        r27.setUserAgent(r28);
        r0 = java.util.UUID.randomUUID();
        r0 = r0.toString();
        r1 = "aws-sdk-invocation-id";
        r8.addHeader(r1, r0);
        r11 = new java.util.LinkedHashMap;
        r0 = r28.getParameters();
        r11.<init>(r0);
        r12 = new java.util.HashMap;
        r0 = r28.getHeaders();
        r12.<init>(r0);
        r13 = r28.getContent();
        if (r13 == 0) goto L_0x004e;
    L_0x0044:
        r0 = r13.markSupported();
        if (r0 == 0) goto L_0x004e;
    L_0x004a:
        r0 = -1;
        r13.mark(r0);
    L_0x004e:
        r14 = r31.getCredentials();
        r0 = 0;
        r1 = 0;
        r3 = r1;
        r1 = 0;
        r2 = 0;
        r5 = 0;
        r6 = 0;
        r16 = 0;
        r17 = 0;
    L_0x005e:
        r15 = 1;
        r19 = r6;
        r6 = r0 + 1;
        r0 = com.amazonaws.util.AWSRequestMetrics$Field.RequestCount;
        r20 = r3;
        r3 = (long) r6;
        r10.setCounter(r0, r3);
        if (r6 <= r15) goto L_0x0076;
    L_0x006d:
        r8.setParameters(r11);
        r8.setHeaders(r12);
        r8.setContent(r13);
    L_0x0076:
        if (r16 == 0) goto L_0x00ae;
    L_0x0078:
        r0 = r28.getEndpoint();
        if (r0 != 0) goto L_0x00ae;
    L_0x007e:
        r0 = r28.getResourcePath();
        if (r0 != 0) goto L_0x00ae;
    L_0x0084:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r3 = r16.getScheme();
        r0.append(r3);
        r3 = "://";
        r0.append(r3);
        r3 = r16.getAuthority();
        r0.append(r3);
        r0 = r0.toString();
        r0 = java.net.URI.create(r0);
        r8.setEndpoint(r0);
        r0 = r16.getPath();
        r8.setResourcePath(r0);
    L_0x00ae:
        r4 = "Cannot close the response content.";
        if (r6 <= r15) goto L_0x00f3;
    L_0x00b2:
        r0 = com.amazonaws.util.AWSRequestMetrics$Field.RetryPauseTime;	 Catch:{ IOException -> 0x00e6, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r10.startEvent(r0);	 Catch:{ IOException -> 0x00e6, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r0 = r28.getOriginalRequest();	 Catch:{ all -> 0x00da }
        r3 = r7.config;	 Catch:{ all -> 0x00da }
        r3 = r3.getRetryPolicy();	 Catch:{ all -> 0x00da }
        r20 = r7.pauseBeforeNextRetry(r0, r1, r6, r3);	 Catch:{ all -> 0x00da }
        r0 = com.amazonaws.util.AWSRequestMetrics$Field.RetryPauseTime;	 Catch:{ IOException -> 0x00e6, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r10.endEvent(r0);	 Catch:{ IOException -> 0x00e6, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r0 = r28.getContent();	 Catch:{ IOException -> 0x00e6, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        if (r0 == 0) goto L_0x00f3;
    L_0x00d0:
        r1 = r0.markSupported();	 Catch:{ IOException -> 0x00e6, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        if (r1 == 0) goto L_0x00f3;
    L_0x00d6:
        r0.reset();	 Catch:{ IOException -> 0x00e6, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        goto L_0x00f3;
    L_0x00da:
        r0 = move-exception;
        r1 = com.amazonaws.util.AWSRequestMetrics$Field.RetryPauseTime;	 Catch:{ IOException -> 0x00e6, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r10.endEvent(r1);	 Catch:{ IOException -> 0x00e6, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        throw r0;	 Catch:{ IOException -> 0x00e6, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
    L_0x00e1:
        r0 = move-exception;
        r1 = r0;
        r9 = r4;
        goto L_0x03db;
    L_0x00e6:
        r0 = move-exception;
        r9 = r4;
        r15 = r11;
        r22 = r12;
        r25 = r20;
        r20 = r2;
    L_0x00ef:
        r11 = r5;
        r12 = r6;
        goto L_0x0343;
    L_0x00f3:
        r15 = r11;
        r22 = r12;
        r11 = r20;
        r0 = "aws-sdk-retry";
        r1 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x033b, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x0322 }
        r1.<init>();	 Catch:{ IOException -> 0x033b, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x0322 }
        r3 = r6 + -1;
        r1.append(r3);	 Catch:{ IOException -> 0x033b, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x0322 }
        r3 = "/";
        r1.append(r3);	 Catch:{ IOException -> 0x033b, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x0322 }
        r1.append(r11);	 Catch:{ IOException -> 0x033b, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x0322 }
        r1 = r1.toString();	 Catch:{ IOException -> 0x033b, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x0322 }
        r8.addHeader(r0, r1);	 Catch:{ IOException -> 0x033b, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x0322 }
        if (r2 != 0) goto L_0x0125;
    L_0x0115:
        r0 = r28.getEndpoint();	 Catch:{ IOException -> 0x011e, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r2 = r9.getSignerByURI(r0);	 Catch:{ IOException -> 0x011e, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        goto L_0x0125;
    L_0x011e:
        r0 = move-exception;
        r20 = r2;
    L_0x0121:
        r9 = r4;
        r25 = r11;
        goto L_0x00ef;
    L_0x0125:
        r3 = r2;
        if (r3 == 0) goto L_0x0144;
    L_0x0128:
        if (r14 == 0) goto L_0x0144;
    L_0x012a:
        r0 = com.amazonaws.util.AWSRequestMetrics$Field.RequestSigningTime;	 Catch:{ IOException -> 0x0140, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r10.startEvent(r0);	 Catch:{ IOException -> 0x0140, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r3.sign(r8, r14);	 Catch:{ all -> 0x0138 }
        r0 = com.amazonaws.util.AWSRequestMetrics$Field.RequestSigningTime;	 Catch:{ IOException -> 0x0140, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r10.endEvent(r0);	 Catch:{ IOException -> 0x0140, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        goto L_0x0144;
    L_0x0138:
        r0 = move-exception;
        r1 = r0;
        r0 = com.amazonaws.util.AWSRequestMetrics$Field.RequestSigningTime;	 Catch:{ IOException -> 0x0140, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r10.endEvent(r0);	 Catch:{ IOException -> 0x0140, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        throw r1;	 Catch:{ IOException -> 0x0140, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
    L_0x0140:
        r0 = move-exception;
    L_0x0141:
        r20 = r3;
        goto L_0x0121;
    L_0x0144:
        r0 = REQUEST_LOG;	 Catch:{ IOException -> 0x031a, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x0322 }
        r0 = r0.isDebugEnabled();	 Catch:{ IOException -> 0x031a, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x0322 }
        if (r0 == 0) goto L_0x0166;
    L_0x014c:
        r0 = REQUEST_LOG;	 Catch:{ IOException -> 0x0140, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r1 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x0140, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r1.<init>();	 Catch:{ IOException -> 0x0140, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r2 = "Sending Request: ";
        r1.append(r2);	 Catch:{ IOException -> 0x0140, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r2 = r28.toString();	 Catch:{ IOException -> 0x0140, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r1.append(r2);	 Catch:{ IOException -> 0x0140, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r1 = r1.toString();	 Catch:{ IOException -> 0x0140, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r0.debug(r1);	 Catch:{ IOException -> 0x0140, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
    L_0x0166:
        r0 = r7.requestFactory;	 Catch:{ IOException -> 0x031a, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x0322 }
        r1 = r7.config;	 Catch:{ IOException -> 0x031a, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x0322 }
        r2 = r0.createHttpRequest(r8, r1, r9);	 Catch:{ IOException -> 0x031a, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x0322 }
        r0 = com.amazonaws.util.AWSRequestMetrics$Field.HttpRequestTime;	 Catch:{ IOException -> 0x030d, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x0322 }
        r10.startEvent(r0);	 Catch:{ IOException -> 0x030d, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x0322 }
        r0 = r7.httpClient;	 Catch:{ all -> 0x02f8 }
        r5 = r0.execute(r2);	 Catch:{ all -> 0x02f8 }
        r0 = com.amazonaws.util.AWSRequestMetrics$Field.HttpRequestTime;	 Catch:{ IOException -> 0x02ed, RuntimeException -> 0x02e9, Error -> 0x02e5, all -> 0x02e1 }
        r10.endEvent(r0);	 Catch:{ IOException -> 0x02ed, RuntimeException -> 0x02e9, Error -> 0x02e5, all -> 0x02e1 }
        r0 = r7.isRequestSuccessful(r5);	 Catch:{ IOException -> 0x02ed, RuntimeException -> 0x02e9, Error -> 0x02e5, all -> 0x02e1 }
        if (r0 == 0) goto L_0x01bd;
    L_0x0184:
        r0 = com.amazonaws.util.AWSRequestMetrics$Field.StatusCode;	 Catch:{ IOException -> 0x01b9, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r1 = r5.getStatusCode();	 Catch:{ IOException -> 0x01b9, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r1 = java.lang.Integer.valueOf(r1);	 Catch:{ IOException -> 0x01b9, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r10.addProperty(r0, r1);	 Catch:{ IOException -> 0x01b9, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r17 = r29.needsConnectionLeftOpen();	 Catch:{ IOException -> 0x01b9, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r1 = r29;
        r0 = r7.handleResponse(r8, r1, r5, r9);	 Catch:{ IOException -> 0x01b9, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r1 = new com.amazonaws.Response;	 Catch:{ IOException -> 0x01b9, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r1.<init>(r0, r5);	 Catch:{ IOException -> 0x01b9, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        if (r17 != 0) goto L_0x01b8;
    L_0x01a2:
        if (r5 == 0) goto L_0x01b8;
    L_0x01a4:
        r0 = r5.getRawContent();	 Catch:{ IOException -> 0x01b2 }
        if (r0 == 0) goto L_0x01b8;
    L_0x01aa:
        r0 = r5.getRawContent();	 Catch:{ IOException -> 0x01b2 }
        r0.close();	 Catch:{ IOException -> 0x01b2 }
        goto L_0x01b8;
    L_0x01b2:
        r0 = move-exception;
        r2 = log;
        r2.warn(r4, r0);
    L_0x01b8:
        return r1;
    L_0x01b9:
        r0 = move-exception;
        r19 = r2;
        goto L_0x0141;
    L_0x01bd:
        r0 = isTemporaryRedirect(r5);	 Catch:{ IOException -> 0x02ed, RuntimeException -> 0x02e9, Error -> 0x02e5, all -> 0x02e1 }
        if (r0 == 0) goto L_0x0235;
    L_0x01c3:
        r0 = r5.getHeaders();	 Catch:{ IOException -> 0x022e, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r1 = "Location";
        r0 = r0.get(r1);	 Catch:{ IOException -> 0x022e, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r0 = (java.lang.String) r0;	 Catch:{ IOException -> 0x022e, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r1 = log;	 Catch:{ IOException -> 0x022e, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r20 = r3;
        r3 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x022c, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r3.<init>();	 Catch:{ IOException -> 0x022c, RuntimeException -> 0x0330, Error -> 0x0327, all -> 0x00e1 }
        r21 = r4;
        r4 = "Redirecting to: ";
        r3.append(r4);	 Catch:{ IOException -> 0x0223, RuntimeException -> 0x0220, Error -> 0x021d, all -> 0x0217 }
        r3.append(r0);	 Catch:{ IOException -> 0x0223, RuntimeException -> 0x0220, Error -> 0x021d, all -> 0x0217 }
        r3 = r3.toString();	 Catch:{ IOException -> 0x0223, RuntimeException -> 0x0220, Error -> 0x021d, all -> 0x0217 }
        r1.debug(r3);	 Catch:{ IOException -> 0x0223, RuntimeException -> 0x0220, Error -> 0x021d, all -> 0x0217 }
        r16 = java.net.URI.create(r0);	 Catch:{ IOException -> 0x0223, RuntimeException -> 0x0220, Error -> 0x021d, all -> 0x0217 }
        r1 = 0;
        r8.setEndpoint(r1);	 Catch:{ IOException -> 0x0223, RuntimeException -> 0x0220, Error -> 0x021d, all -> 0x0217 }
        r8.setResourcePath(r1);	 Catch:{ IOException -> 0x0223, RuntimeException -> 0x0220, Error -> 0x021d, all -> 0x0217 }
        r1 = com.amazonaws.util.AWSRequestMetrics$Field.StatusCode;	 Catch:{ IOException -> 0x0223, RuntimeException -> 0x0220, Error -> 0x021d, all -> 0x0217 }
        r3 = r5.getStatusCode();	 Catch:{ IOException -> 0x0223, RuntimeException -> 0x0220, Error -> 0x021d, all -> 0x0217 }
        r3 = java.lang.Integer.valueOf(r3);	 Catch:{ IOException -> 0x0223, RuntimeException -> 0x0220, Error -> 0x021d, all -> 0x0217 }
        r10.addProperty(r1, r3);	 Catch:{ IOException -> 0x0223, RuntimeException -> 0x0220, Error -> 0x021d, all -> 0x0217 }
        r1 = com.amazonaws.util.AWSRequestMetrics$Field.RedirectLocation;	 Catch:{ IOException -> 0x0223, RuntimeException -> 0x0220, Error -> 0x021d, all -> 0x0217 }
        r10.addProperty(r1, r0);	 Catch:{ IOException -> 0x0223, RuntimeException -> 0x0220, Error -> 0x021d, all -> 0x0217 }
        r0 = com.amazonaws.util.AWSRequestMetrics$Field.AWSRequestID;	 Catch:{ IOException -> 0x0223, RuntimeException -> 0x0220, Error -> 0x021d, all -> 0x0217 }
        r1 = 0;
        r10.addProperty(r0, r1);	 Catch:{ IOException -> 0x0223, RuntimeException -> 0x0220, Error -> 0x021d, all -> 0x0217 }
        r24 = r2;
        r25 = r11;
        r9 = r21;
        r1 = 0;
        r11 = r5;
        r12 = r6;
        goto L_0x0298;
    L_0x0217:
        r0 = move-exception;
        r1 = r0;
        r9 = r21;
        goto L_0x03db;
    L_0x021d:
        r0 = move-exception;
        goto L_0x02cf;
    L_0x0220:
        r0 = move-exception;
        goto L_0x02d5;
    L_0x0223:
        r0 = move-exception;
        r19 = r2;
        r25 = r11;
        r9 = r21;
        goto L_0x00ef;
    L_0x022c:
        r0 = move-exception;
        goto L_0x0231;
    L_0x022e:
        r0 = move-exception;
        r20 = r3;
    L_0x0231:
        r19 = r2;
        goto L_0x0121;
    L_0x0235:
        r20 = r3;
        r21 = r4;
        r17 = r30.needsConnectionLeftOpen();	 Catch:{ IOException -> 0x02d9, RuntimeException -> 0x02d3, Error -> 0x02cd, all -> 0x02c7 }
        r4 = r30;
        r0 = r7.handleErrorResponse(r8, r4, r5);	 Catch:{ IOException -> 0x02d9, RuntimeException -> 0x02d3, Error -> 0x02cd, all -> 0x02c7 }
        r1 = com.amazonaws.util.AWSRequestMetrics$Field.AWSRequestID;	 Catch:{ IOException -> 0x02d9, RuntimeException -> 0x02d3, Error -> 0x02cd, all -> 0x02c7 }
        r3 = r0.getRequestId();	 Catch:{ IOException -> 0x02d9, RuntimeException -> 0x02d3, Error -> 0x02cd, all -> 0x02c7 }
        r10.addProperty(r1, r3);	 Catch:{ IOException -> 0x02d9, RuntimeException -> 0x02d3, Error -> 0x02cd, all -> 0x02c7 }
        r1 = com.amazonaws.util.AWSRequestMetrics$Field.AWSErrorCode;	 Catch:{ IOException -> 0x02d9, RuntimeException -> 0x02d3, Error -> 0x02cd, all -> 0x02c7 }
        r3 = r0.getErrorCode();	 Catch:{ IOException -> 0x02d9, RuntimeException -> 0x02d3, Error -> 0x02cd, all -> 0x02c7 }
        r10.addProperty(r1, r3);	 Catch:{ IOException -> 0x02d9, RuntimeException -> 0x02d3, Error -> 0x02cd, all -> 0x02c7 }
        r1 = com.amazonaws.util.AWSRequestMetrics$Field.StatusCode;	 Catch:{ IOException -> 0x02d9, RuntimeException -> 0x02d3, Error -> 0x02cd, all -> 0x02c7 }
        r3 = r0.getStatusCode();	 Catch:{ IOException -> 0x02d9, RuntimeException -> 0x02d3, Error -> 0x02cd, all -> 0x02c7 }
        r3 = java.lang.Integer.valueOf(r3);	 Catch:{ IOException -> 0x02d9, RuntimeException -> 0x02d3, Error -> 0x02cd, all -> 0x02c7 }
        r10.addProperty(r1, r3);	 Catch:{ IOException -> 0x02d9, RuntimeException -> 0x02d3, Error -> 0x02cd, all -> 0x02c7 }
        r3 = r28.getOriginalRequest();	 Catch:{ IOException -> 0x02d9, RuntimeException -> 0x02d3, Error -> 0x02cd, all -> 0x02c7 }
        r19 = r2.getContent();	 Catch:{ IOException -> 0x02d9, RuntimeException -> 0x02d3, Error -> 0x02cd, all -> 0x02c7 }
        r1 = r7.config;	 Catch:{ IOException -> 0x02d9, RuntimeException -> 0x02d3, Error -> 0x02cd, all -> 0x02c7 }
        r23 = r1.getRetryPolicy();	 Catch:{ IOException -> 0x02d9, RuntimeException -> 0x02d3, Error -> 0x02cd, all -> 0x02c7 }
        r1 = r27;
        r24 = r2;
        r2 = r3;
        r3 = r19;
        r9 = r21;
        r4 = r0;
        r25 = r11;
        r11 = r5;
        r5 = r6;
        r12 = r6;
        r6 = r23;
        r1 = r1.shouldRetry(r2, r3, r4, r5, r6);	 Catch:{ IOException -> 0x02c4, RuntimeException -> 0x02c0, Error -> 0x02bc }
        if (r1 == 0) goto L_0x02bb;
    L_0x0287:
        r1 = com.amazonaws.retry.RetryUtils.isClockSkewError(r0);	 Catch:{ IOException -> 0x02c4, RuntimeException -> 0x02c0, Error -> 0x02bc }
        if (r1 == 0) goto L_0x0294;
    L_0x028d:
        r1 = r7.parseClockSkewOffset(r11, r0);	 Catch:{ IOException -> 0x02c4, RuntimeException -> 0x02c0, Error -> 0x02bc }
        com.amazonaws.SDKGlobalConfiguration.setGlobalTimeOffset(r1);	 Catch:{ IOException -> 0x02c4, RuntimeException -> 0x02c0, Error -> 0x02bc }
    L_0x0294:
        r7.resetRequestAfterError(r8, r0);	 Catch:{ IOException -> 0x02c4, RuntimeException -> 0x02c0, Error -> 0x02bc }
        r1 = r0;
    L_0x0298:
        if (r17 != 0) goto L_0x02b0;
    L_0x029a:
        if (r11 == 0) goto L_0x02b0;
    L_0x029c:
        r0 = r11.getRawContent();	 Catch:{ IOException -> 0x02aa }
        if (r0 == 0) goto L_0x02b0;
    L_0x02a2:
        r0 = r11.getRawContent();	 Catch:{ IOException -> 0x02aa }
        r0.close();	 Catch:{ IOException -> 0x02aa }
        goto L_0x02b0;
    L_0x02aa:
        r0 = move-exception;
        r2 = log;
        r2.warn(r9, r0);
    L_0x02b0:
        r5 = r11;
        r2 = r20;
        r6 = r24;
        r3 = r25;
        r23 = 0;
        goto L_0x03cf;
    L_0x02bb:
        throw r0;	 Catch:{ IOException -> 0x02c4, RuntimeException -> 0x02c0, Error -> 0x02bc }
    L_0x02bc:
        r0 = move-exception;
        r5 = r11;
        goto L_0x0329;
    L_0x02c0:
        r0 = move-exception;
        r5 = r11;
        goto L_0x0332;
    L_0x02c4:
        r0 = move-exception;
        goto L_0x0317;
    L_0x02c7:
        r0 = move-exception;
        r11 = r5;
        r9 = r21;
        goto L_0x0324;
    L_0x02cd:
        r0 = move-exception;
        r11 = r5;
    L_0x02cf:
        r9 = r21;
        goto L_0x0329;
    L_0x02d3:
        r0 = move-exception;
        r11 = r5;
    L_0x02d5:
        r9 = r21;
        goto L_0x0332;
    L_0x02d9:
        r0 = move-exception;
        r24 = r2;
        r25 = r11;
        r9 = r21;
        goto L_0x02f5;
    L_0x02e1:
        r0 = move-exception;
        r9 = r4;
        r11 = r5;
        goto L_0x0324;
    L_0x02e5:
        r0 = move-exception;
        r9 = r4;
        r11 = r5;
        goto L_0x0329;
    L_0x02e9:
        r0 = move-exception;
        r9 = r4;
        r11 = r5;
        goto L_0x0332;
    L_0x02ed:
        r0 = move-exception;
        r24 = r2;
        r20 = r3;
        r9 = r4;
        r25 = r11;
    L_0x02f5:
        r11 = r5;
        r12 = r6;
        goto L_0x0317;
    L_0x02f8:
        r0 = move-exception;
        r24 = r2;
        r20 = r3;
        r9 = r4;
        r25 = r11;
        r12 = r6;
        r1 = com.amazonaws.util.AWSRequestMetrics$Field.HttpRequestTime;	 Catch:{ IOException -> 0x030b, RuntimeException -> 0x0309, Error -> 0x0307 }
        r10.endEvent(r1);	 Catch:{ IOException -> 0x030b, RuntimeException -> 0x0309, Error -> 0x0307 }
        throw r0;	 Catch:{ IOException -> 0x030b, RuntimeException -> 0x0309, Error -> 0x0307 }
    L_0x0307:
        r0 = move-exception;
        goto L_0x0329;
    L_0x0309:
        r0 = move-exception;
        goto L_0x0332;
    L_0x030b:
        r0 = move-exception;
        goto L_0x0316;
    L_0x030d:
        r0 = move-exception;
        r24 = r2;
        r20 = r3;
        r9 = r4;
        r25 = r11;
        r12 = r6;
    L_0x0316:
        r11 = r5;
    L_0x0317:
        r19 = r24;
        goto L_0x0343;
    L_0x031a:
        r0 = move-exception;
        r20 = r3;
        r9 = r4;
        r25 = r11;
        r12 = r6;
        goto L_0x0342;
    L_0x0322:
        r0 = move-exception;
        r9 = r4;
    L_0x0324:
        r1 = r0;
        goto L_0x03db;
    L_0x0327:
        r0 = move-exception;
        r9 = r4;
    L_0x0329:
        r0 = r7.handleUnexpectedFailure(r0, r10);	 Catch:{ all -> 0x0339 }
        r0 = (java.lang.Error) r0;	 Catch:{ all -> 0x0339 }
        throw r0;	 Catch:{ all -> 0x0339 }
    L_0x0330:
        r0 = move-exception;
        r9 = r4;
    L_0x0332:
        r0 = r7.handleUnexpectedFailure(r0, r10);	 Catch:{ all -> 0x0339 }
        r0 = (java.lang.RuntimeException) r0;	 Catch:{ all -> 0x0339 }
        throw r0;	 Catch:{ all -> 0x0339 }
    L_0x0339:
        r0 = move-exception;
        goto L_0x0324;
    L_0x033b:
        r0 = move-exception;
        r9 = r4;
        r25 = r11;
        r12 = r6;
        r20 = r2;
    L_0x0342:
        r11 = r5;
    L_0x0343:
        r1 = log;	 Catch:{ all -> 0x03d8 }
        r1 = r1.isDebugEnabled();	 Catch:{ all -> 0x03d8 }
        r2 = "Unable to execute HTTP request: ";
        if (r1 == 0) goto L_0x0365;
    L_0x034d:
        r1 = log;	 Catch:{ all -> 0x03d8 }
        r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x03d8 }
        r3.<init>();	 Catch:{ all -> 0x03d8 }
        r3.append(r2);	 Catch:{ all -> 0x03d8 }
        r4 = r0.getMessage();	 Catch:{ all -> 0x03d8 }
        r3.append(r4);	 Catch:{ all -> 0x03d8 }
        r3 = r3.toString();	 Catch:{ all -> 0x03d8 }
        r1.debug(r3, r0);	 Catch:{ all -> 0x03d8 }
    L_0x0365:
        r1 = com.amazonaws.util.AWSRequestMetrics$Field.Exception;	 Catch:{ all -> 0x03d8 }
        r10.incrementCounter(r1);	 Catch:{ all -> 0x03d8 }
        r1 = com.amazonaws.util.AWSRequestMetrics$Field.Exception;	 Catch:{ all -> 0x03d8 }
        r10.addProperty(r1, r0);	 Catch:{ all -> 0x03d8 }
        r1 = com.amazonaws.util.AWSRequestMetrics$Field.AWSRequestID;	 Catch:{ all -> 0x03d8 }
        r6 = 0;
        r10.addProperty(r1, r6);	 Catch:{ all -> 0x03d8 }
        r5 = new com.amazonaws.AmazonClientException;	 Catch:{ all -> 0x03d8 }
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x03d8 }
        r1.<init>();	 Catch:{ all -> 0x03d8 }
        r1.append(r2);	 Catch:{ all -> 0x03d8 }
        r2 = r0.getMessage();	 Catch:{ all -> 0x03d8 }
        r1.append(r2);	 Catch:{ all -> 0x03d8 }
        r1 = r1.toString();	 Catch:{ all -> 0x03d8 }
        r5.<init>(r1, r0);	 Catch:{ all -> 0x03d8 }
        r2 = r28.getOriginalRequest();	 Catch:{ all -> 0x03d8 }
        r3 = r19.getContent();	 Catch:{ all -> 0x03d8 }
        r1 = r7.config;	 Catch:{ all -> 0x03d8 }
        r18 = r1.getRetryPolicy();	 Catch:{ all -> 0x03d8 }
        r1 = r27;
        r4 = r5;
        r21 = r5;
        r5 = r12;
        r23 = r6;
        r6 = r18;
        r1 = r1.shouldRetry(r2, r3, r4, r5, r6);	 Catch:{ all -> 0x03d8 }
        if (r1 == 0) goto L_0x03d7;
    L_0x03ab:
        r7.resetRequestAfterError(r8, r0);	 Catch:{ all -> 0x03d8 }
        if (r17 != 0) goto L_0x03c6;
    L_0x03b0:
        if (r11 == 0) goto L_0x03c6;
    L_0x03b2:
        r0 = r11.getRawContent();	 Catch:{ IOException -> 0x03c0 }
        if (r0 == 0) goto L_0x03c6;
    L_0x03b8:
        r0 = r11.getRawContent();	 Catch:{ IOException -> 0x03c0 }
        r0.close();	 Catch:{ IOException -> 0x03c0 }
        goto L_0x03c6;
    L_0x03c0:
        r0 = move-exception;
        r1 = log;
        r1.warn(r9, r0);
    L_0x03c6:
        r5 = r11;
        r6 = r19;
        r2 = r20;
        r1 = r21;
        r3 = r25;
    L_0x03cf:
        r9 = r31;
        r0 = r12;
        r11 = r15;
        r12 = r22;
        goto L_0x005e;
    L_0x03d7:
        throw r21;	 Catch:{ all -> 0x03d8 }
    L_0x03d8:
        r0 = move-exception;
        r1 = r0;
        r5 = r11;
    L_0x03db:
        if (r17 != 0) goto L_0x03f3;
    L_0x03dd:
        if (r5 == 0) goto L_0x03f3;
    L_0x03df:
        r0 = r5.getRawContent();	 Catch:{ IOException -> 0x03ed }
        if (r0 == 0) goto L_0x03f3;
    L_0x03e5:
        r0 = r5.getRawContent();	 Catch:{ IOException -> 0x03ed }
        r0.close();	 Catch:{ IOException -> 0x03ed }
        goto L_0x03f3;
    L_0x03ed:
        r0 = move-exception;
        r2 = log;
        r2.warn(r9, r0);
    L_0x03f3:
        goto L_0x03f5;
    L_0x03f4:
        throw r1;
    L_0x03f5:
        goto L_0x03f4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.http.AmazonHttpClient.executeHelper(com.amazonaws.Request, com.amazonaws.http.HttpResponseHandler, com.amazonaws.http.HttpResponseHandler, com.amazonaws.http.ExecutionContext):com.amazonaws.Response<T>");
    }

    private <T extends Throwable> T handleUnexpectedFailure(T t, AWSRequestMetrics aWSRequestMetrics) {
        aWSRequestMetrics.incrementCounter(AWSRequestMetrics$Field.Exception);
        aWSRequestMetrics.addProperty(AWSRequestMetrics$Field.Exception, t);
        return t;
    }

    void resetRequestAfterError(com.amazonaws.Request<?> r2, java.lang.Exception r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r1 = this;
        r0 = r2.getContent();
        if (r0 != 0) goto L_0x0007;
    L_0x0006:
        return;
    L_0x0007:
        r0 = r2.getContent();
        r0 = r0.markSupported();
        if (r0 == 0) goto L_0x0021;
    L_0x0011:
        r2 = r2.getContent();	 Catch:{ IOException -> 0x0019 }
        r2.reset();	 Catch:{ IOException -> 0x0019 }
        return;
    L_0x0019:
        r2 = new com.amazonaws.AmazonClientException;
        r0 = "Encountered an exception and couldn't reset the stream to retry";
        r2.<init>(r0, r3);
        throw r2;
    L_0x0021:
        r2 = new com.amazonaws.AmazonClientException;
        r0 = "Encountered an exception and stream is not resettable";
        r2.<init>(r0, r3);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.http.AmazonHttpClient.resetRequestAfterError(com.amazonaws.Request, java.lang.Exception):void");
    }

    void setUserAgent(Request<?> request) {
        String str = ClientConfiguration.DEFAULT_USER_AGENT;
        AmazonWebServiceRequest originalRequest = request.getOriginalRequest();
        if (originalRequest != null) {
            RequestClientOptions requestClientOptions = originalRequest.getRequestClientOptions();
            if (requestClientOptions != null) {
                String clientMarker = requestClientOptions.getClientMarker(Marker.USER_AGENT);
                if (clientMarker != null) {
                    str = createUserAgentString(str, clientMarker);
                }
            }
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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str.trim());
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuilder.append(str2.trim());
        return stringBuilder.toString();
    }

    public void shutdown() {
        this.httpClient.shutdown();
    }

    private boolean shouldRetry(AmazonWebServiceRequest amazonWebServiceRequest, InputStream inputStream, AmazonClientException amazonClientException, int i, RetryPolicy retryPolicy) {
        i--;
        int maxErrorRetry = this.config.getMaxErrorRetry();
        if (maxErrorRetry < 0 || !retryPolicy.isMaxErrorRetryInClientConfigHonored()) {
            maxErrorRetry = retryPolicy.getMaxErrorRetry();
        }
        if (i >= maxErrorRetry) {
            return false;
        }
        if (inputStream == null || inputStream.markSupported() != null) {
            return retryPolicy.getRetryCondition().shouldRetry(amazonWebServiceRequest, amazonClientException, i);
        }
        if (log.isDebugEnabled() != null) {
            log.debug("Content not repeatable");
        }
        return false;
    }

    private static boolean isTemporaryRedirect(HttpResponse httpResponse) {
        int statusCode = httpResponse.getStatusCode();
        String str = (String) httpResponse.getHeaders().get("Location");
        return (statusCode == 307 && str != null && str.isEmpty() == null) ? true : null;
    }

    private boolean isRequestSuccessful(HttpResponse httpResponse) {
        httpResponse = httpResponse.getStatusCode();
        return (httpResponse < 200 || httpResponse >= 300) ? null : true;
    }

    <T> T handleResponse(Request<?> request, HttpResponseHandler<AmazonWebServiceResponse<T>> httpResponseHandler, HttpResponse httpResponse, ExecutionContext executionContext) throws IOException {
        request = ", Response Text: ";
        try {
            executionContext = executionContext.getAwsRequestMetrics();
            executionContext.startEvent(AWSRequestMetrics$Field.ResponseProcessingTime);
            AmazonWebServiceResponse amazonWebServiceResponse = (AmazonWebServiceResponse) httpResponseHandler.handle(httpResponse);
            executionContext.endEvent(AWSRequestMetrics$Field.ResponseProcessingTime);
            if (amazonWebServiceResponse != null) {
                if (REQUEST_LOG.isDebugEnabled()) {
                    Log log = REQUEST_LOG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Received successful response: ");
                    stringBuilder.append(httpResponse.getStatusCode());
                    stringBuilder.append(", AWS Request ID: ");
                    stringBuilder.append(amazonWebServiceResponse.getRequestId());
                    log.debug(stringBuilder.toString());
                }
                executionContext.addProperty(AWSRequestMetrics$Field.AWSRequestID, amazonWebServiceResponse.getRequestId());
                return amazonWebServiceResponse.getResult();
            }
            executionContext = new StringBuilder();
            executionContext.append("Unable to unmarshall response metadata. Response Code: ");
            executionContext.append(httpResponse.getStatusCode());
            executionContext.append(request);
            executionContext.append(httpResponse.getStatusText());
            throw new RuntimeException(executionContext.toString());
        } catch (Request<?> request2) {
            throw request2;
        } catch (Request<?> request22) {
            throw request22;
        } catch (HttpResponseHandler<AmazonWebServiceResponse<T>> httpResponseHandler2) {
            executionContext = new StringBuilder();
            executionContext.append("Unable to unmarshall response (");
            executionContext.append(httpResponseHandler2.getMessage());
            executionContext.append("). Response Code: ");
            executionContext.append(httpResponse.getStatusCode());
            executionContext.append(request22);
            executionContext.append(httpResponse.getStatusText());
            throw new AmazonClientException(executionContext.toString(), httpResponseHandler2);
        } catch (Throwable th) {
            executionContext.endEvent(AWSRequestMetrics$Field.ResponseProcessingTime);
        }
    }

    AmazonServiceException handleErrorResponse(Request<?> request, HttpResponseHandler<AmazonServiceException> httpResponseHandler, HttpResponse httpResponse) throws IOException {
        int statusCode = httpResponse.getStatusCode();
        try {
            httpResponseHandler = (AmazonServiceException) httpResponseHandler.handle(httpResponse);
            Log log = REQUEST_LOG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Received error response: ");
            stringBuilder.append(httpResponseHandler.toString());
            log.debug(stringBuilder.toString());
        } catch (HttpResponseHandler<AmazonServiceException> httpResponseHandler2) {
            if (statusCode == 413) {
                httpResponse = "Request entity too large";
                httpResponseHandler2 = new AmazonServiceException(httpResponse);
                httpResponseHandler2.setServiceName(request.getServiceName());
                httpResponseHandler2.setStatusCode(413);
                httpResponseHandler2.setErrorType(ErrorType.Client);
                httpResponseHandler2.setErrorCode(httpResponse);
            } else {
                if (statusCode == 503) {
                    if ("Service Unavailable".equalsIgnoreCase(httpResponse.getStatusText())) {
                        httpResponse = "Service unavailable";
                        httpResponseHandler2 = new AmazonServiceException(httpResponse);
                        httpResponseHandler2.setServiceName(request.getServiceName());
                        httpResponseHandler2.setStatusCode(503);
                        httpResponseHandler2.setErrorType(ErrorType.Service);
                        httpResponseHandler2.setErrorCode(httpResponse);
                    }
                }
                if ((httpResponseHandler2 instanceof IOException) != null) {
                    throw ((IOException) httpResponseHandler2);
                }
                request = new StringBuilder();
                request.append("Unable to unmarshall error response (");
                request.append(httpResponseHandler2.getMessage());
                request.append("). Response Code: ");
                request.append(statusCode);
                request.append(", Response Text: ");
                request.append(httpResponse.getStatusText());
                request.append(", Response Headers: ");
                request.append(httpResponse.getHeaders());
                throw new AmazonClientException(request.toString(), httpResponseHandler2);
            }
        }
        httpResponseHandler2.setStatusCode(statusCode);
        httpResponseHandler2.setServiceName(request.getServiceName());
        httpResponseHandler2.fillInStackTrace();
        return httpResponseHandler2;
    }

    private long pauseBeforeNextRetry(AmazonWebServiceRequest amazonWebServiceRequest, AmazonClientException amazonClientException, int i, RetryPolicy retryPolicy) {
        i = (i - 1) - 1;
        amazonWebServiceRequest = retryPolicy.getBackoffStrategy().delayBeforeNextRetry(amazonWebServiceRequest, amazonClientException, i);
        if (log.isDebugEnabled() != null) {
            retryPolicy = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Retriable error detected, will retry in ");
            stringBuilder.append(amazonWebServiceRequest);
            stringBuilder.append("ms, attempt number: ");
            stringBuilder.append(i);
            retryPolicy.debug(stringBuilder.toString());
        }
        try {
            Thread.sleep(amazonWebServiceRequest);
            return amazonWebServiceRequest;
        } catch (AmazonWebServiceRequest amazonWebServiceRequest2) {
            Thread.currentThread().interrupt();
            throw new AmazonClientException(amazonWebServiceRequest2.getMessage(), amazonWebServiceRequest2);
        }
    }

    private String getServerDateFromException(String str) {
        int indexOf;
        int indexOf2 = str.indexOf("(");
        Object obj = " + 15";
        if (str.contains(obj)) {
            indexOf = str.indexOf(obj);
        } else {
            indexOf = str.indexOf(" - 15");
        }
        return str.substring(indexOf2 + 1, indexOf);
    }

    int parseClockSkewOffset(HttpResponse httpResponse, AmazonServiceException amazonServiceException) {
        Date date = new Date();
        httpResponse = (String) httpResponse.getHeaders().get("Date");
        String str = null;
        if (httpResponse != null) {
            try {
                if (!httpResponse.isEmpty()) {
                    try {
                        httpResponse = DateUtils.parseRFC822Date(httpResponse);
                        return (int) ((date.getTime() - httpResponse.getTime()) / 1000);
                    } catch (RuntimeException e) {
                        amazonServiceException = e;
                        str = httpResponse;
                        httpResponse = log;
                        r0 = new StringBuilder();
                        r0.append("Unable to parse clock skew offset from response: ");
                        r0.append(str);
                        httpResponse.warn(r0.toString(), amazonServiceException);
                        return null;
                    }
                }
            } catch (RuntimeException e2) {
                StringBuilder stringBuilder;
                amazonServiceException = e2;
                httpResponse = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to parse clock skew offset from response: ");
                stringBuilder.append(str);
                httpResponse.warn(stringBuilder.toString(), amazonServiceException);
                return null;
            }
        }
        httpResponse = getServerDateFromException(amazonServiceException.getMessage());
        httpResponse = DateUtils.parseCompressedISO8601Date(httpResponse);
        return (int) ((date.getTime() - httpResponse.getTime()) / 1000);
    }

    protected void finalize() throws Throwable {
        shutdown();
        super.finalize();
    }

    public RequestMetricCollector getRequestMetricCollector() {
        return this.requestMetricCollector;
    }
}
