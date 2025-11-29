package com.download.library;

import android.net.Uri;
import com.download.library.AbstractC4007m;

/* renamed from: com.download.library.g */
/* loaded from: classes.dex */
public class C3988g implements AbstractC3987f, AbstractC4007m, AbstractC3992i {
    @Override // com.download.library.AbstractC3992i
    public void onDownloadStatusChanged(AbstractC4017q abstractC4017q, int i) {
    }

    @Override // com.download.library.AbstractC4007m
    public void onProgress(String str, long j, long j2, long j3) {
    }

    @Override // com.download.library.AbstractC3987f
    @AbstractC4007m.AbstractC4008a
    public boolean onResult(Throwable th, Uri uri, String str, AbstractC4017q abstractC4017q) {
        return false;
    }

    @Override // com.download.library.AbstractC3987f
    @AbstractC4007m.AbstractC4008a
    public void onStart(String str, String str2, String str3, String str4, long j, AbstractC4017q abstractC4017q) {
    }
}
