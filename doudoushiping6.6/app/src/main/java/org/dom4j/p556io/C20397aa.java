package org.dom4j.p556io;

import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.util.C2794j;
import com.google.android.exoplayer2.C6011c;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import javax.xml.XMLConstants;
import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20382c;
import org.dom4j.AbstractC20391e;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20394h;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20440l;
import org.dom4j.AbstractC20441m;
import org.dom4j.AbstractC20443o;
import org.dom4j.AbstractC20444p;
import org.dom4j.Namespace;
import org.dom4j.tree.C20460g;
import org.dom4j.util.C20469g;
import org.seamless.xml.AbstractC21512b;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.SAXNotRecognizedException;
import org.xml.sax.SAXNotSupportedException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.XMLFilterImpl;

/* renamed from: org.dom4j.io.aa */
/* loaded from: classes.dex */
public class C20397aa extends XMLFilterImpl implements LexicalHandler {

    /* renamed from: a */
    private static final String f62802a = " ";

    /* renamed from: b */
    private boolean f62806b;

    /* renamed from: e */
    protected int f62807e;

    /* renamed from: f */
    protected boolean f62808f;

    /* renamed from: g */
    protected Writer f62809g;

    /* renamed from: i */
    private boolean f62810i;

    /* renamed from: j */
    private C20460g f62811j;

    /* renamed from: k */
    private C20413m f62812k;

    /* renamed from: l */
    private boolean f62813l;

    /* renamed from: m */
    private int f62814m;

    /* renamed from: n */
    private StringBuffer f62815n;

    /* renamed from: o */
    private boolean f62816o;

    /* renamed from: p */
    private char f62817p;

    /* renamed from: q */
    private boolean f62818q;

    /* renamed from: r */
    private LexicalHandler f62819r;

    /* renamed from: s */
    private boolean f62820s;

    /* renamed from: t */
    private boolean f62821t;

    /* renamed from: u */
    private Map<String, String> f62822u;

    /* renamed from: v */
    private int f62823v;

    /* renamed from: h */
    static final /* synthetic */ boolean f62805h = !C20397aa.class.desiredAssertionStatus();

    /* renamed from: c */
    protected static final String[] f62803c = {"http://xml.org/sax/properties/lexical-handler", "http://xml.org/sax/handlers/LexicalHandler"};

    /* renamed from: d */
    protected static final C20413m f62804d = new C20413m();

    public C20397aa(Writer writer) {
        this(writer, f62804d);
    }

    public C20397aa(Writer writer, C20413m mVar) {
        this.f62806b = true;
        this.f62810i = false;
        this.f62808f = false;
        this.f62811j = new C20460g();
        this.f62813l = true;
        this.f62814m = 0;
        this.f62815n = new StringBuffer();
        this.f62816o = false;
        this.f62809g = writer;
        this.f62812k = mVar;
        this.f62811j.m6090a(Namespace.NO_NAMESPACE);
    }

    public C20397aa() {
        this.f62806b = true;
        this.f62810i = false;
        this.f62808f = false;
        this.f62811j = new C20460g();
        this.f62813l = true;
        this.f62814m = 0;
        this.f62815n = new StringBuffer();
        this.f62816o = false;
        this.f62812k = f62804d;
        this.f62809g = new BufferedWriter(new OutputStreamWriter(System.out));
        this.f62818q = true;
        this.f62811j.m6090a(Namespace.NO_NAMESPACE);
    }

    public C20397aa(OutputStream outputStream) throws UnsupportedEncodingException {
        this.f62806b = true;
        this.f62810i = false;
        this.f62808f = false;
        this.f62811j = new C20460g();
        this.f62813l = true;
        this.f62814m = 0;
        this.f62815n = new StringBuffer();
        this.f62816o = false;
        this.f62812k = f62804d;
        this.f62809g = m6598a(outputStream, this.f62812k.m6398c());
        this.f62818q = true;
        this.f62811j.m6090a(Namespace.NO_NAMESPACE);
    }

    public C20397aa(OutputStream outputStream, C20413m mVar) throws UnsupportedEncodingException {
        this.f62806b = true;
        this.f62810i = false;
        this.f62808f = false;
        this.f62811j = new C20460g();
        this.f62813l = true;
        this.f62814m = 0;
        this.f62815n = new StringBuffer();
        this.f62816o = false;
        this.f62812k = mVar;
        this.f62809g = m6598a(outputStream, mVar.m6398c());
        this.f62818q = true;
        this.f62811j.m6090a(Namespace.NO_NAMESPACE);
    }

    public C20397aa(C20413m mVar) throws UnsupportedEncodingException {
        this.f62806b = true;
        this.f62810i = false;
        this.f62808f = false;
        this.f62811j = new C20460g();
        this.f62813l = true;
        this.f62814m = 0;
        this.f62815n = new StringBuffer();
        this.f62816o = false;
        this.f62812k = mVar;
        this.f62809g = m6598a(System.out, mVar.m6398c());
        this.f62818q = true;
        this.f62811j.m6090a(Namespace.NO_NAMESPACE);
    }

