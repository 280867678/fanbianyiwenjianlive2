package com.google.android.ads.z__;

import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.HashMap;

/* renamed from: com.google.android.ads.z__.b */
/* loaded from: classes8.dex */
public abstract class AbstractC1055b {

    /* renamed from: a */
    private static final String f1145a = AbstractC1055b.class.getSimpleName();

    /* renamed from: a */
    protected abstract HashMap mo1012a();

    public String toString() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(mo1012a());
            objectOutputStream.close();
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        } catch (IOException e) {
            return null;
        }
    }
}
