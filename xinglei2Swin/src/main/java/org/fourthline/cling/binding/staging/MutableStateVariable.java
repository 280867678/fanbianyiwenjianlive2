package org.fourthline.cling.binding.staging;

import java.util.List;
import org.fourthline.cling.model.meta.StateVariable;
import org.fourthline.cling.model.meta.StateVariableAllowedValueRange;
import org.fourthline.cling.model.meta.StateVariableEventDetails;
import org.fourthline.cling.model.meta.StateVariableTypeDetails;
import org.fourthline.cling.model.types.Datatype;

public class MutableStateVariable {
    public MutableAllowedValueRange allowedValueRange;
    public List<String> allowedValues;
    public Datatype dataType;
    public String defaultValue;
    public StateVariableEventDetails eventDetails;
    public String name;

    public StateVariable build() {
        String[] strArr;
        MutableAllowedValueRange mutableAllowedValueRange;
        String str = this.name;
        Datatype datatype = this.dataType;
        String str2 = this.defaultValue;
        List list = this.allowedValues;
        StateVariableAllowedValueRange stateVariableAllowedValueRange = null;
        if (list != null) {
            if (list.size() != 0) {
                list = this.allowedValues;
                strArr = (String[]) list.toArray(new String[list.size()]);
                mutableAllowedValueRange = this.allowedValueRange;
                if (mutableAllowedValueRange == null) {
                    StateVariableAllowedValueRange stateVariableAllowedValueRange2 = new StateVariableAllowedValueRange(mutableAllowedValueRange.minimum.longValue(), this.allowedValueRange.maximum.longValue(), this.allowedValueRange.step.longValue());
                }
                return new StateVariable(str, new StateVariableTypeDetails(datatype, str2, strArr, stateVariableAllowedValueRange), this.eventDetails);
            }
        }
        strArr = null;
        mutableAllowedValueRange = this.allowedValueRange;
        if (mutableAllowedValueRange == null) {
            StateVariableAllowedValueRange stateVariableAllowedValueRange22 = new StateVariableAllowedValueRange(mutableAllowedValueRange.minimum.longValue(), this.allowedValueRange.maximum.longValue(), this.allowedValueRange.step.longValue());
        }
        return new StateVariable(str, new StateVariableTypeDetails(datatype, str2, strArr, stateVariableAllowedValueRange), this.eventDetails);
    }
}
