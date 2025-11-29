package com.download.library;

import com.download.library.AbstractC4018r;
import java.io.File;

/* renamed from: com.download.library.b */
/* loaded from: classes.dex */
public class C3981b implements AbstractC4018r {

    /* renamed from: com.download.library.b$a */
    /* loaded from: classes.dex */
    static class C3982a implements AbstractC4018r.AbstractC4019a {
        @Override // com.download.library.AbstractC4018r.AbstractC4019a
        /* renamed from: a */
        public AbstractC4018r mo14210a() {
            return new C3981b();
        }
    }

    @Override // com.download.library.AbstractC4018r
    /* renamed from: a */
    public int mo14209a(String str, File file, String str2, String str3) {
        if (str2 == null) {
            str2 = "";
        }
        return str2.trim().equalsIgnoreCase(str3) ? 1 : 3;
    }
}
