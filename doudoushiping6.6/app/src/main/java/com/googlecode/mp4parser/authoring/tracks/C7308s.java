package com.googlecode.mp4parser.authoring.tracks;

import com.google.android.exoplayer2.text.p214f.C6639b;
import com.googlecode.mp4parser.authoring.AbstractC7234a;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.C7260i;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.C3845ba;
import com.p137d.p138a.p141c.C4341e;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.namespace.NamespaceContext;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.s */
/* loaded from: classes4.dex */
public class C7308s extends AbstractC7234a {

    /* renamed from: d */
    public static final String f24360d = "http://www.smpte-ra.org/schemas/2052-1/2010/smpte-tt";

    /* renamed from: e */
    C7260i f24361e = new C7260i();

    /* renamed from: f */
    C3833as f24362f = new C3833as();

    /* renamed from: g */
    C4341e f24363g = new C4341e();

    /* renamed from: h */
    List<AbstractC7257f> f24364h = new ArrayList();

    /* renamed from: i */
    C3845ba f24365i = new C3845ba();

    /* renamed from: j */
    boolean f24366j;

    /* renamed from: k */
    private long[] f24367k;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: p */
    public String mo45728p() {
        return "subt";
    }

    /* renamed from: a */
    static long m45745a(String str) {
        Matcher matcher = Pattern.compile("([0-9][0-9]):([0-9][0-9]):([0-9][0-9])([\\.:][0-9][0-9]?[0-9]?)?").matcher(str);
        if (matcher.matches()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            String group3 = matcher.group(3);
            String group4 = matcher.group(4);
            if (group4 == null) {
                group4 = ".000";
            }
            String replace = group4.replace(C16737c.f52579I, ".");
            double parseLong = (Long.parseLong(group) * 60 * 60 * 1000) + (Long.parseLong(group2) * 60 * 1000) + (Long.parseLong(group3) * 1000);
            Double.isNaN(parseLong);
            return (long) (parseLong + (Double.parseDouble("0" + replace) * 1000.0d));
        }
        throw new RuntimeException("Cannot match " + str + " to time expression");
    }

    /* renamed from: a */
    public static String m45744a(Document document) {
        return document.getDocumentElement().getAttribute("xml:lang");
    }

    /* renamed from: b */
    public static long m45743b(Document document) {
        XPathFactory newInstance = XPathFactory.newInstance();
        C7311a aVar = new C7311a();
        XPath newXPath = newInstance.newXPath();
        newXPath.setNamespaceContext(aVar);
        try {
            NodeList nodeList = (NodeList) newXPath.compile("//*[@begin]").evaluate(document, XPathConstants.NODESET);
            long j = 0;
            for (int i = 0; i < nodeList.getLength(); i++) {
                j = Math.min(m45745a(nodeList.item(i).getAttributes().getNamedItem("begin").getNodeValue()), j);
            }
            return j;
        } catch (XPathExpressionException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: c */
    public static long m45742c(Document document) {
        long j;
        XPathFactory newInstance = XPathFactory.newInstance();
        C7311a aVar = new C7311a();
        XPath newXPath = newInstance.newXPath();
        newXPath.setNamespaceContext(aVar);
        try {
            NodeList nodeList = (NodeList) newXPath.compile("//*[@begin]").evaluate(document, XPathConstants.NODESET);
            long j2 = 0;
            for (int i = 0; i < nodeList.getLength(); i++) {
                Node item = nodeList.item(i);
                String nodeValue = item.getAttributes().getNamedItem("begin").getNodeValue();
                if (item.getAttributes().getNamedItem("dur") != null) {
                    j = m45745a(nodeValue) + m45745a(item.getAttributes().getNamedItem("dur").getNodeValue());
                } else if (item.getAttributes().getNamedItem(C6639b.f21504M) != null) {
                    j = m45745a(item.getAttributes().getNamedItem(C6639b.f21504M).getNodeValue());
                } else {
                    throw new RuntimeException("neither end nor dur attribute is present");
                }
                j2 = Math.max(j, j2);
            }
            return j2;
        } catch (XPathExpressionException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C7308s(java.io.File... r17) throws java.io.IOException, javax.xml.parsers.ParserConfigurationException, org.xml.sax.SAXException, javax.xml.xpath.XPathExpressionException {
        /*
            Method dump skipped, instructions count: 485
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.googlecode.mp4parser.authoring.tracks.C7308s.<init>(java.io.File[]):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public byte[] m45746a(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[8096];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 == read) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public C3833as mo45730n() {
        return this.f24362f;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: m */
    public long[] mo45731m() {
        long[] jArr = new long[this.f24367k.length];
        for (int i = 0; i < jArr.length; i++) {
            jArr[i] = (this.f24367k[i] * this.f24361e.m45863b()) / 1000;
        }
        return jArr;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: o */
    public C7260i mo45729o() {
        return this.f24361e;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        return this.f24364h;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: d */
    public C3845ba mo45734d() {
        return this.f24365i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.googlecode.mp4parser.authoring.tracks.s$a */
    /* loaded from: classes4.dex */
    public static class C7311a implements NamespaceContext {
        private C7311a() {
        }

        @Override // javax.xml.namespace.NamespaceContext
        public String getNamespaceURI(String str) {
            if (str.equals("ttml")) {
                return "http://www.w3.org/ns/ttml";
            }
            if (str.equals("smpte")) {
                return C7308s.f24360d;
            }
            return null;
        }

        @Override // javax.xml.namespace.NamespaceContext
        public Iterator getPrefixes(String str) {
            return Arrays.asList("ttml", "smpte").iterator();
        }

        @Override // javax.xml.namespace.NamespaceContext
        public String getPrefix(String str) {
            if (str.equals("http://www.w3.org/ns/ttml")) {
                return "ttml";
            }
            if (str.equals(C7308s.f24360d)) {
                return "smpte";
            }
            return null;
        }
    }
}
