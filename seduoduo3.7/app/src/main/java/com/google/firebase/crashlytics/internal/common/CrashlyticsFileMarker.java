package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.io.File;
import java.io.IOException;

/* loaded from: classes2.dex */
public class CrashlyticsFileMarker {

    /* renamed from: a */
    public final String f26993a;

    /* renamed from: b */
    public final FileStore f26994b;

    public CrashlyticsFileMarker(String str, FileStore fileStore) {
        this.f26993a = str;
        this.f26994b = fileStore;
    }

    /* renamed from: a */
    public boolean m16326a() {
        try {
            return m16325b().createNewFile();
        } catch (IOException e) {
            Logger a = Logger.m16548a();
            a.m16543b("Error creating marker: " + this.f26993a, e);
            return false;
        }
    }

    /* renamed from: b */
    public final File m16325b() {
        return new File(this.f26994b.mo15824a(), this.f26993a);
    }

    /* renamed from: c */
    public boolean m16324c() {
        return m16325b().exists();
    }

    /* renamed from: d */
    public boolean m16323d() {
        return m16325b().delete();
    }
}
