package com.yanzhenjie.permission.runtime.setting;

import com.yanzhenjie.permission.PermissionActivity;
import com.yanzhenjie.permission.PermissionActivity.RequestListener;
import com.yanzhenjie.permission.Setting;
import com.yanzhenjie.permission.Setting.Action;
import com.yanzhenjie.permission.source.Source;
import com.yanzhenjie.permission.util.MainExecutor;

public class RuntimeSetting implements Setting, RequestListener {
    private static final MainExecutor EXECUTOR = new MainExecutor();
    private Action mComeback;
    private Source mSource;

    public void cancel() {
    }

    public RuntimeSetting(Source source) {
        this.mSource = source;
    }

    public void execute() {
        new RuntimeSettingPage(this.mSource).start(-1);
    }

    public void execute(int i) {
        new RuntimeSettingPage(this.mSource).start(i);
    }

    public Setting onComeback(Action action) {
        this.mComeback = action;
        return this;
    }

    public void start() {
        PermissionActivity.permissionSetting(this.mSource.getContext(), this);
    }

    public void onRequestCallback() {
        EXECUTOR.postDelayed(new Runnable() {
            public void run() {
                if (RuntimeSetting.this.mComeback != null) {
                    RuntimeSetting.this.mComeback.onAction();
                }
            }
        }, 100);
    }
}
