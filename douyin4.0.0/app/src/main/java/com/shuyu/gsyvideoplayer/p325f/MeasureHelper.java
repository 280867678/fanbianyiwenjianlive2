package com.shuyu.gsyvideoplayer.p325f;

import android.view.View;
import java.lang.ref.WeakReference;

/* renamed from: com.shuyu.gsyvideoplayer.f.j */
/* loaded from: classes2.dex */
public final class MeasureHelper {

    /* renamed from: a */
    private WeakReference<View> f33884a;

    /* renamed from: b */
    private int f33885b;

    /* renamed from: c */
    private int f33886c;

    /* renamed from: d */
    private int f33887d;

    /* renamed from: e */
    private int f33888e;

    /* renamed from: f */
    private int f33889f;

    /* renamed from: g */
    private int f33890g;

    /* renamed from: h */
    private int f33891h;

    /* renamed from: i */
    private int f33892i = 0;

    /* renamed from: j */
    private final AbstractC6741a f33893j;

    /* compiled from: MeasureHelper.java */
    /* renamed from: com.shuyu.gsyvideoplayer.f.j$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6741a {
        int getCurrentVideoHeight();

        int getCurrentVideoWidth();

        int getVideoSarDen();

        int getVideoSarNum();
    }

    public MeasureHelper(View view, AbstractC6741a aVar) {
        this.f33893j = aVar;
        this.f33884a = new WeakReference<>(view);
    }

    /* renamed from: a */
    public View m5290a() {
        WeakReference<View> weakReference = this.f33884a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: a */
    public void m5288a(int i, int i2) {
        this.f33885b = i;
        this.f33886c = i2;
    }

    /* renamed from: b */
    public void m5284b(int i, int i2) {
        this.f33887d = i;
        this.f33888e = i2;
    }

    /* renamed from: a */
    public void m5289a(int i) {
        this.f33889f = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f6, code lost:
        if (r1 > r9) goto L_0x0116;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m5282c(int r9, int r10) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shuyu.gsyvideoplayer.p325f.MeasureHelper.m5282c(int, int):void");
    }

    /* renamed from: a */
    public void m5287a(int i, int i2, int i3) {
        AbstractC6741a aVar = this.f33893j;
        if (aVar != null) {
            try {
                int currentVideoWidth = aVar.getCurrentVideoWidth();
                int currentVideoHeight = this.f33893j.getCurrentVideoHeight();
                Debuger.m5499a("videoWidth: " + currentVideoWidth + " videoHeight: " + currentVideoHeight);
                int videoSarNum = this.f33893j.getVideoSarNum();
                int videoSarDen = this.f33893j.getVideoSarDen();
                if (currentVideoWidth > 0 && currentVideoHeight > 0) {
                    m5284b(videoSarNum, videoSarDen);
                    m5288a(currentVideoWidth, currentVideoHeight);
                }
                m5289a(i3);
                m5282c(i, i2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public int m5286b() {
        return this.f33890g;
    }

    /* renamed from: c */
    public int m5283c() {
        return this.f33891h;
    }

    /* renamed from: b */
    public void m5285b(int i) {
        this.f33892i = i;
    }
}
