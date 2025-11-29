package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.ParserException;
import e.j.a.a.m0.q;
import e.j.a.a.w0.v;

/* loaded from: classes.dex */
public abstract class TagPayloadReader {

    /* renamed from: a  reason: collision with root package name */
    public final q f2421a;

    /* loaded from: classes.dex */
    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str);
        }
    }

    public TagPayloadReader(q qVar) {
        this.f2421a = qVar;
    }

    public final void a(v vVar, long j) throws ParserException {
        if (a(vVar)) {
            b(vVar, j);
        }
    }

    public abstract boolean a(v vVar) throws ParserException;

    public abstract void b(v vVar, long j) throws ParserException;
}
