package com.google.android.exoplayer2.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.google.android.exoplayer2.util.kb */
/* loaded from: classes6.dex */
public final class C1565kb implements AbstractC1529jb<String> {
    @Override // com.google.android.exoplayer2.util.AbstractC1529jb
    public final /* synthetic */ String OooO00o(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C1780qb.OooO00o(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toString();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1529jb
    public final /* synthetic */ void OooO0O0(OutputStream outputStream, String str) throws IOException {
        String str2 = str;
        if (outputStream != null && str2 != null) {
            byte[] bytes = str2.getBytes("utf-8");
            outputStream.write(bytes, 0, bytes.length);
        }
    }
}
