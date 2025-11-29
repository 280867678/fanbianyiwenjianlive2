package org.fourthline.cling.model.meta;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;
import org.fourthline.cling.model.Validatable;
import org.fourthline.cling.model.ValidationError;
import org.fourthline.cling.model.types.Datatype;
import org.fourthline.cling.model.types.Datatype.Builtin;

public class StateVariableTypeDetails implements Validatable {
    private static final Logger log = Logger.getLogger(StateVariableTypeDetails.class.getName());
    private final StateVariableAllowedValueRange allowedValueRange;
    private final String[] allowedValues;
    private final Datatype datatype;
    private final String defaultValue;

    public StateVariableTypeDetails(Datatype datatype) {
        this(datatype, null, null, null);
    }

    public StateVariableTypeDetails(Datatype datatype, String str) {
        this(datatype, str, null, null);
    }

    public StateVariableTypeDetails(Datatype datatype, String str, String[] strArr, StateVariableAllowedValueRange stateVariableAllowedValueRange) {
        this.datatype = datatype;
        this.defaultValue = str;
        this.allowedValues = strArr;
        this.allowedValueRange = stateVariableAllowedValueRange;
    }

    public Datatype getDatatype() {
        return this.datatype;
    }

    public String getDefaultValue() {
        return this.defaultValue;
    }

    public String[] getAllowedValues() {
        if (foundDefaultInAllowedValues(this.defaultValue, this.allowedValues)) {
            return this.allowedValues;
        }
        List arrayList = new ArrayList(Arrays.asList(this.allowedValues));
        arrayList.add(getDefaultValue());
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public StateVariableAllowedValueRange getAllowedValueRange() {
        return this.allowedValueRange;
    }

    protected boolean foundDefaultInAllowedValues(String str, String[] strArr) {
        if (str != null) {
            if (strArr != null) {
                for (String equals : strArr) {
                    if (equals.equals(str)) {
                        return true;
                    }
                }
                return false;
            }
        }
        return true;
    }

    public List<ValidationError> validate() {
        Class cls = StateVariableTypeDetails.class;
        List<ValidationError> arrayList = new ArrayList();
        if (getDatatype() == null) {
            arrayList.add(new ValidationError(cls, "datatype", "Service state variable has no datatype"));
        }
        if (getAllowedValues() != null) {
            String str = "allowedValues";
            if (getAllowedValueRange() != null) {
                arrayList.add(new ValidationError(cls, str, "Allowed value list of state variable can not also be restricted with allowed value range"));
            }
            if (!Builtin.STRING.equals(getDatatype().getBuiltin())) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Allowed value list of state variable only available for string datatype, not: ");
                stringBuilder.append(getDatatype());
                arrayList.add(new ValidationError(cls, str, stringBuilder.toString()));
            }
            for (String str2 : getAllowedValues()) {
                if (str2.length() > 31) {
                    Logger logger = log;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("UPnP specification violation, allowed value string must be less than 32 chars: ");
                    stringBuilder2.append(str2);
                    logger.warning(stringBuilder2.toString());
                }
            }
            if (!foundDefaultInAllowedValues(this.defaultValue, this.allowedValues)) {
                Logger logger2 = log;
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("UPnP specification violation, allowed string values don't contain default value: ");
                stringBuilder3.append(this.defaultValue);
                logger2.warning(stringBuilder3.toString());
            }
        }
        if (getAllowedValueRange() != null) {
            arrayList.addAll(getAllowedValueRange().validate());
        }
        return arrayList;
    }
}
