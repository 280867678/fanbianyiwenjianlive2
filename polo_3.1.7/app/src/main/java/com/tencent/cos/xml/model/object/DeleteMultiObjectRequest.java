package com.tencent.cos.xml.model.object;

import android.text.TextUtils;
import com.tencent.cos.xml.CosXmlServiceConfig;
import com.tencent.cos.xml.common.ClientErrorCode;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.model.tag.Delete;
import com.tencent.cos.xml.transfer.XmlBuilder;
import com.tencent.qcloud.core.auth.STSCredentialScope;
import com.tencent.qcloud.core.http.RequestBodySerializer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes2.dex */
public final class DeleteMultiObjectRequest extends ObjectRequest {
    public Delete delete = new Delete();

    public DeleteMultiObjectRequest(String str, List<String> list) {
        super(str, null);
        this.delete.deleteObjects = new ArrayList();
        setObjectList(list);
    }

    @Override // com.tencent.cos.xml.model.object.ObjectRequest, com.tencent.cos.xml.model.CosXmlRequest
    public void checkParameters() throws CosXmlClientException {
        if (this.requestURL == null) {
            if (this.bucket == null) {
                throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "bucket must not be null");
            } else if (this.delete.deleteObjects.size() == 0) {
                throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "object（null or empty) is invalid");
            }
        }
    }

    public Delete getDelete() {
        return this.delete;
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public String getMethod() {
        return "POST";
    }

    @Override // com.tencent.cos.xml.model.object.ObjectRequest, com.tencent.cos.xml.model.CosXmlRequest
    public String getPath(CosXmlServiceConfig cosXmlServiceConfig) {
        return cosXmlServiceConfig.getUrlPath(this.bucket, "/");
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public Map<String, String> getQueryString() {
        this.queryParameters.put("delete", null);
        return this.queryParameters;
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public RequestBodySerializer getRequestBody() throws CosXmlClientException {
        try {
            return RequestBodySerializer.string("application/xml", XmlBuilder.buildDelete(this.delete));
        } catch (IOException e2) {
            throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), e2);
        } catch (XmlPullParserException e3) {
            throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), e3);
        }
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public STSCredentialScope[] getSTSCredentialScope(CosXmlServiceConfig cosXmlServiceConfig) {
        STSCredentialScope[] sTSCredentialScopeArr = new STSCredentialScope[this.delete.deleteObjects.size()];
        int i2 = 0;
        for (Delete.DeleteObject deleteObject : this.delete.deleteObjects) {
            i2++;
            sTSCredentialScopeArr[i2] = new STSCredentialScope("name/cos:DeleteObject", cosXmlServiceConfig.getBucket(this.bucket), cosXmlServiceConfig.getRegion(), deleteObject.key);
        }
        return sTSCredentialScopeArr;
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public boolean isNeedMD5() {
        return true;
    }

    public void setObjectList(String str) {
        if (!TextUtils.isEmpty(str) && str != null) {
            if (str.startsWith("/")) {
                str = str.substring(1);
            }
            Delete.DeleteObject deleteObject = new Delete.DeleteObject();
            deleteObject.key = str;
            this.delete.deleteObjects.add(deleteObject);
        }
    }

    public void setQuiet(boolean z) {
        this.delete.quiet = z;
    }

    public DeleteMultiObjectRequest(String str) {
        super(str, null);
        this.delete.deleteObjects = new ArrayList();
    }

    public void setObjectList(String str, String str2) {
        if (!TextUtils.isEmpty(str) && str != null) {
            if (str.startsWith("/")) {
                str = str.substring(1);
            }
            Delete.DeleteObject deleteObject = new Delete.DeleteObject();
            deleteObject.key = str;
            if (str2 != null) {
                deleteObject.versionId = str2;
            }
            this.delete.deleteObjects.add(deleteObject);
        }
    }

    public void setObjectList(List<String> list) {
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                Delete.DeleteObject deleteObject = new Delete.DeleteObject();
                String str = list.get(i2);
                if (!TextUtils.isEmpty(str)) {
                    if (str.startsWith("/")) {
                        deleteObject.key = str.substring(1);
                    } else {
                        deleteObject.key = str;
                    }
                    this.delete.deleteObjects.add(deleteObject);
                }
            }
        }
    }

    public void setObjectList(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                Delete.DeleteObject deleteObject = new Delete.DeleteObject();
                String key = entry.getKey();
                String value = entry.getValue();
                if (!TextUtils.isEmpty(key)) {
                    if (key.startsWith("/")) {
                        deleteObject.key = key.substring(1);
                    } else {
                        deleteObject.key = key;
                    }
                    if (value != null) {
                        deleteObject.versionId = value;
                    }
                    this.delete.deleteObjects.add(deleteObject);
                }
            }
        }
    }
}
