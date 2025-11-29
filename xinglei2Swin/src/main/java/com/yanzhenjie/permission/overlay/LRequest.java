package com.yanzhenjie.permission.overlay;

import com.yanzhenjie.permission.PermissionActivity;
import com.yanzhenjie.permission.PermissionActivity.RequestListener;
import com.yanzhenjie.permission.RequestExecutor;
import com.yanzhenjie.permission.source.Source;
import com.yanzhenjie.permission.util.MainExecutor;

class LRequest extends BaseRequest implements RequestExecutor, RequestListener {
    private static final MainExecutor EXECUTOR = new MainExecutor();
    private Source mSource;

    LRequest(Source source) {
        super(source);
        this.mSource = source;
    }

    public void start() {
        if (BaseRequest.tryDisplayDialog(this.mSource.getContext())) {
            callbackSucceed();
        } else {
            showRationale(this);
        }
    }

    public void execute() {
        PermissionActivity.requestAlertWindow(this.mSource.getContext(), this);
    }

    public void cancel() {
        callbackFailed();
    }

    public void onRequestCallback() {
        EXECUTOR.postDelayed(new Runnable() {
            public void run() {
                LRequest.this.dispatchCallback();
            }
        }, 100);
    }

    private void dispatchCallback() {
        if (BaseRequest.tryDisplayDialog(this.mSource.getContext())) {
            callbackSucceed();
        } else {
            callbackFailed();
        }
    }
}
