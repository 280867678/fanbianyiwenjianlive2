package com.autonavi.amap.mapcore.maploader;

import android.content.Context;
import com.amap.api.maps.MapsInitializer;
import com.amap.api.p213a.p214a.AbstractAMapRequest;
import com.amap.api.p213a.p214a.AppInfo;
import com.amap.api.p213a.p214a.C2044en;
import com.amap.api.p213a.p214a.ClientInfo;
import com.amap.api.p213a.p214a.DeviceInfo;
import com.amap.api.p213a.p214a.DownloadManager;
import com.amap.api.p213a.p214a.SDKInfo;
import com.amap.api.p213a.p214a.SDKLogHandler;
import com.autonavi.p231ae.gmap.GLMapEngine;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes.dex */
public class AMapLoader implements DownloadManager.AbstractC2152a {
    private static final int GET_METHOD = 0;
    private static String mDiu;
    private DownloadManager downloadManager;
    private volatile boolean isCanceled = false;
    public boolean isFinish = false;
    ADataRequestParam mDataRequestParam;
    private int mEngineID;
    GLMapEngine mGLMapEngine;
    private boolean mRequestCancel;

    /* loaded from: classes.dex */
    public static class ADataRequestParam {
        public byte[] enCodeString;
        public long handler;
        public int nCompress;
        public int nRequestType;
        public String requestBaseUrl;
        public String requestUrl;
    }

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public void onStop() {
    }

    /* loaded from: classes.dex */
    public static class AMapGridDownloadRequest extends AbstractAMapRequest {
        private final Context mContext;
        private byte[] postEntityBytes;
        private String sUrl;
        private String userAgent;

        @Override // com.amap.api.p213a.p214a.AbstractAMapRequest, com.amap.api.p213a.p214a.AbstractC2158ja
        public Map<String, String> getParams() {
            return null;
        }

        public AMapGridDownloadRequest(Context context, String str, String str2) {
            this.mContext = context;
            this.sUrl = str;
            this.userAgent = str2;
        }

        @Override // com.amap.api.p213a.p214a.AbstractAMapRequest, com.amap.api.p213a.p214a.AbstractC2158ja
        public Map<String, String> getRequestHead() {
            SDKInfo e = C2044en.m15376e();
            String b = e != null ? e.m14909b() : null;
            Hashtable hashtable = new Hashtable(16);
            hashtable.put(HttpConstants.Header.USER_AGENT, this.userAgent);
            hashtable.put("platinfo", String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s", b, "3dmap"));
            hashtable.put("x-INFO", ClientInfo.m15025a(this.mContext));
            hashtable.put("key", AppInfo.m15053f(this.mContext));
            hashtable.put("logversion", "2.1");
            return hashtable;
        }

        @Override // com.amap.api.p213a.p214a.AbstractC2158ja
        public String getURL() {
            return this.sUrl;
        }

        public void setPostEntityBytes(byte[] bArr) {
            this.postEntityBytes = bArr;
        }

        @Override // com.amap.api.p213a.p214a.AbstractC2158ja
        public byte[] getEntityBytes() {
            return this.postEntityBytes;
        }
    }

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public void onDownload(byte[] bArr, long j) {
        GLMapEngine gLMapEngine;
        ADataRequestParam aDataRequestParam;
        if (bArr != null && (gLMapEngine = this.mGLMapEngine) != null && (aDataRequestParam = this.mDataRequestParam) != null) {
            gLMapEngine.receiveNetData(this.mEngineID, aDataRequestParam.handler, bArr, bArr.length);
        }
    }

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public void onFinish() {
        ADataRequestParam aDataRequestParam;
        GLMapEngine gLMapEngine = this.mGLMapEngine;
        if (gLMapEngine != null && (aDataRequestParam = this.mDataRequestParam) != null) {
            gLMapEngine.finishDownLoad(this.mEngineID, aDataRequestParam.handler);
        }
    }

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public void onException(Throwable th) {
        ADataRequestParam aDataRequestParam;
        GLMapEngine gLMapEngine = this.mGLMapEngine;
        if (!(gLMapEngine == null || (aDataRequestParam = this.mDataRequestParam) == null)) {
            gLMapEngine.netError(this.mEngineID, aDataRequestParam.handler, -1);
        }
        SDKLogHandler.m14807c(th, "AMapLoader", "download onException");
    }

    public AMapLoader(int i, GLMapEngine gLMapEngine, ADataRequestParam aDataRequestParam) {
        this.mEngineID = 0;
        this.mRequestCancel = false;
        this.mDataRequestParam = aDataRequestParam;
        this.mEngineID = i;
        this.mGLMapEngine = gLMapEngine;
        this.mRequestCancel = false;
    }

