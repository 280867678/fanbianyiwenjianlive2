package cn.bingoogolapple.qrcode.core;

import android.graphics.PointF;

/* renamed from: cn.bingoogolapple.qrcode.core.e */
/* loaded from: classes.dex */
public class ScanResult {

    /* renamed from: a */
    String f9079a;

    /* renamed from: b */
    PointF[] f9080b;

    public ScanResult(String str) {
        this.f9079a = str;
    }

    public ScanResult(String str, PointF[] pointFArr) {
        this.f9079a = str;
        this.f9080b = pointFArr;
    }
}
