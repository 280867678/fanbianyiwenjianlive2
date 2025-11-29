package e.j.a.a.o0.f;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* compiled from: EventMessageEncoder.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final ByteArrayOutputStream f9800a = new ByteArrayOutputStream(512);

    /* renamed from: b  reason: collision with root package name */
    public final DataOutputStream f9801b = new DataOutputStream(this.f9800a);

    @Nullable
    public byte[] a(EventMessage eventMessage, long j) {
        e.a(j >= 0);
        this.f9800a.reset();
        try {
            a(this.f9801b, eventMessage.f2435b);
            a(this.f9801b, eventMessage.f2436c != null ? eventMessage.f2436c : "");
            a(this.f9801b, j);
            a(this.f9801b, i0.c(eventMessage.f2438e, j, 1000000L));
            a(this.f9801b, i0.c(eventMessage.f2437d, j, 1000L));
            a(this.f9801b, eventMessage.f2439f);
            this.f9801b.write(eventMessage.f2440g);
            this.f9801b.flush();
            return this.f9800a.toByteArray();
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static void a(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    public static void a(DataOutputStream dataOutputStream, long j) throws IOException {
        dataOutputStream.writeByte(((int) (j >>> 24)) & 255);
        dataOutputStream.writeByte(((int) (j >>> 16)) & 255);
        dataOutputStream.writeByte(((int) (j >>> 8)) & 255);
        dataOutputStream.writeByte(((int) j) & 255);
    }
}
