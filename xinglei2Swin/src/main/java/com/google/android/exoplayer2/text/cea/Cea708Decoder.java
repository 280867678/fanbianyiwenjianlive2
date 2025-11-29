package com.google.android.exoplayer2.text.cea;

import android.util.Log;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.SubtitleInputBuffer;
import com.google.android.exoplayer2.text.SubtitleOutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.text.Typography;

public final class Cea708Decoder extends CeaDecoder {
    private static final int CC_VALID_FLAG = 4;
    private static final int CHARACTER_BIG_CARONS = 42;
    private static final int CHARACTER_BIG_OE = 44;
    private static final int CHARACTER_BOLD_BULLET = 53;
    private static final int CHARACTER_CLOSE_DOUBLE_QUOTE = 52;
    private static final int CHARACTER_CLOSE_SINGLE_QUOTE = 50;
    private static final int CHARACTER_DIAERESIS_Y = 63;
    private static final int CHARACTER_ELLIPSIS = 37;
    private static final int CHARACTER_FIVE_EIGHTHS = 120;
    private static final int CHARACTER_HORIZONTAL_BORDER = 125;
    private static final int CHARACTER_LOWER_LEFT_BORDER = 124;
    private static final int CHARACTER_LOWER_RIGHT_BORDER = 126;
    private static final int CHARACTER_MN = 127;
    private static final int CHARACTER_NBTSP = 33;
    private static final int CHARACTER_ONE_EIGHTH = 118;
    private static final int CHARACTER_OPEN_DOUBLE_QUOTE = 51;
    private static final int CHARACTER_OPEN_SINGLE_QUOTE = 49;
    private static final int CHARACTER_SEVEN_EIGHTHS = 121;
    private static final int CHARACTER_SM = 61;
    private static final int CHARACTER_SMALL_CARONS = 58;
    private static final int CHARACTER_SMALL_OE = 60;
    private static final int CHARACTER_SOLID_BLOCK = 48;
    private static final int CHARACTER_THREE_EIGHTHS = 119;
    private static final int CHARACTER_TM = 57;
    private static final int CHARACTER_TSP = 32;
    private static final int CHARACTER_UPPER_LEFT_BORDER = 127;
    private static final int CHARACTER_UPPER_RIGHT_BORDER = 123;
    private static final int CHARACTER_VERTICAL_BORDER = 122;
    private static final int COMMAND_BS = 8;
    private static final int COMMAND_CLW = 136;
    private static final int COMMAND_CR = 13;
    private static final int COMMAND_CW0 = 128;
    private static final int COMMAND_CW1 = 129;
    private static final int COMMAND_CW2 = 130;
    private static final int COMMAND_CW3 = 131;
    private static final int COMMAND_CW4 = 132;
    private static final int COMMAND_CW5 = 133;
    private static final int COMMAND_CW6 = 134;
    private static final int COMMAND_CW7 = 135;
    private static final int COMMAND_DF0 = 152;
    private static final int COMMAND_DF1 = 153;
    private static final int COMMAND_DF2 = 154;
    private static final int COMMAND_DF3 = 155;
    private static final int COMMAND_DF4 = 156;
    private static final int COMMAND_DF5 = 157;
    private static final int COMMAND_DF6 = 158;
    private static final int COMMAND_DF7 = 159;
    private static final int COMMAND_DLC = 142;
    private static final int COMMAND_DLW = 140;
    private static final int COMMAND_DLY = 141;
    private static final int COMMAND_DSW = 137;
    private static final int COMMAND_ETX = 3;
    private static final int COMMAND_EXT1 = 16;
    private static final int COMMAND_EXT1_END = 23;
    private static final int COMMAND_EXT1_START = 17;
    private static final int COMMAND_FF = 12;
    private static final int COMMAND_HCR = 14;
    private static final int COMMAND_HDW = 138;
    private static final int COMMAND_NUL = 0;
    private static final int COMMAND_P16_END = 31;
    private static final int COMMAND_P16_START = 24;
    private static final int COMMAND_RST = 143;
    private static final int COMMAND_SPA = 144;
    private static final int COMMAND_SPC = 145;
    private static final int COMMAND_SPL = 146;
    private static final int COMMAND_SWA = 151;
    private static final int COMMAND_TGW = 139;
    private static final int DTVCC_PACKET_DATA = 2;
    private static final int DTVCC_PACKET_START = 3;
    private static final int GROUP_C0_END = 31;
    private static final int GROUP_C1_END = 159;
    private static final int GROUP_C2_END = 31;
    private static final int GROUP_C3_END = 159;
    private static final int GROUP_G0_END = 127;
    private static final int GROUP_G1_END = 255;
    private static final int GROUP_G2_END = 127;
    private static final int GROUP_G3_END = 255;
    private static final int NUM_WINDOWS = 8;
    private static final String TAG = "Cea708Decoder";
    private final ParsableByteArray ccData = new ParsableByteArray();
    private final Cea708Decoder$CueBuilder[] cueBuilders;
    private List<Cue> cues;
    private Cea708Decoder$CueBuilder currentCueBuilder;
    private Cea708Decoder$DtvCcPacket currentDtvCcPacket;
    private int currentWindow;
    private List<Cue> lastCues;
    private final int selectedServiceNumber;
    private final ParsableBitArray serviceBlockPacket = new ParsableBitArray();

