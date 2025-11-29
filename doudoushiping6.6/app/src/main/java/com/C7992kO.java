package com;

import android.util.Base64;
import arm.oa;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* compiled from: ۖۖۢۖۖۢۖۢۖۢۢۖۖۢۢۢۖۖۢۖۢۖۢۢۖۖۖۢۢۢ */
/* renamed from: com.kO */
/* loaded from: classes6.dex */
public class C7992kO implements oa.a<InputStream> {
    public C7992kO(C7993kP kPVar) {
    }

    /* renamed from: a */
    public Object m43641a(String str) {
        if (str.startsWith("data:image")) {
            int indexOf = str.indexOf(44);
            if (indexOf == -1) {
                throw new IllegalArgumentException("Missing comma in data URL.");
            } else if (str.substring(0, indexOf).endsWith(";base64")) {
                return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
            } else {
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        } else {
            throw new IllegalArgumentException("Not a valid image data URL.");
        }
    }
}
