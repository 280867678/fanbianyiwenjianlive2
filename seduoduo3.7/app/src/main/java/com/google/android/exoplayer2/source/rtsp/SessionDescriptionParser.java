package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.rtsp.MediaDescription;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.util.Assertions;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class SessionDescriptionParser {

    /* renamed from: a */
    public static final Pattern f17860a = Pattern.compile("([a-z])=\\s?(.+)");

    /* renamed from: b */
    public static final Pattern f17861b = Pattern.compile("([0-9A-Za-z-]+)(?::(.*))?");

    /* renamed from: c */
    public static final Pattern f17862c = Pattern.compile("(\\S+)\\s(\\S+)\\s(\\S+)\\s(\\S+)");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01d5, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.source.rtsp.SessionDescription m27077a(java.lang.String r12) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instructions count: 578
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.rtsp.SessionDescriptionParser.m27077a(java.lang.String):com.google.android.exoplayer2.source.rtsp.SessionDescription");
    }

    /* renamed from: b */
    public static MediaDescription.Builder m27076b(String str) throws ParserException {
        Matcher matcher = f17862c.matcher(str);
        if (!matcher.matches()) {
            String valueOf = String.valueOf(str);
            throw new ParserException(valueOf.length() != 0 ? "Malformed SDP media description line: ".concat(valueOf) : new String("Malformed SDP media description line: "));
        }
        String group = matcher.group(1);
        Assertions.m25717a(group);
        String str2 = group;
        String group2 = matcher.group(2);
        Assertions.m25717a(group2);
        String str3 = group2;
        String group3 = matcher.group(3);
        Assertions.m25717a(group3);
        String str4 = group3;
        String group4 = matcher.group(4);
        Assertions.m25717a(group4);
        try {
            return new MediaDescription.Builder(str2, Integer.parseInt(str3), str4, Integer.parseInt(group4));
        } catch (NumberFormatException e) {
            String valueOf2 = String.valueOf(str);
            throw new ParserException(valueOf2.length() != 0 ? "Malformed SDP media description line: ".concat(valueOf2) : new String("Malformed SDP media description line: "), e);
        }
    }

    /* renamed from: a */
    public static void m27078a(SessionDescription.Builder builder, MediaDescription.Builder builder2) throws ParserException {
        try {
            builder.m27100a(builder2.m27341a());
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw new ParserException(e);
        }
    }
}
