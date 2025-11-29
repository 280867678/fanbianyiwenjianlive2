package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public interface AudioProcessor {

    /* renamed from: a */
    public static final ByteBuffer f3269a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* loaded from: classes.dex */
    public static final class UnhandledFormatException extends Exception {
        public UnhandledFormatException(int i, int i2, int i3) {
            super("Unhandled format: " + i + " Hz, " + i2 + " channels in encoding " + i3);
        }
    }

    /* renamed from: a */
    void mo8533a(ByteBuffer byteBuffer);

    /* renamed from: a */
    boolean mo8536a();

    /* renamed from: a */
    boolean mo8534a(int i, int i2, int i3) throws UnhandledFormatException;

    /* renamed from: b */
    ByteBuffer mo8532b();

    /* renamed from: c */
    int mo8531c();

    /* renamed from: d */
    int mo8530d();

    /* renamed from: e */
    int mo8529e();

    /* renamed from: f */
    void mo8528f();

    void flush();

    boolean isActive();

    void reset();
}
