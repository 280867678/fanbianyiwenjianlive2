package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public interface AudioProcessor {

    /* renamed from: a  reason: collision with root package name */
    public static final ByteBuffer f2381a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* loaded from: classes.dex */
    public static final class UnhandledFormatException extends Exception {
        public UnhandledFormatException(int i2, int i3, int i4) {
            super("Unhandled format: " + i2 + " Hz, " + i3 + " channels in encoding " + i4);
        }
    }

    void a(ByteBuffer byteBuffer);

    boolean a();

    boolean a(int i2, int i3, int i4) throws UnhandledFormatException;

    ByteBuffer b();

    int c();

    int d();

    int e();

    void f();

    void flush();

    boolean isActive();

    void reset();
}
