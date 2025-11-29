package e.u.b.a.a.b.a;

import com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Map;

/* compiled from: Header.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public final String f14122a;

    /* renamed from: b  reason: collision with root package name */
    public final HeaderValue f14123b;

    public b(String str, HeaderValue headerValue) {
        this.f14122a = str;
        this.f14123b = headerValue;
    }

    public String a() {
        return this.f14122a;
    }

    public HeaderValue b() {
        return this.f14123b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (!this.f14122a.equals(bVar.f14122a)) {
            return false;
        }
        return this.f14123b.equals(bVar.f14123b);
    }

    public int hashCode() {
        return (this.f14122a.hashCode() * 31) + this.f14123b.hashCode();
    }

    public String toString() {
        return "Header{name='" + this.f14122a + "', value=" + this.f14123b + '}';
    }

    public static b a(ByteBuffer byteBuffer) {
        String str;
        try {
            str = d.b(byteBuffer);
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
            str = null;
        }
        return new b(str, HeaderValue.decode(byteBuffer));
    }

    public static void a(Map.Entry<String, HeaderValue> entry, DataOutputStream dataOutputStream) throws IOException {
        new b(entry.getKey(), entry.getValue()).a(dataOutputStream);
    }

    public void a(DataOutputStream dataOutputStream) throws IOException {
        d.a(dataOutputStream, this.f14122a);
        this.f14123b.encode(dataOutputStream);
    }
}
