package com;

import android.content.res.AssetManager;
import android.net.Uri;
import arm.ka;
import arm.xa;

/* compiled from: ۢۖۢۖۢۖۢۖۖۢۢۖۖۢۢۢۢۢۖۢۢۢۢۢۢۢۖۢۢۖ */
/* renamed from: com.ia */
/* loaded from: classes6.dex */
public class C7661ia<Data> implements xa<Uri, Data> {

    /* renamed from: a */
    public final AssetManager f25492a;

    /* renamed from: b */
    public final ka.a<Data> f25493b;

    public C7661ia(AssetManager assetManager, ka.a<Data> aVar) {
        this.f25492a = assetManager;
        this.f25493b = aVar;
    }

    /* renamed from: a */
    public C11437rQ m44225a(Object obj, int i, int i2, C7637iC iCVar) {
        Uri uri = (Uri) obj;
        return new C11437rQ(new C8045lO(uri), this.f25493b.m44551a(this.f25492a, uri.toString().substring(22)));
    }

    /* renamed from: a */
    public boolean m44226a(Object obj) {
        Uri uri = (Uri) obj;
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