    public String getName() {
        return TAG;
    }

    public /* bridge */ /* synthetic */ SubtitleInputBuffer dequeueInputBuffer() throws SubtitleDecoderException {
        return super.dequeueInputBuffer();
    }

    public /* bridge */ /* synthetic */ SubtitleOutputBuffer dequeueOutputBuffer() throws SubtitleDecoderException {
        return super.dequeueOutputBuffer();
    }

    public /* bridge */ /* synthetic */ void queueInputBuffer(SubtitleInputBuffer subtitleInputBuffer) throws SubtitleDecoderException {
        super.queueInputBuffer(subtitleInputBuffer);
    }

    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    public /* bridge */ /* synthetic */ void setPositionUs(long j) {
        super.setPositionUs(j);
    }

    public Cea708Decoder(int i) {
        if (i == -1) {
            i = 1;
        }
        this.selectedServiceNumber = i;
        this.cueBuilders = new Cea708Decoder$CueBuilder[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.cueBuilders[i2] = new Cea708Decoder$CueBuilder();
        }
        this.currentCueBuilder = this.cueBuilders[0];
        resetCueBuilders();
    }

    public void flush() {
        super.flush();
        this.cues = null;
        this.lastCues = null;
        this.currentWindow = 0;
        this.currentCueBuilder = this.cueBuilders[this.currentWindow];
        resetCueBuilders();
        this.currentDtvCcPacket = null;
    }

    protected boolean isNewSubtitleDataAvailable() {
        return this.cues != this.lastCues;
    }

    protected Subtitle createSubtitle() {
        List list = this.cues;
        this.lastCues = list;
        return new CeaSubtitle(list);
    }

