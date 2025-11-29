package p067e.p068a.p087s;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

@Deprecated
/* renamed from: e.a.s.c */
/* loaded from: classes.dex */
public class RegionMetadataParser {
    @Deprecated
    /* renamed from: a */
    public List<Region> m10658a(InputStream inputStream) throws IOException {
        return m10657a(inputStream, false);
    }

    /* renamed from: a */
    public static List<Region> m10657a(InputStream inputStream, boolean z) throws IOException {
        try {
            try {
                Document parse = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(inputStream);
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
                NodeList elementsByTagName = parse.getElementsByTagName("Region");
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < elementsByTagName.getLength(); i++) {
                    Node item = elementsByTagName.item(i);
                    if (item.getNodeType() == 1) {
                        arrayList.add(m10654a((Element) item, z));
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
        } catch (IOException e) {
            throw e;
        } catch (Exception e2) {
            throw new IOException("Unable to parse region metadata file: " + e2.getMessage(), e2);
        }
    }

    /* renamed from: a */
    public static Region m10654a(Element element, boolean z) {
        Region aVar = new Region(m10655a("Name", element), m10655a("Domain", element));
        NodeList elementsByTagName = element.getElementsByTagName("Endpoint");
        for (int i = 0; i < elementsByTagName.getLength(); i++) {
            m10659a(aVar, (Element) elementsByTagName.item(i), z);
        }
        return aVar;
    }

    /* renamed from: a */
    public static void m10659a(Region aVar, Element element, boolean z) {
        String a = m10655a("ServiceName", element);
        String a2 = m10655a("Hostname", element);
        String a3 = m10655a("Http", element);
        String a4 = m10655a("Https", element);
        if (!z || m10656a(a2)) {
            aVar.m10662e().put(a, a2);
            aVar.m10667b().put(a, Boolean.valueOf("true".equals(a3)));
            aVar.m10665c().put(a, Boolean.valueOf("true".equals(a4)));
            return;
        }
        throw new IllegalStateException("Invalid service endpoint (" + a2 + ") is detected.");
    }

    /* renamed from: a */
    public static String m10655a(String str, Element element) {
        Node item = element.getElementsByTagName(str).item(0);
        if (item == null) {
            return null;
        }
        return item.getChildNodes().item(0).getNodeValue();
    }

    /* renamed from: a */
    public static boolean m10656a(String str) {
        return str.endsWith(".amazonaws.com");
    }
}
