package com.niming.framework.net;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alipay.sdk.util.C1705g;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.framework.p291a.JSONUtil;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class Result implements Serializable {
    private int code;
    private String data;
    private String handshake;
    private boolean isOk;
    private String message;
    private String result;

    public String getHandshake() {
        return this.handshake;
    }

    public void setHandshake(String str) {
        this.handshake = str;
    }

    public String getData() {
        return this.data;
    }

    public void setData(String str) {
        this.data = str;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public String getResult() {
        return this.result;
    }

    public void setResult(String str) {
        this.result = str;
    }

    public boolean isOk() {
        int i = this.code;
        this.isOk = i == 200 || i == 0;
        return this.isOk;
    }

    public String getDataStr(String str) {
        return !TextUtils.isEmpty(this.data) ? JSON.parseObject(this.data).getString(str) : "";
    }

    public String getResultStr(String str) {
        return !TextUtils.isEmpty(this.result) ? JSON.parseObject(this.result).getString(str) : "";
    }

    public List getList(String str, Class cls) {
        return JSONUtil.m12168b(getResultStr(str), cls);
    }

    public <T> List<T> getList(Class cls) {
        if (ObjectUtils.m30699b((CharSequence) this.result)) {
            return JSONUtil.m12168b(this.result, cls);
        }
        return null;
    }

    public String toJsonStr() {
        return "{\"code\":" + this.code + ",\"message\":" + this.message + ",\"result\":" + this.result + C1705g.f11538d;
    }
}
