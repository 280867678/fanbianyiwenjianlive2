package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public interface AudioProcessor {

    /* renamed from: a  reason: collision with root package name */
    public static final ByteBuffer f4460a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* loaded from: classes.dex */
    public static final class UnhandledFormatException extends Exception {
        public UnhandledFormatException(int i, int i2, int i3) {
            super("Unhandled format: " + i + " Hz, " + i2 + " channels in encoding " + i3);
        }
    }

    void a();

    void a(ByteBuffer byteBuffer);

    boolean a(int i, int i2, int i3) throws UnhandledFormatException;

    boolean b();

    ByteBuffer c();

    int d();

    int e();

    int f();

    void flush();

    void g();

    boolean isActive();
}
