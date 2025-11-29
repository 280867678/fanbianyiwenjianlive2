package org.fourthline.cling.transport.impl;

import java.util.logging.Logger;
import javax.enterprise.inject.Alternative;
import org.fourthline.cling.model.UnsupportedDataException;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.message.control.ActionRequestMessage;
import org.fourthline.cling.model.message.control.ActionResponseMessage;
import org.fourthline.cling.transport.spi.SOAPActionProcessor;
import org.seamless.xml.C21522f;

@Alternative
/* loaded from: classes3.dex */
public class RecoveringSOAPActionProcessorImpl extends PullSOAPActionProcessorImpl {
    private static Logger log = Logger.getLogger(SOAPActionProcessor.class.getName());

    @Override // org.fourthline.cling.transport.impl.PullSOAPActionProcessorImpl, org.fourthline.cling.transport.impl.SOAPActionProcessorImpl, org.fourthline.cling.transport.spi.SOAPActionProcessor
    public void readBody(ActionRequestMessage actionRequestMessage, ActionInvocation actionInvocation) throws UnsupportedDataException {
        try {
            super.readBody(actionRequestMessage, actionInvocation);
        } catch (UnsupportedDataException e) {
            if (actionRequestMessage.isBodyNonEmptyString()) {
                Logger logger = log;
                logger.warning("Trying to recover from invalid SOAP XML request: " + e);
                try {
                    actionRequestMessage.setBody(C21522f.m1126c(getMessageBody(actionRequestMessage)));
                    super.readBody(actionRequestMessage, actionInvocation);
                } catch (UnsupportedDataException e2) {
                    handleInvalidMessage(actionInvocation, e, e2);
                }
            } else {
                throw e;
            }
        }
    }

    @Override // org.fourthline.cling.transport.impl.PullSOAPActionProcessorImpl, org.fourthline.cling.transport.impl.SOAPActionProcessorImpl, org.fourthline.cling.transport.spi.SOAPActionProcessor
    public void readBody(ActionResponseMessage actionResponseMessage, ActionInvocation actionInvocation) throws UnsupportedDataException {
        try {
            super.readBody(actionResponseMessage, actionInvocation);
        } catch (UnsupportedDataException e) {
            if (actionResponseMessage.isBodyNonEmptyString()) {
                log.warning("Trying to recover from invalid SOAP XML response: " + e);
                String c = C21522f.m1126c(getMessageBody(actionResponseMessage));
                if (c.endsWith("</s:Envelop")) {
                    c = c + "e>";
                }
                try {
                    actionResponseMessage.setBody(c);
                    super.readBody(actionResponseMessage, actionInvocation);
                } catch (UnsupportedDataException e2) {
                    handleInvalidMessage(actionInvocation, e, e2);
                }
            } else {
                throw e;
            }
        }
    }

    protected void handleInvalidMessage(ActionInvocation actionInvocation, UnsupportedDataException unsupportedDataException, UnsupportedDataException unsupportedDataException2) throws UnsupportedDataException {
        throw unsupportedDataException;
    }
}
