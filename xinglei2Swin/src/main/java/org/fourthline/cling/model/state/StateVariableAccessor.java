package org.fourthline.cling.model.state;

import org.fourthline.cling.model.Command;
import org.fourthline.cling.model.ServiceManager;
import org.fourthline.cling.model.meta.LocalService;
import org.fourthline.cling.model.meta.StateVariable;

public abstract class StateVariableAccessor {
    public abstract Class<?> getReturnType();

    public abstract Object read(Object obj) throws Exception;

    public StateVariableValue read(final StateVariable<LocalService> stateVariable, final Object obj) throws Exception {
        Object anonymousClass1AccessCommand = new Command() {
            Object result;

            public void execute(ServiceManager serviceManager) throws Exception {
                this.result = StateVariableAccessor.this.read(obj);
                if (((LocalService) stateVariable.getService()).isStringConvertibleType(this.result) != null) {
                    this.result = this.result.toString();
                }
            }
        };
        ((LocalService) stateVariable.getService()).getManager().execute(anonymousClass1AccessCommand);
        return new StateVariableValue(stateVariable, anonymousClass1AccessCommand.result);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        stringBuilder.append(getClass().getSimpleName());
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
