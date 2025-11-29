package org.fourthline.cling.model.meta;

import java.net.URI;
import java.net.URL;
import java.util.logging.Logger;
import org.fourthline.cling.model.Validatable;
import org.fourthline.cling.model.types.DLNACaps;
import org.fourthline.cling.model.types.DLNADoc;

public class DeviceDetails implements Validatable {
    private static final Logger log = Logger.getLogger(DeviceDetails.class.getName());
    private final URL baseURL;
    private final DLNACaps dlnaCaps;
    private final DLNADoc[] dlnaDocs;
    private final String friendlyName;
    private final ManufacturerDetails manufacturerDetails;
    private final ModelDetails modelDetails;
    private final URI presentationURI;
    private final DLNACaps secProductCaps;
    private final String serialNumber;
    private final String upc;

    public DeviceDetails(String str) {
        this(null, str, null, null, null, null, null);
    }

    public DeviceDetails(String str, DLNADoc[] dLNADocArr, DLNACaps dLNACaps) {
        this(null, str, null, null, null, null, null, dLNADocArr, dLNACaps);
    }

    public DeviceDetails(String str, ManufacturerDetails manufacturerDetails) {
        this(null, str, manufacturerDetails, null, null, null, null);
    }

    public DeviceDetails(String str, ManufacturerDetails manufacturerDetails, DLNADoc[] dLNADocArr, DLNACaps dLNACaps) {
        this(null, str, manufacturerDetails, null, null, null, null, dLNADocArr, dLNACaps);
    }

    public DeviceDetails(String str, ManufacturerDetails manufacturerDetails, ModelDetails modelDetails) {
        this(null, str, manufacturerDetails, modelDetails, null, null, null);
    }

    public DeviceDetails(String str, ManufacturerDetails manufacturerDetails, ModelDetails modelDetails, DLNADoc[] dLNADocArr, DLNACaps dLNACaps) {
        this(null, str, manufacturerDetails, modelDetails, null, null, null, dLNADocArr, dLNACaps);
    }

    public DeviceDetails(String str, ManufacturerDetails manufacturerDetails, ModelDetails modelDetails, DLNADoc[] dLNADocArr, DLNACaps dLNACaps, DLNACaps dLNACaps2) {
        this(null, str, manufacturerDetails, modelDetails, null, null, null, dLNADocArr, dLNACaps, dLNACaps2);
    }

    public DeviceDetails(String str, ManufacturerDetails manufacturerDetails, ModelDetails modelDetails, String str2, String str3) {
        this(null, str, manufacturerDetails, modelDetails, str2, str3, null);
    }

    public DeviceDetails(String str, ManufacturerDetails manufacturerDetails, ModelDetails modelDetails, String str2, String str3, DLNADoc[] dLNADocArr, DLNACaps dLNACaps) {
        this(null, str, manufacturerDetails, modelDetails, str2, str3, null, dLNADocArr, dLNACaps);
    }

    public DeviceDetails(String str, URI uri) {
        this(null, str, null, null, null, null, uri);
    }

    public DeviceDetails(String str, URI uri, DLNADoc[] dLNADocArr, DLNACaps dLNACaps) {
        this(null, str, null, null, null, null, uri, dLNADocArr, dLNACaps);
    }

    public DeviceDetails(String str, ManufacturerDetails manufacturerDetails, ModelDetails modelDetails, URI uri) {
        this(null, str, manufacturerDetails, modelDetails, null, null, uri);
    }

    public DeviceDetails(String str, ManufacturerDetails manufacturerDetails, ModelDetails modelDetails, URI uri, DLNADoc[] dLNADocArr, DLNACaps dLNACaps) {
        this(null, str, manufacturerDetails, modelDetails, null, null, uri, dLNADocArr, dLNACaps);
    }

    public DeviceDetails(String str, ManufacturerDetails manufacturerDetails, ModelDetails modelDetails, String str2, String str3, URI uri) {
        this(null, str, manufacturerDetails, modelDetails, str2, str3, uri);
    }

    public DeviceDetails(String str, ManufacturerDetails manufacturerDetails, ModelDetails modelDetails, String str2, String str3, URI uri, DLNADoc[] dLNADocArr, DLNACaps dLNACaps) {
        this(null, str, manufacturerDetails, modelDetails, str2, str3, uri, dLNADocArr, dLNACaps);
    }

