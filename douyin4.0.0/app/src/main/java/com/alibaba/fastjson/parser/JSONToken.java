package com.alibaba.fastjson.parser;

import com.alipay.sdk.util.C1705g;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.alibaba.fastjson.parser.e */
/* loaded from: classes.dex */
public class JSONToken {

    /* renamed from: a */
    public static final int f10749a = 1;

    /* renamed from: b */
    public static final int f10750b = 2;

    /* renamed from: c */
    public static final int f10751c = 3;

    /* renamed from: d */
    public static final int f10752d = 4;

    /* renamed from: e */
    public static final int f10753e = 5;

    /* renamed from: f */
    public static final int f10754f = 6;

    /* renamed from: g */
    public static final int f10755g = 7;

    /* renamed from: h */
    public static final int f10756h = 8;

    /* renamed from: i */
    public static final int f10757i = 9;

    /* renamed from: j */
    public static final int f10758j = 10;

    /* renamed from: k */
    public static final int f10759k = 11;

    /* renamed from: l */
    public static final int f10760l = 12;

    /* renamed from: m */
    public static final int f10761m = 13;

    /* renamed from: n */
    public static final int f10762n = 14;

    /* renamed from: o */
    public static final int f10763o = 15;

    /* renamed from: p */
    public static final int f10764p = 16;

    /* renamed from: q */
    public static final int f10765q = 17;

    /* renamed from: r */
    public static final int f10766r = 18;

    /* renamed from: s */
    public static final int f10767s = 20;

    /* renamed from: t */
    public static final int f10768t = 21;

    /* renamed from: u */
    public static final int f10769u = 22;

    /* renamed from: v */
    public static final int f10770v = 23;

    /* renamed from: a */
    public static String m33274a(int i) {
        switch (i) {
            case 1:
                return IjkMediaPlayer.AbstractC7649e.f37799n;
            case 2:
                return "int";
            case 3:
                return "float";
            case 4:
                return "string";
            case 5:
                return "iso8601";
            case 6:
                return "true";
            case 7:
                return "false";
            case 8:
                return "null";
            case 9:
                return "new";
            case 10:
                return "(";
            case 11:
                return ")";
            case 12:
                return "{";
            case 13:
                return C1705g.f11538d;
            case 14:
                return "[";
            case 15:
                return "]";
            case 16:
                return ",";
            case 17:
                return ":";
            case 18:
                return "ident";
            case 19:
            default:
                return "Unknown";
            case 20:
                return "EOF";
            case 21:
                return "Set";
            case 22:
                return "TreeSet";
            case 23:
                return "undefined";
        }
    }
}
