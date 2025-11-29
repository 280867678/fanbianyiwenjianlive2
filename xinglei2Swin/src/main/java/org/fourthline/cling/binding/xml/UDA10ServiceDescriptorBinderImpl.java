package org.fourthline.cling.binding.xml;

import java.io.StringReader;
import java.util.Locale;
import java.util.logging.Logger;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.fourthline.cling.binding.staging.MutableAction;
import org.fourthline.cling.binding.staging.MutableActionArgument;
import org.fourthline.cling.binding.staging.MutableService;
import org.fourthline.cling.binding.staging.MutableStateVariable;
import org.fourthline.cling.binding.xml.Descriptor.Service.ATTRIBUTE;
import org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT;
import org.fourthline.cling.model.ValidationException;
import org.fourthline.cling.model.XMLUtil;
import org.fourthline.cling.model.meta.Action;
import org.fourthline.cling.model.meta.ActionArgument;
import org.fourthline.cling.model.meta.QueryStateVariableAction;
import org.fourthline.cling.model.meta.RemoteService;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.model.meta.StateVariable;
import org.fourthline.cling.model.types.CustomDatatype;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

public class UDA10ServiceDescriptorBinderImpl implements ServiceDescriptorBinder, ErrorHandler {
    private static Logger log = Logger.getLogger(ServiceDescriptorBinder.class.getName());

