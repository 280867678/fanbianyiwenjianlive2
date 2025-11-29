package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* loaded from: classes.dex */
public abstract class TagPayloadReader {

    /* renamed from: a */
    public final TrackOutput f15189a;

    /* loaded from: classes.dex */
    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str);
        }
    }

    public TagPayloadReader(TrackOutput trackOutput) {
        this.f15189a = trackOutput;
    }

    /* renamed from: a */
    public abstract boolean mo29250a(ParsableByteArray parsableByteArray) throws ParserException;

    /* renamed from: a */
    public final boolean m29251a(ParsableByteArray parsableByteArray, long j) throws ParserException {
        return mo29250a(parsableByteArray) && mo29249b(parsableByteArray, j);
    }

    /* renamed from: b */
    public abstract boolean mo29249b(ParsableByteArray parsableByteArray, long j) throws ParserException;
}
