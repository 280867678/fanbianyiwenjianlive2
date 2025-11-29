package com.yanzhenjie.permission;

public interface Setting extends SettingService {

    public interface Action {
        void onAction();
    }

    Setting onComeback(Action action);

    void start();
}
