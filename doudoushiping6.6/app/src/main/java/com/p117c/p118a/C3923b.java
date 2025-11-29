package com.p117c.p118a;

import java.io.UnsupportedEncodingException;

/* renamed from: com.c.a.b */
/* loaded from: classes2.dex */
public final class C3923b {
    /* renamed from: a */
    public static byte[] m57295a(String str) {
        if (str == null) {
            return null;
        }
        try {
            return str.getBytes("us-ascii");
        } catch (UnsupportedEncodingException e) {
            throw new Error(e);
        }
    }

    /* renamed from: a */
    public static String m57294a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            return new String(bArr, "us-ascii");
        } catch (UnsupportedEncodingException e) {
            throw new Error(e);
        }
    }
}
