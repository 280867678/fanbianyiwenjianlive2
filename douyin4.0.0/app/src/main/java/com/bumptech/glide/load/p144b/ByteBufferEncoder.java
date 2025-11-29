package com.bumptech.glide.load.p144b;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.b.c */
/* loaded from: classes.dex */
public class ByteBufferEncoder implements Encoder<ByteBuffer> {

    /* renamed from: a */
    private static final String f13307a = "ByteBufferEncoder";

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo27703a(@NonNull ByteBuffer byteBuffer, @NonNull File file, @NonNull Options fVar) {
        try {
            ByteBufferUtil.m27383a(byteBuffer, file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable(f13307a, 3)) {
                Log.d(f13307a, "Failed to write data", e);
            }
            return false;
        }
    }
}
