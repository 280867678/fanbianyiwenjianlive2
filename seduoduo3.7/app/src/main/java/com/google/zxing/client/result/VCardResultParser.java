package com.google.zxing.client.result;

import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class VCardResultParser extends ResultParser {

    /* renamed from: e */
    public static final Pattern f28146e = Pattern.compile("BEGIN:VCARD", 2);

    /* renamed from: f */
    public static final Pattern f28147f = Pattern.compile("\\d{4}-?\\d{2}-?\\d{2}");

    /* renamed from: g */
    public static final Pattern f28148g = Pattern.compile("\r\n[ \t]");

    /* renamed from: h */
    public static final Pattern f28149h = Pattern.compile("\\\\[nN]");

    /* renamed from: i */
    public static final Pattern f28150i = Pattern.compile("\\\\([,;\\\\])");

    /* renamed from: j */
    public static final Pattern f28151j = Pattern.compile("=");

    /* renamed from: k */
    public static final Pattern f28152k = Pattern.compile(";");

    /* renamed from: l */
    public static final Pattern f28153l = Pattern.compile("(?<!\\\\);+");

    /* renamed from: m */
    public static final Pattern f28154m = Pattern.compile(",");

    /* renamed from: n */
    public static final Pattern f28155n = Pattern.compile("[;,]");
}