    public DeviceDetails(String str, ManufacturerDetails manufacturerDetails, ModelDetails modelDetails, String str2, String str3, String str4) throws IllegalArgumentException {
        this(null, str, manufacturerDetails, modelDetails, str2, str3, URI.create(str4));
    }

    public DeviceDetails(String str, ManufacturerDetails manufacturerDetails, ModelDetails modelDetails, String str2, String str3, String str4, DLNADoc[] dLNADocArr, DLNACaps dLNACaps) throws IllegalArgumentException {
        this(null, str, manufacturerDetails, modelDetails, str2, str3, URI.create(str4), dLNADocArr, dLNACaps);
    }

    public DeviceDetails(URL url, String str, ManufacturerDetails manufacturerDetails, ModelDetails modelDetails, String str2, String str3, URI uri) {
        this(url, str, manufacturerDetails, modelDetails, str2, str3, uri, null, null);
    }

    public DeviceDetails(URL url, String str, ManufacturerDetails manufacturerDetails, ModelDetails modelDetails, String str2, String str3, URI uri, DLNADoc[] dLNADocArr, DLNACaps dLNACaps) {
        this(url, str, manufacturerDetails, modelDetails, str2, str3, uri, dLNADocArr, dLNACaps, null);
    }

    public DeviceDetails(URL url, String str, ManufacturerDetails manufacturerDetails, ModelDetails modelDetails, String str2, String str3, URI uri, DLNADoc[] dLNADocArr, DLNACaps dLNACaps, DLNACaps dLNACaps2) {
        this.baseURL = url;
        this.friendlyName = str;
        if (manufacturerDetails == null) {
            manufacturerDetails = new ManufacturerDetails();
        }
        this.manufacturerDetails = manufacturerDetails;
        if (modelDetails == null) {
            modelDetails = new ModelDetails();
        }
        this.modelDetails = modelDetails;
        this.serialNumber = str2;
        this.upc = str3;
        this.presentationURI = uri;
        if (dLNADocArr == null) {
            dLNADocArr = new DLNADoc[null];
        }
        this.dlnaDocs = dLNADocArr;
        this.dlnaCaps = dLNACaps;
        this.secProductCaps = dLNACaps2;
    }

    public URL getBaseURL() {
        return this.baseURL;
    }

    public String getFriendlyName() {
        return this.friendlyName;
    }

    public ManufacturerDetails getManufacturerDetails() {
        return this.manufacturerDetails;
    }

    public ModelDetails getModelDetails() {
        return this.modelDetails;
    }

    public String getSerialNumber() {
        return this.serialNumber;
    }

    public String getUpc() {
        return this.upc;
    }

    public URI getPresentationURI() {
        return this.presentationURI;
    }

    public DLNADoc[] getDlnaDocs() {
        return this.dlnaDocs;
    }

    public DLNACaps getDlnaCaps() {
        return this.dlnaCaps;
    }

    public DLNACaps getSecProductCaps() {
        return this.secProductCaps;
    }

    public java.util.List<org.fourthline.cling.model.ValidationError> validate() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = r4.getUpc();
        if (r1 == 0) goto L_0x0054;
    L_0x000b:
        r1 = r4.getUpc();
        r1 = r1.length();
        r2 = 12;
        if (r1 == r2) goto L_0x0032;
    L_0x0017:
        r1 = log;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "UPnP specification violation, UPC must be 12 digits: ";
        r2.append(r3);
        r3 = r4.getUpc();
        r2.append(r3);
        r2 = r2.toString();
        r1.fine(r2);
        goto L_0x0054;
    L_0x0032:
        r1 = r4.getUpc();	 Catch:{ NumberFormatException -> 0x003a }
        java.lang.Long.parseLong(r1);	 Catch:{ NumberFormatException -> 0x003a }
        goto L_0x0054;
    L_0x003a:
        r1 = log;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "UPnP specification violation, UPC must be 12 digits all-numeric: ";
        r2.append(r3);
        r3 = r4.getUpc();
        r2.append(r3);
        r2 = r2.toString();
        r1.fine(r2);
    L_0x0054:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.model.meta.DeviceDetails.validate():java.util.List<org.fourthline.cling.model.ValidationError>");
    }
}
