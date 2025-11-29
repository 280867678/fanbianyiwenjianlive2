package com.tencent.cos.xml.model;

import android.text.TextUtils;
import com.bumptech.glide.request.SingleRequest;
import com.tencent.cos.xml.CosXmlServiceConfig;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.utils.URLEncodeUtils;
import com.tencent.qcloud.core.auth.COSXmlSignSourceProvider;
import com.tencent.qcloud.core.auth.QCloudSignSourceProvider;
import com.tencent.qcloud.core.auth.STSCredentialScope;
import com.tencent.qcloud.core.common.QCloudTaskStateListener;
import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.qcloud.core.http.HttpTask;
import com.tencent.qcloud.core.http.HttpTaskMetrics;
import com.tencent.qcloud.core.http.RequestBodySerializer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class CosXmlRequest {
    public String bucket;
    public HttpTask httpTask;
    public HttpTaskMetrics metrics;
    public OnRequestWeightListener onRequestWeightListener;
    public QCloudTaskStateListener qCloudTaskStateListener;
    public String region;
    public String requestURL;
    public boolean signInUrl;
    public QCloudSignSourceProvider signSourceProvider;
    public Map<String, String> queryParameters = new LinkedHashMap();
    public Map<String, List<String>> requestHeaders = new LinkedHashMap();
    public List<String> noSignHeaders = new LinkedList();
    public boolean isNeedMD5 = false;
    public boolean isSupportAccelerate = false;

    /* loaded from: classes2.dex */
    public interface OnRequestWeightListener {
        int onWeight();
    }

    public void addHeader(String str, String str2) {
        List<String> list;
        if (this.requestHeaders.containsKey(str)) {
            list = this.requestHeaders.get(str);
        } else {
            list = new ArrayList<>();
        }
        list.add(str2);
        this.requestHeaders.put(str, list);
    }

    public void addNoSignHeader(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.noSignHeaders.add(str);
        }
    }

    public void attachMetrics(HttpTaskMetrics httpTaskMetrics) {
        this.metrics = httpTaskMetrics;
    }

    public abstract void checkParameters() throws CosXmlClientException;

    public String getBucket() {
        return this.bucket;
    }

    public HttpTask getHttpTask() {
        return this.httpTask;
    }

    public abstract String getMethod();

    public HttpTaskMetrics getMetrics() {
        return this.metrics;
    }

    public List<String> getNoSignHeaders() {
        return this.noSignHeaders;
    }

    public abstract String getPath(CosXmlServiceConfig cosXmlServiceConfig);

    public int getPriority() {
        return -1;
    }

    public Map<String, String> getQueryString() {
        return this.queryParameters;
    }

    public String getRegion() {
        return this.region;
    }

    public abstract RequestBodySerializer getRequestBody() throws CosXmlClientException;

    public Map<String, List<String>> getRequestHeaders() {
        return this.requestHeaders;
    }

    public String getRequestHost(CosXmlServiceConfig cosXmlServiceConfig) {
        return cosXmlServiceConfig.getRequestHost(this.region, this.bucket, this.isSupportAccelerate);
    }

    public String getRequestURL() {
        return this.requestURL;
    }

    public STSCredentialScope[] getSTSCredentialScope(CosXmlServiceConfig cosXmlServiceConfig) {
        return new STSCredentialScope("name/cos:" + getClass().getSimpleName().replace(SingleRequest.TAG, ""), cosXmlServiceConfig.getBucket(this.bucket), cosXmlServiceConfig.getRegion(), getPath(cosXmlServiceConfig)).toArray();
    }

    public QCloudSignSourceProvider getSignSourceProvider() {
        if (this.signSourceProvider == null) {
            this.signSourceProvider = new COSXmlSignSourceProvider();
        }
        return this.signSourceProvider;
    }

    public int getWeight() {
        OnRequestWeightListener onRequestWeightListener = this.onRequestWeightListener;
        if (onRequestWeightListener != null) {
            return onRequestWeightListener.onWeight();
        }
        return 0;
    }

    public boolean isNeedMD5() {
        return this.isNeedMD5;
    }

    public boolean isSignInUrl() {
        return this.signInUrl;
    }

    public void isSupportAccelerate(boolean z) {
        this.isSupportAccelerate = z;
    }

    public void setNeedMD5(boolean z) {
        this.isNeedMD5 = z;
    }

    public void setOnRequestWeightListener(OnRequestWeightListener onRequestWeightListener) {
        this.onRequestWeightListener = onRequestWeightListener;
    }

    public void setQueryParameters(Map<String, String> map) {
        this.queryParameters = map;
    }

    public void setRegion(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.region = str;
        }
    }

    public void setRequestHeaders(Map<String, List<String>> map) {
        if (map != null) {
            this.requestHeaders.putAll(map);
        }
    }

    public void setRequestURL(String str) {
        this.requestURL = str;
    }

    @Deprecated
    public void setSign(long j) {
    }

    @Deprecated
    public void setSign(long j, long j2) {
    }

    public void setSign(String str) {
        addHeader(HttpConstants.Header.AUTHORIZATION, str);
    }

    public void setSignInUrl(boolean z) {
        this.signInUrl = z;
    }

    public void setSignParamsAndHeaders(Set<String> set, Set<String> set2) {
        COSXmlSignSourceProvider cOSXmlSignSourceProvider = new COSXmlSignSourceProvider();
        cOSXmlSignSourceProvider.parameters(set);
        cOSXmlSignSourceProvider.headers(set2);
        this.signSourceProvider = cOSXmlSignSourceProvider;
    }

    public void setSignSourceProvider(QCloudSignSourceProvider qCloudSignSourceProvider) {
        this.signSourceProvider = qCloudSignSourceProvider;
    }

    public void setTask(HttpTask httpTask) {
        this.httpTask = httpTask;
        httpTask.addStateListener(this.qCloudTaskStateListener);
        httpTask.attachMetric(this.metrics);
    }

    public void setTaskStateListener(QCloudTaskStateListener qCloudTaskStateListener) {
        this.qCloudTaskStateListener = qCloudTaskStateListener;
    }

    public boolean isSupportAccelerate() {
        return this.isSupportAccelerate;
    }

    @Deprecated
    public void setRequestHeaders(String str, String str2) throws CosXmlClientException {
        if (str != null && str2 != null) {
            addHeader(str, URLEncodeUtils.cosPathEncode(str2));
        }
    }

    @Deprecated
    public void setSign(long j, Set<String> set, Set<String> set2) {
        setSignParamsAndHeaders(set, set2);
    }

    @Deprecated
    public void setSign(long j, long j2, Set<String> set, Set<String> set2) {
        setSignParamsAndHeaders(set, set2);
    }

    public void setRequestHeaders(String str, String str2, boolean z) throws CosXmlClientException {
        if (str != null && str2 != null) {
            if (z) {
                str2 = URLEncodeUtils.cosPathEncode(str2);
            }
            addHeader(str, str2);
        }
    }
}
