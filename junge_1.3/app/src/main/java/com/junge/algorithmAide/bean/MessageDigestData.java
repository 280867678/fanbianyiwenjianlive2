package com.junge.algorithmAide.bean;

import java.util.Date;

/* loaded from: classes.dex */
public class MessageDigestData extends HookData {
    private String callStack;
    private Long id;
    private String methodName;
    private String paramBase64;
    private String paramText;
    private String results;
    private long time;

    public MessageDigestData() {
        this.methodName = "";
        this.results = "";
        this.callStack = "";
        this.paramText = "";
        this.paramBase64 = "";
    }

    public MessageDigestData(Long l, String str, String str2, String str3, String str4, String str5, long j) {
        this.methodName = "";
        this.results = "";
        this.callStack = "";
        this.paramText = "";
        this.paramBase64 = "";
        this.id = l;
        this.methodName = str;
        this.results = str2;
        this.callStack = str3;
        this.paramText = str4;
        this.paramBase64 = str5;
        this.time = j;
        super.setTime(j);
        super.setMethodName(str);
        super.setId(l);
    }

    public MessageDigestData(String str, String str2, String str3, String str4, String str5) {
        this.methodName = "";
        this.results = "";
        this.callStack = "";
        this.paramText = "";
        this.paramBase64 = "";
        this.methodName = str;
        this.paramText = str2;
        this.paramBase64 = str3;
        this.results = str4;
        this.callStack = str5;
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

    @Override // com.junge.algorithmAide.bean.HookData
    public String getMethodName() {
        return this.methodName;
    }

    public String getParamBase64() {
        return this.paramBase64;
    }

    public String getParamText() {
        return this.paramText;
    }

    public String getResults() {
        return this.results;
    }

    @Override // com.junge.algorithmAide.bean.HookData
    public long getTime() {
        return this.time;
    }

    public void setCallStack(String str) {
        this.callStack = str;
    }

    @Override // com.junge.algorithmAide.bean.HookData
    public void setId(Long l) {
        this.id = l;
    }

    @Override // com.junge.algorithmAide.bean.HookData
    public void setMethodName(String str) {
        this.methodName = str;
    }

    public void setParamBase64(String str) {
        this.paramBase64 = str;
    }

    public void setParamText(String str) {
        this.paramText = str;
    }

    public void setResults(String str) {
        this.results = str;
    }

    @Override // com.junge.algorithmAide.bean.HookData
    public void setTime(long j) {
        this.time = j;
    }

    @Override // com.junge.algorithmAide.bean.HookData
    public String toString() {
        return this.methodName.toLowerCase() + this.results + this.paramText.toLowerCase() + this.paramBase64.toLowerCase();
    }
}
