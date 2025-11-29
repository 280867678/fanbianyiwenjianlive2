package com.yanzhenjie.permission.overlay;

import com.yanzhenjie.permission.PermissionActivity;
import com.yanzhenjie.permission.PermissionActivity.RequestListener;
import com.yanzhenjie.permission.RequestExecutor;
import com.yanzhenjie.permission.source.Source;
import com.yanzhenjie.permission.util.MainExecutor;

class MRequest extends BaseRequest implements RequestExecutor, RequestListener {
    private static final MainExecutor EXECUTOR = new MainExecutor();
    private Source mSource;

    MRequest(Source source) {
        super(source);
        this.mSource = source;
    }

    public void start() {
        if (this.mSource.canDrawOverlays()) {
            dispatchCallback();
        } else {
            showRationale(this);
        }
    }

    public void execute() {
        PermissionActivity.requestOverlay(this.mSource.getContext(), this);
    }

    public void cancel() {
        callbackFailed();
    }

    public void onRequestCallback() {
        EXECUTOR.postDelayed(new Runnable() {
            public void run() {
                MRequest.this.dispatchCallback();
            }
        }, 100);
    }

    private void dispatchCallback() {
        if (this.mSource.canDrawOverlays() && BaseRequest.tryDisplayDialog(this.mSource.getContext())) {
            callbackSucceed();
        } else {
            callbackFailed();
        }
    }
}
