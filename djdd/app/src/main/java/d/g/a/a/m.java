package d.g.a.a;

import android.util.Log;
import com.ali.auth.third.core.model.Constants;
import com.heytap.mcssdk.n.d;
import d.g.a.a.t;
import e.a.a.c.b;
import f.d.h.a;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.message.BasicHeader;

/* compiled from: JsonStreamerEntity.java */
/* loaded from: classes.dex */
public class m implements HttpEntity {

    /* renamed from: e  reason: collision with root package name */
    private static final String f9468e = "JsonStreamerEntity";

    /* renamed from: g  reason: collision with root package name */
    private static final int f9470g = 4096;

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f9475a = new byte[4096];

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Object> f9476b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final Header f9477c;

    /* renamed from: d  reason: collision with root package name */
    private final u f9478d;

    /* renamed from: f  reason: collision with root package name */
    private static final UnsupportedOperationException f9469f = new UnsupportedOperationException("Unsupported operation in this implementation.");

    /* renamed from: h  reason: collision with root package name */
    private static final StringBuilder f9471h = new StringBuilder((int) b.FILTER_TYPE_DUPLICATE_MERGE);

    /* renamed from: i  reason: collision with root package name */
    private static final byte[] f9472i = Constants.SERVICE_SCOPE_FLAG_VALUE.getBytes();

    /* renamed from: j  reason: collision with root package name */
    private static final byte[] f9473j = "false".getBytes();

    /* renamed from: k  reason: collision with root package name */
    private static final byte[] f9474k = "null".getBytes();
    private static final byte[] l = a("name");
    private static final byte[] m = a(d.TYPE);
    private static final byte[] n = a("contents");
    private static final byte[] o = a("_elapsed");
    private static final Header p = new BasicHeader("Content-Type", "application/json");
    private static final Header q = new BasicHeader(a.b.CONTENT_ENCODING, "gzip");

    public m(u uVar, boolean z) {
        this.f9478d = uVar;
        this.f9477c = z ? q : null;
    }

    public void a(String str, Object obj) {
        this.f9476b.put(str, obj);
    }

    public void consumeContent() throws IOException, UnsupportedOperationException {
    }

    public InputStream getContent() throws IOException, UnsupportedOperationException {
        throw f9469f;
    }

    public Header getContentEncoding() {
        return this.f9477c;
    }

    public long getContentLength() {
        return -1L;
    }

    public Header getContentType() {
        return p;
    }

    public boolean isChunked() {
        return false;
    }

    public boolean isRepeatable() {
        return false;
    }

    public boolean isStreaming() {
        return false;
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (this.f9477c != null) {
                outputStream = new GZIPOutputStream(outputStream, 4096);
            }
            outputStream.write(123);
            for (String str : this.f9476b.keySet()) {
                Object obj = this.f9476b.get(str);
                if (obj != null) {
                    outputStream.write(a(str));
                    outputStream.write(58);
                    boolean z = obj instanceof t.b;
                    if (z || (obj instanceof t.c)) {
                        outputStream.write(123);
                        if (z) {
                            a(outputStream, (t.b) obj);
                        } else {
                            a(outputStream, (t.c) obj);
                        }
                        outputStream.write(125);
                    } else if (obj instanceof Boolean) {
                        outputStream.write(((Boolean) obj).booleanValue() ? f9472i : f9473j);
                    } else if (obj instanceof Long) {
                        outputStream.write((((Number) obj).longValue() + "").getBytes());
                    } else if (obj instanceof Double) {
                        outputStream.write((((Number) obj).doubleValue() + "").getBytes());
                    } else if (obj instanceof Float) {
                        outputStream.write((((Number) obj).floatValue() + "").getBytes());
                    } else if (obj instanceof Integer) {
                        outputStream.write((((Number) obj).intValue() + "").getBytes());
                    } else {
                        outputStream.write(obj.toString().getBytes());
                    }
                    outputStream.write(44);
                }
            }
            outputStream.write(o);
            outputStream.write(58);
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            outputStream.write((currentTimeMillis2 + "}").getBytes());
            Log.i(f9468e, "Uploaded JSON in " + Math.floor((double) (currentTimeMillis2 / 1000)) + " seconds");
            outputStream.flush();
            a.a(outputStream);
            return;
        }
        throw new IllegalStateException("Output stream cannot be null.");
    }

    private void a(OutputStream outputStream, t.c cVar) throws IOException {
        a(outputStream, cVar.f9506b, cVar.f9507c);
        f fVar = new f(outputStream, 18);
        while (true) {
            int read = cVar.f9505a.read(this.f9475a);
            if (read == -1) {
                break;
            }
            fVar.write(this.f9475a, 0, read);
        }
        a.a(fVar);
        a(outputStream);
        if (cVar.f9508d) {
            a.a(cVar.f9505a);
        }
    }

    private void a(OutputStream outputStream, t.b bVar) throws IOException {
        a(outputStream, bVar.f9503a.getName(), bVar.f9504b);
        int length = (int) bVar.f9503a.length();
        FileInputStream fileInputStream = new FileInputStream(bVar.f9503a);
        f fVar = new f(outputStream, 18);
        int i2 = 0;
        while (true) {
            int read = fileInputStream.read(this.f9475a);
            if (read != -1) {
                fVar.write(this.f9475a, 0, read);
                i2 += read;
                this.f9478d.a(i2, length);
            } else {
                a.a(fVar);
                a(outputStream);
                a.a(fileInputStream);
                return;
            }
        }
    }

    private void a(OutputStream outputStream, String str, String str2) throws IOException {
        outputStream.write(l);
        outputStream.write(58);
        outputStream.write(a(str));
        outputStream.write(44);
        outputStream.write(m);
        outputStream.write(58);
        outputStream.write(a(str2));
        outputStream.write(44);
        outputStream.write(n);
        outputStream.write(58);
        outputStream.write(34);
    }

    private void a(OutputStream outputStream) throws IOException {
        outputStream.write(34);
    }

    static byte[] a(String str) {
        if (str == null) {
            return f9474k;
        }
        f9471h.append('\"');
        int length = str.length();
        int i2 = -1;
        while (true) {
            i2++;
            int i3 = 0;
            if (i2 < length) {
                char charAt = str.charAt(i2);
                if (charAt == '\f') {
                    f9471h.append("\\f");
                } else if (charAt == '\r') {
                    f9471h.append("\\r");
                } else if (charAt == '\"') {
                    f9471h.append("\\\"");
                } else if (charAt != '\\') {
                    switch (charAt) {
                        case '\b':
                            f9471h.append("\\b");
                            continue;
                        case '\t':
                            f9471h.append("\\t");
                            continue;
                        case '\n':
                            f9471h.append("\\n");
                            continue;
                        default:
                            if ((charAt < 0 || charAt > 31) && ((charAt < 127 || charAt > 159) && (charAt < 8192 || charAt > 8447))) {
                                f9471h.append(charAt);
                                break;
                            } else {
                                String hexString = Integer.toHexString(charAt);
                                f9471h.append("\\u");
                                int length2 = 4 - hexString.length();
                                while (i3 < length2) {
                                    f9471h.append('0');
                                    i3++;
                                }
                                f9471h.append(hexString.toUpperCase(Locale.US));
                                continue;
                            }
                            break;
                    }
                } else {
                    f9471h.append("\\\\");
                }
            } else {
                f9471h.append('\"');
                try {
                    return f9471h.toString().getBytes();
                } finally {
                    f9471h.setLength(0);
                }
            }
        }
    }
}
