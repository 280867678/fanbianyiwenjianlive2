package org.fourthline.cling.support.lastchange;

import java.net.URI;
import java.util.Map.Entry;
import java.util.logging.Logger;
import org.fourthline.cling.model.types.Datatype;
import org.fourthline.cling.model.types.Datatype.Builtin;
import org.fourthline.cling.model.types.InvalidValueException;
import org.seamless.util.Exceptions;

public class EventedValueURI extends EventedValue<URI> {
    private static final Logger log = Logger.getLogger(EventedValueURI.class.getName());

    public EventedValueURI(URI uri) {
        super((Object) uri);
    }

    public EventedValueURI(Entry<String, String>[] entryArr) {
        super((Entry[]) entryArr);
    }

    protected URI valueOf(String str) throws InvalidValueException {
        try {
            return (URI) super.valueOf(str);
        } catch (Throwable e) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ignoring invalid URI in evented value '");
            stringBuilder.append(str);
            stringBuilder.append("': ");
            stringBuilder.append(Exceptions.unwrap(e));
            logger.info(stringBuilder.toString());
            return null;
        }
    }

    protected Datatype getDatatype() {
        return Builtin.URI.getDatatype();
    }
}
