package org.fourthline.cling.transport.impl;

import com.amazonaws.services.s3.internal.Constants;
import com.seven.movie.common.utils.IOUtils;
import java.io.StringReader;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.FactoryConfigurationError;
import org.fourthline.cling.model.UnsupportedDataException;
import org.fourthline.cling.model.XMLUtil;
import org.fourthline.cling.model.message.UpnpMessage;
import org.fourthline.cling.model.message.UpnpMessage.BodyType;
import org.fourthline.cling.model.message.gena.IncomingEventRequestMessage;
import org.fourthline.cling.model.message.gena.OutgoingEventRequestMessage;
import org.fourthline.cling.model.meta.StateVariable;
import org.fourthline.cling.model.state.StateVariableValue;
import org.fourthline.cling.transport.spi.GENAEventProcessor;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

public class GENAEventProcessorImpl implements GENAEventProcessor, ErrorHandler {
    private static Logger log = Logger.getLogger(GENAEventProcessor.class.getName());

    protected DocumentBuilderFactory createDocumentBuilderFactory() throws FactoryConfigurationError {
        return DocumentBuilderFactory.newInstance();
    }

    public void writeBody(OutgoingEventRequestMessage outgoingEventRequestMessage) throws UnsupportedDataException {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Writing body of: ");
        stringBuilder.append(outgoingEventRequestMessage);
        logger.fine(stringBuilder.toString());
        try {
            DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
            newInstance.setNamespaceAware(true);
            Document newDocument = newInstance.newDocumentBuilder().newDocument();
            writeProperties(newDocument, writePropertysetElement(newDocument), outgoingEventRequestMessage);
            outgoingEventRequestMessage.setBody(BodyType.STRING, toString(newDocument));
            if (log.isLoggable(Level.FINER)) {
                log.finer("===================================== GENA BODY BEGIN ============================================");
                log.finer(outgoingEventRequestMessage.getBody().toString());
                log.finer("====================================== GENA BODY END =============================================");
            }
        } catch (OutgoingEventRequestMessage outgoingEventRequestMessage2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Can't transform message payload: ");
            stringBuilder.append(outgoingEventRequestMessage2.getMessage());
            throw new UnsupportedDataException(stringBuilder.toString(), outgoingEventRequestMessage2);
        }
    }

    public void readBody(IncomingEventRequestMessage incomingEventRequestMessage) throws UnsupportedDataException {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Reading body of: ");
        stringBuilder.append(incomingEventRequestMessage);
        logger.fine(stringBuilder.toString());
        if (log.isLoggable(Level.FINER)) {
            log.finer("===================================== GENA BODY BEGIN ============================================");
            log.finer(incomingEventRequestMessage.getBody() != null ? incomingEventRequestMessage.getBody().toString() : Constants.NULL_VERSION_ID);
            log.finer("-===================================== GENA BODY END ============================================");
        }
        String messageBody = getMessageBody(incomingEventRequestMessage);
        try {
            DocumentBuilderFactory createDocumentBuilderFactory = createDocumentBuilderFactory();
            createDocumentBuilderFactory.setNamespaceAware(true);
            DocumentBuilder newDocumentBuilder = createDocumentBuilderFactory.newDocumentBuilder();
            newDocumentBuilder.setErrorHandler(this);
            readProperties(readPropertysetElement(newDocumentBuilder.parse(new InputSource(new StringReader(messageBody)))), incomingEventRequestMessage);
        } catch (IncomingEventRequestMessage incomingEventRequestMessage2) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Can't transform message payload: ");
            stringBuilder2.append(incomingEventRequestMessage2.getMessage());
            throw new UnsupportedDataException(stringBuilder2.toString(), incomingEventRequestMessage2, messageBody);
        }
    }

    protected Element writePropertysetElement(Document document) {
        Object createElementNS = document.createElementNS(org.fourthline.cling.model.Constants.NS_UPNP_EVENT_10, "e:propertyset");
        document.appendChild(createElementNS);
        return createElementNS;
    }

    protected Element readPropertysetElement(Document document) {
        document = document.getDocumentElement();
        if (document != null && getUnprefixedNodeName(document).equals("propertyset")) {
            return document;
        }
        throw new RuntimeException("Root element was not 'propertyset'");
    }

    protected void writeProperties(Document document, Element element, OutgoingEventRequestMessage outgoingEventRequestMessage) {
        for (StateVariableValue stateVariableValue : outgoingEventRequestMessage.getStateVariableValues()) {
            Object createElementNS = document.createElementNS(org.fourthline.cling.model.Constants.NS_UPNP_EVENT_10, "e:property");
            element.appendChild(createElementNS);
            XMLUtil.appendNewElement(document, createElementNS, stateVariableValue.getStateVariable().getName(), stateVariableValue.toString());
        }
    }

    protected void readProperties(Element element, IncomingEventRequestMessage incomingEventRequestMessage) {
        element = element.getChildNodes();
        StateVariable[] stateVariables = incomingEventRequestMessage.getService().getStateVariables();
        for (int i = 0; i < element.getLength(); i++) {
            Node item = element.item(i);
            if (item.getNodeType() == (short) 1) {
                if (getUnprefixedNodeName(item).equals("property")) {
                    NodeList childNodes = item.getChildNodes();
                    for (int i2 = 0; i2 < childNodes.getLength(); i2++) {
                        Node item2 = childNodes.item(i2);
                        if (item2.getNodeType() == (short) 1) {
                            String unprefixedNodeName = getUnprefixedNodeName(item2);
                            for (StateVariable stateVariable : stateVariables) {
                                if (stateVariable.getName().equals(unprefixedNodeName)) {
                                    Logger logger = log;
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("Reading state variable value: ");
                                    stringBuilder.append(unprefixedNodeName);
                                    logger.fine(stringBuilder.toString());
                                    incomingEventRequestMessage.getStateVariableValues().add(new StateVariableValue(stateVariable, XMLUtil.getTextContent(item2)));
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    protected String getMessageBody(UpnpMessage upnpMessage) throws UnsupportedDataException {
        if (upnpMessage.isBodyNonEmptyString()) {
            return upnpMessage.getBodyString().trim();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Can't transform null or non-string/zero-length body of: ");
        stringBuilder.append(upnpMessage);
        throw new UnsupportedDataException(stringBuilder.toString());
    }

    protected String toString(Document document) throws Exception {
        document = XMLUtil.documentToString(document);
        while (true) {
            if (!document.endsWith(IOUtils.LINE_SEPARATOR_UNIX)) {
                if (!document.endsWith("\r")) {
                    return document;
                }
            }
            document = document.substring(0, document.length() - 1);
        }
    }

    protected String getUnprefixedNodeName(Node node) {
        if (node.getPrefix() != null) {
            return node.getNodeName().substring(node.getPrefix().length() + 1);
        }
        return node.getNodeName();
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
}
