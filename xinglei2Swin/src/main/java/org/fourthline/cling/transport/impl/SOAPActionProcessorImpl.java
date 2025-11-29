package org.fourthline.cling.transport.impl;

import com.seven.movie.common.utils.IOUtils;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.FactoryConfigurationError;
import org.fourthline.cling.model.Constants;
import org.fourthline.cling.model.UnsupportedDataException;
import org.fourthline.cling.model.XMLUtil;
import org.fourthline.cling.model.action.ActionArgumentValue;
import org.fourthline.cling.model.action.ActionException;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.message.control.ActionMessage;
import org.fourthline.cling.model.message.control.ActionRequestMessage;
import org.fourthline.cling.model.message.control.ActionResponseMessage;
import org.fourthline.cling.model.meta.ActionArgument;
import org.fourthline.cling.model.types.ErrorCode;
import org.fourthline.cling.transport.spi.SOAPActionProcessor;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

public class SOAPActionProcessorImpl implements SOAPActionProcessor, ErrorHandler {
    private static Logger log = Logger.getLogger(SOAPActionProcessor.class.getName());

    protected DocumentBuilderFactory createDocumentBuilderFactory() throws FactoryConfigurationError {
        return DocumentBuilderFactory.newInstance();
    }

    public void writeBody(ActionRequestMessage actionRequestMessage, ActionInvocation actionInvocation) throws UnsupportedDataException {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Writing body of ");
        stringBuilder.append(actionRequestMessage);
        stringBuilder.append(" for: ");
        stringBuilder.append(actionInvocation);
        logger.fine(stringBuilder.toString());
        try {
            DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
            newInstance.setNamespaceAware(true);
            Document newDocument = newInstance.newDocumentBuilder().newDocument();
            writeBodyRequest(newDocument, writeBodyElement(newDocument), actionRequestMessage, actionInvocation);
            if (log.isLoggable(Level.FINER) != null) {
                log.finer("===================================== SOAP BODY BEGIN ============================================");
                log.finer(actionRequestMessage.getBodyString());
                log.finer("-===================================== SOAP BODY END ============================================");
            }
        } catch (ActionRequestMessage actionRequestMessage2) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Can't transform message payload: ");
            stringBuilder2.append(actionRequestMessage2);
            throw new UnsupportedDataException(stringBuilder2.toString(), actionRequestMessage2);
        }
    }

    public void writeBody(ActionResponseMessage actionResponseMessage, ActionInvocation actionInvocation) throws UnsupportedDataException {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Writing body of ");
        stringBuilder.append(actionResponseMessage);
        stringBuilder.append(" for: ");
        stringBuilder.append(actionInvocation);
        logger.fine(stringBuilder.toString());
        try {
            DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
            newInstance.setNamespaceAware(true);
            Document newDocument = newInstance.newDocumentBuilder().newDocument();
            Element writeBodyElement = writeBodyElement(newDocument);
            if (actionInvocation.getFailure() != null) {
                writeBodyFailure(newDocument, writeBodyElement, actionResponseMessage, actionInvocation);
            } else {
                writeBodyResponse(newDocument, writeBodyElement, actionResponseMessage, actionInvocation);
            }
            if (log.isLoggable(Level.FINER) != null) {
                log.finer("===================================== SOAP BODY BEGIN ============================================");
                log.finer(actionResponseMessage.getBodyString());
                log.finer("-===================================== SOAP BODY END ============================================");
            }
        } catch (ActionResponseMessage actionResponseMessage2) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Can't transform message payload: ");
            stringBuilder2.append(actionResponseMessage2);
            throw new UnsupportedDataException(stringBuilder2.toString(), actionResponseMessage2);
        }
    }

    public void readBody(ActionRequestMessage actionRequestMessage, ActionInvocation actionInvocation) throws UnsupportedDataException {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Reading body of ");
        stringBuilder.append(actionRequestMessage);
        stringBuilder.append(" for: ");
        stringBuilder.append(actionInvocation);
        logger.fine(stringBuilder.toString());
        if (log.isLoggable(Level.FINER)) {
            log.finer("===================================== SOAP BODY BEGIN ============================================");
            log.finer(actionRequestMessage.getBodyString());
            log.finer("-===================================== SOAP BODY END ============================================");
        }
        String messageBody = getMessageBody(actionRequestMessage);
        try {
            DocumentBuilderFactory createDocumentBuilderFactory = createDocumentBuilderFactory();
            createDocumentBuilderFactory.setNamespaceAware(true);
            DocumentBuilder newDocumentBuilder = createDocumentBuilderFactory.newDocumentBuilder();
            newDocumentBuilder.setErrorHandler(this);
            Document parse = newDocumentBuilder.parse(new InputSource(new StringReader(messageBody)));
            readBodyRequest(parse, readBodyElement(parse), actionRequestMessage, actionInvocation);
        } catch (ActionRequestMessage actionRequestMessage2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Can't transform message payload: ");
            stringBuilder.append(actionRequestMessage2);
            throw new UnsupportedDataException(stringBuilder.toString(), actionRequestMessage2, messageBody);
        }
    }

    public void readBody(ActionResponseMessage actionResponseMessage, ActionInvocation actionInvocation) throws UnsupportedDataException {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Reading body of ");
        stringBuilder.append(actionResponseMessage);
        stringBuilder.append(" for: ");
        stringBuilder.append(actionInvocation);
        logger.fine(stringBuilder.toString());
        if (log.isLoggable(Level.FINER)) {
            log.finer("===================================== SOAP BODY BEGIN ============================================");
            log.finer(actionResponseMessage.getBodyString());
            log.finer("-===================================== SOAP BODY END ============================================");
        }
        String messageBody = getMessageBody(actionResponseMessage);
        try {
            DocumentBuilderFactory createDocumentBuilderFactory = createDocumentBuilderFactory();
            createDocumentBuilderFactory.setNamespaceAware(true);
            DocumentBuilder newDocumentBuilder = createDocumentBuilderFactory.newDocumentBuilder();
            newDocumentBuilder.setErrorHandler(this);
            Document parse = newDocumentBuilder.parse(new InputSource(new StringReader(messageBody)));
            Element readBodyElement = readBodyElement(parse);
            ActionException readBodyFailure = readBodyFailure(parse, readBodyElement);
            if (readBodyFailure == null) {
                readBodyResponse(parse, readBodyElement, actionResponseMessage, actionInvocation);
            } else {
                actionInvocation.setFailure(readBodyFailure);
            }
        } catch (ActionResponseMessage actionResponseMessage2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Can't transform message payload: ");
            stringBuilder.append(actionResponseMessage2);
            throw new UnsupportedDataException(stringBuilder.toString(), actionResponseMessage2, messageBody);
        }
    }

    protected void writeBodyFailure(Document document, Element element, ActionResponseMessage actionResponseMessage, ActionInvocation actionInvocation) throws Exception {
        writeFaultElement(document, element, actionInvocation);
        actionResponseMessage.setBody(toString(document));
    }

    protected void writeBodyRequest(Document document, Element element, ActionRequestMessage actionRequestMessage, ActionInvocation actionInvocation) throws Exception {
        writeActionInputArguments(document, writeActionRequestElement(document, element, actionRequestMessage, actionInvocation), actionInvocation);
        actionRequestMessage.setBody(toString(document));
    }

    protected void writeBodyResponse(Document document, Element element, ActionResponseMessage actionResponseMessage, ActionInvocation actionInvocation) throws Exception {
        writeActionOutputArguments(document, writeActionResponseElement(document, element, actionResponseMessage, actionInvocation), actionInvocation);
        actionResponseMessage.setBody(toString(document));
    }

    protected ActionException readBodyFailure(Document document, Element element) throws Exception {
        return readFaultElement(element);
    }

    protected void readBodyRequest(Document document, Element element, ActionRequestMessage actionRequestMessage, ActionInvocation actionInvocation) throws Exception {
        readActionInputArguments(readActionRequestElement(element, actionRequestMessage, actionInvocation), actionInvocation);
    }

    protected void readBodyResponse(Document document, Element element, ActionResponseMessage actionResponseMessage, ActionInvocation actionInvocation) throws Exception {
        readActionOutputArguments(readActionResponseElement(element, actionInvocation), actionInvocation);
    }

    protected Element writeBodyElement(Document document) {
        String str = Constants.SOAP_NS_ENVELOPE;
        Object createElementNS = document.createElementNS(str, "s:Envelope");
        Attr createAttributeNS = document.createAttributeNS(str, "s:encodingStyle");
        createAttributeNS.setValue(Constants.SOAP_URI_ENCODING_STYLE);
        createElementNS.setAttributeNode(createAttributeNS);
        document.appendChild(createElementNS);
        document = document.createElementNS(str, "s:Body");
        createElementNS.appendChild(document);
        return document;
    }

    protected Element readBodyElement(Document document) {
        document = document.getDocumentElement();
        if (document == null || !getUnprefixedNodeName(document).equals("Envelope")) {
            throw new RuntimeException("Response root element was not 'Envelope'");
        }
        document = document.getChildNodes();
        for (int i = 0; i < document.getLength(); i++) {
            Node item = document.item(i);
            if (item.getNodeType() == (short) 1) {
                if (getUnprefixedNodeName(item).equals("Body")) {
                    return (Element) item;
                }
            }
        }
        throw new RuntimeException("Response envelope did not contain 'Body' child element");
    }

    protected Element writeActionRequestElement(Document document, Element element, ActionRequestMessage actionRequestMessage, ActionInvocation actionInvocation) {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Writing action request element: ");
        stringBuilder.append(actionInvocation.getAction().getName());
        logger.fine(stringBuilder.toString());
        actionRequestMessage = actionRequestMessage.getActionNamespace();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("u:");
        stringBuilder2.append(actionInvocation.getAction().getName());
        document = document.createElementNS(actionRequestMessage, stringBuilder2.toString());
        element.appendChild(document);
        return document;
    }

    protected Element readActionRequestElement(Element element, ActionRequestMessage actionRequestMessage, ActionInvocation actionInvocation) {
        element = element.getChildNodes();
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Looking for action request element matching namespace:");
        stringBuilder.append(actionRequestMessage.getActionNamespace());
        logger.fine(stringBuilder.toString());
        for (int i = 0; i < element.getLength(); i++) {
            Node item = element.item(i);
            if (item.getNodeType() == (short) 1) {
                String unprefixedNodeName = getUnprefixedNodeName(item);
                if (unprefixedNodeName.equals(actionInvocation.getAction().getName())) {
                    if (item.getNamespaceURI() == null || item.getNamespaceURI().equals(actionRequestMessage.getActionNamespace()) == null) {
                        actionRequestMessage = new StringBuilder();
                        actionRequestMessage.append("Illegal or missing namespace on action request element: ");
                        actionRequestMessage.append(item);
                        throw new UnsupportedDataException(actionRequestMessage.toString());
                    }
                    element = log;
                    actionRequestMessage = new StringBuilder();
                    actionRequestMessage.append("Reading action request element: ");
                    actionRequestMessage.append(unprefixedNodeName);
                    element.fine(actionRequestMessage.toString());
                    return (Element) item;
                }
            }
        }
        actionInvocation = new StringBuilder();
        actionInvocation.append("Could not read action request element matching namespace: ");
        actionInvocation.append(actionRequestMessage.getActionNamespace());
        throw new UnsupportedDataException(actionInvocation.toString());
    }

    protected Element writeActionResponseElement(Document document, Element element, ActionResponseMessage actionResponseMessage, ActionInvocation actionInvocation) {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Writing action response element: ");
        stringBuilder.append(actionInvocation.getAction().getName());
        logger.fine(stringBuilder.toString());
        actionResponseMessage = actionResponseMessage.getActionNamespace();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("u:");
        stringBuilder2.append(actionInvocation.getAction().getName());
        stringBuilder2.append("Response");
        document = document.createElementNS(actionResponseMessage, stringBuilder2.toString());
        element.appendChild(document);
        return document;
    }

    protected Element readActionResponseElement(Element element, ActionInvocation actionInvocation) {
        element = element.getChildNodes();
        for (int i = 0; i < element.getLength(); i++) {
            Node item = element.item(i);
            if (item.getNodeType() == (short) 1) {
                String unprefixedNodeName = getUnprefixedNodeName(item);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(actionInvocation.getAction().getName());
                stringBuilder.append("Response");
                if (unprefixedNodeName.equals(stringBuilder.toString())) {
                    element = log;
                    actionInvocation = new StringBuilder();
                    actionInvocation.append("Reading action response element: ");
                    actionInvocation.append(getUnprefixedNodeName(item));
                    element.fine(actionInvocation.toString());
                    return (Element) item;
                }
            }
        }
        log.fine("Could not read action response element");
        return null;
    }

    protected void writeActionInputArguments(Document document, Element element, ActionInvocation actionInvocation) {
        for (ActionArgument actionArgument : actionInvocation.getAction().getInputArguments()) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Writing action input argument: ");
            stringBuilder.append(actionArgument.getName());
            logger.fine(stringBuilder.toString());
            XMLUtil.appendNewElement(document, element, actionArgument.getName(), actionInvocation.getInput(actionArgument) != null ? actionInvocation.getInput(actionArgument).toString() : "");
        }
    }

    public void readActionInputArguments(Element element, ActionInvocation actionInvocation) throws ActionException {
        actionInvocation.setInput(readArgumentValues(element.getChildNodes(), actionInvocation.getAction().getInputArguments()));
    }

    protected void writeActionOutputArguments(Document document, Element element, ActionInvocation actionInvocation) {
        for (ActionArgument actionArgument : actionInvocation.getAction().getOutputArguments()) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Writing action output argument: ");
            stringBuilder.append(actionArgument.getName());
            logger.fine(stringBuilder.toString());
            XMLUtil.appendNewElement(document, element, actionArgument.getName(), actionInvocation.getOutput(actionArgument) != null ? actionInvocation.getOutput(actionArgument).toString() : "");
        }
    }

    protected void readActionOutputArguments(Element element, ActionInvocation actionInvocation) throws ActionException {
        actionInvocation.setOutput(readArgumentValues(element.getChildNodes(), actionInvocation.getAction().getOutputArguments()));
    }

    protected void writeFaultElement(Document document, Element element, ActionInvocation actionInvocation) {
        Element createElementNS = document.createElementNS(Constants.SOAP_NS_ENVELOPE, "s:Fault");
        element.appendChild(createElementNS);
        XMLUtil.appendNewElement(document, createElementNS, "faultcode", "s:Client");
        element = "UPnPError";
        XMLUtil.appendNewElement(document, createElementNS, "faultstring", element);
        Object createElement = document.createElement("detail");
        createElementNS.appendChild(createElement);
        element = document.createElementNS(Constants.NS_UPNP_CONTROL_10, element);
        createElement.appendChild(element);
        int errorCode = actionInvocation.getFailure().getErrorCode();
        actionInvocation = actionInvocation.getFailure().getMessage();
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Writing fault element: ");
        stringBuilder.append(errorCode);
        stringBuilder.append(" - ");
        stringBuilder.append(actionInvocation);
        logger.fine(stringBuilder.toString());
        XMLUtil.appendNewElement(document, element, "errorCode", Integer.toString(errorCode));
        XMLUtil.appendNewElement(document, element, "errorDescription", actionInvocation);
    }

    protected org.fourthline.cling.model.action.ActionException readFaultElement(org.w3c.dom.Element r17) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r16 = this;
        r0 = r16;
        r1 = r17.getChildNodes();
        r2 = 0;
        r3 = 0;
        r5 = r2;
        r7 = r5;
        r4 = 0;
        r6 = 0;
    L_0x000c:
        r8 = r1.getLength();
        if (r4 >= r8) goto L_0x00c5;
    L_0x0012:
        r8 = r1.item(r4);
        r9 = r8.getNodeType();
        r10 = 1;
        if (r9 == r10) goto L_0x001f;
    L_0x001d:
        goto L_0x00c1;
    L_0x001f:
        r9 = r0.getUnprefixedNodeName(r8);
        r11 = "Fault";
        r9 = r9.equals(r11);
        if (r9 == 0) goto L_0x00c1;
    L_0x002b:
        r6 = r8.getChildNodes();
        r8 = r7;
        r7 = r5;
        r5 = 0;
    L_0x0032:
        r9 = r6.getLength();
        if (r5 >= r9) goto L_0x00be;
    L_0x0038:
        r9 = r6.item(r5);
        r11 = r9.getNodeType();
        if (r11 == r10) goto L_0x0044;
    L_0x0042:
        goto L_0x00b9;
    L_0x0044:
        r11 = r0.getUnprefixedNodeName(r9);
        r12 = "detail";
        r11 = r11.equals(r12);
        if (r11 == 0) goto L_0x00b9;
    L_0x0050:
        r9 = r9.getChildNodes();
        r11 = r8;
        r8 = r7;
        r7 = 0;
    L_0x0057:
        r12 = r9.getLength();
        if (r7 >= r12) goto L_0x00b7;
    L_0x005d:
        r12 = r9.item(r7);
        r13 = r12.getNodeType();
        if (r13 == r10) goto L_0x0068;
    L_0x0067:
        goto L_0x00b3;
    L_0x0068:
        r13 = r0.getUnprefixedNodeName(r12);
        r14 = "UPnPError";
        r13 = r13.equals(r14);
        if (r13 == 0) goto L_0x00b3;
    L_0x0074:
        r12 = r12.getChildNodes();
        r13 = r11;
        r11 = r8;
        r8 = 0;
    L_0x007b:
        r14 = r12.getLength();
        if (r8 >= r14) goto L_0x00b1;
    L_0x0081:
        r14 = r12.item(r8);
        r15 = r14.getNodeType();
        if (r15 == r10) goto L_0x008c;
    L_0x008b:
        goto L_0x00ad;
    L_0x008c:
        r15 = r0.getUnprefixedNodeName(r14);
        r10 = "errorCode";
        r10 = r15.equals(r10);
        if (r10 == 0) goto L_0x009c;
    L_0x0098:
        r11 = org.fourthline.cling.model.XMLUtil.getTextContent(r14);
    L_0x009c:
        r10 = r0.getUnprefixedNodeName(r14);
        r15 = "errorDescription";
        r10 = r10.equals(r15);
        if (r10 == 0) goto L_0x00ad;
    L_0x00a8:
        r10 = org.fourthline.cling.model.XMLUtil.getTextContent(r14);
        r13 = r10;
    L_0x00ad:
        r8 = r8 + 1;
        r10 = 1;
        goto L_0x007b;
    L_0x00b1:
        r8 = r11;
        r11 = r13;
    L_0x00b3:
        r7 = r7 + 1;
        r10 = 1;
        goto L_0x0057;
    L_0x00b7:
        r7 = r8;
        r8 = r11;
    L_0x00b9:
        r5 = r5 + 1;
        r10 = 1;
        goto L_0x0032;
    L_0x00be:
        r5 = r7;
        r7 = r8;
        r6 = 1;
    L_0x00c1:
        r4 = r4 + 1;
        goto L_0x000c;
    L_0x00c5:
        if (r5 == 0) goto L_0x0125;
    L_0x00c7:
        r1 = java.lang.Integer.valueOf(r5);	 Catch:{ NumberFormatException -> 0x011d }
        r1 = r1.intValue();	 Catch:{ NumberFormatException -> 0x011d }
        r2 = org.fourthline.cling.model.types.ErrorCode.getByCode(r1);	 Catch:{ NumberFormatException -> 0x011d }
        r4 = " - ";
        r5 = "Reading fault element: ";
        if (r2 == 0) goto L_0x00fd;
    L_0x00d9:
        r1 = log;	 Catch:{ NumberFormatException -> 0x011d }
        r6 = new java.lang.StringBuilder;	 Catch:{ NumberFormatException -> 0x011d }
        r6.<init>();	 Catch:{ NumberFormatException -> 0x011d }
        r6.append(r5);	 Catch:{ NumberFormatException -> 0x011d }
        r5 = r2.getCode();	 Catch:{ NumberFormatException -> 0x011d }
        r6.append(r5);	 Catch:{ NumberFormatException -> 0x011d }
        r6.append(r4);	 Catch:{ NumberFormatException -> 0x011d }
        r6.append(r7);	 Catch:{ NumberFormatException -> 0x011d }
        r4 = r6.toString();	 Catch:{ NumberFormatException -> 0x011d }
        r1.fine(r4);	 Catch:{ NumberFormatException -> 0x011d }
        r1 = new org.fourthline.cling.model.action.ActionException;	 Catch:{ NumberFormatException -> 0x011d }
        r1.<init>(r2, r7, r3);	 Catch:{ NumberFormatException -> 0x011d }
        return r1;	 Catch:{ NumberFormatException -> 0x011d }
    L_0x00fd:
        r2 = log;	 Catch:{ NumberFormatException -> 0x011d }
        r3 = new java.lang.StringBuilder;	 Catch:{ NumberFormatException -> 0x011d }
        r3.<init>();	 Catch:{ NumberFormatException -> 0x011d }
        r3.append(r5);	 Catch:{ NumberFormatException -> 0x011d }
        r3.append(r1);	 Catch:{ NumberFormatException -> 0x011d }
        r3.append(r4);	 Catch:{ NumberFormatException -> 0x011d }
        r3.append(r7);	 Catch:{ NumberFormatException -> 0x011d }
        r3 = r3.toString();	 Catch:{ NumberFormatException -> 0x011d }
        r2.fine(r3);	 Catch:{ NumberFormatException -> 0x011d }
        r2 = new org.fourthline.cling.model.action.ActionException;	 Catch:{ NumberFormatException -> 0x011d }
        r2.<init>(r1, r7);	 Catch:{ NumberFormatException -> 0x011d }
        return r2;
    L_0x011d:
        r1 = new java.lang.RuntimeException;
        r2 = "Error code was not a number";
        r1.<init>(r2);
        throw r1;
    L_0x0125:
        if (r6 != 0) goto L_0x0128;
    L_0x0127:
        return r2;
    L_0x0128:
        r1 = new java.lang.RuntimeException;
        r2 = "Received fault element but no error code";
        r1.<init>(r2);
        goto L_0x0131;
    L_0x0130:
        throw r1;
    L_0x0131:
        goto L_0x0130;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.transport.impl.SOAPActionProcessorImpl.readFaultElement(org.w3c.dom.Element):org.fourthline.cling.model.action.ActionException");
    }

    protected String getMessageBody(ActionMessage actionMessage) throws UnsupportedDataException {
        if (actionMessage.isBodyNonEmptyString()) {
            return actionMessage.getBodyString().trim();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Can't transform null or non-string/zero-length body of: ");
        stringBuilder.append(actionMessage);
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

    protected ActionArgumentValue[] readArgumentValues(NodeList nodeList, ActionArgument[] actionArgumentArr) throws ActionException {
        nodeList = getMatchingNodes(nodeList, actionArgumentArr);
        ActionArgumentValue[] actionArgumentValueArr = new ActionArgumentValue[actionArgumentArr.length];
        int i = 0;
        while (i < actionArgumentArr.length) {
            ActionArgument actionArgument = actionArgumentArr[i];
            Node findActionArgumentNode = findActionArgumentNode(nodeList, actionArgument);
            if (findActionArgumentNode != null) {
                Logger logger = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Reading action argument: ");
                stringBuilder.append(actionArgument.getName());
                logger.fine(stringBuilder.toString());
                actionArgumentValueArr[i] = createValue(actionArgument, XMLUtil.getTextContent(findActionArgumentNode));
                i++;
            } else {
                actionArgumentArr = ErrorCode.ARGUMENT_VALUE_INVALID;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Could not find argument '");
                stringBuilder2.append(actionArgument.getName());
                stringBuilder2.append("' node");
                throw new ActionException(actionArgumentArr, stringBuilder2.toString());
            }
        }
        return actionArgumentValueArr;
    }

    protected List<Node> getMatchingNodes(NodeList nodeList, ActionArgument[] actionArgumentArr) throws ActionException {
        List arrayList = new ArrayList();
        for (ActionArgument actionArgument : actionArgumentArr) {
            arrayList.add(actionArgument.getName());
            arrayList.addAll(Arrays.asList(actionArgument.getAliases()));
        }
        List<Node> arrayList2 = new ArrayList();
        for (int i = 0; i < nodeList.getLength(); i++) {
            Node item = nodeList.item(i);
            if (item.getNodeType() == (short) 1) {
                if (arrayList.contains(getUnprefixedNodeName(item))) {
                    arrayList2.add(item);
                }
            }
        }
        if (arrayList2.size() >= actionArgumentArr.length) {
            return arrayList2;
        }
        ErrorCode errorCode = ErrorCode.ARGUMENT_VALUE_INVALID;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid number of input or output arguments in XML message, expected ");
        stringBuilder.append(actionArgumentArr.length);
        stringBuilder.append(" but found ");
        stringBuilder.append(arrayList2.size());
        throw new ActionException(errorCode, stringBuilder.toString());
    }

    protected ActionArgumentValue createValue(ActionArgument actionArgument, String str) throws ActionException {
        try {
            return new ActionArgumentValue(actionArgument, str);
        } catch (String str2) {
            ErrorCode errorCode = ErrorCode.ARGUMENT_VALUE_INVALID;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Wrong type or invalid value for '");
            stringBuilder.append(actionArgument.getName());
            stringBuilder.append("': ");
            stringBuilder.append(str2.getMessage());
            throw new ActionException(errorCode, stringBuilder.toString(), str2);
        }
    }

    protected Node findActionArgumentNode(List<Node> list, ActionArgument actionArgument) {
        for (Node node : list) {
            if (actionArgument.isNameOrAlias(getUnprefixedNodeName(node))) {
                return node;
            }
        }
        return null;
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
