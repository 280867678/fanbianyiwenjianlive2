package com.airbnb.lottie.p052c;

import android.util.JsonReader;
import java.io.IOException;

/* renamed from: com.airbnb.lottie.c.p */
/* loaded from: classes2.dex */
public class C2502p implements AbstractC2486ak<Integer> {

    /* renamed from: a */
    public static final C2502p f4770a = new C2502p();

    private C2502p() {
    }

    /* renamed from: a */
    public Integer mo67579b(JsonReader jsonReader, float f) throws IOException {
        return Integer.valueOf(Math.round(C2503q.m67604b(jsonReader) * f));
    }
}
