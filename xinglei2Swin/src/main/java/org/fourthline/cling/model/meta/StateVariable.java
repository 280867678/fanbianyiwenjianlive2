package org.fourthline.cling.model.meta;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import org.fourthline.cling.model.ModelUtil;
import org.fourthline.cling.model.Validatable;
import org.fourthline.cling.model.ValidationError;
import org.fourthline.cling.model.types.Datatype.Builtin;

public class StateVariable<S extends Service> implements Validatable {
    private static final Logger log = Logger.getLogger(StateVariable.class.getName());
    private final StateVariableEventDetails eventDetails;
    private final String name;
    private S service;
    private final StateVariableTypeDetails type;

    public StateVariable(String str, StateVariableTypeDetails stateVariableTypeDetails) {
        this(str, stateVariableTypeDetails, new StateVariableEventDetails());
    }

    public StateVariable(String str, StateVariableTypeDetails stateVariableTypeDetails, StateVariableEventDetails stateVariableEventDetails) {
        this.name = str;
        this.type = stateVariableTypeDetails;
        this.eventDetails = stateVariableEventDetails;
    }

    public String getName() {
        return this.name;
    }

    public StateVariableTypeDetails getTypeDetails() {
        return this.type;
    }

    public StateVariableEventDetails getEventDetails() {
        return this.eventDetails;
    }

    public S getService() {
        return this.service;
    }

    void setService(S s) {
        if (this.service == null) {
            this.service = s;
            return;
        }
        throw new IllegalStateException("Final value has been set already, model is immutable");
    }

    public List<ValidationError> validate() {
        List<ValidationError> arrayList = new ArrayList();
        if (getName() != null) {
            if (getName().length() != 0) {
                if (!ModelUtil.isValidUDAName(getName())) {
                    Logger logger = log;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("UPnP specification violation of: ");
                    stringBuilder.append(getService().getDevice());
                    logger.warning(stringBuilder.toString());
                    logger = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Invalid state variable name: ");
                    stringBuilder.append(this);
                    logger.warning(stringBuilder.toString());
                }
                arrayList.addAll(getTypeDetails().validate());
                return arrayList;
            }
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("StateVariable without name of: ");
        stringBuilder2.append(getService());
        arrayList.add(new ValidationError(StateVariable.class, "name", stringBuilder2.toString()));
        arrayList.addAll(getTypeDetails().validate());
        return arrayList;
    }

    public boolean isModeratedNumericType() {
        return Builtin.isNumeric(getTypeDetails().getDatatype().getBuiltin()) && getEventDetails().getEventMinimumDelta() > 0;
    }

    public StateVariable<S> deepCopy() {
        return new StateVariable(getName(), getTypeDetails(), getEventDetails());
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        stringBuilder.append(StateVariable.class.getSimpleName());
        stringBuilder.append(", Name: ");
        stringBuilder.append(getName());
        stringBuilder.append(", Type: ");
        stringBuilder.append(getTypeDetails().getDatatype().getDisplayString());
        stringBuilder.append(")");
        if (!getEventDetails().isSendEvents()) {
            stringBuilder.append(" (No Events)");
        }
        if (getTypeDetails().getDefaultValue() != null) {
            stringBuilder.append(" Default Value: ");
            String str = "'";
            stringBuilder.append(str);
            stringBuilder.append(getTypeDetails().getDefaultValue());
            stringBuilder.append(str);
        }
        if (getTypeDetails().getAllowedValues() != null) {
            stringBuilder.append(" Allowed Values: ");
            for (String append : getTypeDetails().getAllowedValues()) {
                stringBuilder.append(append);
                stringBuilder.append("|");
            }
        }
        return stringBuilder.toString();
    }
}
