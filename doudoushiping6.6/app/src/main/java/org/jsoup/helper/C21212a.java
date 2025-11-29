package org.jsoup.helper;

import com.umeng.socialize.net.dplus.C16398a;
import java.io.BufferedReader;
import java.io.CharArrayReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.XMLConstants;
import javax.xml.transform.OutputKeys;
import org.jsoup.UncheckedIOException;
import org.jsoup.nodes.AbstractC21239j;
import org.jsoup.nodes.C21233d;
import org.jsoup.nodes.C21244n;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.p588a.C21199a;
import org.jsoup.p588a.C21201c;
import org.jsoup.parser.C21350e;

/* renamed from: org.jsoup.helper.a */
/* loaded from: classes.dex */
public final class C21212a {

    /* renamed from: a */
    static final String f65823a = "UTF-8";

    /* renamed from: b */
    static final int f65824b = 32768;

    /* renamed from: c */
    static final int f65825c = 32;

    /* renamed from: e */
    private static final int f65827e = 5120;

    /* renamed from: d */
    private static final Pattern f65826d = Pattern.compile("(?i)\\bcharset=\\s*(?:[\"'])?([^\\s,;\"']*)");

    /* renamed from: f */
    private static final char[] f65828f = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    private C21212a() {
    }

    /* renamed from: a */
    public static Document m2479a(File file, String str, String str2) throws IOException {
        return m2471b(new FileInputStream(file), str, str2, C21350e.m1792e());
    }

    /* renamed from: a */
    public static Document m2476a(InputStream inputStream, String str, String str2) throws IOException {
        return m2471b(inputStream, str, str2, C21350e.m1792e());
    }

    /* renamed from: a */
    public static Document m2475a(InputStream inputStream, String str, String str2, C21350e eVar) throws IOException {
        return m2471b(inputStream, str, str2, eVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m2477a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[32768];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                outputStream.write(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Document m2471b(InputStream inputStream, String str, String str2, C21350e eVar) throws IOException {
        Document document;
        C21244n nVar;
        if (inputStream == null) {
            return new Document(str2);
        }
        boolean z = false;
        C21199a a = C21199a.m2532a(inputStream, 32768, 0);
        a.mark(32768);
        ByteBuffer a2 = m2478a(a, 5119);
        boolean z2 = a.read() == -1;
        a.reset();
        C21213a a3 = m2473a(a2);
        String str3 = a3 != null ? a3.f65829a : str;
        Document document2 = null;
        if (str3 == null) {
            try {
                CharBuffer decode = Charset.forName("UTF-8").decode(a2);
                if (decode.hasArray()) {
                    document = eVar.m1806a(new CharArrayReader(decode.array()), str2);
                } else {
                    document = eVar.m1805a(decode.toString(), str2);
                }
                Iterator<Element> it2 = document.m2185k("meta[http-equiv=content-type], meta[charset]").iterator();
                String str4 = null;
                while (it2.hasNext()) {
                    Element next = it2.next();
                    if (next.mo2001d("http-equiv")) {
                        str4 = m2474a(next.mo1999e(C16398a.f51310e));
                    }
                    if (str4 == null && next.mo2001d("charset")) {
                        str4 = next.mo1999e("charset");
                        continue;
                    }
                    if (str4 != null) {
                        break;
                    }
                }
                if (str4 == null && document.mo1997h() > 0) {
                    AbstractC21239j e = document.m2037e(0);
                    if (e instanceof C21244n) {
                        nVar = (C21244n) e;
                    } else {
                        if (e instanceof C21233d) {
                            C21233d dVar = (C21233d) e;
                            if (dVar.m2092d()) {
                                nVar = dVar.m2091f();
                            }
                        }
                        nVar = null;
                    }
                    if (nVar != null && nVar.m2007b().equalsIgnoreCase(XMLConstants.XML_NS_PREFIX)) {
                        str4 = nVar.mo1999e(OutputKeys.ENCODING);
                    }
                }
                String b = m2470b(str4);
                if (b != null && !b.equalsIgnoreCase("UTF-8")) {
                    str3 = b.trim().replaceAll("[\"']", "");
                } else if (z2) {
                    document2 = document;
                }
            } catch (UncheckedIOException e2) {
                throw e2.ioException();
            }
        } else {
            C21220c.m2334a(str3, "Must set charset arg to character set of file to parse. Set to null to attempt to detect from HTML");
        }
        if (document2 == null) {
            if (str3 == null) {
                str3 = "UTF-8";
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(a, str3), 32768);
            if (a3 != null && a3.f65830b) {
                if (bufferedReader.skip(1L) == 1) {
                    z = true;
                }
                C21220c.m2333a(z);
            }
            try {
                document2 = eVar.m1806a(bufferedReader, str2);
                Charset forName = Charset.forName(str3);
                document2.m2293p().m2287a(forName);
                if (!forName.canEncode()) {
                    document2.m2311a(Charset.forName("UTF-8"));
                }
            } catch (UncheckedIOException e3) {
                throw e3.ioException();
            }
        }
        a.close();
        return document2;
    }

    /* renamed from: a */
    public static ByteBuffer m2478a(InputStream inputStream, int i) throws IOException {
        C21220c.m2332a(i >= 0, "maxSize must be 0 (unlimited) or larger");
        return C21199a.m2532a(inputStream, 32768, i).m2534a(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ByteBuffer m2480a() {
        return ByteBuffer.allocate(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m2474a(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = f65826d.matcher(str);
        if (matcher.find()) {
            return m2470b(matcher.group(1).trim().replace("charset=", ""));
        }
        return null;
    }

    /* renamed from: b */
    private static String m2470b(String str) {
        if (!(str == null || str.length() == 0)) {
            String replaceAll = str.trim().replaceAll("[\"']", "");
            try {
                if (Charset.isSupported(replaceAll)) {
                    return replaceAll;
                }
                String upperCase = replaceAll.toUpperCase(Locale.ENGLISH);
                if (Charset.isSupported(upperCase)) {
                    return upperCase;
                }
            } catch (IllegalCharsetNameException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static String m2472b() {
        StringBuilder a = C21201c.m2528a();
        Random random = new Random();
        for (int i = 0; i < 32; i++) {
            char[] cArr = f65828f;
            a.append(cArr[random.nextInt(cArr.length)]);
        }
        return C21201c.m2523a(a);
    }

    /* renamed from: a */
    private static C21213a m2473a(ByteBuffer byteBuffer) {
        byteBuffer.mark();
        byte[] bArr = new byte[4];
        if (byteBuffer.remaining() >= bArr.length) {
            byteBuffer.get(bArr);
            byteBuffer.rewind();
        }
        if ((bArr[0] == 0 && bArr[1] == 0 && bArr[2] == -2 && bArr[3] == -1) || (bArr[0] == -1 && bArr[1] == -2 && bArr[2] == 0 && bArr[3] == 0)) {
            return new C21213a("UTF-32", false);
        }
        if ((bArr[0] == -2 && bArr[1] == -1) || (bArr[0] == -1 && bArr[1] == -2)) {
            return new C21213a("UTF-16", false);
        }
        if (bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65) {
            return new C21213a("UTF-8", true);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.jsoup.helper.a$a */
    /* loaded from: classes.dex */
    public static class C21213a {

        /* renamed from: a */
        private final String f65829a;

        /* renamed from: b */
        private final boolean f65830b;

        public C21213a(String str, boolean z) {
            this.f65829a = str;
            this.f65830b = z;
        }
    }
}
