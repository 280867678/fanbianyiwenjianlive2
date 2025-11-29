package com.seven.movie.commonservice.user.listener;

public interface LoadDialogListener {
    void hiddenDialog();

    void onError(String str);

    void showDialog();
}
