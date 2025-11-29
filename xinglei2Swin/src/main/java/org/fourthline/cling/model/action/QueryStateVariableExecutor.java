package org.fourthline.cling.model.action;

import org.fourthline.cling.model.meta.LocalService;
import org.fourthline.cling.model.meta.QueryStateVariableAction;
import org.fourthline.cling.model.meta.StateVariable;
import org.fourthline.cling.model.state.StateVariableAccessor;
import org.fourthline.cling.model.types.ErrorCode;

public class QueryStateVariableExecutor extends AbstractActionExecutor {
    protected void execute(ActionInvocation<LocalService> actionInvocation, Object obj) throws Exception {
        if (!(actionInvocation.getAction() instanceof QueryStateVariableAction)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("This class can only execute QueryStateVariableAction's, not: ");
            stringBuilder.append(actionInvocation.getAction());
            throw new IllegalStateException(stringBuilder.toString());
        } else if (((LocalService) actionInvocation.getAction().getService()).isSupportsQueryStateVariables()) {
            executeQueryStateVariable(actionInvocation, obj);
        } else {
            actionInvocation.setFailure(new ActionException(ErrorCode.INVALID_ACTION, "This service does not support querying state variables"));
        }
    }

    protected void executeQueryStateVariable(ActionInvocation<LocalService> actionInvocation, Object obj) throws Exception {
        LocalService localService = (LocalService) actionInvocation.getAction().getService();
        String variableValue = actionInvocation.getInput(QueryStateVariableAction.INPUT_ARG_VAR_NAME).toString();
        StateVariable stateVariable = localService.getStateVariable(variableValue);
        if (stateVariable != null) {
            StateVariableAccessor accessor = localService.getAccessor(stateVariable.getName());
            if (accessor != null) {
                try {
                    setOutputArgumentValue(actionInvocation, actionInvocation.getAction().getOutputArgument(QueryStateVariableAction.OUTPUT_ARG_RETURN), accessor.read(stateVariable, obj).toString());
                    return;
                } catch (ActionInvocation<LocalService> actionInvocation2) {
                    throw new ActionException(ErrorCode.ACTION_FAILED, actionInvocation2.getMessage());
                }
            }
            ErrorCode errorCode = ErrorCode.ARGUMENT_VALUE_INVALID;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("No accessor for state variable, can't read state: ");
            stringBuilder.append(variableValue);
            throw new ActionException(errorCode, stringBuilder.toString());
        }
        errorCode = ErrorCode.ARGUMENT_VALUE_INVALID;
        stringBuilder = new StringBuilder();
        stringBuilder.append("No state variable found: ");
        stringBuilder.append(variableValue);
        throw new ActionException(errorCode, stringBuilder.toString());
    }
}
