package com.shuyu.gsyvideoplayer.k;

import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: MeasureHelper.java */
/* loaded from: classes2.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<View> f9543a;

    /* renamed from: b  reason: collision with root package name */
    private int f9544b;

    /* renamed from: c  reason: collision with root package name */
    private int f9545c;

    /* renamed from: d  reason: collision with root package name */
    private int f9546d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i = 0;
    private final a j;

    /* compiled from: MeasureHelper.java */
    /* loaded from: classes2.dex */
    public interface a {
        int getCurrentVideoHeight();

        int getCurrentVideoWidth();

        int getVideoSarDen();

        int getVideoSarNum();
    }

    public j(View view, a aVar) {
        this.j = aVar;
        this.f9543a = new WeakReference<>(view);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b4, code lost:
        if (r2 != false) goto L_0x00bd;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b7, code lost:
        if (r2 != false) goto L_0x00b9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b9, code lost:
        r12 = (int) (r0 / r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00bd, code lost:
        r11 = (int) (r3 * r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00fd, code lost:
        if (r1 > r11) goto L_0x011d;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r11, int r12) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shuyu.gsyvideoplayer.k.j.a(int, int):void");
    }

    public void b(int i, int i2) {
        this.f9546d = i;
        this.e = i2;
    }

    public View c() {
        WeakReference<View> weakReference = this.f9543a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void b(int i) {
        this.f = i;
    }

    public void c(int i, int i2) {
        this.f9544b = i;
        this.f9545c = i2;
    }

    public int b() {
        return this.g;
    }

    public void a(int i, int i2, int i3) {
        a aVar = this.j;
        if (aVar != null) {
            try {
                int currentVideoWidth = aVar.getCurrentVideoWidth();
                int currentVideoHeight = this.j.getCurrentVideoHeight();
                c.b("videoWidth: " + currentVideoWidth + " videoHeight: " + currentVideoHeight);
                int videoSarNum = this.j.getVideoSarNum();
                int videoSarDen = this.j.getVideoSarDen();
                if (currentVideoWidth > 0 && currentVideoHeight > 0) {
                    b(videoSarNum, videoSarDen);
                    c(currentVideoWidth, currentVideoHeight);
                }
                b(i3);
                a(i, i2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public int a() {
        return this.h;
    }

    public void a(int i) {
        this.i = i;
    }
}
