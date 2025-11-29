package com.shuyu.gsyvideoplayer.p296f;

import android.view.View;
import java.lang.ref.WeakReference;

/* renamed from: com.shuyu.gsyvideoplayer.f.j */
/* loaded from: classes2.dex */
public final class MeasureHelper {

    /* renamed from: a */
    private WeakReference<View> f30251a;

    /* renamed from: b */
    private int f30252b;

    /* renamed from: c */
    private int f30253c;

    /* renamed from: d */
    private int f30254d;

    /* renamed from: e */
    private int f30255e;

    /* renamed from: f */
    private int f30256f;

    /* renamed from: g */
    private int f30257g;

    /* renamed from: h */
    private int f30258h;

    /* renamed from: i */
    private int f30259i = 0;

    /* renamed from: j */
    private final AbstractC5669a f30260j;

    /* compiled from: MeasureHelper.java */
    /* renamed from: com.shuyu.gsyvideoplayer.f.j$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5669a {
        int getCurrentVideoHeight();

        int getCurrentVideoWidth();

        int getVideoSarDen();

        int getVideoSarNum();
    }

    public MeasureHelper(View view, AbstractC5669a aVar) {
        this.f30260j = aVar;
        this.f30251a = new WeakReference<>(view);
    }

    /* renamed from: a */
    public View m5369a() {
        WeakReference<View> weakReference = this.f30251a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: a */
    public void m5367a(int i, int i2) {
        this.f30252b = i;
        this.f30253c = i2;
    }

    /* renamed from: b */
    public void m5363b(int i, int i2) {
        this.f30254d = i;
        this.f30255e = i2;
    }

    /* renamed from: a */
    public void m5368a(int i) {
        this.f30256f = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f6, code lost:
        if (r1 > r9) goto L_0x0116;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m5361c(int r9, int r10) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shuyu.gsyvideoplayer.p296f.MeasureHelper.m5361c(int, int):void");
    }

    /* renamed from: a */
    public void m5366a(int i, int i2, int i3) {
        AbstractC5669a aVar = this.f30260j;
        if (aVar != null) {
            try {
                int currentVideoWidth = aVar.getCurrentVideoWidth();
                int currentVideoHeight = this.f30260j.getCurrentVideoHeight();
                Debuger.m5578a("videoWidth: " + currentVideoWidth + " videoHeight: " + currentVideoHeight);
                int videoSarNum = this.f30260j.getVideoSarNum();
                int videoSarDen = this.f30260j.getVideoSarDen();
                if (currentVideoWidth > 0 && currentVideoHeight > 0) {
                    m5363b(videoSarNum, videoSarDen);
                    m5367a(currentVideoWidth, currentVideoHeight);
                }
                m5368a(i3);
                m5361c(i, i2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public int m5365b() {
        return this.f30257g;
    }

    /* renamed from: c */
    public int m5362c() {
        return this.f30258h;
    }

    /* renamed from: b */
    public void m5364b(int i) {
        this.f30259i = i;
    }
}
