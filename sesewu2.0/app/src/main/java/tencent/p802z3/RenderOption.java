package tencent.p802z3;

import tencent.p024a4.Color;
import tencent.p703vs.C5964j;
import tencent.p809za.ErrorCorrectionLevel;

/* renamed from: tencent.z3.a */
/* loaded from: classes.dex */
public final class RenderOption {

    /* renamed from: a */
    public String f26925a = "Makes QR Codes Great Again.";

    /* renamed from: b */
    public int f26926b = 600;

    /* renamed from: c */
    public int f26927c = 30;

    /* renamed from: d */
    public Color f26928d = new Color(false, 0, 0, 0, 15);

    /* renamed from: e */
    public ErrorCorrectionLevel f26929e = ErrorCorrectionLevel.M;

    /* renamed from: a */
    public final void m383a(Color aVar) {
        C5964j.m2152f(aVar, "<set-?>");
        this.f26928d = aVar;
    }

    /* renamed from: b */
    public final void m382b(String str) {
        C5964j.m2152f(str, "<set-?>");
        this.f26925a = str;
    }
}
