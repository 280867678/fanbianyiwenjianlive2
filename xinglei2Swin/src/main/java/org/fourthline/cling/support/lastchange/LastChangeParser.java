package org.fourthline.cling.support.lastchange;

import java.io.InputStream;
import java.io.StringReader;
import java.util.Collections;
import java.util.Map.Entry;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.parsers.DocumentBuilderFactory;
import org.fourthline.cling.model.XMLUtil;
import org.fourthline.cling.model.types.UnsignedIntegerFourBytes;
import org.fourthline.cling.support.shared.AbstractMap.SimpleEntry;
import org.seamless.util.Exceptions;
import org.seamless.util.io.IO;
import org.seamless.xml.DOMParser;
import org.seamless.xml.SAXParser;
import org.seamless.xml.SAXParser.Handler;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

public abstract class LastChangeParser extends SAXParser {
    private static final Logger log = Logger.getLogger(LastChangeParser.class.getName());

    public enum CONSTANTS {
        Event,
        InstanceID,
        val;

        public boolean equals(String str) {
            return name().equals(str);
        }
    }

    class InstanceIDHandler extends Handler<InstanceID> {
        InstanceIDHandler(InstanceID instanceID, Handler handler) {
            super(instanceID, handler);
        }

        public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            super.startElement(str, str2, str3, attributes);
            str = new Entry[attributes.getLength()];
            for (str3 = null; str3 < str.length; str3++) {
                str[str3] = new SimpleEntry(attributes.getLocalName(str3), attributes.getValue(str3));
            }
            try {
                str = LastChangeParser.this.createValue(str2, str);
                if (str != null) {
                    ((InstanceID) getInstance()).getValues().add(str);
                }
            } catch (String str4) {
                str2 = LastChangeParser.log;
                str3 = new StringBuilder();
                str3.append("Error reading event XML, ignoring value: ");
                str3.append(Exceptions.unwrap(str4));
                str2.warning(str3.toString());
            }
        }

        protected boolean isLastElement(String str, String str2, String str3) {
            return CONSTANTS.InstanceID.equals(str2);
        }
    }

    class RootHandler extends Handler<Event> {
        RootHandler(Event event, SAXParser sAXParser) {
            super(event, sAXParser);
        }

        RootHandler(Event event) {
            super(event);
        }

        public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            super.startElement(str, str2, str3, attributes);
            if (CONSTANTS.InstanceID.equals(str2) != null) {
                str = attributes.getValue(CONSTANTS.val.name());
                if (str != null) {
                    str2 = new InstanceID(new UnsignedIntegerFourBytes(str));
                    ((Event) getInstance()).getInstanceIDs().add(str2);
                    str = new InstanceIDHandler(str2, this);
                }
            }
        }
    }

    protected abstract String getNamespace();

    protected Set<Class<? extends EventedValue>> getEventedVariables() {
        return Collections.EMPTY_SET;
    }

    protected EventedValue createValue(String str, Entry<String, String>[] entryArr) throws Exception {
        for (Class cls : getEventedVariables()) {
            if (cls.getSimpleName().equals(str)) {
                return (EventedValue) cls.getConstructor(new Class[]{Entry[].class}).newInstance(new Object[]{entryArr});
            }
        }
        return null;
    }

    public Event parseResource(String str) throws Exception {
        InputStream inputStream = null;
        try {
            inputStream = Thread.currentThread().getContextClassLoader().getResourceAsStream(str);
            str = parse(IO.readLines(inputStream));
            return str;
        } finally {
            if (inputStream != null) {
                inputStream.close();
            }
        }
    }

    public Event parse(String str) throws Exception {
        if (str == null || str.length() == 0) {
            throw new RuntimeException("Null or empty XML");
        }
        Event event = new Event();
        RootHandler rootHandler = new RootHandler(event, this);
        if (log.isLoggable(Level.FINE)) {
            log.fine("Parsing 'LastChange' event XML content");
            log.fine("===================================== 'LastChange' BEGIN ============================================");
            log.fine(str);
            log.fine("====================================== 'LastChange' END  ============================================");
        }
        parse(new InputSource(new StringReader(str)));
        str = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Parsed event with instances IDs: ");
        stringBuilder.append(event.getInstanceIDs().size());
        str.fine(stringBuilder.toString());
        if (log.isLoggable(Level.FINEST) != null) {
            for (InstanceID instanceID : event.getInstanceIDs()) {
                Logger logger = log;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("InstanceID '");
                stringBuilder2.append(instanceID.getId());
                stringBuilder2.append("' has values: ");
                stringBuilder2.append(instanceID.getValues().size());
                logger.finest(stringBuilder2.toString());
                for (EventedValue eventedValue : instanceID.getValues()) {
                    Logger logger2 = log;
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(eventedValue.getName());
                    stringBuilder3.append(" => ");
                    stringBuilder3.append(eventedValue.getValue());
                    logger2.finest(stringBuilder3.toString());
                }
            }
        }
        return event;
    }

    public String generate(Event event) throws Exception {
        return XMLUtil.documentToFragmentString(buildDOM(event));
    }

    protected Document buildDOM(Event event) throws Exception {
        DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
        newInstance.setNamespaceAware(true);
        Document newDocument = newInstance.newDocumentBuilder().newDocument();
        generateRoot(event, newDocument);
        return newDocument;
    }

    protected void generateRoot(Event event, Document document) {
        Object createElementNS = document.createElementNS(getNamespace(), CONSTANTS.Event.name());
        document.appendChild(createElementNS);
        generateInstanceIDs(event, document, createElementNS);
    }

    protected void generateInstanceIDs(Event event, Document document, Element element) {
        for (InstanceID instanceID : event.getInstanceIDs()) {
            if (instanceID.getId() != null) {
                Element appendNewElement = XMLUtil.appendNewElement(document, element, CONSTANTS.InstanceID.name());
                appendNewElement.setAttribute(CONSTANTS.val.name(), instanceID.getId().toString());
                for (EventedValue generateEventedValue : instanceID.getValues()) {
                    generateEventedValue(generateEventedValue, document, appendNewElement);
                }
            }
        }
    }

    protected void generateEventedValue(EventedValue eventedValue, Document document, Element element) {
        String name = eventedValue.getName();
        eventedValue = eventedValue.getAttributes();
        if (eventedValue != null && eventedValue.length > 0) {
            document = XMLUtil.appendNewElement(document, element, name);
            for (Entry entry : eventedValue) {
                document.setAttribute((String) entry.getKey(), DOMParser.escape((String) entry.getValue()));
            }
        }
    }
}
