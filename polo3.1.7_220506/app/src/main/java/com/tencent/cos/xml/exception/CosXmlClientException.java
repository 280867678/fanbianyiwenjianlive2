package com.tencent.cos.xml.exception;

import com.tencent.cos.xml.common.ClientErrorCode;
import com.tencent.qcloud.core.common.QCloudClientException;

/* loaded from: classes2.dex */
public class CosXmlClientException extends QCloudClientException {
    public static final long serialVersionUID = 1;
    public final int errorCode;

    public CosXmlClientException(int i, String str) {
        super(str);
        this.errorCode = ClientErrorCode.m12504to(i).getCode();
    }

    public CosXmlClientException(int i, String str, Throwable th) {
        super(str, th);
        this.errorCode = ClientErrorCode.m12504to(i).getCode();
    }

    public CosXmlClientException(int i, Throwable th) {
        super(th);
        this.errorCode = ClientErrorCode.m12504to(i).getCode();
    }
}
