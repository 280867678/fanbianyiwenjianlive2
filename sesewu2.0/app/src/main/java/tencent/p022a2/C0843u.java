package tencent.p022a2;

import android.widget.SeekBar;
import com.bifan.txtreaderlib.p001ui.HwTxtPlayActivity;

/* compiled from: HwTxtPlayActivity.java */
/* renamed from: tencent.a2.u */
/* loaded from: classes.dex */
public class C0843u implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ HwTxtPlayActivity this$0;

    public C0843u(HwTxtPlayActivity hwTxtPlayActivity) {
        this.this$0 = hwTxtPlayActivity;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, final int i, boolean z) {
        if (z) {
            this.this$0.f1357n.post(new Runnable() { // from class: tencent.a2.d
                /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
                /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void run() {
                    /*
                        r9 = this;
                        tencent.a2.u r0 = tencent.p022a2.C0843u.this
                        int r1 = r2
                        com.bifan.txtreaderlib.ui.HwTxtPlayActivity r0 = r0.this$0
                        com.bifan.txtreaderlib.main.TxtReaderView r2 = r0.f1369z
                        if (r2 == 0) goto Lb2
                        tencent.a2.o r3 = r0.f1349P
                        if (r3 == 0) goto Lb2
                        java.util.List r3 = r2.getChapters()
                        r4 = 0
                        if (r3 == 0) goto L68
                        int r5 = r3.size()
                        if (r5 <= 0) goto L68
                        tencent.y1.s r2 = r2.getTxtReaderContext()
                        tencent.y1.m r2 = r2.f26234b
                        int r2 = r2.m785b()
                        int r2 = r2 * r1
                        int r2 = r2 / 100
                        if (r2 != 0) goto L31
                        java.lang.Object r1 = r3.get(r4)
                        tencent.x1.b r1 = (tencent.p738x1.IChapter) r1
                        goto L69
                    L31:
                        java.util.Iterator r1 = r3.iterator()
                    L35:
                        boolean r3 = r1.hasNext()
                        if (r3 == 0) goto L68
                        java.lang.Object r3 = r1.next()
                        tencent.x1.b r3 = (tencent.p738x1.IChapter) r3
                        int r5 = r3.mo1643c()
                        int r6 = r3.mo1641e()
                        java.lang.StringBuilder r7 = new java.lang.StringBuilder
                        r7.<init>()
                        r7.append(r5)
                        java.lang.String r8 = ","
                        r7.append(r8)
                        r7.append(r6)
                        java.lang.String r7 = r7.toString()
                        java.lang.String r8 = "getChapterFromProgress"
                        tencent.p676v1.C5708a.m2888j0(r8, r7)
                        if (r2 < r5) goto L35
                        if (r2 >= r6) goto L35
                        r1 = r3
                        goto L69
                    L68:
                        r1 = 0
                    L69:
                        if (r1 == 0) goto Lb2
                        int r2 = r1.mo1645a()
                        float r2 = (float) r2
                        tencent.a2.o r3 = r0.f1349P
                        int r3 = r3.f5314f
                        float r3 = (float) r3
                        float r2 = r2 / r3
                        r3 = 1065353216(0x3f800000, float:1.0)
                        int r5 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                        if (r5 <= 0) goto L7d
                        r2 = r3
                    L7d:
                        r3 = 1
                        android.view.View[] r5 = new android.view.View[r3]
                        android.view.View r6 = r0.f1361r
                        r5[r4] = r6
                        r6 = r4
                    L85:
                        if (r6 >= r3) goto L8f
                        r7 = r5[r6]
                        r7.setVisibility(r4)
                        int r6 = r6 + 1
                        goto L85
                    L8f:
                        android.widget.TextView r3 = r0.f1362s
                        java.lang.String r1 = r1.getTitle()
                        r3.setText(r1)
                        android.widget.TextView r0 = r0.f1363t
                        java.lang.StringBuilder r1 = new java.lang.StringBuilder
                        r1.<init>()
                        r3 = 1120403456(0x42c80000, float:100.0)
                        float r2 = r2 * r3
                        int r2 = (int) r2
                        r1.append(r2)
                        java.lang.String r2 = "%"
                        r1.append(r2)
                        java.lang.String r1 = r1.toString()
                        r0.setText(r1)
                    Lb2:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: tencent.p022a2.RunnableC0825d.run():void");
                }
            });
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        HwTxtPlayActivity hwTxtPlayActivity = this.this$0;
        hwTxtPlayActivity.m12051z(hwTxtPlayActivity.f1361r);
    }
}
