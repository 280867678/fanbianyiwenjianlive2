package com.one.cucumber.base;

import java.security.MessageDigest;

/* renamed from: com.one.cucumber.base.c */
/* loaded from: classes3.dex */
public class C8855c {
    /* renamed from: a */
    public static int m41487a(byte[] bArr) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(bArr);
            return ((digest[0] & 255) << 24) + ((digest[1] & 255) << 16) + ((digest[2] & 255) << 8) + ((digest[3] & 255) << 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: CFG modification limit reached, blocks count: 7013
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:70)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public static byte[] m41488a() {
        /*
            Method dump skipped, instructions count: 27352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.base.C8855c.m41488a():byte[]");
    }
}
