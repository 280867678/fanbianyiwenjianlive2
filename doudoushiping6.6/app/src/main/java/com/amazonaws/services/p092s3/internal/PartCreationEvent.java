package com.amazonaws.services.p092s3.internal;

import com.amazonaws.services.p092s3.OnFileDelete;
import java.io.File;

/* renamed from: com.amazonaws.services.s3.internal.PartCreationEvent */
/* loaded from: classes2.dex */
public class PartCreationEvent {

    /* renamed from: a */
    private final File f8406a;

    /* renamed from: b */
    private final int f8407b;

    /* renamed from: c */
    private final boolean f8408c;

    /* renamed from: d */
    private final OnFileDelete f8409d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PartCreationEvent(File file, int i, boolean z, OnFileDelete onFileDelete) {
        if (file != null) {
            this.f8406a = file;
            this.f8407b = i;
            this.f8408c = z;
            this.f8409d = onFileDelete;
            return;
        }
        throw new IllegalArgumentException("part must not be specified");
    }

    /* renamed from: a */
    public File m63296a() {
        return this.f8406a;
    }

    /* renamed from: b */
    public int m63295b() {
        return this.f8407b;
    }

    /* renamed from: c */
    public boolean m63294c() {
        return this.f8408c;
    }

    /* renamed from: d */
    public OnFileDelete m63293d() {
        return this.f8409d;
    }
}