    /* renamed from: a */
    public void m6597a(Writer writer) {
        this.f62809g = writer;
        this.f62818q = false;
    }

    /* renamed from: a */
    public void m6599a(OutputStream outputStream) throws UnsupportedEncodingException {
        this.f62809g = m6598a(outputStream, this.f62812k.m6398c());
        this.f62818q = true;
    }

    /* renamed from: d */
    public boolean m6567d() {
        return this.f62813l;
    }

    /* renamed from: a */
    public void m6581a(boolean z) {
        this.f62813l = z;
    }

    /* renamed from: a */
    public void m6601a(int i) {
        this.f62814m = i;
    }

    /* renamed from: e */
    public int m6565e() {
        if (this.f62823v == 0) {
            this.f62823v = m6545o();
        }
        return this.f62823v;
    }

    /* renamed from: b */
    public void m6580b(int i) {
        this.f62823v = i;
    }

    /* renamed from: f */
    public void m6563f() throws IOException {
        this.f62809g.flush();
    }

    /* renamed from: g */
    public void m6561g() throws IOException {
        this.f62809g.close();
    }

    /* renamed from: h */
    public void m6559h() throws IOException {
        this.f62809g.write(this.f62812k.m6408a());
    }

    /* renamed from: a */
    public void m6592a(AbstractC20362a aVar) throws IOException {
        m6578b(aVar);
        if (this.f62818q) {
            m6563f();
        }
    }

    /* renamed from: a */
    public void m6589a(AbstractC20392f fVar) throws IOException {
        mo6433a();
        if (fVar.getDocType() != null) {
            m6551l();
            m6577b(fVar.getDocType());
        }
        int nodeCount = fVar.nodeCount();
        for (int i = 0; i < nodeCount; i++) {
            m6568c(fVar.node(i));
        }
        m6549m();
        if (this.f62818q) {
            m6563f();
        }
    }

    /* renamed from: b */
    public void m6576b(AbstractC20395i iVar) throws IOException {
        mo6429a(iVar);
        if (this.f62818q) {
            m6563f();
        }
    }

    /* renamed from: a */
    public void m6591a(AbstractC20382c cVar) throws IOException {
        mo6432a(cVar.getText());
        if (this.f62818q) {
            m6563f();
        }
    }

    /* renamed from: a */
    public void m6590a(AbstractC20391e eVar) throws IOException {
        m6552k(eVar.getText());
        if (this.f62818q) {
            m6563f();
        }
    }

    /* renamed from: a */
    public void m6588a(AbstractC20394h hVar) throws IOException {
        m6577b(hVar);
        if (this.f62818q) {
            m6563f();
        }
    }

    /* renamed from: b */
    public void m6575b(AbstractC20440l lVar) throws IOException {
        mo6428a(lVar);
        if (this.f62818q) {
            m6563f();
        }
    }

    /* renamed from: a */
    public void m6593a(Namespace namespace) throws IOException {
        m6579b(namespace);
        if (this.f62818q) {
            m6563f();
        }
    }

    /* renamed from: a */
    public void m6586a(AbstractC20443o oVar) throws IOException {
        m6573b(oVar);
        if (this.f62818q) {
            m6563f();
        }
    }

    /* renamed from: i */
    public void m6556i(String str) throws IOException {
        mo6426b(str);
        if (this.f62818q) {
            m6563f();
        }
    }

    /* renamed from: a */
    public void m6585a(AbstractC20444p pVar) throws IOException {
        mo6426b(pVar.getText());
        if (this.f62818q) {
            m6563f();
        }
    }

    /* renamed from: a */
    public void m6587a(AbstractC20441m mVar) throws IOException {
        m6568c(mVar);
        if (this.f62818q) {
            m6563f();
        }
    }

    /* renamed from: a */
    public void m6596a(Object obj) throws IOException {
        if (obj instanceof AbstractC20441m) {
            m6587a((AbstractC20441m) obj);
        } else if (obj instanceof String) {
            m6556i((String) obj);
        } else if (obj instanceof List) {
            for (Object obj2 : (List) obj) {
                m6596a(obj2);
            }
        } else if (obj != null) {
            throw new IOException("Invalid object: " + obj);
        }
    }

    /* renamed from: c */
    public void m6569c(AbstractC20395i iVar) throws IOException {
        this.f62809g.write("<");
        this.f62809g.write(iVar.getQualifiedName());
        m6560g(iVar);
        m6558h(iVar);
        this.f62809g.write(">");
    }

    /* renamed from: d */
    public void m6566d(AbstractC20395i iVar) throws IOException {
        mo6423c(iVar.getQualifiedName());
    }

    @Override // org.xml.sax.helpers.XMLFilterImpl, org.xml.sax.XMLReader
    public void parse(InputSource inputSource) throws IOException, SAXException {
        m6553k();
        super.parse(inputSource);
    }

