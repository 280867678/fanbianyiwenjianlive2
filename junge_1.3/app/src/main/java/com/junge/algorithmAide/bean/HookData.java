package com.junge.algorithmAide.bean;

import b.a.a.a.a;
import java.io.Serializable;
import java.util.Comparator;

/* loaded from: classes.dex */
public class HookData implements Comparator, Serializable {
    private static final long serialVersionUID = 1;
    private String className;
    private Long id;
    private boolean isConstructor;
    private boolean isIntercept;
    private String methodName;
    private String parameterSign;
    private String result;
    private long time;

    public HookData() {
    }

    public HookData(String str) {
        this.methodName = str;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return Long.compare(((HookData) obj).time, ((HookData) obj2).time);
    }

    public String getClassName() {
        return this.className;
    }

    public Long getId() {
        return this.id;
    }

    public String getMethodName() {
        return this.methodName;
    }

    public String getParameterSign() {
        return this.parameterSign;
    }

    public String getResult() {
        return this.result;
    }

    public long getTime() {
        return this.time;
    }

    public boolean isConstructor() {
        return this.isConstructor;
    }

    public boolean isIntercept() {
        return this.isIntercept;
    }

    public void setClassName(String str) {
        this.className = str;
    }

    public void setConstructor(boolean z) {
        this.isConstructor = z;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setIntercept(boolean z) {
        this.isIntercept = z;
    }

    public void setMethodName(String str) {
        this.methodName = str;
    }

    public void setParameterSign(String str) {
        this.parameterSign = str;
    }

    public void setResult(String str) {
        this.result = str;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public String toString() {
        StringBuilder i = a.i("HookData{time=");
        i.append(this.time);
        i.append(", methodName='");
        i.append(this.methodName);
        i.append('\'');
        i.append(", id=");
        i.append(this.id);
        i.append(", isConstructor=");
        i.append(this.isConstructor);
        i.append(", result='");
        i.append(this.result);
        i.append('\'');
        i.append(", className='");
        i.append(this.className);
        i.append('\'');
        i.append('}');
        return i.toString();
    }
}
