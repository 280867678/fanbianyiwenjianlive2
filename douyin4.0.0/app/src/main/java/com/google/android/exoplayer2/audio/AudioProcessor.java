package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public interface AudioProcessor {

    /* renamed from: a */
    public static final ByteBuffer f15349a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* renamed from: a */
    void mo26011a(ByteBuffer byteBuffer);

    /* renamed from: a */
    boolean mo26014a();

    /* renamed from: a */
    boolean mo26012a(int i, int i2, int i3) throws UnhandledFormatException;

    /* renamed from: b */
    int mo26010b();

    /* renamed from: c */
    int mo26009c();

    /* renamed from: d */
    int mo26008d();

    /* renamed from: e */
    void mo26007e();

    /* renamed from: f */
    ByteBuffer mo26006f();

    /* renamed from: g */
    boolean mo26005g();

    /* renamed from: h */
    void mo26004h();

    /* renamed from: i */
    void mo26003i();

    /* loaded from: classes.dex */
    public static final class UnhandledFormatException extends Exception {
        public UnhandledFormatException(int i, int i2, int i3) {
            super("Unhandled format: " + i + " Hz, " + i2 + " channels in encoding " + i3);
        }
    }
}
