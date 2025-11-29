package com.flurry.sdk;

import com.flurry.sdk.s;

/* loaded from: classes.dex */
public final class hl implements o<s> {

    /* renamed from: com.flurry.sdk.hl$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2206a = new int[s.a.a().length];

        static {
            try {
                f2206a[s.a.f2350c - 1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2206a[s.a.f2349b - 1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2206a[s.a.f2348a - 1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.flurry.sdk.o
    public final /* synthetic */ void a(s sVar) {
        int i2 = AnonymousClass1.f2206a[sVar.f2347a - 1];
        if (i2 == 1) {
            fb.a().a(new gg(new gh()));
        } else if (i2 == 2) {
            ig.a(true);
        } else if (i2 == 3) {
            ig.a(false);
        }
    }
}
