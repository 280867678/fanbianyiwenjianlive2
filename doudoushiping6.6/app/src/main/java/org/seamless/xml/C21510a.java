package org.seamless.xml;

import java.io.InputStream;
import java.io.Reader;
import java.net.URI;
import java.net.URL;
import java.util.Map;
import java.util.logging.Logger;
import org.w3c.dom.p601ls.LSInput;
import org.w3c.dom.p601ls.LSResourceResolver;

/* renamed from: org.seamless.xml.a */
/* loaded from: classes.dex */
public class C21510a implements LSResourceResolver {

    /* renamed from: a */
    private static Logger f66659a = Logger.getLogger(C21510a.class.getName());

    /* renamed from: b */
    private final Map<URI, URL> f66660b;

    public C21510a(Map<URI, URL> map) {
        this.f66660b = map;
    }

    @Override // org.w3c.dom.p601ls.LSResourceResolver
    public LSInput resolveResource(String str, String str2, String str3, String str4, String str5) {
        Logger logger = f66659a;
        logger.finest("Trying to resolve system identifier URI in catalog: " + str4);
        URL url = this.f66660b.get(URI.create(str4));
        if (url != null) {
            Logger logger2 = f66659a;
            logger2.finest("Loading catalog resource: " + url);
            try {
                C21511a aVar = new C21511a(url.openStream());
                aVar.setBaseURI(str5);
                aVar.setSystemId(str4);
                aVar.setPublicId(str3);
                return aVar;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } else {
            Logger logger3 = f66659a;
            logger3.info("System identifier not found in catalog, continuing with default resolution (this most likely means remote HTTP request!): " + str4);
            return null;
        }
    }

    /* renamed from: org.seamless.xml.a$a */
    /* loaded from: classes.dex */
    private static final class C21511a implements LSInput {

        /* renamed from: a */
        InputStream f66661a;

        @Override // org.w3c.dom.p601ls.LSInput
        public String getBaseURI() {
            return null;
        }

        @Override // org.w3c.dom.p601ls.LSInput
        public boolean getCertifiedText() {
            return false;
        }

        @Override // org.w3c.dom.p601ls.LSInput
        public Reader getCharacterStream() {
            return null;
        }

        @Override // org.w3c.dom.p601ls.LSInput
        public String getEncoding() {
            return null;
        }

        @Override // org.w3c.dom.p601ls.LSInput
        public String getPublicId() {
            return null;
        }

        @Override // org.w3c.dom.p601ls.LSInput
        public String getStringData() {
            return null;
        }

        @Override // org.w3c.dom.p601ls.LSInput
        public String getSystemId() {
            return null;
        }

        @Override // org.w3c.dom.p601ls.LSInput
        public void setBaseURI(String str) {
        }

        @Override // org.w3c.dom.p601ls.LSInput
        public void setByteStream(InputStream inputStream) {
        }

        @Override // org.w3c.dom.p601ls.LSInput
        public void setCertifiedText(boolean z) {
        }

        @Override // org.w3c.dom.p601ls.LSInput
        public void setCharacterStream(Reader reader) {
        }

        @Override // org.w3c.dom.p601ls.LSInput
        public void setEncoding(String str) {
        }

        @Override // org.w3c.dom.p601ls.LSInput
        public void setPublicId(String str) {
        }

        @Override // org.w3c.dom.p601ls.LSInput
        public void setStringData(String str) {
        }

        @Override // org.w3c.dom.p601ls.LSInput
        public void setSystemId(String str) {
        }

        public C21511a(InputStream inputStream) {
            this.f66661a = inputStream;
        }

        @Override // org.w3c.dom.p601ls.LSInput
        public InputStream getByteStream() {
            return this.f66661a;
        }
    }
}
