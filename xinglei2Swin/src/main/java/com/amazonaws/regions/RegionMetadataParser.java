package com.amazonaws.regions;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import org.w3c.dom.Element;

@Deprecated
public class RegionMetadataParser {
    private static final String DOMAIN_TAG = "Domain";
    private static final String ENDPOINT_TAG = "Endpoint";
    private static final String HOSTNAME_TAG = "Hostname";
    private static final String HTTPS_TAG = "Https";
    private static final String HTTP_TAG = "Http";
    private static final String REGION_ID_TAG = "Name";
    private static final String REGION_TAG = "Region";
    private static final String SERVICE_TAG = "ServiceName";

    public static RegionMetadata parse(InputStream inputStream) throws IOException {
        return new RegionMetadata(internalParse(inputStream, false));
    }

    @Deprecated
    public List<Region> parseRegionMetadata(InputStream inputStream) throws IOException {
        return internalParse(inputStream, false);
    }

    @Deprecated
    public List<Region> parseRegionMetadata(InputStream inputStream, boolean z) throws IOException {
        return internalParse(inputStream, z);
    }

    private static java.util.List<com.amazonaws.regions.Region> internalParse(java.io.InputStream r5, boolean r6) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = javax.xml.parsers.DocumentBuilderFactory.newInstance();	 Catch:{ IOException -> 0x0057, Exception -> 0x003b }
        r0 = r0.newDocumentBuilder();	 Catch:{ IOException -> 0x0057, Exception -> 0x003b }
        r0 = r0.parse(r5);	 Catch:{ IOException -> 0x0057, Exception -> 0x003b }
        r5.close();	 Catch:{ IOException -> 0x000f }
    L_0x000f:
        r5 = "Region";
        r5 = r0.getElementsByTagName(r5);
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = 0;
    L_0x001b:
        r2 = r5.getLength();
        if (r1 >= r2) goto L_0x0038;
    L_0x0021:
        r2 = r5.item(r1);
        r3 = r2.getNodeType();
        r4 = 1;
        if (r3 != r4) goto L_0x0035;
    L_0x002c:
        r2 = (org.w3c.dom.Element) r2;
        r2 = parseRegionElement(r2, r6);
        r0.add(r2);
    L_0x0035:
        r1 = r1 + 1;
        goto L_0x001b;
    L_0x0038:
        return r0;
    L_0x0039:
        r6 = move-exception;
        goto L_0x0059;
    L_0x003b:
        r6 = move-exception;
        r0 = new java.io.IOException;	 Catch:{ all -> 0x0039 }
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0039 }
        r1.<init>();	 Catch:{ all -> 0x0039 }
        r2 = "Unable to parse region metadata file: ";	 Catch:{ all -> 0x0039 }
        r1.append(r2);	 Catch:{ all -> 0x0039 }
        r2 = r6.getMessage();	 Catch:{ all -> 0x0039 }
        r1.append(r2);	 Catch:{ all -> 0x0039 }
        r1 = r1.toString();	 Catch:{ all -> 0x0039 }
        r0.<init>(r1, r6);	 Catch:{ all -> 0x0039 }
        throw r0;	 Catch:{ all -> 0x0039 }
    L_0x0057:
        r6 = move-exception;	 Catch:{ all -> 0x0039 }
        throw r6;	 Catch:{ all -> 0x0039 }
    L_0x0059:
        r5.close();	 Catch:{ IOException -> 0x005c }
    L_0x005c:
        goto L_0x005e;
    L_0x005d:
        throw r6;
    L_0x005e:
        goto L_0x005d;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.regions.RegionMetadataParser.internalParse(java.io.InputStream, boolean):java.util.List<com.amazonaws.regions.Region>");
    }

    private static Region parseRegionElement(Element element, boolean z) {
        Region region = new Region(getChildElementValue(REGION_ID_TAG, element), getChildElementValue(DOMAIN_TAG, element));
        element = element.getElementsByTagName(ENDPOINT_TAG);
        for (int i = 0; i < element.getLength(); i++) {
            addRegionEndpoint(region, (Element) element.item(i), z);
        }
        return region;
    }

    private static void addRegionEndpoint(Region region, Element element, boolean z) {
        String childElementValue = getChildElementValue(SERVICE_TAG, element);
        String childElementValue2 = getChildElementValue(HOSTNAME_TAG, element);
        String childElementValue3 = getChildElementValue(HTTP_TAG, element);
        element = getChildElementValue(HTTPS_TAG, element);
        if (z) {
            if (!verifyLegacyEndpoint(childElementValue2)) {
                element = new StringBuilder();
                element.append("Invalid service endpoint (");
                element.append(childElementValue2);
                element.append(") is detected.");
                throw new IllegalStateException(element.toString());
            }
        }
        region.getServiceEndpoints().put(childElementValue, childElementValue2);
        childElementValue2 = "true";
        region.getHttpSupport().put(childElementValue, Boolean.valueOf(childElementValue2.equals(childElementValue3)));
        region.getHttpsSupport().put(childElementValue, Boolean.valueOf(childElementValue2.equals(element)));
    }

    private static String getChildElementValue(String str, Element element) {
        str = element.getElementsByTagName(str).item(0);
        if (str == null) {
            return null;
        }
        return str.getChildNodes().item(0).getNodeValue();
    }

    private static boolean verifyLegacyEndpoint(String str) {
        return str.endsWith(".amazonaws.com");
    }
}
