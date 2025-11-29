package com.download.library;

import com.download.library.AbstractC4112r;
import java.io.File;

/* renamed from: com.download.library.b */
/* loaded from: classes.dex */
public class C4075b implements AbstractC4112r {

    /* renamed from: com.download.library.b$a */
    /* loaded from: classes.dex */
    static class C4076a implements AbstractC4112r.AbstractC4113a {
        @Override // com.download.library.AbstractC4112r.AbstractC4113a
        /* renamed from: a */
        public AbstractC4112r mo13652a() {
            return new C4075b();
        }
    }

    @Override // com.download.library.AbstractC4112r
    /* renamed from: a */
    public int mo13653a(String str, File file, String str2, String str3) {
        if (str2 == null) {
            str2 = "";
        }
        return str2.trim().equalsIgnoreCase(str3) ? 1 : 3;
    }
}
