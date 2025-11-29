package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;
import com.google.android.exoplayer2.util.c50;
import com.google.android.exoplayer2.util.z50;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: com.google.android.exoplayer2.util.w */
/* loaded from: classes3.dex */
public class C1984w implements DataFetcher<ByteBuffer>, d50 {
    public final String OooO;
    public volatile c50 OooO0Oo;
    public final c50.OooO00o OooO0o;
    public DataFetcher.DataCallback<? super ByteBuffer> OooO0o0;
    public c60 OooO0oO;
    public InputStream OooO0oo;
    public byte[] OooOO0;

    public C1984w(c50.OooO00o oooO00o, String str) {
        this.OooO0o = oooO00o;
        this.OooO = str;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        c50 c50Var = this.OooO0Oo;
        if (c50Var != null) {
            c50Var.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cleanup() {
        try {
            if (this.OooO0oo != null) {
                this.OooO0oo.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        c60 c60Var = this.OooO0oO;
        if (c60Var != null) {
            c60Var.close();
        }
        this.OooO0o0 = null;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    @NonNull
    public Class<ByteBuffer> getDataClass() {
        return ByteBuffer.class;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    @NonNull
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void loadData(@NonNull Priority priority, @NonNull DataFetcher.DataCallback<? super ByteBuffer> dataCallback) {
        z50.OooO00o oooO00o = new z50.OooO00o();
        oooO00o.OooO(C1484i1.OooO00o.OooO00o(this.OooO));
        z50 OooO0O0 = oooO00o.OooO0O0();
        this.OooO0o0 = dataCallback;
        this.OooO0Oo = this.OooO0o.OooO0o(OooO0O0);
        this.OooO0Oo.OooO0OO(this);
    }

    @Override // com.google.android.exoplayer2.util.d50
    public void onFailure(@NonNull c50 c50Var, @NonNull IOException iOException) {
        this.OooO0o0.onLoadFailed(iOException);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x016f A[Catch: Exception -> 0x018b, TryCatch #0 {Exception -> 0x018b, blocks: (B:6:0x0010, B:8:0x002a, B:11:0x0036, B:13:0x0040, B:14:0x005b, B:16:0x0065, B:17:0x0087, B:19:0x0091, B:20:0x00b3, B:22:0x00bd, B:24:0x00c7, B:27:0x00d3, B:29:0x00dd, B:30:0x00fe, B:32:0x0108, B:33:0x011e, B:35:0x0128, B:36:0x0135, B:38:0x013f, B:39:0x014c, B:40:0x0155, B:41:0x016b, B:43:0x016f, B:44:0x017f), top: B:48:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x017f A[Catch: Exception -> 0x018b, TRY_LEAVE, TryCatch #0 {Exception -> 0x018b, blocks: (B:6:0x0010, B:8:0x002a, B:11:0x0036, B:13:0x0040, B:14:0x005b, B:16:0x0065, B:17:0x0087, B:19:0x0091, B:20:0x00b3, B:22:0x00bd, B:24:0x00c7, B:27:0x00d3, B:29:0x00dd, B:30:0x00fe, B:32:0x0108, B:33:0x011e, B:35:0x0128, B:36:0x0135, B:38:0x013f, B:39:0x014c, B:40:0x0155, B:41:0x016b, B:43:0x016f, B:44:0x017f), top: B:48:0x0010 }] */
    @Override // com.google.android.exoplayer2.util.d50
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onResponse(@androidx.annotation.NonNull com.google.android.exoplayer2.util.c50 r4, com.google.android.exoplayer2.util.b60 r5) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 433
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.C1984w.onResponse(com.google.android.exoplayer2.util.c50, com.google.android.exoplayer2.util.b60):void");
    }
}
