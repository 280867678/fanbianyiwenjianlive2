package com.cxw.comment.ext;

import androidx.lifecycle.MutableLiveData;

/* loaded from: classes3.dex */
public final class BooleanLiveData extends MutableLiveData<Boolean> {
    /* renamed from: OooO00o */
    public Boolean getValue() {
        Boolean bool = (Boolean) super.getValue();
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }
}
