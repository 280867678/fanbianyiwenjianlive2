package com.google.android.exoplayer2.decoder;

import androidx.annotation.Nullable;
import com.lody.virtual.remote.InstalledAppInfo;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class DecoderInputBuffer extends Buffer {

    /* renamed from: b */
    public final CryptoInfo f14850b;
    @Nullable

    /* renamed from: c */
    public ByteBuffer f14851c;

    /* renamed from: d */
    public boolean f14852d;

    /* renamed from: e */
    public long f14853e;
    @Nullable

    /* renamed from: f */
    public ByteBuffer f14854f;

    /* renamed from: g */
    public final int f14855g;

    /* renamed from: h */
    public final int f14856h;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface BufferReplacementMode {
    }

    /* loaded from: classes.dex */
    public static final class InsufficientCapacityException extends IllegalStateException {

        /* renamed from: a */
        public final int f14857a;

        /* renamed from: b */
        public final int f14858b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public InsufficientCapacityException(int r3, int r4) {
            /*
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r1 = 44
                r0.<init>(r1)
                java.lang.String r1 = "Buffer too small ("
                r0.append(r1)
                r0.append(r3)
                java.lang.String r1 = " < "
                r0.append(r1)
                r0.append(r4)
                java.lang.String r1 = ")"
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r2.<init>(r0)
                r2.f14857a = r3
                r2.f14858b = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.decoder.DecoderInputBuffer.InsufficientCapacityException.<init>(int, int):void");
        }
    }

    public DecoderInputBuffer(int i) {
        this(i, 0);
    }

    /* renamed from: j */
    public static DecoderInputBuffer m29578j() {
        return new DecoderInputBuffer(0);
    }

    @Override // com.google.android.exoplayer2.decoder.Buffer
    /* renamed from: c */
    public void mo26949c() {
        super.mo26949c();
        ByteBuffer byteBuffer = this.f14851c;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f14854f;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f14852d = false;
    }

    /* renamed from: f */
    public final ByteBuffer m29583f(int i) {
        int i2 = this.f14855g;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.f14851c;
        throw new InsufficientCapacityException(byteBuffer == null ? 0 : byteBuffer.capacity(), i);
    }

    /* renamed from: g */
    public void m29582g(int i) {
        int i2 = i + this.f14856h;
        ByteBuffer byteBuffer = this.f14851c;
        if (byteBuffer == null) {
            this.f14851c = m29583f(i2);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = byteBuffer.position();
        int i3 = i2 + position;
        if (capacity >= i3) {
            this.f14851c = byteBuffer;
            return;
        }
        ByteBuffer f = m29583f(i3);
        f.order(byteBuffer.order());
        if (position > 0) {
            byteBuffer.flip();
            f.put(byteBuffer);
        }
        this.f14851c = f;
    }

    /* renamed from: h */
    public void m29580h(int i) {
        ByteBuffer byteBuffer = this.f14854f;
        if (byteBuffer == null || byteBuffer.capacity() < i) {
            this.f14854f = ByteBuffer.allocate(i);
        } else {
            this.f14854f.clear();
        }
    }

    /* renamed from: i */
    public final boolean m29579i() {
        return m29596d(InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
    }

    public DecoderInputBuffer(int i, int i2) {
        this.f14850b = new CryptoInfo();
        this.f14855g = i;
        this.f14856h = i2;
    }

    /* renamed from: h */
    public final void m29581h() {
        ByteBuffer byteBuffer = this.f14851c;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f14854f;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
