package org.fourthline.cling.model.types;

public class CharacterDatatype extends AbstractDatatype<Character> {
    public boolean isHandlingJavaType(Class cls) {
        if (cls != Character.TYPE) {
            if (Character.class.isAssignableFrom(cls) == null) {
                return null;
            }
        }
        return true;
    }

    public Character valueOf(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        return Character.valueOf(str.charAt(0));
    }
}
