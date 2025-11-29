package defpackage;

import android.view.animation.Interpolator;
import defpackage.yh;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: KeyframeSet.java */
/* renamed from: zh  reason: default package */
/* loaded from: classes.dex */
public class zh {
    int a;
    yh b;
    Interpolator c;
    ArrayList<yh> d = new ArrayList<>();
    bi e;

    public zh(yh... yhVarArr) {
        this.a = yhVarArr.length;
        this.d.addAll(Arrays.asList(yhVarArr));
        this.d.get(0);
        this.b = this.d.get(this.a - 1);
        this.c = this.b.b();
    }

    public static zh a(float... fArr) {
        int length = fArr.length;
        yh.a[] aVarArr = new yh.a[Math.max(length, 2)];
        if (length == 1) {
            aVarArr[0] = (yh.a) yh.a(0.0f);
            aVarArr[1] = (yh.a) yh.a(1.0f, fArr[0]);
        } else {
            aVarArr[0] = (yh.a) yh.a(0.0f, fArr[0]);
            for (int i = 1; i < length; i++) {
                aVarArr[i] = (yh.a) yh.a(i / (length - 1), fArr[i]);
            }
        }
        return new wh(aVarArr);
    }

    public Object a(float f) {
        throw null;
    }

    public zh clone() {
        throw null;
    }

    public String toString() {
        String str = " ";
        for (int i = 0; i < this.a; i++) {
            str = str + this.d.get(i).c() + "  ";
        }
        return str;
    }

    public void a(bi biVar) {
        this.e = biVar;
    }
}