    @Override // org.xml.sax.helpers.XMLFilterImpl, org.xml.sax.XMLReader
    public void setProperty(String str, Object obj) throws SAXNotRecognizedException, SAXNotSupportedException {
        for (String str2 : f62803c) {
            if (str2.equals(str)) {
                m6582a((LexicalHandler) obj);
                return;
            }
        }
        super.setProperty(str, obj);
    }

    @Override // org.xml.sax.helpers.XMLFilterImpl, org.xml.sax.XMLReader
    public Object getProperty(String str) throws SAXNotRecognizedException, SAXNotSupportedException {
        for (String str2 : f62803c) {
            if (str2.equals(str)) {
                return m6557i();
            }
        }
        return super.getProperty(str);
    }

    /* renamed from: a */
    public void m6582a(LexicalHandler lexicalHandler) {
        if (lexicalHandler != null) {
            this.f62819r = lexicalHandler;
            return;
        }
        throw new NullPointerException("Null lexical handler");
    }

    /* renamed from: i */
    public LexicalHandler m6557i() {
        return this.f62819r;
    }

    @Override // org.xml.sax.helpers.XMLFilterImpl, org.xml.sax.ContentHandler
    public void setDocumentLocator(Locator locator) {
        super.setDocumentLocator(locator);
    }

