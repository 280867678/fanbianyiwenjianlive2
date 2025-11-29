package com.google.android.exoplayer2.text.subrip;

import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class SubripDecoder extends SimpleSubtitleDecoder {
    private static final String SUBRIP_TIMECODE = "(?:(\\d+):)?(\\d+):(\\d+),(\\d+)";
    private static final Pattern SUBRIP_TIMING_LINE = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+),(\\d+))\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+),(\\d+))?\\s*");
    private static final String TAG = "SubripDecoder";
    private final StringBuilder textBuilder = new StringBuilder();

    public SubripDecoder() {
        super(TAG);
    }

    protected com.google.android.exoplayer2.text.subrip.SubripSubtitle decode(byte[] r7, int r8, boolean r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r9 = "SubripDecoder";
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = new com.google.android.exoplayer2.util.LongArray;
        r1.<init>();
        r2 = new com.google.android.exoplayer2.util.ParsableByteArray;
        r2.<init>(r7, r8);
    L_0x0011:
        r7 = r2.readLine();
        if (r7 == 0) goto L_0x00c5;
    L_0x0017:
        r8 = r7.length();
        if (r8 != 0) goto L_0x001e;
    L_0x001d:
        goto L_0x0011;
    L_0x001e:
        java.lang.Integer.parseInt(r7);	 Catch:{ NumberFormatException -> 0x00af }
        r7 = r2.readLine();
        if (r7 != 0) goto L_0x002e;
    L_0x0027:
        r7 = "Unexpected end";
        android.util.Log.w(r9, r7);
        goto L_0x00c5;
    L_0x002e:
        r8 = SUBRIP_TIMING_LINE;
        r8 = r8.matcher(r7);
        r3 = r8.matches();
        if (r3 == 0) goto L_0x0099;
    L_0x003a:
        r7 = 1;
        r3 = parseTimecode(r8, r7);
        r1.add(r3);
        r3 = 6;
        r4 = r8.group(r3);
        r4 = android.text.TextUtils.isEmpty(r4);
        r5 = 0;
        if (r4 != 0) goto L_0x0056;
    L_0x004e:
        r3 = parseTimecode(r8, r3);
        r1.add(r3);
        goto L_0x0057;
    L_0x0056:
        r7 = 0;
    L_0x0057:
        r8 = r6.textBuilder;
        r8.setLength(r5);
    L_0x005c:
        r8 = r2.readLine();
        r3 = android.text.TextUtils.isEmpty(r8);
        if (r3 != 0) goto L_0x007f;
    L_0x0066:
        r3 = r6.textBuilder;
        r3 = r3.length();
        if (r3 <= 0) goto L_0x0075;
    L_0x006e:
        r3 = r6.textBuilder;
        r4 = "<br>";
        r3.append(r4);
    L_0x0075:
        r3 = r6.textBuilder;
        r8 = r8.trim();
        r3.append(r8);
        goto L_0x005c;
    L_0x007f:
        r8 = r6.textBuilder;
        r8 = r8.toString();
        r8 = android.text.Html.fromHtml(r8);
        r3 = new com.google.android.exoplayer2.text.Cue;
        r3.<init>(r8);
        r0.add(r3);
        if (r7 == 0) goto L_0x0011;
    L_0x0093:
        r7 = 0;
        r0.add(r7);
        goto L_0x0011;
    L_0x0099:
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r3 = "Skipping invalid timing: ";
        r8.append(r3);
        r8.append(r7);
        r7 = r8.toString();
        android.util.Log.w(r9, r7);
        goto L_0x0011;
    L_0x00af:
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r3 = "Skipping invalid index: ";
        r8.append(r3);
        r8.append(r7);
        r7 = r8.toString();
        android.util.Log.w(r9, r7);
        goto L_0x0011;
    L_0x00c5:
        r7 = r0.size();
        r7 = new com.google.android.exoplayer2.text.Cue[r7];
        r0.toArray(r7);
        r8 = r1.toArray();
        r9 = new com.google.android.exoplayer2.text.subrip.SubripSubtitle;
        r9.<init>(r7, r8);
        return r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.subrip.SubripDecoder.decode(byte[], int, boolean):com.google.android.exoplayer2.text.subrip.SubripSubtitle");
    }

    private static long parseTimecode(Matcher matcher, int i) {
        return ((((((Long.parseLong(matcher.group(i + 1)) * 60) * 60) * 1000) + ((Long.parseLong(matcher.group(i + 2)) * 60) * 1000)) + (Long.parseLong(matcher.group(i + 3)) * 1000)) + Long.parseLong(matcher.group(i + 4))) * 1000;
    }
}
