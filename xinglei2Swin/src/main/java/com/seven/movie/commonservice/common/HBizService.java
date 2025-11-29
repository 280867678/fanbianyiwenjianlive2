package com.seven.movie.commonservice.common;

import android.content.Context;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;

public class HBizService implements BizService {
    protected Context mContext;

    static /* synthetic */ void lambda$null$0(Disposable disposable) throws Exception {
    }

    public void init(Context context) {
        this.mContext = context;
    }

    public <T> ObservableTransformer<T, T> composeNewIO() {
        return -$$Lambda$HBizService$U2zAEyDavIiMNBISpnnl8I8okNI.INSTANCE;
    }
}
