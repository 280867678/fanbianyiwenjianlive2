package com.iceteck.silicompressorr.videocompression;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import com.googlecode.mp4parser.p254f.C7477l;
import java.io.File;
import java.util.ArrayList;

@TargetApi(16)
/* renamed from: com.iceteck.silicompressorr.videocompression.d */
/* loaded from: classes4.dex */
public class C7679d {

    /* renamed from: a */
    private C7477l f25552a = C7477l.f24951j;

    /* renamed from: b */
    private ArrayList<C7683h> f25553b = new ArrayList<>();

    /* renamed from: c */
    private File f25554c;

    /* renamed from: d */
    private int f25555d;

    /* renamed from: e */
    private int f25556e;

    /* renamed from: a */
    public C7477l m44134a() {
        return this.f25552a;
    }

    /* renamed from: b */
    public int m44128b() {
        return this.f25555d;
    }

    /* renamed from: c */
    public int m44127c() {
        return this.f25556e;
    }

    /* renamed from: a */
    public void m44129a(File file) {
        this.f25554c = file;
    }

    /* renamed from: a */
    public void m44133a(int i) {
        if (i == 0) {
            this.f25552a = C7477l.f24951j;
        } else if (i == 90) {
            this.f25552a = C7477l.f24952k;
        } else if (i == 180) {
            this.f25552a = C7477l.f24953l;
        } else if (i == 270) {
            this.f25552a = C7477l.f24954m;
        }
    }

    /* renamed from: a */
    public void m44132a(int i, int i2) {
        this.f25555d = i;
        this.f25556e = i2;
    }

    /* renamed from: d */
    public ArrayList<C7683h> m44126d() {
        return this.f25553b;
    }

    /* renamed from: e */
    public File m44125e() {
        return this.f25554c;
    }

    /* renamed from: a */
    public void m44131a(int i, long j, MediaCodec.BufferInfo bufferInfo) throws Exception {
        if (i >= 0 && i < this.f25553b.size()) {
            this.f25553b.get(i).m44104a(j, bufferInfo);
        }
    }

    /* renamed from: a */
    public int m44130a(MediaFormat mediaFormat, boolean z) throws Exception {
        ArrayList<C7683h> arrayList = this.f25553b;
        arrayList.add(new C7683h(arrayList.size(), mediaFormat, z));
        return this.f25553b.size() - 1;
    }
}
