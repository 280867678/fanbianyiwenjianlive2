package org.fourthline.cling.model.types;

public class CustomDatatype extends AbstractDatatype<String> {
    private String name;

    public CustomDatatype(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public String valueOf(String str) throws InvalidValueException {
        return str.equals("") ? null : str;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        stringBuilder.append(CustomDatatype.class.getSimpleName());
        stringBuilder.append(") '");
        stringBuilder.append(getName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}
