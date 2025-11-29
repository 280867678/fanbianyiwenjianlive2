package com.google.android.exoplayer2.metadata.emsg;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.b0;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* compiled from: EventMessageEncoder.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final ByteArrayOutputStream f4962a = new ByteArrayOutputStream(512);

    /* renamed from: b  reason: collision with root package name */
    private final DataOutputStream f4963b = new DataOutputStream(this.f4962a);

    @Nullable
    public byte[] a(EventMessage eventMessage, long j) {
        a.a(j >= 0);
        this.f4962a.reset();
        try {
            a(this.f4963b, eventMessage.o0);
            a(this.f4963b, eventMessage.p0 != null ? eventMessage.p0 : "");
            a(this.f4963b, j);
            a(this.f4963b, b0.c(eventMessage.r0, j, 1000000L));
            a(this.f4963b, b0.c(eventMessage.q0, j, 1000L));
            a(this.f4963b, eventMessage.s0);
            this.f4963b.write(eventMessage.t0);
            this.f4963b.flush();
            return this.f4962a.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void a(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    private static void a(DataOutputStream dataOutputStream, long j) throws IOException {
        dataOutputStream.writeByte(((int) (j >>> 24)) & 255);
        dataOutputStream.writeByte(((int) (j >>> 16)) & 255);
        dataOutputStream.writeByte(((int) (j >>> 8)) & 255);
        dataOutputStream.writeByte(((int) j) & 255);
    }
}
