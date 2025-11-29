package com.kunminx.architecture.p032ui.callback;

@Deprecated
/* renamed from: com.kunminx.architecture.ui.callback.UnPeekLiveDataV3 */
/* loaded from: classes6.dex */
public class UnPeekLiveDataV3<T> extends ProtectedUnPeekLiveDataV3<T> {
    @Override // androidx.lifecycle.LiveData
    public void postValue(T t) {
        super.postValue(t);
    }

    @Override // com.kunminx.architecture.p032ui.callback.ProtectedUnPeekLiveDataV3, androidx.lifecycle.LiveData
    public void setValue(T t) {
        super.setValue(t);
    }
}
