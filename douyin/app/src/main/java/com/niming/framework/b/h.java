package com.niming.framework.b;

import android.text.TextUtils;
import com.google.gson.JsonParseException;
import com.google.gson.s;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.c;
import java.io.IOException;

/* compiled from: StringTypeAdapter.java */
/* loaded from: classes2.dex */
public class h extends s<String> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StringTypeAdapter.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8252a = new int[JsonToken.values().length];

        static {
            try {
                f8252a[JsonToken.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8252a[JsonToken.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8252a[JsonToken.NULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8252a[JsonToken.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static boolean b(String str) {
        return !TextUtils.isEmpty(str) && (str.equalsIgnoreCase("true") || !str.equals("0"));
    }

    public void a(c cVar, String str) throws IOException {
        if (str == null) {
            cVar.X();
        } else {
            cVar.h(str);
        }
    }

    @Override // com.google.gson.s
    public String a(com.google.gson.stream.a aVar) throws IOException {
        JsonToken f0 = aVar.f0();
        int i = a.f8252a[f0.ordinal()];
        if (i == 1) {
            return aVar.e0();
        }
        if (i == 2) {
            com.google.gson.h hVar = new com.google.gson.h();
            aVar.Q();
            while (aVar.V()) {
                hVar.a(aVar.e0());
            }
            aVar.T();
            return hVar.toString();
        } else if (i == 3) {
            aVar.d0();
            return null;
        } else if (i == 4) {
            return aVar.e0();
        } else {
            throw new JsonParseException("Expected String but was " + f0);
        }
    }
}
