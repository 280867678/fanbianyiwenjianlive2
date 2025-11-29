package org.fourthline.cling.binding.xml;

import org.w3c.dom.Node;

public abstract class Descriptor {

    public interface Device {
        public static final String DLNA_NAMESPACE_URI = "urn:schemas-dlna-org:device-1-0";
        public static final String DLNA_PREFIX = "dlna";
        public static final String NAMESPACE_URI = "urn:schemas-upnp-org:device-1-0";
        public static final String SEC_NAMESPACE_URI = "http://www.sec.co.kr/dlna";
        public static final String SEC_PREFIX = "sec";

        public enum ELEMENT {
            root,
            specVersion,
            major,
            minor,
            URLBase,
            device,
            UDN,
            X_DLNADOC,
            X_DLNACAP,
            ProductCap,
            X_ProductCap,
            deviceType,
            friendlyName,
            manufacturer,
            manufacturerURL,
            modelDescription,
            modelName,
            modelNumber,
            modelURL,
            presentationURL,
            UPC,
            serialNumber,
            iconList,
            icon,
            width,
            height,
            depth,
            url,
            mimetype,
            serviceList,
            service,
            serviceType,
            serviceId,
            SCPDURL,
            controlURL,
            eventSubURL,
            deviceList;

            public static org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT valueOrNullOf(java.lang.String r0) {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                /*
                r0 = valueOf(r0);	 Catch:{ IllegalArgumentException -> 0x0005 }
                return r0;
            L_0x0005:
                r0 = 0;
                return r0;
                */
                throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.binding.xml.Descriptor.Device.ELEMENT.valueOrNullOf(java.lang.String):org.fourthline.cling.binding.xml.Descriptor$Device$ELEMENT");
            }

            public boolean equals(Node node) {
                return toString().equals(node.getLocalName());
            }
        }
    }

    public interface Service {
        public static final String NAMESPACE_URI = "urn:schemas-upnp-org:service-1-0";

        public enum ATTRIBUTE {
            sendEvents
        }

        public enum ELEMENT {
            scpd,
            specVersion,
            major,
            minor,
            actionList,
            action,
            name,
            argumentList,
            argument,
            direction,
            relatedStateVariable,
            retval,
            serviceStateTable,
            stateVariable,
            dataType,
            defaultValue,
            allowedValueList,
            allowedValue,
            allowedValueRange,
            minimum,
            maximum,
            step;

            public static org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT valueOrNullOf(java.lang.String r0) {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                /*
                r0 = valueOf(r0);	 Catch:{ IllegalArgumentException -> 0x0005 }
                return r0;
            L_0x0005:
                r0 = 0;
                return r0;
                */
                throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.valueOrNullOf(java.lang.String):org.fourthline.cling.binding.xml.Descriptor$Service$ELEMENT");
            }

            public boolean equals(Node node) {
                return toString().equals(node.getLocalName());
            }
        }
    }
}
