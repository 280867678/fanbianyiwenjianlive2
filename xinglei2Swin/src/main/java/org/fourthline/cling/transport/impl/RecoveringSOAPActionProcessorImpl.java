package org.fourthline.cling.transport.impl;

import java.util.logging.Logger;
import javax.enterprise.inject.Alternative;
import org.fourthline.cling.model.UnsupportedDataException;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.message.control.ActionRequestMessage;
import org.fourthline.cling.model.message.control.ActionResponseMessage;
import org.fourthline.cling.transport.spi.SOAPActionProcessor;
import org.seamless.xml.XmlPullParserUtils;

@Alternative
public class RecoveringSOAPActionProcessorImpl extends PullSOAPActionProcessorImpl {
    private static Logger log = Logger.getLogger(SOAPActionProcessor.class.getName());

    public void readBody(ActionRequestMessage actionRequestMessage, ActionInvocation actionInvocation) throws UnsupportedDataException {
        try {
            super.readBody(actionRequestMessage, actionInvocation);
        } catch (UnsupportedDataException e) {
            if (actionRequestMessage.isBodyNonEmptyString()) {
                Logger logger = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Trying to recover from invalid SOAP XML request: ");
                stringBuilder.append(e);
                logger.warning(stringBuilder.toString());
                try {
                    actionRequestMessage.setBody(XmlPullParserUtils.fixXMLEntities(getMessageBody(actionRequestMessage)));
                    super.readBody(actionRequestMessage, actionInvocation);
                    return;
                } catch (ActionRequestMessage actionRequestMessage2) {
                    handleInvalidMessage(actionInvocation, e, actionRequestMessage2);
                    return;
                }
            }
            throw e;
        }
    }

    public void readBody(ActionResponseMessage actionResponseMessage, ActionInvocation actionInvocation) throws UnsupportedDataException {
        try {
            super.readBody(actionResponseMessage, actionInvocation);
        } catch (UnsupportedDataException e) {
            if (actionResponseMessage.isBodyNonEmptyString()) {
                Logger logger = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Trying to recover from invalid SOAP XML response: ");
                stringBuilder.append(e);
                logger.warning(stringBuilder.toString());
                String fixXMLEntities = XmlPullParserUtils.fixXMLEntities(getMessageBody(actionResponseMessage));
                if (fixXMLEntities.endsWith("</s:Envelop")) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(fixXMLEntities);
                    stringBuilder.append("e>");
                    fixXMLEntities = stringBuilder.toString();
                }
                try {
                    actionResponseMessage.setBody(fixXMLEntities);
                    super.readBody(actionResponseMessage, actionInvocation);
                    return;
                } catch (ActionResponseMessage actionResponseMessage2) {
                    handleInvalidMessage(actionInvocation, e, actionResponseMessage2);
                    return;
                }
            }
            throw e;
        }
    }

    protected void handleInvalidMessage(ActionInvocation actionInvocation, UnsupportedDataException unsupportedDataException, UnsupportedDataException unsupportedDataException2) throws UnsupportedDataException {
        throw unsupportedDataException;
    }
}