    public void doRequest() {
        if (!this.mRequestCancel) {
            String str = this.mDataRequestParam.requestBaseUrl;
            String str2 = this.mDataRequestParam.requestUrl;
            if (!str.endsWith("?")) {
                str = str + "?";
            }
            String requestParams = getRequestParams(str2.replaceAll(";", getEncodeRequestParams(";").toString()), str != null && str.contains("http://m5.amap.com/"), this.mDataRequestParam.nRequestType);
            StringBuffer stringBuffer = new StringBuffer();
            if (this.mDataRequestParam.nRequestType == 0) {
                stringBuffer.append(requestParams);
                stringBuffer.append("&csid=" + UUID.randomUUID().toString());
            } else {
                stringBuffer.append("csid=" + UUID.randomUUID().toString());
            }
            try {
                AMapGridDownloadRequest aMapGridDownloadRequest = new AMapGridDownloadRequest(this.mGLMapEngine.getContext(), str + generateQueryString(this.mGLMapEngine.getContext(), stringBuffer.toString()), this.mGLMapEngine.getUserAgent());
                aMapGridDownloadRequest.setConnectionTimeout(1800000);
                aMapGridDownloadRequest.setSoTimeout(1800000);
                if (this.mDataRequestParam.nRequestType != 0) {
                    aMapGridDownloadRequest.setPostEntityBytes(requestParams.getBytes("UTF-8"));
                }
                this.downloadManager = new DownloadManager(aMapGridDownloadRequest, 0L, -1L, MapsInitializer.getProtocol() == 2);
                this.downloadManager.m14416a(this);
            } catch (Throwable th) {
                try {
                    onException(th);
                } finally {
                    doCancel();
                }
            }
        }
    }

    public void doCancel() {
        this.mRequestCancel = true;
        if (this.downloadManager != null && !this.isCanceled) {
            synchronized (this.downloadManager) {
                this.isCanceled = true;
                this.downloadManager.m14417a();
                this.mGLMapEngine.setMapLoaderToTask(this.mEngineID, this.mDataRequestParam.handler, null);
            }
        }
    }

    private String getEncodeRequestParams(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getDeviceId(Context context) {
        if (context != null) {
            return DeviceInfo.m14981v(context);
        }
        return null;
    }

    protected String getRequestParams(String str, boolean z, int i) {
        if (mDiu == null) {
            mDiu = getDeviceId(this.mGLMapEngine.getContext());
        }
        StringBuffer stringBuffer = new StringBuffer(str);
        if (z) {
            stringBuffer.append("&channel=amap7&div=GNaviMap");
            stringBuffer.append("&diu=");
            stringBuffer.append(mDiu);
        } else {
            stringBuffer.append("&channel=amapapi");
            stringBuffer.append("&div=GNaviMap");
            stringBuffer.append("&diu=");
            stringBuffer.append(mDiu);
        }
        return stringBuffer.toString();
    }

    private String generateQueryString(Context context, String str) {
        StringBuffer stringBuffer = new StringBuffer(str);
        String f = AppInfo.m15053f(this.mGLMapEngine.getContext());
        stringBuffer.append("&key=");
        stringBuffer.append(f);
        String sortReEncoderParams = sortReEncoderParams(stringBuffer.toString());
        String a = ClientInfo.m15026a();
        stringBuffer.append("&ts=" + a);
        stringBuffer.append("&scode=" + ClientInfo.m15022a(context, a, sortReEncoderParams));
        return stringBuffer.toString();
    }

    private String sortReEncoderParams(String str) {
        String[] split = str.split(ContainerUtils.FIELD_DELIMITER);
        Arrays.sort(split);
        StringBuffer stringBuffer = new StringBuffer();
        for (String str2 : split) {
            stringBuffer.append(strReEncoder(str2));
            stringBuffer.append(ContainerUtils.FIELD_DELIMITER);
        }
        String stringBuffer2 = stringBuffer.toString();
        return stringBuffer2.length() > 1 ? (String) stringBuffer2.subSequence(0, stringBuffer2.length() - 1) : str;
    }

    private String strReEncoder(String str) {
        if (str == null) {
            return str;
        }
        try {
            return URLDecoder.decode(str, "utf-8");
        } catch (UnsupportedEncodingException e) {
            SDKLogHandler.m14807c(e, "AbstractProtocalHandler", "strReEncoder");
            return "";
        } catch (Exception e2) {
            SDKLogHandler.m14807c(e2, "AbstractProtocalHandler", "strReEncoderException");
            return "";
        }
    }
}
