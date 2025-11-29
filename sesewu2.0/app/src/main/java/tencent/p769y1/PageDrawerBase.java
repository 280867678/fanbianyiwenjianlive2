package tencent.p769y1;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.widget.Scroller;
import com.bifan.txtreaderlib.main.TxtReaderView;

/* renamed from: tencent.y1.j */
/* loaded from: classes.dex */
public class PageDrawerBase {

    /* renamed from: a */
    public int f26189a;

    /* renamed from: b */
    public TxtReaderView f26190b;

    /* renamed from: c */
    public Scroller f26191c;

    /* renamed from: d */
    public Path f26192d = new Path();

    public PageDrawerBase(TxtReaderView txtReaderView, TxtReaderContext sVar, Scroller scroller) {
        this.f26189a = 400;
        this.f26190b = txtReaderView;
        this.f26191c = scroller;
        Context context = sVar.f26233a;
        int i = TxtConfig.f26215l;
        this.f26189a = context.getSharedPreferences("TxtConfig", 0).getInt("PAGE_SWITCH_DURATION", 400);
    }

    /* renamed from: m */
    public Bitmap m791m() {
        return this.f26190b.getBottomPage();
    }

    /* renamed from: n */
    public int m790n() {
        return this.f26190b.getHeight();
    }

    /* renamed from: o */
    public float m789o() {
        return this.f26190b.getMoveDistance();
    }

    /* renamed from: p */
    public Bitmap m788p() {
        return this.f26190b.getTopPage();
    }

    /* renamed from: q */
    public int m787q() {
        return this.f26190b.getWidth();
    }
}
