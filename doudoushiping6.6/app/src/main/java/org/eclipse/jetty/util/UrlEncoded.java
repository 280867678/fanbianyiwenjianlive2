package org.eclipse.jetty.util;

import com.umeng.commonsdk.proguard.C16075n;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.Map;
import kotlin.text.C19749ac;
import org.eclipse.jetty.http.AbstractC20557o;
import org.eclipse.jetty.util.Utf8Appendable;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* loaded from: classes.dex */
public class UrlEncoded extends MultiMap implements Cloneable {

    /* renamed from: a */
    private static final AbstractC20904e f64992a = C20902d.m3444a(UrlEncoded.class);
    public static final String ENCODING = System.getProperty("org.eclipse.jetty.util.UrlEncoding.charset", "UTF-8");

    public UrlEncoded(UrlEncoded urlEncoded) {
        super((MultiMap) urlEncoded);
    }

    public UrlEncoded() {
        super(6);
    }

    public UrlEncoded(String str) {
        super(6);
        decode(str, ENCODING);
    }

    public UrlEncoded(String str, String str2) {
        super(6);
        decode(str, str2);
    }

    public void decode(String str) {
        decodeTo(str, this, ENCODING, -1);
    }

    public void decode(String str, String str2) {
        decodeTo(str, this, str2, -1);
    }

    public String encode() {
        return encode(ENCODING, false);
    }

    public String encode(String str) {
        return encode(str, false);
    }

    public synchronized String encode(String str, boolean z) {
        return encode(this, str, z);
    }

