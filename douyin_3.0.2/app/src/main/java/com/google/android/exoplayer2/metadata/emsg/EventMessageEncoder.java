package com.google.android.exoplayer2.metadata.emsg;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.metadata.emsg.b */
/* loaded from: classes.dex */
public final class EventMessageEncoder {

    /* renamed from: a */
    private final ByteArrayOutputStream f15417a = new ByteArrayOutputStream(512);

    /* renamed from: b */
    private final DataOutputStream f15418b = new DataOutputStream(this.f15417a);

    @Nullable
    /* renamed from: a */
    public byte[] m22531a(EventMessage eventMessage, long j) {
        Assertions.m20402a(j >= 0);
        this.f15417a.reset();
        try {
            m22529a(this.f15418b, eventMessage.f15410a);
            m22529a(this.f15418b, eventMessage.f15411b != null ? eventMessage.f15411b : "");
            m22530a(this.f15418b, j);
            m22530a(this.f15418b, C2493ab.m20331d(eventMessage.f15413d, j, 1000000L));
            m22530a(this.f15418b, C2493ab.m20331d(eventMessage.f15412c, j, 1000L));
            m22530a(this.f15418b, eventMessage.f15414e);
            this.f15418b.write(eventMessage.f15415f);
            this.f15418b.flush();
            return this.f15417a.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    private static void m22529a(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    /* renamed from: a */
    private static void m22530a(DataOutputStream dataOutputStream, long j) throws IOException {
        dataOutputStream.writeByte(((int) (j >>> 24)) & 255);
        dataOutputStream.writeByte(((int) (j >>> 16)) & 255);
        dataOutputStream.writeByte(((int) (j >>> 8)) & 255);
        dataOutputStream.writeByte(((int) j) & 255);
    }
}
