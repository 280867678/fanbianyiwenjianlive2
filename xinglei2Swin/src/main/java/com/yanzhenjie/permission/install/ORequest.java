package com.yanzhenjie.permission.install;

import com.yanzhenjie.permission.PermissionActivity;
import com.yanzhenjie.permission.PermissionActivity.RequestListener;
import com.yanzhenjie.permission.RequestExecutor;
import com.yanzhenjie.permission.source.Source;
import com.yanzhenjie.permission.util.MainExecutor;

class ORequest extends BaseRequest implements RequestExecutor, RequestListener {
    private static final MainExecutor EXECUTOR = new MainExecutor();
    private Source mSource;

    ORequest(Source source) {
        super(source);
        this.mSource = source;
    }

    public void start() {
        if (this.mSource.canRequestPackageInstalls()) {
            callbackSucceed();
            install();
            return;
        }
        showRationale(this);
    }

    public void execute() {
        PermissionActivity.requestInstall(this.mSource.getContext(), this);
    }

    public void cancel() {
        callbackFailed();
    }

    public void onRequestCallback() {
        EXECUTOR.postDelayed(new Runnable() {
            public void run() {
                ORequest.this.dispatchCallback();
            }
        }, 100);
    }

    private void dispatchCallback() {
        if (this.mSource.canRequestPackageInstalls()) {
            callbackSucceed();
            install();
            return;
        }
        callbackFailed();
    }
}
