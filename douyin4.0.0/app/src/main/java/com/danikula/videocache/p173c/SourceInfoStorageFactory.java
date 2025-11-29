package com.danikula.videocache.p173c;

import android.content.Context;

/* renamed from: com.danikula.videocache.c.d */
/* loaded from: classes.dex */
public class SourceInfoStorageFactory {
    /* renamed from: a */
    public static SourceInfoStorage m26724a(Context context) {
        return new DatabaseSourceInfoStorage(context);
    }

    /* renamed from: a */
    public static SourceInfoStorage m26725a() {
        return new NoSourceInfoStorage();
    }
}
