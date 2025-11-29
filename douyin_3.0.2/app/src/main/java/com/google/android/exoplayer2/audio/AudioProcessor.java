package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public interface AudioProcessor {

    /* renamed from: a */
    public static final ByteBuffer f13323a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* renamed from: a */
    void mo23426a(ByteBuffer byteBuffer);

    /* renamed from: a */
    boolean mo23429a();

    /* renamed from: a */
    boolean mo23427a(int i, int i2, int i3) throws UnhandledFormatException;

    /* renamed from: b */
    int mo23425b();

    /* renamed from: c */
    int mo23424c();

    /* renamed from: d */
    int mo23423d();

    /* renamed from: e */
    void mo23422e();

    /* renamed from: f */
    ByteBuffer mo23421f();

    /* renamed from: g */
    boolean mo23420g();

    /* renamed from: h */
    void mo23419h();

    /* renamed from: i */
    void mo23418i();

    /* loaded from: classes.dex */
    public static final class UnhandledFormatException extends Exception {
        public UnhandledFormatException(int i, int i2, int i3) {
            super("Unhandled format: " + i + " Hz, " + i2 + " channels in encoding " + i3);
        }
    }
}
