package p067e.p452u.p455b.p456a.p457a.p459b.p460a;

import com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Map;

/* renamed from: e.u.b.a.a.b.a.b */
/* loaded from: classes2.dex */
public class Header {

    /* renamed from: a */
    public final String f20383a;

    /* renamed from: b */
    public final HeaderValue f20384b;

    public Header(String str, HeaderValue headerValue) {
        this.f20383a = str;
        this.f20384b = headerValue;
    }

    /* renamed from: a */
    public String m976a() {
        return this.f20383a;
    }

    /* renamed from: b */
    public HeaderValue m972b() {
        return this.f20384b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Header.class != obj.getClass()) {
            return false;
        }
        Header bVar = (Header) obj;
        if (!this.f20383a.equals(bVar.f20383a)) {
            return false;
        }
        return this.f20384b.equals(bVar.f20384b);
    }

    public int hashCode() {
        return (this.f20383a.hashCode() * 31) + this.f20384b.hashCode();
    }

    public String toString() {
        return "Header{name='" + this.f20383a + "', value=" + this.f20384b + '}';
    }

    /* renamed from: a */
    public static Header m974a(ByteBuffer byteBuffer) {
        String str;
        try {
            str = C6077d.m957b(byteBuffer);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            str = null;
        }
        return new Header(str, HeaderValue.decode(byteBuffer));
    }

    /* renamed from: a */
    public static void m973a(Map.Entry<String, HeaderValue> entry, DataOutputStream dataOutputStream) throws IOException {
        new Header(entry.getKey(), entry.getValue()).m975a(dataOutputStream);
    }

    /* renamed from: a */
    public void m975a(DataOutputStream dataOutputStream) throws IOException {
        C6077d.m962a(dataOutputStream, this.f20383a);
        this.f20384b.encode(dataOutputStream);
    }
}
