package com.tencent.liteav.muxer;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import com.tencent.liteav.basic.f.b;
import com.tencent.liteav.basic.log.TXCLog;
import java.nio.ByteBuffer;

/* compiled from: TXCMP4Muxer.java */
/* loaded from: classes3.dex */
public class c implements a {

    /* renamed from: a  reason: collision with root package name */
    private int f1288a;

    /* renamed from: b  reason: collision with root package name */
    private a f1289b;

    public c(Context context, int i) {
        this.f1288a = 0;
        if (i == 0) {
            this.f1288a = 0;
            this.f1289b = new d();
            TXCLog.i("TXCMP4Muxer", "TXCMP4Muxer: use sw model ");
        } else if (i == 1) {
            this.f1288a = 1;
            this.f1289b = new b();
            TXCLog.i("TXCMP4Muxer", "TXCMP4Muxer: use hw model ");
        } else if (a(context)) {
            this.f1288a = 0;
            this.f1289b = new d();
            TXCLog.i("TXCMP4Muxer", "TXCMP4Muxer: use sw model ");
        } else {
            this.f1288a = 1;
            this.f1289b = new b();
            TXCLog.i("TXCMP4Muxer", "TXCMP4Muxer: use hw model ");
        }
    }

    public static boolean a(Context context) {
        b.a().a(context);
        return b.a().e() == 1;
    }

    @Override // com.tencent.liteav.muxer.a
    public void a(MediaFormat mediaFormat) {
        this.f1289b.a(mediaFormat);
    }

    @Override // com.tencent.liteav.muxer.a
    public void b(MediaFormat mediaFormat) {
        this.f1289b.b(mediaFormat);
    }

    @Override // com.tencent.liteav.muxer.a
    public void a(String str) {
        this.f1289b.a(str);
    }

    @Override // com.tencent.liteav.muxer.a
    public void a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        this.f1289b.a(byteBuffer, bufferInfo);
    }

    @Override // com.tencent.liteav.muxer.a
    public void a(byte[] bArr, int i, int i2, long j, int i3) {
        this.f1289b.a(bArr, i, i2, j, i3);
    }

    @Override // com.tencent.liteav.muxer.a
    public void b(byte[] bArr, int i, int i2, long j, int i3) {
        this.f1289b.b(bArr, i, i2, j, i3);
    }

    @Override // com.tencent.liteav.muxer.a
    public int a() {
        return this.f1289b.a();
    }

    @Override // com.tencent.liteav.muxer.a
    public int b() {
        return this.f1289b.b();
    }

    @Override // com.tencent.liteav.muxer.a
    public void a(int i) {
        this.f1289b.a(i);
    }

    @Override // com.tencent.liteav.muxer.a
    public boolean c() {
        return this.f1289b.c();
    }

    @Override // com.tencent.liteav.muxer.a
    public boolean d() {
        return this.f1289b.d();
    }
}
