package com.google.android.exoplayer2.util;

import androidx.appcompat.view.SupportMenuInflater;
import androidx.core.app.NotificationCompatJellybean;
import androidx.versionedparcelable.ParcelUtils;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.g90;
import com.google.android.exoplayer2.util.w90;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* loaded from: classes6.dex */
public abstract class q90 extends Enum<q90> {
    public static final q90 OooOoO;
    public static final /* synthetic */ q90[] OooOoo0;
    public static final q90 OooO0Oo = new OooOo00("Initial", 0);
    public static final q90 OooO0o0 = new q90("BeforeHtml", 1) { // from class: com.google.android.exoplayer2.util.q90.o00O0O
        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            if (w90Var.OooO0oo()) {
                p90Var.OooOOOo(this);
                return false;
            }
            if (w90Var.OooO0oO()) {
                p90Var.Oooo0oo(w90Var.OooO0O0());
            } else if (q90.OooOO0(w90Var)) {
                return true;
            } else {
                if (w90Var.OooOO0O() && w90Var.OooO0o0().OooOoo().equals("html")) {
                    p90Var.Oooo0o0(w90Var.OooO0o0());
                    p90Var.o0O0O00(q90.OooO0o);
                } else if (w90Var.OooOO0() && y80.OooO0O0(w90Var.OooO0Oo().OooOoo(), TtmlNode.TAG_HEAD, "body", "html", TtmlNode.TAG_BR)) {
                    return OooOO0o(w90Var, p90Var);
                } else {
                    if (!w90Var.OooOO0()) {
                        return OooOO0o(w90Var, p90Var);
                    }
                    p90Var.OooOOOo(this);
                    return false;
                }
            }
            return true;
        }

