package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.EOFException;
import java.io.IOException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* loaded from: classes3.dex */
public final class ooOOO0Oo extends oO0O0Oo0 {
    public final BufferedSource OooOO0O;
    public final Buffer OooOO0o;
    public long OooOOO;
    public int OooOOO0 = 0;
    public int OooOOOO;
    @Nullable
    public String OooOOOo;
    public static final ByteString OooOOo0 = ByteString.encodeUtf8("'\\");
    public static final ByteString OooOOo = ByteString.encodeUtf8("\"\\");
    public static final ByteString OooOOoo = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");
    public static final ByteString OooOo00 = ByteString.encodeUtf8("\n\r");
    public static final ByteString OooOo0 = ByteString.encodeUtf8("*/");

    public ooOOO0Oo(BufferedSource bufferedSource) {
        if (bufferedSource != null) {
            this.OooOO0O = bufferedSource;
            this.OooOO0o = bufferedSource.buffer();
            OooOOo(6);
            return;
        }
        throw new NullPointerException("source == null");
    }

    @Override // com.google.android.exoplayer2.util.oO0O0Oo0
    public void OooO0O0() throws IOException {
        int i = this.OooOOO0;
        if (i == 0) {
            i = OooOoO0();
        }
        if (i == 3) {
            OooOOo(1);
            this.OooO0oO[this.OooO0Oo - 1] = 0;
            this.OooOOO0 = 0;
            return;
        }
        throw new oO0O0O0o("Expected BEGIN_ARRAY but was " + OooOOo0() + " at path " + getPath());
    }

    @Override // com.google.android.exoplayer2.util.oO0O0Oo0
    public void OooO0OO() throws IOException {
        int i = this.OooOOO0;
        if (i == 0) {
            i = OooOoO0();
        }
        if (i == 1) {
            OooOOo(3);
            this.OooOOO0 = 0;
            return;
        }
        throw new oO0O0O0o("Expected BEGIN_OBJECT but was " + OooOOo0() + " at path " + getPath());
    }

    @Override // com.google.android.exoplayer2.util.oO0O0Oo0
    public void OooO0Oo() throws IOException {
        int i = this.OooOOO0;
        if (i == 0) {
            i = OooOoO0();
        }
        if (i == 4) {
            int i2 = this.OooO0Oo - 1;
            this.OooO0Oo = i2;
            int[] iArr = this.OooO0oO;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
            this.OooOOO0 = 0;
            return;
        }
        throw new oO0O0O0o("Expected END_ARRAY but was " + OooOOo0() + " at path " + getPath());
    }

    @Override // com.google.android.exoplayer2.util.oO0O0Oo0
    public void OooO0o0() throws IOException {
        int i = this.OooOOO0;
        if (i == 0) {
            i = OooOoO0();
        }
        if (i == 2) {
            int i2 = this.OooO0Oo - 1;
            this.OooO0Oo = i2;
            this.OooO0o[i2] = null;
            int[] iArr = this.OooO0oO;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
            this.OooOOO0 = 0;
            return;
        }
        throw new oO0O0O0o("Expected END_OBJECT but was " + OooOOo0() + " at path " + getPath());
    }

    @Override // com.google.android.exoplayer2.util.oO0O0Oo0
    public boolean OooO0oo() throws IOException {
        int i = this.OooOOO0;
        if (i == 0) {
            i = OooOoO0();
        }
        return (i == 2 || i == 4 || i == 18) ? false : true;
    }

    @Override // com.google.android.exoplayer2.util.oO0O0Oo0
    public boolean OooOO0() throws IOException {
        int i = this.OooOOO0;
        if (i == 0) {
            i = OooOoO0();
        }
        if (i == 5) {
            this.OooOOO0 = 0;
            int[] iArr = this.OooO0oO;
            int i2 = this.OooO0Oo - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        } else if (i == 6) {
            this.OooOOO0 = 0;
            int[] iArr2 = this.OooO0oO;
            int i3 = this.OooO0Oo - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        } else {
            throw new oO0O0O0o("Expected a boolean but was " + OooOOo0() + " at path " + getPath());
        }
    }

