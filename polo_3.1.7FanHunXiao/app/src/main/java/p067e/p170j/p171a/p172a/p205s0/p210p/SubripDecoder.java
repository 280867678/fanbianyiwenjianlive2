package p067e.p170j.p171a.p172a.p205s0.p210p;

import android.support.annotation.Nullable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p067e.p170j.p171a.p172a.p205s0.Cue;
import p067e.p170j.p171a.p172a.p205s0.SimpleSubtitleDecoder;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.LongArray;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.s0.p.a */
/* loaded from: classes.dex */
public final class SubripDecoder extends SimpleSubtitleDecoder {

    /* renamed from: p */
    public static final Pattern f15925p = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+),(\\d+))\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+),(\\d+))?\\s*");

    /* renamed from: q */
    public static final Pattern f15926q = Pattern.compile("\\{\\\\.*?\\}");

    /* renamed from: n */
    public final StringBuilder f15927n = new StringBuilder();

    /* renamed from: o */
    public final ArrayList<String> f15928o = new ArrayList<>();

    public SubripDecoder() {
        super("SubripDecoder");
    }

    /* renamed from: b */
    public static float m6830b(int i) {
        if (i != 0) {
            return i != 1 ? 0.92f : 0.5f;
        }
        return 0.08f;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.SimpleSubtitleDecoder
    /* renamed from: a */
    public SubripSubtitle mo6694a(byte[] bArr, int i, boolean z) {
        String str;
        ArrayList arrayList = new ArrayList();
        LongArray pVar = new LongArray();
        ParsableByteArray vVar = new ParsableByteArray(bArr, i);
        while (true) {
            String k = vVar.m6108k();
            if (k == null) {
                break;
            } else if (k.length() != 0) {
                try {
                    Integer.parseInt(k);
                    String k2 = vVar.m6108k();
                    if (k2 == null) {
                        C4646o.m6182d("SubripDecoder", "Unexpected end");
                        break;
                    }
                    Matcher matcher = f15925p.matcher(k2);
                    if (matcher.matches()) {
                        boolean z2 = true;
                        pVar.m6179a(m6831a(matcher, 1));
                        int i2 = 0;
                        if (!TextUtils.isEmpty(matcher.group(6))) {
                            pVar.m6179a(m6831a(matcher, 6));
                        } else {
                            z2 = false;
                        }
                        this.f15927n.setLength(0);
                        this.f15928o.clear();
                        while (true) {
                            String k3 = vVar.m6108k();
                            if (TextUtils.isEmpty(k3)) {
                                break;
                            }
                            if (this.f15927n.length() > 0) {
                                this.f15927n.append("<br>");
                            }
                            this.f15927n.append(m6832a(k3, this.f15928o));
                        }
                        Spanned fromHtml = Html.fromHtml(this.f15927n.toString());
                        while (true) {
                            if (i2 >= this.f15928o.size()) {
                                str = null;
                                break;
                            }
                            str = this.f15928o.get(i2);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            }
                            i2++;
                        }
                        arrayList.add(m6833a(fromHtml, str));
                        if (z2) {
                            arrayList.add(null);
                        }
                    } else {
                        C4646o.m6182d("SubripDecoder", "Skipping invalid timing: " + k2);
                    }
                } catch (NumberFormatException unused) {
                    C4646o.m6182d("SubripDecoder", "Skipping invalid index: " + k);
                }
            }
        }
        Cue[] bVarArr = new Cue[arrayList.size()];
        arrayList.toArray(bVarArr);
        return new SubripSubtitle(bVarArr, pVar.m6178b());
    }

    /* renamed from: a */
    public final String m6832a(String str, ArrayList<String> arrayList) {
        String trim = str.trim();
        StringBuilder sb = new StringBuilder(trim);
        Matcher matcher = f15926q.matcher(trim);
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
    public final Cue m6833a(Spanned spanned, @Nullable String str) {
        char c;
        char c2;
        if (str == null) {
            return new Cue(spanned);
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
        int i = (c == 0 || c == 1 || c == 2) ? 0 : (c == 3 || c == 4 || c == 5) ? 2 : 1;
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
        int i2 = (c2 == 0 || c2 == 1 || c2 == 2) ? 2 : (c2 == 3 || c2 == 4 || c2 == 5) ? 0 : 1;
        return new Cue(spanned, null, m6830b(i2), 0, i2, m6830b(i), i, Float.MIN_VALUE);
    }

    /* renamed from: a */
    public static long m6831a(Matcher matcher, int i) {
        return ((Long.parseLong(matcher.group(i + 1)) * 60 * 60 * 1000) + (Long.parseLong(matcher.group(i + 2)) * 60 * 1000) + (Long.parseLong(matcher.group(i + 3)) * 1000) + Long.parseLong(matcher.group(i + 4))) * 1000;
    }
}
