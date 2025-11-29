package com.tencent.qcloud.tim.uikit.component.indexlib.IndexBar.bean;

import com.tencent.qcloud.tim.uikit.component.indexlib.suspension.ISuspensionInterface;
import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class BaseIndexBean implements ISuspensionInterface, Serializable {
    private String baseIndexTag;

    @Override // com.tencent.qcloud.tim.uikit.component.indexlib.suspension.ISuspensionInterface
    public boolean isShowSuspension() {
        return true;
    }

    public String getBaseIndexTag() {
        return this.baseIndexTag;
    }

    public BaseIndexBean setBaseIndexTag(String str) {
        this.baseIndexTag = str;
        return this;
    }

    @Override // com.tencent.qcloud.tim.uikit.component.indexlib.suspension.ISuspensionInterface
    public String getSuspensionTag() {
        return this.baseIndexTag;
    }
}
