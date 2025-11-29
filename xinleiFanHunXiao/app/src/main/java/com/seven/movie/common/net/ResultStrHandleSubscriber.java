package com.seven.movie.common.net;

import android.content.Context;
import com.google.gson.GsonBuilder;
import com.seven.movie.commonservice.api.BaseRep;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.lang.reflect.Type;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;
import me.jessyan.rxerrorhandler.handler.ErrorHandlerFactory;

/* loaded from: classes10.dex */
public abstract class ResultStrHandleSubscriber<E> implements Observer<String> {
    private boolean isNeedBase;
    private Type jsonType;
    private Context mContext;
    private RxErrorHandler mErrorHandler;
    private ErrorHandlerFactory mHandlerFactory;

    @Override // io.reactivex.Observer
    public void onComplete() {
    }

    public void onErrorHandlerCode(String str) {
        if (str == null) {
        }
    }

    public void onErrorHandlerMsg(String str) {
    }

    public void onResourceChange(String str) {
    }

    @Override // io.reactivex.Observer
    public void onSubscribe(Disposable disposable) {
    }

    public abstract void onSuccessHandler(E e) throws Exception;

    public void onSuccessHandlerBase(BaseRep baseRep) {
    }

    public ResultStrHandleSubscriber(Context context, RxErrorHandler rxErrorHandler) {
        this.isNeedBase = false;
        this.mHandlerFactory = rxErrorHandler.getHandlerFactory();
    }

    public ResultStrHandleSubscriber(Context context, RxErrorHandler rxErrorHandler, Type type) {
        this.isNeedBase = false;
        this.mHandlerFactory = rxErrorHandler.getHandlerFactory();
        this.jsonType = type;
    }

    public ResultStrHandleSubscriber(Context context, RxErrorHandler rxErrorHandler, boolean z, Type type) {
        this.isNeedBase = false;
        this.mHandlerFactory = rxErrorHandler.getHandlerFactory();
        this.jsonType = type;
        this.isNeedBase = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onNext(String str) {
        try {
            BaseRep baseRep = (BaseRep) new GsonBuilder().serializeNulls().create().fromJson(str, this.jsonType);
            if (baseRep.isSuccess()) {
                if (this.isNeedBase) {
                    onSuccessHandlerBase(baseRep);
                }
                onSuccessHandler(baseRep.getData());
            } else if (baseRep.getCode().equals("0000")) {
                onResourceChange(baseRep.getDescription());
            } else {
                onErrorHandlerCode(baseRep.getCode());
                StringBuilder sb = new StringBuilder();
                sb.append(baseRep.getDescription());
                Object[] objArr = new Object[1];
                objArr[0] = baseRep.getCode() != null ? baseRep.getCode() : "unknown";
                sb.append(String.format("(错误码:%s)", objArr));
                onErrorHandlerMsg(sb.toString());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        th.printStackTrace();
        onErrorHandlerCode(th.getMessage());
        onComplete();
        this.mHandlerFactory.handleError(th);
    }
}
