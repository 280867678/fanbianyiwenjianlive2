package com.google.android.exoplayer2.text.cea;

import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.SubtitleInputBuffer;
import com.google.android.exoplayer2.text.SubtitleOutputBuffer;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.math.ec.Tnaf;

public final class Cea608Decoder extends CeaDecoder {
    private static final int[] BASIC_CHARACTER_SET = new int[]{32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, ErrorCode.DECOUPLE_INSTLL_SUCCESS, 93, ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, ErrorCode.RENAME_FAIL, 247, ErrorCode.DEXOPT_EXCEPTION, ErrorCode.TPATCH_BACKUP_NOT_VALID, 9632};
    private static final int CC_FIELD_FLAG = 1;
    private static final byte CC_IMPLICIT_DATA_HEADER = (byte) -4;
    private static final int CC_MODE_PAINT_ON = 3;
    private static final int CC_MODE_POP_ON = 2;
    private static final int CC_MODE_ROLL_UP = 1;
    private static final int CC_MODE_UNKNOWN = 0;
    private static final int CC_TYPE_FLAG = 2;
    private static final int CC_VALID_608_ID = 4;
    private static final int CC_VALID_FLAG = 4;
    private static final int[] COLUMN_INDICES = new int[]{0, 4, 8, 12, 16, 20, 24, 28};
    private static final byte CTRL_BACKSPACE = (byte) 33;
    private static final byte CTRL_CARRIAGE_RETURN = (byte) 45;
    private static final byte CTRL_DELETE_TO_END_OF_ROW = (byte) 36;
    private static final byte CTRL_END_OF_CAPTION = (byte) 47;
    private static final byte CTRL_ERASE_DISPLAYED_MEMORY = (byte) 44;
    private static final byte CTRL_ERASE_NON_DISPLAYED_MEMORY = (byte) 46;
    private static final byte CTRL_RESUME_CAPTION_LOADING = (byte) 32;
    private static final byte CTRL_RESUME_DIRECT_CAPTIONING = (byte) 41;
    private static final byte CTRL_ROLL_UP_CAPTIONS_2_ROWS = (byte) 37;
    private static final byte CTRL_ROLL_UP_CAPTIONS_3_ROWS = (byte) 38;
    private static final byte CTRL_ROLL_UP_CAPTIONS_4_ROWS = (byte) 39;
    private static final int DEFAULT_CAPTIONS_ROW_COUNT = 4;
    private static final int NTSC_CC_FIELD_1 = 0;
    private static final int NTSC_CC_FIELD_2 = 1;
    private static final int[] ROW_INDICES = new int[]{11, 1, 3, 12, 14, 5, 7, 9};
    private static final int[] SPECIAL_CHARACTER_SET = new int[]{ErrorCode.NEEDDOWNLOAD_FALSE_4, ErrorCode.NEEDDOWNLOAD_FALSE_6, PsExtractor.PRIVATE_STREAM_1, 191, 8482, 162, 163, 9834, 224, 32, ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, ErrorCode.DEXOAT_EXCEPTION, ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS, ErrorCode.TPATCH_FAIL, 244, 251};
    private static final int[] SPECIAL_ES_FR_CHARACTER_SET = new int[]{193, 201, 211, 218, ErrorCode.COPY_INSTALL_SUCCESS, 252, 8216, 161, 42, 39, 8212, ErrorCode.STARTDOWNLOAD_10, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, ErrorCode.DECOUPLE_INCURUPDATE_FAIL, 206, 207, ErrorCode.DECOUPLE_TPATCH_FAIL, 212, 217, 249, ErrorCode.RENAME_EXCEPTION, ErrorCode.NEEDDOWNLOAD_FALSE_1, 187};
    private static final int[] SPECIAL_PT_DE_CHARACTER_SET = new int[]{195, ErrorCode.HOST_CONTEXT_IS_NULL, 205, 204, ErrorCode.TPATCH_INSTALL_SUCCESS, ErrorCode.ROM_NOT_ENOUGH, ErrorCode.TPATCH_ENABLE_EXCEPTION, ErrorCode.COPY_SRCDIR_ERROR, 245, 123, 125, 92, 94, 95, 124, 126, 196, ErrorCode.INCR_ERROR_DETAIL, ErrorCode.COPY_TMPDIR_ERROR, 246, ErrorCode.EXCEED_LZMA_RETRY_NUM, 165, 164, 9474, 197, ErrorCode.INSTALL_FROM_UNZIP, 216, 248, 9484, 9488, 9492, 9496};
    private static final int[] STYLE_COLORS = new int[]{-1, -16711936, -16776961, -16711681, SupportMenu.CATEGORY_MASK, InputDeviceCompat.SOURCE_ANY, -65281};
    private static final int STYLE_ITALICS = 7;
    private static final int STYLE_UNCHANGED = 8;
    private int captionMode;
    private int captionRowCount;
    private final ParsableByteArray ccData = new ParsableByteArray();
    private final ArrayList<Cea608Decoder$CueBuilder> cueBuilders = new ArrayList();
    private List<Cue> cues;
    private Cea608Decoder$CueBuilder currentCueBuilder = new Cea608Decoder$CueBuilder(0, 4);
    private List<Cue> lastCues;
    private final int packetLength;
    private byte repeatableControlCc1;
    private byte repeatableControlCc2;
    private boolean repeatableControlSet;
    private final int selectedField;

