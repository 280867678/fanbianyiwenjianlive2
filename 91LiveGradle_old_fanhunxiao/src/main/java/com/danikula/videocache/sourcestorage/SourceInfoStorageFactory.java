package com.danikula.videocache.sourcestorage;

import android.content.Context;

public class SourceInfoStorageFactory {
    public static SourceInfoStorage newEmptySourceInfoStorage() {
        return new NoSourceInfoStorage();
    }

    public static SourceInfoStorage newEmptySourceInfoStorage(Context context) {
        return new NoSourceInfoStorage(context);
    }
}
