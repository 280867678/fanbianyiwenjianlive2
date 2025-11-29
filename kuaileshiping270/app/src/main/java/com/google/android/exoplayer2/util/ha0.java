package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.ca0;
import com.google.android.exoplayer2.util.ea0;
import com.google.android.exoplayer2.util.ia0;
import com.google.android.exoplayer2.util.ja0;
import com.google.android.material.badge.BadgeDrawable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class ha0 {
    public x90 OooO00o;
    public String OooO0O0;
    public List<ea0> OooO0OO = new ArrayList();
    public static final String[] OooO0Oo = {",", ">", BadgeDrawable.DEFAULT_EXCEED_MAX_BADGE_NUMBER_SUFFIX, "~", " "};
    public static final String[] OooO0o0 = {FlacStreamMetadata.SEPARATOR, "!=", "^=", "$=", "*=", "~="};
    public static final Pattern OooO0o = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);
    public static final Pattern OooO0oO = Pattern.compile("([+-])?(\\d+)");

    public ha0(String str) {
        this.OooO0O0 = str;
        this.OooO00o = new x90(str);
    }

    public static ea0 OooOo00(String str) {
        try {
            return new ha0(str).OooOOoo();
        } catch (IllegalArgumentException e) {
            throw new ia0.OooO00o(e.getMessage(), new Object[0]);
        }
    }

    public final void OooO(boolean z) {
        this.OooO00o.OooO0Oo(z ? ":containsOwn" : ":contains");
        String OooOOoo = x90.OooOOoo(this.OooO00o.OooO00o('(', ')'));
        z80.OooO(OooOOoo, ":contains(text) query must not be empty");
        if (z) {
            this.OooO0OO.add(new ea0.Oooo000(OooOOoo));
        } else {
            this.OooO0OO.add(new ea0.Oooo0(OooOOoo));
        }
    }

    public final void OooO00o() {
        this.OooO0OO.add(new ea0.OooO00o());
    }

    public final void OooO0O0() {
        x90 x90Var = new x90(this.OooO00o.OooO00o('[', ']'));
        String OooO0oo = x90Var.OooO0oo(OooO0o0);
        z80.OooO0oo(OooO0oo);
        x90Var.OooO();
        if (x90Var.OooOO0()) {
            if (OooO0oo.startsWith("^")) {
                this.OooO0OO.add(new ea0.OooO0o(OooO0oo.substring(1)));
            } else {
                this.OooO0OO.add(new ea0.OooO0O0(OooO0oo));
            }
        } else if (x90Var.OooOO0O(FlacStreamMetadata.SEPARATOR)) {
            this.OooO0OO.add(new ea0.OooO(OooO0oo, x90Var.OooOOo0()));
        } else if (x90Var.OooOO0O("!=")) {
            this.OooO0OO.add(new ea0.OooOOO(OooO0oo, x90Var.OooOOo0()));
        } else if (x90Var.OooOO0O("^=")) {
            this.OooO0OO.add(new ea0.OooOOOO(OooO0oo, x90Var.OooOOo0()));
        } else if (x90Var.OooOO0O("$=")) {
            this.OooO0OO.add(new ea0.OooOO0O(OooO0oo, x90Var.OooOOo0()));
        } else if (x90Var.OooOO0O("*=")) {
            this.OooO0OO.add(new ea0.OooOO0(OooO0oo, x90Var.OooOOo0()));
        } else if (x90Var.OooOO0O("~=")) {
            this.OooO0OO.add(new ea0.OooOOO0(OooO0oo, Pattern.compile(x90Var.OooOOo0())));
        } else {
            throw new ia0.OooO00o("Could not parse attribute query '%s': unexpected token at '%s'", this.OooO0O0, x90Var.OooOOo0());
        }
    }

    public final void OooO0OO() {
        String OooO0o02 = this.OooO00o.OooO0o0();
        z80.OooO0oo(OooO0o02);
        this.OooO0OO.add(new ea0.OooOo00(OooO0o02.trim()));
    }

    public final void OooO0Oo() {
        String OooO0o02 = this.OooO00o.OooO0o0();
        z80.OooO0oo(OooO0o02);
        this.OooO0OO.add(new ea0.o0OoOo0(OooO0o02));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void OooO0o(char r11) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.ha0.OooO0o(char):void");
    }

    public final void OooO0o0() {
        String OooO0o2 = this.OooO00o.OooO0o();
        z80.OooO0oo(OooO0o2);
        if (OooO0o2.startsWith("*|")) {
            this.OooO0OO.add(new ca0.OooO0O0(new ea0.o0000Ooo(a90.OooO0O0(OooO0o2)), new ea0.o0000(a90.OooO0O0(OooO0o2.replace("*|", ":")))));
            return;
        }
        if (OooO0o2.contains("|")) {
            OooO0o2 = OooO0o2.replace("|", ":");
        }
        this.OooO0OO.add(new ea0.o0000Ooo(OooO0o2.trim()));
    }

    public final int OooO0oO() {
        String trim = this.OooO00o.OooO0O0(")").trim();
        z80.OooO0o0(y80.OooO0o(trim), "Index must be numeric");
        return Integer.parseInt(trim);
    }

    public final String OooO0oo() {
        StringBuilder sb = new StringBuilder();
        while (!this.OooO00o.OooOO0()) {
            if (this.OooO00o.OooOO0o("(")) {
                sb.append("(");
                sb.append(this.OooO00o.OooO00o('(', ')'));
                sb.append(")");
            } else if (this.OooO00o.OooOO0o("[")) {
                sb.append("[");
                sb.append(this.OooO00o.OooO00o('[', ']'));
                sb.append("]");
            } else if (this.OooO00o.OooOOO(OooO0Oo)) {
                break;
            } else {
                sb.append(this.OooO00o.OooO0OO());
            }
        }
        return sb.toString();
    }

    public final void OooOO0() {
        this.OooO00o.OooO0Oo(":containsData");
        String OooOOoo = x90.OooOOoo(this.OooO00o.OooO00o('(', ')'));
        z80.OooO(OooOOoo, ":containsData(text) query must not be empty");
        this.OooO0OO.add(new ea0.OooOo(OooOOoo));
    }

    public final void OooOO0O(boolean z, boolean z2) {
        String OooO0O0 = a90.OooO0O0(this.OooO00o.OooO0O0(")"));
        Matcher matcher = OooO0o.matcher(OooO0O0);
        Matcher matcher2 = OooO0oO.matcher(OooO0O0);
        int i = 2;
        int i2 = 0;
        if ("odd".equals(OooO0O0)) {
            i2 = 1;
        } else if (!"even".equals(OooO0O0)) {
            if (matcher.matches()) {
                int parseInt = matcher.group(3) != null ? Integer.parseInt(matcher.group(1).replaceFirst("^\\+", "")) : 1;
                if (matcher.group(4) != null) {
                    i2 = Integer.parseInt(matcher.group(4).replaceFirst("^\\+", ""));
                }
                i = parseInt;
            } else if (matcher2.matches()) {
                i2 = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                i = 0;
            } else {
                throw new ia0.OooO00o("Could not parse nth-index '%s': unexpected format", OooO0O0);
            }
        }
        if (z2) {
            if (z) {
                this.OooO0OO.add(new ea0.o000OOo(i, i2));
            } else {
                this.OooO0OO.add(new ea0.o000000(i, i2));
            }
        } else if (z) {
            this.OooO0OO.add(new ea0.o0O0O00(i, i2));
        } else {
            this.OooO0OO.add(new ea0.oo0o0Oo(i, i2));
        }
    }

    public final void OooOO0o() {
        if (this.OooO00o.OooOO0O("#")) {
            OooO0Oo();
        } else if (this.OooO00o.OooOO0O(".")) {
            OooO0OO();
        } else if (this.OooO00o.OooOOOo() || this.OooO00o.OooOO0o("*|")) {
            OooO0o0();
        } else if (this.OooO00o.OooOO0o("[")) {
            OooO0O0();
        } else if (this.OooO00o.OooOO0O("*")) {
            OooO00o();
        } else if (this.OooO00o.OooOO0O(":lt(")) {
            OooOOOo();
        } else if (this.OooO00o.OooOO0O(":gt(")) {
            OooOOOO();
        } else if (this.OooO00o.OooOO0O(":eq(")) {
            OooOOO();
        } else if (this.OooO00o.OooOO0o(":has(")) {
            OooOOO0();
        } else if (this.OooO00o.OooOO0o(":contains(")) {
            OooO(false);
        } else if (this.OooO00o.OooOO0o(":containsOwn(")) {
            OooO(true);
        } else if (this.OooO00o.OooOO0o(":containsData(")) {
            OooOO0();
        } else if (this.OooO00o.OooOO0o(":matches(")) {
            OooOOo0(false);
        } else if (this.OooO00o.OooOO0o(":matchesOwn(")) {
            OooOOo0(true);
        } else if (this.OooO00o.OooOO0o(":not(")) {
            OooOOo();
        } else if (this.OooO00o.OooOO0O(":nth-child(")) {
            OooOO0O(false, false);
        } else if (this.OooO00o.OooOO0O(":nth-last-child(")) {
            OooOO0O(true, false);
        } else if (this.OooO00o.OooOO0O(":nth-of-type(")) {
            OooOO0O(false, true);
        } else if (this.OooO00o.OooOO0O(":nth-last-of-type(")) {
            OooOO0O(true, true);
        } else if (this.OooO00o.OooOO0O(":first-child")) {
            this.OooO0OO.add(new ea0.o0ooOOo());
        } else if (this.OooO00o.OooOO0O(":last-child")) {
            this.OooO0OO.add(new ea0.o0Oo0oo());
        } else if (this.OooO00o.OooOO0O(":first-of-type")) {
            this.OooO0OO.add(new ea0.o0OOO0o());
        } else if (this.OooO00o.OooOO0O(":last-of-type")) {
            this.OooO0OO.add(new ea0.o0OO00O());
        } else if (this.OooO00o.OooOO0O(":only-child")) {
            this.OooO0OO.add(new ea0.o000000O());
        } else if (this.OooO00o.OooOO0O(":only-of-type")) {
            this.OooO0OO.add(new ea0.o00000());
        } else if (this.OooO00o.OooOO0O(":empty")) {
            this.OooO0OO.add(new ea0.o00oO0o());
        } else if (this.OooO00o.OooOO0O(":root")) {
            this.OooO0OO.add(new ea0.o00000O0());
        } else {
            throw new ia0.OooO00o("Could not parse query '%s': unexpected token at '%s'", this.OooO0O0, this.OooO00o.OooOOo0());
        }
    }

    public final void OooOOO() {
        this.OooO0OO.add(new ea0.o00O0O(OooO0oO()));
    }

    public final void OooOOO0() {
        this.OooO00o.OooO0Oo(":has");
        String OooO00o = this.OooO00o.OooO00o('(', ')');
        z80.OooO(OooO00o, ":has(el) subselect must not be empty");
        this.OooO0OO.add(new ja0.OooO00o(OooOo00(OooO00o)));
    }

    public final void OooOOOO() {
        this.OooO0OO.add(new ea0.o00Ooo(OooO0oO()));
    }

    public final void OooOOOo() {
        this.OooO0OO.add(new ea0.oo000o(OooO0oO()));
    }

    public final void OooOOo() {
        this.OooO00o.OooO0Oo(":not");
        String OooO00o = this.OooO00o.OooO00o('(', ')');
        z80.OooO(OooO00o, ":not(selector) subselect must not be empty");
        this.OooO0OO.add(new ja0.OooO0o(OooOo00(OooO00o)));
    }

    public final void OooOOo0(boolean z) {
        this.OooO00o.OooO0Oo(z ? ":matchesOwn" : ":matches");
        String OooO00o = this.OooO00o.OooO00o('(', ')');
        z80.OooO(OooO00o, ":matches(regex) query must not be empty");
        if (z) {
            this.OooO0OO.add(new ea0.o00000OO(Pattern.compile(OooO00o)));
        } else {
            this.OooO0OO.add(new ea0.o00000O(Pattern.compile(OooO00o)));
        }
    }

    public ea0 OooOOoo() {
        this.OooO00o.OooO();
        if (this.OooO00o.OooOOO(OooO0Oo)) {
            this.OooO0OO.add(new ja0.OooOO0O());
            OooO0o(this.OooO00o.OooO0OO());
        } else {
            OooOO0o();
        }
        while (!this.OooO00o.OooOO0()) {
            boolean OooO = this.OooO00o.OooO();
            if (this.OooO00o.OooOOO(OooO0Oo)) {
                OooO0o(this.OooO00o.OooO0OO());
            } else if (OooO) {
                OooO0o(WebvttCueParser.CHAR_SPACE);
            } else {
                OooOO0o();
            }
        }
        if (this.OooO0OO.size() == 1) {
            return this.OooO0OO.get(0);
        }
        return new ca0.OooO00o(this.OooO0OO);
    }
}
