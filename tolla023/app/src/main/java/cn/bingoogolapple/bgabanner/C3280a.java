package cn.bingoogolapple.bgabanner;

import android.content.Context;
import android.widget.Scroller;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: cn.bingoogolapple.bgabanner.a */
/* loaded from: classes.dex */
public class C3280a extends Scroller {

    /* renamed from: a */
    private int f13397a;

    public C3280a(Context context, int i) {
        super(context);
        this.f13397a = IjkMediaCodecInfo.RANK_MAX;
        this.f13397a = i;
    }

    @Override // android.widget.Scroller
    public void startScroll(int i, int i2, int i3, int i4) {
        super.startScroll(i, i2, i3, i4, this.f13397a);
    }

    @Override // android.widget.Scroller
    public void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, this.f13397a);
    }
}
