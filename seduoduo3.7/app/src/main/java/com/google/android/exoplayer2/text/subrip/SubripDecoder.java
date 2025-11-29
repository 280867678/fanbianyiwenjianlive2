package com.google.android.exoplayer2.text.subrip;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.LongArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class SubripDecoder extends SimpleSubtitleDecoder {

    /* renamed from: o */
    public static final Pattern f18276o = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* renamed from: p */
    public static final Pattern f18277p = Pattern.compile("\\{\\\\.*?\\}");

    /* renamed from: q */
    public final StringBuilder f18278q = new StringBuilder();

    /* renamed from: r */
    public final ArrayList<String> f18279r = new ArrayList<>();

    public SubripDecoder() {
        super("SubripDecoder");
    }

    /* renamed from: b */
    public static float m26784b(int i) {
        if (i == 0) {
            return 0.08f;
        }
        if (i == 1) {
            return 0.5f;
        }
        if (i == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    /* renamed from: a */
    public Subtitle mo26623a(byte[] bArr, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        LongArray longArray = new LongArray();
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr, i);
        while (true) {
            String l = parsableByteArray.m25492l();
            int i2 = 0;
            if (l == null) {
                break;
            } else if (l.length() != 0) {
                try {
                    Integer.parseInt(l);
                    String l2 = parsableByteArray.m25492l();
                    if (l2 == null) {
                        Log.m25592d("SubripDecoder", "Unexpected end");
                        break;
                    }
                    Matcher matcher = f18276o.matcher(l2);
                    if (matcher.matches()) {
                        longArray.m25589a(m26785a(matcher, 1));
                        longArray.m25589a(m26785a(matcher, 6));
                        this.f18278q.setLength(0);
                        this.f18279r.clear();
                        for (String l3 = parsableByteArray.m25492l(); !TextUtils.isEmpty(l3); l3 = parsableByteArray.m25492l()) {
                            if (this.f18278q.length() > 0) {
                                this.f18278q.append("<br>");
                            }
                            this.f18278q.append(m26786a(l3, this.f18279r));
                        }
                        Spanned fromHtml = Html.fromHtml(this.f18278q.toString());
                        String str = null;
                        while (true) {
                            if (i2 >= this.f18279r.size()) {
                                break;
                            }
                            String str2 = this.f18279r.get(i2);
                            if (str2.matches("\\{\\\\an[1-9]\\}")) {
                                str = str2;
                                break;
                            }
                            i2++;
                        }
                        arrayList.add(m26787a(fromHtml, str));
                        arrayList.add(Cue.f18010a);
                    } else {
                        String valueOf = String.valueOf(l2);
                        Log.m25592d("SubripDecoder", valueOf.length() != 0 ? "Skipping invalid timing: ".concat(valueOf) : new String("Skipping invalid timing: "));
                    }
                } catch (NumberFormatException unused) {
                    String valueOf2 = String.valueOf(l);
                    Log.m25592d("SubripDecoder", valueOf2.length() != 0 ? "Skipping invalid index: ".concat(valueOf2) : new String("Skipping invalid index: "));
                }
            }
        }
        return new SubripSubtitle((Cue[]) arrayList.toArray(new Cue[0]), longArray.m25588b());
    }

    /* renamed from: a */
    public final String m26786a(String str, ArrayList<String> arrayList) {
        String trim = str.trim();
        StringBuilder sb = new StringBuilder(trim);
        Matcher matcher = f18277p.matcher(trim);
        int i = 0;
        while (matcher.find()) {
            String group = matcher.group();
            arrayList.add(group);
            int start = matcher.start() - i;
            int length = group.length();
            sb.replace(start, start + length, "");
            i += length;
        }
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public final Cue m26787a(Spanned spanned, @Nullable String str) {
        char c;
        char c2;
        Cue.Builder a = new Cue.Builder().m26970a(spanned);
        if (str == null) {
            return a.m26976a();
        }
        switch (str.hashCode()) {
            case -685620710:
                if (str.equals("{\\an1}")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -685620679:
                if (str.equals("{\\an2}")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -685620648:
                if (str.equals("{\\an3}")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -685620617:
                if (str.equals("{\\an4}")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -685620586:
                if (str.equals("{\\an5}")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -685620555:
                if (str.equals("{\\an6}")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -685620524:
                if (str.equals("{\\an7}")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -685620493:
                if (str.equals("{\\an8}")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -685620462:
                if (str.equals("{\\an9}")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0 || c == 1 || c == 2) {
            a.m26966b(0);
        } else if (c == 3 || c == 4 || c == 5) {
            a.m26966b(2);
        } else {
            a.m26966b(1);
        }
        switch (str.hashCode()) {
            case -685620710:
                if (str.equals("{\\an1}")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -685620679:
                if (str.equals("{\\an2}")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case -685620648:
                if (str.equals("{\\an3}")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -685620617:
                if (str.equals("{\\an4}")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case -685620586:
                if (str.equals("{\\an5}")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case -685620555:
                if (str.equals("{\\an6}")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case -685620524:
                if (str.equals("{\\an7}")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case -685620493:
                if (str.equals("{\\an8}")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case -685620462:
                if (str.equals("{\\an9}")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0 || c2 == 1 || c2 == 2) {
            a.m26973a(2);
        } else if (c2 == 3 || c2 == 4 || c2 == 5) {
            a.m26973a(0);
        } else {
            a.m26973a(1);
        }
        return a.m26968b(m26784b(a.m26961d())).m26974a(m26784b(a.m26964c()), 0).m26976a();
    }

    /* renamed from: a */
    public static long m26785a(Matcher matcher, int i) {
        String group = matcher.group(i + 1);
        long parseLong = group != null ? Long.parseLong(group) * 60 * 60 * 1000 : 0L;
        String group2 = matcher.group(i + 2);
        Assertions.m25717a(group2);
        String group3 = matcher.group(i + 3);
        Assertions.m25717a(group3);
        long parseLong2 = parseLong + (Long.parseLong(group2) * 60 * 1000) + (Long.parseLong(group3) * 1000);
        String group4 = matcher.group(i + 4);
        if (group4 != null) {
            parseLong2 += Long.parseLong(group4);
        }
        return parseLong2 * 1000;
    }
}
