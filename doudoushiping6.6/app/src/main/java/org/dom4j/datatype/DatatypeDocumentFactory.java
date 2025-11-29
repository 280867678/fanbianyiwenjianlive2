package org.dom4j.datatype;

import java.io.PrintStream;
import javax.xml.XMLConstants;
import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20395i;
import org.dom4j.DocumentFactory;
import org.dom4j.Namespace;
import org.dom4j.QName;
import org.dom4j.p556io.SAXReader;
import org.xml.sax.EntityResolver;
import org.xml.sax.InputSource;

/* loaded from: classes.dex */
public class DatatypeDocumentFactory extends DocumentFactory {

    /* renamed from: a */
    private static final boolean f62748a = false;
    protected static transient DatatypeDocumentFactory singleton = new DatatypeDocumentFactory();

    /* renamed from: b */
    private static final Namespace f62749b = Namespace.get("xsi", XMLConstants.W3C_XML_SCHEMA_INSTANCE_NS_URI);

    /* renamed from: c */
    private static final QName f62750c = QName.get("schemaLocation", f62749b);

    /* renamed from: d */
    private static final QName f62751d = QName.get("noNamespaceSchemaLocation", f62749b);
    private SAXReader xmlSchemaReader = new SAXReader();
    private boolean autoLoadSchema = true;
    private C20386b schemaBuilder = new C20386b(this);

    public static DocumentFactory getInstance() {
        return singleton;
    }

    public void loadSchema(AbstractC20392f fVar) {
        this.schemaBuilder.m6745a(fVar);
    }

    public void loadSchema(AbstractC20392f fVar, Namespace namespace) {
        this.schemaBuilder.m6744a(fVar, namespace);
    }

    public DatatypeElementFactory getElementFactory(QName qName) {
        DocumentFactory documentFactory = qName.getDocumentFactory();
        if (documentFactory instanceof DatatypeElementFactory) {
            return (DatatypeElementFactory) documentFactory;
        }
        return null;
    }

    @Override // org.dom4j.DocumentFactory
    public AbstractC20362a createAttribute(AbstractC20395i iVar, QName qName, String str) {
        AbstractC20392f fVar = null;
        if (this.autoLoadSchema && qName.equals(f62751d)) {
            if (iVar != null) {
                fVar = iVar.getDocument();
            }
            loadSchema(fVar, str);
        } else if (this.autoLoadSchema && qName.equals(f62750c)) {
            if (iVar != null) {
                fVar = iVar.getDocument();
            }
            loadSchema(fVar, str.substring(str.indexOf(32) + 1), iVar.getNamespaceForURI(str.substring(0, str.indexOf(32))));
        }
        return super.createAttribute(iVar, qName, str);
    }

    protected void loadSchema(AbstractC20392f fVar, String str) {
        try {
            EntityResolver entityResolver = fVar.getEntityResolver();
            if (entityResolver != null) {
                InputSource resolveEntity = entityResolver.resolveEntity(null, str);
                if (entityResolver != null) {
                    loadSchema(this.xmlSchemaReader.m6634a(resolveEntity));
                    return;
                }
                throw new InvalidSchemaException("Could not resolve the URI: " + str);
            }
            throw new InvalidSchemaException("No EntityResolver available for resolving URI: " + str);
        } catch (Exception e) {
            PrintStream printStream = System.out;
            printStream.println("Failed to load schema: " + str);
            PrintStream printStream2 = System.out;
            printStream2.println("Caught: " + e);
            e.printStackTrace();
            throw new InvalidSchemaException("Failed to load schema: " + str);
        }
    }

    protected void loadSchema(AbstractC20392f fVar, String str, Namespace namespace) {
        try {
            EntityResolver entityResolver = fVar.getEntityResolver();
            if (entityResolver != null) {
                InputSource resolveEntity = entityResolver.resolveEntity(null, str);
                if (entityResolver != null) {
                    loadSchema(this.xmlSchemaReader.m6634a(resolveEntity), namespace);
                    return;
                }
                throw new InvalidSchemaException("Could not resolve the URI: " + str);
            }
            throw new InvalidSchemaException("No EntityResolver available for resolving URI: " + str);
        } catch (Exception e) {
            PrintStream printStream = System.out;
            printStream.println("Failed to load schema: " + str);
            PrintStream printStream2 = System.out;
            printStream2.println("Caught: " + e);
            e.printStackTrace();
            throw new InvalidSchemaException("Failed to load schema: " + str);
        }
    }
}
