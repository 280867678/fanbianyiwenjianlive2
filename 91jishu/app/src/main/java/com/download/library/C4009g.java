package com.download.library;

import android.net.Uri;
import com.download.library.AbstractC4028m;

/* renamed from: com.download.library.g */
/* loaded from: classes.dex */
public class C4009g implements AbstractC4008f, AbstractC4028m, AbstractC4013i {
    @Override // com.download.library.AbstractC4013i
    public void onDownloadStatusChanged(AbstractC4038q abstractC4038q, int i) {
    }

    @Override // com.download.library.AbstractC4028m
    public void onProgress(String str, long j, long j2, long j3) {
    }

    @Override // com.download.library.AbstractC4008f
    @AbstractC4028m.AbstractC4029a
    public boolean onResult(Throwable th, Uri uri, String str, AbstractC4038q abstractC4038q) {
        return false;
    }

    @Override // com.download.library.AbstractC4008f
    @AbstractC4028m.AbstractC4029a
    public void onStart(String str, String str2, String str3, String str4, long j, AbstractC4038q abstractC4038q) {
    }
}
