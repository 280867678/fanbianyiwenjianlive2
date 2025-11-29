package e.a.s;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* compiled from: RegionMetadataParser.java */
@Deprecated
/* loaded from: classes.dex */
public class c {
    @Deprecated
    public List<a> a(InputStream inputStream) throws IOException {
        return a(inputStream, false);
    }

    public static List<a> a(InputStream inputStream, boolean z) throws IOException {
        try {
            try {
                Document parse = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(inputStream);
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
                NodeList elementsByTagName = parse.getElementsByTagName("Region");
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < elementsByTagName.getLength(); i2++) {
                    Node item = elementsByTagName.item(i2);
                    if (item.getNodeType() == 1) {
                        arrayList.add(a((Element) item, z));
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        } catch (IOException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new IOException("Unable to parse region metadata file: " + e3.getMessage(), e3);
        }
    }

    public static a a(Element element, boolean z) {
        a aVar = new a(a("Name", element), a("Domain", element));
        NodeList elementsByTagName = element.getElementsByTagName("Endpoint");
        for (int i2 = 0; i2 < elementsByTagName.getLength(); i2++) {
            a(aVar, (Element) elementsByTagName.item(i2), z);
        }
        return aVar;
    }

    public static void a(a aVar, Element element, boolean z) {
        String a2 = a("ServiceName", element);
        String a3 = a("Hostname", element);
        String a4 = a("Http", element);
        String a5 = a("Https", element);
        if (!z || a(a3)) {
            aVar.e().put(a2, a3);
            aVar.b().put(a2, Boolean.valueOf("true".equals(a4)));
            aVar.c().put(a2, Boolean.valueOf("true".equals(a5)));
            return;
        }
        throw new IllegalStateException("Invalid service endpoint (" + a3 + ") is detected.");
    }

    public static String a(String str, Element element) {
        Node item = element.getElementsByTagName(str).item(0);
        if (item == null) {
            return null;
        }
        return item.getChildNodes().item(0).getNodeValue();
    }

    public static boolean a(String str) {
        return str.endsWith(".amazonaws.com");
    }
}
