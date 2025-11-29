package org.jsoup.helper;

import com.facebook.common.util.UriUtil;
import java.io.BufferedReader;
import java.io.CharArrayReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Random;
import java.util.regex.Pattern;
import org.jsoup.UncheckedIOException;
import org.jsoup.internal.ConstrainableInputStream;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.XmlDeclaration;
import org.jsoup.parser.Parser;

public final class DataUtil {
    static final int boundaryLength = 32;
    static final int bufferSize = 32768;
    private static final Pattern charsetPattern = Pattern.compile("(?i)\\bcharset=\\s*(?:[\"'])?([^\\s,;\"']*)");
    static final String defaultCharset = "UTF-8";
    private static final int firstReadBufferSize = 5120;
    private static final char[] mimeBoundaryChars = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    private static class BomCharset {
        private final String charset;
        private final boolean offset;

        public BomCharset(String str, boolean z) {
            this.charset = str;
            this.offset = z;
        }
    }

    private DataUtil() {
    }

    public static Document load(File file, String str, String str2) throws IOException {
        return parseInputStream(new FileInputStream(file), str, str2, Parser.htmlParser());
    }

    public static Document load(InputStream inputStream, String str, String str2) throws IOException {
        return parseInputStream(inputStream, str, str2, Parser.htmlParser());
    }

    public static Document load(InputStream inputStream, String str, String str2, Parser parser) throws IOException {
        return parseInputStream(inputStream, str, str2, parser);
    }

