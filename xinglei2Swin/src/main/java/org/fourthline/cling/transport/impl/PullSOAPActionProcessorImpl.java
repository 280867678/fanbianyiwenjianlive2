package org.fourthline.cling.transport.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.logging.Logger;
import javax.enterprise.inject.Alternative;
import org.fourthline.cling.model.UnsupportedDataException;
import org.fourthline.cling.model.action.ActionArgumentValue;
import org.fourthline.cling.model.action.ActionException;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.message.control.ActionRequestMessage;
import org.fourthline.cling.model.message.control.ActionResponseMessage;
import org.fourthline.cling.model.meta.ActionArgument;
import org.fourthline.cling.model.types.ErrorCode;
import org.fourthline.cling.transport.spi.SOAPActionProcessor;
import org.seamless.xml.XmlPullParserUtils;
import org.xmlpull.v1.XmlPullParser;

@Alternative
public class PullSOAPActionProcessorImpl extends SOAPActionProcessorImpl {
    protected static Logger log = Logger.getLogger(SOAPActionProcessor.class.getName());

    public void readBody(ActionRequestMessage actionRequestMessage, ActionInvocation actionInvocation) throws UnsupportedDataException {
        String messageBody = getMessageBody(actionRequestMessage);
        try {
            readBodyRequest(XmlPullParserUtils.createParser(messageBody), actionRequestMessage, actionInvocation);
        } catch (ActionRequestMessage actionRequestMessage2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Can't transform message payload: ");
            stringBuilder.append(actionRequestMessage2);
            throw new UnsupportedDataException(stringBuilder.toString(), actionRequestMessage2, messageBody);
        }
    }

    public void readBody(ActionResponseMessage actionResponseMessage, ActionInvocation actionInvocation) throws UnsupportedDataException {
        actionResponseMessage = getMessageBody(actionResponseMessage);
        try {
            XmlPullParser createParser = XmlPullParserUtils.createParser(actionResponseMessage);
            readBodyElement(createParser);
            readBodyResponse(createParser, actionInvocation);
        } catch (ActionInvocation actionInvocation2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Can't transform message payload: ");
            stringBuilder.append(actionInvocation2);
            throw new UnsupportedDataException(stringBuilder.toString(), actionInvocation2, actionResponseMessage);
        }
    }

    protected void readBodyElement(XmlPullParser xmlPullParser) throws Exception {
        XmlPullParserUtils.searchTag(xmlPullParser, "Body");
    }

    protected void readBodyRequest(XmlPullParser xmlPullParser, ActionRequestMessage actionRequestMessage, ActionInvocation actionInvocation) throws Exception {
        XmlPullParserUtils.searchTag(xmlPullParser, actionInvocation.getAction().getName());
        readActionInputArguments(xmlPullParser, actionInvocation);
    }

    protected void readBodyResponse(XmlPullParser xmlPullParser, ActionInvocation actionInvocation) throws Exception {
        String str;
        while (true) {
            int next = xmlPullParser.next();
            str = "Response";
            if (next == 2) {
                if (xmlPullParser.getName().equals("Fault")) {
                    actionInvocation.setFailure(readFaultElement(xmlPullParser));
                    return;
                }
                String name = xmlPullParser.getName();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(actionInvocation.getAction().getName());
                stringBuilder.append(str);
                if (name.equals(stringBuilder.toString())) {
                    readActionOutputArguments(xmlPullParser, actionInvocation);
                    return;
                }
            }
            if (next != 1) {
                if (next == 3) {
                    if (xmlPullParser.getName().equals("Body")) {
                        break;
                    }
                }
            } else {
                break;
            }
        }
        ErrorCode errorCode = ErrorCode.ACTION_FAILED;
        Object[] objArr = new Object[1];
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(actionInvocation.getAction().getName());
        stringBuilder2.append(str);
        objArr[0] = stringBuilder2.toString();
        throw new ActionException(errorCode, String.format("Action SOAP response do not contain %s element", objArr));
    }

