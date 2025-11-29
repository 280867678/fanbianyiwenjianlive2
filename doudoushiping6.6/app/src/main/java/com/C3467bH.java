package com;

import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import arm.xa;
import com.fasterxml.jackson.core.C4781d;

/* compiled from: ۖۢۖۖۖۖۢۖۖۖۖۖۢۖۢۖۖۖۢۢۢۢۖۢۢۖۖۖۢۖ */
/* renamed from: com.bH */
/* loaded from: classes6.dex */
public class C3467bH<Data> implements xa<Integer, Data> {

    /* renamed from: a */
    public final xa<Uri, Data> f10360a;

    /* renamed from: b */
    public final Resources f10361b;

    public C3467bH(Resources resources, xa<Uri, Data> xaVar) {
        this.f10361b = resources;
        this.f10360a = xaVar;
    }

    /* renamed from: a */
    public C11437rQ m60359a(Object obj, int i, int i2, C7637iC iCVar) {
        Uri uri;
        Integer num = (Integer) obj;
        try {
            uri = Uri.parse("android.resource://" + this.f10361b.getResourcePackageName(num.intValue()) + C4781d.f14060a + this.f10361b.getResourceTypeName(num.intValue()) + C4781d.f14060a + this.f10361b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException unused) {
            if (Log.isLoggable("ResourceLoader", 5)) {
                String str = "Received invalid resource id: " + num;
            }
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        return this.f10360a.m68452a(uri, i, i2, iCVar);
    }

    /* renamed from: a */
    public boolean m60360a(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }
}
