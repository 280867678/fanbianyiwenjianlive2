package tencent.p771y3;

import android.graphics.Bitmap;
import java.io.File;
import tencent.p703vs.C5964j;

/* renamed from: tencent.y3.c */
/* loaded from: classes.dex */
public final class RenderResult {

    /* renamed from: a */
    public final Bitmap f26265a;

    /* compiled from: RenderResult.kt */
    /* renamed from: tencent.y3.c$a */
    /* loaded from: classes.dex */
    public enum EnumC6938a {
        Still,
        GIF,
        Blend
    }

    public RenderResult(Bitmap bitmap, File file, EnumC6938a aVar) {
        C5964j.m2152f(aVar, "type");
        this.f26265a = bitmap;
    }
}
