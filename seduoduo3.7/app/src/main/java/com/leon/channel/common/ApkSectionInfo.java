package com.leon.channel.common;

import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class ApkSectionInfo {

    /* renamed from: a */
    public boolean f32513a = false;

    /* renamed from: b */
    public long f32514b;

    /* renamed from: c */
    public Pair<ByteBuffer, Long> f32515c;

    /* renamed from: d */
    public Pair<ByteBuffer, Long> f32516d;

    /* renamed from: e */
    public Pair<ByteBuffer, Long> f32517e;

    /* renamed from: f */
    public Pair<ByteBuffer, Long> f32518f;

    public String toString() {
        return "lowMemory : " + this.f32513a + "\n apkSize : " + this.f32514b + "\n contentEntry : " + this.f32515c + "\n schemeV2Block : " + this.f32516d + "\n centralDir : " + this.f32517e + "\n eocd : " + this.f32518f;
    }
}
