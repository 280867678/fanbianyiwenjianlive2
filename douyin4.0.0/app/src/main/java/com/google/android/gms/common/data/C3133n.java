package com.google.android.gms.common.data;

import android.content.ContentValues;
import com.google.android.gms.common.data.DataHolder;
import java.util.HashMap;

/* renamed from: com.google.android.gms.common.data.n */
/* loaded from: classes.dex */
final class C3133n extends DataHolder.C3118a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3133n(String[] strArr, String str) {
        super(strArr, null, null);
    }

    @Override // com.google.android.gms.common.data.DataHolder.C3118a
    /* renamed from: a */
    public final DataHolder.C3118a mo21785a(HashMap<String, Object> hashMap) {
        throw new UnsupportedOperationException("Cannot add data to empty builder");
    }

    @Override // com.google.android.gms.common.data.DataHolder.C3118a
    /* renamed from: a */
    public final DataHolder.C3118a mo21786a(ContentValues contentValues) {
        throw new UnsupportedOperationException("Cannot add data to empty builder");
    }
}
