package tencent.p681v6;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.exoplayer2.p002ui.SubtitleView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import tencent.p340k6.Cue;

/* renamed from: tencent.v6.e0 */
/* loaded from: classes.dex */
public final class CanvasSubtitleOutput extends View implements SubtitleView.AbstractC0326a {

    /* renamed from: a */
    public final List<SubtitlePainter> f22342a = new ArrayList();

    /* renamed from: b */
    public List<Cue> f22343b = Collections.emptyList();

    /* renamed from: c */
    public int f22344c = 0;

    /* renamed from: d */
    public float f22345d = 0.0533f;

    /* renamed from: e */
    public CaptionStyleCompat f22346e = CaptionStyleCompat.f22349g;

    /* renamed from: f */
    public float f22347f = 0.08f;

    public CanvasSubtitleOutput(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.google.android.exoplayer2.p002ui.SubtitleView.AbstractC0326a
    /* renamed from: a */
    public void mo2388a(List<Cue> list, CaptionStyleCompat f0Var, float f, int i, float f2) {
        this.f22343b = list;
        this.f22346e = f0Var;
        this.f22345d = f;
        this.f22344c = i;
        this.f22347f = f2;
        while (this.f22342a.size() < list.size()) {
            this.f22342a.add(new SubtitlePainter(getContext()));
        }
        invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:167:0x03e0, code lost:
        if (r3 < r6) goto L170;
     */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x049b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void dispatchDraw(android.graphics.Canvas r40) {
        /*
            Method dump skipped, instructions count: 1233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p681v6.CanvasSubtitleOutput.dispatchDraw(android.graphics.Canvas):void");
    }
}
