package com.download.library;

import android.net.Uri;
import com.download.library.AbstractC4101m;

/* renamed from: com.download.library.g */
/* loaded from: classes.dex */
public class C4082g implements AbstractC4081f, AbstractC4101m, AbstractC4086i {
    @Override // com.download.library.AbstractC4086i
    public void onDownloadStatusChanged(AbstractC4111q abstractC4111q, int i) {
    }

    @Override // com.download.library.AbstractC4101m
    public void onProgress(String str, long j, long j2, long j3) {
    }

    @Override // com.download.library.AbstractC4081f
    @AbstractC4101m.AbstractC4102a
    public boolean onResult(Throwable th, Uri uri, String str, AbstractC4111q abstractC4111q) {
        return false;
    }

    @Override // com.download.library.AbstractC4081f
    @AbstractC4101m.AbstractC4102a
    public void onStart(String str, String str2, String str3, String str4, long j, AbstractC4111q abstractC4111q) {
    }
}
