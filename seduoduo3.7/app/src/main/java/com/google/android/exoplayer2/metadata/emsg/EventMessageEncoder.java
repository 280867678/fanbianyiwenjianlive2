package com.google.android.exoplayer2.metadata.emsg;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* loaded from: classes.dex */
public final class EventMessageEncoder {

    /* renamed from: a */
    public final ByteArrayOutputStream f16220a = new ByteArrayOutputStream(512);

    /* renamed from: b */
    public final DataOutputStream f16221b = new DataOutputStream(this.f16220a);

    /* renamed from: a */
    public byte[] m28490a(EventMessage eventMessage) {
        this.f16220a.reset();
        try {
            m28489a(this.f16221b, eventMessage.f16214c);
            m28489a(this.f16221b, eventMessage.f16215d != null ? eventMessage.f16215d : "");
            this.f16221b.writeLong(eventMessage.f16216e);
            this.f16221b.writeLong(eventMessage.f16217f);
            this.f16221b.write(eventMessage.f16218g);
            this.f16221b.flush();
            return this.f16220a.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public static void m28489a(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }
}
