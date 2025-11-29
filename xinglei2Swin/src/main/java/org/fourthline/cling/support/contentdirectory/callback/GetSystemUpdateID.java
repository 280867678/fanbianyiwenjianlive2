package org.fourthline.cling.support.contentdirectory.callback;

import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import org.fourthline.cling.controlpoint.ActionCallback;
import org.fourthline.cling.model.action.ActionException;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.model.types.ErrorCode;

public abstract class GetSystemUpdateID extends ActionCallback {
    public abstract void received(ActionInvocation actionInvocation, long j);

    public GetSystemUpdateID(Service service) {
        super(new ActionInvocation(service.getAction("GetSystemUpdateID")));
    }

    public void success(ActionInvocation actionInvocation) {
        long longValue;
        Object obj;
        try {
            longValue = Long.valueOf(actionInvocation.getOutput(JsonDocumentFields.POLICY_ID).getValue().toString()).longValue();
            obj = 1;
        } catch (Throwable e) {
            ErrorCode errorCode = ErrorCode.ACTION_FAILED;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Can't parse GetSystemUpdateID response: ");
            stringBuilder.append(e);
            actionInvocation.setFailure(new ActionException(errorCode, stringBuilder.toString(), e));
            failure(actionInvocation, null);
            obj = null;
            longValue = 0;
        }
        if (obj != null) {
            received(actionInvocation, longValue);
        }
    }
}
