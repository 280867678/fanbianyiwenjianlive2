package com.opensource.svgaplayer.entities;

import com.opensource.svgaplayer.proto.AudioEntity;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\fR\u0011\u0010\u0018\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\fR\u0011\u0010\u001a\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, m10020e = {"Lcom/opensource/svgaplayer/entities/SVGAAudioEntity;", "", "audioItem", "Lcom/opensource/svgaplayer/proto/AudioEntity;", "(Lcom/opensource/svgaplayer/proto/AudioEntity;)V", "audioKey", "", "getAudioKey", "()Ljava/lang/String;", "endFrame", "", "getEndFrame", "()I", "playID", "getPlayID", "()Ljava/lang/Integer;", "setPlayID", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "soundID", "getSoundID", "setSoundID", "startFrame", "getStartFrame", "startTime", "getStartTime", "totalTime", "getTotalTime", "library_release"})
/* renamed from: com.opensource.svgaplayer.entities.a */
/* loaded from: classes4.dex */
public final class C11168a {
    @AbstractC21187e

    /* renamed from: a */
    private final String f38183a;

    /* renamed from: b */
    private final int f38184b;

    /* renamed from: c */
    private final int f38185c;

    /* renamed from: d */
    private final int f38186d;

    /* renamed from: e */
    private final int f38187e;
    @AbstractC21187e

    /* renamed from: f */
    private Integer f38188f;
    @AbstractC21187e

    /* renamed from: g */
    private Integer f38189g;

    @AbstractC21187e
    /* renamed from: a */
    public final String m34432a() {
        return this.f38183a;
    }

    /* renamed from: b */
    public final int m34430b() {
        return this.f38184b;
    }

    /* renamed from: c */
    public final int m34428c() {
        return this.f38185c;
    }

    /* renamed from: d */
    public final int m34427d() {
        return this.f38186d;
    }

    /* renamed from: e */
    public final int m34426e() {
        return this.f38187e;
    }

    /* renamed from: a */
    public final void m34431a(@AbstractC21187e Integer num) {
        this.f38188f = num;
    }

    @AbstractC21187e
    /* renamed from: f */
    public final Integer m34425f() {
        return this.f38188f;
    }

    /* renamed from: b */
    public final void m34429b(@AbstractC21187e Integer num) {
        this.f38189g = num;
    }

    @AbstractC21187e
    /* renamed from: g */
    public final Integer m34424g() {
        return this.f38189g;
    }

    public C11168a(@AbstractC21186d AudioEntity audioItem) {
        C19563ae.m10736f(audioItem, "audioItem");
        this.f38183a = audioItem.audioKey;
        Integer num = audioItem.startFrame;
        int i = 0;
        this.f38184b = num != null ? num.intValue() : 0;
        Integer num2 = audioItem.endFrame;
        this.f38185c = num2 != null ? num2.intValue() : 0;
        Integer num3 = audioItem.startTime;
        this.f38186d = num3 != null ? num3.intValue() : 0;
        Integer num4 = audioItem.totalTime;
        this.f38187e = num4 != null ? num4.intValue() : i;
    }
}
