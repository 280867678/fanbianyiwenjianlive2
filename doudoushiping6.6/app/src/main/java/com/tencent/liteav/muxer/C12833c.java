package com.tencent.liteav.muxer;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p364f.C12451b;
import java.nio.ByteBuffer;

/* renamed from: com.tencent.liteav.muxer.c */
/* loaded from: classes4.dex */
public class C12833c implements AbstractC12830a {

    /* renamed from: a */
    private int f44693a;

    /* renamed from: b */
    private AbstractC12830a f44694b;

    public C12833c(Context context, int i) {
        this.f44693a = 0;
        if (i == 0) {
            this.f44693a = 0;
            this.f44694b = new C12834d();
            TXCLog.m29915i("TXCMP4Muxer", "TXCMP4Muxer: use sw model ");
        } else if (i == 1) {
            this.f44693a = 1;
            this.f44694b = new C12831b();
            TXCLog.m29915i("TXCMP4Muxer", "TXCMP4Muxer: use hw model ");
        } else if (m28238a(context)) {
            this.f44693a = 0;
            this.f44694b = new C12834d();
            TXCLog.m29915i("TXCMP4Muxer", "TXCMP4Muxer: use sw model ");
        } else {
            this.f44693a = 1;
            this.f44694b = new C12831b();
            TXCLog.m29915i("TXCMP4Muxer", "TXCMP4Muxer: use hw model ");
        }
    }

    /* renamed from: a */
    public static boolean m28238a(Context context) {
        C12451b.m29990a().m29987a(context);
        return C12451b.m29990a().m29966e() == 1;
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: a */
    public void mo28234a(MediaFormat mediaFormat) {
        this.f44694b.mo28234a(mediaFormat);
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: b */
    public void mo28228b(MediaFormat mediaFormat) {
        this.f44694b.mo28228b(mediaFormat);
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: a */
    public void mo28233a(String str) {
        this.f44694b.mo28233a(str);
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: a */
    public void mo28232a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        this.f44694b.mo28232a(byteBuffer, bufferInfo);
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: a */
    public void mo28230a(byte[] bArr, int i, int i2, long j, int i3) {
        this.f44694b.mo28230a(bArr, i, i2, j, i3);
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: b */
    public void mo28226b(byte[] bArr, int i, int i2, long j, int i3) {
        this.f44694b.mo28226b(bArr, i, i2, j, i3);
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: a */
    public int mo28237a() {
        return this.f44694b.mo28237a();
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: b */
    public int mo28229b() {
        return this.f44694b.mo28229b();
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: a */
    public void mo28236a(int i) {
        this.f44694b.mo28236a(i);
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: c */
    public boolean mo28225c() {
        return this.f44694b.mo28225c();
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: d */
    public boolean mo28223d() {
        return this.f44694b.mo28223d();
    }
}