    @Override // com.google.android.exoplayer2.util.oO0O0Oo0
    public double OooOO0o() throws IOException {
        int i = this.OooOOO0;
        if (i == 0) {
            i = OooOoO0();
        }
        if (i == 16) {
            this.OooOOO0 = 0;
            int[] iArr = this.OooO0oO;
            int i2 = this.OooO0Oo - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.OooOOO;
        }
        if (i == 17) {
            this.OooOOOo = this.OooOO0o.readUtf8(this.OooOOOO);
        } else if (i == 9) {
            this.OooOOOo = OooOoo(OooOOo);
        } else if (i == 8) {
            this.OooOOOo = OooOoo(OooOOo0);
        } else if (i == 10) {
            this.OooOOOo = OooOooO();
        } else if (i != 11) {
            throw new oO0O0O0o("Expected a double but was " + OooOOo0() + " at path " + getPath());
        }
        this.OooOOO0 = 11;
        try {
            double parseDouble = Double.parseDouble(this.OooOOOo);
            if (this.OooO0oo || (!Double.isNaN(parseDouble) && !Double.isInfinite(parseDouble))) {
                this.OooOOOo = null;
                this.OooOOO0 = 0;
                int[] iArr2 = this.OooO0oO;
                int i3 = this.OooO0Oo - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return parseDouble;
            }
            throw new oOo0oooO("JSON forbids NaN and infinities: " + parseDouble + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new oO0O0O0o("Expected a double but was " + this.OooOOOo + " at path " + getPath());
        }
    }

    @Override // com.google.android.exoplayer2.util.oO0O0Oo0
    public String OooOOO() throws IOException {
        String str;
        int i = this.OooOOO0;
        if (i == 0) {
            i = OooOoO0();
        }
        if (i == 14) {
            str = OooOooO();
        } else if (i == 13) {
            str = OooOoo(OooOOo);
        } else if (i == 12) {
            str = OooOoo(OooOOo0);
        } else if (i == 15) {
            str = this.OooOOOo;
        } else {
            throw new oO0O0O0o("Expected a name but was " + OooOOo0() + " at path " + getPath());
        }
        this.OooOOO0 = 0;
        this.OooO0o[this.OooO0Oo - 1] = str;
        return str;
    }

    @Override // com.google.android.exoplayer2.util.oO0O0Oo0
    public int OooOOO0() throws IOException {
        String str;
        int i = this.OooOOO0;
        if (i == 0) {
            i = OooOoO0();
        }
        if (i == 16) {
            long j = this.OooOOO;
            int i2 = (int) j;
            if (j == i2) {
                this.OooOOO0 = 0;
                int[] iArr = this.OooO0oO;
                int i3 = this.OooO0Oo - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new oO0O0O0o("Expected an int but was " + this.OooOOO + " at path " + getPath());
        }
        if (i == 17) {
            this.OooOOOo = this.OooOO0o.readUtf8(this.OooOOOO);
        } else if (i == 9 || i == 8) {
            if (i == 9) {
                str = OooOoo(OooOOo);
            } else {
                str = OooOoo(OooOOo0);
            }
            this.OooOOOo = str;
            try {
                int parseInt = Integer.parseInt(str);
                this.OooOOO0 = 0;
                int[] iArr2 = this.OooO0oO;
                int i4 = this.OooO0Oo - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else if (i != 11) {
            throw new oO0O0O0o("Expected an int but was " + OooOOo0() + " at path " + getPath());
        }
        this.OooOOO0 = 11;
        try {
            double parseDouble = Double.parseDouble(this.OooOOOo);
            int i5 = (int) parseDouble;
            if (i5 == parseDouble) {
                this.OooOOOo = null;
                this.OooOOO0 = 0;
                int[] iArr3 = this.OooO0oO;
                int i6 = this.OooO0Oo - 1;
                iArr3[i6] = iArr3[i6] + 1;
                return i5;
            }
            throw new oO0O0O0o("Expected an int but was " + this.OooOOOo + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new oO0O0O0o("Expected an int but was " + this.OooOOOo + " at path " + getPath());
        }
    }

    @Override // com.google.android.exoplayer2.util.oO0O0Oo0
    public String OooOOOO() throws IOException {
        String str;
        int i = this.OooOOO0;
        if (i == 0) {
            i = OooOoO0();
        }
        if (i == 10) {
            str = OooOooO();
        } else if (i == 9) {
            str = OooOoo(OooOOo);
        } else if (i == 8) {
            str = OooOoo(OooOOo0);
        } else if (i == 11) {
            str = this.OooOOOo;
            this.OooOOOo = null;
        } else if (i == 16) {
            str = Long.toString(this.OooOOO);
        } else if (i == 17) {
            str = this.OooOO0o.readUtf8(this.OooOOOO);
        } else {
            throw new oO0O0O0o("Expected a string but was " + OooOOo0() + " at path " + getPath());
        }
        this.OooOOO0 = 0;
        int[] iArr = this.OooO0oO;
        int i2 = this.OooO0Oo - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    @Override // com.google.android.exoplayer2.util.oO0O0Oo0
    public oO0O0Oo0.OooO0O0 OooOOo0() throws IOException {
        int i = this.OooOOO0;
        if (i == 0) {
            i = OooOoO0();
        }
        switch (i) {
            case 1:
                return oO0O0Oo0.OooO0O0.BEGIN_OBJECT;
            case 2:
                return oO0O0Oo0.OooO0O0.END_OBJECT;
            case 3:
                return oO0O0Oo0.OooO0O0.BEGIN_ARRAY;
            case 4:
                return oO0O0Oo0.OooO0O0.END_ARRAY;
            case 5:
            case 6:
                return oO0O0Oo0.OooO0O0.BOOLEAN;
            case 7:
                return oO0O0Oo0.OooO0O0.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return oO0O0Oo0.OooO0O0.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return oO0O0Oo0.OooO0O0.NAME;
            case 16:
            case 17:
                return oO0O0Oo0.OooO0O0.NUMBER;
            case 18:
                return oO0O0Oo0.OooO0O0.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // com.google.android.exoplayer2.util.oO0O0Oo0
    public int OooOOoo(oO0O0Oo0.OooO00o oooO00o) throws IOException {
        int i = this.OooOOO0;
        if (i == 0) {
            i = OooOoO0();
        }
        if (i < 12 || i > 15) {
            return -1;
        }
        if (i == 15) {
            return OooOoO(this.OooOOOo, oooO00o);
        }
        int select = this.OooOO0O.select(oooO00o.OooO0O0);
        if (select != -1) {
            this.OooOOO0 = 0;
            this.OooO0o[this.OooO0Oo - 1] = oooO00o.OooO00o[select];
            return select;
        }
        String str = this.OooO0o[this.OooO0Oo - 1];
        String OooOOO = OooOOO();
        int OooOoO = OooOoO(OooOOO, oooO00o);
        if (OooOoO == -1) {
            this.OooOOO0 = 15;
            this.OooOOOo = OooOOO;
            this.OooO0o[this.OooO0Oo - 1] = str;
        }
        return OooOoO;
    }

    public final void OooOo() throws IOException {
        if (!this.OooO0oo) {
            OooOo0o("Use JsonReader.setLenient(true) to accept malformed JSON");
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.util.oO0O0Oo0
    public void OooOo0() throws IOException {
        if (!this.OooO) {
            int i = 0;
            do {
                int i2 = this.OooOOO0;
                if (i2 == 0) {
                    i2 = OooOoO0();
                }
                if (i2 == 3) {
                    OooOOo(1);
                } else if (i2 == 1) {
                    OooOOo(3);
                } else {
                    if (i2 == 4) {
                        i--;
                        if (i >= 0) {
                            this.OooO0Oo--;
                        } else {
                            throw new oO0O0O0o("Expected a value but was " + OooOOo0() + " at path " + getPath());
                        }
                    } else if (i2 == 2) {
                        i--;
                        if (i >= 0) {
                            this.OooO0Oo--;
                        } else {
                            throw new oO0O0O0o("Expected a value but was " + OooOOo0() + " at path " + getPath());
                        }
                    } else if (i2 == 14 || i2 == 10) {
                        Oooo0OO();
                    } else if (i2 == 9 || i2 == 13) {
                        Oooo00o(OooOOo);
                    } else if (i2 == 8 || i2 == 12) {
                        Oooo00o(OooOOo0);
                    } else if (i2 == 17) {
                        this.OooOO0o.skip(this.OooOOOO);
                    } else if (i2 == 18) {
                        throw new oO0O0O0o("Expected a value but was " + OooOOo0() + " at path " + getPath());
                    }
                    this.OooOOO0 = 0;
                }
                i++;
                this.OooOOO0 = 0;
            } while (i != 0);
            int[] iArr = this.OooO0oO;
            int i3 = this.OooO0Oo;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
            this.OooO0o[i3 - 1] = "null";
            return;
        }
        throw new oO0O0O0o("Cannot skip unexpected " + OooOOo0() + " at " + getPath());
    }

    @Override // com.google.android.exoplayer2.util.oO0O0Oo0
    public void OooOo00() throws IOException {
        if (!this.OooO) {
            int i = this.OooOOO0;
            if (i == 0) {
                i = OooOoO0();
            }
            if (i == 14) {
                Oooo0OO();
            } else if (i == 13) {
                Oooo00o(OooOOo);
            } else if (i == 12) {
                Oooo00o(OooOOo0);
            } else if (i != 15) {
                throw new oO0O0O0o("Expected a name but was " + OooOOo0() + " at path " + getPath());
            }
            this.OooOOO0 = 0;
            this.OooO0o[this.OooO0Oo - 1] = "null";
            return;
        }
        throw new oO0O0O0o("Cannot skip unexpected " + OooOOo0() + " at " + getPath());
    }

    public final int OooOoO(String str, oO0O0Oo0.OooO00o oooO00o) {
        int length = oooO00o.OooO00o.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(oooO00o.OooO00o[i])) {
                this.OooOOO0 = 0;
                this.OooO0o[this.OooO0Oo - 1] = str;
                return i;
            }
        }
        return -1;
    }

    public final int OooOoO0() throws IOException {
        int[] iArr = this.OooO0o0;
        int i = this.OooO0Oo;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int OooOoo0 = OooOoo0(true);
            this.OooOO0o.readByte();
            if (OooOoo0 != 44) {
                if (OooOoo0 == 59) {
                    OooOo();
                } else if (OooOoo0 == 93) {
                    this.OooOOO0 = 4;
                    return 4;
                } else {
                    OooOo0o("Unterminated array");
                    throw null;
                }
            }
        } else if (i2 == 3 || i2 == 5) {
            this.OooO0o0[this.OooO0Oo - 1] = 4;
            if (i2 == 5) {
                int OooOoo02 = OooOoo0(true);
                this.OooOO0o.readByte();
                if (OooOoo02 != 44) {
                    if (OooOoo02 == 59) {
                        OooOo();
                    } else if (OooOoo02 == 125) {
                        this.OooOOO0 = 2;
                        return 2;
                    } else {
                        OooOo0o("Unterminated object");
                        throw null;
                    }
                }
            }
            int OooOoo03 = OooOoo0(true);
            if (OooOoo03 == 34) {
                this.OooOO0o.readByte();
                this.OooOOO0 = 13;
                return 13;
            } else if (OooOoo03 == 39) {
                this.OooOO0o.readByte();
                OooOo();
                this.OooOOO0 = 12;
                return 12;
            } else if (OooOoo03 != 125) {
                OooOo();
                if (OooOoOO((char) OooOoo03)) {
                    this.OooOOO0 = 14;
                    return 14;
                }
                OooOo0o("Expected name");
                throw null;
            } else if (i2 != 5) {
                this.OooOO0o.readByte();
                this.OooOOO0 = 2;
                return 2;
            } else {
                OooOo0o("Expected name");
                throw null;
            }
        } else if (i2 == 4) {
            iArr[i - 1] = 5;
            int OooOoo04 = OooOoo0(true);
            this.OooOO0o.readByte();
            if (OooOoo04 != 58) {
                if (OooOoo04 == 61) {
                    OooOo();
                    if (this.OooOO0O.request(1L) && this.OooOO0o.getByte(0L) == 62) {
                        this.OooOO0o.readByte();
                    }
                } else {
                    OooOo0o("Expected ':'");
                    throw null;
                }
            }
        } else if (i2 == 6) {
            iArr[i - 1] = 7;
        } else if (i2 == 7) {
            if (OooOoo0(false) == -1) {
                this.OooOOO0 = 18;
                return 18;
            }
            OooOo();
        } else if (i2 == 8) {
            throw new IllegalStateException("JsonReader is closed");
        }
        int OooOoo05 = OooOoo0(true);
        if (OooOoo05 == 34) {
            this.OooOO0o.readByte();
            this.OooOOO0 = 9;
            return 9;
        } else if (OooOoo05 != 39) {
            if (!(OooOoo05 == 44 || OooOoo05 == 59)) {
                if (OooOoo05 == 91) {
                    this.OooOO0o.readByte();
                    this.OooOOO0 = 3;
                    return 3;
                } else if (OooOoo05 != 93) {
                    if (OooOoo05 != 123) {
                        int OooOooo = OooOooo();
                        if (OooOooo != 0) {
                            return OooOooo;
                        }
                        int Oooo000 = Oooo000();
                        if (Oooo000 != 0) {
                            return Oooo000;
                        }
                        if (OooOoOO(this.OooOO0o.getByte(0L))) {
                            OooOo();
                            this.OooOOO0 = 10;
                            return 10;
                        }
                        OooOo0o("Expected value");
                        throw null;
                    }
                    this.OooOO0o.readByte();
                    this.OooOOO0 = 1;
                    return 1;
                } else if (i2 == 1) {
                    this.OooOO0o.readByte();
                    this.OooOOO0 = 4;
                    return 4;
                }
            }
            if (i2 == 1 || i2 == 2) {
                OooOo();
                this.OooOOO0 = 7;
                return 7;
            }
            OooOo0o("Unexpected value");
            throw null;
        } else {
            OooOo();
            this.OooOO0o.readByte();
            this.OooOOO0 = 8;
            return 8;
        }
    }

    public final boolean OooOoOO(int i) throws IOException {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (!(i == 47 || i == 61)) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        OooOo();
        return false;
    }

    public final String OooOoo(ByteString byteString) throws IOException {
        StringBuilder sb = null;
        while (true) {
            long indexOfElement = this.OooOO0O.indexOfElement(byteString);
            if (indexOfElement == -1) {
                OooOo0o("Unterminated string");
                throw null;
            } else if (this.OooOO0o.getByte(indexOfElement) == 92) {
                if (sb == null) {
                    sb = new StringBuilder();
                }
                sb.append(this.OooOO0o.readUtf8(indexOfElement));
                this.OooOO0o.readByte();
                sb.append(Oooo00O());
            } else if (sb == null) {
                String readUtf8 = this.OooOO0o.readUtf8(indexOfElement);
                this.OooOO0o.readByte();
                return readUtf8;
            } else {
                sb.append(this.OooOO0o.readUtf8(indexOfElement));
                this.OooOO0o.readByte();
                return sb.toString();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
        r6.OooOO0o.skip(r3 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
        if (r1 != 47) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
        if (r6.OooOO0O.request(2) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
        OooOo();
        r3 = r6.OooOO0o.getByte(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
        if (r3 == 42) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
        if (r3 == 47) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
        r6.OooOO0o.readByte();
        r6.OooOO0o.readByte();
        Oooo0O0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
        r6.OooOO0o.readByte();
        r6.OooOO0o.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006a, code lost:
        if (Oooo0() == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
        OooOo0o("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0076, code lost:
        if (r1 != 35) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0078, code lost:
        OooOo();
        Oooo0O0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int OooOoo0(boolean r7) throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
        L1:
            r1 = 0
        L2:
            okio.BufferedSource r2 = r6.OooOO0O
            int r3 = r1 + 1
            long r4 = (long) r3
            boolean r2 = r2.request(r4)
            if (r2 == 0) goto L82
            okio.Buffer r2 = r6.OooOO0o
            long r4 = (long) r1
            byte r1 = r2.getByte(r4)
            r2 = 10
            if (r1 == r2) goto L80
            r2 = 32
            if (r1 == r2) goto L80
            r2 = 13
            if (r1 == r2) goto L80
            r2 = 9
            if (r1 != r2) goto L25
            goto L80
        L25:
            okio.Buffer r2 = r6.OooOO0o
            int r3 = r3 + (-1)
            long r3 = (long) r3
            r2.skip(r3)
            r2 = 47
            if (r1 != r2) goto L74
            okio.BufferedSource r3 = r6.OooOO0O
            r4 = 2
            boolean r3 = r3.request(r4)
            if (r3 != 0) goto L3c
            return r1
        L3c:
            r6.OooOo()
            okio.Buffer r3 = r6.OooOO0o
            r4 = 1
            byte r3 = r3.getByte(r4)
            r4 = 42
            if (r3 == r4) goto L5c
            if (r3 == r2) goto L4e
            return r1
        L4e:
            okio.Buffer r1 = r6.OooOO0o
            r1.readByte()
            okio.Buffer r1 = r6.OooOO0o
            r1.readByte()
            r6.Oooo0O0()
            goto L1
        L5c:
            okio.Buffer r1 = r6.OooOO0o
            r1.readByte()
            okio.Buffer r1 = r6.OooOO0o
            r1.readByte()
            boolean r1 = r6.Oooo0()
            if (r1 == 0) goto L6d
            goto L1
        L6d:
            java.lang.String r7 = "Unterminated comment"
            r6.OooOo0o(r7)
            r7 = 0
            throw r7
        L74:
            r2 = 35
            if (r1 != r2) goto L7f
            r6.OooOo()
            r6.Oooo0O0()
            goto L1
        L7f:
            return r1
        L80:
            r1 = r3
            goto L2
        L82:
            if (r7 != 0) goto L86
            r7 = -1
            return r7
        L86:
            java.io.EOFException r7 = new java.io.EOFException
            java.lang.String r0 = "End of input"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.ooOOO0Oo.OooOoo0(boolean):int");
    }

    public final String OooOooO() throws IOException {
        long indexOfElement = this.OooOO0O.indexOfElement(OooOOoo);
        return indexOfElement != -1 ? this.OooOO0o.readUtf8(indexOfElement) : this.OooOO0o.readUtf8();
    }

    public final int OooOooo() throws IOException {
        String str;
        String str2;
        int i;
        byte b = this.OooOO0o.getByte(0L);
        if (b == 116 || b == 84) {
            i = 5;
            str2 = "true";
            str = "TRUE";
        } else if (b == 102 || b == 70) {
            i = 6;
            str2 = "false";
            str = "FALSE";
        } else if (b != 110 && b != 78) {
            return 0;
        } else {
            i = 7;
            str2 = "null";
            str = "NULL";
        }
        int length = str2.length();
        int i2 = 1;
        while (i2 < length) {
            int i3 = i2 + 1;
            if (!this.OooOO0O.request(i3)) {
                return 0;
            }
            byte b2 = this.OooOO0o.getByte(i2);
            if (b2 != str2.charAt(i2) && b2 != str.charAt(i2)) {
                return 0;
            }
            i2 = i3;
        }
        if (this.OooOO0O.request(length + 1) && OooOoOO(this.OooOO0o.getByte(length))) {
            return 0;
        }
        this.OooOO0o.skip(length);
        this.OooOOO0 = i;
        return i;
    }

    public final boolean Oooo0() throws IOException {
        long indexOf = this.OooOO0O.indexOf(OooOo0);
        boolean z = indexOf != -1;
        Buffer buffer = this.OooOO0o;
        buffer.skip(z ? indexOf + OooOo0.size() : buffer.size());
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0087, code lost:
        if (OooOoOO(r11) != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0089, code lost:
        if (r6 != 2) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008b, code lost:
        if (r7 == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0091, code lost:
        if (r8 != Long.MIN_VALUE) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0093, code lost:
        if (r10 == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0097, code lost:
        if (r8 != 0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0099, code lost:
        if (r10 != false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x009b, code lost:
        if (r10 == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x009e, code lost:
        r8 = -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x009f, code lost:
        r16.OooOOO = r8;
        r16.OooOO0o.skip(r5);
        r16.OooOOO0 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ab, code lost:
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ac, code lost:
        if (r6 == 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00af, code lost:
        if (r6 == 4) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00b2, code lost:
        if (r6 != 7) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b5, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b7, code lost:
        r16.OooOOOO = r5;
        r16.OooOOO0 = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00bd, code lost:
        return 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00be, code lost:
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int Oooo000() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.ooOOO0Oo.Oooo000():int");
    }

    public final char Oooo00O() throws IOException {
        int i;
        int i2;
        if (this.OooOO0O.request(1L)) {
            byte readByte = this.OooOO0o.readByte();
            if (readByte == 10 || readByte == 34 || readByte == 39 || readByte == 47 || readByte == 92) {
                return (char) readByte;
            }
            if (readByte == 98) {
                return '\b';
            }
            if (readByte == 102) {
                return '\f';
            }
            if (readByte == 110) {
                return '\n';
            }
            if (readByte == 114) {
                return '\r';
            }
            if (readByte == 116) {
                return '\t';
            }
            if (readByte != 117) {
                if (this.OooO0oo) {
                    return (char) readByte;
                }
                OooOo0o("Invalid escape sequence: \\" + ((char) readByte));
                throw null;
            } else if (this.OooOO0O.request(4L)) {
                char c = 0;
                for (int i3 = 0; i3 < 4; i3++) {
                    byte b = this.OooOO0o.getByte(i3);
                    char c2 = (char) (c << 4);
                    if (b < 48 || b > 57) {
                        if (b >= 97 && b <= 102) {
                            i = b - 97;
                        } else if (b < 65 || b > 70) {
                            OooOo0o("\\u" + this.OooOO0o.readUtf8(4L));
                            throw null;
                        } else {
                            i = b - 65;
                        }
                        i2 = i + 10;
                    } else {
                        i2 = b - 48;
                    }
                    c = (char) (c2 + i2);
                }
                this.OooOO0o.skip(4L);
                return c;
            } else {
                throw new EOFException("Unterminated escape sequence at path " + getPath());
            }
        } else {
            OooOo0o("Unterminated escape sequence");
            throw null;
        }
    }

    public final void Oooo00o(ByteString byteString) throws IOException {
        while (true) {
            long indexOfElement = this.OooOO0O.indexOfElement(byteString);
            if (indexOfElement == -1) {
                OooOo0o("Unterminated string");
                throw null;
            } else if (this.OooOO0o.getByte(indexOfElement) == 92) {
                this.OooOO0o.skip(indexOfElement + 1);
                Oooo00O();
            } else {
                this.OooOO0o.skip(indexOfElement + 1);
                return;
            }
        }
    }

    public final void Oooo0O0() throws IOException {
        long indexOfElement = this.OooOO0O.indexOfElement(OooOo00);
        Buffer buffer = this.OooOO0o;
        buffer.skip(indexOfElement != -1 ? indexOfElement + 1 : buffer.size());
    }

    public final void Oooo0OO() throws IOException {
        long indexOfElement = this.OooOO0O.indexOfElement(OooOOoo);
        Buffer buffer = this.OooOO0o;
        if (indexOfElement == -1) {
            indexOfElement = buffer.size();
        }
        buffer.skip(indexOfElement);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.OooOOO0 = 0;
        this.OooO0o0[0] = 8;
        this.OooO0Oo = 1;
        this.OooOO0o.clear();
        this.OooOO0O.close();
    }

    public String toString() {
        return "JsonReader(" + this.OooOO0O + ")";
    }
}