    private static boolean isMidrowCtrlCode(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 32;
    }

    private static boolean isMiscCode(byte b, byte b2) {
        return (b & 247) == 20 && (b2 & 240) == 32;
    }

    private static boolean isPreambleAddressCode(byte b, byte b2) {
        return (b & 240) == 16 && (b2 & 192) == 64;
    }

    private static boolean isRepeatable(byte b) {
        return (b & 240) == 16;
    }

    private static boolean isTabCtrlCode(byte b, byte b2) {
        return (b & 247) == 23 && b2 >= (byte) 33 && b2 <= (byte) 35;
    }

    public String getName() {
        return "Cea608Decoder";
    }

    public void release() {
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

    public /* bridge */ /* synthetic */ void setPositionUs(long j) {
        super.setPositionUs(j);
    }

    public Cea608Decoder(String str, int i) {
        this.packetLength = MimeTypes.APPLICATION_MP4CEA608.equals(str) != null ? 2 : 3;
        if (i == 3 || i == 4) {
            this.selectedField = 2;
        } else {
            this.selectedField = 1;
        }
        setCaptionMode(0);
        resetCueBuilders();
    }

    public void flush() {
        super.flush();
        this.cues = null;
        this.lastCues = null;
        setCaptionMode(0);
        setCaptionRowCount(4);
        resetCueBuilders();
        this.repeatableControlSet = false;
        this.repeatableControlCc1 = (byte) 0;
        this.repeatableControlCc2 = (byte) 0;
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
        Object obj = null;
        boolean z = false;
        while (true) {
            int bytesLeft = this.ccData.bytesLeft();
            int i = this.packetLength;
            if (bytesLeft < i) {
                break;
            }
            if (i == 2) {
                i = -4;
            } else {
                i = (byte) this.ccData.readUnsignedByte();
            }
            byte readUnsignedByte = (byte) (this.ccData.readUnsignedByte() & 127);
            byte readUnsignedByte2 = (byte) (this.ccData.readUnsignedByte() & 127);
            if ((i & 6) == 4) {
                if (this.selectedField != 1 || (i & 1) == 0) {
                    if (this.selectedField != 2 || (i & 1) == 1) {
                        if (readUnsignedByte != (byte) 0 || readUnsignedByte2 != (byte) 0) {
                            if ((readUnsignedByte & 247) == 17 && (readUnsignedByte2 & 240) == 48) {
                                this.currentCueBuilder.append(getSpecialChar(readUnsignedByte2));
                            } else if ((readUnsignedByte & 246) == 18 && (readUnsignedByte2 & 224) == 32) {
                                this.currentCueBuilder.backspace();
                                if ((readUnsignedByte & 1) == 0) {
                                    this.currentCueBuilder.append(getExtendedEsFrChar(readUnsignedByte2));
                                } else {
                                    this.currentCueBuilder.append(getExtendedPtDeChar(readUnsignedByte2));
                                }
                            } else if ((readUnsignedByte & 224) == 0) {
                                z = handleCtrl(readUnsignedByte, readUnsignedByte2);
                            } else {
                                this.currentCueBuilder.append(getChar(readUnsignedByte));
                                if ((readUnsignedByte2 & 224) != 0) {
                                    this.currentCueBuilder.append(getChar(readUnsignedByte2));
                                }
                            }
                            obj = 1;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (!z) {
                this.repeatableControlSet = null;
            }
            subtitleInputBuffer = this.captionMode;
            if (subtitleInputBuffer == 1 || subtitleInputBuffer == 3) {
                this.cues = getDisplayCues();
            }
        }
    }

    private boolean handleCtrl(byte b, byte b2) {
        boolean isRepeatable = isRepeatable(b);
        if (isRepeatable) {
            if (this.repeatableControlSet && this.repeatableControlCc1 == b && this.repeatableControlCc2 == b2) {
                this.repeatableControlSet = false;
                return true;
            }
            this.repeatableControlSet = true;
            this.repeatableControlCc1 = b;
            this.repeatableControlCc2 = b2;
        }
        if (isMidrowCtrlCode(b, b2)) {
            handleMidrowCtrl(b2);
        } else if (isPreambleAddressCode(b, b2)) {
            handlePreambleAddressCode(b, b2);
        } else if (isTabCtrlCode(b, b2)) {
            this.currentCueBuilder.setTab(b2 - 32);
        } else if (isMiscCode(b, b2) != (byte) 0) {
            handleMiscCode(b2);
        }
        return isRepeatable;
    }

    private void handleMidrowCtrl(byte b) {
        this.currentCueBuilder.append(' ');
        this.currentCueBuilder.setStyle((b >> (byte) 1) & 7, (b & 1) == 1);
    }

    private void handlePreambleAddressCode(byte b, byte b2) {
        b = ROW_INDICES[b & 7];
        boolean z = false;
        if (((b2 & 32) != 0 ? 1 : null) != null) {
            b++;
        }
        if (b != this.currentCueBuilder.getRow()) {
            if (!(this.captionMode == 1 || this.currentCueBuilder.isEmpty())) {
                this.currentCueBuilder = new Cea608Decoder$CueBuilder(this.captionMode, this.captionRowCount);
                this.cueBuilders.add(this.currentCueBuilder);
            }
            this.currentCueBuilder.setRow(b);
        }
        b = (b2 & 16) == Tnaf.POW_2_WIDTH ? (byte) 1 : (byte) 0;
        if ((b2 & 1) == 1) {
            z = true;
        }
        b2 = (b2 >> (byte) 1) & 7;
        this.currentCueBuilder.setStyle(b != (byte) 0 ? 8 : b2, z);
        if (b != (byte) 0) {
            this.currentCueBuilder.setIndent(COLUMN_INDICES[b2]);
        }
    }

    private void handleMiscCode(byte b) {
        if (b == (byte) 32) {
            setCaptionMode(2);
        } else if (b != CTRL_RESUME_DIRECT_CAPTIONING) {
            switch (b) {
                case (byte) 37:
                    setCaptionMode(1);
                    setCaptionRowCount(2);
                    return;
                case (byte) 38:
                    setCaptionMode(1);
                    setCaptionRowCount(3);
                    return;
                case (byte) 39:
                    setCaptionMode(1);
                    setCaptionRowCount((byte) 4);
                    return;
                default:
                    int i = this.captionMode;
                    if (i != 0) {
                        if (b != (byte) 33) {
                            if (b != CTRL_DELETE_TO_END_OF_ROW) {
                                switch (b) {
                                    case (byte) 44:
                                        this.cues = (byte) 0;
                                        if (i == 1 || i == 3) {
                                            resetCueBuilders();
                                            break;
                                        }
                                    case (byte) 45:
                                        if (i == 1 && this.currentCueBuilder.isEmpty() == (byte) 0) {
                                            this.currentCueBuilder.rollUp();
                                            break;
                                        }
                                    case (byte) 46:
                                        resetCueBuilders();
                                        break;
                                    case (byte) 47:
                                        this.cues = getDisplayCues();
                                        resetCueBuilders();
                                        break;
                                    default:
                                        break;
                                }
                            }
                        }
                        this.currentCueBuilder.backspace();
                        return;
                    }
                    return;
            }
        } else {
            setCaptionMode(3);
        }
    }

    private List<Cue> getDisplayCues() {
        List<Cue> arrayList = new ArrayList();
        for (int i = 0; i < this.cueBuilders.size(); i++) {
            Cue build = ((Cea608Decoder$CueBuilder) this.cueBuilders.get(i)).build();
            if (build != null) {
                arrayList.add(build);
            }
        }
        return arrayList;
    }

    private void setCaptionMode(int i) {
        int i2 = this.captionMode;
        if (i2 != i) {
            this.captionMode = i;
            resetCueBuilders();
            if (i2 == 3 || i == 1 || i == 0) {
                this.cues = 0;
            }
        }
    }

    private void setCaptionRowCount(int i) {
        this.captionRowCount = i;
        this.currentCueBuilder.setCaptionRowCount(i);
    }

    private void resetCueBuilders() {
        this.currentCueBuilder.reset(this.captionMode);
        this.cueBuilders.clear();
        this.cueBuilders.add(this.currentCueBuilder);
    }

    private static char getChar(byte b) {
        return (char) BASIC_CHARACTER_SET[(b & 127) - 32];
    }

    private static char getSpecialChar(byte b) {
        return (char) SPECIAL_CHARACTER_SET[b & 15];
    }

    private static char getExtendedEsFrChar(byte b) {
        return (char) SPECIAL_ES_FR_CHARACTER_SET[b & 31];
    }

    private static char getExtendedPtDeChar(byte b) {
        return (char) SPECIAL_PT_DE_CHARACTER_SET[b & 31];
    }
}
