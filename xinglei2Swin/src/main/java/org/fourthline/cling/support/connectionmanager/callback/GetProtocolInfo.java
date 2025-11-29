package org.fourthline.cling.support.connectionmanager.callback;

import org.fourthline.cling.controlpoint.ActionCallback;
import org.fourthline.cling.controlpoint.ControlPoint;
import org.fourthline.cling.model.VariableValue;
import org.fourthline.cling.model.action.ActionException;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.model.types.ErrorCode;
import org.fourthline.cling.support.model.ProtocolInfos;

public abstract class GetProtocolInfo extends ActionCallback {
    public abstract void received(ActionInvocation actionInvocation, ProtocolInfos protocolInfos, ProtocolInfos protocolInfos2);

    public GetProtocolInfo(Service service) {
        this(service, null);
    }

    protected GetProtocolInfo(Service service, ControlPoint controlPoint) {
        super(new ActionInvocation(service.getAction("GetProtocolInfo")), controlPoint);
    }

    public void success(ActionInvocation actionInvocation) {
        try {
            VariableValue output = actionInvocation.getOutput("Sink");
            VariableValue output2 = actionInvocation.getOutput("Source");
            received(actionInvocation, output != null ? new ProtocolInfos(output.toString()) : null, output2 != null ? new ProtocolInfos(output2.toString()) : null);
        } catch (Throwable e) {
            ErrorCode errorCode = ErrorCode.ACTION_FAILED;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Can't parse ProtocolInfo response: ");
            stringBuilder.append(e);
            actionInvocation.setFailure(new ActionException(errorCode, stringBuilder.toString(), e));
            failure(actionInvocation, null);
        }
    }
}
