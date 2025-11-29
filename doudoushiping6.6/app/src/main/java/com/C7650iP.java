package com;

import android.util.Log;
import arm.ed;
import arm.m9;
import arm.n7;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: ۢۢۖۖۢۖۖۖۖۢۢۢۖۢۢۢۖۖۢۢۖۢۢۖۖۖۢۖۖۖ */
/* renamed from: com.iP */
/* loaded from: classes6.dex */
public class C7650iP implements n7<InputStream, ed> {

    /* renamed from: a */
    public final List<ImageHeaderParser> f25474a;

    /* renamed from: b */
    public final n7<ByteBuffer, ed> f25475b;

    /* renamed from: c */
    public final AbstractC7969js f25476c;

    public C7650iP(List<ImageHeaderParser> list, n7<ByteBuffer, ed> n7Var, m9 m9Var) {
        this.f25474a = list;
        this.f25475b = n7Var;
        this.f25476c = m9Var;
    }

    /* renamed from: a */
    public AbstractC2394aN m44236a(Object obj, int i, int i2, C7637iC iCVar) {
        byte[] bArr;
        InputStream inputStream = (InputStream) obj;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr2 = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr2);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, read);
            }
            byteArrayOutputStream.flush();
            bArr = byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            Log.isLoggable("StreamGifDecoder", 5);
            bArr = null;
        }
        if (bArr == null) {
            return null;
        }
        return this.f25475b.m68442a(ByteBuffer.wrap(bArr), i, i2, iCVar);
    }

    /* renamed from: a */
    public boolean m44235a(Object obj, C7637iC iCVar) {
        return !((Boolean) iCVar.m44261a(C7685ie.f25611b)).booleanValue() && C11458rl.m33492b(this.f25474a, (InputStream) obj, this.f25476c) == EnumC12073tP.GIF;
    }
}
