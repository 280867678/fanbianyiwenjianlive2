package com.bumptech.glide.load.p283p;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3571d;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.p300t.C4015a;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.p.c */
/* loaded from: classes.dex */
public class C3749c implements AbstractC3571d<ByteBuffer> {
    @Override // com.bumptech.glide.load.AbstractC3571d
    /* renamed from: c */
    public boolean mo14284a(ByteBuffer byteBuffer, File file, C3615j c3615j) {
        try {
            C4015a.m13902e(byteBuffer, file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("ByteBufferEncoder", 3)) {
                Log.d("ByteBufferEncoder", "Failed to write data", e);
            }
            return false;
        }
    }
}
