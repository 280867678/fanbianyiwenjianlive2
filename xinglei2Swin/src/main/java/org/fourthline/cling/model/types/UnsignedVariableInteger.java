package org.fourthline.cling.model.types;

import java.util.logging.Logger;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.cli.HelpFormatter;
import org.bouncycastle.asn1.cmc.BodyPartID;

public abstract class UnsignedVariableInteger {
    private static final Logger log = Logger.getLogger(UnsignedVariableInteger.class.getName());
    protected long value;

    public enum Bits {
        EIGHT(255),
        SIXTEEN(WebSocketProtocol.PAYLOAD_SHORT_MAX),
        TWENTYFOUR(16777215),
        THIRTYTWO(BodyPartID.bodyIdMax);
        
        private long maxValue;

        private Bits(long j) {
            this.maxValue = j;
        }

        public long getMaxValue() {
            return this.maxValue;
        }
    }

    public abstract Bits getBits();

    public int getMinValue() {
        return 0;
    }

    protected UnsignedVariableInteger() {
    }

    public UnsignedVariableInteger(long j) throws NumberFormatException {
        setValue(j);
    }

    public UnsignedVariableInteger(String str) throws NumberFormatException {
        if (str.startsWith(HelpFormatter.DEFAULT_OPT_PREFIX)) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid negative integer value '");
            stringBuilder.append(str);
            stringBuilder.append("', assuming value 0!");
            logger.warning(stringBuilder.toString());
            str = "0";
        }
        setValue(Long.parseLong(str.trim()));
    }

    protected UnsignedVariableInteger setValue(long j) {
        isInRange(j);
        this.value = j;
        return this;
    }

    public Long getValue() {
        return Long.valueOf(this.value);
    }

    public void isInRange(long j) throws NumberFormatException {
        if (j < ((long) getMinValue()) || j > getBits().getMaxValue()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Value must be between ");
            stringBuilder.append(getMinValue());
            stringBuilder.append(" and ");
            stringBuilder.append(getBits().getMaxValue());
            stringBuilder.append(": ");
            stringBuilder.append(j);
            throw new NumberFormatException(stringBuilder.toString());
        }
    }

    public UnsignedVariableInteger increment(boolean z) {
        long j = 1;
        if (this.value + 1 > getBits().getMaxValue()) {
            if (!z) {
                j = 0;
            }
            this.value = j;
        } else {
            this.value++;
        }
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (getClass() == obj.getClass()) {
                return this.value == ((UnsignedVariableInteger) obj).value;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.value;
        return (int) (j ^ (j >>> 32));
    }

    public String toString() {
        return Long.toString(this.value);
    }
}