    protected void decode(SubtitleInputBuffer subtitleInputBuffer) {
        this.ccData.reset(subtitleInputBuffer.data.array(), subtitleInputBuffer.data.limit());
        while (this.ccData.bytesLeft() >= 3) {
            subtitleInputBuffer = this.ccData.readUnsignedByte() & 7;
            int i = subtitleInputBuffer & 3;
            boolean z = false;
            subtitleInputBuffer = (subtitleInputBuffer & 4) == 4 ? true : null;
            byte readUnsignedByte = (byte) this.ccData.readUnsignedByte();
            byte readUnsignedByte2 = (byte) this.ccData.readUnsignedByte();
            if (i == 2 || i == 3) {
                if (subtitleInputBuffer != null) {
                    byte[] bArr;
                    if (i == 3) {
                        finalizeCurrentPacket();
                        subtitleInputBuffer = (readUnsignedByte & 192) >> 6;
                        int i2 = readUnsignedByte & 63;
                        if (i2 == 0) {
                            i2 = 64;
                        }
                        this.currentDtvCcPacket = new Cea708Decoder$DtvCcPacket(subtitleInputBuffer, i2);
                        subtitleInputBuffer = this.currentDtvCcPacket;
                        bArr = subtitleInputBuffer.packetData;
                        i = subtitleInputBuffer.currentIndex;
                        subtitleInputBuffer.currentIndex = i + 1;
                        bArr[i] = readUnsignedByte2;
                    } else {
                        if (i == 2) {
                            z = true;
                        }
                        Assertions.checkArgument(z);
                        subtitleInputBuffer = this.currentDtvCcPacket;
                        if (subtitleInputBuffer == null) {
                            Log.e(TAG, "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            bArr = subtitleInputBuffer.packetData;
                            i = subtitleInputBuffer.currentIndex;
                            subtitleInputBuffer.currentIndex = i + 1;
                            bArr[i] = readUnsignedByte;
                            i = subtitleInputBuffer.currentIndex;
                            subtitleInputBuffer.currentIndex = i + 1;
                            bArr[i] = readUnsignedByte2;
                        }
                    }
                    subtitleInputBuffer = this.currentDtvCcPacket;
                    if (subtitleInputBuffer.currentIndex == (subtitleInputBuffer.packetSize * 2) - 1) {
                        finalizeCurrentPacket();
                    }
                }
            }
        }
    }

    private void finalizeCurrentPacket() {
        if (this.currentDtvCcPacket != null) {
            processCurrentPacket();
            this.currentDtvCcPacket = null;
        }
    }

    private void processCurrentPacket() {
        Cea708Decoder$DtvCcPacket cea708Decoder$DtvCcPacket = this.currentDtvCcPacket;
        int i = cea708Decoder$DtvCcPacket.currentIndex;
        int i2 = (cea708Decoder$DtvCcPacket.packetSize * 2) - 1;
        String str = TAG;
        if (i != i2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("DtvCcPacket ended prematurely; size is ");
            stringBuilder.append((this.currentDtvCcPacket.packetSize * 2) - 1);
            stringBuilder.append(", but current index is ");
            stringBuilder.append(this.currentDtvCcPacket.currentIndex);
            stringBuilder.append(" (sequence number ");
            stringBuilder.append(this.currentDtvCcPacket.sequenceNumber);
            stringBuilder.append("); ignoring packet");
            Log.w(str, stringBuilder.toString());
            return;
        }
        this.serviceBlockPacket.reset(cea708Decoder$DtvCcPacket.packetData, i);
        int readBits = this.serviceBlockPacket.readBits(3);
        i = this.serviceBlockPacket.readBits(5);
        if (readBits == 7) {
            this.serviceBlockPacket.skipBits(2);
            readBits += this.serviceBlockPacket.readBits(6);
        }
        if (i == 0) {
            if (readBits != 0) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("serviceNumber is non-zero (");
                stringBuilder2.append(readBits);
                stringBuilder2.append(") when blockSize is 0");
                Log.w(str, stringBuilder2.toString());
            }
        } else if (readBits == this.selectedServiceNumber) {
            Object obj = null;
            while (this.serviceBlockPacket.bitsLeft() > 0) {
                i = this.serviceBlockPacket.readBits(8);
                StringBuilder stringBuilder3;
                if (i == 16) {
                    i = this.serviceBlockPacket.readBits(8);
                    if (i <= 31) {
                        handleC2Command(i);
                    } else if (i <= 127) {
                        handleG2Character(i);
                    } else if (i <= 159) {
                        handleC3Command(i);
                    } else if (i <= 255) {
                        handleG3Character(i);
                    } else {
                        stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("Invalid extended command: ");
                        stringBuilder3.append(i);
                        Log.w(str, stringBuilder3.toString());
                    }
                } else if (i <= 31) {
                    handleC0Command(i);
                } else if (i <= 127) {
                    handleG0Character(i);
                } else if (i <= 159) {
                    handleC1Command(i);
                } else if (i <= 255) {
                    handleG1Character(i);
                } else {
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Invalid base command: ");
                    stringBuilder3.append(i);
                    Log.w(str, stringBuilder3.toString());
                }
                obj = 1;
            }
            if (obj != null) {
                this.cues = getDisplayCues();
            }
        }
    }

