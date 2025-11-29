package com;

import android.graphics.Bitmap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* compiled from: ۖۖۢۢۢۢۢۢۢۖۢۢۖۢۖۖۖۢۖۢۖۢۖۖۢۢۖۖۢۖ */
/* renamed from: com.bp */
/* loaded from: classes6.dex */
public class C3722bp extends EnumC3721bo {
    public C3722bp(String str, int i) {
        super(str, i, null);
    }

    @Override // com.EnumC3721bo
    public C5164fv createChunk(Bitmap bitmap) {
        return C5164fv.parse(bitmap.getNinePatchChunk());
    }
}
