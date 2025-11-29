package com.flurry.sdk;

import com.flurry.sdk.C1423s;

/* renamed from: com.flurry.sdk.hl */
/* loaded from: classes.dex */
public final class C1334hl implements AbstractC1416o<C1423s> {

    /* renamed from: com.flurry.sdk.hl$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C13351 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f3026a = new int[C1423s.EnumC1424a.m19293a().length];

        static {
            try {
                f3026a[C1423s.EnumC1424a.f3218c - 1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3026a[C1423s.EnumC1424a.f3217b - 1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3026a[C1423s.EnumC1424a.f3216a - 1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.flurry.sdk.AbstractC1416o
    /* renamed from: a */
    public final /* synthetic */ void mo19294a(C1423s sVar) {
        int i = C13351.f3026a[sVar.f3215a - 1];
        if (i == 1) {
            C1237fb.m19463a().m19462a(new C1295gg(new C1296gh()));
        } else if (i == 2) {
            C1359ig.m19344a(true);
        } else if (i == 3) {
            C1359ig.m19344a(false);
        }
    }
}
