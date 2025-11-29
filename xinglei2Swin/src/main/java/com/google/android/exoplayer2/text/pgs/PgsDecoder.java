package com.google.android.exoplayer2.text.pgs;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.zip.Inflater;

public final class PgsDecoder extends SimpleSubtitleDecoder {
    private static final byte INFLATE_HEADER = (byte) 120;
    private static final int SECTION_TYPE_BITMAP_PICTURE = 21;
    private static final int SECTION_TYPE_END = 128;
    private static final int SECTION_TYPE_IDENTIFIER = 22;
    private static final int SECTION_TYPE_PALETTE = 20;
    private final ParsableByteArray buffer = new ParsableByteArray();
    private final PgsDecoder$CueBuilder cueBuilder = new PgsDecoder$CueBuilder();
    private byte[] inflatedData;
    private int inflatedDataSize;
    private Inflater inflater;

    public PgsDecoder() {
        super("PgsDecoder");
    }

    protected Subtitle decode(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        if (maybeInflateData(bArr, i)) {
            this.buffer.reset(this.inflatedData, this.inflatedDataSize);
        } else {
            this.buffer.reset(bArr, i);
        }
        this.cueBuilder.reset();
        bArr = new ArrayList();
        while (this.buffer.bytesLeft() >= true) {
            i = readNextSection(this.buffer, this.cueBuilder);
            if (i != 0) {
                bArr.add(i);
            }
        }
        return new PgsSubtitle(Collections.unmodifiableList(bArr));
    }

    private boolean maybeInflateData(byte[] r6, int r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = 0;
        if (r7 == 0) goto L_0x007a;
    L_0x0003:
        r1 = r6[r0];
        r2 = 120; // 0x78 float:1.68E-43 double:5.93E-322;
        if (r1 == r2) goto L_0x000a;
    L_0x0009:
        goto L_0x007a;
    L_0x000a:
        r1 = r5.inflater;
        if (r1 != 0) goto L_0x0019;
    L_0x000e:
        r1 = new java.util.zip.Inflater;
        r1.<init>();
        r5.inflater = r1;
        r1 = new byte[r7];
        r5.inflatedData = r1;
    L_0x0019:
        r5.inflatedDataSize = r0;
        r1 = r5.inflater;
        r1.setInput(r6, r0, r7);
    L_0x0020:
        r6 = r5.inflater;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r6 = r6.finished();	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        if (r6 != 0) goto L_0x0062;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
    L_0x0028:
        r6 = r5.inflater;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r6 = r6.needsDictionary();	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        if (r6 != 0) goto L_0x0062;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
    L_0x0030:
        r6 = r5.inflater;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r6 = r6.needsInput();	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        if (r6 != 0) goto L_0x0062;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
    L_0x0038:
        r6 = r5.inflatedDataSize;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r7 = r5.inflatedData;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r7 = r7.length;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        if (r6 != r7) goto L_0x004c;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
    L_0x003f:
        r6 = r5.inflatedData;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r7 = r5.inflatedData;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r7 = r7.length;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r7 = r7 * 2;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r6 = java.util.Arrays.copyOf(r6, r7);	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r5.inflatedData = r6;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
    L_0x004c:
        r6 = r5.inflatedDataSize;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r7 = r5.inflater;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r1 = r5.inflatedData;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r2 = r5.inflatedDataSize;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r3 = r5.inflatedData;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r3 = r3.length;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r4 = r5.inflatedDataSize;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r3 = r3 - r4;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r7 = r7.inflate(r1, r2, r3);	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r6 = r6 + r7;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r5.inflatedDataSize = r6;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        goto L_0x0020;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
    L_0x0062:
        r6 = r5.inflater;	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r6 = r6.finished();	 Catch:{ DataFormatException -> 0x0075, all -> 0x006e }
        r7 = r5.inflater;
        r7.reset();
        return r6;
    L_0x006e:
        r6 = move-exception;
        r7 = r5.inflater;
        r7.reset();
        throw r6;
    L_0x0075:
        r6 = r5.inflater;
        r6.reset();
    L_0x007a:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.pgs.PgsDecoder.maybeInflateData(byte[], int):boolean");
    }

    private static Cue readNextSection(ParsableByteArray parsableByteArray, PgsDecoder$CueBuilder pgsDecoder$CueBuilder) {
        int limit = parsableByteArray.limit();
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        int readUnsignedShort = parsableByteArray.readUnsignedShort();
        int position = parsableByteArray.getPosition() + readUnsignedShort;
        Cue cue = null;
        if (position > limit) {
            parsableByteArray.setPosition(limit);
            return null;
        }
        if (readUnsignedByte != 128) {
            switch (readUnsignedByte) {
                case 20:
                    PgsDecoder$CueBuilder.access$000(pgsDecoder$CueBuilder, parsableByteArray, readUnsignedShort);
                    break;
                case 21:
                    PgsDecoder$CueBuilder.access$100(pgsDecoder$CueBuilder, parsableByteArray, readUnsignedShort);
                    break;
                case 22:
                    PgsDecoder$CueBuilder.access$200(pgsDecoder$CueBuilder, parsableByteArray, readUnsignedShort);
                    break;
                default:
                    break;
            }
        }
        cue = pgsDecoder$CueBuilder.build();
        pgsDecoder$CueBuilder.reset();
        parsableByteArray.setPosition(position);
        return cue;
    }
}
