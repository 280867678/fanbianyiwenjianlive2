package com.download.library;

import com.download.library.AbstractC4039r;
import java.io.File;

/* renamed from: com.download.library.b */
/* loaded from: classes.dex */
public class C4002b implements AbstractC4039r {

    /* renamed from: com.download.library.b$a */
    /* loaded from: classes.dex */
    static class C4003a implements AbstractC4039r.AbstractC4040a {
        @Override // com.download.library.AbstractC4039r.AbstractC4040a
        /* renamed from: a */
        public AbstractC4039r mo12741a() {
            return new C4002b();
        }
    }

    @Override // com.download.library.AbstractC4039r
    /* renamed from: a */
    public int mo12742a(String str, File file, String str2, String str3) {
        if (str2 == null) {
            str2 = "";
        }
        return str2.trim().equalsIgnoreCase(str3) ? 1 : 3;
    }
}
