package com.slzhibo.library.p095ui.view.widget.luban;

import java.io.File;

/* renamed from: com.slzhibo.library.ui.view.widget.luban.OnCompressListener */
public interface OnCompressListener {
    void onError(Throwable th);

    void onStart();

    void onSuccess(File file);
}