        public final boolean OooOO0o(w90 w90Var, p90 p90Var) {
            p90Var.o000oOoO("html");
            p90Var.o0O0O00(q90.OooO0o);
            return p90Var.OooO0Oo(w90Var);
        }
    };
    public static final q90 OooO0o = new q90("BeforeHead", 2) { // from class: com.google.android.exoplayer2.util.q90.o00Oo0
        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            if (q90.OooOO0(w90Var)) {
                return true;
            }
            if (w90Var.OooO0oO()) {
                p90Var.Oooo0oo(w90Var.OooO0O0());
            } else if (w90Var.OooO0oo()) {
                p90Var.OooOOOo(this);
                return false;
            } else if (w90Var.OooOO0O() && w90Var.OooO0o0().OooOoo().equals("html")) {
                return q90.OooOO0.OooOO0O(w90Var, p90Var);
            } else {
                if (w90Var.OooOO0O() && w90Var.OooO0o0().OooOoo().equals(TtmlNode.TAG_HEAD)) {
                    p90Var.o0OO00O(p90Var.Oooo0o0(w90Var.OooO0o0()));
                    p90Var.o0O0O00(q90.OooO0oO);
                } else if (w90Var.OooOO0() && y80.OooO0O0(w90Var.OooO0Oo().OooOoo(), TtmlNode.TAG_HEAD, "body", "html", TtmlNode.TAG_BR)) {
                    p90Var.OooO0o(TtmlNode.TAG_HEAD);
                    return p90Var.OooO0Oo(w90Var);
                } else if (w90Var.OooOO0()) {
                    p90Var.OooOOOo(this);
                    return false;
                } else {
                    p90Var.OooO0o(TtmlNode.TAG_HEAD);
                    return p90Var.OooO0Oo(w90Var);
                }
            }
            return true;
        }
    };
    public static final q90 OooO0oO = new q90("InHead", 3) { // from class: com.google.android.exoplayer2.util.q90.o00Ooo
        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            if (q90.OooOO0(w90Var)) {
                p90Var.Oooo0oO(w90Var.OooO00o());
                return true;
            }
            int i = o0OoOo0.OooO00o[w90Var.OooO00o.ordinal()];
            if (i == 1) {
                p90Var.Oooo0oo(w90Var.OooO0O0());
            } else if (i == 2) {
                p90Var.OooOOOo(this);
                return false;
            } else if (i == 3) {
                w90.OooOO0O OooO0o02 = w90Var.OooO0o0();
                String OooOoo = OooO0o02.OooOoo();
                if (OooOoo.equals("html")) {
                    return q90.OooOO0.OooOO0O(w90Var, p90Var);
                }
                if (y80.OooO0O0(OooOoo, "base", "basefont", "bgsound", "command", "link")) {
                    i90 Oooo = p90Var.Oooo(OooO0o02);
                    if (OooOoo.equals("base") && Oooo.OooOo0("href")) {
                        p90Var.OooooOO(Oooo);
                    }
                } else if (OooOoo.equals("meta")) {
                    p90Var.Oooo(OooO0o02);
                } else if (OooOoo.equals("title")) {
                    q90.OooO0oo(OooO0o02, p90Var);
                } else if (y80.OooO0O0(OooOoo, "noframes", "style")) {
                    q90.OooO0oO(OooO0o02, p90Var);
                } else if (OooOoo.equals("noscript")) {
                    p90Var.Oooo0o0(OooO0o02);
                    p90Var.o0O0O00(q90.OooO0oo);
                } else if (OooOoo.equals("script")) {
                    p90Var.OooO0O0.OooOo0(z90.OooO);
                    p90Var.OooooO0();
                    p90Var.o0O0O00(q90.OooOO0O);
                    p90Var.Oooo0o0(OooO0o02);
                } else if (!OooOoo.equals(TtmlNode.TAG_HEAD)) {
                    return OooOO0o(w90Var, p90Var);
                } else {
                    p90Var.OooOOOo(this);
                    return false;
                }
            } else if (i != 4) {
                return OooOO0o(w90Var, p90Var);
            } else {
                String OooOoo2 = w90Var.OooO0Oo().OooOoo();
                if (OooOoo2.equals(TtmlNode.TAG_HEAD)) {
                    p90Var.OoooooO();
                    p90Var.o0O0O00(q90.OooO);
                } else if (y80.OooO0O0(OooOoo2, "body", "html", TtmlNode.TAG_BR)) {
                    return OooOO0o(w90Var, p90Var);
                } else {
                    p90Var.OooOOOo(this);
                    return false;
                }
            }
            return true;
        }

        public final boolean OooOO0o(w90 w90Var, aa0 aa0Var) {
            aa0Var.OooO0o0(TtmlNode.TAG_HEAD);
            return aa0Var.OooO0Oo(w90Var);
        }
    };
    public static final q90 OooO0oo = new q90("InHeadNoscript", 4) { // from class: com.google.android.exoplayer2.util.q90.oo000o
        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            if (w90Var.OooO0oo()) {
                p90Var.OooOOOo(this);
                return true;
            } else if (w90Var.OooOO0O() && w90Var.OooO0o0().OooOoo().equals("html")) {
                return p90Var.o00O0O(w90Var, q90.OooOO0);
            } else {
                if (w90Var.OooOO0() && w90Var.OooO0Oo().OooOoo().equals("noscript")) {
                    p90Var.OoooooO();
                    p90Var.o0O0O00(q90.OooO0oO);
                    return true;
                } else if (q90.OooOO0(w90Var) || w90Var.OooO0oO() || (w90Var.OooOO0O() && y80.OooO0O0(w90Var.OooO0o0().OooOoo(), "basefont", "bgsound", "link", "meta", "noframes", "style"))) {
                    return p90Var.o00O0O(w90Var, q90.OooO0oO);
                } else {
                    if (w90Var.OooOO0() && w90Var.OooO0Oo().OooOoo().equals(TtmlNode.TAG_BR)) {
                        return OooOO0o(w90Var, p90Var);
                    }
                    if ((!w90Var.OooOO0O() || !y80.OooO0O0(w90Var.OooO0o0().OooOoo(), TtmlNode.TAG_HEAD, "noscript")) && !w90Var.OooOO0()) {
                        return OooOO0o(w90Var, p90Var);
                    }
                    p90Var.OooOOOo(this);
                    return false;
                }
            }
        }

        public final boolean OooOO0o(w90 w90Var, p90 p90Var) {
            p90Var.OooOOOo(this);
            w90.OooO0O0 oooO0O0 = new w90.OooO0O0();
            oooO0O0.OooOOOO(w90Var.toString());
            p90Var.Oooo0oO(oooO0O0);
            return true;
        }
    };
    public static final q90 OooO = new q90("AfterHead", 5) { // from class: com.google.android.exoplayer2.util.q90.o00oO0o
        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            if (q90.OooOO0(w90Var)) {
                p90Var.Oooo0oO(w90Var.OooO00o());
                return true;
            } else if (w90Var.OooO0oO()) {
                p90Var.Oooo0oo(w90Var.OooO0O0());
                return true;
            } else if (w90Var.OooO0oo()) {
                p90Var.OooOOOo(this);
                return true;
            } else if (w90Var.OooOO0O()) {
                w90.OooOO0O OooO0o02 = w90Var.OooO0o0();
                String OooOoo = OooO0o02.OooOoo();
                if (OooOoo.equals("html")) {
                    return p90Var.o00O0O(w90Var, q90.OooOO0);
                }
                if (OooOoo.equals("body")) {
                    p90Var.Oooo0o0(OooO0o02);
                    p90Var.OooOOo0(false);
                    p90Var.o0O0O00(q90.OooOO0);
                    return true;
                } else if (OooOoo.equals("frameset")) {
                    p90Var.Oooo0o0(OooO0o02);
                    p90Var.o0O0O00(q90.OooOo0O);
                    return true;
                } else if (y80.OooO0O0(OooOoo, "base", "basefont", "bgsound", "link", "meta", "noframes", "script", "style", "title")) {
                    p90Var.OooOOOo(this);
                    i90 OooOoO2 = p90Var.OooOoO();
                    p90Var.o00Oo0(OooOoO2);
                    p90Var.o00O0O(w90Var, q90.OooO0oO);
                    p90Var.oo000o(OooOoO2);
                    return true;
                } else if (OooOoo.equals(TtmlNode.TAG_HEAD)) {
                    p90Var.OooOOOo(this);
                    return false;
                } else {
                    OooOO0o(w90Var, p90Var);
                    return true;
                }
            } else if (!w90Var.OooOO0()) {
                OooOO0o(w90Var, p90Var);
                return true;
            } else if (y80.OooO0O0(w90Var.OooO0Oo().OooOoo(), "body", "html")) {
                OooOO0o(w90Var, p90Var);
                return true;
            } else {
                p90Var.OooOOOo(this);
                return false;
            }
        }

        public final boolean OooOO0o(w90 w90Var, p90 p90Var) {
            p90Var.OooO0o("body");
            p90Var.OooOOo0(true);
            return p90Var.OooO0Oo(w90Var);
        }
    };
    public static final q90 OooOO0 = new q90("InBody", 6) { // from class: com.google.android.exoplayer2.util.q90.o0ooOOo
        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            i90 i90Var;
            int i = o0OoOo0.OooO00o[w90Var.OooO00o.ordinal()];
            boolean z = true;
            if (i == 1) {
                p90Var.Oooo0oo(w90Var.OooO0O0());
            } else if (i == 2) {
                p90Var.OooOOOo(this);
                return false;
            } else if (i == 3) {
                w90.OooOO0O OooO0o02 = w90Var.OooO0o0();
                String OooOoo = OooO0o02.OooOoo();
                if (OooOoo.equals(ParcelUtils.INNER_BUNDLE_KEY)) {
                    if (p90Var.OooOo0(ParcelUtils.INNER_BUNDLE_KEY) != null) {
                        p90Var.OooOOOo(this);
                        p90Var.OooO0o0(ParcelUtils.INNER_BUNDLE_KEY);
                        i90 OooOoO02 = p90Var.OooOoO0(ParcelUtils.INNER_BUNDLE_KEY);
                        if (OooOoO02 != null) {
                            p90Var.o00ooo(OooOoO02);
                            p90Var.oo000o(OooOoO02);
                        }
                    }
                    p90Var.o00o0O();
                    p90Var.o00Ooo(p90Var.Oooo0o0(OooO0o02));
                } else if (y80.OooO0OO(OooOoo, o0OO00O.OooO)) {
                    p90Var.o00o0O();
                    p90Var.Oooo(OooO0o02);
                    p90Var.OooOOo0(false);
                } else if (y80.OooO0OO(OooOoo, o0OO00O.OooO0O0)) {
                    if (p90Var.OooOoo(TtmlNode.TAG_P)) {
                        p90Var.OooO0o0(TtmlNode.TAG_P);
                    }
                    p90Var.Oooo0o0(OooO0o02);
                } else if (OooOoo.equals(TtmlNode.TAG_SPAN)) {
                    p90Var.o00o0O();
                    p90Var.Oooo0o0(OooO0o02);
                } else if (OooOoo.equals("li")) {
                    p90Var.OooOOo0(false);
                    ArrayList<i90> OooOoo02 = p90Var.OooOoo0();
                    int size = OooOoo02.size() - 1;
                    while (true) {
                        if (size <= 0) {
                            break;
                        }
                        i90 i90Var2 = OooOoo02.get(size);
                        if (i90Var2.OooOoO().equals("li")) {
                            p90Var.OooO0o0("li");
                            break;
                        }
                        if (p90Var.Ooooo00(i90Var2) && !y80.OooO0OO(i90Var2.OooOoO(), o0OO00O.OooO0o0)) {
                            break;
                        }
                        size--;
                    }
                    if (p90Var.OooOoo(TtmlNode.TAG_P)) {
                        p90Var.OooO0o0(TtmlNode.TAG_P);
                    }
                    p90Var.Oooo0o0(OooO0o02);
                } else if (OooOoo.equals("html")) {
                    p90Var.OooOOOo(this);
                    i90 i90Var3 = p90Var.OooOoo0().get(0);
                    Iterator<b90> it = OooO0o02.OooOo().iterator();
                    while (it.hasNext()) {
                        b90 next = it.next();
                        if (!i90Var3.OooOo0(next.getKey())) {
                            i90Var3.OooOO0().OooOoO0(next);
                        }
                    }
                } else if (y80.OooO0OO(OooOoo, o0OO00O.OooO00o)) {
                    return p90Var.o00O0O(w90Var, q90.OooO0oO);
                } else {
                    if (OooOoo.equals("body")) {
                        p90Var.OooOOOo(this);
                        ArrayList<i90> OooOoo03 = p90Var.OooOoo0();
                        if (OooOoo03.size() == 1 || (OooOoo03.size() > 2 && !OooOoo03.get(1).OooOoO().equals("body"))) {
                            return false;
                        }
                        p90Var.OooOOo0(false);
                        i90 i90Var4 = OooOoo03.get(1);
                        Iterator<b90> it2 = OooO0o02.OooOo().iterator();
                        while (it2.hasNext()) {
                            b90 next2 = it2.next();
                            if (!i90Var4.OooOo0(next2.getKey())) {
                                i90Var4.OooOO0().OooOoO0(next2);
                            }
                        }
                    } else if (OooOoo.equals("frameset")) {
                        p90Var.OooOOOo(this);
                        ArrayList<i90> OooOoo04 = p90Var.OooOoo0();
                        if (OooOoo04.size() == 1 || ((OooOoo04.size() > 2 && !OooOoo04.get(1).OooOoO().equals("body")) || !p90Var.OooOOo())) {
                            return false;
                        }
                        i90 i90Var5 = OooOoo04.get(1);
                        if (i90Var5.Oooo00O() != null) {
                            i90Var5.Oooo0O0();
                        }
                        for (int i2 = 1; OooOoo04.size() > i2; i2 = 1) {
                            OooOoo04.remove(OooOoo04.size() - i2);
                        }
                        p90Var.Oooo0o0(OooO0o02);
                        p90Var.o0O0O00(q90.OooOo0O);
                    } else if (y80.OooO0OO(OooOoo, o0OO00O.OooO0OO)) {
                        if (p90Var.OooOoo(TtmlNode.TAG_P)) {
                            p90Var.OooO0o0(TtmlNode.TAG_P);
                        }
                        if (y80.OooO0OO(p90Var.OooO00o().OooOoO(), o0OO00O.OooO0OO)) {
                            p90Var.OooOOOo(this);
                            p90Var.OoooooO();
                        }
                        p90Var.Oooo0o0(OooO0o02);
                    } else if (y80.OooO0OO(OooOoo, o0OO00O.OooO0Oo)) {
                        if (p90Var.OooOoo(TtmlNode.TAG_P)) {
                            p90Var.OooO0o0(TtmlNode.TAG_P);
                        }
                        p90Var.Oooo0o0(OooO0o02);
                        p90Var.OooOOo0(false);
                    } else if (OooOoo.equals("form")) {
                        if (p90Var.OooOo() != null) {
                            p90Var.OooOOOo(this);
                            return false;
                        }
                        if (p90Var.OooOoo(TtmlNode.TAG_P)) {
                            p90Var.OooO0o0(TtmlNode.TAG_P);
                        }
                        p90Var.OoooO00(OooO0o02, true);
                        return true;
                    } else if (y80.OooO0OO(OooOoo, o0OO00O.OooO0o)) {
                        p90Var.OooOOo0(false);
                        ArrayList<i90> OooOoo05 = p90Var.OooOoo0();
                        int size2 = OooOoo05.size() - 1;
                        while (true) {
                            if (size2 <= 0) {
                                break;
                            }
                            i90 i90Var6 = OooOoo05.get(size2);
                            if (y80.OooO0OO(i90Var6.OooOoO(), o0OO00O.OooO0o)) {
                                p90Var.OooO0o0(i90Var6.OooOoO());
                                break;
                            }
                            if (p90Var.Ooooo00(i90Var6) && !y80.OooO0OO(i90Var6.OooOoO(), o0OO00O.OooO0o0)) {
                                break;
                            }
                            size2--;
                        }
                        if (p90Var.OooOoo(TtmlNode.TAG_P)) {
                            p90Var.OooO0o0(TtmlNode.TAG_P);
                        }
                        p90Var.Oooo0o0(OooO0o02);
                    } else if (OooOoo.equals("plaintext")) {
                        if (p90Var.OooOoo(TtmlNode.TAG_P)) {
                            p90Var.OooO0o0(TtmlNode.TAG_P);
                        }
                        p90Var.Oooo0o0(OooO0o02);
                        p90Var.OooO0O0.OooOo0(z90.OooOO0);
                    } else if (OooOoo.equals("button")) {
                        if (p90Var.OooOoo("button")) {
                            p90Var.OooOOOo(this);
                            p90Var.OooO0o0("button");
                            p90Var.OooO0Oo(OooO0o02);
                        } else {
                            p90Var.o00o0O();
                            p90Var.Oooo0o0(OooO0o02);
                            p90Var.OooOOo0(false);
                        }
                    } else if (y80.OooO0OO(OooOoo, o0OO00O.OooO0oO)) {
                        p90Var.o00o0O();
                        p90Var.o00Ooo(p90Var.Oooo0o0(OooO0o02));
                    } else if (OooOoo.equals("nobr")) {
                        p90Var.o00o0O();
                        if (p90Var.OooOooo("nobr")) {
                            p90Var.OooOOOo(this);
                            p90Var.OooO0o0("nobr");
                            p90Var.o00o0O();
                        }
                        p90Var.o00Ooo(p90Var.Oooo0o0(OooO0o02));
                    } else if (y80.OooO0OO(OooOoo, o0OO00O.OooO0oo)) {
                        p90Var.o00o0O();
                        p90Var.Oooo0o0(OooO0o02);
                        p90Var.OoooO0O();
                        p90Var.OooOOo0(false);
                    } else if (OooOoo.equals("table")) {
                        if (p90Var.OooOo0o().o000OOo() != g90.OooO0O0.quirks && p90Var.OooOoo(TtmlNode.TAG_P)) {
                            p90Var.OooO0o0(TtmlNode.TAG_P);
                        }
                        p90Var.Oooo0o0(OooO0o02);
                        p90Var.OooOOo0(false);
                        p90Var.o0O0O00(q90.OooOO0o);
                    } else if (OooOoo.equals("input")) {
                        p90Var.o00o0O();
                        if (!p90Var.Oooo(OooO0o02).OooO0oo("type").equalsIgnoreCase("hidden")) {
                            p90Var.OooOOo0(false);
                        }
                    } else if (y80.OooO0OO(OooOoo, o0OO00O.OooOO0)) {
                        p90Var.Oooo(OooO0o02);
                    } else if (OooOoo.equals("hr")) {
                        if (p90Var.OooOoo(TtmlNode.TAG_P)) {
                            p90Var.OooO0o0(TtmlNode.TAG_P);
                        }
                        p90Var.Oooo(OooO0o02);
                        p90Var.OooOOo0(false);
                    } else if (OooOoo.equals(TtmlNode.TAG_IMAGE)) {
                        if (p90Var.OooOoO0("svg") == null) {
                            OooO0o02.OooOoOO("img");
                            return p90Var.OooO0Oo(OooO0o02);
                        }
                        p90Var.Oooo0o0(OooO0o02);
                    } else if (OooOoo.equals("isindex")) {
                        p90Var.OooOOOo(this);
                        if (p90Var.OooOo() != null) {
                            return false;
                        }
                        p90Var.OooO0o("form");
                        if (OooO0o02.OooOO0.OooOOo0("action")) {
                            p90Var.OooOo().OoooOo0("action", OooO0o02.OooOO0.OooOOOO("action"));
                        }
                        p90Var.OooO0o("hr");
                        p90Var.OooO0o(NotificationCompatJellybean.KEY_LABEL);
                        String OooOOOO2 = OooO0o02.OooOO0.OooOOo0("prompt") ? OooO0o02.OooOO0.OooOOOO("prompt") : "This is a searchable index. Enter search keywords: ";
                        w90.OooO0O0 oooO0O0 = new w90.OooO0O0();
                        oooO0O0.OooOOOO(OooOOOO2);
                        p90Var.OooO0Oo(oooO0O0);
                        c90 c90Var = new c90();
                        Iterator<b90> it3 = OooO0o02.OooOO0.iterator();
                        while (it3.hasNext()) {
                            b90 next3 = it3.next();
                            if (!y80.OooO0OO(next3.getKey(), o0OO00O.OooOO0O)) {
                                c90Var.OooOoO0(next3);
                            }
                        }
                        c90Var.OooOo("name", "isindex");
                        p90Var.OooO0oO("input", c90Var);
                        p90Var.OooO0o0(NotificationCompatJellybean.KEY_LABEL);
                        p90Var.OooO0o("hr");
                        p90Var.OooO0o0("form");
                    } else if (OooOoo.equals("textarea")) {
                        p90Var.Oooo0o0(OooO0o02);
                        p90Var.OooO0O0.OooOo0(z90.OooO0o);
                        p90Var.OooooO0();
                        p90Var.OooOOo0(false);
                        p90Var.o0O0O00(q90.OooOO0O);
                    } else if (OooOoo.equals("xmp")) {
                        if (p90Var.OooOoo(TtmlNode.TAG_P)) {
                            p90Var.OooO0o0(TtmlNode.TAG_P);
                        }
                        p90Var.o00o0O();
                        p90Var.OooOOo0(false);
                        q90.OooO0oO(OooO0o02, p90Var);
                    } else if (OooOoo.equals("iframe")) {
                        p90Var.OooOOo0(false);
                        q90.OooO0oO(OooO0o02, p90Var);
                    } else if (OooOoo.equals("noembed")) {
                        q90.OooO0oO(OooO0o02, p90Var);
                    } else if (OooOoo.equals("select")) {
                        p90Var.o00o0O();
                        p90Var.Oooo0o0(OooO0o02);
                        p90Var.OooOOo0(false);
                        q90 oo0o0Oo = p90Var.oo0o0Oo();
                        if (oo0o0Oo.equals(q90.OooOO0o) || oo0o0Oo.equals(q90.OooOOO) || oo0o0Oo.equals(q90.OooOOOo) || oo0o0Oo.equals(q90.OooOOo0) || oo0o0Oo.equals(q90.OooOOo)) {
                            p90Var.o0O0O00(q90.OooOo00);
                        } else {
                            p90Var.o0O0O00(q90.OooOOoo);
                        }
                    } else if (y80.OooO0OO(OooOoo, o0OO00O.OooOO0o)) {
                        if (p90Var.OooO00o().OooOoO().equals("option")) {
                            p90Var.OooO0o0("option");
                        }
                        p90Var.o00o0O();
                        p90Var.Oooo0o0(OooO0o02);
                    } else if (y80.OooO0OO(OooOoo, o0OO00O.OooOOO0)) {
                        if (p90Var.OooOooo("ruby")) {
                            p90Var.OooOOoo();
                            if (!p90Var.OooO00o().OooOoO().equals("ruby")) {
                                p90Var.OooOOOo(this);
                                p90Var.Ooooooo("ruby");
                            }
                            p90Var.Oooo0o0(OooO0o02);
                        }
                    } else if (OooOoo.equals("math")) {
                        p90Var.o00o0O();
                        p90Var.Oooo0o0(OooO0o02);
                    } else if (OooOoo.equals("svg")) {
                        p90Var.o00o0O();
                        p90Var.Oooo0o0(OooO0o02);
                    } else if (y80.OooO0OO(OooOoo, o0OO00O.OooOOO)) {
                        p90Var.OooOOOo(this);
                        return false;
                    } else {
                        p90Var.o00o0O();
                        p90Var.Oooo0o0(OooO0o02);
                    }
                }
            } else if (i == 4) {
                w90.OooOO0 OooO0Oo2 = w90Var.OooO0Oo();
                String OooOoo2 = OooO0Oo2.OooOoo();
                if (y80.OooO0OO(OooOoo2, o0OO00O.OooOOOo)) {
                    int i3 = 0;
                    while (i3 < 8) {
                        i90 OooOo02 = p90Var.OooOo0(OooOoo2);
                        if (OooOo02 == null) {
                            return OooOO0o(w90Var, p90Var);
                        }
                        if (!p90Var.Oooooo0(OooOo02)) {
                            p90Var.OooOOOo(this);
                            p90Var.o00ooo(OooOo02);
                            return z;
                        } else if (!p90Var.OooOooo(OooOo02.OooOoO())) {
                            p90Var.OooOOOo(this);
                            return false;
                        } else {
                            if (p90Var.OooO00o() != OooOo02) {
                                p90Var.OooOOOo(this);
                            }
                            ArrayList<i90> OooOoo06 = p90Var.OooOoo0();
                            int size3 = OooOoo06.size();
                            i90 i90Var7 = null;
                            boolean z2 = false;
                            for (int i4 = 0; i4 < size3 && i4 < 64; i4++) {
                                i90Var = OooOoo06.get(i4);
                                if (i90Var != OooOo02) {
                                    if (z2 && p90Var.Ooooo00(i90Var)) {
                                        break;
                                    }
                                } else {
                                    i90Var7 = OooOoo06.get(i4 - 1);
                                    z2 = true;
                                }
                            }
                            i90Var = null;
                            if (i90Var == null) {
                                p90Var.o0OoOo0(OooOo02.OooOoO());
                                p90Var.o00ooo(OooOo02);
                                return z;
                            }
                            i90 i90Var8 = i90Var;
                            i90 i90Var9 = i90Var8;
                            for (int i5 = 0; i5 < 3; i5++) {
                                if (p90Var.Oooooo0(i90Var8)) {
                                    i90Var8 = p90Var.OooO(i90Var8);
                                }
                                if (!p90Var.OoooOoO(i90Var8)) {
                                    p90Var.oo000o(i90Var8);
                                } else if (i90Var8 == OooOo02) {
                                    break;
                                } else {
                                    i90 i90Var10 = new i90(v90.OooOO0O(i90Var8.OooOoO(), t90.OooO0Oo), p90Var.OooOo0O());
                                    p90Var.o00oO0O(i90Var8, i90Var10);
                                    p90Var.o0ooOOo(i90Var8, i90Var10);
                                    if (i90Var9.Oooo00O() != null) {
                                        i90Var9.Oooo0O0();
                                    }
                                    i90Var10.o000oOoO(i90Var9);
                                    i90Var8 = i90Var10;
                                    i90Var9 = i90Var8;
                                }
                            }
                            if (y80.OooO0OO(i90Var7.OooOoO(), o0OO00O.OooOOo0)) {
                                if (i90Var9.Oooo00O() != null) {
                                    i90Var9.Oooo0O0();
                                }
                                p90Var.OoooO0(i90Var9);
                            } else {
                                if (i90Var9.Oooo00O() != null) {
                                    i90Var9.Oooo0O0();
                                }
                                i90Var7.o000oOoO(i90Var9);
                            }
                            i90 i90Var11 = new i90(OooOo02.o0OOO0o(), p90Var.OooOo0O());
                            i90Var11.OooOO0().OooO(OooOo02.OooOO0());
                            for (m90 m90Var : (m90[]) i90Var.OooOOOO().toArray(new m90[i90Var.OooOOO()])) {
                                i90Var11.o000oOoO(m90Var);
                            }
                            i90Var.o000oOoO(i90Var11);
                            p90Var.o00ooo(OooOo02);
                            p90Var.oo000o(OooOo02);
                            p90Var.OoooOO0(i90Var, i90Var11);
                            i3++;
                            z = true;
                        }
                    }
                } else if (y80.OooO0OO(OooOoo2, o0OO00O.OooOOOO)) {
                    if (!p90Var.OooOooo(OooOoo2)) {
                        p90Var.OooOOOo(this);
                        return false;
                    }
                    p90Var.OooOOoo();
                    if (!p90Var.OooO00o().OooOoO().equals(OooOoo2)) {
                        p90Var.OooOOOo(this);
                    }
                    p90Var.o0OoOo0(OooOoo2);
                } else if (OooOoo2.equals(TtmlNode.TAG_SPAN)) {
                    return OooOO0o(w90Var, p90Var);
                } else {
                    if (OooOoo2.equals("li")) {
                        if (!p90Var.OooOooO(OooOoo2)) {
                            p90Var.OooOOOo(this);
                            return false;
                        }
                        p90Var.OooOo00(OooOoo2);
                        if (!p90Var.OooO00o().OooOoO().equals(OooOoo2)) {
                            p90Var.OooOOOo(this);
                        }
                        p90Var.o0OoOo0(OooOoo2);
                    } else if (OooOoo2.equals("body")) {
                        if (!p90Var.OooOooo("body")) {
                            p90Var.OooOOOo(this);
                            return false;
                        }
                        p90Var.o0O0O00(q90.OooOo0);
                    } else if (OooOoo2.equals("html")) {
                        if (p90Var.OooO0o0("body")) {
                            return p90Var.OooO0Oo(OooO0Oo2);
                        }
                    } else if (OooOoo2.equals("form")) {
                        k90 OooOo2 = p90Var.OooOo();
                        p90Var.o0OOO0o(null);
                        if (OooOo2 == null || !p90Var.OooOooo(OooOoo2)) {
                            p90Var.OooOOOo(this);
                            return false;
                        }
                        p90Var.OooOOoo();
                        if (!p90Var.OooO00o().OooOoO().equals(OooOoo2)) {
                            p90Var.OooOOOo(this);
                        }
                        p90Var.oo000o(OooOo2);
                    } else if (OooOoo2.equals(TtmlNode.TAG_P)) {
                        if (!p90Var.OooOoo(OooOoo2)) {
                            p90Var.OooOOOo(this);
                            p90Var.OooO0o(OooOoo2);
                            return p90Var.OooO0Oo(OooO0Oo2);
                        }
                        p90Var.OooOo00(OooOoo2);
                        if (!p90Var.OooO00o().OooOoO().equals(OooOoo2)) {
                            p90Var.OooOOOo(this);
                        }
                        p90Var.o0OoOo0(OooOoo2);
                    } else if (y80.OooO0OO(OooOoo2, o0OO00O.OooO0o)) {
                        if (!p90Var.OooOooo(OooOoo2)) {
                            p90Var.OooOOOo(this);
                            return false;
                        }
                        p90Var.OooOo00(OooOoo2);
                        if (!p90Var.OooO00o().OooOoO().equals(OooOoo2)) {
                            p90Var.OooOOOo(this);
                        }
                        p90Var.o0OoOo0(OooOoo2);
                    } else if (y80.OooO0OO(OooOoo2, o0OO00O.OooO0OO)) {
                        if (!p90Var.Oooo00O(o0OO00O.OooO0OO)) {
                            p90Var.OooOOOo(this);
                            return false;
                        }
                        p90Var.OooOo00(OooOoo2);
                        if (!p90Var.OooO00o().OooOoO().equals(OooOoo2)) {
                            p90Var.OooOOOo(this);
                        }
                        p90Var.ooOO(o0OO00O.OooO0OO);
                    } else if (OooOoo2.equals("sarcasm")) {
                        return OooOO0o(w90Var, p90Var);
                    } else {
                        if (y80.OooO0OO(OooOoo2, o0OO00O.OooO0oo)) {
                            if (!p90Var.OooOooo("name")) {
                                if (!p90Var.OooOooo(OooOoo2)) {
                                    p90Var.OooOOOo(this);
                                    return false;
                                }
                                p90Var.OooOOoo();
                                if (!p90Var.OooO00o().OooOoO().equals(OooOoo2)) {
                                    p90Var.OooOOOo(this);
                                }
                                p90Var.o0OoOo0(OooOoo2);
                                p90Var.OooOO0();
                            }
                        } else if (!OooOoo2.equals(TtmlNode.TAG_BR)) {
                            return OooOO0o(w90Var, p90Var);
                        } else {
                            p90Var.OooOOOo(this);
                            p90Var.OooO0o(TtmlNode.TAG_BR);
                            return false;
                        }
                    }
                }
            } else if (i == 5) {
                w90.OooO0O0 OooO00o2 = w90Var.OooO00o();
                if (OooO00o2.OooOOOo().equals(q90.OooOoOO)) {
                    p90Var.OooOOOo(this);
                    return false;
                } else if (!p90Var.OooOOo() || !q90.OooOO0(OooO00o2)) {
                    p90Var.o00o0O();
                    p90Var.Oooo0oO(OooO00o2);
                    p90Var.OooOOo0(false);
                } else {
                    p90Var.o00o0O();
                    p90Var.Oooo0oO(OooO00o2);
                }
            }
            return true;
        }

        public boolean OooOO0o(w90 w90Var, p90 p90Var) {
            String OooO0O02 = p90Var.OooO0oo.OooO0O0(w90Var.OooO0Oo().OooOoO());
            ArrayList<i90> OooOoo02 = p90Var.OooOoo0();
            int size = OooOoo02.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                i90 i90Var = OooOoo02.get(size);
                if (i90Var.OooOoO().equals(OooO0O02)) {
                    p90Var.OooOo00(OooO0O02);
                    if (!OooO0O02.equals(p90Var.OooO00o().OooOoO())) {
                        p90Var.OooOOOo(this);
                    }
                    p90Var.o0OoOo0(OooO0O02);
                } else if (p90Var.Ooooo00(i90Var)) {
                    p90Var.OooOOOo(this);
                    return false;
                } else {
                    size--;
                }
            }
            return true;
        }
    };
    public static final q90 OooOO0O = new q90("Text", 7) { // from class: com.google.android.exoplayer2.util.q90.o0OOO0o
        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            if (w90Var.OooO0o()) {
                p90Var.Oooo0oO(w90Var.OooO00o());
                return true;
            } else if (w90Var.OooO()) {
                p90Var.OooOOOo(this);
                p90Var.OoooooO();
                p90Var.o0O0O00(p90Var.Oooooo());
                return p90Var.OooO0Oo(w90Var);
            } else if (!w90Var.OooOO0()) {
                return true;
            } else {
                p90Var.OoooooO();
                p90Var.o0O0O00(p90Var.Oooooo());
                return true;
            }
        }
    };
    public static final q90 OooOO0o = new q90("InTable", 8) { // from class: com.google.android.exoplayer2.util.q90.o0Oo0oo
        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            if (w90Var.OooO0o()) {
                p90Var.OooooOo();
                p90Var.OooooO0();
                p90Var.o0O0O00(q90.OooOOO0);
                return p90Var.OooO0Oo(w90Var);
            } else if (w90Var.OooO0oO()) {
                p90Var.Oooo0oo(w90Var.OooO0O0());
                return true;
            } else if (w90Var.OooO0oo()) {
                p90Var.OooOOOo(this);
                return false;
            } else if (w90Var.OooOO0O()) {
                w90.OooOO0O OooO0o02 = w90Var.OooO0o0();
                String OooOoo = OooO0o02.OooOoo();
                if (OooOoo.equals("caption")) {
                    p90Var.OooOOO0();
                    p90Var.OoooO0O();
                    p90Var.Oooo0o0(OooO0o02);
                    p90Var.o0O0O00(q90.OooOOO);
                } else if (OooOoo.equals("colgroup")) {
                    p90Var.OooOOO0();
                    p90Var.Oooo0o0(OooO0o02);
                    p90Var.o0O0O00(q90.OooOOOO);
                } else if (OooOoo.equals("col")) {
                    p90Var.OooO0o("colgroup");
                    return p90Var.OooO0Oo(w90Var);
                } else if (y80.OooO0O0(OooOoo, "tbody", "tfoot", "thead")) {
                    p90Var.OooOOO0();
                    p90Var.Oooo0o0(OooO0o02);
                    p90Var.o0O0O00(q90.OooOOOo);
                } else if (y80.OooO0O0(OooOoo, "td", "th", "tr")) {
                    p90Var.OooO0o("tbody");
                    return p90Var.OooO0Oo(w90Var);
                } else if (OooOoo.equals("table")) {
                    p90Var.OooOOOo(this);
                    if (p90Var.OooO0o0("table")) {
                        return p90Var.OooO0Oo(w90Var);
                    }
                } else if (y80.OooO0O0(OooOoo, "style", "script")) {
                    return p90Var.o00O0O(w90Var, q90.OooO0oO);
                } else {
                    if (OooOoo.equals("input")) {
                        if (!OooO0o02.OooOO0.OooOOOO("type").equalsIgnoreCase("hidden")) {
                            return OooOO0o(w90Var, p90Var);
                        }
                        p90Var.Oooo(OooO0o02);
                    } else if (!OooOoo.equals("form")) {
                        return OooOO0o(w90Var, p90Var);
                    } else {
                        p90Var.OooOOOo(this);
                        if (p90Var.OooOo() != null) {
                            return false;
                        }
                        p90Var.OoooO00(OooO0o02, false);
                    }
                }
                return true;
            } else if (w90Var.OooOO0()) {
                String OooOoo2 = w90Var.OooO0Oo().OooOoo();
                if (OooOoo2.equals("table")) {
                    if (!p90Var.Oooo0OO(OooOoo2)) {
                        p90Var.OooOOOo(this);
                        return false;
                    }
                    p90Var.o0OoOo0("table");
                    p90Var.o0ooOoO();
                    return true;
                } else if (!y80.OooO0O0(OooOoo2, "body", "caption", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr")) {
                    return OooOO0o(w90Var, p90Var);
                } else {
                    p90Var.OooOOOo(this);
                    return false;
                }
            } else if (!w90Var.OooO()) {
                return OooOO0o(w90Var, p90Var);
            } else {
                if (p90Var.OooO00o().OooOoO().equals("html")) {
                    p90Var.OooOOOo(this);
                }
                return true;
            }
        }

        public boolean OooOO0o(w90 w90Var, p90 p90Var) {
            p90Var.OooOOOo(this);
            if (!y80.OooO0O0(p90Var.OooO00o().OooOoO(), "table", "tbody", "tfoot", "thead", "tr")) {
                return p90Var.o00O0O(w90Var, q90.OooOO0);
            }
            p90Var.o0Oo0oo(true);
            boolean o00O0O2 = p90Var.o00O0O(w90Var, q90.OooOO0);
            p90Var.o0Oo0oo(false);
            return o00O0O2;
        }
    };
    public static final q90 OooOOO0 = new q90("InTableText", 9) { // from class: com.google.android.exoplayer2.util.q90.OooO00o
        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            if (o0OoOo0.OooO00o[w90Var.OooO00o.ordinal()] != 5) {
                if (p90Var.OooOoOO().size() > 0) {
                    for (String str : p90Var.OooOoOO()) {
                        if (!q90.OooO(str)) {
                            p90Var.OooOOOo(this);
                            if (y80.OooO0O0(p90Var.OooO00o().OooOoO(), "table", "tbody", "tfoot", "thead", "tr")) {
                                p90Var.o0Oo0oo(true);
                                w90.OooO0O0 oooO0O0 = new w90.OooO0O0();
                                oooO0O0.OooOOOO(str);
                                p90Var.o00O0O(oooO0O0, q90.OooOO0);
                                p90Var.o0Oo0oo(false);
                            } else {
                                w90.OooO0O0 oooO0O02 = new w90.OooO0O0();
                                oooO0O02.OooOOOO(str);
                                p90Var.o00O0O(oooO0O02, q90.OooOO0);
                            }
                        } else {
                            w90.OooO0O0 oooO0O03 = new w90.OooO0O0();
                            oooO0O03.OooOOOO(str);
                            p90Var.Oooo0oO(oooO0O03);
                        }
                    }
                    p90Var.OooooOo();
                }
                p90Var.o0O0O00(p90Var.Oooooo());
                return p90Var.OooO0Oo(w90Var);
            }
            w90.OooO0O0 OooO00o2 = w90Var.OooO00o();
            if (OooO00o2.OooOOOo().equals(q90.OooOoOO)) {
                p90Var.OooOOOo(this);
                return false;
            }
            p90Var.OooOoOO().add(OooO00o2.OooOOOo());
            return true;
        }
    };
    public static final q90 OooOOO = new q90("InCaption", 10) { // from class: com.google.android.exoplayer2.util.q90.OooO0O0
        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            if (!w90Var.OooOO0() || !w90Var.OooO0Oo().OooOoo().equals("caption")) {
                if ((w90Var.OooOO0O() && y80.OooO0O0(w90Var.OooO0o0().OooOoo(), "caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr")) || (w90Var.OooOO0() && w90Var.OooO0Oo().OooOoo().equals("table"))) {
                    p90Var.OooOOOo(this);
                    if (p90Var.OooO0o0("caption")) {
                        return p90Var.OooO0Oo(w90Var);
                    }
                    return true;
                } else if (!w90Var.OooOO0() || !y80.OooO0O0(w90Var.OooO0Oo().OooOoo(), "body", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr")) {
                    return p90Var.o00O0O(w90Var, q90.OooOO0);
                } else {
                    p90Var.OooOOOo(this);
                    return false;
                }
            } else if (!p90Var.Oooo0OO(w90Var.OooO0Oo().OooOoo())) {
                p90Var.OooOOOo(this);
                return false;
            } else {
                p90Var.OooOOoo();
                if (!p90Var.OooO00o().OooOoO().equals("caption")) {
                    p90Var.OooOOOo(this);
                }
                p90Var.o0OoOo0("caption");
                p90Var.OooOO0();
                p90Var.o0O0O00(q90.OooOO0o);
                return true;
            }
        }
    };
    public static final q90 OooOOOO = new q90("InColumnGroup", 11) { // from class: com.google.android.exoplayer2.util.q90.OooO0OO
        /* JADX WARN: Code restructure failed: missing block: B:37:0x008d, code lost:
            if (r2.equals("html") == false) goto L41;
         */
        /* JADX WARN: Removed duplicated region for block: B:43:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00a8  */
        @Override // com.google.android.exoplayer2.util.q90
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean OooOO0O(com.google.android.exoplayer2.util.w90 r9, com.google.android.exoplayer2.util.p90 r10) {
            /*
                r8 = this;
                boolean r0 = com.google.android.exoplayer2.util.q90.OooO00o(r9)
                r1 = 1
                if (r0 == 0) goto Lf
                com.google.android.exoplayer2.util.w90$OooO0O0 r9 = r9.OooO00o()
                r10.Oooo0oO(r9)
                return r1
            Lf:
                int[] r0 = com.google.android.exoplayer2.util.q90.o0OoOo0.OooO00o
                com.google.android.exoplayer2.util.w90$OooOOO r2 = r9.OooO00o
                int r2 = r2.ordinal()
                r0 = r0[r2]
                if (r0 == r1) goto Lb3
                r2 = 2
                if (r0 == r2) goto Laf
                r2 = 3
                r3 = 0
                java.lang.String r4 = "html"
                if (r0 == r2) goto L71
                r2 = 4
                if (r0 == r2) goto L43
                r2 = 6
                if (r0 == r2) goto L2f
                boolean r9 = r8.OooOO0o(r9, r10)
                return r9
            L2f:
                com.google.android.exoplayer2.util.i90 r0 = r10.OooO00o()
                java.lang.String r0 = r0.OooOoO()
                boolean r0 = r0.equals(r4)
                if (r0 == 0) goto L3e
                return r1
            L3e:
                boolean r9 = r8.OooOO0o(r9, r10)
                return r9
            L43:
                com.google.android.exoplayer2.util.w90$OooOO0 r0 = r9.OooO0Oo()
                java.lang.String r0 = r0.OooO0OO
                java.lang.String r2 = "colgroup"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L6c
                com.google.android.exoplayer2.util.i90 r9 = r10.OooO00o()
                java.lang.String r9 = r9.OooOoO()
                boolean r9 = r9.equals(r4)
                if (r9 == 0) goto L63
                r10.OooOOOo(r8)
                return r3
            L63:
                r10.OoooooO()
                com.google.android.exoplayer2.util.q90 r9 = com.google.android.exoplayer2.util.q90.OooOO0o
                r10.o0O0O00(r9)
                goto Lba
            L6c:
                boolean r9 = r8.OooOO0o(r9, r10)
                return r9
            L71:
                com.google.android.exoplayer2.util.w90$OooOO0O r0 = r9.OooO0o0()
                java.lang.String r2 = r0.OooOoo()
                r5 = -1
                int r6 = r2.hashCode()
                r7 = 98688(0x18180, float:1.38291E-40)
                if (r6 == r7) goto L90
                r7 = 3213227(0x3107ab, float:4.50269E-39)
                if (r6 == r7) goto L89
                goto L9a
            L89:
                boolean r2 = r2.equals(r4)
                if (r2 == 0) goto L9a
                goto L9b
            L90:
                java.lang.String r3 = "col"
                boolean r2 = r2.equals(r3)
                if (r2 == 0) goto L9a
                r3 = 1
                goto L9b
            L9a:
                r3 = -1
            L9b:
                if (r3 == 0) goto La8
                if (r3 == r1) goto La4
                boolean r9 = r8.OooOO0o(r9, r10)
                return r9
            La4:
                r10.Oooo(r0)
                goto Lba
            La8:
                com.google.android.exoplayer2.util.q90 r0 = com.google.android.exoplayer2.util.q90.OooOO0
                boolean r9 = r10.o00O0O(r9, r0)
                return r9
            Laf:
                r10.OooOOOo(r8)
                goto Lba
            Lb3:
                com.google.android.exoplayer2.util.w90$OooO0OO r9 = r9.OooO0O0()
                r10.Oooo0oo(r9)
            Lba:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.q90.OooO0OO.OooOO0O(com.google.android.exoplayer2.util.w90, com.google.android.exoplayer2.util.p90):boolean");
        }

        public final boolean OooOO0o(w90 w90Var, aa0 aa0Var) {
            if (aa0Var.OooO0o0("colgroup")) {
                return aa0Var.OooO0Oo(w90Var);
            }
            return true;
        }
    };
    public static final q90 OooOOOo = new q90("InTableBody", 12) { // from class: com.google.android.exoplayer2.util.q90.OooO0o
        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            int i = o0OoOo0.OooO00o[w90Var.OooO00o.ordinal()];
            if (i == 3) {
                w90.OooOO0O OooO0o02 = w90Var.OooO0o0();
                String OooOoo = OooO0o02.OooOoo();
                if (OooOoo.equals("template")) {
                    p90Var.Oooo0o0(OooO0o02);
                    return true;
                } else if (OooOoo.equals("tr")) {
                    p90Var.OooOO0o();
                    p90Var.Oooo0o0(OooO0o02);
                    p90Var.o0O0O00(q90.OooOOo0);
                    return true;
                } else if (y80.OooO0O0(OooOoo, "th", "td")) {
                    p90Var.OooOOOo(this);
                    p90Var.OooO0o("tr");
                    return p90Var.OooO0Oo(OooO0o02);
                } else if (y80.OooO0O0(OooOoo, "caption", "col", "colgroup", "tbody", "tfoot", "thead")) {
                    return OooOOO0(w90Var, p90Var);
                } else {
                    return OooOO0o(w90Var, p90Var);
                }
            } else if (i != 4) {
                return OooOO0o(w90Var, p90Var);
            } else {
                String OooOoo2 = w90Var.OooO0Oo().OooOoo();
                if (y80.OooO0O0(OooOoo2, "tbody", "tfoot", "thead")) {
                    if (!p90Var.Oooo0OO(OooOoo2)) {
                        p90Var.OooOOOo(this);
                        return false;
                    }
                    p90Var.OooOO0o();
                    p90Var.OoooooO();
                    p90Var.o0O0O00(q90.OooOO0o);
                    return true;
                } else if (OooOoo2.equals("table")) {
                    return OooOOO0(w90Var, p90Var);
                } else {
                    if (!y80.OooO0O0(OooOoo2, "body", "caption", "col", "colgroup", "html", "td", "th", "tr")) {
                        return OooOO0o(w90Var, p90Var);
                    }
                    p90Var.OooOOOo(this);
                    return false;
                }
            }
        }

        public final boolean OooOO0o(w90 w90Var, p90 p90Var) {
            return p90Var.o00O0O(w90Var, q90.OooOO0o);
        }

        public final boolean OooOOO0(w90 w90Var, p90 p90Var) {
            if (p90Var.Oooo0OO("tbody") || p90Var.Oooo0OO("thead") || p90Var.OooOooo("tfoot")) {
                p90Var.OooOO0o();
                p90Var.OooO0o0(p90Var.OooO00o().OooOoO());
                return p90Var.OooO0Oo(w90Var);
            }
            p90Var.OooOOOo(this);
            return false;
        }
    };
    public static final q90 OooOOo0 = new q90("InRow", 13) { // from class: com.google.android.exoplayer2.util.q90.OooO
        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            if (w90Var.OooOO0O()) {
                w90.OooOO0O OooO0o02 = w90Var.OooO0o0();
                String OooOoo = OooO0o02.OooOoo();
                if (OooOoo.equals("template")) {
                    p90Var.Oooo0o0(OooO0o02);
                    return true;
                } else if (y80.OooO0O0(OooOoo, "th", "td")) {
                    p90Var.OooOOO();
                    p90Var.Oooo0o0(OooO0o02);
                    p90Var.o0O0O00(q90.OooOOo);
                    p90Var.OoooO0O();
                    return true;
                } else if (y80.OooO0O0(OooOoo, "caption", "col", "colgroup", "tbody", "tfoot", "thead", "tr")) {
                    return OooOOO0(w90Var, p90Var);
                } else {
                    return OooOO0o(w90Var, p90Var);
                }
            } else if (!w90Var.OooOO0()) {
                return OooOO0o(w90Var, p90Var);
            } else {
                String OooOoo2 = w90Var.OooO0Oo().OooOoo();
                if (OooOoo2.equals("tr")) {
                    if (!p90Var.Oooo0OO(OooOoo2)) {
                        p90Var.OooOOOo(this);
                        return false;
                    }
                    p90Var.OooOOO();
                    p90Var.OoooooO();
                    p90Var.o0O0O00(q90.OooOOOo);
                    return true;
                } else if (OooOoo2.equals("table")) {
                    return OooOOO0(w90Var, p90Var);
                } else {
                    if (y80.OooO0O0(OooOoo2, "tbody", "tfoot", "thead")) {
                        if (!p90Var.Oooo0OO(OooOoo2)) {
                            p90Var.OooOOOo(this);
                            return false;
                        }
                        p90Var.OooO0o0("tr");
                        return p90Var.OooO0Oo(w90Var);
                    } else if (!y80.OooO0O0(OooOoo2, "body", "caption", "col", "colgroup", "html", "td", "th")) {
                        return OooOO0o(w90Var, p90Var);
                    } else {
                        p90Var.OooOOOo(this);
                        return false;
                    }
                }
            }
        }

        public final boolean OooOO0o(w90 w90Var, p90 p90Var) {
            return p90Var.o00O0O(w90Var, q90.OooOO0o);
        }

        public final boolean OooOOO0(w90 w90Var, aa0 aa0Var) {
            if (aa0Var.OooO0o0("tr")) {
                return aa0Var.OooO0Oo(w90Var);
            }
            return false;
        }
    };
    public static final q90 OooOOo = new q90("InCell", 14) { // from class: com.google.android.exoplayer2.util.q90.OooOO0
        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            if (w90Var.OooOO0()) {
                String OooOoo = w90Var.OooO0Oo().OooOoo();
                if (y80.OooO0O0(OooOoo, "td", "th")) {
                    if (!p90Var.Oooo0OO(OooOoo)) {
                        p90Var.OooOOOo(this);
                        p90Var.o0O0O00(q90.OooOOo0);
                        return false;
                    }
                    p90Var.OooOOoo();
                    if (!p90Var.OooO00o().OooOoO().equals(OooOoo)) {
                        p90Var.OooOOOo(this);
                    }
                    p90Var.o0OoOo0(OooOoo);
                    p90Var.OooOO0();
                    p90Var.o0O0O00(q90.OooOOo0);
                    return true;
                } else if (y80.OooO0O0(OooOoo, "body", "caption", "col", "colgroup", "html")) {
                    p90Var.OooOOOo(this);
                    return false;
                } else if (!y80.OooO0O0(OooOoo, "table", "tbody", "tfoot", "thead", "tr")) {
                    return OooOO0o(w90Var, p90Var);
                } else {
                    if (!p90Var.Oooo0OO(OooOoo)) {
                        p90Var.OooOOOo(this);
                        return false;
                    }
                    OooOOO0(p90Var);
                    return p90Var.OooO0Oo(w90Var);
                }
            } else if (!w90Var.OooOO0O() || !y80.OooO0O0(w90Var.OooO0o0().OooOoo(), "caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr")) {
                return OooOO0o(w90Var, p90Var);
            } else {
                if (p90Var.Oooo0OO("td") || p90Var.Oooo0OO("th")) {
                    OooOOO0(p90Var);
                    return p90Var.OooO0Oo(w90Var);
                }
                p90Var.OooOOOo(this);
                return false;
            }
        }

        public final boolean OooOO0o(w90 w90Var, p90 p90Var) {
            return p90Var.o00O0O(w90Var, q90.OooOO0);
        }

        public final void OooOOO0(p90 p90Var) {
            if (p90Var.Oooo0OO("td")) {
                p90Var.OooO0o0("td");
            } else {
                p90Var.OooO0o0("th");
            }
        }
    };
    public static final q90 OooOOoo = new q90("InSelect", 15) { // from class: com.google.android.exoplayer2.util.q90.OooOO0O
        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            switch (o0OoOo0.OooO00o[w90Var.OooO00o.ordinal()]) {
                case 1:
                    p90Var.Oooo0oo(w90Var.OooO0O0());
                    break;
                case 2:
                    p90Var.OooOOOo(this);
                    return false;
                case 3:
                    w90.OooOO0O OooO0o02 = w90Var.OooO0o0();
                    String OooOoo = OooO0o02.OooOoo();
                    if (OooOoo.equals("html")) {
                        return p90Var.o00O0O(OooO0o02, q90.OooOO0);
                    }
                    if (OooOoo.equals("option")) {
                        if (p90Var.OooO00o().OooOoO().equals("option")) {
                            p90Var.OooO0o0("option");
                        }
                        p90Var.Oooo0o0(OooO0o02);
                        break;
                    } else if (OooOoo.equals("optgroup")) {
                        if (p90Var.OooO00o().OooOoO().equals("option")) {
                            p90Var.OooO0o0("option");
                        } else if (p90Var.OooO00o().OooOoO().equals("optgroup")) {
                            p90Var.OooO0o0("optgroup");
                        }
                        p90Var.Oooo0o0(OooO0o02);
                        break;
                    } else if (OooOoo.equals("select")) {
                        p90Var.OooOOOo(this);
                        return p90Var.OooO0o0("select");
                    } else if (y80.OooO0O0(OooOoo, "input", "keygen", "textarea")) {
                        p90Var.OooOOOo(this);
                        if (!p90Var.Oooo00o("select")) {
                            return false;
                        }
                        p90Var.OooO0o0("select");
                        return p90Var.OooO0Oo(OooO0o02);
                    } else if (OooOoo.equals("script")) {
                        return p90Var.o00O0O(w90Var, q90.OooO0oO);
                    } else {
                        return OooOO0o(w90Var, p90Var);
                    }
                case 4:
                    String OooOoo2 = w90Var.OooO0Oo().OooOoo();
                    char c = 65535;
                    int hashCode = OooOoo2.hashCode();
                    if (hashCode != -1010136971) {
                        if (hashCode != -906021636) {
                            if (hashCode == -80773204 && OooOoo2.equals("optgroup")) {
                                c = 0;
                            }
                        } else if (OooOoo2.equals("select")) {
                            c = 2;
                        }
                    } else if (OooOoo2.equals("option")) {
                        c = 1;
                    }
                    if (c != 0) {
                        if (c == 1) {
                            if (!p90Var.OooO00o().OooOoO().equals("option")) {
                                p90Var.OooOOOo(this);
                                break;
                            } else {
                                p90Var.OoooooO();
                                break;
                            }
                        } else if (c == 2) {
                            if (p90Var.Oooo00o(OooOoo2)) {
                                p90Var.o0OoOo0(OooOoo2);
                                p90Var.o0ooOoO();
                                break;
                            } else {
                                p90Var.OooOOOo(this);
                                return false;
                            }
                        } else {
                            return OooOO0o(w90Var, p90Var);
                        }
                    } else {
                        if (p90Var.OooO00o().OooOoO().equals("option") && p90Var.OooO(p90Var.OooO00o()) != null && p90Var.OooO(p90Var.OooO00o()).OooOoO().equals("optgroup")) {
                            p90Var.OooO0o0("option");
                        }
                        if (!p90Var.OooO00o().OooOoO().equals("optgroup")) {
                            p90Var.OooOOOo(this);
                            break;
                        } else {
                            p90Var.OoooooO();
                            break;
                        }
                    }
                    break;
                case 5:
                    w90.OooO0O0 OooO00o2 = w90Var.OooO00o();
                    if (!OooO00o2.OooOOOo().equals(q90.OooOoOO)) {
                        p90Var.Oooo0oO(OooO00o2);
                        break;
                    } else {
                        p90Var.OooOOOo(this);
                        return false;
                    }
                case 6:
                    if (!p90Var.OooO00o().OooOoO().equals("html")) {
                        p90Var.OooOOOo(this);
                        break;
                    }
                    break;
                default:
                    return OooOO0o(w90Var, p90Var);
            }
            return true;
        }

        public final boolean OooOO0o(w90 w90Var, p90 p90Var) {
            p90Var.OooOOOo(this);
            return false;
        }
    };
    public static final q90 OooOo00 = new q90("InSelectInTable", 16) { // from class: com.google.android.exoplayer2.util.q90.OooOOO0
        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            if (w90Var.OooOO0O() && y80.OooO0O0(w90Var.OooO0o0().OooOoo(), "caption", "table", "tbody", "tfoot", "thead", "tr", "td", "th")) {
                p90Var.OooOOOo(this);
                p90Var.OooO0o0("select");
                return p90Var.OooO0Oo(w90Var);
            } else if (!w90Var.OooOO0() || !y80.OooO0O0(w90Var.OooO0Oo().OooOoo(), "caption", "table", "tbody", "tfoot", "thead", "tr", "td", "th")) {
                return p90Var.o00O0O(w90Var, q90.OooOOoo);
            } else {
                p90Var.OooOOOo(this);
                if (!p90Var.Oooo0OO(w90Var.OooO0Oo().OooOoo())) {
                    return false;
                }
                p90Var.OooO0o0("select");
                return p90Var.OooO0Oo(w90Var);
            }
        }
    };
    public static final q90 OooOo0 = new q90("AfterBody", 17) { // from class: com.google.android.exoplayer2.util.q90.OooOOO
        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            if (q90.OooOO0(w90Var)) {
                return p90Var.o00O0O(w90Var, q90.OooOO0);
            }
            if (w90Var.OooO0oO()) {
                p90Var.Oooo0oo(w90Var.OooO0O0());
                return true;
            } else if (w90Var.OooO0oo()) {
                p90Var.OooOOOo(this);
                return false;
            } else if (w90Var.OooOO0O() && w90Var.OooO0o0().OooOoo().equals("html")) {
                return p90Var.o00O0O(w90Var, q90.OooOO0);
            } else {
                if (!w90Var.OooOO0() || !w90Var.OooO0Oo().OooOoo().equals("html")) {
                    if (w90Var.OooO()) {
                        return true;
                    }
                    p90Var.OooOOOo(this);
                    p90Var.o0O0O00(q90.OooOO0);
                    return p90Var.OooO0Oo(w90Var);
                } else if (p90Var.OoooOo0()) {
                    p90Var.OooOOOo(this);
                    return false;
                } else {
                    p90Var.o0O0O00(q90.OooOo);
                    return true;
                }
            }
        }
    };
    public static final q90 OooOo0O = new q90("InFrameset", 18) { // from class: com.google.android.exoplayer2.util.q90.OooOOOO
        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            if (q90.OooOO0(w90Var)) {
                p90Var.Oooo0oO(w90Var.OooO00o());
            } else if (w90Var.OooO0oO()) {
                p90Var.Oooo0oo(w90Var.OooO0O0());
            } else if (w90Var.OooO0oo()) {
                p90Var.OooOOOo(this);
                return false;
            } else if (w90Var.OooOO0O()) {
                w90.OooOO0O OooO0o02 = w90Var.OooO0o0();
                String OooOoo = OooO0o02.OooOoo();
                char c = 65535;
                switch (OooOoo.hashCode()) {
                    case -1644953643:
                        if (OooOoo.equals("frameset")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 3213227:
                        if (OooOoo.equals("html")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 97692013:
                        if (OooOoo.equals("frame")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 1192721831:
                        if (OooOoo.equals("noframes")) {
                            c = 3;
                            break;
                        }
                        break;
                }
                if (c == 0) {
                    return p90Var.o00O0O(OooO0o02, q90.OooOO0);
                }
                if (c == 1) {
                    p90Var.Oooo0o0(OooO0o02);
                } else if (c == 2) {
                    p90Var.Oooo(OooO0o02);
                } else if (c == 3) {
                    return p90Var.o00O0O(OooO0o02, q90.OooO0oO);
                } else {
                    p90Var.OooOOOo(this);
                    return false;
                }
            } else if (!w90Var.OooOO0() || !w90Var.OooO0Oo().OooOoo().equals("frameset")) {
                if (!w90Var.OooO()) {
                    p90Var.OooOOOo(this);
                    return false;
                } else if (!p90Var.OooO00o().OooOoO().equals("html")) {
                    p90Var.OooOOOo(this);
                }
            } else if (p90Var.OooO00o().OooOoO().equals("html")) {
                p90Var.OooOOOo(this);
                return false;
            } else {
                p90Var.OoooooO();
                if (!p90Var.OoooOo0() && !p90Var.OooO00o().OooOoO().equals("frameset")) {
                    p90Var.o0O0O00(q90.OooOo0o);
                }
            }
            return true;
        }
    };
    public static final q90 OooOo0o = new q90("AfterFrameset", 19) { // from class: com.google.android.exoplayer2.util.q90.OooOo
        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            if (q90.OooOO0(w90Var)) {
                p90Var.Oooo0oO(w90Var.OooO00o());
                return true;
            } else if (w90Var.OooO0oO()) {
                p90Var.Oooo0oo(w90Var.OooO0O0());
                return true;
            } else if (w90Var.OooO0oo()) {
                p90Var.OooOOOo(this);
                return false;
            } else if (w90Var.OooOO0O() && w90Var.OooO0o0().OooOoo().equals("html")) {
                return p90Var.o00O0O(w90Var, q90.OooOO0);
            } else {
                if (w90Var.OooOO0() && w90Var.OooO0Oo().OooOoo().equals("html")) {
                    p90Var.o0O0O00(q90.OooOoO0);
                    return true;
                } else if (w90Var.OooOO0O() && w90Var.OooO0o0().OooOoo().equals("noframes")) {
                    return p90Var.o00O0O(w90Var, q90.OooO0oO);
                } else {
                    if (w90Var.OooO()) {
                        return true;
                    }
                    p90Var.OooOOOo(this);
                    return false;
                }
            }
        }
    };
    public static final q90 OooOo = new q90("AfterAfterBody", 20) { // from class: com.google.android.exoplayer2.util.q90.Oooo000
        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            if (w90Var.OooO0oO()) {
                p90Var.Oooo0oo(w90Var.OooO0O0());
                return true;
            } else if (w90Var.OooO0oo() || q90.OooOO0(w90Var) || (w90Var.OooOO0O() && w90Var.OooO0o0().OooOoo().equals("html"))) {
                return p90Var.o00O0O(w90Var, q90.OooOO0);
            } else {
                if (w90Var.OooO()) {
                    return true;
                }
                p90Var.OooOOOo(this);
                p90Var.o0O0O00(q90.OooOO0);
                return p90Var.OooO0Oo(w90Var);
            }
        }
    };
    public static final q90 OooOoO0 = new q90("AfterAfterFrameset", 21) { // from class: com.google.android.exoplayer2.util.q90.Oooo0
        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            if (w90Var.OooO0oO()) {
                p90Var.Oooo0oo(w90Var.OooO0O0());
                return true;
            } else if (w90Var.OooO0oo() || q90.OooOO0(w90Var) || (w90Var.OooOO0O() && w90Var.OooO0o0().OooOoo().equals("html"))) {
                return p90Var.o00O0O(w90Var, q90.OooOO0);
            } else {
                if (w90Var.OooO()) {
                    return true;
                }
                if (w90Var.OooOO0O() && w90Var.OooO0o0().OooOoo().equals("noframes")) {
                    return p90Var.o00O0O(w90Var, q90.OooO0oO);
                }
                p90Var.OooOOOo(this);
                return false;
            }
        }
    };
    public static String OooOoOO = String.valueOf((char) 0);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes6.dex */
    public final class OooOo00 extends q90 {
        public OooOo00(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.android.exoplayer2.util.q90
        public boolean OooOO0O(w90 w90Var, p90 p90Var) {
            if (q90.OooOO0(w90Var)) {
                return true;
            }
            if (w90Var.OooO0oO()) {
                p90Var.Oooo0oo(w90Var.OooO0O0());
            } else if (w90Var.OooO0oo()) {
                w90.OooO0o OooO0OO = w90Var.OooO0OO();
                h90 h90Var = new h90(p90Var.OooO0oo.OooO0O0(OooO0OO.OooOOOO()), OooO0OO.OooOOo0(), OooO0OO.OooOOo());
                h90Var.OoooOOO(OooO0OO.OooOOOo());
                p90Var.OooOo0o().o000oOoO(h90Var);
                if (OooO0OO.OooOOoo()) {
                    p90Var.OooOo0o().o000000(g90.OooO0O0.quirks);
                }
                p90Var.o0O0O00(q90.OooO0o0);
            } else {
                p90Var.o0O0O00(q90.OooO0o0);
                return p90Var.OooO0Oo(w90Var);
            }
            return true;
        }
    }

    /* loaded from: classes6.dex */
    public static final class o0OO00O {
        public static final String[] OooO00o = {"base", "basefont", "bgsound", "command", "link", "meta", "noframes", "script", "style", "title"};
        public static final String[] OooO0O0 = {"address", "article", "aside", "blockquote", TtmlNode.CENTER, "details", "dir", TtmlNode.TAG_DIV, "dl", "fieldset", "figcaption", "figure", "footer", TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER, "hgroup", SupportMenuInflater.XML_MENU, "nav", "ol", TtmlNode.TAG_P, "section", "summary", "ul"};
        public static final String[] OooO0OO = {"h1", "h2", "h3", "h4", "h5", "h6"};
        public static final String[] OooO0Oo = {"listing", "pre"};
        public static final String[] OooO0o0 = {"address", TtmlNode.TAG_DIV, TtmlNode.TAG_P};
        public static final String[] OooO0o = {"dd", "dt"};
        public static final String[] OooO0oO = {WebvttCueParser.TAG_BOLD, "big", "code", "em", "font", WebvttCueParser.TAG_ITALIC, "s", "small", "strike", "strong", TtmlNode.TAG_TT, WebvttCueParser.TAG_UNDERLINE};
        public static final String[] OooO0oo = {"applet", "marquee", "object"};
        public static final String[] OooO = {"area", TtmlNode.TAG_BR, "embed", "img", "keygen", "wbr"};
        public static final String[] OooOO0 = {"param", GlideExecutor.DEFAULT_SOURCE_EXECUTOR_NAME, "track"};
        public static final String[] OooOO0O = {"action", "name", "prompt"};
        public static final String[] OooOO0o = {"optgroup", "option"};
        public static final String[] OooOOO0 = {"rp", "rt"};
        public static final String[] OooOOO = {"caption", "col", "colgroup", "frame", TtmlNode.TAG_HEAD, "tbody", "td", "tfoot", "th", "thead", "tr"};
        public static final String[] OooOOOO = {"address", "article", "aside", "blockquote", "button", TtmlNode.CENTER, "details", "dir", TtmlNode.TAG_DIV, "dl", "fieldset", "figcaption", "figure", "footer", TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER, "hgroup", "listing", SupportMenuInflater.XML_MENU, "nav", "ol", "pre", "section", "summary", "ul"};
        public static final String[] OooOOOo = {ParcelUtils.INNER_BUNDLE_KEY, WebvttCueParser.TAG_BOLD, "big", "code", "em", "font", WebvttCueParser.TAG_ITALIC, "nobr", "s", "small", "strike", "strong", TtmlNode.TAG_TT, WebvttCueParser.TAG_UNDERLINE};
        public static final String[] OooOOo0 = {"table", "tbody", "tfoot", "thead", "tr"};
    }

    /* loaded from: classes6.dex */
    public static /* synthetic */ class o0OoOo0 {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[w90.OooOOO.values().length];
            OooO00o = iArr;
            try {
                iArr[w90.OooOOO.Comment.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[w90.OooOOO.Doctype.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[w90.OooOOO.StartTag.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[w90.OooOOO.EndTag.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[w90.OooOOO.Character.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                OooO00o[w90.OooOOO.EOF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        q90 o000oooo = new q90("ForeignContent", 22) { // from class: com.google.android.exoplayer2.util.q90.o000oOoO
            @Override // com.google.android.exoplayer2.util.q90
            public boolean OooOO0O(w90 w90Var, p90 p90Var) {
                return true;
            }
        };
        OooOoO = o000oooo;
        OooOoo0 = new q90[]{OooO0Oo, OooO0o0, OooO0o, OooO0oO, OooO0oo, OooO, OooOO0, OooOO0O, OooOO0o, OooOOO0, OooOOO, OooOOOO, OooOOOo, OooOOo0, OooOOo, OooOOoo, OooOo00, OooOo0, OooOo0O, OooOo0o, OooOo, OooOoO0, o000oooo};
    }

    public q90(String str, int i) {
    }

    public static boolean OooO(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (!y80.OooO0oO(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static void OooO0oO(w90.OooOO0O oooOO0O, p90 p90Var) {
        p90Var.OooO0O0.OooOo0(z90.OooO0oo);
        p90Var.OooooO0();
        p90Var.o0O0O00(OooOO0O);
        p90Var.Oooo0o0(oooOO0O);
    }

    public static void OooO0oo(w90.OooOO0O oooOO0O, p90 p90Var) {
        p90Var.OooO0O0.OooOo0(z90.OooO0o);
        p90Var.OooooO0();
        p90Var.o0O0O00(OooOO0O);
        p90Var.Oooo0o0(oooOO0O);
    }

    public static boolean OooOO0(w90 w90Var) {
        if (w90Var.OooO0o()) {
            return OooO(w90Var.OooO00o().OooOOOo());
        }
        return false;
    }

    public static q90 valueOf(String str) {
        return (q90) Enum.valueOf(q90.class, str);
    }

    public static q90[] values() {
        return (q90[]) OooOoo0.clone();
    }

    public abstract boolean OooOO0O(w90 w90Var, p90 p90Var);

    public /* synthetic */ q90(String str, int i, OooOo00 oooOo00) {
        this(str, i);
    }
}
