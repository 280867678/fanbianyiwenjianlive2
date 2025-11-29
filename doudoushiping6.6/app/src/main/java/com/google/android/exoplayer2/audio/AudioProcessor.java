package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes4.dex */
public interface AudioProcessor {

    /* renamed from: a */
    public static final ByteBuffer f17312a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* renamed from: a */
    void mo50792a(ByteBuffer byteBuffer);

    /* renamed from: a */
    boolean mo50795a();

    /* renamed from: a */
    boolean mo50793a(int i, int i2, int i3) throws UnhandledFormatException;

    /* renamed from: b */
    int mo50791b();

    /* renamed from: c */
    int mo50790c();

    /* renamed from: d */
    int mo50789d();

    /* renamed from: e */
    void mo50788e();

    /* renamed from: f */
    ByteBuffer mo50787f();

    /* renamed from: g */
    boolean mo50786g();

    /* renamed from: h */
    void mo50785h();

    /* renamed from: i */
    void mo50784i();

    /* loaded from: classes4.dex */
    public static final class UnhandledFormatException extends Exception {
        public UnhandledFormatException(int i, int i2, int i3) {
            super("Unhandled format: " + i + " Hz, " + i2 + " channels in encoding " + i3);
        }
    }
}
