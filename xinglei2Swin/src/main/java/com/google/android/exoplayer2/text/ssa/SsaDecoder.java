package com.google.android.exoplayer2.text.ssa;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.LongArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.seven.movie.common.utils.IOUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public final class SsaDecoder extends SimpleSubtitleDecoder {
    private static final String DIALOGUE_LINE_PREFIX = "Dialogue: ";
    private static final String FORMAT_LINE_PREFIX = "Format: ";
    private static final Pattern SSA_TIMECODE_PATTERN = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)(?::|\\.)(\\d+)");
    private static final String TAG = "SsaDecoder";
    private int formatEndIndex;
    private int formatKeyCount;
    private int formatStartIndex;
    private int formatTextIndex;
    private final boolean haveInitializationData;

    public SsaDecoder() {
        this(null);
    }

    public SsaDecoder(List<byte[]> list) {
        super(TAG);
        if (list == null || list.isEmpty()) {
            this.haveInitializationData = false;
            return;
        }
        this.haveInitializationData = true;
        String fromUtf8Bytes = Util.fromUtf8Bytes((byte[]) list.get(0));
        Assertions.checkArgument(fromUtf8Bytes.startsWith(FORMAT_LINE_PREFIX));
        parseFormatLine(fromUtf8Bytes);
        parseHeader(new ParsableByteArray((byte[]) list.get(1)));
    }

    protected SsaSubtitle decode(byte[] bArr, int i, boolean z) {
        z = new ArrayList();
        LongArray longArray = new LongArray();
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr, i);
        if (this.haveInitializationData == null) {
            parseHeader(parsableByteArray);
        }
        parseEventBody(parsableByteArray, z, longArray);
        bArr = new Cue[z.size()];
        z.toArray(bArr);
        return new SsaSubtitle(bArr, longArray.toArray());
    }

    private void parseHeader(ParsableByteArray parsableByteArray) {
        String readLine;
        do {
            readLine = parsableByteArray.readLine();
            if (readLine == null) {
                return;
            }
        } while (!readLine.startsWith("[Events]"));
    }

    private void parseEventBody(ParsableByteArray parsableByteArray, List<Cue> list, LongArray longArray) {
        while (true) {
            String readLine = parsableByteArray.readLine();
            if (readLine == null) {
                return;
            }
            if (!this.haveInitializationData && readLine.startsWith(FORMAT_LINE_PREFIX)) {
                parseFormatLine(readLine);
            } else if (readLine.startsWith(DIALOGUE_LINE_PREFIX)) {
                parseDialogueLine(readLine, list, longArray);
            }
        }
    }

    private void parseFormatLine(String str) {
        str = TextUtils.split(str.substring(8), ",");
        this.formatKeyCount = str.length;
        this.formatStartIndex = -1;
        this.formatEndIndex = -1;
        this.formatTextIndex = -1;
        for (int i = 0; i < this.formatKeyCount; i++) {
            int i2;
            String toLowerInvariant = Util.toLowerInvariant(str[i].trim());
            int hashCode = toLowerInvariant.hashCode();
            if (hashCode != 100571) {
                if (hashCode != 3556653) {
                    if (hashCode == 109757538) {
                        if (toLowerInvariant.equals(TtmlNode.START)) {
                            i2 = 0;
                            if (i2 == 0) {
                                this.formatStartIndex = i;
                            } else if (i2 == 1) {
                                this.formatEndIndex = i;
                            } else if (i2 == 2) {
                                this.formatTextIndex = i;
                            }
                        }
                    }
                } else if (toLowerInvariant.equals("text")) {
                    i2 = 2;
                    if (i2 == 0) {
                        this.formatStartIndex = i;
                    } else if (i2 == 1) {
                        this.formatEndIndex = i;
                    } else if (i2 == 2) {
                        this.formatTextIndex = i;
                    }
                }
            } else if (toLowerInvariant.equals(TtmlNode.END)) {
                i2 = 1;
                if (i2 == 0) {
                    this.formatStartIndex = i;
                } else if (i2 == 1) {
                    this.formatEndIndex = i;
                } else if (i2 == 2) {
                    this.formatTextIndex = i;
                }
            }
            i2 = -1;
            if (i2 == 0) {
                this.formatStartIndex = i;
            } else if (i2 == 1) {
                this.formatEndIndex = i;
            } else if (i2 == 2) {
                this.formatTextIndex = i;
            }
        }
        if (this.formatStartIndex == -1 || this.formatEndIndex == -1 || this.formatTextIndex == -1) {
            this.formatKeyCount = 0;
        }
    }

    private void parseDialogueLine(String str, List<Cue> list, LongArray longArray) {
        int i = this.formatKeyCount;
        String str2 = TAG;
        if (i == 0) {
            list = new StringBuilder();
            list.append("Skipping dialogue line before complete format: ");
            list.append(str);
            Log.w(str2, list.toString());
            return;
        }
        String[] split = str.substring(10).split(",", this.formatKeyCount);
        if (split.length != this.formatKeyCount) {
            list = new StringBuilder();
            list.append("Skipping dialogue line with fewer columns than format: ");
            list.append(str);
            Log.w(str2, list.toString());
            return;
        }
        long parseTimecodeUs = parseTimecodeUs(split[this.formatStartIndex]);
        String str3 = "Skipping invalid timing: ";
        if (parseTimecodeUs == C.TIME_UNSET) {
            list = new StringBuilder();
            list.append(str3);
            list.append(str);
            Log.w(str2, list.toString());
            return;
        }
        long j;
        String str4 = split[this.formatEndIndex];
        if (str4.trim().isEmpty()) {
            j = C.TIME_UNSET;
        } else {
            j = parseTimecodeUs(str4);
            if (j == C.TIME_UNSET) {
                list = new StringBuilder();
                list.append(str3);
                list.append(str);
                Log.w(str2, list.toString());
                return;
            }
        }
        str = split[this.formatTextIndex].replaceAll("\\{.*?\\}", "");
        String str5 = IOUtils.LINE_SEPARATOR_UNIX;
        list.add(new Cue(str.replaceAll("\\\\N", str5).replaceAll("\\\\n", str5)));
        longArray.add(parseTimecodeUs);
        if (j != C.TIME_UNSET) {
            list.add(null);
            longArray.add(j);
        }
    }

    public static long parseTimecodeUs(String str) {
        str = SSA_TIMECODE_PATTERN.matcher(str);
        if (str.matches()) {
            return (((((Long.parseLong(str.group(1)) * 60) * 60) * 1000000) + ((Long.parseLong(str.group(2)) * 60) * 1000000)) + (Long.parseLong(str.group(3)) * 1000000)) + (Long.parseLong(str.group(4)) * 10000);
        }
        return C.TIME_UNSET;
    }
}