    public static String encode(MultiMap multiMap, String str, boolean z) {
        if (str == null) {
            str = ENCODING;
        }
        StringBuilder sb = new StringBuilder(128);
        Iterator it2 = multiMap.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            String obj = entry.getKey().toString();
            Object value = entry.getValue();
            int size = LazyList.size(value);
            if (size == 0) {
                sb.append(encodeString(obj, str));
                if (z) {
                    sb.append('=');
                }
            } else {
                for (int i = 0; i < size; i++) {
                    if (i > 0) {
                        sb.append(C19749ac.f60353c);
                    }
                    Object obj2 = LazyList.get(value, i);
                    sb.append(encodeString(obj, str));
                    if (obj2 != null) {
                        String obj3 = obj2.toString();
                        if (obj3.length() > 0) {
                            sb.append('=');
                            sb.append(encodeString(obj3, str));
                        } else if (z) {
                            sb.append('=');
                        }
                    } else if (z) {
                        sb.append('=');
                    }
                }
            }
            if (it2.hasNext()) {
                sb.append(C19749ac.f60353c);
            }
        }
        return sb.toString();
    }

    public static void decodeTo(String str, MultiMap multiMap, String str2) {
        decodeTo(str, multiMap, str2, -1);
    }

    public static void decodeTo(String str, MultiMap multiMap, String str2, int i) {
        String str3;
        String str4;
        if (str2 == null) {
            str2 = ENCODING;
        }
        synchronized (multiMap) {
            String str5 = null;
            int i2 = -1;
            boolean z = false;
            for (int i3 = 0; i3 < str.length(); i3++) {
                char charAt = str.charAt(i3);
                if (charAt != '%') {
                    if (charAt == '&') {
                        int i4 = (i3 - i2) - 1;
                        if (i4 == 0) {
                            str4 = "";
                        } else {
                            str4 = z ? decodeString(str, i2 + 1, i4, str2) : str.substring(i2 + 1, i3);
                        }
                        if (str5 != null) {
                            multiMap.add(str5, str4);
                        } else if (str4 != null && str4.length() > 0) {
                            multiMap.add(str4, "");
                        }
                        if (i > 0 && multiMap.size() > i) {
                            throw new IllegalStateException("Form too many keys");
                        }
                        i2 = i3;
                        str5 = null;
                    } else if (charAt != '+') {
                        if (charAt == '=' && str5 == null) {
                            str5 = z ? decodeString(str, i2 + 1, (i3 - i2) - 1, str2) : str.substring(i2 + 1, i3);
                            i2 = i3;
                        }
                    }
                    z = false;
                }
                z = true;
            }
            if (str5 != null) {
                int length = (str.length() - i2) - 1;
                if (length == 0) {
                    str3 = "";
                } else {
                    str3 = z ? decodeString(str, i2 + 1, length, str2) : str.substring(i2 + 1);
                }
                multiMap.add(str5, str3);
            } else if (i2 < str.length()) {
                String decodeString = z ? decodeString(str, i2 + 1, (str.length() - i2) - 1, str2) : str.substring(i2 + 1);
                if (decodeString != null && decodeString.length() > 0) {
                    multiMap.add(decodeString, "");
                }
            }
        }
    }

    public static void decodeUtf8To(byte[] bArr, int i, int i2, MultiMap multiMap) {
        decodeUtf8To(bArr, i, i2, multiMap, new C20979y());
    }

    public static void decodeUtf8To(byte[] bArr, int i, int i2, MultiMap multiMap, C20979y yVar) {
        Utf8Appendable.NotUtf8Exception e;
        int i3;
        synchronized (multiMap) {
            int i4 = i2 + i;
            String str = null;
            while (i < i4) {
                try {
                    byte b = bArr[i];
                    char c = (char) (b & 255);
                    if (c == '%') {
                        if (i + 2 < i4) {
                            int i5 = i + 1;
                            if (117 != bArr[i5]) {
                                i3 = i5 + 1;
                                yVar.m3610a((byte) ((C20976v.m2952a(bArr[i5]) << 4) + C20976v.m2952a(bArr[i3])));
                            } else if (i5 + 4 < i4) {
                                try {
                                    i3 = i5 + 1;
                                } catch (Utf8Appendable.NotUtf8Exception e2) {
                                    e = e2;
                                    i = i5;
                                }
                                try {
                                    int i6 = i3 + 1;
                                    int i7 = i6 + 1;
                                    i3 = i7 + 1;
                                    yVar.m2916f().append(Character.toChars((C20976v.m2952a(bArr[i3]) << 12) + (C20976v.m2952a(bArr[i6]) << 8) + (C20976v.m2952a(bArr[i7]) << 4) + C20976v.m2952a(bArr[i3])));
                                } catch (Utf8Appendable.NotUtf8Exception e3) {
                                    e = e3;
                                    i = i3;
                                    f64992a.mo3414a(e.toString(), new Object[0]);
                                    f64992a.mo3393c(e);
                                    i++;
                                }
                            } else {
                                yVar.m2916f().append(Utf8Appendable.f64994b);
                            }
                            i = i3;
                        } else {
                            yVar.m2916f().append(Utf8Appendable.f64994b);
                        }
                        i = i4;
                    } else if (c == '&') {
                        String yVar2 = yVar.mo2918a() == 0 ? "" : yVar.toString();
                        yVar.mo2917b();
                        if (str != null) {
                            multiMap.add(str, yVar2);
                        } else if (yVar2 != null && yVar2.length() > 0) {
                            multiMap.add(yVar2, "");
                        }
                        str = null;
                    } else if (c == '+') {
                        yVar.m3610a(AbstractC20557o.f63715b);
                    } else if (c != '=') {
                        try {
                            yVar.m3610a(b);
                        } catch (Utf8Appendable.NotUtf8Exception e4) {
                            e = e4;
                            f64992a.mo3414a(e.toString(), new Object[0]);
                            f64992a.mo3393c(e);
                            i++;
                        }
                    } else if (str != null) {
                        yVar.m3610a(b);
                    } else {
                        str = yVar.toString();
                        yVar.mo2917b();
                    }
                    i++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (str != null) {
                String e5 = yVar.mo2918a() == 0 ? "" : yVar.m3604e();
                yVar.mo2917b();
                multiMap.add(str, e5);
            } else if (yVar.mo2918a() > 0) {
                multiMap.add(yVar.m3604e(), "");
            }
        }
    }

    public static void decode88591To(InputStream inputStream, MultiMap multiMap, int i, int i2) throws IOException {
        int read;
        int read2;
        int read3;
        synchronized (multiMap) {
            StringBuffer stringBuffer = new StringBuffer();
            String str = null;
            int i3 = 0;
            while (true) {
                int read4 = inputStream.read();
                if (read4 >= 0) {
                    char c = (char) read4;
                    if (c == '%') {
                        int read5 = inputStream.read();
                        if (117 == read5) {
                            int read6 = inputStream.read();
                            if (read6 >= 0 && (read2 = inputStream.read()) >= 0 && (read3 = inputStream.read()) >= 0) {
                                stringBuffer.append(Character.toChars((C20976v.m2950a(read5) << 12) + (C20976v.m2950a(read6) << 8) + (C20976v.m2950a(read2) << 4) + C20976v.m2950a(read3)));
                            }
                        } else if (read5 >= 0 && (read = inputStream.read()) >= 0) {
                            stringBuffer.append((char) ((C20976v.m2950a(read5) << 4) + C20976v.m2950a(read)));
                        }
                    } else if (c == '&') {
                        String stringBuffer2 = stringBuffer.length() == 0 ? "" : stringBuffer.toString();
                        stringBuffer.setLength(0);
                        if (str != null) {
                            multiMap.add(str, stringBuffer2);
                        } else if (stringBuffer2 != null && stringBuffer2.length() > 0) {
                            multiMap.add(stringBuffer2, "");
                        }
                        if (i2 > 0 && multiMap.size() > i2) {
                            throw new IllegalStateException("Form too many keys");
                        }
                        str = null;
                    } else if (c == '+') {
                        stringBuffer.append(' ');
                    } else if (c != '=') {
                        stringBuffer.append(c);
                    } else if (str != null) {
                        stringBuffer.append(c);
                    } else {
                        str = stringBuffer.toString();
                        stringBuffer.setLength(0);
                    }
                    if (i >= 0 && (i3 = i3 + 1) > i) {
                        throw new IllegalStateException("Form too large");
                    }
                } else if (str != null) {
                    String stringBuffer3 = stringBuffer.length() == 0 ? "" : stringBuffer.toString();
                    stringBuffer.setLength(0);
                    multiMap.add(str, stringBuffer3);
                } else if (stringBuffer.length() > 0) {
                    multiMap.add(stringBuffer.toString(), "");
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x000a A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void decodeUtf8To(java.io.InputStream r10, org.eclipse.jetty.util.MultiMap r11, int r12, int r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.UrlEncoded.decodeUtf8To(java.io.InputStream, org.eclipse.jetty.util.MultiMap, int, int):void");
    }

    public static void decodeUtf16To(InputStream inputStream, MultiMap multiMap, int i, int i2) throws IOException {
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "UTF-16");
        StringWriter stringWriter = new StringWriter(8192);
        C20950k.m3088a(inputStreamReader, stringWriter, i);
        decodeTo(stringWriter.getBuffer().toString(), multiMap, "UTF-16", i2);
    }

    public static void decodeTo(InputStream inputStream, MultiMap multiMap, String str, int i, int i2) throws IOException {
        int read;
        int read2;
        int read3;
        if (str == null) {
            str = ENCODING;
        }
        if ("UTF-8".equalsIgnoreCase(str)) {
            decodeUtf8To(inputStream, multiMap, i, i2);
        } else if (C20975u.f65395d.equals(str)) {
            decode88591To(inputStream, multiMap, i, i2);
        } else if ("UTF-16".equalsIgnoreCase(str)) {
            decodeUtf16To(inputStream, multiMap, i, i2);
        } else {
            synchronized (multiMap) {
                C20937h hVar = new C20937h();
                String str2 = null;
                int i3 = 0;
                while (true) {
                    int read4 = inputStream.read();
                    if (read4 > 0) {
                        char c = (char) read4;
                        if (c == '%') {
                            int read5 = inputStream.read();
                            if (117 == read5) {
                                int read6 = inputStream.read();
                                if (read6 >= 0 && (read2 = inputStream.read()) >= 0 && (read3 = inputStream.read()) >= 0) {
                                    hVar.write(new String(Character.toChars((C20976v.m2950a(read5) << 12) + (C20976v.m2950a(read6) << 8) + (C20976v.m2950a(read2) << 4) + C20976v.m2950a(read3))).getBytes(str));
                                }
                            } else if (read5 >= 0 && (read = inputStream.read()) >= 0) {
                                hVar.write((C20976v.m2950a(read5) << 4) + C20976v.m2950a(read));
                            }
                        } else if (c == '&') {
                            String hVar2 = hVar.size() == 0 ? "" : hVar.toString(str);
                            hVar.m3186a(0);
                            if (str2 != null) {
                                multiMap.add(str2, hVar2);
                            } else if (hVar2 != null && hVar2.length() > 0) {
                                multiMap.add(hVar2, "");
                            }
                            if (i2 > 0 && multiMap.size() > i2) {
                                throw new IllegalStateException("Form too many keys");
                            }
                            str2 = null;
                        } else if (c == '+') {
                            hVar.write(32);
                        } else if (c != '=') {
                            hVar.write(read4);
                        } else if (str2 != null) {
                            hVar.write(read4);
                        } else {
                            str2 = hVar.size() == 0 ? "" : hVar.toString(str);
                            hVar.m3186a(0);
                        }
                        i3++;
                        if (i >= 0 && i3 > i) {
                            throw new IllegalStateException("Form too large");
                        }
                    } else {
                        int size = hVar.size();
                        if (str2 != null) {
                            String hVar3 = size == 0 ? "" : hVar.toString(str);
                            hVar.m3186a(0);
                            multiMap.add(str2, hVar3);
                        } else if (size > 0) {
                            multiMap.add(hVar.toString(str), "");
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f3, code lost:
        r7 = new java.lang.StringBuffer(r19);
        r7.append((java.lang.CharSequence) r17, r18, r15 + 1);
        r14 = r7;
     */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cf A[Catch: UnsupportedEncodingException -> 0x010c, LOOP:1: B:22:0x0053->B:55:0x00cf, LOOP_END, TryCatch #5 {UnsupportedEncodingException -> 0x010c, blocks: (B:9:0x0027, B:15:0x0035, B:16:0x003d, B:19:0x0046, B:20:0x004e, B:28:0x0063, B:33:0x006f, B:37:0x008d, B:42:0x0099, B:47:0x00a9, B:48:0x00b4, B:50:0x00bc, B:51:0x00c3, B:52:0x00c8, B:55:0x00cf, B:57:0x00df, B:59:0x00ed, B:61:0x00f3, B:62:0x00ff, B:63:0x0102, B:68:0x0112, B:71:0x0119, B:73:0x0120), top: B:143:0x0027 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String decodeString(java.lang.String r17, int r18, int r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.UrlEncoded.decodeString(java.lang.String, int, int, java.lang.String):java.lang.String");
    }

    public static String encodeString(String str) {
        return encodeString(str, ENCODING);
    }

    public static String encodeString(String str, String str2) {
        byte[] bArr;
        int i;
        if (str2 == null) {
            str2 = ENCODING;
        }
        try {
            bArr = str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            bArr = str.getBytes();
        }
        byte[] bArr2 = new byte[bArr.length * 3];
        boolean z = true;
        int i2 = 0;
        for (byte b : bArr) {
            if (b == 32) {
                i2++;
                bArr2[i2] = 43;
            } else if ((b < 97 || b > 122) && ((b < 65 || b > 90) && (b < 48 || b > 57))) {
                int i3 = i2 + 1;
                bArr2[i2] = 37;
                byte b2 = (byte) ((b & 240) >> 4);
                if (b2 >= 10) {
                    i = i3 + 1;
                    bArr2[i3] = (byte) ((b2 + 65) - 10);
                } else {
                    i = i3 + 1;
                    bArr2[i3] = (byte) (b2 + 48);
                }
                byte b3 = (byte) (b & C16075n.f50006m);
                if (b3 >= 10) {
                    i2 = i + 1;
                    bArr2[i] = (byte) ((b3 + 65) - 10);
                } else {
                    i2 = i + 1;
                    bArr2[i] = (byte) (b3 + 48);
                }
            } else {
                i2++;
                bArr2[i2] = b;
            }
            z = false;
        }
        if (z) {
            return str;
        }
        try {
            return new String(bArr2, 0, i2, str2);
        } catch (UnsupportedEncodingException unused2) {
            return new String(bArr2, 0, i2);
        }
    }

    public Object clone() {
        return new UrlEncoded(this);
    }
}
