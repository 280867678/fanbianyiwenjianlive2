package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.widget.TextView;
import tencent.p176et.C1795b;
import tencent.p239gt.IMeasurablePagerTitleView;

/* loaded from: classes.dex */
public class SimplePagerTitleView extends TextView implements IMeasurablePagerTitleView {

    /* renamed from: a */
    public int f5097a;

    /* renamed from: b */
    public int f5098b;

    public SimplePagerTitleView(Context context) {
        super(context, null);
        setGravity(17);
        int c = C1795b.m8855c(context, 10.0d);
        setPadding(c, 0, c, 0);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
    }

    /* renamed from: a */
    public void mo8389a(int i, int i2) {
        setTextColor(this.f5098b);
    }

    /* renamed from: b */
    public void mo8388b(int i, int i2, float f, boolean z) {
    }

    /* renamed from: c */
    public void mo8387c(int i, int i2) {
        setTextColor(this.f5097a);
    }

    /* renamed from: d */
    public void mo8386d(int i, int i2, float f, boolean z) {
    }

    @Override // tencent.p239gt.IMeasurablePagerTitleView
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return (int) (((fontMetrics.bottom - fontMetrics.top) / 2.0f) + (getHeight() / 2));
    }

    @Override // tencent.p239gt.IMeasurablePagerTitleView
    public int getContentLeft() {
        String str;
        String[] split;
        Rect rect = new Rect();
        if (getText().toString().contains("\n")) {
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
        return ((getWidth() / 2) + getLeft()) - (rect.width() / 2);
    }

    @Override // tencent.p239gt.IMeasurablePagerTitleView
    public int getContentRight() {
        String str;
        String[] split;
        Rect rect = new Rect();
        if (getText().toString().contains("\n")) {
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
        return (rect.width() / 2) + (getWidth() / 2) + getLeft();
    }

    @Override // tencent.p239gt.IMeasurablePagerTitleView
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    public int getNormalColor() {
        return this.f5098b;
    }

    public int getSelectedColor() {
        return this.f5097a;
    }

    public void setNormalColor(int i) {
        this.f5098b = i;
    }

    public void setSelectedColor(int i) {
        this.f5097a = i;
    }
}
