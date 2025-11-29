package com.alibaba.fastjson.asm;

/* loaded from: classes.dex */
public class MethodCollector {
    public boolean debugInfoPresent;
    public final int ignoreCount;
    public final int paramCount;
    public final StringBuilder result = new StringBuilder();
    public int currentParameter = 0;

    public MethodCollector(int i, int i2) {
        this.ignoreCount = i;
        this.paramCount = i2;
        boolean z = false;
        this.debugInfoPresent = i2 == 0 ? true : z;
    }

    public String getResult() {
        return this.result.length() != 0 ? this.result.substring(1) : "";
    }

    public void visitLocalVariable(String str, int i) {
        int i2 = this.ignoreCount;
        if (i >= i2 && i < i2 + this.paramCount) {
            if (!str.equals("arg" + this.currentParameter)) {
                this.debugInfoPresent = true;
            }
            this.result.append(',');
            this.result.append(str);
            this.currentParameter++;
        }
    }
}
