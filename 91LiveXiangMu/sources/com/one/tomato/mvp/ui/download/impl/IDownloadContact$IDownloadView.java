package com.one.tomato.mvp.ui.download.impl;

import com.one.tomato.entity.db.VideoDownload;
import com.one.tomato.mvp.base.view.IBaseView;
import java.util.ArrayList;

/* compiled from: IDownloadContact.kt */
/* loaded from: classes3.dex */
public interface IDownloadContact$IDownloadView extends IBaseView {
    void setCachedSize(String[] strArr);

    void setDataFromDB(ArrayList<VideoDownload> arrayList);
}
