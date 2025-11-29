package com.bumptech.glide.load.p279p;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3480d;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.p296t.C3924a;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.p.c */
/* loaded from: classes.dex */
public class C3658c implements AbstractC3480d<ByteBuffer> {
    @Override // com.bumptech.glide.load.AbstractC3480d
    /* renamed from: c */
    public boolean mo12838a(ByteBuffer byteBuffer, File file, C3524j c3524j) {
        try {
            C3924a.m17409e(byteBuffer, file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("ByteBufferEncoder", 3)) {
                Log.d("ByteBufferEncoder", "Failed to write data", e);
            }
            return false;
        }
    }
}
