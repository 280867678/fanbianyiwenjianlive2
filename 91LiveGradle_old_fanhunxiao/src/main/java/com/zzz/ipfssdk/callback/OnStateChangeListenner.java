package com.zzz.ipfssdk.callback;

import com.zzz.ipfssdk.callback.exception.CodeState;

public interface OnStateChangeListenner {
    void onException(CodeState codeState);

    void onIniting();

    void onInitted();
}
