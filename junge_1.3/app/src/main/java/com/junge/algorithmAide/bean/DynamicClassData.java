package com.junge.algorithmAide.bean;

import b.b.b.i;
import java.util.ArrayList;
import java.util.Date;

/* loaded from: classes.dex */
public class DynamicClassData extends HookData {
    private String callStack;
    private String className;
    private Long id;
    private String methodName;
    private String param;
    private String results;
    private long time;

    public DynamicClassData() {
        this.className = "";
        this.methodName = "";
        this.results = "";
        this.callStack = "";
        this.param = "";
    }

    public DynamicClassData(Long l, String str, String str2, String str3, String str4, String str5, long j) {
        super(str2);
        this.className = "";
        this.methodName = "";
        this.results = "";
        this.callStack = "";
        this.param = "";
        this.id = l;
        this.className = str;
        this.methodName = str2;
        this.results = str3;
        this.callStack = str4;
        this.param = str5;
        this.time = j;
        super.setTime(j);
        super.setMethodName(str2);
        super.setId(l);
    }

    public DynamicClassData(String str, String str2, ParamData paramData, String str3, ArrayList<ParamData> arrayList) {
        this.className = "";
        this.methodName = "";
        this.results = "";
        this.callStack = "";
        this.param = "";
        this.className = str;
        this.methodName = str2;
        this.results = new i().e(paramData);
        this.callStack = str3;
        this.param = new i().e(arrayList);
        long time = new Date().getTime();
        this.time = time;
        super.setTime(time);
        super.setMethodName(str2);
    }

    public String getCallStack() {
        return this.callStack;
    }

    @Override // com.junge.algorithmAide.bean.HookData
    public String getClassName() {
        return this.className;
    }

    @Override // com.junge.algorithmAide.bean.HookData
    public Long getId() {
        return this.id;
    }

    @Override // com.junge.algorithmAide.bean.HookData
    public String getMethodName() {
        return this.methodName;
    }

    public String getParam() {
        return this.param;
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
    public void setClassName(String str) {
        this.className = str;
    }

    @Override // com.junge.algorithmAide.bean.HookData
    public void setId(Long l) {
        this.id = l;
    }

    @Override // com.junge.algorithmAide.bean.HookData
    public void setMethodName(String str) {
        this.methodName = str;
    }

    public void setParam(String str) {
        this.param = str;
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
        return this.className.toLowerCase() + this.methodName.toLowerCase() + this.results.toLowerCase() + this.param.toLowerCase();
    }
}
