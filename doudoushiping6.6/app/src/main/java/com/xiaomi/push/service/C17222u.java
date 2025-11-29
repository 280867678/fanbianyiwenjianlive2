package com.xiaomi.push.service;

import com.xiaomi.push.EnumC17028hl;
import com.xiaomi.push.EnumC17029hm;

/* renamed from: com.xiaomi.push.service.u */
/* loaded from: classes3.dex */
/* synthetic */ class C17222u {

    /* renamed from: a */
    static final /* synthetic */ int[] f54813a;

    /* renamed from: b */
    static final /* synthetic */ int[] f54814b = new int[EnumC17029hm.values().length];

    static {
        try {
            f54814b[EnumC17029hm.INT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f54814b[EnumC17029hm.LONG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f54814b[EnumC17029hm.STRING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f54814b[EnumC17029hm.BOOLEAN.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f54813a = new int[EnumC17028hl.values().length];
        try {
            f54813a[EnumC17028hl.MISC_CONFIG.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f54813a[EnumC17028hl.PLUGIN_CONFIG.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
