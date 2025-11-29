package com.bumptech.glide.load.p278p;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3498d;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.p295t.C3942a;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.p.c */
/* loaded from: classes.dex */
public class C3676c implements AbstractC3498d<ByteBuffer> {
    @Override // com.bumptech.glide.load.AbstractC3498d
    /* renamed from: c */
    public boolean mo13373a(ByteBuffer byteBuffer, File file, C3542j c3542j) {
        try {
            C3942a.m12991e(byteBuffer, file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("ByteBufferEncoder", 3)) {
                Log.d("ByteBufferEncoder", "Failed to write data", e);
            }
            return false;
        }
    }
}
