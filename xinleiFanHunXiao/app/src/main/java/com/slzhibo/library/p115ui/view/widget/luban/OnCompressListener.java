package com.slzhibo.library.p115ui.view.widget.luban;

import java.io.File;

/* renamed from: com.slzhibo.library.ui.view.widget.luban.OnCompressListener */
/* loaded from: classes11.dex */
public interface OnCompressListener {
    void onError(Throwable th);

    void onStart();

    void onSuccess(File file);
}
