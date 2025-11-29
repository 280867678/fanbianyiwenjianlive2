package org.fourthline.cling.binding.xml;

import java.io.StringReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import org.fourthline.cling.binding.staging.MutableDevice;
import org.fourthline.cling.binding.staging.MutableIcon;
import org.fourthline.cling.binding.staging.MutableService;
import org.fourthline.cling.binding.staging.MutableUDAVersion;
import org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT;
import org.fourthline.cling.model.ValidationException;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.model.types.ServiceId;
import org.fourthline.cling.model.types.ServiceType;
import org.seamless.xml.SAXParser;
import org.seamless.xml.SAXParser.Handler;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

public class UDA10DeviceDescriptorBinderSAXImpl extends UDA10DeviceDescriptorBinderImpl {
    private static Logger log = Logger.getLogger(DeviceDescriptorBinder.class.getName());

    /* renamed from: org.fourthline.cling.binding.xml.UDA10DeviceDescriptorBinderSAXImpl$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT = new int[ELEMENT.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT = r0;
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.URLBase;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.major;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.minor;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.deviceType;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.friendlyName;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.manufacturer;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x004b }
            r2 = 6;	 Catch:{ NoSuchFieldError -> 0x004b }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x004b }
        L_0x004b:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.manufacturerURL;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0056 }
            r2 = 7;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0056 }
        L_0x0056:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.modelDescription;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0062 }
            r2 = 8;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0062 }
        L_0x0062:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x006e }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.modelName;	 Catch:{ NoSuchFieldError -> 0x006e }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x006e }
            r2 = 9;	 Catch:{ NoSuchFieldError -> 0x006e }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x006e }
        L_0x006e:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x007a }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.modelNumber;	 Catch:{ NoSuchFieldError -> 0x007a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x007a }
            r2 = 10;	 Catch:{ NoSuchFieldError -> 0x007a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x007a }
        L_0x007a:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x0086 }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.modelURL;	 Catch:{ NoSuchFieldError -> 0x0086 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0086 }
            r2 = 11;	 Catch:{ NoSuchFieldError -> 0x0086 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0086 }
        L_0x0086:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x0092 }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.presentationURL;	 Catch:{ NoSuchFieldError -> 0x0092 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0092 }
            r2 = 12;	 Catch:{ NoSuchFieldError -> 0x0092 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0092 }
        L_0x0092:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x009e }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.UPC;	 Catch:{ NoSuchFieldError -> 0x009e }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x009e }
            r2 = 13;	 Catch:{ NoSuchFieldError -> 0x009e }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x009e }
        L_0x009e:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x00aa }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.serialNumber;	 Catch:{ NoSuchFieldError -> 0x00aa }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00aa }
            r2 = 14;	 Catch:{ NoSuchFieldError -> 0x00aa }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x00aa }
        L_0x00aa:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x00b6 }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.UDN;	 Catch:{ NoSuchFieldError -> 0x00b6 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00b6 }
            r2 = 15;	 Catch:{ NoSuchFieldError -> 0x00b6 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x00b6 }
        L_0x00b6:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x00c2 }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.X_DLNADOC;	 Catch:{ NoSuchFieldError -> 0x00c2 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00c2 }
            r2 = 16;	 Catch:{ NoSuchFieldError -> 0x00c2 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x00c2 }
        L_0x00c2:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x00ce }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.X_DLNACAP;	 Catch:{ NoSuchFieldError -> 0x00ce }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00ce }
            r2 = 17;	 Catch:{ NoSuchFieldError -> 0x00ce }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x00ce }
        L_0x00ce:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x00da }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.width;	 Catch:{ NoSuchFieldError -> 0x00da }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00da }
            r2 = 18;	 Catch:{ NoSuchFieldError -> 0x00da }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x00da }
        L_0x00da:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x00e6 }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.height;	 Catch:{ NoSuchFieldError -> 0x00e6 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00e6 }
            r2 = 19;	 Catch:{ NoSuchFieldError -> 0x00e6 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x00e6 }
        L_0x00e6:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x00f2 }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.depth;	 Catch:{ NoSuchFieldError -> 0x00f2 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00f2 }
            r2 = 20;	 Catch:{ NoSuchFieldError -> 0x00f2 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x00f2 }
        L_0x00f2:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x00fe }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.url;	 Catch:{ NoSuchFieldError -> 0x00fe }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00fe }
            r2 = 21;	 Catch:{ NoSuchFieldError -> 0x00fe }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x00fe }
        L_0x00fe:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x010a }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.mimetype;	 Catch:{ NoSuchFieldError -> 0x010a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x010a }
            r2 = 22;	 Catch:{ NoSuchFieldError -> 0x010a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x010a }
        L_0x010a:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x0116 }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.serviceType;	 Catch:{ NoSuchFieldError -> 0x0116 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0116 }
            r2 = 23;	 Catch:{ NoSuchFieldError -> 0x0116 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0116 }
        L_0x0116:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x0122 }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.serviceId;	 Catch:{ NoSuchFieldError -> 0x0122 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0122 }
            r2 = 24;	 Catch:{ NoSuchFieldError -> 0x0122 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0122 }
        L_0x0122:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x012e }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.SCPDURL;	 Catch:{ NoSuchFieldError -> 0x012e }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x012e }
            r2 = 25;	 Catch:{ NoSuchFieldError -> 0x012e }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x012e }
        L_0x012e:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x013a }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.controlURL;	 Catch:{ NoSuchFieldError -> 0x013a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x013a }
            r2 = 26;	 Catch:{ NoSuchFieldError -> 0x013a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x013a }
        L_0x013a:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x0146 }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.eventSubURL;	 Catch:{ NoSuchFieldError -> 0x0146 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0146 }
            r2 = 27;	 Catch:{ NoSuchFieldError -> 0x0146 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0146 }
        L_0x0146:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.binding.xml.UDA10DeviceDescriptorBinderSAXImpl.1.<clinit>():void");
        }
    }

    protected static class DeviceDescriptorHandler<I> extends Handler<I> {
        public void endElement(ELEMENT element) throws SAXException {
        }

        public boolean isLastElement(ELEMENT element) {
            return false;
        }

        public void startElement(ELEMENT element, Attributes attributes) throws SAXException {
        }

        public DeviceDescriptorHandler(I i) {
            super(i);
        }

        public DeviceDescriptorHandler(I i, SAXParser sAXParser) {
            super(i, sAXParser);
        }

        public DeviceDescriptorHandler(I i, DeviceDescriptorHandler deviceDescriptorHandler) {
            super(i, deviceDescriptorHandler);
        }

        public DeviceDescriptorHandler(I i, SAXParser sAXParser, DeviceDescriptorHandler deviceDescriptorHandler) {
            super(i, sAXParser, deviceDescriptorHandler);
        }

        public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            super.startElement(str, str2, str3, attributes);
            str = ELEMENT.valueOrNullOf(str2);
            if (str != null) {
                startElement(str, attributes);
            }
        }

        public void endElement(String str, String str2, String str3) throws SAXException {
            super.endElement(str, str2, str3);
            str = ELEMENT.valueOrNullOf(str2);
            if (str != null) {
                endElement(str);
            }
        }

        protected boolean isLastElement(String str, String str2, String str3) {
            str = ELEMENT.valueOrNullOf(str2);
            return (str == null || isLastElement(str) == null) ? null : true;
        }
    }

    protected static class DeviceHandler extends DeviceDescriptorHandler<MutableDevice> {
        public static final ELEMENT EL = ELEMENT.device;

        public DeviceHandler(MutableDevice mutableDevice, DeviceDescriptorHandler deviceDescriptorHandler) {
            super((Object) mutableDevice, deviceDescriptorHandler);
        }

        public void startElement(ELEMENT element, Attributes attributes) throws SAXException {
            if (element.equals(IconListHandler.EL) != null) {
                attributes = new ArrayList();
                ((MutableDevice) getInstance()).icons = attributes;
                IconListHandler iconListHandler = new IconListHandler(attributes, this);
            }
            if (element.equals(ServiceListHandler.EL) != null) {
                attributes = new ArrayList();
                ((MutableDevice) getInstance()).services = attributes;
                ServiceListHandler serviceListHandler = new ServiceListHandler(attributes, this);
            }
            if (element.equals(DeviceListHandler.EL) != null) {
                element = new ArrayList();
                ((MutableDevice) getInstance()).embeddedDevices = element;
                attributes = new DeviceListHandler(element, this);
            }
        }

        public void endElement(org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT r4) throws org.xml.sax.SAXException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r3 = this;
            r0 = org.fourthline.cling.binding.xml.UDA10DeviceDescriptorBinderSAXImpl.AnonymousClass1.$SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;
            r4 = r4.ordinal();
            r4 = r0[r4];
            switch(r4) {
                case 4: goto L_0x00f1;
                case 5: goto L_0x00e4;
                case 6: goto L_0x00d7;
                case 7: goto L_0x00c6;
                case 8: goto L_0x00b9;
                case 9: goto L_0x00ac;
                case 10: goto L_0x009f;
                case 11: goto L_0x008e;
                case 12: goto L_0x007c;
                case 13: goto L_0x006e;
                case 14: goto L_0x0060;
                case 15: goto L_0x004e;
                case 16: goto L_0x001f;
                case 17: goto L_0x000d;
                default: goto L_0x000b;
            };
        L_0x000b:
            goto L_0x00fd;
        L_0x000d:
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableDevice) r4;
            r0 = r3.getCharacters();
            r0 = org.fourthline.cling.model.types.DLNACaps.valueOf(r0);
            r4.dlnaCaps = r0;
            goto L_0x00fd;
        L_0x001f:
            r4 = r3.getCharacters();
            r0 = r3.getInstance();	 Catch:{ InvalidValueException -> 0x0034 }
            r0 = (org.fourthline.cling.binding.staging.MutableDevice) r0;	 Catch:{ InvalidValueException -> 0x0034 }
            r0 = r0.dlnaDocs;	 Catch:{ InvalidValueException -> 0x0034 }
            r1 = org.fourthline.cling.model.types.DLNADoc.valueOf(r4);	 Catch:{ InvalidValueException -> 0x0034 }
            r0.add(r1);	 Catch:{ InvalidValueException -> 0x0034 }
            goto L_0x00fd;
        L_0x0034:
            r0 = org.fourthline.cling.binding.xml.UDA10DeviceDescriptorBinderSAXImpl.log;
            r1 = new java.lang.StringBuilder;
            r1.<init>();
            r2 = "Invalid X_DLNADOC value, ignoring value: ";
            r1.append(r2);
            r1.append(r4);
            r4 = r1.toString();
            r0.info(r4);
            goto L_0x00fd;
        L_0x004e:
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableDevice) r4;
            r0 = r3.getCharacters();
            r0 = org.fourthline.cling.model.types.UDN.valueOf(r0);
            r4.udn = r0;
            goto L_0x00fd;
        L_0x0060:
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableDevice) r4;
            r0 = r3.getCharacters();
            r4.serialNumber = r0;
            goto L_0x00fd;
        L_0x006e:
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableDevice) r4;
            r0 = r3.getCharacters();
            r4.upc = r0;
            goto L_0x00fd;
        L_0x007c:
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableDevice) r4;
            r0 = r3.getCharacters();
            r0 = org.fourthline.cling.binding.xml.UDA10DeviceDescriptorBinderImpl.parseURI(r0);
            r4.presentationURI = r0;
            goto L_0x00fd;
        L_0x008e:
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableDevice) r4;
            r0 = r3.getCharacters();
            r0 = org.fourthline.cling.binding.xml.UDA10DeviceDescriptorBinderImpl.parseURI(r0);
            r4.modelURI = r0;
            goto L_0x00fd;
        L_0x009f:
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableDevice) r4;
            r0 = r3.getCharacters();
            r4.modelNumber = r0;
            goto L_0x00fd;
        L_0x00ac:
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableDevice) r4;
            r0 = r3.getCharacters();
            r4.modelName = r0;
            goto L_0x00fd;
        L_0x00b9:
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableDevice) r4;
            r0 = r3.getCharacters();
            r4.modelDescription = r0;
            goto L_0x00fd;
        L_0x00c6:
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableDevice) r4;
            r0 = r3.getCharacters();
            r0 = org.fourthline.cling.binding.xml.UDA10DeviceDescriptorBinderImpl.parseURI(r0);
            r4.manufacturerURI = r0;
            goto L_0x00fd;
        L_0x00d7:
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableDevice) r4;
            r0 = r3.getCharacters();
            r4.manufacturer = r0;
            goto L_0x00fd;
        L_0x00e4:
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableDevice) r4;
            r0 = r3.getCharacters();
            r4.friendlyName = r0;
            goto L_0x00fd;
        L_0x00f1:
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableDevice) r4;
            r0 = r3.getCharacters();
            r4.deviceType = r0;
        L_0x00fd:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.binding.xml.UDA10DeviceDescriptorBinderSAXImpl.DeviceHandler.endElement(org.fourthline.cling.binding.xml.Descriptor$Device$ELEMENT):void");
        }

        public boolean isLastElement(ELEMENT element) {
            return element.equals(EL);
        }
    }

    protected static class DeviceListHandler extends DeviceDescriptorHandler<List<MutableDevice>> {
        public static final ELEMENT EL = ELEMENT.deviceList;

        public DeviceListHandler(List<MutableDevice> list, DeviceDescriptorHandler deviceDescriptorHandler) {
            super((Object) list, deviceDescriptorHandler);
        }

        public void startElement(ELEMENT element, Attributes attributes) throws SAXException {
            if (element.equals(DeviceHandler.EL) != null) {
                element = new MutableDevice();
                ((List) getInstance()).add(element);
                attributes = new DeviceHandler(element, this);
            }
        }

        public boolean isLastElement(ELEMENT element) {
            return element.equals(EL);
        }
    }

    protected static class IconHandler extends DeviceDescriptorHandler<MutableIcon> {
        public static final ELEMENT EL = ELEMENT.icon;

        public IconHandler(MutableIcon mutableIcon, DeviceDescriptorHandler deviceDescriptorHandler) {
            super((Object) mutableIcon, deviceDescriptorHandler);
        }

        public void endElement(org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT r4) throws org.xml.sax.SAXException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r3 = this;
            r0 = org.fourthline.cling.binding.xml.UDA10DeviceDescriptorBinderSAXImpl.AnonymousClass1.$SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT;
            r4 = r4.ordinal();
            r4 = r0[r4];
            switch(r4) {
                case 18: goto L_0x00bd;
                case 19: goto L_0x00a8;
                case 20: goto L_0x0063;
                case 21: goto L_0x0052;
                case 22: goto L_0x000d;
                default: goto L_0x000b;
            };
        L_0x000b:
            goto L_0x00d1;
        L_0x000d:
            r4 = r3.getInstance();	 Catch:{ IllegalArgumentException -> 0x0026 }
            r4 = (org.fourthline.cling.binding.staging.MutableIcon) r4;	 Catch:{ IllegalArgumentException -> 0x0026 }
            r0 = r3.getCharacters();	 Catch:{ IllegalArgumentException -> 0x0026 }
            r4.mimeType = r0;	 Catch:{ IllegalArgumentException -> 0x0026 }
            r4 = r3.getInstance();	 Catch:{ IllegalArgumentException -> 0x0026 }
            r4 = (org.fourthline.cling.binding.staging.MutableIcon) r4;	 Catch:{ IllegalArgumentException -> 0x0026 }
            r4 = r4.mimeType;	 Catch:{ IllegalArgumentException -> 0x0026 }
            org.seamless.util.MimeType.valueOf(r4);	 Catch:{ IllegalArgumentException -> 0x0026 }
            goto L_0x00d1;
        L_0x0026:
            r4 = org.fourthline.cling.binding.xml.UDA10DeviceDescriptorBinderSAXImpl.log;
            r0 = new java.lang.StringBuilder;
            r0.<init>();
            r1 = "Ignoring invalid icon mime type: ";
            r0.append(r1);
            r1 = r3.getInstance();
            r1 = (org.fourthline.cling.binding.staging.MutableIcon) r1;
            r1 = r1.mimeType;
            r0.append(r1);
            r0 = r0.toString();
            r4.warning(r0);
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableIcon) r4;
            r0 = "";
            r4.mimeType = r0;
            goto L_0x00d1;
        L_0x0052:
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableIcon) r4;
            r0 = r3.getCharacters();
            r0 = org.fourthline.cling.binding.xml.UDA10DeviceDescriptorBinderImpl.parseURI(r0);
            r4.uri = r0;
            goto L_0x00d1;
        L_0x0063:
            r4 = r3.getInstance();	 Catch:{ NumberFormatException -> 0x0078 }
            r4 = (org.fourthline.cling.binding.staging.MutableIcon) r4;	 Catch:{ NumberFormatException -> 0x0078 }
            r0 = r3.getCharacters();	 Catch:{ NumberFormatException -> 0x0078 }
            r0 = java.lang.Integer.valueOf(r0);	 Catch:{ NumberFormatException -> 0x0078 }
            r0 = r0.intValue();	 Catch:{ NumberFormatException -> 0x0078 }
            r4.depth = r0;	 Catch:{ NumberFormatException -> 0x0078 }
            goto L_0x00d1;
        L_0x0078:
            r4 = move-exception;
            r0 = org.fourthline.cling.binding.xml.UDA10DeviceDescriptorBinderSAXImpl.log;
            r1 = new java.lang.StringBuilder;
            r1.<init>();
            r2 = "Invalid icon depth '";
            r1.append(r2);
            r2 = r3.getCharacters();
            r1.append(r2);
            r2 = "', using 16 as default: ";
            r1.append(r2);
            r1.append(r4);
            r4 = r1.toString();
            r0.warning(r4);
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableIcon) r4;
            r0 = 16;
            r4.depth = r0;
            goto L_0x00d1;
        L_0x00a8:
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableIcon) r4;
            r0 = r3.getCharacters();
            r0 = java.lang.Integer.valueOf(r0);
            r0 = r0.intValue();
            r4.height = r0;
            goto L_0x00d1;
        L_0x00bd:
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableIcon) r4;
            r0 = r3.getCharacters();
            r0 = java.lang.Integer.valueOf(r0);
            r0 = r0.intValue();
            r4.width = r0;
        L_0x00d1:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.binding.xml.UDA10DeviceDescriptorBinderSAXImpl.IconHandler.endElement(org.fourthline.cling.binding.xml.Descriptor$Device$ELEMENT):void");
        }

        public boolean isLastElement(ELEMENT element) {
            return element.equals(EL);
        }
    }

    protected static class IconListHandler extends DeviceDescriptorHandler<List<MutableIcon>> {
        public static final ELEMENT EL = ELEMENT.iconList;

        public IconListHandler(List<MutableIcon> list, DeviceDescriptorHandler deviceDescriptorHandler) {
            super((Object) list, deviceDescriptorHandler);
        }

        public void startElement(ELEMENT element, Attributes attributes) throws SAXException {
            if (element.equals(IconHandler.EL) != null) {
                element = new MutableIcon();
                ((List) getInstance()).add(element);
                attributes = new IconHandler(element, this);
            }
        }

        public boolean isLastElement(ELEMENT element) {
            return element.equals(EL);
        }
    }

    protected static class RootHandler extends DeviceDescriptorHandler<MutableDevice> {
        public RootHandler(MutableDevice mutableDevice, SAXParser sAXParser) {
            super((Object) mutableDevice, sAXParser);
        }

        public void startElement(ELEMENT element, Attributes attributes) throws SAXException {
            if (element.equals(SpecVersionHandler.EL) != null) {
                attributes = new MutableUDAVersion();
                ((MutableDevice) getInstance()).udaVersion = attributes;
                SpecVersionHandler specVersionHandler = new SpecVersionHandler(attributes, this);
            }
            if (element.equals(DeviceHandler.EL) != null) {
                element = new DeviceHandler((MutableDevice) getInstance(), this);
            }
        }

        public void endElement(ELEMENT element) throws SAXException {
            if (AnonymousClass1.$SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT[element.ordinal()] == 1) {
                try {
                    element = getCharacters();
                    if (element != null && element.length() > 0) {
                        ((MutableDevice) getInstance()).baseURL = new URL(element);
                    }
                } catch (ELEMENT element2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Invalid URLBase: ");
                    stringBuilder.append(element2.toString());
                    throw new SAXException(stringBuilder.toString());
                }
            }
        }
    }

    protected static class ServiceHandler extends DeviceDescriptorHandler<MutableService> {
        public static final ELEMENT EL = ELEMENT.service;

        public ServiceHandler(MutableService mutableService, DeviceDescriptorHandler deviceDescriptorHandler) {
            super((Object) mutableService, deviceDescriptorHandler);
        }

        public void endElement(ELEMENT element) throws SAXException {
            try {
                switch (AnonymousClass1.$SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT[element.ordinal()]) {
                    case 23:
                        ((MutableService) getInstance()).serviceType = ServiceType.valueOf(getCharacters());
                        return;
                    case 24:
                        ((MutableService) getInstance()).serviceId = ServiceId.valueOf(getCharacters());
                        return;
                    case 25:
                        ((MutableService) getInstance()).descriptorURI = UDA10DeviceDescriptorBinderImpl.parseURI(getCharacters());
                        return;
                    case 26:
                        ((MutableService) getInstance()).controlURI = UDA10DeviceDescriptorBinderImpl.parseURI(getCharacters());
                        return;
                    case 27:
                        ((MutableService) getInstance()).eventSubscriptionURI = UDA10DeviceDescriptorBinderImpl.parseURI(getCharacters());
                        return;
                    default:
                        return;
                }
            } catch (ELEMENT element2) {
                Logger access$000 = UDA10DeviceDescriptorBinderSAXImpl.log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("UPnP specification violation, skipping invalid service declaration. ");
                stringBuilder.append(element2.getMessage());
                access$000.warning(stringBuilder.toString());
            }
        }

        public boolean isLastElement(ELEMENT element) {
            return element.equals(EL);
        }
    }

    protected static class ServiceListHandler extends DeviceDescriptorHandler<List<MutableService>> {
        public static final ELEMENT EL = ELEMENT.serviceList;

        public ServiceListHandler(List<MutableService> list, DeviceDescriptorHandler deviceDescriptorHandler) {
            super((Object) list, deviceDescriptorHandler);
        }

        public void startElement(ELEMENT element, Attributes attributes) throws SAXException {
            if (element.equals(ServiceHandler.EL) != null) {
                element = new MutableService();
                ((List) getInstance()).add(element);
                attributes = new ServiceHandler(element, this);
            }
        }

        public boolean isLastElement(ELEMENT element) {
            element = element.equals(EL);
            if (element != null) {
                Iterator it = ((List) getInstance()).iterator();
                while (it.hasNext()) {
                    MutableService mutableService = (MutableService) it.next();
                    if (mutableService.serviceType == null || mutableService.serviceId == null) {
                        it.remove();
                    }
                }
            }
            return element;
        }
    }

    protected static class SpecVersionHandler extends DeviceDescriptorHandler<MutableUDAVersion> {
        public static final ELEMENT EL = ELEMENT.specVersion;

        public SpecVersionHandler(MutableUDAVersion mutableUDAVersion, DeviceDescriptorHandler deviceDescriptorHandler) {
            super((Object) mutableUDAVersion, deviceDescriptorHandler);
        }

        public void endElement(ELEMENT element) throws SAXException {
            element = AnonymousClass1.$SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Device$ELEMENT[element.ordinal()];
            String str;
            Logger access$000;
            StringBuilder stringBuilder;
            if (element == 2) {
                element = getCharacters().trim();
                str = "1";
                if (!element.equals(str)) {
                    access$000 = UDA10DeviceDescriptorBinderSAXImpl.log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Unsupported UDA major version, ignoring: ");
                    stringBuilder.append(element);
                    access$000.warning(stringBuilder.toString());
                    element = str;
                }
                ((MutableUDAVersion) getInstance()).major = Integer.valueOf(element).intValue();
            } else if (element == 3) {
                element = getCharacters().trim();
                str = "0";
                if (!element.equals(str)) {
                    access$000 = UDA10DeviceDescriptorBinderSAXImpl.log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Unsupported UDA minor version, ignoring: ");
                    stringBuilder.append(element);
                    access$000.warning(stringBuilder.toString());
                    element = str;
                }
                ((MutableUDAVersion) getInstance()).minor = Integer.valueOf(element).intValue();
            }
        }

        public boolean isLastElement(ELEMENT element) {
            return element.equals(EL);
        }
    }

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
            SAXParser sAXParser = new SAXParser();
            MutableDevice mutableDevice = new MutableDevice();
            RootHandler rootHandler = new RootHandler(mutableDevice, sAXParser);
            sAXParser.parse(new InputSource(new StringReader(str.trim())));
            return mutableDevice.build(d);
        } catch (D d2) {
            throw d2;
        } catch (D d22) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Could not parse device descriptor: ");
            stringBuilder2.append(d22.toString());
            throw new DescriptorBindingException(stringBuilder2.toString(), d22);
        }
    }
}
