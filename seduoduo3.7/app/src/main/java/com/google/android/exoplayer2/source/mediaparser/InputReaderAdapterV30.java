package com.google.android.exoplayer2.source.mediaparser;

import android.annotation.SuppressLint;
import android.media.MediaParser;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataReader;

@SuppressLint({"Override"})
/* loaded from: classes.dex */
public final class InputReaderAdapterV30 implements MediaParser.SeekableInputReader {
    @Nullable

    /* renamed from: a */
    public DataReader f17613a;

    /* renamed from: b */
    public long f17614b;

    /* renamed from: c */
    public long f17615c;

    /* renamed from: d */
    public long f17616d;

    /* renamed from: a */
    public void m27360a(DataReader dataReader, long j) {
        this.f17613a = dataReader;
        this.f17614b = j;
        this.f17616d = -1L;
    }

    /* renamed from: b */
    public long m27359b() {
        return this.f17615c;
    }

    /* renamed from: a */
    public void m27361a(long j) {
        this.f17615c = j;
    }

    /* renamed from: a */
    public long m27362a() {
        long j = this.f17616d;
        this.f17616d = -1L;
        return j;
    }
}
