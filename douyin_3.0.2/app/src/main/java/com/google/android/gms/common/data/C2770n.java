package com.google.android.gms.common.data;

import android.content.ContentValues;
import com.google.android.gms.common.data.DataHolder;
import java.util.HashMap;

/* renamed from: com.google.android.gms.common.data.n */
/* loaded from: classes.dex */
final class C2770n extends DataHolder.C2755a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C2770n(String[] strArr, String str) {
        super(strArr, null, null);
    }

    @Override // com.google.android.gms.common.data.DataHolder.C2755a
    /* renamed from: a */
    public final DataHolder.C2755a mo19200a(HashMap<String, Object> hashMap) {
        throw new UnsupportedOperationException("Cannot add data to empty builder");
    }

    @Override // com.google.android.gms.common.data.DataHolder.C2755a
    /* renamed from: a */
    public final DataHolder.C2755a mo19201a(ContentValues contentValues) {
        throw new UnsupportedOperationException("Cannot add data to empty builder");
    }
}
