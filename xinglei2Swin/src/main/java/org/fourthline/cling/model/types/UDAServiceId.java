package org.fourthline.cling.model.types;

import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UDAServiceId extends ServiceId {
    public static final String BROKEN_DEFAULT_NAMESPACE = "schemas-upnp-org";
    public static final Pattern BROKEN_PATTERN = Pattern.compile("urn:schemas-upnp-org:service:([a-zA-Z_0-9\\-:\\.]{1,64})");
    public static final String DEFAULT_NAMESPACE = "upnp-org";
    public static final Pattern PATTERN = Pattern.compile("urn:upnp-org:serviceId:([a-zA-Z_0-9\\-:\\.]{1,64})");
    private static Logger log = Logger.getLogger(UDAServiceId.class.getName());

    public UDAServiceId(String str) {
        super(DEFAULT_NAMESPACE, str);
    }

    public static UDAServiceId valueOf(String str) throws InvalidValueException {
        Matcher matcher = PATTERN.matcher(str);
        if (matcher.matches() && matcher.groupCount() >= 1) {
            return new UDAServiceId(matcher.group(1));
        }
        matcher = BROKEN_PATTERN.matcher(str);
        if (matcher.matches() && matcher.groupCount() >= 1) {
            return new UDAServiceId(matcher.group(1));
        }
        matcher = Pattern.compile("urn:upnp-orgerviceId:urnchemas-upnp-orgervice:([a-zA-Z_0-9\\-:\\.]{1,64})").matcher(str);
        if (matcher.matches()) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("UPnP specification violation, recovering from Eyecon garbage: ");
            stringBuilder.append(str);
            logger.warning(stringBuilder.toString());
            return new UDAServiceId(matcher.group(1));
        }
        StringBuilder stringBuilder2;
        if (!("ContentDirectory".equals(str) || "ConnectionManager".equals(str) || "RenderingControl".equals(str))) {
            if (!"AVTransport".equals(str)) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Can't parse UDA service ID string (upnp-org/id): ");
                stringBuilder2.append(str);
                throw new InvalidValueException(stringBuilder2.toString());
            }
        }
        Logger logger2 = log;
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append("UPnP specification violation, fixing broken Service ID: ");
        stringBuilder2.append(str);
        logger2.warning(stringBuilder2.toString());
        return new UDAServiceId(str);
    }
}