    static void crossStreams(InputStream inputStream, OutputStream outputStream) throws IOException {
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

    static Document parseInputStream(InputStream inputStream, String str, String str2, Parser parser) throws IOException {
        InputStream inputStream2 = inputStream;
        String str3 = str2;
        Parser parser2 = parser;
        if (inputStream2 == null) {
            return new Document(str3);
        }
        boolean z = false;
        inputStream2 = ConstrainableInputStream.wrap(inputStream2, 32768, 0);
        inputStream2.mark(32768);
        ByteBuffer readToByteBuffer = readToByteBuffer(inputStream2, 5119);
        Object obj = inputStream2.read() == -1 ? 1 : null;
        inputStream2.reset();
        BomCharset detectCharsetFromBom = detectCharsetFromBom(readToByteBuffer);
        String access$000 = detectCharsetFromBom != null ? detectCharsetFromBom.charset : str;
        String str4 = "UTF-8";
        Document document = null;
        if (access$000 == null) {
            try {
                Node parseInput;
                CharBuffer decode = Charset.forName(str4).decode(readToByteBuffer);
                if (decode.hasArray()) {
                    parseInput = parser2.parseInput(new CharArrayReader(decode.array()), str3);
                } else {
                    parseInput = parser2.parseInput(decode.toString(), str3);
                }
                Iterator it = parseInput.select("meta[http-equiv=content-type], meta[charset]").iterator();
                String str5 = null;
                while (it.hasNext()) {
                    Element element = (Element) it.next();
                    if (element.hasAttr("http-equiv")) {
                        str5 = getCharsetFromContentType(element.attr(UriUtil.LOCAL_CONTENT_SCHEME));
                    }
                    if (str5 == null) {
                        String str6 = "charset";
                        if (element.hasAttr(str6)) {
                            str5 = element.attr(str6);
                            continue;
                        } else {
                            continue;
                        }
                    }
                    if (str5 != null) {
                        break;
                    }
                }
                if (str5 == null && parseInput.childNodeSize() > 0) {
                    XmlDeclaration xmlDeclaration;
                    Node childNode = parseInput.childNode(0);
                    if (childNode instanceof XmlDeclaration) {
                        xmlDeclaration = (XmlDeclaration) childNode;
                    } else {
                        if (childNode instanceof Comment) {
                            Comment comment = (Comment) childNode;
                            if (comment.isXmlDeclaration()) {
                                xmlDeclaration = comment.asXmlDeclaration();
                            }
                        }
                        xmlDeclaration = null;
                    }
                    if (xmlDeclaration != null && xmlDeclaration.name().equalsIgnoreCase("xml")) {
                        str5 = xmlDeclaration.attr("encoding");
                    }
                }
                String validateCharset = validateCharset(str5);
                if (validateCharset != null && !validateCharset.equalsIgnoreCase(str4)) {
                    access$000 = validateCharset.trim().replaceAll("[\"']", "");
                } else if (obj != null) {
                    document = parseInput;
                }
            } catch (UncheckedIOException e) {
                throw e.ioException();
            }
        }
        Validate.notEmpty(access$000, "Must set charset arg to character set of file to parse. Set to null to attempt to detect from HTML");
        if (document == null) {
            if (access$000 == null) {
                access$000 = str4;
            }
            Reader bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, access$000), 32768);
            if (detectCharsetFromBom != null && detectCharsetFromBom.offset) {
                if (bufferedReader.skip(1) == 1) {
                    z = true;
                }
                Validate.isTrue(z);
            }
            try {
                document = parser2.parseInput(bufferedReader, str3);
                Charset forName = Charset.forName(access$000);
                document.outputSettings().charset(forName);
                if (!forName.canEncode()) {
                    document.charset(Charset.forName(str4));
                }
            } catch (UncheckedIOException e2) {
                throw e2.ioException();
            }
        }
        inputStream2.close();
        return document;
    }

    public static ByteBuffer readToByteBuffer(InputStream inputStream, int i) throws IOException {
        Validate.isTrue(i >= 0, "maxSize must be 0 (unlimited) or larger");
        return ConstrainableInputStream.wrap(inputStream, 32768, i).readToByteBuffer(i);
    }

    static ByteBuffer emptyByteBuffer() {
        return ByteBuffer.allocate(0);
    }

    static String getCharsetFromContentType(String str) {
        if (str == null) {
            return null;
        }
        str = charsetPattern.matcher(str);
        if (str.find()) {
            return validateCharset(str.group(1).trim().replace("charset=", ""));
        }
        return null;
    }

    private static java.lang.String validateCharset(java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r3 == 0) goto L_0x002a;
    L_0x0003:
        r1 = r3.length();
        if (r1 != 0) goto L_0x000a;
    L_0x0009:
        goto L_0x002a;
    L_0x000a:
        r3 = r3.trim();
        r1 = "[\"']";
        r2 = "";
        r3 = r3.replaceAll(r1, r2);
        r1 = java.nio.charset.Charset.isSupported(r3);	 Catch:{ IllegalCharsetNameException -> 0x002a }
        if (r1 == 0) goto L_0x001d;	 Catch:{ IllegalCharsetNameException -> 0x002a }
    L_0x001c:
        return r3;	 Catch:{ IllegalCharsetNameException -> 0x002a }
    L_0x001d:
        r1 = java.util.Locale.ENGLISH;	 Catch:{ IllegalCharsetNameException -> 0x002a }
        r3 = r3.toUpperCase(r1);	 Catch:{ IllegalCharsetNameException -> 0x002a }
        r1 = java.nio.charset.Charset.isSupported(r3);	 Catch:{ IllegalCharsetNameException -> 0x002a }
        if (r1 == 0) goto L_0x002a;
    L_0x0029:
        return r3;
    L_0x002a:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.helper.DataUtil.validateCharset(java.lang.String):java.lang.String");
    }

    static String mimeBoundary() {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        Random random = new Random();
        for (int i = 0; i < 32; i++) {
            char[] cArr = mimeBoundaryChars;
            borrowBuilder.append(cArr[random.nextInt(cArr.length)]);
        }
        return StringUtil.releaseBuilder(borrowBuilder);
    }

    private static BomCharset detectCharsetFromBom(ByteBuffer byteBuffer) {
        byteBuffer.mark();
        byte[] bArr = new byte[4];
        if (byteBuffer.remaining() >= bArr.length) {
            byteBuffer.get(bArr);
            byteBuffer.rewind();
        }
        if ((bArr[0] == (byte) 0 && bArr[1] == (byte) 0 && bArr[2] == (byte) -2 && bArr[3] == (byte) -1) || (bArr[0] == (byte) -1 && bArr[1] == (byte) -2 && bArr[2] == (byte) 0 && bArr[3] == (byte) 0)) {
            return new BomCharset("UTF-32", false);
        }
        if ((bArr[0] == (byte) -2 && bArr[1] == (byte) -1) || (bArr[0] == (byte) -1 && bArr[1] == (byte) -2)) {
            return new BomCharset("UTF-16", false);
        }
        return (bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65) ? new BomCharset("UTF-8", true) : null;
    }
}