    protected void readActionInputArguments(XmlPullParser xmlPullParser, ActionInvocation actionInvocation) throws Exception {
        actionInvocation.setInput(readArgumentValues(xmlPullParser, actionInvocation.getAction().getInputArguments()));
    }

    protected void readActionOutputArguments(XmlPullParser xmlPullParser, ActionInvocation actionInvocation) throws Exception {
        actionInvocation.setOutput(readArgumentValues(xmlPullParser, actionInvocation.getAction().getOutputArguments()));
    }

    protected Map<String, String> getMatchingNodes(XmlPullParser xmlPullParser, ActionArgument[] actionArgumentArr) throws Exception {
        List arrayList = new ArrayList();
        for (ActionArgument actionArgument : actionArgumentArr) {
            arrayList.add(actionArgument.getName().toUpperCase(Locale.ROOT));
            for (String toUpperCase : Arrays.asList(actionArgument.getAliases())) {
                arrayList.add(toUpperCase.toUpperCase(Locale.ROOT));
            }
        }
        Map<String, String> hashMap = new HashMap();
        String name = xmlPullParser.getName();
        while (true) {
            int next = xmlPullParser.next();
            if (next == 2 && arrayList.contains(xmlPullParser.getName().toUpperCase(Locale.ROOT))) {
                hashMap.put(xmlPullParser.getName(), xmlPullParser.nextText());
            }
            if (next == 1 || (next == 3 && xmlPullParser.getName().equals(name))) {
            }
        }
        if (hashMap.size() >= actionArgumentArr.length) {
            return hashMap;
        }
        ErrorCode errorCode = ErrorCode.ARGUMENT_VALUE_INVALID;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid number of input or output arguments in XML message, expected ");
        stringBuilder.append(actionArgumentArr.length);
        stringBuilder.append(" but found ");
        stringBuilder.append(hashMap.size());
        throw new ActionException(errorCode, stringBuilder.toString());
    }

