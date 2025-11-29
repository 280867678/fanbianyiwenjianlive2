package org.fourthline.cling.model.types;

import java.net.URI;

public class URIDatatype extends AbstractDatatype<URI> {
    public URI valueOf(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        try {
            return new URI(str);
        } catch (String str2) {
            throw new InvalidValueException(str2.getMessage(), str2);
        }
    }
}
