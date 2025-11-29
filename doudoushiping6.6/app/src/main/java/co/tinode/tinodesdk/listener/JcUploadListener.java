package co.tinode.tinodesdk.listener;

import co.tinode.tinodesdk.model.Drafty;

/* loaded from: classes2.dex */
public interface JcUploadListener {
    void onUploadSuccess(int i, Drafty drafty);

    void onUploadfail(int i, String str);
}
