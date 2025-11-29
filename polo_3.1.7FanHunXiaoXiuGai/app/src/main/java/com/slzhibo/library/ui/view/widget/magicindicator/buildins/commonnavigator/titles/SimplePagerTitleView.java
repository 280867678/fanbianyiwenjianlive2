package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.qcloud.core.util.IOUtils;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.C5907b;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.AbstractC5909b;

/* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView */
/* loaded from: classes2.dex */
public class SimplePagerTitleView extends TextView implements AbstractC5909b {

    /* renamed from: b */
    public int f8839b;

    /* renamed from: c */
    public int f8840c;

    public SimplePagerTitleView(Context context) {
        super(context, null);
        m13817a(context);
    }

    /* renamed from: a */
    public void mo2065a(int i, int i2, float f, boolean z) {
    }

    /* renamed from: a */
    public final void m13817a(Context context) {
        setGravity(17);
        int a = C5907b.m2075a(context, 10.0d);
        setPadding(a, 0, a, 0);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
    }

    /* renamed from: b */
    public void mo2064b(int i, int i2) {
        setTextColor(this.f8839b);
    }

    /* renamed from: b */
    public void mo2063b(int i, int i2, float f, boolean z) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.AbstractC5909b
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return (int) ((getHeight() / 2) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.AbstractC5909b
    public int getContentLeft() {
        String str;
        String[] split;
        Rect rect = new Rect();
        if (getText().toString().contains(IOUtils.LINE_SEPARATOR_UNIX)) {
            str = "";
            for (String str2 : getText().toString().split("\\n")) {
                if (str2.length() > str.length()) {
                    str = str2;
                }
            }
        } else {
            str = getText().toString();
        }
        getPaint().getTextBounds(str, 0, str.length(), rect);
        return (getLeft() + (getWidth() / 2)) - (rect.width() / 2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.AbstractC5909b
    public int getContentRight() {
        String str;
        String[] split;
        Rect rect = new Rect();
        if (getText().toString().contains(IOUtils.LINE_SEPARATOR_UNIX)) {
            str = "";
            for (String str2 : getText().toString().split("\\n")) {
                if (str2.length() > str.length()) {
                    str = str2;
                }
            }
        } else {
            str = getText().toString();
        }
        getPaint().getTextBounds(str, 0, str.length(), rect);
        return getLeft() + (getWidth() / 2) + (rect.width() / 2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.AbstractC5909b
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    public int getNormalColor() {
        return this.f8840c;
    }

    public int getSelectedColor() {
        return this.f8839b;
    }

    public void setNormalColor(int i) {
        this.f8840c = i;
    }

    public void setSelectedColor(int i) {
        this.f8839b = i;
    }

    /* renamed from: a */
    public void mo2066a(int i, int i2) {
        setTextColor(this.f8840c);
    }
}
