package org.eclipse.jetty.util;

import java.io.IOException;
import kotlin.UByte;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public abstract class Utf8Appendable {
    private static final byte[] BYTE_TABLE = new byte[]{(byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 1, (byte) 1, (byte) 1, (byte) 1, (byte) 1, (byte) 1, (byte) 1, (byte) 1, (byte) 1, (byte) 1, (byte) 1, (byte) 1, (byte) 1, (byte) 1, (byte) 1, (byte) 1, (byte) 9, (byte) 9, (byte) 9, (byte) 9, (byte) 9, (byte) 9, (byte) 9, (byte) 9, (byte) 9, (byte) 9, (byte) 9, (byte) 9, (byte) 9, (byte) 9, (byte) 9, (byte) 9, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 8, (byte) 8, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 10, (byte) 3, (byte) 3, (byte) 3, (byte) 3, (byte) 3, (byte) 3, (byte) 3, (byte) 3, (byte) 3, (byte) 3, (byte) 3, (byte) 3, (byte) 4, (byte) 3, (byte) 3, (byte) 11, (byte) 6, (byte) 6, (byte) 6, (byte) 5, (byte) 8, (byte) 8, (byte) 8, (byte) 8, (byte) 8, (byte) 8, (byte) 8, (byte) 8, (byte) 8, (byte) 8, (byte) 8};
    protected static final Logger LOG = Log.getLogger(Utf8Appendable.class);
    public static final char REPLACEMENT = '�';
    private static final byte[] TRANS_TABLE = new byte[]{(byte) 0, (byte) 12, (byte) 24, (byte) 36, (byte) 60, (byte) 96, (byte) 84, (byte) 12, (byte) 12, (byte) 12, TarConstants.LF_NORMAL, (byte) 72, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 0, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 0, (byte) 12, (byte) 0, (byte) 12, (byte) 12, (byte) 12, (byte) 24, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 24, (byte) 12, (byte) 24, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 24, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 24, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 24, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 36, (byte) 12, (byte) 36, (byte) 12, (byte) 12, (byte) 12, (byte) 36, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 36, (byte) 12, (byte) 36, (byte) 12, (byte) 12, (byte) 12, (byte) 36, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12, (byte) 12};
    private static final int UTF8_ACCEPT = 0;
    private static final int UTF8_REJECT = 12;
    protected final Appendable _appendable;
    private int _codep;
    protected int _state = 0;

    public static class NotUtf8Exception extends IllegalArgumentException {
        public NotUtf8Exception(String str) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Not valid UTF8! ");
            stringBuilder.append(str);
            super(stringBuilder.toString());
        }
    }

    public abstract int length();

    public Utf8Appendable(Appendable appendable) {
        this._appendable = appendable;
    }

    protected void reset() {
        this._state = 0;
    }

    public void append(byte b) {
        try {
            appendByte(b);
        } catch (byte b2) {
            throw new RuntimeException(b2);
        }
    }

    public void append(byte[] bArr, int i, int i2) {
        i2 += i;
        while (i < i2) {
            try {
                appendByte(bArr[i]);
                i++;
            } catch (byte[] bArr2) {
                throw new RuntimeException(bArr2);
            }
        }
    }

    public boolean append(byte[] bArr, int i, int i2, int i3) {
        i2 += i;
        while (i < i2) {
            try {
                if (length() > i3) {
                    return null;
                }
                appendByte(bArr[i]);
                i++;
            } catch (byte[] bArr2) {
                throw new RuntimeException(bArr2);
            }
        }
        return 1;
    }

    protected void appendByte(byte b) throws IOException {
        if (b <= (byte) 0 || this._state != 0) {
            int i = b & 255;
            byte b2 = BYTE_TABLE[i];
            this._codep = this._state == 0 ? (255 >> b2) & i : (i & 63) | (this._codep << 6);
            byte b3 = TRANS_TABLE[this._state + b2];
            i = 0;
            if (b3 == (byte) 0) {
                this._state = b3;
                b = this._codep;
                if (b < (byte) 0) {
                    this._appendable.append((char) b);
                    return;
                }
                b = Character.toChars(b);
                int length = b.length;
                while (i < length) {
                    this._appendable.append(b[i]);
                    i++;
                }
                return;
            } else if (b3 != (byte) 12) {
                this._state = b3;
                return;
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("byte ");
                stringBuilder.append(TypeUtil.toHexString(b));
                stringBuilder.append(" in state ");
                stringBuilder.append(this._state / (byte) 12);
                b = stringBuilder.toString();
                this._codep = 0;
                this._state = 0;
                this._appendable.append('�');
                throw new NotUtf8Exception(b);
            }
        }
        this._appendable.append((char) (b & UByte.MAX_VALUE));
    }

    public boolean isUtf8SequenceComplete() {
        return this._state == 0;
    }

    protected void checkState() {
        if (!isUtf8SequenceComplete()) {
            this._codep = 0;
            this._state = 0;
            try {
                this._appendable.append('�');
                throw new NotUtf8Exception("incomplete UTF8 sequence");
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }

    public String toReplacedString() {
        if (!isUtf8SequenceComplete()) {
            this._codep = 0;
            this._state = 0;
            try {
                this._appendable.append('�');
                Throwable notUtf8Exception = new NotUtf8Exception("incomplete UTF8 sequence");
                LOG.warn(notUtf8Exception.toString(), new Object[0]);
                LOG.debug(notUtf8Exception);
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
        return this._appendable.toString();
    }
}
