package com.bumptech.glide.load.p137b;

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
    private static final String f11563a = "ByteBufferEncoder";

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo24570a(@NonNull ByteBuffer byteBuffer, @NonNull File file, @NonNull Options fVar) {
        try {
            ByteBufferUtil.m24250a(byteBuffer, file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable(f11563a, 3)) {
                Log.d(f11563a, "Failed to write data", e);
            }
            return false;
        }
    }
}
