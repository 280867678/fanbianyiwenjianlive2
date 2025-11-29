package com.google.android.exoplayer2.util;

import androidx.appcompat.view.SupportMenuInflater;
import androidx.core.app.NotificationCompatJellybean;
import androidx.versionedparcelable.ParcelUtils;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class v90 {
    public static final String[] OooOO0O;
    public String OooO00o;
    public static final Map<String, v90> OooOO0 = new HashMap();
    public static final String[] OooOO0o = {"object", "base", "font", TtmlNode.TAG_TT, WebvttCueParser.TAG_ITALIC, WebvttCueParser.TAG_BOLD, WebvttCueParser.TAG_UNDERLINE, "big", "small", "em", "strong", "dfn", "code", "samp", "kbd", "var", "cite", "abbr", "time", "acronym", "mark", "ruby", "rt", "rp", ParcelUtils.INNER_BUNDLE_KEY, "img", TtmlNode.TAG_BR, "wbr", "map", "q", "sub", "sup", "bdo", "iframe", "embed", TtmlNode.TAG_SPAN, "input", "select", "textarea", NotificationCompatJellybean.KEY_LABEL, "button", "optgroup", "option", "legend", "datalist", "keygen", "output", "progress", "meter", "area", "param", GlideExecutor.DEFAULT_SOURCE_EXECUTOR_NAME, "track", "summary", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", GlideExecutor.DEFAULT_SOURCE_EXECUTOR_NAME, "track", "data", "bdi", "s"};
    public static final String[] OooOOO0 = {"meta", "link", "base", "frame", "img", TtmlNode.TAG_BR, "wbr", "embed", "hr", "input", "keygen", "col", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", GlideExecutor.DEFAULT_SOURCE_EXECUTOR_NAME, "track"};
    public static final String[] OooOOO = {"title", ParcelUtils.INNER_BUNDLE_KEY, TtmlNode.TAG_P, "h1", "h2", "h3", "h4", "h5", "h6", "pre", "address", "li", "th", "td", "script", "style", "ins", "del", "s"};
    public static final String[] OooOOOO = {"pre", "plaintext", "title", "textarea"};
    public static final String[] OooOOOo = {"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"};
    public static final String[] OooOOo0 = {"input", "keygen", "object", "select", "textarea"};
    public boolean OooO0O0 = true;
    public boolean OooO0OO = true;
    public boolean OooO0Oo = true;
    public boolean OooO0o0 = false;
    public boolean OooO0o = false;
    public boolean OooO0oO = false;
    public boolean OooO0oo = false;
    public boolean OooO = false;

    static {
        String[] strArr = {"html", TtmlNode.TAG_HEAD, "body", "frameset", "script", "noscript", "style", "meta", "link", "title", "frame", "noframes", "section", "nav", "aside", "hgroup", TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER, "footer", TtmlNode.TAG_P, "h1", "h2", "h3", "h4", "h5", "h6", "ul", "ol", "pre", TtmlNode.TAG_DIV, "blockquote", "hr", "address", "figure", "figcaption", "form", "fieldset", "ins", "del", "dl", "dt", "dd", "li", "table", "caption", "thead", "tfoot", "tbody", "colgroup", "col", "tr", "th", "td", "video", "audio", "canvas", "details", SupportMenuInflater.XML_MENU, "plaintext", "template", "article", "main", "svg", "math"};
        OooOO0O = strArr;
        for (String str : strArr) {
            OooO(new v90(str));
        }
        for (String str2 : OooOO0o) {
            v90 v90Var = new v90(str2);
            v90Var.OooO0O0 = false;
            v90Var.OooO0OO = false;
            OooO(v90Var);
        }
        for (String str3 : OooOOO0) {
            v90 v90Var2 = OooOO0.get(str3);
            z80.OooOO0(v90Var2);
            v90Var2.OooO0Oo = false;
            v90Var2.OooO0o0 = true;
        }
        for (String str4 : OooOOO) {
            v90 v90Var3 = OooOO0.get(str4);
            z80.OooOO0(v90Var3);
            v90Var3.OooO0OO = false;
        }
        for (String str5 : OooOOOO) {
            v90 v90Var4 = OooOO0.get(str5);
            z80.OooOO0(v90Var4);
            v90Var4.OooO0oO = true;
        }
        for (String str6 : OooOOOo) {
            v90 v90Var5 = OooOO0.get(str6);
            z80.OooOO0(v90Var5);
            v90Var5.OooO0oo = true;
        }
        for (String str7 : OooOOo0) {
            v90 v90Var6 = OooOO0.get(str7);
            z80.OooOO0(v90Var6);
            v90Var6.OooO = true;
        }
    }

    public v90(String str) {
        this.OooO00o = str;
    }

    public static void OooO(v90 v90Var) {
        OooOO0.put(v90Var.OooO00o, v90Var);
    }

    public static v90 OooOO0O(String str, t90 t90Var) {
        z80.OooOO0(str);
        v90 v90Var = OooOO0.get(str);
        if (v90Var != null) {
            return v90Var;
        }
        String OooO0O0 = t90Var.OooO0O0(str);
        z80.OooO0oo(OooO0O0);
        v90 v90Var2 = OooOO0.get(OooO0O0);
        if (v90Var2 != null) {
            return v90Var2;
        }
        v90 v90Var3 = new v90(OooO0O0);
        v90Var3.OooO0O0 = false;
        return v90Var3;
    }

    public boolean OooO00o() {
        return this.OooO0OO;
    }

    public String OooO0O0() {
        return this.OooO00o;
    }

    public boolean OooO0OO() {
        return this.OooO0O0;
    }

    public boolean OooO0Oo() {
        return this.OooO0o0;
    }

    public boolean OooO0o() {
        return OooOO0.containsKey(this.OooO00o);
    }

    public boolean OooO0o0() {
        return this.OooO0oo;
    }

    public boolean OooO0oO() {
        return this.OooO0o0 || this.OooO0o;
    }

    public boolean OooO0oo() {
        return this.OooO0oO;
    }

    public v90 OooOO0() {
        this.OooO0o = true;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v90)) {
            return false;
        }
        v90 v90Var = (v90) obj;
        return this.OooO00o.equals(v90Var.OooO00o) && this.OooO0Oo == v90Var.OooO0Oo && this.OooO0o0 == v90Var.OooO0o0 && this.OooO0OO == v90Var.OooO0OO && this.OooO0O0 == v90Var.OooO0O0 && this.OooO0oO == v90Var.OooO0oO && this.OooO0o == v90Var.OooO0o && this.OooO0oo == v90Var.OooO0oo && this.OooO == v90Var.OooO;
    }

    public int hashCode() {
        return (((((((((((((((this.OooO00o.hashCode() * 31) + (this.OooO0O0 ? 1 : 0)) * 31) + (this.OooO0OO ? 1 : 0)) * 31) + (this.OooO0Oo ? 1 : 0)) * 31) + (this.OooO0o0 ? 1 : 0)) * 31) + (this.OooO0o ? 1 : 0)) * 31) + (this.OooO0oO ? 1 : 0)) * 31) + (this.OooO0oo ? 1 : 0)) * 31) + (this.OooO ? 1 : 0);
    }

    public String toString() {
        return this.OooO00o;
    }
}
