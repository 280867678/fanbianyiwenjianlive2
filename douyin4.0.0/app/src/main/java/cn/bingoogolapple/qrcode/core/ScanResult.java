package cn.bingoogolapple.qrcode.core;

import android.graphics.PointF;

/* renamed from: cn.bingoogolapple.qrcode.core.e */
/* loaded from: classes.dex */
public class ScanResult {

    /* renamed from: a */
    String f10603a;

    /* renamed from: b */
    PointF[] f10604b;

    public ScanResult(String str) {
        this.f10603a = str;
    }

    public ScanResult(String str, PointF[] pointFArr) {
        this.f10603a = str;
        this.f10604b = pointFArr;
    }
}
