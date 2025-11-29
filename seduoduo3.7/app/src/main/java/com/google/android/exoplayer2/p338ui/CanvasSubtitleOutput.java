package com.google.android.exoplayer2.p338ui;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.p338ui.SubtitleView;
import com.google.android.exoplayer2.text.Cue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.ui.CanvasSubtitleOutput */
/* loaded from: classes.dex */
public final class CanvasSubtitleOutput extends View implements SubtitleView.Output {

    /* renamed from: a */
    public final List<SubtitlePainter> f18681a;

    /* renamed from: b */
    public List<Cue> f18682b;

    /* renamed from: c */
    public int f18683c;

    /* renamed from: d */
    public float f18684d;

    /* renamed from: e */
    public CaptionStyleCompat f18685e;

    /* renamed from: f */
    public float f18686f;

    public CanvasSubtitleOutput(Context context) {
        this(context, null);
    }

    @Override // com.google.android.exoplayer2.p338ui.SubtitleView.Output
    /* renamed from: a */
    public void mo26030a(List<Cue> list, CaptionStyleCompat captionStyleCompat, float f, int i, float f2) {
        this.f18682b = list;
        this.f18685e = captionStyleCompat;
        this.f18684d = f;
        this.f18683c = i;
        this.f18686f = f2;
        while (this.f18681a.size() < list.size()) {
            this.f18681a.add(new SubtitlePainter(getContext()));
        }
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<Cue> list = this.f18682b;
        if (!list.isEmpty()) {
            int height = getHeight();
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int paddingBottom = height - getPaddingBottom();
            if (paddingBottom > paddingTop && width > paddingLeft) {
                int i = paddingBottom - paddingTop;
                float a = SubtitleViewUtils.m26060a(this.f18683c, this.f18684d, height, i);
                if (a > 0.0f) {
                    int size = list.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Cue cue = list.get(i2);
                        if (cue.f18026q != Integer.MIN_VALUE) {
                            cue = m26421a(cue);
                        }
                        Cue cue2 = cue;
                        float a2 = SubtitleViewUtils.m26060a(cue2.f18024o, cue2.f18025p, height, i);
                        size = size;
                        i = i;
                        int i3 = paddingBottom;
                        int i4 = width;
                        width = width;
                        this.f18681a.get(i2).m26070a(cue2, this.f18685e, a, a2, this.f18686f, canvas, paddingLeft, paddingTop, i4, i3);
                        i2++;
                        paddingBottom = i3;
                    }
                }
            }
        }
    }

    public CanvasSubtitleOutput(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18681a = new ArrayList();
        this.f18682b = Collections.emptyList();
        this.f18683c = 0;
        this.f18684d = 0.0533f;
        this.f18685e = CaptionStyleCompat.f18687a;
        this.f18686f = 0.08f;
    }

    /* renamed from: a */
    public static Cue m26421a(Cue cue) {
        Cue.Builder b = cue.m26977a().m26968b(-3.4028235E38f).m26966b(Integer.MIN_VALUE).m26965b((Layout.Alignment) null);
        if (cue.f18016g == 0) {
            b.m26974a(1.0f - cue.f18015f, 0);
        } else {
            b.m26974a((-cue.f18015f) - 1.0f, 1);
        }
        int i = cue.f18017h;
        if (i == 0) {
            b.m26973a(2);
        } else if (i == 2) {
            b.m26973a(0);
        }
        return b.m26976a();
    }
}
