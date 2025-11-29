package com.junge.algorithmAide.bean;

import android.util.Base64;
import b.a.a.a.a;
import java.util.Date;

/* loaded from: classes.dex */
public class CipherData extends HookData {
    private String callStack;
    private Long id;
    private String ivBase64;
    private String keyBase64;
    private String keyType;
    private String methodName;
    private String paramBase64;
    private String resultsBase64;
    private long time;
    private int type;

    public CipherData() {
        this.methodName = "";
        this.resultsBase64 = "";
        this.callStack = "";
        this.paramBase64 = "";
        this.keyBase64 = "";
        this.ivBase64 = "";
        this.keyType = "";
    }

    public CipherData(Long l, String str, String str2, String str3, String str4, String str5, String str6, int i, long j, String str7) {
        this.methodName = "";
        this.resultsBase64 = "";
        this.callStack = "";
        this.paramBase64 = "";
        this.keyBase64 = "";
        this.ivBase64 = "";
        this.keyType = "";
        this.id = l;
        this.methodName = str;
        this.resultsBase64 = str2;
        this.callStack = str3;
        this.paramBase64 = str4;
        this.keyBase64 = str5;
        this.ivBase64 = str6;
        this.type = i;
        this.time = j;
        this.keyType = str7;
        super.setTime(j);
        super.setMethodName(str);
        super.setId(l);
    }

    public CipherData(String str) {
        this.methodName = "";
        this.resultsBase64 = "";
        this.callStack = "";
        this.paramBase64 = "";
        this.keyBase64 = "";
        this.ivBase64 = "";
        this.keyType = "";
        this.methodName = str;
        long time = new Date().getTime();
        this.time = time;
        super.setTime(time);
        super.setMethodName(str);
    }

    public String getCallStack() {
        return this.callStack;
    }

    @Override // com.junge.algorithmAide.bean.HookData
    public Long getId() {
        return this.id;
    }

    public String getIvBase64() {
        return this.ivBase64;
    }

    public String getKeyBase64() {
        return this.keyBase64;
    }

    public String getKeyType() {
        return this.keyType;
    }

    @Override // com.junge.algorithmAide.bean.HookData
    public String getMethodName() {
        return this.methodName;
    }

    public String getParamBase64() {
        return this.paramBase64;
    }

    public String getResultsBase64() {
        return this.resultsBase64;
    }

    @Override // com.junge.algorithmAide.bean.HookData
    public long getTime() {
        return this.time;
    }

    public int getType() {
        return this.type;
    }

    public void setCallStack(String str) {
        this.callStack = str;
    }

    @Override // com.junge.algorithmAide.bean.HookData
    public void setId(Long l) {
        this.id = l;
    }

    public void setIvBase64(String str) {
        this.ivBase64 = str;
    }

    public void setKeyBase64(String str) {
        this.keyBase64 = str;
    }

    public void setKeyType(String str) {
        this.keyType = str;
    }

    @Override // com.junge.algorithmAide.bean.HookData
    public void setMethodName(String str) {
        this.methodName = str;
    }

    public void setParamBase64(String str) {
        this.paramBase64 = str;
    }

    public void setResultsBase64(String str) {
        this.resultsBase64 = str;
    }

    public void setTime(int i) {
        this.time = i;
    }

    @Override // com.junge.algorithmAide.bean.HookData
    public void setTime(long j) {
        this.time = j;
    }

    public void setType(int i) {
        this.type = i;
    }

    @Override // com.junge.algorithmAide.bean.HookData
    public String toString() {
        if (this.keyType == null) {
            this.keyType = "";
        }
        StringBuilder i = a.i(this.methodName.toLowerCase() + (this.resultsBase64.toLowerCase() + this.paramBase64.toLowerCase() + this.keyBase64.toLowerCase() + this.ivBase64.toLowerCase()));
        i.append(new String(Base64.decode(this.resultsBase64, 0)).toLowerCase());
        StringBuilder i2 = a.i(i.toString());
        i2.append(new String(Base64.decode(this.paramBase64, 0)).toLowerCase());
        StringBuilder i3 = a.i(i2.toString());
        i3.append(new String(Base64.decode(this.keyBase64, 0)).toLowerCase());
        StringBuilder i4 = a.i(i3.toString());
        i4.append(new String(Base64.decode(this.ivBase64, 0)).toLowerCase());
        StringBuilder i5 = a.i(i4.toString());
        i5.append(this.keyType.toLowerCase());
        return i5.toString();
    }
}
