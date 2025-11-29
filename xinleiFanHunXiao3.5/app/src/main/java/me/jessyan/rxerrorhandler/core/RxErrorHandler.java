package me.jessyan.rxerrorhandler.core;

import android.content.Context;
import me.jessyan.rxerrorhandler.handler.ErrorHandlerFactory;
import me.jessyan.rxerrorhandler.handler.listener.ResponseErrorListener;

/* loaded from: classes12.dex */
public class RxErrorHandler {
    public final String TAG;
    private ErrorHandlerFactory mHandlerFactory;

    private RxErrorHandler(Builder builder) {
        this.TAG = RxErrorHandler.class.getSimpleName();
        this.mHandlerFactory = builder.errorHandlerFactory;
    }

    public static Builder builder() {
        return new Builder();
    }

    public ErrorHandlerFactory getHandlerFactory() {
        return this.mHandlerFactory;
    }

    /* loaded from: classes12.dex */
    public static final class Builder {
        private Context context;
        private ErrorHandlerFactory errorHandlerFactory;
        private ResponseErrorListener mResponseErrorListener;

        private Builder() {
        }

        public Builder with(Context context) {
            this.context = context;
            return this;
        }

        public Builder responseErrorListener(ResponseErrorListener responseErrorListener) {
            this.mResponseErrorListener = responseErrorListener;
            return this;
        }

        public RxErrorHandler build() {
            Context context = this.context;
            if (context != null) {
                ResponseErrorListener responseErrorListener = this.mResponseErrorListener;
                if (responseErrorListener != null) {
                    this.errorHandlerFactory = new ErrorHandlerFactory(context, responseErrorListener);
                    return new RxErrorHandler(this);
                }
                throw new IllegalStateException("ResponseErrorListener is required");
            }
            throw new IllegalStateException("Context is required");
        }
    }
}
