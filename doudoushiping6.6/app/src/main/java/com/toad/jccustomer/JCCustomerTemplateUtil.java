package com.toad.jccustomer;

import android.graphics.Color;
import com.one.cucumber.constants.C8890b;

/* loaded from: classes5.dex */
public class JCCustomerTemplateUtil {
    public static JCCustomerTemplateUtil instance = null;
    public static final int noValue = -1;
    public TPL tpl = TPL.DEFAULT;
    public TPLCOLOR tplcolor = TPLCOLOR.ORANGE;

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

    public static JCCustomerTemplateUtil getInstance() {
        if (instance == null) {
            instance = new JCCustomerTemplateUtil();
        }
        return instance;
    }

    public int getTheme() {
        return C14030R.style.jccustomer_AppTheme_orange;
    }

    public int getThemeColor() {
        return Color.parseColor("#FFAC48");
    }

    public int getThemeRecvMessageColor() {
        return Color.parseColor(C8890b.f28920r);
    }

    public int getThemeSendMessageColor() {
        return Color.parseColor("#FFAC48");
    }

    public TPL getTpl() {
        return this.tpl;
    }

    public TPLCOLOR getTplcolor() {
        return this.tplcolor;
    }

    public void init(TPL tpl, TPLCOLOR tplcolor) {
        this.tpl = tpl;
        this.tplcolor = tplcolor;
    }

    public void setTpl(TPL tpl) {
        this.tpl = tpl;
    }

    public void setTplcolor(TPLCOLOR tplcolor) {
        this.tplcolor = tplcolor;
    }
}
