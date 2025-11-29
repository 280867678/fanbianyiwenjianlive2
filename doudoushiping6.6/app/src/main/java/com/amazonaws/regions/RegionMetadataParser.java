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
/* loaded from: classes2.dex */
public class RegionMetadataParser {

    /* renamed from: a */
    private static final String f7742a = "Region";

    /* renamed from: b */
    private static final String f7743b = "Name";

    /* renamed from: c */
    private static final String f7744c = "Domain";

    /* renamed from: d */
    private static final String f7745d = "Endpoint";

    /* renamed from: e */
    private static final String f7746e = "ServiceName";

    /* renamed from: f */
    private static final String f7747f = "Http";

    /* renamed from: g */
    private static final String f7748g = "Https";

    /* renamed from: h */
    private static final String f7749h = "Hostname";

    /* renamed from: a */
    public static RegionMetadata m64580a(InputStream inputStream) throws IOException {
        return new RegionMetadata(m64574b(inputStream, false));
    }

    @Deprecated
    /* renamed from: b */
    public List<Region> m64575b(InputStream inputStream) throws IOException {
        return m64574b(inputStream, false);
    }

    @Deprecated
    /* renamed from: a */
    public List<Region> m64579a(InputStream inputStream, boolean z) throws IOException {
        return m64574b(inputStream, z);
    }

    /* renamed from: b */
    private static List<Region> m64574b(InputStream inputStream, boolean z) throws IOException {
        try {
            try {
                Document parse = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(inputStream);
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
                NodeList elementsByTagName = parse.getElementsByTagName(f7742a);
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < elementsByTagName.getLength(); i++) {
                    Node item = elementsByTagName.item(i);
                    if (item.getNodeType() == 1) {
                        arrayList.add(m64576a((Element) item, z));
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
    private static Region m64576a(Element element, boolean z) {
        Region region = new Region(m64577a(f7743b, element), m64577a(f7744c, element));
        NodeList elementsByTagName = element.getElementsByTagName(f7745d);
        for (int i = 0; i < elementsByTagName.getLength(); i++) {
            m64581a(region, (Element) elementsByTagName.item(i), z);
        }
        return region;
    }

    /* renamed from: a */
    private static void m64581a(Region region, Element element, boolean z) {
        String a = m64577a(f7746e, element);
        String a2 = m64577a(f7749h, element);
        String a3 = m64577a(f7747f, element);
        String a4 = m64577a(f7748g, element);
        if (!z || m64578a(a2)) {
            region.m64594c().put(a, a2);
            region.m64592d().put(a, Boolean.valueOf("true".equals(a3)));
            region.m64590e().put(a, Boolean.valueOf("true".equals(a4)));
            return;
        }
        throw new IllegalStateException("Invalid service endpoint (" + a2 + ") is detected.");
    }

    /* renamed from: a */
    private static String m64577a(String str, Element element) {
        Node item = element.getElementsByTagName(str).item(0);
        if (item == null) {
            return null;
        }
        return item.getChildNodes().item(0).getNodeValue();
    }

    /* renamed from: a */
    private static boolean m64578a(String str) {
        return str.endsWith(".amazonaws.com");
    }
}
