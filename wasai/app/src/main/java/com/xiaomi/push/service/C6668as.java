package com.xiaomi.push.service;

import com.xiaomi.push.EnumC6550hl;
import com.xiaomi.push.EnumC6551hm;

/* renamed from: com.xiaomi.push.service.as */
/* loaded from: classes2.dex */
/* synthetic */ class C6668as {

    /* renamed from: a */
    static final /* synthetic */ int[] f25881a;

    /* renamed from: b */
    static final /* synthetic */ int[] f25882b = new int[EnumC6551hm.values().length];

    static {
        try {
            f25882b[EnumC6551hm.INT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f25882b[EnumC6551hm.LONG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f25882b[EnumC6551hm.STRING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f25882b[EnumC6551hm.BOOLEAN.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f25881a = new int[EnumC6550hl.values().length];
        try {
            f25881a[EnumC6550hl.MISC_CONFIG.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f25881a[EnumC6550hl.PLUGIN_CONFIG.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
