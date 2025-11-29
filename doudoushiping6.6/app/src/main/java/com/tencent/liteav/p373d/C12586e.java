package com.tencent.liteav.p373d;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.List;

@TargetApi(16)
/* renamed from: com.tencent.liteav.d.e */
/* loaded from: classes5.dex */
public class C12586e implements Serializable {
    private int audioBitRate;
    private List bitmapList;
    private float blurLevel;
    private int bufferIndex;
    private MediaCodec.BufferInfo bufferInfo;
    private ByteBuffer byteBuffer;
    private int channelCount;
    private int frameFormat;
    private int frameRate;
    private int height;
    private float mCropOffsetRatio;
    private String mime;
    private long originSampleTime;
    private long reverseSampleTime;
    private int rotation;
    private int sampleRate;
    private long speedSampleTime;
    private boolean tailFrame;
    private int textureId;
    private int trackId;
    private int width;

    public String toString() {
        return "";
    }

    public C12586e() {
        this.bufferInfo = new MediaCodec.BufferInfo();
        this.frameFormat = 4;
    }

    public C12586e(ByteBuffer byteBuffer, int i, long j, int i2, int i3, int i4) {
        this.bufferInfo = new MediaCodec.BufferInfo();
        this.frameFormat = 4;
        this.byteBuffer = byteBuffer;
        this.trackId = i4;
        MediaCodec.BufferInfo bufferInfo = this.bufferInfo;
        bufferInfo.flags = i3;
        bufferInfo.presentationTimeUs = j;
        this.bufferIndex = i2;
        bufferInfo.size = i;
    }

    public C12586e(String str, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        this.bufferInfo = new MediaCodec.BufferInfo();
        this.frameFormat = 4;
        this.mime = str;
        this.byteBuffer = byteBuffer;
        this.bufferInfo = new MediaCodec.BufferInfo();
        this.bufferInfo.set(bufferInfo.offset, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
    }

    /* renamed from: a */
    public String m29348a() {
        return this.mime;
    }

    /* renamed from: a */
    public void m29344a(String str) {
        this.mime = str;
    }

    /* renamed from: b */
    public ByteBuffer m29340b() {
        return this.byteBuffer;
    }

    /* renamed from: c */
    public int m29337c() {
        return this.trackId;
    }

    /* renamed from: d */
    public int m29334d() {
        return this.bufferIndex;
    }

    /* renamed from: a */
    public void m29343a(ByteBuffer byteBuffer) {
        this.byteBuffer = byteBuffer;
    }

    /* renamed from: a */
    public void m29346a(int i) {
        this.trackId = i;
    }

    /* renamed from: b */
    public void m29339b(int i) {
        this.bufferIndex = i;
    }

    /* renamed from: a */
    public void m29345a(long j) {
        this.bufferInfo.presentationTimeUs = j;
    }

    /* renamed from: e */
    public long m29331e() {
        return this.bufferInfo.presentationTimeUs;
    }

    /* renamed from: c */
    public void m29336c(int i) {
        this.bufferInfo.flags = i;
    }

    /* renamed from: d */
    public void m29333d(int i) {
        this.bufferInfo.size = i;
    }

    /* renamed from: f */
    public int m29329f() {
        return this.bufferInfo.flags;
    }

    /* renamed from: g */
    public int m29327g() {
        return this.bufferInfo.size;
    }

    /* renamed from: h */
    public int m29325h() {
        return this.rotation;
    }

    /* renamed from: e */
    public void m29330e(int i) {
        this.rotation = i;
    }

    /* renamed from: i */
    public int m29323i() {
        return this.frameRate;
    }

    /* renamed from: f */
    public void m29328f(int i) {
        this.frameRate = i;
    }

    /* renamed from: j */
    public int m29321j() {
        return this.sampleRate;
    }

    /* renamed from: g */
    public void m29326g(int i) {
        this.sampleRate = i;
    }

    /* renamed from: k */
    public int m29319k() {
        return this.channelCount;
    }

    /* renamed from: h */
    public void m29324h(int i) {
        this.channelCount = i;
    }

    /* renamed from: l */
    public int m29317l() {
        return this.audioBitRate;
    }

    /* renamed from: i */
    public void m29322i(int i) {
        this.audioBitRate = i;
    }

    /* renamed from: m */
    public int m29315m() {
        return this.width;
    }

    /* renamed from: j */
    public void m29320j(int i) {
        this.width = i;
    }

    /* renamed from: n */
    public int m29313n() {
        return this.height;
    }

    /* renamed from: k */
    public void m29318k(int i) {
        this.height = i;
    }

    /* renamed from: o */
    public MediaCodec.BufferInfo m29312o() {
        return this.bufferInfo;
    }

    /* renamed from: p */
    public boolean m29311p() {
        return (m29329f() & 4) != 0;
    }

    /* renamed from: q */
    public boolean m29310q() {
        return m29327g() == 0 || m29329f() == 2;
    }

    /* renamed from: r */
    public boolean m29309r() {
        return this.tailFrame;
    }

    /* renamed from: a */
    public void m29341a(boolean z) {
        this.tailFrame = z;
    }

    /* renamed from: a */
    public void m29347a(float f) {
        this.blurLevel = f;
    }

    /* renamed from: s */
    public float m29308s() {
        return this.blurLevel;
    }

    /* renamed from: b */
    public void m29338b(long j) {
        this.speedSampleTime = j;
    }

    /* renamed from: t */
    public long m29307t() {
        return this.speedSampleTime;
    }

    /* renamed from: u */
    public long m29306u() {
        return this.reverseSampleTime;
    }

    /* renamed from: c */
    public void m29335c(long j) {
        this.reverseSampleTime = j;
    }

    /* renamed from: v */
    public long m29305v() {
        return this.originSampleTime;
    }

    /* renamed from: d */
    public void m29332d(long j) {
        this.originSampleTime = j;
    }

    /* renamed from: w */
    public List m29304w() {
        return this.bitmapList;
    }

    /* renamed from: a */
    public void m29342a(List list) {
        this.bitmapList = list;
    }

    /* renamed from: x */
    public int m29303x() {
        return this.textureId;
    }

    /* renamed from: l */
    public void m29316l(int i) {
        this.textureId = i;
    }

    /* renamed from: y */
    public int m29302y() {
        return this.frameFormat;
    }

    /* renamed from: m */
    public void m29314m(int i) {
        this.frameFormat = i;
    }
}
