package com.amazonaws.regions;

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
/* loaded from: classes.dex */
public class RegionMetadataParser {
    @Deprecated
    public List<Region> a(InputStream inputStream) throws IOException {
        return a(inputStream, false);
    }

    private static List<Region> a(InputStream inputStream, boolean z) throws IOException {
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
        } catch (IOException e) {
            throw e;
        } catch (Exception e2) {
            throw new IOException("Unable to parse region metadata file: " + e2.getMessage(), e2);
        }
    }

    private static Region a(Element element, boolean z) {
        Region region = new Region(a("Name", element), a("Domain", element));
        NodeList elementsByTagName = element.getElementsByTagName("Endpoint");
        for (int i = 0; i < elementsByTagName.getLength(); i++) {
            a(region, (Element) elementsByTagName.item(i), z);
        }
        return region;
    }

    private static void a(Region region, Element element, boolean z) {
        String a = a("ServiceName", element);
        String a2 = a("Hostname", element);
        String a3 = a("Http", element);
        String a4 = a("Https", element);
        if (!z || a(a2)) {
            region.e().put(a, a2);
            region.b().put(a, Boolean.valueOf("true".equals(a3)));
            region.c().put(a, Boolean.valueOf("true".equals(a4)));
            return;
        }
        throw new IllegalStateException("Invalid service endpoint (" + a2 + ") is detected.");
    }

    private static String a(String str, Element element) {
        Node item = element.getElementsByTagName(str).item(0);
        if (item == null) {
            return null;
        }
        return item.getChildNodes().item(0).getNodeValue();
    }

    private static boolean a(String str) {
        return str.endsWith(".amazonaws.com");
    }
}
