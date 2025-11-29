package com.google.zxing.oned.rss.expanded;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.detector.MathUtils;
import com.google.zxing.oned.OneDReader;
import com.google.zxing.oned.rss.AbstractRSSReader;
import com.google.zxing.oned.rss.DataCharacter;
import com.google.zxing.oned.rss.FinderPattern;
import com.google.zxing.oned.rss.RSSUtils;
import com.google.zxing.oned.rss.expanded.decoders.AbstractExpandedDecoder;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import io.agora.rtc.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class RSSExpandedReader extends AbstractRSSReader {
    private static final int[] EVEN_TOTAL_SUBSET = new int[]{4, 20, 52, 104, 204};
    private static final int[][] FINDER_PATTERNS = new int[][]{new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};
    private static final int[][] FINDER_PATTERN_SEQUENCES = new int[][]{new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};
    private static final int FINDER_PAT_A = 0;
    private static final int FINDER_PAT_B = 1;
    private static final int FINDER_PAT_C = 2;
    private static final int FINDER_PAT_D = 3;
    private static final int FINDER_PAT_E = 4;
    private static final int FINDER_PAT_F = 5;
    private static final int[] GSUM = new int[]{0, 348, 1388, 2948, 3988};
    private static final int MAX_PAIRS = 11;
    private static final int[] SYMBOL_WIDEST = new int[]{7, 5, 4, 3, 1};
    private static final int[][] WEIGHTS = new int[][]{new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, ErrorCode.NEEDDOWNLOAD_4, 7, 21, 63}, new int[]{PsExtractor.PRIVATE_STREAM_1, ErrorCode.NEEDDOWNLOAD_6, 13, 39, 117, ErrorCode.NEEDDOWNLOAD_1, ErrorCode.DEXOPT_EXCEPTION, 205}, new int[]{193, 157, 49, ErrorCode.NEEDDOWNLOAD_8, 19, 57, ErrorCode.NEEDDOWNLOAD_FALSE_1, 91}, new int[]{62, 186, 136, 197, ErrorCode.STARTDOWNLOAD_10, 85, 44, 132}, new int[]{185, 133, 188, ErrorCode.NEEDDOWNLOAD_3, 4, 12, 36, 108}, new int[]{113, 128, ErrorCode.NEEDDOWNLOAD_FALSE_3, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED}, new int[]{46, TsExtractor.TS_STREAM_TYPE_DTS, 203, 187, 139, 206, 196, 166}, new int[]{76, 17, 51, Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, 37, 111, 122, 155}, new int[]{43, 129, ErrorCode.NEEDDOWNLOAD_FALSE_6, 106, 107, 110, 119, ErrorCode.NEEDDOWNLOAD_7}, new int[]{16, 48, 144, 10, 30, 90, 59, ErrorCode.NONEEDDOWNLOAD_OTHER_PROCESS_DOWNLOADING}, new int[]{109, 116, 137, 200, 178, 112, 125, 164}, new int[]{70, ErrorCode.ROM_NOT_ENOUGH, 208, 202, 184, 130, 179, 115}, new int[]{134, 191, Constants.ERR_PUBLISH_STREAM_CDN_ERROR, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, ErrorCode.NEEDDOWNLOAD_FALSE_2, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, Constants.ERR_PUBLISH_STREAM_INTERNAL_SERVER_ERROR, 40}, new int[]{120, ErrorCode.NEEDDOWNLOAD_10, 25, 75, 14, 42, 126, ErrorCode.STARTDOWNLOAD_8}, new int[]{79, 26, 78, 23, 69, 207, 199, ErrorCode.NEEDDOWNLOAD_FALSE_5}, new int[]{103, 98, 83, 38, 114, 131, 182, 124}, new int[]{161, 61, 183, 127, ErrorCode.NEEDDOWNLOAD_TRUE, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, TsExtractor.TS_STREAM_TYPE_E_AC3, 194, ErrorCode.STARTDOWNLOAD_1, 58, ErrorCode.NEEDDOWNLOAD_FALSE_4, 100, 89}};
    private final List<ExpandedPair> pairs = new ArrayList(11);
    private final List<ExpandedRow> rows = new ArrayList();
    private final int[] startEnd = new int[2];
    private boolean startFromEven;

    private java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> checkRows(boolean r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.google.zxing.oned.rss.expanded.RSSExpandedReader.checkRows(boolean):java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair>
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = r3.rows;
        r0 = r0.size();
        r1 = 0;
        r2 = 25;
        if (r0 <= r2) goto L_0x0011;
        r4 = r3.rows;
        r4.clear();
        return r1;
        r0 = r3.pairs;
        r0.clear();
        if (r4 == 0) goto L_0x001d;
        r0 = r3.rows;
        java.util.Collections.reverse(r0);
        r0 = new java.util.ArrayList;
        r0.<init>();
        r2 = 0;
        r1 = r3.checkRows(r0, r2);
        goto L_0x0029;
        if (r4 == 0) goto L_0x0030;
        r4 = r3.rows;
        java.util.Collections.reverse(r4);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.checkRows(boolean):java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair>");
    }

    public com.google.zxing.Result decodeRow(int r1, com.google.zxing.common.BitArray r2, java.util.Map<com.google.zxing.DecodeHintType, ?> r3) throws com.google.zxing.NotFoundException, com.google.zxing.FormatException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r3 = r0.pairs;
        r3.clear();
        r3 = 0;
        r0.startFromEven = r3;
        r3 = r0.decodeRow2pairs(r1, r2);	 Catch:{ NotFoundException -> 0x0011 }
        r1 = constructResult(r3);	 Catch:{ NotFoundException -> 0x0011 }
        return r1;
    L_0x0011:
        r3 = r0.pairs;
        r3.clear();
        r3 = 1;
        r0.startFromEven = r3;
        r1 = r0.decodeRow2pairs(r1, r2);
        r1 = constructResult(r1);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.decodeRow(int, com.google.zxing.common.BitArray, java.util.Map):com.google.zxing.Result");
    }

    public void reset() {
        this.pairs.clear();
        this.rows.clear();
    }

    List<ExpandedPair> decodeRow2pairs(int i, BitArray bitArray) throws NotFoundException {
        while (true) {
            try {
                this.pairs.add(retrieveNextPair(bitArray, this.pairs, i));
            } catch (BitArray bitArray2) {
                if (this.pairs.isEmpty()) {
                    throw bitArray2;
                } else if (checkChecksum() != null) {
                    return this.pairs;
                } else {
                    bitArray2 = this.rows.isEmpty() ^ 1;
                    storeRow(i, false);
                    if (bitArray2 != null) {
                        i = checkRows(false);
                        if (i != 0) {
                            return i;
                        }
                        i = checkRows(true);
                        if (i != 0) {
                            return i;
                        }
                    }
                    throw NotFoundException.getNotFoundInstance();
                }
            }
        }
    }

    private java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> checkRows(java.util.List<com.google.zxing.oned.rss.expanded.ExpandedRow> r5, int r6) throws com.google.zxing.NotFoundException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
    L_0x0000:
        r0 = r4.rows;
        r0 = r0.size();
        if (r6 >= r0) goto L_0x005e;
    L_0x0008:
        r0 = r4.rows;
        r0 = r0.get(r6);
        r0 = (com.google.zxing.oned.rss.expanded.ExpandedRow) r0;
        r1 = r4.pairs;
        r1.clear();
        r1 = r5.iterator();
    L_0x0019:
        r2 = r1.hasNext();
        if (r2 == 0) goto L_0x002f;
    L_0x001f:
        r2 = r1.next();
        r2 = (com.google.zxing.oned.rss.expanded.ExpandedRow) r2;
        r3 = r4.pairs;
        r2 = r2.getPairs();
        r3.addAll(r2);
        goto L_0x0019;
    L_0x002f:
        r1 = r4.pairs;
        r2 = r0.getPairs();
        r1.addAll(r2);
        r1 = r4.pairs;
        r1 = isValidSequence(r1);
        if (r1 == 0) goto L_0x005b;
    L_0x0040:
        r1 = r4.checkChecksum();
        if (r1 == 0) goto L_0x0049;
    L_0x0046:
        r5 = r4.pairs;
        return r5;
    L_0x0049:
        r1 = new java.util.ArrayList;
        r1.<init>();
        r1.addAll(r5);
        r1.add(r0);
        r0 = r6 + 1;
        r5 = r4.checkRows(r1, r0);	 Catch:{ NotFoundException -> 0x005b }
        return r5;
    L_0x005b:
        r6 = r6 + 1;
        goto L_0x0000;
    L_0x005e:
        r5 = com.google.zxing.NotFoundException.getNotFoundInstance();
        goto L_0x0064;
    L_0x0063:
        throw r5;
    L_0x0064:
        goto L_0x0063;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.checkRows(java.util.List, int):java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair>");
    }

    private static boolean isValidSequence(List<ExpandedPair> list) {
        for (int[] iArr : FINDER_PATTERN_SEQUENCES) {
            if (list.size() <= iArr.length) {
                Object obj;
                for (int i = 0; i < list.size(); i++) {
                    if (((ExpandedPair) list.get(i)).getFinderPattern().getValue() != iArr[i]) {
                        obj = null;
                        break;
                    }
                }
                obj = 1;
                if (obj != null) {
                    return true;
                }
            }
        }
        return false;
    }

    private void storeRow(int i, boolean z) {
        boolean z2 = false;
        int i2 = 0;
        boolean z3 = false;
        while (i2 < this.rows.size()) {
            ExpandedRow expandedRow = (ExpandedRow) this.rows.get(i2);
            if (expandedRow.getRowNumber() > i) {
                z2 = expandedRow.isEquivalent(this.pairs);
                break;
            } else {
                z3 = expandedRow.isEquivalent(this.pairs);
                i2++;
            }
        }
        if (!z2) {
            if (!z3) {
                if (!isPartialRow(this.pairs, this.rows)) {
                    this.rows.add(i2, new ExpandedRow(this.pairs, i, z));
                    removePartialRows(this.pairs, this.rows);
                }
            }
        }
    }

    private static void removePartialRows(List<ExpandedPair> list, List<ExpandedRow> list2) {
        list2 = list2.iterator();
        while (list2.hasNext()) {
            ExpandedRow expandedRow = (ExpandedRow) list2.next();
            if (expandedRow.getPairs().size() != list.size()) {
                Object obj;
                Iterator it = expandedRow.getPairs().iterator();
                Object obj2;
                do {
                    obj = null;
                    obj2 = 1;
                    if (!it.hasNext()) {
                        obj = 1;
                        break;
                    }
                    ExpandedPair expandedPair = (ExpandedPair) it.next();
                    for (ExpandedPair equals : list) {
                        if (expandedPair.equals(equals)) {
                            continue;
                            break;
                        }
                    }
                    obj2 = null;
                    continue;
                } while (obj2 != null);
                if (obj != null) {
                    list2.remove();
                }
            }
        }
    }

    private static boolean isPartialRow(Iterable<ExpandedPair> iterable, Iterable<ExpandedRow> iterable2) {
        iterable2 = iterable2.iterator();
        boolean z;
        do {
            z = false;
            if (!iterable2.hasNext()) {
                return false;
            }
            ExpandedRow expandedRow = (ExpandedRow) iterable2.next();
            for (ExpandedPair expandedPair : iterable) {
                Object obj;
                for (ExpandedPair equals : expandedRow.getPairs()) {
                    if (expandedPair.equals(equals)) {
                        obj = 1;
                        continue;
                        break;
                    }
                }
                obj = null;
                continue;
                if (obj == null) {
                    continue;
                    break;
                }
            }
            z = true;
            continue;
        } while (!z);
        return true;
    }

    List<ExpandedRow> getRows() {
        return this.rows;
    }

    static Result constructResult(List<ExpandedPair> list) throws NotFoundException, FormatException {
        String parseInformation = AbstractExpandedDecoder.createDecoder(BitArrayBuilder.buildBitArray(list)).parseInformation();
        ResultPoint[] resultPoints = ((ExpandedPair) list.get(0)).getFinderPattern().getResultPoints();
        list = ((ExpandedPair) list.get(list.size() - 1)).getFinderPattern().getResultPoints();
        return new Result(parseInformation, null, new ResultPoint[]{resultPoints[0], resultPoints[1], list[0], list[1]}, BarcodeFormat.RSS_EXPANDED);
    }

    private boolean checkChecksum() {
        ExpandedPair expandedPair = (ExpandedPair) this.pairs.get(0);
        DataCharacter leftChar = expandedPair.getLeftChar();
        DataCharacter rightChar = expandedPair.getRightChar();
        if (rightChar == null) {
            return false;
        }
        int checksumPortion = rightChar.getChecksumPortion();
        int i = 2;
        for (int i2 = 1; i2 < this.pairs.size(); i2++) {
            ExpandedPair expandedPair2 = (ExpandedPair) this.pairs.get(i2);
            checksumPortion += expandedPair2.getLeftChar().getChecksumPortion();
            i++;
            DataCharacter rightChar2 = expandedPair2.getRightChar();
            if (rightChar2 != null) {
                checksumPortion += rightChar2.getChecksumPortion();
                i++;
            }
        }
        if (((i - 4) * 211) + (checksumPortion % 211) == leftChar.getValue()) {
            return true;
        }
        return false;
    }

    private static int getNextSecondBar(BitArray bitArray, int i) {
        if (bitArray.get(i)) {
            return bitArray.getNextSet(bitArray.getNextUnset(i));
        }
        return bitArray.getNextUnset(bitArray.getNextSet(i));
    }

    com.google.zxing.oned.rss.expanded.ExpandedPair retrieveNextPair(com.google.zxing.common.BitArray r7, java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r8, int r9) throws com.google.zxing.NotFoundException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = r8.size();
        r0 = r0 % 2;
        r1 = 0;
        r2 = 1;
        if (r0 != 0) goto L_0x000c;
    L_0x000a:
        r0 = 1;
        goto L_0x000d;
    L_0x000c:
        r0 = 0;
    L_0x000d:
        r3 = r6.startFromEven;
        if (r3 == 0) goto L_0x0013;
    L_0x0011:
        r0 = r0 ^ 1;
    L_0x0013:
        r3 = -1;
        r4 = 1;
    L_0x0015:
        r6.findNextPair(r7, r8, r3);
        r5 = r6.parseFoundFinderPattern(r7, r9, r0);
        if (r5 != 0) goto L_0x0027;
    L_0x001e:
        r3 = r6.startEnd;
        r3 = r3[r1];
        r3 = getNextSecondBar(r7, r3);
        goto L_0x0028;
    L_0x0027:
        r4 = 0;
    L_0x0028:
        if (r4 != 0) goto L_0x0015;
    L_0x002a:
        r9 = r6.decodeDataCharacter(r7, r5, r0, r2);
        r3 = r8.isEmpty();
        if (r3 != 0) goto L_0x004b;
    L_0x0034:
        r3 = r8.size();
        r3 = r3 - r2;
        r8 = r8.get(r3);
        r8 = (com.google.zxing.oned.rss.expanded.ExpandedPair) r8;
        r8 = r8.mustBeLast();
        if (r8 != 0) goto L_0x0046;
    L_0x0045:
        goto L_0x004b;
    L_0x0046:
        r7 = com.google.zxing.NotFoundException.getNotFoundInstance();
        throw r7;
    L_0x004b:
        r7 = r6.decodeDataCharacter(r7, r5, r0, r1);	 Catch:{ NotFoundException -> 0x0050 }
        goto L_0x0051;
    L_0x0050:
        r7 = 0;
    L_0x0051:
        r8 = new com.google.zxing.oned.rss.expanded.ExpandedPair;
        r8.<init>(r9, r7, r5, r2);
        return r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.retrieveNextPair(com.google.zxing.common.BitArray, java.util.List, int):com.google.zxing.oned.rss.expanded.ExpandedPair");
    }

    private void findNextPair(BitArray bitArray, List<ExpandedPair> list, int i) throws NotFoundException {
        int[] decodeFinderCounters = getDecodeFinderCounters();
        decodeFinderCounters[0] = 0;
        decodeFinderCounters[1] = 0;
        decodeFinderCounters[2] = 0;
        decodeFinderCounters[3] = 0;
        int size = bitArray.getSize();
        if (i < 0) {
            if (list.isEmpty() != 0) {
                i = 0;
            } else {
                i = ((ExpandedPair) list.get(list.size() - 1)).getFinderPattern().getStartEnd()[1];
            }
        }
        list = list.size() % 2 != null ? true : null;
        if (this.startFromEven) {
            list ^= 1;
        }
        int i2 = 0;
        while (i < size) {
            i2 = bitArray.get(i) ^ 1;
            if (i2 == 0) {
                break;
            }
            i++;
        }
        int i3 = i;
        int i4 = 0;
        while (i < size) {
            if ((bitArray.get(i) ^ i2) != 0) {
                decodeFinderCounters[i4] = decodeFinderCounters[i4] + 1;
            } else {
                if (i4 == 3) {
                    if (list != null) {
                        reverseCounters(decodeFinderCounters);
                    }
                    if (AbstractRSSReader.isFinderPattern(decodeFinderCounters)) {
                        bitArray = this.startEnd;
                        bitArray[0] = i3;
                        bitArray[1] = i;
                        return;
                    }
                    if (list != null) {
                        reverseCounters(decodeFinderCounters);
                    }
                    i3 += decodeFinderCounters[0] + decodeFinderCounters[1];
                    decodeFinderCounters[0] = decodeFinderCounters[2];
                    decodeFinderCounters[1] = decodeFinderCounters[3];
                    decodeFinderCounters[2] = 0;
                    decodeFinderCounters[3] = 0;
                    i4--;
                } else {
                    i4++;
                }
                decodeFinderCounters[i4] = 1;
                i2 ^= 1;
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static void reverseCounters(int[] iArr) {
        int length = iArr.length;
        for (int i = 0; i < length / 2; i++) {
            int i2 = iArr[i];
            int i3 = (length - i) - 1;
            iArr[i] = iArr[i3];
            iArr[i3] = i2;
        }
    }

    private com.google.zxing.oned.rss.FinderPattern parseFoundFinderPattern(com.google.zxing.common.BitArray r9, int r10, boolean r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r0 = 0;
        r1 = 1;
        if (r11 == 0) goto L_0x0020;
    L_0x0004:
        r11 = r8.startEnd;
        r11 = r11[r0];
        r11 = r11 - r1;
    L_0x0009:
        if (r11 < 0) goto L_0x0014;
    L_0x000b:
        r2 = r9.get(r11);
        if (r2 != 0) goto L_0x0014;
    L_0x0011:
        r11 = r11 + -1;
        goto L_0x0009;
    L_0x0014:
        r11 = r11 + r1;
        r9 = r8.startEnd;
        r2 = r9[r0];
        r2 = r2 - r11;
        r9 = r9[r1];
        r6 = r9;
        r5 = r11;
        r11 = r2;
        goto L_0x0033;
    L_0x0020:
        r11 = r8.startEnd;
        r2 = r11[r0];
        r11 = r11[r1];
        r11 = r11 + r1;
        r9 = r9.getNextUnset(r11);
        r11 = r8.startEnd;
        r11 = r11[r1];
        r11 = r9 - r11;
        r6 = r9;
        r5 = r2;
    L_0x0033:
        r9 = r8.getDecodeFinderCounters();
        r2 = r9.length;
        r2 = r2 - r1;
        java.lang.System.arraycopy(r9, r0, r9, r1, r2);
        r9[r0] = r11;
        r11 = FINDER_PATTERNS;	 Catch:{ NotFoundException -> 0x0053 }
        r3 = com.google.zxing.oned.rss.AbstractRSSReader.parseFinderValue(r9, r11);	 Catch:{ NotFoundException -> 0x0053 }
        r9 = new com.google.zxing.oned.rss.FinderPattern;
        r11 = 2;
        r4 = new int[r11];
        r4[r0] = r5;
        r4[r1] = r6;
        r2 = r9;
        r7 = r10;
        r2.<init>(r3, r4, r5, r6, r7);
        return r9;
    L_0x0053:
        r9 = 0;
        return r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.parseFoundFinderPattern(com.google.zxing.common.BitArray, int, boolean):com.google.zxing.oned.rss.FinderPattern");
    }

    DataCharacter decodeDataCharacter(BitArray bitArray, FinderPattern finderPattern, boolean z, boolean z2) throws NotFoundException {
        int i;
        int length;
        BitArray bitArray2 = bitArray;
        int[] dataCharacterCounters = getDataCharacterCounters();
        dataCharacterCounters[0] = 0;
        dataCharacterCounters[1] = 0;
        dataCharacterCounters[2] = 0;
        dataCharacterCounters[3] = 0;
        dataCharacterCounters[4] = 0;
        dataCharacterCounters[5] = 0;
        dataCharacterCounters[6] = 0;
        dataCharacterCounters[7] = 0;
        if (z2) {
            OneDReader.recordPatternInReverse(bitArray2, finderPattern.getStartEnd()[0], dataCharacterCounters);
        } else {
            OneDReader.recordPattern(bitArray2, finderPattern.getStartEnd()[1], dataCharacterCounters);
            i = 0;
            for (length = dataCharacterCounters.length - 1; i < length; length--) {
                int i2 = dataCharacterCounters[i];
                dataCharacterCounters[i] = dataCharacterCounters[length];
                dataCharacterCounters[length] = i2;
                i++;
            }
        }
        float sum = ((float) MathUtils.sum(dataCharacterCounters)) / 17.0f;
        float f = ((float) (finderPattern.getStartEnd()[1] - finderPattern.getStartEnd()[0])) / 15.0f;
        if (Math.abs(sum - f) / f <= 0.3f) {
            int i3;
            int[] oddCounts = getOddCounts();
            int[] evenCounts = getEvenCounts();
            float[] oddRoundingErrors = getOddRoundingErrors();
            float[] evenRoundingErrors = getEvenRoundingErrors();
            for (i3 = 0; i3 < dataCharacterCounters.length; i3++) {
                float f2 = (((float) dataCharacterCounters[i3]) * 1.0f) / sum;
                int i4 = (int) (0.5f + f2);
                if (i4 <= 0) {
                    if (f2 >= 0.3f) {
                        i4 = 1;
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                } else if (i4 > 8) {
                    if (f2 <= 8.7f) {
                        i4 = 8;
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                }
                int i5 = i3 / 2;
                if ((i3 & 1) == 0) {
                    oddCounts[i5] = i4;
                    oddRoundingErrors[i5] = f2 - ((float) i4);
                } else {
                    evenCounts[i5] = i4;
                    evenRoundingErrors[i5] = f2 - ((float) i4);
                }
            }
            adjustOddEvenCounts(17);
            i = (((finderPattern.getValue() * 4) + (z ? 0 : 2)) + (z2 ^ 1)) - 1;
            int i6 = 0;
            int i7 = 0;
            for (length = oddCounts.length - 1; length >= 0; length--) {
                if (isNotA1left(finderPattern, z, z2)) {
                    i6 += oddCounts[length] * WEIGHTS[i][length * 2];
                }
                i7 += oddCounts[length];
            }
            i3 = 0;
            for (length = evenCounts.length - 1; length >= 0; length--) {
                if (isNotA1left(finderPattern, z, z2)) {
                    i3 += evenCounts[length] * WEIGHTS[i][(length * 2) + 1];
                }
            }
            i6 += i3;
            if ((i7 & 1) != 0 || i7 > 13 || i7 < 4) {
                throw NotFoundException.getNotFoundInstance();
            }
            i = (13 - i7) / 2;
            int i8 = SYMBOL_WIDEST[i];
            int i9 = 9 - i8;
            return new DataCharacter(((RSSUtils.getRSSvalue(oddCounts, i8, true) * EVEN_TOTAL_SUBSET[i]) + RSSUtils.getRSSvalue(evenCounts, i9, false)) + GSUM[i], i6);
        }
        RSSExpandedReader rSSExpandedReader = this;
        throw NotFoundException.getNotFoundInstance();
    }

    private static boolean isNotA1left(FinderPattern finderPattern, boolean z, boolean z2) {
        if (finderPattern.getValue() == null && z) {
            if (z2) {
                return null;
            }
        }
        return true;
    }

    private void adjustOddEvenCounts(int i) throws NotFoundException {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        int i2;
        int sum = MathUtils.sum(getOddCounts());
        int sum2 = MathUtils.sum(getEvenCounts());
        Object obj5 = null;
        if (sum > 13) {
            obj = 1;
        } else {
            obj = null;
            if (sum < 4) {
                obj2 = 1;
                if (sum2 <= 13) {
                    obj3 = null;
                    obj4 = 1;
                } else {
                    obj3 = sum2 >= 4 ? 1 : null;
                    obj4 = null;
                }
                i2 = (sum + sum2) - i;
                i = (sum & 1) != 1 ? 1 : 0;
                if ((sum2 & 1) == 0) {
                    obj5 = 1;
                }
                if (i2 == 1) {
                    if (i2 != -1) {
                        if (i == 0) {
                            if (obj5 != null) {
                                throw NotFoundException.getNotFoundInstance();
                            }
                        } else if (obj5 == null) {
                            obj3 = 1;
                            if (obj2 != null) {
                                if (obj != null) {
                                    throw NotFoundException.getNotFoundInstance();
                                }
                                AbstractRSSReader.increment(getOddCounts(), getOddRoundingErrors());
                            }
                            if (obj != null) {
                                AbstractRSSReader.decrement(getOddCounts(), getOddRoundingErrors());
                            }
                            if (obj3 != null) {
                                if (obj4 != null) {
                                    throw NotFoundException.getNotFoundInstance();
                                }
                                AbstractRSSReader.increment(getEvenCounts(), getOddRoundingErrors());
                            }
                            if (obj4 != null) {
                                AbstractRSSReader.decrement(getEvenCounts(), getEvenRoundingErrors());
                            }
                        } else {
                            throw NotFoundException.getNotFoundInstance();
                        }
                    } else if (i2 == 0) {
                        throw NotFoundException.getNotFoundInstance();
                    } else if (i != 0) {
                        if (obj5 != null) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        if (obj2 != null) {
                            if (obj != null) {
                                AbstractRSSReader.increment(getOddCounts(), getOddRoundingErrors());
                            } else {
                                throw NotFoundException.getNotFoundInstance();
                            }
                        }
                        if (obj != null) {
                            AbstractRSSReader.decrement(getOddCounts(), getOddRoundingErrors());
                        }
                        if (obj3 != null) {
                            if (obj4 != null) {
                                AbstractRSSReader.increment(getEvenCounts(), getOddRoundingErrors());
                            } else {
                                throw NotFoundException.getNotFoundInstance();
                            }
                        }
                        if (obj4 != null) {
                            AbstractRSSReader.decrement(getEvenCounts(), getEvenRoundingErrors());
                        }
                    } else if (obj5 != null) {
                        throw NotFoundException.getNotFoundInstance();
                    } else if (sum >= sum2) {
                        obj4 = 1;
                    } else {
                        obj3 = 1;
                    }
                    obj2 = 1;
                    if (obj2 != null) {
                        if (obj != null) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        AbstractRSSReader.increment(getOddCounts(), getOddRoundingErrors());
                    }
                    if (obj != null) {
                        AbstractRSSReader.decrement(getOddCounts(), getOddRoundingErrors());
                    }
                    if (obj3 != null) {
                        if (obj4 != null) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        AbstractRSSReader.increment(getEvenCounts(), getOddRoundingErrors());
                    }
                    if (obj4 != null) {
                        AbstractRSSReader.decrement(getEvenCounts(), getEvenRoundingErrors());
                    }
                } else if (i == 0) {
                    if (obj5 != null) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                } else if (obj5 == null) {
                    obj4 = 1;
                    if (obj2 != null) {
                        if (obj != null) {
                            AbstractRSSReader.increment(getOddCounts(), getOddRoundingErrors());
                        } else {
                            throw NotFoundException.getNotFoundInstance();
                        }
                    }
                    if (obj != null) {
                        AbstractRSSReader.decrement(getOddCounts(), getOddRoundingErrors());
                    }
                    if (obj3 != null) {
                        if (obj4 != null) {
                            AbstractRSSReader.increment(getEvenCounts(), getOddRoundingErrors());
                        } else {
                            throw NotFoundException.getNotFoundInstance();
                        }
                    }
                    if (obj4 != null) {
                        AbstractRSSReader.decrement(getEvenCounts(), getEvenRoundingErrors());
                    }
                } else {
                    throw NotFoundException.getNotFoundInstance();
                }
                obj = 1;
                if (obj2 != null) {
                    if (obj != null) {
                        AbstractRSSReader.increment(getOddCounts(), getOddRoundingErrors());
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                }
                if (obj != null) {
                    AbstractRSSReader.decrement(getOddCounts(), getOddRoundingErrors());
                }
                if (obj3 != null) {
                    if (obj4 != null) {
                        AbstractRSSReader.increment(getEvenCounts(), getOddRoundingErrors());
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                }
                if (obj4 != null) {
                    AbstractRSSReader.decrement(getEvenCounts(), getEvenRoundingErrors());
                }
            }
        }
        obj2 = null;
        if (sum2 <= 13) {
            if (sum2 >= 4) {
            }
            obj4 = null;
        } else {
            obj3 = null;
            obj4 = 1;
        }
        i2 = (sum + sum2) - i;
        if ((sum & 1) != 1) {
        }
        if ((sum2 & 1) == 0) {
            obj5 = 1;
        }
        if (i2 == 1) {
            if (i2 != -1) {
                if (i2 == 0) {
                    throw NotFoundException.getNotFoundInstance();
                } else if (i != 0) {
                    if (obj5 != null) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    if (obj2 != null) {
                        if (obj != null) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        AbstractRSSReader.increment(getOddCounts(), getOddRoundingErrors());
                    }
                    if (obj != null) {
                        AbstractRSSReader.decrement(getOddCounts(), getOddRoundingErrors());
                    }
                    if (obj3 != null) {
                        if (obj4 != null) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        AbstractRSSReader.increment(getEvenCounts(), getOddRoundingErrors());
                    }
                    if (obj4 != null) {
                        AbstractRSSReader.decrement(getEvenCounts(), getEvenRoundingErrors());
                    }
                } else if (obj5 != null) {
                    throw NotFoundException.getNotFoundInstance();
                } else if (sum >= sum2) {
                    obj3 = 1;
                } else {
                    obj4 = 1;
                }
            } else if (i == 0) {
                if (obj5 == null) {
                    throw NotFoundException.getNotFoundInstance();
                }
                obj3 = 1;
                if (obj2 != null) {
                    if (obj != null) {
                        AbstractRSSReader.increment(getOddCounts(), getOddRoundingErrors());
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                }
                if (obj != null) {
                    AbstractRSSReader.decrement(getOddCounts(), getOddRoundingErrors());
                }
                if (obj3 != null) {
                    if (obj4 != null) {
                        AbstractRSSReader.increment(getEvenCounts(), getOddRoundingErrors());
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                }
                if (obj4 != null) {
                    AbstractRSSReader.decrement(getEvenCounts(), getEvenRoundingErrors());
                }
            } else if (obj5 != null) {
                throw NotFoundException.getNotFoundInstance();
            }
            obj2 = 1;
            if (obj2 != null) {
                if (obj != null) {
                    throw NotFoundException.getNotFoundInstance();
                }
                AbstractRSSReader.increment(getOddCounts(), getOddRoundingErrors());
            }
            if (obj != null) {
                AbstractRSSReader.decrement(getOddCounts(), getOddRoundingErrors());
            }
            if (obj3 != null) {
                if (obj4 != null) {
                    throw NotFoundException.getNotFoundInstance();
                }
                AbstractRSSReader.increment(getEvenCounts(), getOddRoundingErrors());
            }
            if (obj4 != null) {
                AbstractRSSReader.decrement(getEvenCounts(), getEvenRoundingErrors());
            }
        } else if (i == 0) {
            if (obj5 == null) {
                throw NotFoundException.getNotFoundInstance();
            }
            obj4 = 1;
            if (obj2 != null) {
                if (obj != null) {
                    AbstractRSSReader.increment(getOddCounts(), getOddRoundingErrors());
                } else {
                    throw NotFoundException.getNotFoundInstance();
                }
            }
            if (obj != null) {
                AbstractRSSReader.decrement(getOddCounts(), getOddRoundingErrors());
            }
            if (obj3 != null) {
                if (obj4 != null) {
                    AbstractRSSReader.increment(getEvenCounts(), getOddRoundingErrors());
                } else {
                    throw NotFoundException.getNotFoundInstance();
                }
            }
            if (obj4 != null) {
                AbstractRSSReader.decrement(getEvenCounts(), getEvenRoundingErrors());
            }
        } else if (obj5 != null) {
            throw NotFoundException.getNotFoundInstance();
        }
        obj = 1;
        if (obj2 != null) {
            if (obj != null) {
                throw NotFoundException.getNotFoundInstance();
            }
            AbstractRSSReader.increment(getOddCounts(), getOddRoundingErrors());
        }
        if (obj != null) {
            AbstractRSSReader.decrement(getOddCounts(), getOddRoundingErrors());
        }
        if (obj3 != null) {
            if (obj4 != null) {
                throw NotFoundException.getNotFoundInstance();
            }
            AbstractRSSReader.increment(getEvenCounts(), getOddRoundingErrors());
        }
        if (obj4 != null) {
            AbstractRSSReader.decrement(getEvenCounts(), getEvenRoundingErrors());
        }
    }
}
