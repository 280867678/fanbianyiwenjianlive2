package com.toad.jcchat;

import android.graphics.Color;
import com.one.cucumber.constants.C8890b;

/* loaded from: classes5.dex */
public class JCChatTemplateUtil {

    /* renamed from: a */
    public static JCChatTemplateUtil f47040a = null;

    /* renamed from: b */
    public static final int f47041b = -1;

    /* renamed from: c */
    TPL f47042c = TPL.DEFAULT;

    /* renamed from: d */
    TPLCOLOR f47043d = TPLCOLOR.ORANGE;

    /* loaded from: classes5.dex */
    public enum TPL {
        DEFAULT,
        GRID,
        TAB,
        HORISCROLL
    }

    /* loaded from: classes5.dex */
    public enum TPLCOLOR {
        ORANGE,
        RED,
        PINK,
        BLUE,
        DARKBLUE
    }

    /* renamed from: a */
    public static JCChatTemplateUtil m26123a() {
        if (f47040a == null) {
            f47040a = new JCChatTemplateUtil();
        }
        return f47040a;
    }

    /* renamed from: a */
    public void m26122a(TPL tpl) {
        this.f47042c = tpl;
    }

    /* renamed from: a */
    public void m26121a(TPL tpl, TPLCOLOR tplcolor) {
        this.f47042c = tpl;
        this.f47043d = tplcolor;
    }

    /* renamed from: a */
    public void m26120a(TPLCOLOR tplcolor) {
        this.f47043d = tplcolor;
    }

    /* renamed from: b */
    public TPL m26119b() {
        return this.f47042c;
    }

    /* renamed from: c */
    public TPLCOLOR m26118c() {
        return this.f47043d;
    }

    /* renamed from: d */
    public int m26117d() {
        return C13465R.style.jcchat_AppTheme;
    }

    /* renamed from: e */
    public int m26116e() {
        return Color.parseColor("#FFAC48");
    }

    /* renamed from: f */
    public int m26115f() {
        return Color.parseColor(C8890b.f28920r);
    }

    /* renamed from: g */
    public int m26114g() {
        return Color.parseColor("#FFAC48");
    }
}
