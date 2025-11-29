package com.kunminx.architecture.p032ui.callback;

/* renamed from: com.kunminx.architecture.ui.callback.UnPeekLiveData */
/* loaded from: classes6.dex */
public class UnPeekLiveData<T> extends ProtectedUnPeekLiveData<T> {
    @Override // androidx.lifecycle.LiveData
    public void postValue(T t) {
        super.postValue(t);
    }

    @Override // com.kunminx.architecture.p032ui.callback.ProtectedUnPeekLiveData, androidx.lifecycle.LiveData
    public void setValue(T t) {
        super.setValue(t);
    }
}
