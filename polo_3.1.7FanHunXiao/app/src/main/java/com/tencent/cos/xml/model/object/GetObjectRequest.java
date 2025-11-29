package com.tencent.cos.xml.model.object;

import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.cos.xml.common.Range;
import com.tencent.cos.xml.listener.CosXmlProgressListener;
import com.tencent.qcloud.core.http.RequestBodySerializer;
import java.io.File;
import java.util.Map;
import p067e.p452u.p455b.p456a.p457a.p458a.TransferRequest;

/* loaded from: classes2.dex */
public class GetObjectRequest extends ObjectRequest implements TransferRequest {
    public long fileOffset = 0;
    public CosXmlProgressListener progressListener;
    public Range range;
    public String rspCacheControl;
    public String rspContentDisposition;
    public String rspContentEncoding;
    public String rspContentLanguage;
    public String rspContentType;
    public String rspExpires;
    public String saveFileName;
    public String savePath;
    public String versionId;

    public GetObjectRequest(String str, String str2, String str3) {
        super(str, str2);
        this.savePath = str3;
    }

    public String getDownloadPath() {
        String str;
        int lastIndexOf;
        String str2 = this.savePath;
        if (str2 == null) {
            return null;
        }
        if (!str2.endsWith("/")) {
            str = this.savePath + "/";
        } else {
            str = this.savePath;
        }
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (this.saveFileName != null) {
            return str + this.saveFileName;
        }
        String str3 = this.cosPath;
        if (str3 == null) {
            return str;
        }
        if (str3.lastIndexOf("/") >= 0) {
            return str + this.cosPath.substring(lastIndexOf + 1);
        }
        return str + this.cosPath;
    }

    public long getFileOffset() {
        return this.fileOffset;
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public String getMethod() {
        return "GET";
    }

    public CosXmlProgressListener getProgressListener() {
        return this.progressListener;
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public Map<String, String> getQueryString() {
        String str = this.versionId;
        if (str != null) {
            this.queryParameters.put("versionId", str);
        }
        String str2 = this.rspContentType;
        if (str2 != null) {
            this.queryParameters.put("response-content-type", str2);
        }
        String str3 = this.rspContentLanguage;
        if (str3 != null) {
            this.queryParameters.put("response-content-language", str3);
        }
        String str4 = this.rspExpires;
        if (str4 != null) {
            this.queryParameters.put("response-expires", str4);
        }
        String str5 = this.rspCacheControl;
        if (str5 != null) {
            this.queryParameters.put("response-cache-control", str5);
        }
        String str6 = this.rspContentDisposition;
        if (str6 != null) {
            this.queryParameters.put("response-content-disposition", str6);
        }
        String str7 = this.rspContentEncoding;
        if (str7 != null) {
            this.queryParameters.put("response-content-encoding", str7);
        }
        return super.getQueryString();
    }

    public Range getRange() {
        return this.range;
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public RequestBodySerializer getRequestBody() {
        return null;
    }

    public String getRspCacheControl() {
        return this.rspCacheControl;
    }

    public String getRspContentDispositon() {
        return this.rspContentDisposition;
    }

    public String getRspContentEncoding() {
        return this.rspContentEncoding;
    }

    public String getRspContentLanguage() {
        return this.rspContentLanguage;
    }

    public String getRspContentType() {
        return this.rspContentType;
    }

    public String getRspExpires() {
        return this.rspExpires;
    }

    public String getSaveFileName() {
        return this.saveFileName;
    }

    public String getSavePath() {
        return this.savePath;
    }

    public void setFileOffset(long j) {
        if (j > 0) {
            this.fileOffset = j;
        }
    }

    public void setIfMatch(String str) {
        if (str != null) {
            addHeader(COSRequestHeaderKey.IF_MATCH, str);
        }
    }

    public void setIfModifiedSince(String str) {
        if (str != null) {
            addHeader("If-Modified-Since", str);
        }
    }

    public void setIfNONEMatch(String str) {
        if (str != null) {
            addHeader("If-None-Match", str);
        }
    }

    public void setIfUnmodifiedSince(String str) {
        if (str != null) {
            addHeader(COSRequestHeaderKey.IF_UNMODIFIED_SINCE, str);
        }
    }

    public void setProgressListener(CosXmlProgressListener cosXmlProgressListener) {
        this.progressListener = cosXmlProgressListener;
    }

    public void setRange(long j, long j2) {
        if (j < 0) {
            j = 0;
        }
        Range range = new Range(j, j2);
        addHeader("Range", range.getRange());
        this.range = range;
    }

    public void setRspCacheControl(String str) {
        this.rspCacheControl = str;
    }

    public void setRspContentDispositon(String str) {
        this.rspContentDisposition = str;
    }

    public void setRspContentEncoding(String str) {
        this.rspContentEncoding = str;
    }

    public void setRspContentLanguage(String str) {
        this.rspContentLanguage = str;
    }

    public void setRspContentType(String str) {
        this.rspContentType = str;
    }

    public void setRspExpires(String str) {
        this.rspExpires = str;
    }

    public void setSaveFileName(String str) {
        this.saveFileName = str;
    }

    public void setSavePath(String str) {
        this.savePath = str;
    }

    public void setTrafficLimit(long j) {
        addHeader("x-cos-traffic-limit", String.valueOf(j));
    }

    public void setVersionId(String str) {
        this.versionId = str;
    }

    public GetObjectRequest(String str, String str2, String str3, String str4) {
        super(str, str2);
        this.savePath = str3;
        this.saveFileName = str4;
    }

    public void setRange(long j) {
        setRange(j, -1L);
    }
}
