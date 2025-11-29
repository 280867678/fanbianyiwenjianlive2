package co.tinode.tinodesdk.basic.advancedluban;

import java.io.File;

/* loaded from: classes3.dex */
public interface OnCompressListener {
    void onError(Throwable th);

    void onStart();

    void onSuccess(File file);
}