    @Override // org.xml.sax.helpers.XMLFilterImpl, org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
        try {
            mo6433a();
            super.startDocument();
        } catch (IOException e) {
            m6600a(e);
        }
    }

    @Override // org.xml.sax.helpers.XMLFilterImpl, org.xml.sax.ContentHandler
    public void endDocument() throws SAXException {
        super.endDocument();
        if (this.f62818q) {
            try {
                m6563f();
            } catch (IOException unused) {
            }
        }
    }

    @Override // org.xml.sax.helpers.XMLFilterImpl, org.xml.sax.ContentHandler
    public void startPrefixMapping(String str, String str2) throws SAXException {
        if (this.f62822u == null) {
            this.f62822u = new HashMap();
        }
        this.f62822u.put(str, str2);
        super.startPrefixMapping(str, str2);
    }

    @Override // org.xml.sax.helpers.XMLFilterImpl, org.xml.sax.ContentHandler
    public void endPrefixMapping(String str) throws SAXException {
        super.endPrefixMapping(str);
    }

    @Override // org.xml.sax.helpers.XMLFilterImpl, org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
        try {
            this.f62816o = false;
            m6549m();
            m6551l();
            this.f62809g.write("<");
            this.f62809g.write(str3);
            m6555j();
            m6584a(attributes);
            this.f62809g.write(">");
            this.f62814m++;
            this.f62807e = 1;
            this.f62810i = false;
            super.startElement(str, str2, str3, attributes);
        } catch (IOException e) {
            m6600a(e);
        }
    }

    @Override // org.xml.sax.helpers.XMLFilterImpl, org.xml.sax.ContentHandler
    public void endElement(String str, String str2, String str3) throws SAXException {
        try {
            this.f62816o = false;
            this.f62814m--;
            if (this.f62810i) {
                m6549m();
                m6551l();
            }
            mo6423c(str3);
            this.f62807e = 1;
            this.f62810i = true;
            super.endElement(str, str2, str3);
        } catch (IOException e) {
            m6600a(e);
        }
    }

    @Override // org.xml.sax.helpers.XMLFilterImpl, org.xml.sax.ContentHandler
    public void characters(char[] cArr, int i, int i2) throws SAXException {
        if (cArr != null && cArr.length != 0 && i2 > 0) {
            try {
                String valueOf = String.valueOf(cArr, i, i2);
                if (this.f62813l) {
                    valueOf = m6550l(valueOf);
                }
                if (this.f62812k.m6387h()) {
                    if (this.f62807e == 3 && !this.f62816o) {
                        this.f62809g.write(32);
                    } else if (this.f62816o && Character.isWhitespace(this.f62817p)) {
                        this.f62809g.write(32);
                    } else if (this.f62807e == 1 && this.f62812k.m6385i() && this.f62810i && Character.isWhitespace(cArr[0])) {
                        this.f62809g.write(" ");
                    }
                    String str = "";
                    StringTokenizer stringTokenizer = new StringTokenizer(valueOf);
                    while (stringTokenizer.hasMoreTokens()) {
                        this.f62809g.write(str);
                        this.f62809g.write(stringTokenizer.nextToken());
                        str = " ";
                    }
                } else {
                    this.f62809g.write(valueOf);
                }
                this.f62816o = true;
                this.f62817p = cArr[(i + i2) - 1];
                this.f62807e = 3;
                super.characters(cArr, i, i2);
            } catch (IOException e) {
                m6600a(e);
            }
        }
    }

    @Override // org.xml.sax.helpers.XMLFilterImpl, org.xml.sax.ContentHandler
    public void ignorableWhitespace(char[] cArr, int i, int i2) throws SAXException {
        super.ignorableWhitespace(cArr, i, i2);
    }

    @Override // org.xml.sax.helpers.XMLFilterImpl, org.xml.sax.ContentHandler
    public void processingInstruction(String str, String str2) throws SAXException {
        try {
            m6551l();
            this.f62809g.write("<?");
            this.f62809g.write(str);
            this.f62809g.write(" ");
            this.f62809g.write(str2);
            this.f62809g.write("?>");
            m6549m();
            this.f62807e = 7;
            super.processingInstruction(str, str2);
        } catch (IOException e) {
            m6600a(e);
        }
    }

    @Override // org.xml.sax.helpers.XMLFilterImpl, org.xml.sax.DTDHandler
    public void notationDecl(String str, String str2, String str3) throws SAXException {
        super.notationDecl(str, str2, str3);
    }

    @Override // org.xml.sax.helpers.XMLFilterImpl, org.xml.sax.DTDHandler
    public void unparsedEntityDecl(String str, String str2, String str3, String str4) throws SAXException {
        super.unparsedEntityDecl(str, str2, str3, str4);
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void startDTD(String str, String str2, String str3) throws SAXException {
        this.f62821t = true;
        try {
            m6594a(str, str2, str3);
        } catch (IOException e) {
            m6600a(e);
        }
        LexicalHandler lexicalHandler = this.f62819r;
        if (lexicalHandler != null) {
            lexicalHandler.startDTD(str, str2, str3);
        }
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void endDTD() throws SAXException {
        this.f62821t = false;
        LexicalHandler lexicalHandler = this.f62819r;
        if (lexicalHandler != null) {
            lexicalHandler.endDTD();
        }
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void startCDATA() throws SAXException {
        try {
            this.f62809g.write(AbstractC21512b.CDATA_BEGIN);
        } catch (IOException e) {
            m6600a(e);
        }
        LexicalHandler lexicalHandler = this.f62819r;
        if (lexicalHandler != null) {
            lexicalHandler.startCDATA();
        }
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void endCDATA() throws SAXException {
        try {
            this.f62809g.write(AbstractC21512b.CDATA_END);
        } catch (IOException e) {
            m6600a(e);
        }
        LexicalHandler lexicalHandler = this.f62819r;
        if (lexicalHandler != null) {
            lexicalHandler.endCDATA();
        }
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void startEntity(String str) throws SAXException {
        try {
            m6554j(str);
        } catch (IOException e) {
            m6600a(e);
        }
        LexicalHandler lexicalHandler = this.f62819r;
        if (lexicalHandler != null) {
            lexicalHandler.startEntity(str);
        }
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void endEntity(String str) throws SAXException {
        LexicalHandler lexicalHandler = this.f62819r;
        if (lexicalHandler != null) {
            lexicalHandler.endEntity(str);
        }
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void comment(char[] cArr, int i, int i2) throws SAXException {
        if (this.f62820s || !this.f62821t) {
            try {
                this.f62816o = false;
                m6552k(new String(cArr, i, i2));
            } catch (IOException e) {
                m6600a(e);
            }
        }
        LexicalHandler lexicalHandler = this.f62819r;
        if (lexicalHandler != null) {
            lexicalHandler.comment(cArr, i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo6429a(AbstractC20395i iVar) throws IOException {
        int nodeCount = iVar.nodeCount();
        String qualifiedName = iVar.getQualifiedName();
        m6549m();
        m6551l();
        this.f62809g.write("<");
        this.f62809g.write(qualifiedName);
        int b = this.f62811j.m6089b();
        Namespace namespace = iVar.getNamespace();
        if (m6570c(namespace)) {
            this.f62811j.m6090a(namespace);
            m6579b(namespace);
        }
        boolean z = true;
        for (int i = 0; i < nodeCount; i++) {
            AbstractC20441m node = iVar.node(i);
            if (node instanceof Namespace) {
                Namespace namespace2 = (Namespace) node;
                if (m6570c(namespace2)) {
                    this.f62811j.m6090a(namespace2);
                    m6579b(namespace2);
                }
            } else if ((node instanceof AbstractC20395i) || (node instanceof AbstractC20391e)) {
                z = false;
            }
        }
        m6558h(iVar);
        this.f62807e = 1;
        if (nodeCount <= 0) {
            mo6421d(qualifiedName);
        } else {
            this.f62809g.write(">");
            if (z) {
                m6562f(iVar);
            } else {
                this.f62814m++;
                m6562f(iVar);
                this.f62814m--;
                m6549m();
                m6551l();
            }
            this.f62809g.write("</");
            this.f62809g.write(qualifiedName);
            this.f62809g.write(">");
        }
        while (this.f62811j.m6089b() > b) {
            this.f62811j.m6098a();
        }
        this.f62807e = 1;
    }

    /* renamed from: e */
    protected final boolean m6564e(AbstractC20395i iVar) {
        AbstractC20362a attribute = iVar.attribute("space");
        return attribute != null ? XMLConstants.XML_NS_PREFIX.equals(attribute.getNamespacePrefix()) && "preserve".equals(attribute.getText()) : this.f62808f;
    }

    /* renamed from: f */
    protected void m6562f(AbstractC20395i iVar) throws IOException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean h = this.f62812k.m6387h();
        boolean z4 = this.f62808f;
        boolean z5 = true;
        if (h) {
            this.f62808f = m6564e(iVar);
            h = !this.f62808f;
        }
        if (!h) {
            loop1: while (true) {
                AbstractC20441m mVar = null;
                for (AbstractC20441m mVar2 : iVar.content()) {
                    if (mVar2 instanceof AbstractC20444p) {
                        m6568c(mVar2);
                        mVar = mVar2;
                    } else {
                        if (mVar != null && this.f62812k.m6385i() && C20469g.m6021b(mVar.getText())) {
                            this.f62809g.write(" ");
                        }
                        m6568c(mVar2);
                    }
                }
                break loop1;
            }
        } else {
            AbstractC20444p pVar = null;
            StringBuilder sb = null;
            for (AbstractC20441m mVar3 : iVar.content()) {
                if (!(mVar3 instanceof AbstractC20444p)) {
                    if (!z5 && this.f62812k.m6385i()) {
                        if (sb != null) {
                            z3 = C20469g.m6022a(sb);
                        } else {
                            z3 = pVar != null ? C20469g.m6022a(pVar.getText()) : false;
                        }
                        if (z3) {
                            this.f62809g.write(" ");
                        }
                    }
                    if (pVar != null) {
                        if (sb != null) {
                            mo6426b(sb.toString());
                            sb = null;
                        } else {
                            mo6426b(pVar.getText());
                        }
                        if (this.f62812k.m6385i()) {
                            if (sb != null) {
                                z2 = C20469g.m6021b(sb);
                            } else {
                                z2 = C20469g.m6021b(pVar.getText());
                            }
                            if (z2) {
                                this.f62809g.write(" ");
                            }
                        }
                        pVar = null;
                    }
                    m6568c(mVar3);
                    z5 = false;
                } else if (pVar == null) {
                    pVar = (AbstractC20444p) mVar3;
                } else {
                    if (sb == null) {
                        sb = new StringBuilder(pVar.getText());
                    }
                    sb.append(mVar3.getText());
                }
            }
            if (pVar != null) {
                if (!z5 && this.f62812k.m6385i()) {
                    if (sb != null) {
                        z = C20469g.m6022a(sb);
                    } else {
                        z = C20469g.m6022a(pVar.getText());
                    }
                    if (z) {
                        this.f62809g.write(" ");
                    }
                }
                if (sb != null) {
                    mo6426b(sb.toString());
                } else {
                    mo6426b(pVar.getText());
                }
            }
        }
        this.f62808f = z4;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo6432a(String str) throws IOException {
        this.f62809g.write(AbstractC21512b.CDATA_BEGIN);
        if (str != null) {
            this.f62809g.write(str);
        }
        this.f62809g.write(AbstractC21512b.CDATA_END);
        this.f62807e = 4;
    }

    /* renamed from: b */
    protected void m6577b(AbstractC20394h hVar) throws IOException {
        if (hVar != null) {
            hVar.write(this.f62809g);
            m6549m();
        }
    }

    /* renamed from: b */
    protected void m6579b(Namespace namespace) throws IOException {
        if (namespace != null) {
            m6595a(namespace.getPrefix(), namespace.getURI());
        }
    }

    /* renamed from: j */
    protected void m6555j() throws IOException {
        Map<String, String> map = this.f62822u;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                m6595a(entry.getKey(), entry.getValue());
            }
            this.f62822u = null;
        }
    }

    /* renamed from: a */
    protected void m6595a(String str, String str2) throws IOException {
        if (str == null || str.length() <= 0) {
            this.f62809g.write(" xmlns=\"");
        } else {
            this.f62809g.write(" xmlns:");
            this.f62809g.write(str);
            this.f62809g.write("=\"");
        }
        this.f62809g.write(str2);
        this.f62809g.write("\"");
    }

    /* renamed from: g */
    protected void m6560g(AbstractC20395i iVar) throws IOException {
        if (f62805h || iVar != null) {
            for (Namespace namespace : iVar.declaredNamespaces()) {
                m6579b(namespace);
                this.f62811j.m6090a(namespace);
            }
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: b */
    protected void m6573b(AbstractC20443o oVar) throws IOException {
        this.f62809g.write("<?");
        this.f62809g.write(oVar.getName());
        this.f62809g.write(" ");
        this.f62809g.write(oVar.getText());
        this.f62809g.write("?>");
        m6549m();
        this.f62807e = 7;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo6426b(String str) throws IOException {
        if (str != null && str.length() > 0) {
            if (this.f62813l) {
                str = m6550l(str);
            }
            if (this.f62812k.m6387h()) {
                boolean z = true;
                StringTokenizer stringTokenizer = new StringTokenizer(str);
                while (stringTokenizer.hasMoreTokens()) {
                    String nextToken = stringTokenizer.nextToken();
                    if (z) {
                        z = false;
                        if (this.f62807e == 3) {
                            this.f62809g.write(" ");
                        }
                    } else {
                        this.f62809g.write(" ");
                    }
                    this.f62809g.write(nextToken);
                    this.f62807e = 3;
                }
                return;
            }
            this.f62807e = 3;
            this.f62809g.write(str);
        }
    }

    /* renamed from: b */
    protected void m6574b(AbstractC20441m mVar) throws IOException {
        String text = mVar.getText();
        if (text != null && text.length() > 0) {
            if (this.f62813l) {
                text = m6550l(text);
            }
            this.f62807e = 3;
            this.f62809g.write(text);
        }
    }

    /* renamed from: c */
    protected void m6568c(AbstractC20441m mVar) throws IOException {
        switch (mVar.getNodeType()) {
            case 1:
                mo6429a((AbstractC20395i) mVar);
                return;
            case 2:
                m6578b((AbstractC20362a) mVar);
                return;
            case 3:
                m6574b(mVar);
                return;
            case 4:
                mo6432a(mVar.getText());
                return;
            case 5:
                mo6428a((AbstractC20440l) mVar);
                return;
            case 6:
            case 11:
            case 12:
            default:
                throw new IOException("Invalid node type: " + mVar);
            case 7:
                m6573b((AbstractC20443o) mVar);
                return;
            case 8:
                m6552k(mVar.getText());
                return;
            case 9:
                m6589a((AbstractC20392f) mVar);
                return;
            case 10:
                m6577b((AbstractC20394h) mVar);
                return;
            case 13:
                return;
        }
    }

    /* renamed from: k */
    protected void m6553k() {
        XMLReader parent = getParent();
        if (parent != null) {
            for (String str : f62803c) {
                try {
                    parent.setProperty(str, this);
                    return;
                } catch (SAXNotRecognizedException | SAXNotSupportedException unused) {
                }
            }
            return;
        }
        throw new NullPointerException("No parent for filter");
    }

    /* renamed from: a */
    protected void m6594a(String str, String str2, String str3) throws IOException {
        boolean z;
        this.f62809g.write("<!DOCTYPE ");
        this.f62809g.write(str);
        if (str2 == null || str2.equals("")) {
            z = false;
        } else {
            this.f62809g.write(" PUBLIC \"");
            this.f62809g.write(str2);
            this.f62809g.write("\"");
            z = true;
        }
        if (str3 != null && !str3.equals("")) {
            if (!z) {
                this.f62809g.write(" SYSTEM");
            }
            this.f62809g.write(" \"");
            this.f62809g.write(str3);
            this.f62809g.write("\"");
        }
        this.f62809g.write(">");
        m6549m();
    }

    /* renamed from: a */
    protected void mo6428a(AbstractC20440l lVar) throws IOException {
        if (!m6543q()) {
            m6554j(lVar.getName());
        } else {
            this.f62809g.write(lVar.getText());
        }
    }

    /* renamed from: j */
    protected void m6554j(String str) throws IOException {
        this.f62809g.write(C2773a.f5664b);
        this.f62809g.write(str);
        this.f62809g.write(C2794j.f5764b);
        this.f62807e = 5;
    }

    /* renamed from: k */
    protected void m6552k(String str) throws IOException {
        if (this.f62812k.m6402b()) {
            m6559h();
            m6551l();
        }
        this.f62809g.write("<!--");
        this.f62809g.write(str);
        this.f62809g.write("-->");
        this.f62807e = 8;
    }

    /* renamed from: h */
    protected void m6558h(AbstractC20395i iVar) throws IOException {
        int attributeCount = iVar.attributeCount();
        for (int i = 0; i < attributeCount; i++) {
            AbstractC20362a attribute = iVar.attribute(i);
            Namespace namespace = attribute.getNamespace();
            if (!(namespace == null || namespace == Namespace.NO_NAMESPACE || namespace == Namespace.XML_NAMESPACE)) {
                if (!namespace.getURI().equals(this.f62811j.m6087b(namespace.getPrefix()))) {
                    m6579b(namespace);
                    this.f62811j.m6090a(namespace);
                }
            }
            String name = attribute.getName();
            if (name.startsWith("xmlns:")) {
                String substring = name.substring(6);
                if (this.f62811j.m6096a(substring) == null) {
                    String value = attribute.getValue();
                    this.f62811j.m6095a(substring, value);
                    m6595a(substring, value);
                }
            } else if (!name.equals(XMLConstants.XMLNS_ATTRIBUTE)) {
                char m = this.f62812k.m6380m();
                this.f62809g.write(" ");
                this.f62809g.write(attribute.getQualifiedName());
                this.f62809g.write("=");
                this.f62809g.write(m);
                m6548m(attribute.getValue());
                this.f62809g.write(m);
            } else if (this.f62811j.m6079e() == null) {
                String value2 = attribute.getValue();
                this.f62811j.m6095a(null, value2);
                m6595a((String) null, value2);
            }
        }
    }

    /* renamed from: b */
    protected void m6578b(AbstractC20362a aVar) throws IOException {
        this.f62809g.write(" ");
        this.f62809g.write(aVar.getQualifiedName());
        this.f62809g.write("=");
        char m = this.f62812k.m6380m();
        this.f62809g.write(m);
        m6548m(aVar.getValue());
        this.f62809g.write(m);
        this.f62807e = 2;
    }

    /* renamed from: a */
    protected void m6584a(Attributes attributes) throws IOException {
        int length = attributes.getLength();
        for (int i = 0; i < length; i++) {
            m6583a(attributes, i);
        }
    }

    /* renamed from: a */
    protected void m6583a(Attributes attributes, int i) throws IOException {
        char m = this.f62812k.m6380m();
        this.f62809g.write(" ");
        this.f62809g.write(attributes.getQName(i));
        this.f62809g.write("=");
        this.f62809g.write(m);
        m6548m(attributes.getValue(i));
        this.f62809g.write(m);
    }

    /* renamed from: l */
    protected void m6551l() throws IOException {
        String j = this.f62812k.m6383j();
        if (j != null && j.length() > 0) {
            for (int i = 0; i < this.f62814m; i++) {
                this.f62809g.write(j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public void m6549m() throws IOException {
        if (this.f62812k.m6402b()) {
            this.f62809g.write(this.f62812k.m6408a());
        }
    }

    /* renamed from: a */
    protected Writer m6598a(OutputStream outputStream, String str) throws UnsupportedEncodingException {
        return new BufferedWriter(new OutputStreamWriter(outputStream, str));
    }

    /* renamed from: a */
    protected void mo6433a() throws IOException {
        String c = this.f62812k.m6398c();
        if (!this.f62812k.m6393e()) {
            if (c.equals("UTF8")) {
                this.f62809g.write("<?xml version=\"1.0\"");
                if (!this.f62812k.m6395d()) {
                    this.f62809g.write(" encoding=\"UTF-8\"");
                }
                this.f62809g.write("?>");
            } else {
                this.f62809g.write("<?xml version=\"1.0\"");
                if (!this.f62812k.m6395d()) {
                    Writer writer = this.f62809g;
                    writer.write(" encoding=\"" + c + "\"");
                }
                this.f62809g.write("?>");
            }
            if (this.f62812k.m6391f()) {
                m6559h();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void mo6423c(String str) throws IOException {
        this.f62809g.write("</");
        this.f62809g.write(str);
        this.f62809g.write(">");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void mo6421d(String str) throws IOException {
        if (!this.f62812k.m6389g()) {
            this.f62809g.write("/>");
            return;
        }
        this.f62809g.write("></");
        this.f62809g.write(str);
        this.f62809g.write(">");
    }

    /* renamed from: n */
    protected boolean m6547n() {
        return this.f62812k.m6389g();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082 A[SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.lang.String m6550l(java.lang.String r11) {
        /*
            r10 = this;
            int r0 = r11.length()
            r1 = 0
            r2 = 0
            r5 = r1
            r3 = 0
            r4 = 0
        L9:
            if (r3 >= r0) goto L85
            int r6 = r11.codePointAt(r3)
            r7 = 9
            if (r6 == r7) goto L51
            r7 = 10
            if (r6 == r7) goto L51
            r7 = 13
            if (r6 == r7) goto L51
            r7 = 38
            if (r6 == r7) goto L4e
            r7 = 60
            if (r6 == r7) goto L4b
            r7 = 62
            if (r6 == r7) goto L48
            r7 = 32
            if (r6 < r7) goto L31
            boolean r7 = r10.m6571c(r6)
            if (r7 == 0) goto L5b
        L31:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "&#"
            r7.append(r8)
            r7.append(r6)
            java.lang.String r8 = ";"
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            goto L5c
        L48:
            java.lang.String r7 = "&gt;"
            goto L5c
        L4b:
            java.lang.String r7 = "&lt;"
            goto L5c
        L4e:
            java.lang.String r7 = "&amp;"
            goto L5c
        L51:
            boolean r7 = r10.f62808f
            if (r7 == 0) goto L5b
            char r7 = (char) r6
            java.lang.String r7 = java.lang.String.valueOf(r7)
            goto L5c
        L5b:
            r7 = r1
        L5c:
            if (r7 == 0) goto L7a
            if (r5 != 0) goto L64
            char[] r5 = r11.toCharArray()
        L64:
            java.lang.StringBuffer r8 = r10.f62815n
            int r9 = r3 - r4
            r8.append(r5, r4, r9)
            java.lang.StringBuffer r4 = r10.f62815n
            r4.append(r7)
            int r4 = r3 + 1
            boolean r7 = java.lang.Character.isSupplementaryCodePoint(r6)
            if (r7 == 0) goto L7a
            int r4 = r4 + 1
        L7a:
            boolean r6 = java.lang.Character.isSupplementaryCodePoint(r6)
            if (r6 == 0) goto L82
            int r3 = r3 + 1
        L82:
            int r3 = r3 + 1
            goto L9
        L85:
            if (r4 != 0) goto L88
            return r11
        L88:
            if (r4 >= r0) goto L96
            if (r5 != 0) goto L90
            char[] r5 = r11.toCharArray()
        L90:
            java.lang.StringBuffer r11 = r10.f62815n
            int r3 = r3 - r4
            r11.append(r5, r4, r3)
        L96:
            java.lang.StringBuffer r11 = r10.f62815n
            java.lang.String r11 = r11.toString()
            java.lang.StringBuffer r0 = r10.f62815n
            r0.setLength(r2)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: org.dom4j.p556io.C20397aa.m6550l(java.lang.String):java.lang.String");
    }

    /* renamed from: m */
    protected void m6548m(String str) throws IOException {
        if (str != null) {
            this.f62809g.write(m6546n(str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0090 A[SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.lang.String m6546n(java.lang.String r12) {
        /*
            r11 = this;
            org.dom4j.io.m r0 = r11.f62812k
            char r0 = r0.m6380m()
            int r1 = r12.length()
            r2 = 0
            r3 = 0
            r6 = r2
            r4 = 0
            r5 = 0
        Lf:
            if (r4 >= r1) goto L94
            int r7 = r12.codePointAt(r4)
            r8 = 9
            if (r7 == r8) goto L69
            r8 = 10
            if (r7 == r8) goto L69
            r8 = 13
            if (r7 == r8) goto L69
            r8 = 34
            if (r7 == r8) goto L64
            r8 = 60
            if (r7 == r8) goto L61
            r8 = 62
            if (r7 == r8) goto L5e
            r8 = 38
            if (r7 == r8) goto L5b
            r8 = 39
            if (r7 == r8) goto L56
            r8 = 32
            if (r7 < r8) goto L3f
            boolean r8 = r11.m6571c(r7)
            if (r8 == 0) goto L69
        L3f:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "&#"
            r8.append(r9)
            r8.append(r7)
            java.lang.String r9 = ";"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            goto L6a
        L56:
            if (r0 != r8) goto L69
            java.lang.String r8 = "&apos;"
            goto L6a
        L5b:
            java.lang.String r8 = "&amp;"
            goto L6a
        L5e:
            java.lang.String r8 = "&gt;"
            goto L6a
        L61:
            java.lang.String r8 = "&lt;"
            goto L6a
        L64:
            if (r0 != r8) goto L69
            java.lang.String r8 = "&quot;"
            goto L6a
        L69:
            r8 = r2
        L6a:
            if (r8 == 0) goto L88
            if (r6 != 0) goto L72
            char[] r6 = r12.toCharArray()
        L72:
            java.lang.StringBuffer r9 = r11.f62815n
            int r10 = r4 - r5
            r9.append(r6, r5, r10)
            java.lang.StringBuffer r5 = r11.f62815n
            r5.append(r8)
            int r5 = r4 + 1
            boolean r8 = java.lang.Character.isSupplementaryCodePoint(r7)
            if (r8 == 0) goto L88
            int r5 = r5 + 1
        L88:
            boolean r7 = java.lang.Character.isSupplementaryCodePoint(r7)
            if (r7 == 0) goto L90
            int r4 = r4 + 1
        L90:
            int r4 = r4 + 1
            goto Lf
        L94:
            if (r5 != 0) goto L97
            return r12
        L97:
            if (r5 >= r1) goto La5
            if (r6 != 0) goto L9f
            char[] r6 = r12.toCharArray()
        L9f:
            java.lang.StringBuffer r12 = r11.f62815n
            int r4 = r4 - r5
            r12.append(r6, r5, r4)
        La5:
            java.lang.StringBuffer r12 = r11.f62815n
            java.lang.String r12 = r12.toString()
            java.lang.StringBuffer r0 = r11.f62815n
            r0.setLength(r3)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: org.dom4j.p556io.C20397aa.m6546n(java.lang.String):java.lang.String");
    }

    /* renamed from: c */
    protected boolean m6571c(int i) {
        int e = m6565e();
        return e > 0 && i > e;
    }

    /* renamed from: o */
    protected int m6545o() {
        String c = this.f62812k.m6398c();
        return (c == null || !c.equals(C6011c.f17781i)) ? -1 : 127;
    }

    /* renamed from: c */
    protected boolean m6570c(Namespace namespace) {
        return (namespace == null || namespace == Namespace.XML_NAMESPACE || namespace.getURI() == null || this.f62811j.m6084b(namespace)) ? false : true;
    }

    /* renamed from: a */
    protected void m6600a(IOException iOException) throws SAXException {
        throw new SAXException(iOException);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: p */
    public C20413m m6544p() {
        return this.f62812k;
    }

    /* renamed from: q */
    public boolean m6543q() {
        return this.f62806b;
    }

    /* renamed from: b */
    public void m6572b(boolean z) {
        this.f62806b = z;
    }
}
