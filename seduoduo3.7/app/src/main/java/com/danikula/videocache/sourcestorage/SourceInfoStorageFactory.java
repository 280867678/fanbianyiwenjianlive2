package com.danikula.videocache.sourcestorage;

import android.content.Context;

/* loaded from: classes.dex */
public class SourceInfoStorageFactory {
    /* renamed from: a */
    public static SourceInfoStorage m31658a(Context context) {
        return new DatabaseSourceInfoStorage(context);
    }

    /* renamed from: a */
    public static SourceInfoStorage m31659a() {
        return new NoSourceInfoStorage();
    }
}
