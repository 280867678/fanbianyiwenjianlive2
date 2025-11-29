package com.danikula.videocache.p154c;

import android.content.Context;

/* renamed from: com.danikula.videocache.c.d */
/* loaded from: classes.dex */
public class SourceInfoStorageFactory {
    /* renamed from: a */
    public static SourceInfoStorage m24041a(Context context) {
        return new DatabaseSourceInfoStorage(context);
    }

    /* renamed from: a */
    public static SourceInfoStorage m24042a() {
        return new NoSourceInfoStorage();
    }
}
