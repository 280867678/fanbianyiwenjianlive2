package tencent.p587s5;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* renamed from: tencent.s5.c */
/* loaded from: classes.dex */
public final class EventMessageEncoder {

    /* renamed from: a */
    public final ByteArrayOutputStream f20119a;

    /* renamed from: b */
    public final DataOutputStream f20120b;

    public EventMessageEncoder() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f20119a = byteArrayOutputStream;
        this.f20120b = new DataOutputStream(byteArrayOutputStream);
    }

    /* renamed from: a */
    public byte[] m3582a(EventMessage aVar) {
        this.f20119a.reset();
        try {
            DataOutputStream dataOutputStream = this.f20120b;
            dataOutputStream.writeBytes(aVar.f20113a);
            dataOutputStream.writeByte(0);
            String str = aVar.f20114b;
            if (str == null) {
                str = "";
            }
            DataOutputStream dataOutputStream2 = this.f20120b;
            dataOutputStream2.writeBytes(str);
            dataOutputStream2.writeByte(0);
            this.f20120b.writeLong(aVar.f20115c);
            this.f20120b.writeLong(aVar.f20116d);
            this.f20120b.write(aVar.f20117e);
            this.f20120b.flush();
            return this.f20119a.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
