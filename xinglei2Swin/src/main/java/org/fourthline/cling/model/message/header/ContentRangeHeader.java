package org.fourthline.cling.model.message.header;

import org.fourthline.cling.model.types.BytesRange;

public class ContentRangeHeader extends UpnpHeader<BytesRange> {
    public static final String PREFIX = "bytes ";

    public ContentRangeHeader(BytesRange bytesRange) {
        setValue(bytesRange);
    }

    public ContentRangeHeader(String str) {
        setString(str);
    }

    public void setString(String str) throws InvalidHeaderException {
        try {
            setValue(BytesRange.valueOf(str, PREFIX));
        } catch (String str2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid Range Header: ");
            stringBuilder.append(str2.getMessage());
            throw new InvalidHeaderException(stringBuilder.toString());
        }
    }

    public String getString() {
        return ((BytesRange) getValue()).getString(true, PREFIX);
    }
}
