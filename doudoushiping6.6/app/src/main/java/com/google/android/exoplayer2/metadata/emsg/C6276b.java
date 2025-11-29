package com.google.android.exoplayer2.metadata.emsg;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.metadata.emsg.b */
/* loaded from: classes4.dex */
public final class C6276b {

    /* renamed from: a */
    private final ByteArrayOutputStream f19570a = new ByteArrayOutputStream(512);

    /* renamed from: b */
    private final DataOutputStream f19571b = new DataOutputStream(this.f19570a);

    @AbstractC0209ag
    /* renamed from: a */
    public byte[] m49932a(EventMessage eventMessage, long j) {
        C6808a.m47824a(j >= 0);
        this.f19570a.reset();
        try {
            m49930a(this.f19571b, eventMessage.f19563a);
            m49930a(this.f19571b, eventMessage.f19564b != null ? eventMessage.f19564b : "");
            m49931a(this.f19571b, j);
            m49931a(this.f19571b, C6812ad.m47739d(eventMessage.f19566d, j, 1000000L));
            m49931a(this.f19571b, C6812ad.m47739d(eventMessage.f19565c, j, 1000L));
            m49931a(this.f19571b, eventMessage.f19567e);
            this.f19571b.write(eventMessage.f19568f);
            this.f19571b.flush();
            return this.f19570a.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    private static void m49930a(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    /* renamed from: a */
    private static void m49931a(DataOutputStream dataOutputStream, long j) throws IOException {
        dataOutputStream.writeByte(((int) (j >>> 24)) & 255);
        dataOutputStream.writeByte(((int) (j >>> 16)) & 255);
        dataOutputStream.writeByte(((int) (j >>> 8)) & 255);
        dataOutputStream.writeByte(((int) j) & 255);
    }
}
