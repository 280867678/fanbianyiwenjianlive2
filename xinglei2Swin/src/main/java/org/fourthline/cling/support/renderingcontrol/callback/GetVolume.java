package org.fourthline.cling.support.renderingcontrol.callback;

import java.util.logging.Logger;
import org.fourthline.cling.controlpoint.ActionCallback;
import org.fourthline.cling.model.action.ActionException;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.model.types.ErrorCode;
import org.fourthline.cling.model.types.UnsignedIntegerFourBytes;
import org.fourthline.cling.support.model.Channel;

public abstract class GetVolume extends ActionCallback {
    private static Logger log = Logger.getLogger(GetVolume.class.getName());

    public abstract void received(ActionInvocation actionInvocation, int i);

    public GetVolume(Service service) {
        this(new UnsignedIntegerFourBytes(0), service);
    }

    public GetVolume(UnsignedIntegerFourBytes unsignedIntegerFourBytes, Service service) {
        super(new ActionInvocation(service.getAction("GetVolume")));
        getActionInvocation().setInput("InstanceID", unsignedIntegerFourBytes);
        getActionInvocation().setInput("Channel", Channel.Master.toString());
    }

    public void success(ActionInvocation actionInvocation) {
        int i;
        int i2 = 0;
        try {
            i2 = Integer.valueOf(actionInvocation.getOutput("CurrentVolume").getValue().toString()).intValue();
            i = i2;
            i2 = 1;
        } catch (Throwable e) {
            ErrorCode errorCode = ErrorCode.ACTION_FAILED;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Can't parse ProtocolInfo response: ");
            stringBuilder.append(e);
            actionInvocation.setFailure(new ActionException(errorCode, stringBuilder.toString(), e));
            failure(actionInvocation, null);
            i = 0;
        }
        if (i2 != 0) {
            received(actionInvocation, i);
        }
    }
}
