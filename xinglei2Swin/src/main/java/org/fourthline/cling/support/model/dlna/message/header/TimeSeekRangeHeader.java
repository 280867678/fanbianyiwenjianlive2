package org.fourthline.cling.support.model.dlna.message.header;

import com.slzhibo.library.utils.ConstantUtils;
import org.fourthline.cling.model.message.header.InvalidHeaderException;
import org.fourthline.cling.model.types.BytesRange;
import org.fourthline.cling.support.model.dlna.types.NormalPlayTimeRange;
import org.fourthline.cling.support.model.dlna.types.TimeSeekRangeType;

public class TimeSeekRangeHeader extends DLNAHeader<TimeSeekRangeType> {
    public TimeSeekRangeHeader(TimeSeekRangeType timeSeekRangeType) {
        setValue(timeSeekRangeType);
    }

    public void setString(String str) throws InvalidHeaderException {
        String str2 = "Invalid TimeSeekRange header value: ";
        if (str.length() != 0) {
            String[] split = str.split(ConstantUtils.PLACEHOLDER_STR_ONE);
            if (split.length > 0) {
                try {
                    TimeSeekRangeType timeSeekRangeType = new TimeSeekRangeType(NormalPlayTimeRange.valueOf(split[0]));
                    if (split.length > 1) {
                        timeSeekRangeType.setBytesRange(BytesRange.valueOf(split[1]));
                    }
                    setValue(timeSeekRangeType);
                    return;
                } catch (RuntimeException e) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(str2);
                    stringBuilder.append(str);
                    stringBuilder.append("; ");
                    stringBuilder.append(e.getMessage());
                    throw new InvalidHeaderException(stringBuilder.toString());
                }
            }
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str2);
        stringBuilder2.append(str);
        throw new InvalidHeaderException(stringBuilder2.toString());
    }

    public String getString() {
        TimeSeekRangeType timeSeekRangeType = (TimeSeekRangeType) getValue();
        String string = timeSeekRangeType.getNormalPlayTimeRange().getString();
        if (timeSeekRangeType.getBytesRange() == null) {
            return string;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuilder.append(timeSeekRangeType.getBytesRange().getString(true));
        return stringBuilder.toString();
    }
}
