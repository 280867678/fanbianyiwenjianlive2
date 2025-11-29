package com.googlecode.mp4parser.p249d.p250a;

import android.support.p019v4.view.InputDeviceCompat;
import com.googlecode.mp4parser.p249d.p251b.C7457b;
import com.googlecode.mp4parser.p249d.p252c.C7460b;
import java.io.IOException;

/* renamed from: com.googlecode.mp4parser.d.a.f */
/* loaded from: classes4.dex */
public class C7450f {

    /* renamed from: a */
    public int[] f24839a;

    /* renamed from: b */
    public boolean f24840b;

    /* renamed from: a */
    public void m45202a(C7460b bVar) throws IOException {
        int i = 0;
        if (this.f24840b) {
            bVar.m45144b(0, "SPS: ");
            return;
        }
        int i2 = 8;
        while (true) {
            int[] iArr = this.f24839a;
            if (i < iArr.length) {
                bVar.m45144b((iArr[i] - i2) + InputDeviceCompat.SOURCE_ANY, "SPS: ");
                i2 = this.f24839a[i];
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public static C7450f m45203a(C7457b bVar, int i) throws IOException {
        C7450f fVar = new C7450f();
        fVar.f24839a = new int[i];
        int i2 = 0;
        int i3 = 8;
        int i4 = 8;
        while (i2 < i) {
            if (i3 != 0) {
                i3 = ((bVar.m45173b("deltaScale") + i4) + 256) % 256;
                fVar.f24840b = i2 == 0 && i3 == 0;
            }
            int[] iArr = fVar.f24839a;
            if (i3 != 0) {
                i4 = i3;
            }
            iArr[i2] = i4;
            i4 = fVar.f24839a[i2];
            i2++;
        }
        return fVar;
    }

    public String toString() {
        return "ScalingList{scalingList=" + this.f24839a + ", useDefaultScalingMatrixFlag=" + this.f24840b + '}';
    }
}
