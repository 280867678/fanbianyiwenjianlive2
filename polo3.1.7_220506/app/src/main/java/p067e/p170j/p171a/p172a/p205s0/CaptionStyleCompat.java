package p067e.p170j.p171a.p172a.p205s0;

import android.annotation.TargetApi;
import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.s0.a */
/* loaded from: classes.dex */
public final class CaptionStyleCompat {

    /* renamed from: g */
    public static final CaptionStyleCompat f15725g = new CaptionStyleCompat(-1, -16777216, 0, 0, -1, null);

    /* renamed from: a */
    public final int f15726a;

    /* renamed from: b */
    public final int f15727b;

    /* renamed from: c */
    public final int f15728c;

    /* renamed from: d */
    public final int f15729d;

    /* renamed from: e */
    public final int f15730e;

    /* renamed from: f */
    public final Typeface f15731f;

    public CaptionStyleCompat(int i, int i2, int i3, int i4, int i5, Typeface typeface) {
        this.f15726a = i;
        this.f15727b = i2;
        this.f15728c = i3;
        this.f15729d = i4;
        this.f15730e = i5;
        this.f15731f = typeface;
    }

    @TargetApi(19)
    /* renamed from: a */
    public static CaptionStyleCompat m6974a(CaptioningManager.CaptionStyle captionStyle) {
        if (C4643i0.f16423a >= 21) {
            return m6972c(captionStyle);
        }
        return m6973b(captionStyle);
    }

    @TargetApi(19)
    /* renamed from: b */
    public static CaptionStyleCompat m6973b(CaptioningManager.CaptionStyle captionStyle) {
        return new CaptionStyleCompat(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    @TargetApi(21)
    /* renamed from: c */
    public static CaptionStyleCompat m6972c(CaptioningManager.CaptionStyle captionStyle) {
        return new CaptionStyleCompat(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f15725g.f15726a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f15725g.f15727b, captionStyle.hasWindowColor() ? captionStyle.windowColor : f15725g.f15728c, captionStyle.hasEdgeType() ? captionStyle.edgeType : f15725g.f15729d, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f15725g.f15730e, captionStyle.getTypeface());
    }
}
