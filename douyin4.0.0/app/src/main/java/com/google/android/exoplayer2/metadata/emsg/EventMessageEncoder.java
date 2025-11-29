package com.google.android.exoplayer2.metadata.emsg;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.metadata.emsg.b */
/* loaded from: classes.dex */
public final class EventMessageEncoder {

    /* renamed from: a */
    private final ByteArrayOutputStream f17443a = new ByteArrayOutputStream(512);

    /* renamed from: b */
    private final DataOutputStream f17444b = new DataOutputStream(this.f17443a);

    @Nullable
    /* renamed from: a */
    public byte[] m25116a(EventMessage eventMessage, long j) {
        Assertions.m22987a(j >= 0);
        this.f17443a.reset();
        try {
            m25114a(this.f17444b, eventMessage.f17436a);
            m25114a(this.f17444b, eventMessage.f17437b != null ? eventMessage.f17437b : "");
            m25115a(this.f17444b, j);
            m25115a(this.f17444b, C2855ab.m22916d(eventMessage.f17439d, j, 1000000L));
            m25115a(this.f17444b, C2855ab.m22916d(eventMessage.f17438c, j, 1000L));
            m25115a(this.f17444b, eventMessage.f17440e);
            this.f17444b.write(eventMessage.f17441f);
            this.f17444b.flush();
            return this.f17443a.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    private static void m25114a(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    /* renamed from: a */
    private static void m25115a(DataOutputStream dataOutputStream, long j) throws IOException {
        dataOutputStream.writeByte(((int) (j >>> 24)) & 255);
        dataOutputStream.writeByte(((int) (j >>> 16)) & 255);
        dataOutputStream.writeByte(((int) (j >>> 8)) & 255);
        dataOutputStream.writeByte(((int) j) & 255);
    }
}