    private void handleC0Command(int i) {
        if (i == 0) {
            return;
        }
        if (i == 3) {
            this.cues = getDisplayCues();
        } else if (i != 8) {
            switch (i) {
                case 12:
                    resetCueBuilders();
                    return;
                case 13:
                    this.currentCueBuilder.append('\n');
                    return;
                case 14:
                    return;
                default:
                    String str = TAG;
                    if (i >= 17 && i <= 23) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Currently unsupported COMMAND_EXT1 Command: ");
                        stringBuilder.append(i);
                        Log.w(str, stringBuilder.toString());
                        this.serviceBlockPacket.skipBits(8);
                        return;
                    } else if (i < 24 || i > 31) {
                        r0 = new StringBuilder();
                        r0.append("Invalid C0 command: ");
                        r0.append(i);
                        Log.w(str, r0.toString());
                        return;
                    } else {
                        r0 = new StringBuilder();
                        r0.append("Currently unsupported COMMAND_P16 Command: ");
                        r0.append(i);
                        Log.w(str, r0.toString());
                        this.serviceBlockPacket.skipBits(16);
                        return;
                    }
            }
        } else {
            this.currentCueBuilder.backspace();
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void handleC1Command(int r5) {
        /*
        r4 = this;
        r0 = 16;
        r1 = 8;
        r2 = 1;
        switch(r5) {
            case 128: goto L_0x0109;
            case 129: goto L_0x0109;
            case 130: goto L_0x0109;
            case 131: goto L_0x0109;
            case 132: goto L_0x0109;
            case 133: goto L_0x0109;
            case 134: goto L_0x0109;
            case 135: goto L_0x0109;
            case 136: goto L_0x00f3;
            case 137: goto L_0x00dc;
            case 138: goto L_0x00c5;
            case 139: goto L_0x00a9;
            case 140: goto L_0x0093;
            case 141: goto L_0x008c;
            case 142: goto L_0x0117;
            case 143: goto L_0x0087;
            case 144: goto L_0x0073;
            case 145: goto L_0x005d;
            case 146: goto L_0x0049;
            case 147: goto L_0x0008;
            case 148: goto L_0x0008;
            case 149: goto L_0x0008;
            case 150: goto L_0x0008;
            case 151: goto L_0x0033;
            case 152: goto L_0x0020;
            case 153: goto L_0x0020;
            case 154: goto L_0x0020;
            case 155: goto L_0x0020;
            case 156: goto L_0x0020;
            case 157: goto L_0x0020;
            case 158: goto L_0x0020;
            case 159: goto L_0x0020;
            default: goto L_0x0008;
        };
    L_0x0008:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Invalid C1 command: ";
        r0.append(r1);
        r0.append(r5);
        r5 = r0.toString();
        r0 = "Cea708Decoder";
        android.util.Log.w(r0, r5);
        goto L_0x0117;
    L_0x0020:
        r5 = r5 + -152;
        r4.handleDefineWindow(r5);
        r0 = r4.currentWindow;
        if (r0 == r5) goto L_0x0117;
    L_0x0029:
        r4.currentWindow = r5;
        r0 = r4.cueBuilders;
        r5 = r0[r5];
        r4.currentCueBuilder = r5;
        goto L_0x0117;
    L_0x0033:
        r5 = r4.currentCueBuilder;
        r5 = r5.isDefined();
        if (r5 != 0) goto L_0x0044;
    L_0x003b:
        r5 = r4.serviceBlockPacket;
        r0 = 32;
        r5.skipBits(r0);
        goto L_0x0117;
    L_0x0044:
        r4.handleSetWindowAttributes();
        goto L_0x0117;
    L_0x0049:
        r5 = r4.currentCueBuilder;
        r5 = r5.isDefined();
        if (r5 != 0) goto L_0x0058;
    L_0x0051:
        r5 = r4.serviceBlockPacket;
        r5.skipBits(r0);
        goto L_0x0117;
    L_0x0058:
        r4.handleSetPenLocation();
        goto L_0x0117;
    L_0x005d:
        r5 = r4.currentCueBuilder;
        r5 = r5.isDefined();
        if (r5 != 0) goto L_0x006e;
    L_0x0065:
        r5 = r4.serviceBlockPacket;
        r0 = 24;
        r5.skipBits(r0);
        goto L_0x0117;
    L_0x006e:
        r4.handleSetPenColor();
        goto L_0x0117;
    L_0x0073:
        r5 = r4.currentCueBuilder;
        r5 = r5.isDefined();
        if (r5 != 0) goto L_0x0082;
    L_0x007b:
        r5 = r4.serviceBlockPacket;
        r5.skipBits(r0);
        goto L_0x0117;
    L_0x0082:
        r4.handleSetPenAttributes();
        goto L_0x0117;
    L_0x0087:
        r4.resetCueBuilders();
        goto L_0x0117;
    L_0x008c:
        r5 = r4.serviceBlockPacket;
        r5.skipBits(r1);
        goto L_0x0117;
    L_0x0093:
        if (r2 > r1) goto L_0x0117;
    L_0x0095:
        r5 = r4.serviceBlockPacket;
        r5 = r5.readBit();
        if (r5 == 0) goto L_0x00a6;
    L_0x009d:
        r5 = r4.cueBuilders;
        r0 = 8 - r2;
        r5 = r5[r0];
        r5.reset();
    L_0x00a6:
        r2 = r2 + 1;
        goto L_0x0093;
    L_0x00a9:
        r5 = 1;
    L_0x00aa:
        if (r5 > r1) goto L_0x0117;
    L_0x00ac:
        r0 = r4.serviceBlockPacket;
        r0 = r0.readBit();
        if (r0 == 0) goto L_0x00c2;
    L_0x00b4:
        r0 = r4.cueBuilders;
        r3 = 8 - r5;
        r0 = r0[r3];
        r3 = r0.isVisible();
        r3 = r3 ^ r2;
        r0.setVisibility(r3);
    L_0x00c2:
        r5 = r5 + 1;
        goto L_0x00aa;
    L_0x00c5:
        if (r2 > r1) goto L_0x0117;
    L_0x00c7:
        r5 = r4.serviceBlockPacket;
        r5 = r5.readBit();
        if (r5 == 0) goto L_0x00d9;
    L_0x00cf:
        r5 = r4.cueBuilders;
        r0 = 8 - r2;
        r5 = r5[r0];
        r0 = 0;
        r5.setVisibility(r0);
    L_0x00d9:
        r2 = r2 + 1;
        goto L_0x00c5;
    L_0x00dc:
        r5 = 1;
    L_0x00dd:
        if (r5 > r1) goto L_0x0117;
    L_0x00df:
        r0 = r4.serviceBlockPacket;
        r0 = r0.readBit();
        if (r0 == 0) goto L_0x00f0;
    L_0x00e7:
        r0 = r4.cueBuilders;
        r3 = 8 - r5;
        r0 = r0[r3];
        r0.setVisibility(r2);
    L_0x00f0:
        r5 = r5 + 1;
        goto L_0x00dd;
    L_0x00f3:
        if (r2 > r1) goto L_0x0117;
    L_0x00f5:
        r5 = r4.serviceBlockPacket;
        r5 = r5.readBit();
        if (r5 == 0) goto L_0x0106;
    L_0x00fd:
        r5 = r4.cueBuilders;
        r0 = 8 - r2;
        r5 = r5[r0];
        r5.clear();
    L_0x0106:
        r2 = r2 + 1;
        goto L_0x00f3;
    L_0x0109:
        r5 = r5 + -128;
        r0 = r4.currentWindow;
        if (r0 == r5) goto L_0x0117;
    L_0x010f:
        r4.currentWindow = r5;
        r0 = r4.cueBuilders;
        r5 = r0[r5];
        r4.currentCueBuilder = r5;
    L_0x0117:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.cea.Cea708Decoder.handleC1Command(int):void");
    }

    private void handleC2Command(int i) {
        if (i > 7) {
            if (i <= 15) {
                this.serviceBlockPacket.skipBits(8);
            } else if (i <= 23) {
                this.serviceBlockPacket.skipBits(16);
            } else if (i <= 31) {
                this.serviceBlockPacket.skipBits(24);
            }
        }
    }

    private void handleC3Command(int i) {
        if (i <= 135) {
            this.serviceBlockPacket.skipBits(32);
        } else if (i <= 143) {
            this.serviceBlockPacket.skipBits(40);
        } else if (i <= 159) {
            this.serviceBlockPacket.skipBits(2);
            this.serviceBlockPacket.skipBits(this.serviceBlockPacket.readBits(6) * 8);
        }
    }

    private void handleG0Character(int i) {
        if (i == 127) {
            this.currentCueBuilder.append('♫');
        } else {
            this.currentCueBuilder.append((char) (i & 255));
        }
    }

    private void handleG1Character(int i) {
        this.currentCueBuilder.append((char) (i & 255));
    }

    private void handleG2Character(int i) {
        if (i == 32) {
            this.currentCueBuilder.append(' ');
        } else if (i == 33) {
            this.currentCueBuilder.append(Typography.nbsp);
        } else if (i == 37) {
            this.currentCueBuilder.append(Typography.ellipsis);
        } else if (i == 42) {
            this.currentCueBuilder.append('Š');
        } else if (i == 44) {
            this.currentCueBuilder.append('Œ');
        } else if (i == 63) {
            this.currentCueBuilder.append('Ÿ');
        } else if (i == 57) {
            this.currentCueBuilder.append(Typography.tm);
        } else if (i == 58) {
            this.currentCueBuilder.append('š');
        } else if (i == 60) {
            this.currentCueBuilder.append('œ');
        } else if (i != 61) {
            switch (i) {
                case 48:
                    this.currentCueBuilder.append('█');
                    return;
                case 49:
                    this.currentCueBuilder.append(Typography.leftSingleQuote);
                    return;
                case 50:
                    this.currentCueBuilder.append(Typography.rightSingleQuote);
                    return;
                case 51:
                    this.currentCueBuilder.append(Typography.leftDoubleQuote);
                    return;
                case 52:
                    this.currentCueBuilder.append(Typography.rightDoubleQuote);
                    return;
                case 53:
                    this.currentCueBuilder.append(Typography.bullet);
                    return;
                default:
                    switch (i) {
                        case 118:
                            this.currentCueBuilder.append('⅛');
                            return;
                        case 119:
                            this.currentCueBuilder.append('⅜');
                            return;
                        case 120:
                            this.currentCueBuilder.append('⅝');
                            return;
                        case 121:
                            this.currentCueBuilder.append('⅞');
                            return;
                        case 122:
                            this.currentCueBuilder.append('│');
                            return;
                        case 123:
                            this.currentCueBuilder.append('┐');
                            return;
                        case 124:
                            this.currentCueBuilder.append('└');
                            return;
                        case 125:
                            this.currentCueBuilder.append('─');
                            return;
                        case 126:
                            this.currentCueBuilder.append('┘');
                            return;
                        case 127:
                            this.currentCueBuilder.append('┌');
                            return;
                        default:
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Invalid G2 character: ");
                            stringBuilder.append(i);
                            Log.w(TAG, stringBuilder.toString());
                            return;
                    }
            }
        } else {
            this.currentCueBuilder.append('℠');
        }
    }

    private void handleG3Character(int i) {
        if (i == ErrorCode.STARTDOWNLOAD_1) {
            this.currentCueBuilder.append('㏄');
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid G3 character: ");
        stringBuilder.append(i);
        Log.w(TAG, stringBuilder.toString());
        this.currentCueBuilder.append('_');
    }

    private void handleSetPenAttributes() {
        this.currentCueBuilder.setPenAttributes(this.serviceBlockPacket.readBits(4), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBit(), this.serviceBlockPacket.readBit(), this.serviceBlockPacket.readBits(3), this.serviceBlockPacket.readBits(3));
    }

    private void handleSetPenColor() {
        int argbColorFromCeaColor = Cea708Decoder$CueBuilder.getArgbColorFromCeaColor(this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2));
        int argbColorFromCeaColor2 = Cea708Decoder$CueBuilder.getArgbColorFromCeaColor(this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2));
        this.serviceBlockPacket.skipBits(2);
        this.currentCueBuilder.setPenColor(argbColorFromCeaColor, argbColorFromCeaColor2, Cea708Decoder$CueBuilder.getArgbColorFromCeaColor(this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2)));
    }

    private void handleSetPenLocation() {
        this.serviceBlockPacket.skipBits(4);
        int readBits = this.serviceBlockPacket.readBits(4);
        this.serviceBlockPacket.skipBits(2);
        this.currentCueBuilder.setPenLocation(readBits, this.serviceBlockPacket.readBits(6));
    }

    private void handleSetWindowAttributes() {
        int argbColorFromCeaColor = Cea708Decoder$CueBuilder.getArgbColorFromCeaColor(this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2));
        int readBits = this.serviceBlockPacket.readBits(2);
        int argbColorFromCeaColor2 = Cea708Decoder$CueBuilder.getArgbColorFromCeaColor(this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2));
        if (this.serviceBlockPacket.readBit()) {
            readBits |= 4;
        }
        int i = readBits;
        boolean readBit = this.serviceBlockPacket.readBit();
        int readBits2 = this.serviceBlockPacket.readBits(2);
        int readBits3 = this.serviceBlockPacket.readBits(2);
        int readBits4 = this.serviceBlockPacket.readBits(2);
        this.serviceBlockPacket.skipBits(8);
        this.currentCueBuilder.setWindowAttributes(argbColorFromCeaColor, argbColorFromCeaColor2, readBit, i, readBits2, readBits3, readBits4);
    }

    private void handleDefineWindow(int i) {
        Cea708Decoder$CueBuilder cea708Decoder$CueBuilder = this.cueBuilders[i];
        this.serviceBlockPacket.skipBits(2);
        boolean readBit = this.serviceBlockPacket.readBit();
        boolean readBit2 = this.serviceBlockPacket.readBit();
        boolean readBit3 = this.serviceBlockPacket.readBit();
        i = this.serviceBlockPacket.readBits(3);
        boolean readBit4 = this.serviceBlockPacket.readBit();
        int readBits = this.serviceBlockPacket.readBits(7);
        int readBits2 = this.serviceBlockPacket.readBits(8);
        int readBits3 = this.serviceBlockPacket.readBits(4);
        int readBits4 = this.serviceBlockPacket.readBits(4);
        this.serviceBlockPacket.skipBits(2);
        int readBits5 = this.serviceBlockPacket.readBits(6);
        this.serviceBlockPacket.skipBits(2);
        cea708Decoder$CueBuilder.defineWindow(readBit, readBit2, readBit3, i, readBit4, readBits, readBits2, readBits4, readBits5, readBits3, this.serviceBlockPacket.readBits(3), this.serviceBlockPacket.readBits(3));
    }

    private List<Cue> getDisplayCues() {
        List arrayList = new ArrayList();
        int i = 0;
        while (i < 8) {
            if (!this.cueBuilders[i].isEmpty() && this.cueBuilders[i].isVisible()) {
                arrayList.add(this.cueBuilders[i].build());
            }
            i++;
        }
        Collections.sort(arrayList);
        return Collections.unmodifiableList(arrayList);
    }

    private void resetCueBuilders() {
        for (int i = 0; i < 8; i++) {
            this.cueBuilders[i].reset();
        }
    }
}
