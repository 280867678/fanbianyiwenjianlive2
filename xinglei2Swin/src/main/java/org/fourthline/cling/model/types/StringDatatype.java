package org.fourthline.cling.model.types;

public class StringDatatype extends AbstractDatatype<String> {
    public String valueOf(String str) throws InvalidValueException {
        return str.equals("") ? null : str;
    }
}