    protected ActionArgumentValue[] readArgumentValues(XmlPullParser xmlPullParser, ActionArgument[] actionArgumentArr) throws Exception {
        xmlPullParser = getMatchingNodes(xmlPullParser, actionArgumentArr);
        ActionArgumentValue[] actionArgumentValueArr = new ActionArgumentValue[actionArgumentArr.length];
        int i = 0;
        while (i < actionArgumentArr.length) {
            ActionArgument actionArgument = actionArgumentArr[i];
            String findActionArgumentValue = findActionArgumentValue(xmlPullParser, actionArgument);
            if (findActionArgumentValue != null) {
                Logger logger = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Reading action argument: ");
                stringBuilder.append(actionArgument.getName());
                logger.fine(stringBuilder.toString());
                actionArgumentValueArr[i] = createValue(actionArgument, findActionArgumentValue);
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

    protected String findActionArgumentValue(Map<String, String> map, ActionArgument actionArgument) {
        map = map.entrySet().iterator();
        while (map.hasNext()) {
            Entry entry = (Entry) map.next();
            if (actionArgument.isNameOrAlias((String) entry.getKey())) {
                return (String) entry.getValue();
            }
        }
        return null;
    }

    protected org.fourthline.cling.model.action.ActionException readFaultElement(org.xmlpull.v1.XmlPullParser r7) throws java.lang.Exception {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = "UPnPError";
        org.seamless.xml.XmlPullParserUtils.searchTag(r7, r0);
        r1 = 0;
        r2 = r1;
    L_0x0007:
        r3 = r7.next();
        r4 = 2;
        if (r3 != r4) goto L_0x002b;
    L_0x000e:
        r4 = r7.getName();
        r5 = "errorCode";
        r5 = r4.equals(r5);
        if (r5 == 0) goto L_0x001f;
    L_0x001a:
        r1 = r7.nextText();
        goto L_0x002b;
    L_0x001f:
        r5 = "errorDescription";
        r4 = r4.equals(r5);
        if (r4 == 0) goto L_0x002b;
    L_0x0027:
        r2 = r7.nextText();
    L_0x002b:
        r4 = 1;
        if (r3 == r4) goto L_0x003b;
    L_0x002e:
        r4 = 3;
        if (r3 != r4) goto L_0x0007;
    L_0x0031:
        r3 = r7.getName();
        r3 = r3.equals(r0);
        if (r3 == 0) goto L_0x0007;
    L_0x003b:
        if (r1 == 0) goto L_0x009c;
    L_0x003d:
        r7 = java.lang.Integer.valueOf(r1);	 Catch:{ NumberFormatException -> 0x0094 }
        r7 = r7.intValue();	 Catch:{ NumberFormatException -> 0x0094 }
        r0 = org.fourthline.cling.model.types.ErrorCode.getByCode(r7);	 Catch:{ NumberFormatException -> 0x0094 }
        r1 = " - ";
        r3 = "Reading fault element: ";
        if (r0 == 0) goto L_0x0074;
    L_0x004f:
        r7 = log;	 Catch:{ NumberFormatException -> 0x0094 }
        r4 = new java.lang.StringBuilder;	 Catch:{ NumberFormatException -> 0x0094 }
        r4.<init>();	 Catch:{ NumberFormatException -> 0x0094 }
        r4.append(r3);	 Catch:{ NumberFormatException -> 0x0094 }
        r3 = r0.getCode();	 Catch:{ NumberFormatException -> 0x0094 }
        r4.append(r3);	 Catch:{ NumberFormatException -> 0x0094 }
        r4.append(r1);	 Catch:{ NumberFormatException -> 0x0094 }
        r4.append(r2);	 Catch:{ NumberFormatException -> 0x0094 }
        r1 = r4.toString();	 Catch:{ NumberFormatException -> 0x0094 }
        r7.fine(r1);	 Catch:{ NumberFormatException -> 0x0094 }
        r7 = new org.fourthline.cling.model.action.ActionException;	 Catch:{ NumberFormatException -> 0x0094 }
        r1 = 0;	 Catch:{ NumberFormatException -> 0x0094 }
        r7.<init>(r0, r2, r1);	 Catch:{ NumberFormatException -> 0x0094 }
        return r7;	 Catch:{ NumberFormatException -> 0x0094 }
    L_0x0074:
        r0 = log;	 Catch:{ NumberFormatException -> 0x0094 }
        r4 = new java.lang.StringBuilder;	 Catch:{ NumberFormatException -> 0x0094 }
        r4.<init>();	 Catch:{ NumberFormatException -> 0x0094 }
        r4.append(r3);	 Catch:{ NumberFormatException -> 0x0094 }
        r4.append(r7);	 Catch:{ NumberFormatException -> 0x0094 }
        r4.append(r1);	 Catch:{ NumberFormatException -> 0x0094 }
        r4.append(r2);	 Catch:{ NumberFormatException -> 0x0094 }
        r1 = r4.toString();	 Catch:{ NumberFormatException -> 0x0094 }
        r0.fine(r1);	 Catch:{ NumberFormatException -> 0x0094 }
        r0 = new org.fourthline.cling.model.action.ActionException;	 Catch:{ NumberFormatException -> 0x0094 }
        r0.<init>(r7, r2);	 Catch:{ NumberFormatException -> 0x0094 }
        return r0;
    L_0x0094:
        r7 = new java.lang.RuntimeException;
        r0 = "Error code was not a number";
        r7.<init>(r0);
        throw r7;
    L_0x009c:
        r7 = new java.lang.RuntimeException;
        r0 = "Received fault element but no error code";
        r7.<init>(r0);
        goto L_0x00a5;
    L_0x00a4:
        throw r7;
    L_0x00a5:
        goto L_0x00a4;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.transport.impl.PullSOAPActionProcessorImpl.readFaultElement(org.xmlpull.v1.XmlPullParser):org.fourthline.cling.model.action.ActionException");
    }
}
