package com.tencent.qcloud.core.auth;

import com.tencent.qcloud.core.http.HttpConfiguration;

/* loaded from: classes2.dex */
public class BasicQCloudCredentials implements QCloudLifecycleCredentials, QCloudRawCredentials {
    public final String keyTime;
    public final String secretId;
    public final String secretKey;
    public final String signKey;

    public BasicQCloudCredentials(String str, String str2, String str3, long j, long j2) {
        if (str == null) {
            throw new IllegalArgumentException("secretId cannot be null.");
        } else if (str2 == null) {
            throw new IllegalArgumentException("secretKey cannot be null.");
        } else if (str3 == null) {
            throw new IllegalArgumentException("signKey cannot be null.");
        } else if (j < j2) {
            this.secretId = str;
            this.secretKey = str2;
            this.signKey = str3;
            this.keyTime = Utils.handleTimeAccuracy(j) + ";" + Utils.handleTimeAccuracy(j2);
        } else {
            throw new IllegalArgumentException("beginTime must be less than expiredTime.");
        }
    }

    @Override // com.tencent.qcloud.core.auth.QCloudLifecycleCredentials
    public String getKeyTime() {
        return this.keyTime;
    }

    @Override // com.tencent.qcloud.core.auth.QCloudCredentials
    public String getSecretId() {
        return this.secretId;
    }

    @Override // com.tencent.qcloud.core.auth.QCloudRawCredentials
    public String getSecretKey() {
        return this.secretKey;
    }

    @Override // com.tencent.qcloud.core.auth.QCloudLifecycleCredentials
    public String getSignKey() {
        return this.signKey;
    }

    @Override // com.tencent.qcloud.core.auth.QCloudLifecycleCredentials
    public boolean isValid() {
        long deviceTimeWithOffset = HttpConfiguration.getDeviceTimeWithOffset();
        long[] parseKeyTimes = Utils.parseKeyTimes(this.keyTime);
        return deviceTimeWithOffset > parseKeyTimes[0] && deviceTimeWithOffset < parseKeyTimes[1] - 60;
    }

    public BasicQCloudCredentials(String str, String str2, String str3, String str4) {
        if (str == null) {
            throw new IllegalArgumentException("secretId cannot be null.");
        } else if (str2 == null) {
            throw new IllegalArgumentException("secretKey cannot be null.");
        } else if (str3 == null) {
            throw new IllegalArgumentException("signKey cannot be null.");
        } else if (str4 != null) {
            this.secretId = str;
            this.secretKey = str2;
            this.signKey = str3;
            this.keyTime = str4;
        } else {
            throw new IllegalArgumentException("keyTime cannot be null.");
        }
    }
}
