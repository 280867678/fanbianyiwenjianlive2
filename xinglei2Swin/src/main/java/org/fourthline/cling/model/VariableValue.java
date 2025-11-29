package org.fourthline.cling.model;

import java.util.logging.Logger;
import okio.Utf8;
import org.fourthline.cling.model.types.Datatype;
import org.fourthline.cling.model.types.InvalidValueException;

public class VariableValue {
    private static final Logger log = Logger.getLogger(VariableValue.class.getName());
    private final Datatype datatype;
    private final Object value;

    public VariableValue(Datatype datatype, Object obj) throws InvalidValueException {
        this.datatype = datatype;
        if (obj instanceof String) {
            obj = datatype.valueOf((String) obj);
        }
        this.value = obj;
        if (ModelUtil.ANDROID_RUNTIME == null) {
            if (getDatatype().isValid(getValue()) != null) {
                logInvalidXML(toString());
                return;
            }
            obj = new StringBuilder();
            obj.append("Invalid value for ");
            obj.append(getDatatype());
            obj.append(": ");
            obj.append(getValue());
            throw new InvalidValueException(obj.toString());
        }
    }

    public Datatype getDatatype() {
        return this.datatype;
    }

    public Object getValue() {
        return this.value;
    }

    protected void logInvalidXML(String str) {
        int i = 0;
        while (i < str.length()) {
            int codePointAt = str.codePointAt(i);
            if (!(codePointAt == 9 || codePointAt == 10 || codePointAt == 13 || ((codePointAt >= 32 && codePointAt <= 55295) || ((codePointAt >= 57344 && codePointAt <= Utf8.REPLACEMENT_CODE_POINT) || (codePointAt >= 65536 && codePointAt <= 1114111))))) {
                Logger logger = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Found invalid XML char code: ");
                stringBuilder.append(codePointAt);
                logger.warning(stringBuilder.toString());
            }
            i += Character.charCount(codePointAt);
        }
    }

    public String toString() {
        return getDatatype().getString(getValue());
    }
}
