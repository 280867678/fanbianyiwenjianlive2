package org.fourthline.cling.binding.xml;

import com.slzhibo.library.utils.ConstantUtils;
import java.io.StringReader;
import java.net.URI;
import java.net.URL;
import java.util.logging.Logger;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.fourthline.cling.binding.staging.MutableDevice;
import org.fourthline.cling.binding.staging.MutableService;
import org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT;
import org.fourthline.cling.model.Namespace;
import org.fourthline.cling.model.ValidationException;
import org.fourthline.cling.model.XMLUtil;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.model.meta.Icon;
import org.fourthline.cling.model.meta.LocalDevice;
import org.fourthline.cling.model.meta.LocalService;
import org.fourthline.cling.model.meta.RemoteDevice;
import org.fourthline.cling.model.meta.RemoteService;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.model.profile.RemoteClientInfo;
import org.fourthline.cling.model.types.DLNADoc;
import org.fourthline.cling.model.types.ServiceId;
import org.fourthline.cling.model.types.ServiceType;
import org.seamless.util.Exceptions;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

public class UDA10DeviceDescriptorBinderImpl implements DeviceDescriptorBinder, ErrorHandler {
    private static Logger log = Logger.getLogger(DeviceDescriptorBinder.class.getName());

    public <D extends Device> D describe(D d, String str) throws DescriptorBindingException, ValidationException {
        if (str == null || str.length() == 0) {
            throw new DescriptorBindingException("Null or empty descriptor");
        }
        try {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Populating device from XML descriptor: ");
            stringBuilder.append(d);
            logger.fine(stringBuilder.toString());
            DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
            newInstance.setNamespaceAware(true);
            DocumentBuilder newDocumentBuilder = newInstance.newDocumentBuilder();
            newDocumentBuilder.setErrorHandler(this);
            return describe((Device) d, newDocumentBuilder.parse(new InputSource(new StringReader(str.trim()))));
        } catch (D d2) {
            throw d2;
        } catch (D d22) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Could not parse device descriptor: ");
            stringBuilder2.append(d22.toString());
            throw new DescriptorBindingException(stringBuilder2.toString(), d22);
        }
    }

    public <D extends Device> D describe(D d, Document document) throws DescriptorBindingException, ValidationException {
        try {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Populating device from DOM: ");
            stringBuilder.append(d);
            logger.fine(stringBuilder.toString());
            MutableDevice mutableDevice = new MutableDevice();
            hydrateRoot(mutableDevice, document.getDocumentElement());
            return buildInstance(d, mutableDevice);
        } catch (D d2) {
            throw d2;
        } catch (D d22) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Could not parse device DOM: ");
            stringBuilder2.append(d22.toString());
            throw new DescriptorBindingException(stringBuilder2.toString(), d22);
        }
    }

    public <D extends Device> D buildInstance(D d, MutableDevice mutableDevice) throws ValidationException {
        return mutableDevice.build(d);
    }

    protected void hydrateRoot(MutableDevice mutableDevice, Element element) throws DescriptorBindingException {
        if (element.getNamespaceURI() == null || !element.getNamespaceURI().equals(Descriptor.Device.NAMESPACE_URI)) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Wrong XML namespace declared on root element: ");
            stringBuilder.append(element.getNamespaceURI());
            logger.warning(stringBuilder.toString());
        }
        if (element.getNodeName().equals(ELEMENT.root.name())) {
            element = element.getChildNodes();
            Node node = null;
            for (int i = 0; i < element.getLength(); i++) {
                Node item = element.item(i);
                if (item.getNodeType() == (short) 1) {
                    if (ELEMENT.specVersion.equals(item)) {
                        hydrateSpecVersion(mutableDevice, item);
                    } else if (ELEMENT.URLBase.equals(item)) {
                        try {
                            String textContent = XMLUtil.getTextContent(item);
                            if (textContent != null && textContent.length() > 0) {
                                mutableDevice.baseURL = new URL(textContent);
                            }
                        } catch (MutableDevice mutableDevice2) {
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("Invalid URLBase: ");
                            stringBuilder2.append(mutableDevice2.getMessage());
                            throw new DescriptorBindingException(stringBuilder2.toString());
                        }
                    } else if (!ELEMENT.device.equals(item)) {
                        Logger logger2 = log;
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("Ignoring unknown element: ");
                        stringBuilder3.append(item.getNodeName());
                        logger2.finer(stringBuilder3.toString());
                    } else if (node == null) {
                        node = item;
                    } else {
                        throw new DescriptorBindingException("Found multiple <device> elements in <root>");
                    }
                }
            }
            if (node != null) {
                hydrateDevice(mutableDevice2, node);
                return;
            }
            throw new DescriptorBindingException("No <device> element in <root>");
        }
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Root element name is not <root>: ");
        stringBuilder2.append(element.getNodeName());
        throw new DescriptorBindingException(stringBuilder2.toString());
    }

    public void hydrateSpecVersion(MutableDevice mutableDevice, Node node) throws DescriptorBindingException {
        node = node.getChildNodes();
        for (int i = 0; i < node.getLength(); i++) {
            Node item = node.item(i);
            if (item.getNodeType() == (short) 1) {
                String trim;
                String str;
                Logger logger;
                StringBuilder stringBuilder;
                if (ELEMENT.major.equals(item)) {
                    trim = XMLUtil.getTextContent(item).trim();
                    str = "1";
                    if (!trim.equals(str)) {
                        logger = log;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Unsupported UDA major version, ignoring: ");
                        stringBuilder.append(trim);
                        logger.warning(stringBuilder.toString());
                        trim = str;
                    }
                    mutableDevice.udaVersion.major = Integer.valueOf(trim).intValue();
                } else if (ELEMENT.minor.equals(item)) {
                    trim = XMLUtil.getTextContent(item).trim();
                    str = "0";
                    if (!trim.equals(str)) {
                        logger = log;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Unsupported UDA minor version, ignoring: ");
                        stringBuilder.append(trim);
                        logger.warning(stringBuilder.toString());
                        trim = str;
                    }
                    mutableDevice.udaVersion.minor = Integer.valueOf(trim).intValue();
                }
            }
        }
    }

    public void hydrateDevice(org.fourthline.cling.binding.staging.MutableDevice r6, org.w3c.dom.Node r7) throws org.fourthline.cling.binding.xml.DescriptorBindingException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r7 = r7.getChildNodes();
        r0 = 0;
    L_0x0005:
        r1 = r7.getLength();
        if (r0 >= r1) goto L_0x0165;
    L_0x000b:
        r1 = r7.item(r0);
        r2 = r1.getNodeType();
        r3 = 1;
        if (r2 == r3) goto L_0x0018;
    L_0x0016:
        goto L_0x0161;
    L_0x0018:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.deviceType;
        r2 = r2.equals(r1);
        if (r2 == 0) goto L_0x0028;
    L_0x0020:
        r1 = org.fourthline.cling.model.XMLUtil.getTextContent(r1);
        r6.deviceType = r1;
        goto L_0x0161;
    L_0x0028:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.friendlyName;
        r2 = r2.equals(r1);
        if (r2 == 0) goto L_0x0038;
    L_0x0030:
        r1 = org.fourthline.cling.model.XMLUtil.getTextContent(r1);
        r6.friendlyName = r1;
        goto L_0x0161;
    L_0x0038:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.manufacturer;
        r2 = r2.equals(r1);
        if (r2 == 0) goto L_0x0048;
    L_0x0040:
        r1 = org.fourthline.cling.model.XMLUtil.getTextContent(r1);
        r6.manufacturer = r1;
        goto L_0x0161;
    L_0x0048:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.manufacturerURL;
        r2 = r2.equals(r1);
        if (r2 == 0) goto L_0x005c;
    L_0x0050:
        r1 = org.fourthline.cling.model.XMLUtil.getTextContent(r1);
        r1 = parseURI(r1);
        r6.manufacturerURI = r1;
        goto L_0x0161;
    L_0x005c:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.modelDescription;
        r2 = r2.equals(r1);
        if (r2 == 0) goto L_0x006c;
    L_0x0064:
        r1 = org.fourthline.cling.model.XMLUtil.getTextContent(r1);
        r6.modelDescription = r1;
        goto L_0x0161;
    L_0x006c:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.modelName;
        r2 = r2.equals(r1);
        if (r2 == 0) goto L_0x007c;
    L_0x0074:
        r1 = org.fourthline.cling.model.XMLUtil.getTextContent(r1);
        r6.modelName = r1;
        goto L_0x0161;
    L_0x007c:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.modelNumber;
        r2 = r2.equals(r1);
        if (r2 == 0) goto L_0x008c;
    L_0x0084:
        r1 = org.fourthline.cling.model.XMLUtil.getTextContent(r1);
        r6.modelNumber = r1;
        goto L_0x0161;
    L_0x008c:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.modelURL;
        r2 = r2.equals(r1);
        if (r2 == 0) goto L_0x00a0;
    L_0x0094:
        r1 = org.fourthline.cling.model.XMLUtil.getTextContent(r1);
        r1 = parseURI(r1);
        r6.modelURI = r1;
        goto L_0x0161;
    L_0x00a0:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.presentationURL;
        r2 = r2.equals(r1);
        if (r2 == 0) goto L_0x00b4;
    L_0x00a8:
        r1 = org.fourthline.cling.model.XMLUtil.getTextContent(r1);
        r1 = parseURI(r1);
        r6.presentationURI = r1;
        goto L_0x0161;
    L_0x00b4:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.UPC;
        r2 = r2.equals(r1);
        if (r2 == 0) goto L_0x00c4;
    L_0x00bc:
        r1 = org.fourthline.cling.model.XMLUtil.getTextContent(r1);
        r6.upc = r1;
        goto L_0x0161;
    L_0x00c4:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.serialNumber;
        r2 = r2.equals(r1);
        if (r2 == 0) goto L_0x00d4;
    L_0x00cc:
        r1 = org.fourthline.cling.model.XMLUtil.getTextContent(r1);
        r6.serialNumber = r1;
        goto L_0x0161;
    L_0x00d4:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.UDN;
        r2 = r2.equals(r1);
        if (r2 == 0) goto L_0x00e8;
    L_0x00dc:
        r1 = org.fourthline.cling.model.XMLUtil.getTextContent(r1);
        r1 = org.fourthline.cling.model.types.UDN.valueOf(r1);
        r6.udn = r1;
        goto L_0x0161;
    L_0x00e8:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.iconList;
        r2 = r2.equals(r1);
        if (r2 == 0) goto L_0x00f4;
    L_0x00f0:
        r5.hydrateIconList(r6, r1);
        goto L_0x0161;
    L_0x00f4:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.serviceList;
        r2 = r2.equals(r1);
        if (r2 == 0) goto L_0x0100;
    L_0x00fc:
        r5.hydrateServiceList(r6, r1);
        goto L_0x0161;
    L_0x0100:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.deviceList;
        r2 = r2.equals(r1);
        if (r2 == 0) goto L_0x010c;
    L_0x0108:
        r5.hydrateDeviceList(r6, r1);
        goto L_0x0161;
    L_0x010c:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.X_DLNADOC;
        r2 = r2.equals(r1);
        r3 = "dlna";
        if (r2 == 0) goto L_0x0145;
    L_0x0116:
        r2 = r1.getPrefix();
        r2 = r3.equals(r2);
        if (r2 == 0) goto L_0x0145;
    L_0x0120:
        r1 = org.fourthline.cling.model.XMLUtil.getTextContent(r1);
        r2 = r6.dlnaDocs;	 Catch:{ InvalidValueException -> 0x012e }
        r3 = org.fourthline.cling.model.types.DLNADoc.valueOf(r1);	 Catch:{ InvalidValueException -> 0x012e }
        r2.add(r3);	 Catch:{ InvalidValueException -> 0x012e }
        goto L_0x0161;
    L_0x012e:
        r2 = log;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "Invalid X_DLNADOC value, ignoring value: ";
        r3.append(r4);
        r3.append(r1);
        r1 = r3.toString();
        r2.info(r1);
        goto L_0x0161;
    L_0x0145:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.X_DLNACAP;
        r2 = r2.equals(r1);
        if (r2 == 0) goto L_0x0161;
    L_0x014d:
        r2 = r1.getPrefix();
        r2 = r3.equals(r2);
        if (r2 == 0) goto L_0x0161;
    L_0x0157:
        r1 = org.fourthline.cling.model.XMLUtil.getTextContent(r1);
        r1 = org.fourthline.cling.model.types.DLNACaps.valueOf(r1);
        r6.dlnaCaps = r1;
    L_0x0161:
        r0 = r0 + 1;
        goto L_0x0005;
    L_0x0165:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.binding.xml.UDA10DeviceDescriptorBinderImpl.hydrateDevice(org.fourthline.cling.binding.staging.MutableDevice, org.w3c.dom.Node):void");
    }

    public void hydrateIconList(org.fourthline.cling.binding.staging.MutableDevice r12, org.w3c.dom.Node r13) throws org.fourthline.cling.binding.xml.DescriptorBindingException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r11 = this;
        r13 = r13.getChildNodes();
        r0 = 0;
        r1 = 0;
    L_0x0006:
        r2 = r13.getLength();
        if (r1 >= r2) goto L_0x00f8;
    L_0x000c:
        r2 = r13.item(r1);
        r3 = r2.getNodeType();
        r4 = 1;
        if (r3 == r4) goto L_0x0019;
    L_0x0017:
        goto L_0x00f4;
    L_0x0019:
        r3 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.icon;
        r3 = r3.equals(r2);
        if (r3 == 0) goto L_0x00f4;
    L_0x0021:
        r3 = new org.fourthline.cling.binding.staging.MutableIcon;
        r3.<init>();
        r2 = r2.getChildNodes();
        r5 = 0;
    L_0x002b:
        r6 = r2.getLength();
        if (r5 >= r6) goto L_0x00ef;
    L_0x0031:
        r6 = r2.item(r5);
        r7 = r6.getNodeType();
        if (r7 == r4) goto L_0x003d;
    L_0x003b:
        goto L_0x00eb;
    L_0x003d:
        r7 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.width;
        r7 = r7.equals(r6);
        if (r7 == 0) goto L_0x0055;
    L_0x0045:
        r6 = org.fourthline.cling.model.XMLUtil.getTextContent(r6);
        r6 = java.lang.Integer.valueOf(r6);
        r6 = r6.intValue();
        r3.width = r6;
        goto L_0x00eb;
    L_0x0055:
        r7 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.height;
        r7 = r7.equals(r6);
        if (r7 == 0) goto L_0x006d;
    L_0x005d:
        r6 = org.fourthline.cling.model.XMLUtil.getTextContent(r6);
        r6 = java.lang.Integer.valueOf(r6);
        r6 = r6.intValue();
        r3.height = r6;
        goto L_0x00eb;
    L_0x006d:
        r7 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.depth;
        r7 = r7.equals(r6);
        if (r7 == 0) goto L_0x00a8;
    L_0x0075:
        r6 = org.fourthline.cling.model.XMLUtil.getTextContent(r6);
        r7 = java.lang.Integer.valueOf(r6);	 Catch:{ NumberFormatException -> 0x0084 }
        r7 = r7.intValue();	 Catch:{ NumberFormatException -> 0x0084 }
        r3.depth = r7;	 Catch:{ NumberFormatException -> 0x0084 }
        goto L_0x00eb;
    L_0x0084:
        r7 = move-exception;
        r8 = log;
        r9 = new java.lang.StringBuilder;
        r9.<init>();
        r10 = "Invalid icon depth '";
        r9.append(r10);
        r9.append(r6);
        r6 = "', using 16 as default: ";
        r9.append(r6);
        r9.append(r7);
        r6 = r9.toString();
        r8.warning(r6);
        r6 = 16;
        r3.depth = r6;
        goto L_0x00eb;
    L_0x00a8:
        r7 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.url;
        r7 = r7.equals(r6);
        if (r7 == 0) goto L_0x00bb;
    L_0x00b0:
        r6 = org.fourthline.cling.model.XMLUtil.getTextContent(r6);
        r6 = parseURI(r6);
        r3.uri = r6;
        goto L_0x00eb;
    L_0x00bb:
        r7 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.mimetype;
        r7 = r7.equals(r6);
        if (r7 == 0) goto L_0x00eb;
    L_0x00c3:
        r6 = org.fourthline.cling.model.XMLUtil.getTextContent(r6);	 Catch:{ IllegalArgumentException -> 0x00cf }
        r3.mimeType = r6;	 Catch:{ IllegalArgumentException -> 0x00cf }
        r6 = r3.mimeType;	 Catch:{ IllegalArgumentException -> 0x00cf }
        org.seamless.util.MimeType.valueOf(r6);	 Catch:{ IllegalArgumentException -> 0x00cf }
        goto L_0x00eb;
    L_0x00cf:
        r6 = log;
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r8 = "Ignoring invalid icon mime type: ";
        r7.append(r8);
        r8 = r3.mimeType;
        r7.append(r8);
        r7 = r7.toString();
        r6.warning(r7);
        r6 = "";
        r3.mimeType = r6;
    L_0x00eb:
        r5 = r5 + 1;
        goto L_0x002b;
    L_0x00ef:
        r2 = r12.icons;
        r2.add(r3);
    L_0x00f4:
        r1 = r1 + 1;
        goto L_0x0006;
    L_0x00f8:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.binding.xml.UDA10DeviceDescriptorBinderImpl.hydrateIconList(org.fourthline.cling.binding.staging.MutableDevice, org.w3c.dom.Node):void");
    }

    public void hydrateServiceList(MutableDevice mutableDevice, Node node) throws DescriptorBindingException {
        node = node.getChildNodes();
        for (int i = 0; i < node.getLength(); i++) {
            Node item = node.item(i);
            if (item.getNodeType() == (short) 1) {
                if (ELEMENT.service.equals(item)) {
                    NodeList childNodes = item.getChildNodes();
                    try {
                        MutableService mutableService = new MutableService();
                        for (int i2 = 0; i2 < childNodes.getLength(); i2++) {
                            Node item2 = childNodes.item(i2);
                            if (item2.getNodeType() == (short) 1) {
                                if (ELEMENT.serviceType.equals(item2)) {
                                    mutableService.serviceType = ServiceType.valueOf(XMLUtil.getTextContent(item2));
                                } else if (ELEMENT.serviceId.equals(item2)) {
                                    mutableService.serviceId = ServiceId.valueOf(XMLUtil.getTextContent(item2));
                                } else if (ELEMENT.SCPDURL.equals(item2)) {
                                    mutableService.descriptorURI = parseURI(XMLUtil.getTextContent(item2));
                                } else if (ELEMENT.controlURL.equals(item2)) {
                                    mutableService.controlURI = parseURI(XMLUtil.getTextContent(item2));
                                } else if (ELEMENT.eventSubURL.equals(item2)) {
                                    mutableService.eventSubscriptionURI = parseURI(XMLUtil.getTextContent(item2));
                                }
                            }
                        }
                        mutableDevice.services.add(mutableService);
                    } catch (RuntimeException e) {
                        Logger logger = log;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("UPnP specification violation, skipping invalid service declaration. ");
                        stringBuilder.append(e.getMessage());
                        logger.warning(stringBuilder.toString());
                    }
                }
            }
        }
    }

    public void hydrateDeviceList(MutableDevice mutableDevice, Node node) throws DescriptorBindingException {
        node = node.getChildNodes();
        for (int i = 0; i < node.getLength(); i++) {
            Node item = node.item(i);
            if (item.getNodeType() == (short) 1) {
                if (ELEMENT.device.equals(item)) {
                    MutableDevice mutableDevice2 = new MutableDevice();
                    mutableDevice2.parentDevice = mutableDevice;
                    mutableDevice.embeddedDevices.add(mutableDevice2);
                    hydrateDevice(mutableDevice2, item);
                }
            }
        }
    }

    public String generate(Device device, RemoteClientInfo remoteClientInfo, Namespace namespace) throws DescriptorBindingException {
        try {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Generating XML descriptor from device model: ");
            stringBuilder.append(device);
            logger.fine(stringBuilder.toString());
            return XMLUtil.documentToString(buildDOM(device, remoteClientInfo, namespace));
        } catch (Device device2) {
            namespace = new StringBuilder();
            namespace.append("Could not build DOM: ");
            namespace.append(device2.getMessage());
            throw new DescriptorBindingException(namespace.toString(), device2);
        }
    }

    public Document buildDOM(Device device, RemoteClientInfo remoteClientInfo, Namespace namespace) throws DescriptorBindingException {
        try {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Generating DOM from device model: ");
            stringBuilder.append(device);
            logger.fine(stringBuilder.toString());
            DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
            newInstance.setNamespaceAware(true);
            Document newDocument = newInstance.newDocumentBuilder().newDocument();
            generateRoot(namespace, device, newDocument, remoteClientInfo);
            return newDocument;
        } catch (Device device2) {
            namespace = new StringBuilder();
            namespace.append("Could not generate device descriptor: ");
            namespace.append(device2.getMessage());
            throw new DescriptorBindingException(namespace.toString(), device2);
        }
    }

    protected void generateRoot(Namespace namespace, Device device, Document document, RemoteClientInfo remoteClientInfo) {
        Element createElementNS = document.createElementNS(Descriptor.Device.NAMESPACE_URI, ELEMENT.root.toString());
        document.appendChild(createElementNS);
        generateSpecVersion(namespace, device, document, createElementNS);
        generateDevice(namespace, device, document, createElementNS, remoteClientInfo);
    }

    protected void generateSpecVersion(Namespace namespace, Device device, Document document, Element element) {
        Element appendNewElement = XMLUtil.appendNewElement(document, element, ELEMENT.specVersion);
        XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.major, Integer.valueOf(device.getVersion().getMajor()));
        XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.minor, Integer.valueOf(device.getVersion().getMinor()));
    }

    protected void generateDevice(Namespace namespace, Device device, Document document, Element element, RemoteClientInfo remoteClientInfo) {
        Element appendNewElement = XMLUtil.appendNewElement(document, element, ELEMENT.device);
        XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.deviceType, device.getType());
        element = device.getDetails(remoteClientInfo);
        XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.friendlyName, element.getFriendlyName());
        if (element.getManufacturerDetails() != null) {
            XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.manufacturer, element.getManufacturerDetails().getManufacturer());
            XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.manufacturerURL, element.getManufacturerDetails().getManufacturerURI());
        }
        if (element.getModelDetails() != null) {
            XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.modelDescription, element.getModelDetails().getModelDescription());
            XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.modelName, element.getModelDetails().getModelName());
            XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.modelNumber, element.getModelDetails().getModelNumber());
            XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.modelURL, element.getModelDetails().getModelURI());
        }
        XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.serialNumber, element.getSerialNumber());
        XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.UDN, device.getIdentity().getUdn());
        XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.presentationURL, element.getPresentationURI());
        XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.UPC, element.getUpc());
        DLNADoc[] dlnaDocs = element.getDlnaDocs();
        String str = Descriptor.Device.DLNA_NAMESPACE_URI;
        String str2 = "dlna:";
        if (dlnaDocs != null) {
            for (Object obj : element.getDlnaDocs()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(ELEMENT.X_DLNADOC);
                XMLUtil.appendNewElementIfNotNull(document, appendNewElement, stringBuilder.toString(), obj, str);
            }
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str2);
        stringBuilder2.append(ELEMENT.X_DLNACAP);
        XMLUtil.appendNewElementIfNotNull(document, appendNewElement, stringBuilder2.toString(), element.getDlnaCaps(), str);
        stringBuilder2 = new StringBuilder();
        str = "sec:";
        stringBuilder2.append(str);
        stringBuilder2.append(ELEMENT.ProductCap);
        String stringBuilder3 = stringBuilder2.toString();
        Object secProductCaps = element.getSecProductCaps();
        String str3 = Descriptor.Device.SEC_NAMESPACE_URI;
        XMLUtil.appendNewElementIfNotNull(document, appendNewElement, stringBuilder3, secProductCaps, str3);
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str);
        stringBuilder2.append(ELEMENT.X_ProductCap);
        XMLUtil.appendNewElementIfNotNull(document, appendNewElement, stringBuilder2.toString(), element.getSecProductCaps(), str3);
        generateIconList(namespace, device, document, appendNewElement);
        generateServiceList(namespace, device, document, appendNewElement);
        generateDeviceList(namespace, device, document, appendNewElement, remoteClientInfo);
    }

    protected void generateIconList(Namespace namespace, Device device, Document document, Element element) {
        if (device.hasIcons()) {
            element = XMLUtil.appendNewElement(document, element, ELEMENT.iconList);
            for (Icon icon : device.getIcons()) {
                Element appendNewElement = XMLUtil.appendNewElement(document, element, ELEMENT.icon);
                XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.mimetype, icon.getMimeType());
                XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.width, Integer.valueOf(icon.getWidth()));
                XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.height, Integer.valueOf(icon.getHeight()));
                XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.depth, Integer.valueOf(icon.getDepth()));
                if (device instanceof RemoteDevice) {
                    XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.url, icon.getUri());
                } else if (device instanceof LocalDevice) {
                    XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.url, namespace.getIconPath(icon));
                }
            }
        }
    }

    protected void generateServiceList(Namespace namespace, Device device, Document document, Element element) {
        if (device.hasServices()) {
            element = XMLUtil.appendNewElement(document, element, ELEMENT.serviceList);
            for (Service service : device.getServices()) {
                Service service2;
                Element appendNewElement = XMLUtil.appendNewElement(document, element, ELEMENT.service);
                XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.serviceType, service2.getServiceType());
                XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.serviceId, service2.getServiceId());
                if (service2 instanceof RemoteService) {
                    RemoteService remoteService = (RemoteService) service2;
                    XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.SCPDURL, remoteService.getDescriptorURI());
                    XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.controlURL, remoteService.getControlURI());
                    XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.eventSubURL, remoteService.getEventSubscriptionURI());
                } else if (service2 instanceof LocalService) {
                    service2 = (LocalService) service2;
                    XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.SCPDURL, namespace.getDescriptorPath(service2));
                    XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.controlURL, namespace.getControlPath(service2));
                    XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.eventSubURL, namespace.getEventSubscriptionPath(service2));
                }
            }
        }
    }

    protected void generateDeviceList(Namespace namespace, Device device, Document document, Element element, RemoteClientInfo remoteClientInfo) {
        if (device.hasEmbeddedDevices()) {
            element = XMLUtil.appendNewElement(document, element, ELEMENT.deviceList);
            for (Device generateDevice : device.getEmbeddedDevices()) {
                generateDevice(namespace, generateDevice, document, element, remoteClientInfo);
            }
        }
    }

    public void warning(SAXParseException sAXParseException) throws SAXException {
        log.warning(sAXParseException.toString());
    }

    public void error(SAXParseException sAXParseException) throws SAXException {
        throw sAXParseException;
    }

    public void fatalError(SAXParseException sAXParseException) throws SAXException {
        throw sAXParseException;
    }

    protected static URI parseURI(String str) {
        if (str.startsWith("www.")) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("http://");
            stringBuilder.append(str);
            str = stringBuilder.toString();
        }
        Object obj = ConstantUtils.PLACEHOLDER_STR_ONE;
        if (str.contains(obj)) {
            str = str.replaceAll(obj, "%20");
        }
        try {
            str = URI.create(str);
            return str;
        } catch (Throwable th) {
            Logger logger = log;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Illegal URI, trying with ./ prefix: ");
            stringBuilder2.append(Exceptions.unwrap(th));
            logger.fine(stringBuilder2.toString());
            try {
                stringBuilder = new StringBuilder();
                stringBuilder.append("./");
                stringBuilder.append(str);
                str = URI.create(stringBuilder.toString());
                return str;
            } catch (Throwable th2) {
                logger = log;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Illegal URI '");
                stringBuilder2.append(str);
                stringBuilder2.append("', ignoring value: ");
                stringBuilder2.append(Exceptions.unwrap(th2));
                logger.warning(stringBuilder2.toString());
                return null;
            }
        }
    }
}
