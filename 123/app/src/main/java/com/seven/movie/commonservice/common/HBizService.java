package com.seven.movie.commonservice.common;

import android.content.Context;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;

/* loaded from: classes10.dex */
public class HBizService implements BizService {
    protected Context mContext;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$null$0(Disposable disposable) throws Exception {
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        this.mContext = context;
    }

    public <T> ObservableTransformer<T, T> composeNewIO() {
        return $$Lambda$HBizService$U2zAEyDavIiMNBISpnnl8I8okNI.INSTANCE;
    }
}
