package com.one.cucumber.entity;

import android.text.TextUtils;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.net.NetUtils;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10680c;
import com.xiaomi.mipush.sdk.C16737c;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;

/* loaded from: classes4.dex */
public class NetReportEntity {
    private String domainError;
    private String domainTimeout;
    private String fulVersion;
    private String log;
    private String logError;
    private String logTimeout;
    private String okError;
    private String okTimeout;
    private String picTimeout;
    private long userId;
    private String videoTimeout;
    private long time = System.currentTimeMillis();
    private String brand = C10680c.m36285j();
    private String model = C10680c.m36287i();
    private int signal = NetUtils.getNetworkState(BaseApplication.application());
    private String operator = NetUtils.getOperatorName(BaseApplication.application());

    public NetReportEntity() {
        try {
            this.userId = C10633an.m36595a().m36558l().getUserId();
        } catch (Exception unused) {
            this.userId = 0L;
        }
        try {
            this.fulVersion = "v" + C10680c.m36265t() + AbstractC17582d.f55805a + Integer.parseInt(C8915i.f29237c.replace("dd", ""));
            if (C10633an.m36595a().m36551s() != -1) {
                this.fulVersion += AbstractC17582d.f55805a + C10633an.m36595a().m36551s();
            }
        } catch (Exception unused2) {
            this.fulVersion = "";
        }
    }

    public long getUserId() {
        return this.userId;
    }

    public void setUserId(long j) {
        this.userId = j;
    }

    public String getFulVersion() {
        return this.fulVersion;
    }

    public void setFulVersion(String str) {
        this.fulVersion = str;
    }

    public long getTime() {
        return this.time;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public String getBrand() {
        return this.brand;
    }

    public void setBrand(String str) {
        this.brand = str;
    }

    public String getModel() {
        return this.model;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public int getSignal() {
        return this.signal;
    }

    public void setSignal(int i) {
        this.signal = i;
    }

    public String getOperator() {
        return this.operator;
    }

    public void setOperator(String str) {
        this.operator = str;
    }

    public String getOkTimeout() {
        return this.okTimeout;
    }

    public void setOkTimeout(String str) {
        this.okTimeout = str;
    }

    public String getOkError() {
        return this.okError;
    }

    public void setOkError(String str) {
        this.okError = str;
    }

    public String getPicTimeout() {
        return this.picTimeout;
    }

    public void setPicTimeout(String str) {
        this.picTimeout = str;
    }

    public String getVideoTimeout() {
        return this.videoTimeout;
    }

    public void setVideoTimeout(String str) {
        this.videoTimeout = str;
    }

    public String getDomainTimeout() {
        return this.domainTimeout;
    }

    public void setDomainTimeout(String str) {
        this.domainTimeout = str;
    }

    public String getDomainError() {
        return this.domainError;
    }

    public void setDomainError(String str) {
        this.domainError = str;
    }

    public String getLogTimeout() {
        return this.logTimeout;
    }

    public void setLogTimeout(String str) {
        this.logTimeout = str;
    }

    public String getLogError() {
        return this.logError;
    }

    public void setLogError(String str) {
        this.logError = str;
    }

    public void addLogTimeout(String str) {
        if (TextUtils.isEmpty(this.logTimeout)) {
            this.logTimeout = str;
        } else if (!this.logTimeout.contains(str)) {
            this.logTimeout += C16737c.f52602r + str;
        }
    }

    public void addLogError(String str, String str2) {
        if (TextUtils.isEmpty(this.logError)) {
            this.logError = str;
        } else if (!this.logError.contains(str)) {
            this.logError += C16737c.f52602r + str;
        }
        addLog(str2);
    }

    public void addOkTimeout(String str) {
        if (TextUtils.isEmpty(this.okTimeout)) {
            this.okTimeout = str;
            return;
        }
        this.okTimeout += C16737c.f52602r + str;
    }

    public void addOkError(String str) {
        if (TextUtils.isEmpty(this.okError)) {
            this.okError = str;
            return;
        }
        this.okError += C16737c.f52602r + str;
    }

    public void addPicTimeout(String str) {
        if (TextUtils.isEmpty(this.picTimeout)) {
            this.picTimeout = str;
            return;
        }
        this.picTimeout += C16737c.f52602r + str;
    }

    public void addVideoTimeout(String str) {
        if (TextUtils.isEmpty(this.videoTimeout)) {
            this.videoTimeout = str;
            return;
        }
        this.videoTimeout += C16737c.f52602r + str;
    }

    public void addDomainTimeout(String str) {
        if (TextUtils.isEmpty(this.domainTimeout)) {
            this.domainTimeout = str;
        } else if (!this.domainTimeout.contains(str)) {
            this.domainTimeout += C16737c.f52602r + str;
        }
    }

    public void addDomainError(String str, String str2) {
        if (TextUtils.isEmpty(this.domainError)) {
            this.domainError = str;
        } else if (!this.domainError.contains(str)) {
            this.domainError += C16737c.f52602r + str;
        }
        addLog(str2);
    }

    public void addLog(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(this.log)) {
                this.log = str;
            } else if (!this.log.contains(str) && this.log.length() + str.length() <= 2000) {
                this.log += C16737c.f52602r + str;
            }
        }
    }

    public String getLog() {
        return this.log;
    }

    public void setLog(String str) {
        this.log = str;
    }
}