    public <S extends Service> S describe(S s, String str) throws DescriptorBindingException, ValidationException {
        if (str == null || str.length() == 0) {
            throw new DescriptorBindingException("Null or empty descriptor");
        }
        try {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Populating service from XML descriptor: ");
            stringBuilder.append(s);
            logger.fine(stringBuilder.toString());
            DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
            newInstance.setNamespaceAware(true);
            DocumentBuilder newDocumentBuilder = newInstance.newDocumentBuilder();
            newDocumentBuilder.setErrorHandler(this);
            return describe((Service) s, newDocumentBuilder.parse(new InputSource(new StringReader(str.trim()))));
        } catch (S s2) {
            throw s2;
        } catch (S s22) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Could not parse service descriptor: ");
            stringBuilder2.append(s22.toString());
            throw new DescriptorBindingException(stringBuilder2.toString(), s22);
        }
    }

    public <S extends Service> S describe(S s, Document document) throws DescriptorBindingException, ValidationException {
        try {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Populating service from DOM: ");
            stringBuilder.append(s);
            logger.fine(stringBuilder.toString());
            MutableService mutableService = new MutableService();
            hydrateBasic(mutableService, s);
            hydrateRoot(mutableService, document.getDocumentElement());
            return buildInstance(s, mutableService);
        } catch (S s2) {
            throw s2;
        } catch (S s22) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Could not parse service DOM: ");
            stringBuilder2.append(s22.toString());
            throw new DescriptorBindingException(stringBuilder2.toString(), s22);
        }
    }

    protected <S extends Service> S buildInstance(S s, MutableService mutableService) throws ValidationException {
        return mutableService.build(s.getDevice());
    }

    protected void hydrateBasic(MutableService mutableService, Service service) {
        mutableService.serviceId = service.getServiceId();
        mutableService.serviceType = service.getServiceType();
        if (service instanceof RemoteService) {
            RemoteService remoteService = (RemoteService) service;
            mutableService.controlURI = remoteService.getControlURI();
            mutableService.eventSubscriptionURI = remoteService.getEventSubscriptionURI();
            mutableService.descriptorURI = remoteService.getDescriptorURI();
        }
    }

    protected void hydrateRoot(MutableService mutableService, Element element) throws DescriptorBindingException {
        if (ELEMENT.scpd.equals(element)) {
            element = element.getChildNodes();
            for (int i = 0; i < element.getLength(); i++) {
                Node item = element.item(i);
                if (item.getNodeType() == (short) 1) {
                    if (!ELEMENT.specVersion.equals(item)) {
                        if (ELEMENT.actionList.equals(item)) {
                            hydrateActionList(mutableService, item);
                        } else if (ELEMENT.serviceStateTable.equals(item)) {
                            hydrateServiceStateTableList(mutableService, item);
                        } else {
                            Logger logger = log;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Ignoring unknown element: ");
                            stringBuilder.append(item.getNodeName());
                            logger.finer(stringBuilder.toString());
                        }
                    }
                }
            }
            return;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Root element name is not <scpd>: ");
        stringBuilder2.append(element.getNodeName());
        throw new DescriptorBindingException(stringBuilder2.toString());
    }

    public void hydrateActionList(MutableService mutableService, Node node) throws DescriptorBindingException {
        node = node.getChildNodes();
        for (int i = 0; i < node.getLength(); i++) {
            Node item = node.item(i);
            if (item.getNodeType() == (short) 1) {
                if (ELEMENT.action.equals(item)) {
                    MutableAction mutableAction = new MutableAction();
                    hydrateAction(mutableAction, item);
                    mutableService.actions.add(mutableAction);
                }
            }
        }
    }

    public void hydrateAction(MutableAction mutableAction, Node node) {
        node = node.getChildNodes();
        for (int i = 0; i < node.getLength(); i++) {
            Node item = node.item(i);
            if (item.getNodeType() == (short) 1) {
                if (ELEMENT.name.equals(item)) {
                    mutableAction.name = XMLUtil.getTextContent(item);
                } else if (ELEMENT.argumentList.equals(item)) {
                    NodeList childNodes = item.getChildNodes();
                    for (int i2 = 0; i2 < childNodes.getLength(); i2++) {
                        Node item2 = childNodes.item(i2);
                        if (item2.getNodeType() == (short) 1) {
                            MutableActionArgument mutableActionArgument = new MutableActionArgument();
                            hydrateActionArgument(mutableActionArgument, item2);
                            mutableAction.arguments.add(mutableActionArgument);
                        }
                    }
                }
            }
        }
    }

    public void hydrateActionArgument(org.fourthline.cling.binding.staging.MutableActionArgument r6, org.w3c.dom.Node r7) {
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
        if (r0 >= r1) goto L_0x0076;
    L_0x000b:
        r1 = r7.item(r0);
        r2 = r1.getNodeType();
        r3 = 1;
        if (r2 == r3) goto L_0x0017;
    L_0x0016:
        goto L_0x0073;
    L_0x0017:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.name;
        r2 = r2.equals(r1);
        if (r2 == 0) goto L_0x0026;
    L_0x001f:
        r1 = org.fourthline.cling.model.XMLUtil.getTextContent(r1);
        r6.name = r1;
        goto L_0x0073;
    L_0x0026:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.direction;
        r2 = r2.equals(r1);
        if (r2 == 0) goto L_0x005a;
    L_0x002e:
        r1 = org.fourthline.cling.model.XMLUtil.getTextContent(r1);
        r2 = java.util.Locale.ROOT;	 Catch:{ IllegalArgumentException -> 0x003f }
        r2 = r1.toUpperCase(r2);	 Catch:{ IllegalArgumentException -> 0x003f }
        r2 = org.fourthline.cling.model.meta.ActionArgument.Direction.valueOf(r2);	 Catch:{ IllegalArgumentException -> 0x003f }
        r6.direction = r2;	 Catch:{ IllegalArgumentException -> 0x003f }
        goto L_0x0073;
    L_0x003f:
        r2 = log;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "UPnP specification violation: Invalid action argument direction, assuming 'IN': ";
        r3.append(r4);
        r3.append(r1);
        r1 = r3.toString();
        r2.warning(r1);
        r1 = org.fourthline.cling.model.meta.ActionArgument.Direction.IN;
        r6.direction = r1;
        goto L_0x0073;
    L_0x005a:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.relatedStateVariable;
        r2 = r2.equals(r1);
        if (r2 == 0) goto L_0x0069;
    L_0x0062:
        r1 = org.fourthline.cling.model.XMLUtil.getTextContent(r1);
        r6.relatedStateVariable = r1;
        goto L_0x0073;
    L_0x0069:
        r2 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.retval;
        r1 = r2.equals(r1);
        if (r1 == 0) goto L_0x0073;
    L_0x0071:
        r6.retval = r3;
    L_0x0073:
        r0 = r0 + 1;
        goto L_0x0005;
    L_0x0076:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.binding.xml.UDA10ServiceDescriptorBinderImpl.hydrateActionArgument(org.fourthline.cling.binding.staging.MutableActionArgument, org.w3c.dom.Node):void");
    }

    public void hydrateServiceStateTableList(MutableService mutableService, Node node) {
        node = node.getChildNodes();
        for (int i = 0; i < node.getLength(); i++) {
            Node item = node.item(i);
            if (item.getNodeType() == (short) 1) {
                if (ELEMENT.stateVariable.equals(item)) {
                    MutableStateVariable mutableStateVariable = new MutableStateVariable();
                    hydrateStateVariable(mutableStateVariable, (Element) item);
                    mutableService.stateVariables.add(mutableStateVariable);
                }
            }
        }
    }

    public void hydrateStateVariable(org.fourthline.cling.binding.staging.MutableStateVariable r9, org.w3c.dom.Element r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r0 = new org.fourthline.cling.model.meta.StateVariableEventDetails;
        r1 = "sendEvents";
        r1 = r10.getAttribute(r1);
        r2 = 0;
        r3 = 1;
        if (r1 == 0) goto L_0x0026;
    L_0x000c:
        r1 = org.fourthline.cling.binding.xml.Descriptor.Service.ATTRIBUTE.sendEvents;
        r1 = r1.toString();
        r1 = r10.getAttribute(r1);
        r4 = java.util.Locale.ROOT;
        r1 = r1.toUpperCase(r4);
        r4 = "YES";
        r1 = r1.equals(r4);
        if (r1 == 0) goto L_0x0026;
    L_0x0024:
        r1 = 1;
        goto L_0x0027;
    L_0x0026:
        r1 = 0;
    L_0x0027:
        r0.<init>(r1);
        r9.eventDetails = r0;
        r10 = r10.getChildNodes();
        r0 = 0;
    L_0x0031:
        r1 = r10.getLength();
        if (r0 >= r1) goto L_0x0120;
    L_0x0037:
        r1 = r10.item(r0);
        r4 = r1.getNodeType();
        if (r4 == r3) goto L_0x0043;
    L_0x0041:
        goto L_0x011c;
    L_0x0043:
        r4 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.name;
        r4 = r4.equals(r1);
        if (r4 == 0) goto L_0x0053;
    L_0x004b:
        r1 = org.fourthline.cling.model.XMLUtil.getTextContent(r1);
        r9.name = r1;
        goto L_0x011c;
    L_0x0053:
        r4 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.dataType;
        r4 = r4.equals(r1);
        if (r4 == 0) goto L_0x0074;
    L_0x005b:
        r1 = org.fourthline.cling.model.XMLUtil.getTextContent(r1);
        r4 = org.fourthline.cling.model.types.Datatype.Builtin.getByDescriptorName(r1);
        if (r4 == 0) goto L_0x006a;
    L_0x0065:
        r1 = r4.getDatatype();
        goto L_0x0070;
    L_0x006a:
        r4 = new org.fourthline.cling.model.types.CustomDatatype;
        r4.<init>(r1);
        r1 = r4;
    L_0x0070:
        r9.dataType = r1;
        goto L_0x011c;
    L_0x0074:
        r4 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.defaultValue;
        r4 = r4.equals(r1);
        if (r4 == 0) goto L_0x0084;
    L_0x007c:
        r1 = org.fourthline.cling.model.XMLUtil.getTextContent(r1);
        r9.defaultValue = r1;
        goto L_0x011c;
    L_0x0084:
        r4 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.allowedValueList;
        r4 = r4.equals(r1);
        if (r4 == 0) goto L_0x00bc;
    L_0x008c:
        r4 = new java.util.ArrayList;
        r4.<init>();
        r1 = r1.getChildNodes();
        r5 = 0;
    L_0x0096:
        r6 = r1.getLength();
        if (r5 >= r6) goto L_0x00b9;
    L_0x009c:
        r6 = r1.item(r5);
        r7 = r6.getNodeType();
        if (r7 == r3) goto L_0x00a7;
    L_0x00a6:
        goto L_0x00b6;
    L_0x00a7:
        r7 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.allowedValue;
        r7 = r7.equals(r6);
        if (r7 == 0) goto L_0x00b6;
    L_0x00af:
        r6 = org.fourthline.cling.model.XMLUtil.getTextContent(r6);
        r4.add(r6);
    L_0x00b6:
        r5 = r5 + 1;
        goto L_0x0096;
    L_0x00b9:
        r9.allowedValues = r4;
        goto L_0x011c;
    L_0x00bc:
        r4 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.allowedValueRange;
        r4 = r4.equals(r1);
        if (r4 == 0) goto L_0x011c;
    L_0x00c4:
        r4 = new org.fourthline.cling.binding.staging.MutableAllowedValueRange;
        r4.<init>();
        r1 = r1.getChildNodes();
        r5 = 0;
    L_0x00ce:
        r6 = r1.getLength();
        if (r5 >= r6) goto L_0x011a;
    L_0x00d4:
        r6 = r1.item(r5);
        r7 = r6.getNodeType();
        if (r7 == r3) goto L_0x00df;
    L_0x00de:
        goto L_0x0117;
    L_0x00df:
        r7 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.minimum;
        r7 = r7.equals(r6);
        if (r7 == 0) goto L_0x00f2;
    L_0x00e7:
        r6 = org.fourthline.cling.model.XMLUtil.getTextContent(r6);	 Catch:{ Exception -> 0x0117 }
        r6 = java.lang.Long.valueOf(r6);	 Catch:{ Exception -> 0x0117 }
        r4.minimum = r6;	 Catch:{ Exception -> 0x0117 }
        goto L_0x0117;
    L_0x00f2:
        r7 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.maximum;
        r7 = r7.equals(r6);
        if (r7 == 0) goto L_0x0105;
    L_0x00fa:
        r6 = org.fourthline.cling.model.XMLUtil.getTextContent(r6);	 Catch:{ Exception -> 0x0117 }
        r6 = java.lang.Long.valueOf(r6);	 Catch:{ Exception -> 0x0117 }
        r4.maximum = r6;	 Catch:{ Exception -> 0x0117 }
        goto L_0x0117;
    L_0x0105:
        r7 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.step;
        r7 = r7.equals(r6);
        if (r7 == 0) goto L_0x0117;
    L_0x010d:
        r6 = org.fourthline.cling.model.XMLUtil.getTextContent(r6);	 Catch:{ Exception -> 0x0117 }
        r6 = java.lang.Long.valueOf(r6);	 Catch:{ Exception -> 0x0117 }
        r4.step = r6;	 Catch:{ Exception -> 0x0117 }
    L_0x0117:
        r5 = r5 + 1;
        goto L_0x00ce;
    L_0x011a:
        r9.allowedValueRange = r4;
    L_0x011c:
        r0 = r0 + 1;
        goto L_0x0031;
    L_0x0120:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.binding.xml.UDA10ServiceDescriptorBinderImpl.hydrateStateVariable(org.fourthline.cling.binding.staging.MutableStateVariable, org.w3c.dom.Element):void");
    }

    public String generate(Service service) throws DescriptorBindingException {
        StringBuilder stringBuilder;
        try {
            Logger logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Generating XML descriptor from service model: ");
            stringBuilder.append(service);
            logger.fine(stringBuilder.toString());
            return XMLUtil.documentToString(buildDOM(service));
        } catch (Service service2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Could not build DOM: ");
            stringBuilder.append(service2.getMessage());
            throw new DescriptorBindingException(stringBuilder.toString(), service2);
        }
    }

    public Document buildDOM(Service service) throws DescriptorBindingException {
        StringBuilder stringBuilder;
        try {
            Logger logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Generating XML descriptor from service model: ");
            stringBuilder.append(service);
            logger.fine(stringBuilder.toString());
            DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
            newInstance.setNamespaceAware(true);
            Document newDocument = newInstance.newDocumentBuilder().newDocument();
            generateScpd(service, newDocument);
            return newDocument;
        } catch (Service service2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Could not generate service descriptor: ");
            stringBuilder.append(service2.getMessage());
            throw new DescriptorBindingException(stringBuilder.toString(), service2);
        }
    }

    private void generateScpd(Service service, Document document) {
        Element createElementNS = document.createElementNS(Descriptor.Service.NAMESPACE_URI, ELEMENT.scpd.toString());
        document.appendChild(createElementNS);
        generateSpecVersion(service, document, createElementNS);
        if (service.hasActions()) {
            generateActionList(service, document, createElementNS);
        }
        generateServiceStateTable(service, document, createElementNS);
    }

    private void generateSpecVersion(Service service, Document document, Element element) {
        element = XMLUtil.appendNewElement(document, element, ELEMENT.specVersion);
        XMLUtil.appendNewElementIfNotNull(document, element, ELEMENT.major, Integer.valueOf(service.getDevice().getVersion().getMajor()));
        XMLUtil.appendNewElementIfNotNull(document, element, ELEMENT.minor, Integer.valueOf(service.getDevice().getVersion().getMinor()));
    }

    private void generateActionList(Service service, Document document, Element element) {
        element = XMLUtil.appendNewElement(document, element, ELEMENT.actionList);
        for (Action action : service.getActions()) {
            if (!action.getName().equals(QueryStateVariableAction.ACTION_NAME)) {
                generateAction(action, document, element);
            }
        }
    }

    private void generateAction(Action action, Document document, Element element) {
        element = XMLUtil.appendNewElement(document, element, ELEMENT.action);
        XMLUtil.appendNewElementIfNotNull(document, element, ELEMENT.name, action.getName());
        if (action.hasArguments()) {
            element = XMLUtil.appendNewElement(document, element, ELEMENT.argumentList);
            for (ActionArgument generateActionArgument : action.getArguments()) {
                generateActionArgument(generateActionArgument, document, element);
            }
        }
    }

    private void generateActionArgument(ActionArgument actionArgument, Document document, Element element) {
        element = XMLUtil.appendNewElement(document, element, ELEMENT.argument);
        XMLUtil.appendNewElementIfNotNull(document, element, ELEMENT.name, actionArgument.getName());
        XMLUtil.appendNewElementIfNotNull(document, element, ELEMENT.direction, actionArgument.getDirection().toString().toLowerCase(Locale.ROOT));
        if (actionArgument.isReturnValue()) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("UPnP specification violation: Not producing <retval> element to be compatible with WMP12: ");
            stringBuilder.append(actionArgument);
            logger.warning(stringBuilder.toString());
        }
        XMLUtil.appendNewElementIfNotNull(document, element, ELEMENT.relatedStateVariable, actionArgument.getRelatedStateVariableName());
    }

    private void generateServiceStateTable(Service service, Document document, Element element) {
        element = XMLUtil.appendNewElement(document, element, ELEMENT.serviceStateTable);
        for (StateVariable generateStateVariable : service.getStateVariables()) {
            generateStateVariable(generateStateVariable, document, element);
        }
    }

    private void generateStateVariable(StateVariable stateVariable, Document document, Element element) {
        element = XMLUtil.appendNewElement(document, element, ELEMENT.stateVariable);
        XMLUtil.appendNewElementIfNotNull(document, element, ELEMENT.name, stateVariable.getName());
        if (stateVariable.getTypeDetails().getDatatype() instanceof CustomDatatype) {
            XMLUtil.appendNewElementIfNotNull(document, element, ELEMENT.dataType, ((CustomDatatype) stateVariable.getTypeDetails().getDatatype()).getName());
        } else {
            XMLUtil.appendNewElementIfNotNull(document, element, ELEMENT.dataType, stateVariable.getTypeDetails().getDatatype().getBuiltin().getDescriptorName());
        }
        XMLUtil.appendNewElementIfNotNull(document, element, ELEMENT.defaultValue, stateVariable.getTypeDetails().getDefaultValue());
        if (stateVariable.getEventDetails().isSendEvents()) {
            element.setAttribute(ATTRIBUTE.sendEvents.toString(), "yes");
        } else {
            element.setAttribute(ATTRIBUTE.sendEvents.toString(), "no");
        }
        if (stateVariable.getTypeDetails().getAllowedValues() != null) {
            Element appendNewElement = XMLUtil.appendNewElement(document, element, ELEMENT.allowedValueList);
            for (Object appendNewElementIfNotNull : stateVariable.getTypeDetails().getAllowedValues()) {
                XMLUtil.appendNewElementIfNotNull(document, appendNewElement, ELEMENT.allowedValue, appendNewElementIfNotNull);
            }
        }
        if (stateVariable.getTypeDetails().getAllowedValueRange() != null) {
            element = XMLUtil.appendNewElement(document, element, ELEMENT.allowedValueRange);
            XMLUtil.appendNewElementIfNotNull(document, element, ELEMENT.minimum, Long.valueOf(stateVariable.getTypeDetails().getAllowedValueRange().getMinimum()));
            XMLUtil.appendNewElementIfNotNull(document, element, ELEMENT.maximum, Long.valueOf(stateVariable.getTypeDetails().getAllowedValueRange().getMaximum()));
            if (stateVariable.getTypeDetails().getAllowedValueRange().getStep() >= 1) {
                XMLUtil.appendNewElementIfNotNull(document, element, ELEMENT.step, Long.valueOf(stateVariable.getTypeDetails().getAllowedValueRange().getStep()));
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
}
