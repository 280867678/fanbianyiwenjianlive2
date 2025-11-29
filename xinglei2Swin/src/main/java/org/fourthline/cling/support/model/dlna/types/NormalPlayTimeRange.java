package org.fourthline.cling.support.model.dlna.types;

import org.apache.commons.cli.HelpFormatter;
import org.fourthline.cling.model.types.InvalidValueException;

public class NormalPlayTimeRange {
    public static final String PREFIX = "npt=";
    private NormalPlayTime timeDuration;
    private NormalPlayTime timeEnd;
    private NormalPlayTime timeStart;

    public NormalPlayTimeRange(long j, long j2) {
        this.timeStart = new NormalPlayTime(j);
        this.timeEnd = new NormalPlayTime(j2);
    }

    public NormalPlayTimeRange(NormalPlayTime normalPlayTime, NormalPlayTime normalPlayTime2) {
        this.timeStart = normalPlayTime;
        this.timeEnd = normalPlayTime2;
    }

    public NormalPlayTimeRange(NormalPlayTime normalPlayTime, NormalPlayTime normalPlayTime2, NormalPlayTime normalPlayTime3) {
        this.timeStart = normalPlayTime;
        this.timeEnd = normalPlayTime2;
        this.timeDuration = normalPlayTime3;
    }

    public NormalPlayTime getTimeStart() {
        return this.timeStart;
    }

    public NormalPlayTime getTimeEnd() {
        return this.timeEnd;
    }

    public NormalPlayTime getTimeDuration() {
        return this.timeDuration;
    }

    public String getString() {
        return getString(true);
    }

    public String getString(boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append(this.timeStart.getString());
        stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        String stringBuilder2 = stringBuilder.toString();
        if (this.timeEnd != null) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(this.timeEnd.getString());
            stringBuilder2 = stringBuilder3.toString();
        }
        if (!z) {
            return stringBuilder2;
        }
        z = new StringBuilder();
        z.append(stringBuilder2);
        z.append("/");
        NormalPlayTime normalPlayTime = this.timeDuration;
        z.append(normalPlayTime != null ? normalPlayTime.getString() : "*");
        return z.toString();
    }

    public static NormalPlayTimeRange valueOf(String str) throws InvalidValueException {
        return valueOf(str, false);
    }

    public static NormalPlayTimeRange valueOf(String str, boolean z) throws InvalidValueException {
        if (str.startsWith(PREFIX)) {
            NormalPlayTime valueOf;
            String[] split = str.substring(4).split("[-/]");
            int length = split.length;
            NormalPlayTime normalPlayTime = null;
            if (length != 1) {
                if (length != 2) {
                    if (length == 3) {
                        if (!(split[2].length() == 0 || split[2].equals("*"))) {
                            valueOf = NormalPlayTime.valueOf(split[2]);
                            if (split[1].length() != 0) {
                                normalPlayTime = NormalPlayTime.valueOf(split[1]);
                            }
                        }
                    }
                }
                valueOf = null;
                if (split[1].length() != 0) {
                    normalPlayTime = NormalPlayTime.valueOf(split[1]);
                }
            } else {
                valueOf = null;
            }
            if (split[0].length() != 0 && (!z || (z && split.length > true))) {
                return new NormalPlayTimeRange(NormalPlayTime.valueOf(split[0]), normalPlayTime, valueOf);
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Can't parse NormalPlayTimeRange: ");
        stringBuilder.append(str);
        throw new InvalidValueException(stringBuilder.toString());
    }
}
