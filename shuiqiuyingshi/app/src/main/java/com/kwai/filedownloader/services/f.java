package com.kwai.filedownloader.services;

import android.content.Intent;

/* loaded from: classes6.dex */
public final class f {
    public static void a(com.kwai.filedownloader.c.c cVar) {
        if (cVar != null) {
            if (cVar.f() != -3) {
                throw new IllegalStateException();
            }
            Intent intent = new Intent("filedownloader.intent.action.completed");
            intent.putExtra("model", cVar);
            com.kwai.filedownloader.e.c.a().sendBroadcast(intent);
            return;
        }
        throw new IllegalArgumentException();
    }
}
