package com.google.android.exoplayer2.p194c;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* renamed from: com.google.android.exoplayer2.c.e */
/* loaded from: classes4.dex */
public class C6033e extends AbstractC6027a {

    /* renamed from: a */
    public static final int f17821a = 0;

    /* renamed from: b */
    public static final int f17822b = 1;

    /* renamed from: c */
    public static final int f17823c = 2;

    /* renamed from: d */
    public final C6028b f17824d = new C6028b();

    /* renamed from: e */
    public ByteBuffer f17825e;

    /* renamed from: f */
    public long f17826f;

    /* renamed from: g */
    private final int f17827g;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.c.e$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6034a {
    }

    /* renamed from: e */
    public static C6033e m50765e() {
        return new C6033e(0);
    }

    public C6033e(int i) {
        this.f17827g = i;
    }

    /* renamed from: e */
    public void m50764e(int i) throws IllegalStateException {
        ByteBuffer byteBuffer = this.f17825e;
        if (byteBuffer == null) {
            this.f17825e = m50762f(i);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = this.f17825e.position();
        int i2 = i + position;
        if (capacity < i2) {
            ByteBuffer f = m50762f(i2);
            if (position > 0) {
                this.f17825e.position(0);
                this.f17825e.limit(position);
                f.put(this.f17825e);
            }
            this.f17825e = f;
        }
    }

    /* renamed from: f */
    public final boolean m50763f() {
        return this.f17825e == null && this.f17827g == 0;
    }

    /* renamed from: g */
    public final boolean m50761g() {
        return m50776d(1073741824);
    }

    /* renamed from: h */
    public final void m50760h() {
        this.f17825e.flip();
    }

    @Override // com.google.android.exoplayer2.p194c.AbstractC6027a
    /* renamed from: a */
    public void mo48456a() {
        super.mo48456a();
        ByteBuffer byteBuffer = this.f17825e;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    /* renamed from: f */
    private ByteBuffer m50762f(int i) {
        int i2 = this.f17827g;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.f17825e;
        int capacity = byteBuffer == null ? 0 : byteBuffer.capacity();
        throw new IllegalStateException("Buffer too small (" + capacity + " < " + i + ")");
    }
}
