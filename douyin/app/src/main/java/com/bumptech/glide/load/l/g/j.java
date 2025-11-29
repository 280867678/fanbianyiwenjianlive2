package com.bumptech.glide.load.l.g;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.engine.z.b;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: StreamGifDecoder.java */
/* loaded from: classes.dex */
public class j implements g<InputStream, c> {

    /* renamed from: d  reason: collision with root package name */
    private static final String f4049d = "StreamGifDecoder";

    /* renamed from: a  reason: collision with root package name */
    private final List<ImageHeaderParser> f4050a;

    /* renamed from: b  reason: collision with root package name */
    private final g<ByteBuffer, c> f4051b;

    /* renamed from: c  reason: collision with root package name */
    private final b f4052c;

    public j(List<ImageHeaderParser> list, g<ByteBuffer, c> gVar, b bVar) {
        this.f4050a = list;
        this.f4051b = gVar;
        this.f4052c = bVar;
    }

    public boolean a(@NonNull InputStream inputStream, @NonNull f fVar) throws IOException {
        return !((Boolean) fVar.a(i.f4048b)).booleanValue() && com.bumptech.glide.load.b.b(this.f4050a, inputStream, this.f4052c) == ImageHeaderParser.ImageType.GIF;
    }

    public u<c> a(@NonNull InputStream inputStream, int i, int i2, @NonNull f fVar) throws IOException {
        byte[] a2 = a(inputStream);
        if (a2 == null) {
            return null;
        }
        return this.f4051b.a(ByteBuffer.wrap(a2), i, i2, fVar);
    }

    private static byte[] a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException e) {
            if (!Log.isLoggable(f4049d, 5)) {
                return null;
            }
            Log.w(f4049d, "Error reading data from stream", e);
            return null;
        }
    }
}
