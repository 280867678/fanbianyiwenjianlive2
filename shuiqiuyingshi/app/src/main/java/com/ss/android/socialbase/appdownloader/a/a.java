package com.ss.android.socialbase.appdownloader.a;

import android.content.Context;
import android.util.Log;

/* compiled from: AbsDevicePlan.java */
/* loaded from: classes6.dex */
public abstract class a implements e {

    /* renamed from: a  reason: collision with root package name */
    protected final Context f4441a;

    /* renamed from: b  reason: collision with root package name */
    protected final com.ss.android.socialbase.downloader.g.a f4442b;
    protected final String c;

    public a(Context context, com.ss.android.socialbase.downloader.g.a aVar, String str) {
        this.f4441a = context;
        this.f4442b = aVar;
        this.c = str;
    }

    public boolean a() {
        if (this.f4441a == null) {
            return false;
        }
        try {
        } catch (Throwable th) {
            if (com.ss.android.socialbase.downloader.c.a.a()) {
                Log.e("AbsDevicePlan", "check is valid failed!", th);
            }
        }
        return b().resolveActivity(this.f4441a.getPackageManager()) != null;
    }
}
