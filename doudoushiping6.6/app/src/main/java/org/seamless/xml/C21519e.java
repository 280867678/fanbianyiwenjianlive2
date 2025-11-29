package org.seamless.xml;

import java.net.URI;
import java.net.URL;
import java.util.HashMap;
import java.util.logging.Logger;
import javax.xml.XMLConstants;
import javax.xml.parsers.SAXParserFactory;
import javax.xml.transform.Source;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.helpers.DefaultHandler;
import org.xml.sax.helpers.XMLReaderFactory;

/* renamed from: org.seamless.xml.e */
/* loaded from: classes.dex */
public class C21519e {

    /* renamed from: xr */
    private final XMLReader f66665xr;
    private static final Logger log = Logger.getLogger(C21519e.class.getName());
    public static final URI XML_SCHEMA_NAMESPACE = URI.create("http://www.w3.org/2001/xml.xsd");
    public static final URL XML_SCHEMA_RESOURCE = Thread.currentThread().getContextClassLoader().getResource("org/seamless/schemas/xml.xsd");

    protected Source[] getSchemaSources() {
        return null;
    }

    public C21519e() {
        this(null);
    }

    public C21519e(DefaultHandler defaultHandler) {
        this.f66665xr = create();
        if (defaultHandler != null) {
            this.f66665xr.setContentHandler(defaultHandler);
        }
    }

    public void setContentHandler(ContentHandler contentHandler) {
        this.f66665xr.setContentHandler(contentHandler);
    }

    protected XMLReader create() {
        try {
            if (getSchemaSources() == null) {
                return XMLReaderFactory.createXMLReader();
            }
            SAXParserFactory newInstance = SAXParserFactory.newInstance();
            newInstance.setNamespaceAware(true);
            newInstance.setSchema(createSchema(getSchemaSources()));
            XMLReader xMLReader = newInstance.newSAXParser().getXMLReader();
            xMLReader.setErrorHandler(getErrorHandler());
            return xMLReader;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    protected Schema createSchema(Source[] sourceArr) {
        try {
            SchemaFactory newInstance = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            newInstance.setResourceResolver(new C21510a(new HashMap<URI, URL>() { // from class: org.seamless.xml.SAXParser$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    put(C21519e.XML_SCHEMA_NAMESPACE, C21519e.XML_SCHEMA_RESOURCE);
                }
            }));
            return newInstance.newSchema(sourceArr);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    protected ErrorHandler getErrorHandler() {
        return new C21521b();
    }

    public void parse(InputSource inputSource) throws ParserException {
        try {
            this.f66665xr.parse(inputSource);
        } catch (Exception e) {
            throw new ParserException(e);
        }
    }

    /* renamed from: org.seamless.xml.e$b */
    /* loaded from: classes.dex */
    public class C21521b implements ErrorHandler {
        public C21521b() {
        }

        @Override // org.xml.sax.ErrorHandler
        public void warning(SAXParseException sAXParseException) throws SAXException {
            throw new SAXException(sAXParseException);
        }

        @Override // org.xml.sax.ErrorHandler
        public void error(SAXParseException sAXParseException) throws SAXException {
            throw new SAXException(sAXParseException);
        }

        @Override // org.xml.sax.ErrorHandler
        public void fatalError(SAXParseException sAXParseException) throws SAXException {
            throw new SAXException(sAXParseException);
        }
    }

    /* renamed from: org.seamless.xml.e$a */
    /* loaded from: classes.dex */
    public static class C21520a<I> extends DefaultHandler {
        protected Attributes attributes;
        protected StringBuilder characters;
        protected I instance;
        protected C21520a parent;
        protected C21519e parser;

        protected boolean isLastElement(String str, String str2, String str3) {
            return false;
        }

        public C21520a(I i) {
            this(i, null, null);
        }

        public C21520a(I i, C21519e eVar) {
            this(i, eVar, null);
        }

        public C21520a(I i, C21520a aVar) {
            this(i, aVar.getParser(), aVar);
        }

        public C21520a(I i, C21519e eVar, C21520a aVar) {
            this.characters = new StringBuilder();
            this.instance = i;
            this.parser = eVar;
            this.parent = aVar;
            if (eVar != null) {
                eVar.setContentHandler(this);
            }
        }

        public I getInstance() {
            return this.instance;
        }

        public C21519e getParser() {
            return this.parser;
        }

        public C21520a getParent() {
            return this.parent;
        }

        protected void switchToParent() {
            C21520a aVar;
            C21519e eVar = this.parser;
            if (eVar != null && (aVar = this.parent) != null) {
                eVar.setContentHandler(aVar);
                this.attributes = null;
            }
        }

        public String getCharacters() {
            return this.characters.toString();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            this.characters = new StringBuilder();
            this.attributes = new AttributesImpl(attributes);
            Logger logger = C21519e.log;
            logger.finer(getClass().getSimpleName() + " starting: " + str2);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i, int i2) throws SAXException {
            this.characters.append(cArr, i, i2);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) throws SAXException {
            if (isLastElement(str, str2, str3)) {
                Logger logger = C21519e.log;
                logger.finer(getClass().getSimpleName() + ": last element, switching to parent: " + str2);
                switchToParent();
                return;
            }
            Logger logger2 = C21519e.log;
            logger2.finer(getClass().getSimpleName() + " ending: " + str2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public Attributes getAttributes() {
            return this.attributes;
        }
    }
}
