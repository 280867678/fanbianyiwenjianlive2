package com.google.firebase.crashlytics.internal.persistence;

import android.content.Context;
import com.google.firebase.crashlytics.internal.Logger;
import java.io.File;

/* loaded from: classes2.dex */
public class FileStoreImpl implements FileStore {

    /* renamed from: a */
    public final Context f27328a;

    public FileStoreImpl(Context context) {
        this.f27328a = context;
    }

    @Override // com.google.firebase.crashlytics.internal.persistence.FileStore
    /* renamed from: a */
    public File mo15824a() {
        return m15823a(new File(this.f27328a.getFilesDir(), ".com.google.firebase.crashlytics"));
    }

    @Override // com.google.firebase.crashlytics.internal.persistence.FileStore
    /* renamed from: b */
    public String mo15822b() {
        return new File(this.f27328a.getFilesDir(), ".com.google.firebase.crashlytics").getPath();
    }

    /* renamed from: a */
    public File m15823a(File file) {
        if (file == null) {
            Logger.m16548a().m16546a("Null File");
            return null;
        } else if (file.exists() || file.mkdirs()) {
            return file;
        } else {
            Logger.m16548a().m16540d("Couldn't create file");
            return null;
        }
    }
}
