package com.airbnb.lottie.p052c;

import android.support.annotation.AbstractC0209ag;
import android.util.JsonReader;
import com.airbnb.lottie.C2535f;
import com.airbnb.lottie.model.p055a.C2560a;
import com.airbnb.lottie.model.p055a.C2561b;
import com.airbnb.lottie.model.p055a.C2562c;
import com.airbnb.lottie.model.p055a.C2563d;
import com.airbnb.lottie.model.p055a.C2565f;
import com.airbnb.lottie.model.p055a.C2566g;
import com.airbnb.lottie.model.p055a.C2567h;
import com.airbnb.lottie.model.p055a.C2569j;
import com.airbnb.lottie.p053d.C2520f;
import com.airbnb.lottie.p054e.C2523a;
import java.io.IOException;
import java.util.List;

/* renamed from: com.airbnb.lottie.c.d */
/* loaded from: classes2.dex */
public class C2490d {
    private C2490d() {
    }

    /* renamed from: a */
    public static C2561b m67632a(JsonReader jsonReader, C2535f fVar) throws IOException {
        return m67629a(jsonReader, fVar, true);
    }

    /* renamed from: a */
    public static C2561b m67629a(JsonReader jsonReader, C2535f fVar, boolean z) throws IOException {
        return new C2561b(m67633a(jsonReader, z ? C2520f.m67533a() : 1.0f, fVar, C2496j.f4768a));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C2563d m67628b(JsonReader jsonReader, C2535f fVar) throws IOException {
        return new C2563d(m67630a(jsonReader, fVar, C2502p.f4770a));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static C2565f m67627c(JsonReader jsonReader, C2535f fVar) throws IOException {
        return new C2565f(m67633a(jsonReader, C2520f.m67533a(), fVar, C2513z.f4776a));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static C2566g m67626d(JsonReader jsonReader, C2535f fVar) throws IOException {
        return new C2566g(m67630a(jsonReader, fVar, C2479ad.f4763a));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static C2567h m67625e(JsonReader jsonReader, C2535f fVar) throws IOException {
        return new C2567h(m67633a(jsonReader, C2520f.m67533a(), fVar, C2480ae.f4764a));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static C2569j m67624f(JsonReader jsonReader, C2535f fVar) throws IOException {
        return new C2569j(m67630a(jsonReader, fVar, C2495i.f4767a));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public static C2560a m67623g(JsonReader jsonReader, C2535f fVar) throws IOException {
        return new C2560a(m67630a(jsonReader, fVar, C2493g.f4766a));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2562c m67631a(JsonReader jsonReader, C2535f fVar, int i) throws IOException {
        return new C2562c(m67630a(jsonReader, fVar, new C2499m(i)));
    }

    @AbstractC0209ag
    /* renamed from: a */
    private static <T> List<C2523a<T>> m67630a(JsonReader jsonReader, C2535f fVar, AbstractC2486ak<T> akVar) throws IOException {
        return C2506s.m67593a(jsonReader, fVar, 1.0f, akVar);
    }

    @AbstractC0209ag
    /* renamed from: a */
    private static <T> List<C2523a<T>> m67633a(JsonReader jsonReader, float f, C2535f fVar, AbstractC2486ak<T> akVar) throws IOException {
        return C2506s.m67593a(jsonReader, fVar, f, akVar);
    }
}
