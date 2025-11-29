package tencent.p215g5;

import tencent.p120d5.TrackOutput;
import tencent.p679v4.ParserException;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.g5.e */
/* loaded from: classes.dex */
public abstract class TagPayloadReader {

    /* renamed from: a */
    public final TrackOutput f9640a;

    /* compiled from: TagPayloadReader.java */
    /* renamed from: tencent.g5.e$a */
    /* loaded from: classes.dex */
    public static final class C2098a extends ParserException {
        public C2098a(String str) {
            super(str);
        }
    }

    public TagPayloadReader(TrackOutput tVar) {
        this.f9640a = tVar;
    }

    /* renamed from: a */
    public final boolean m8485a(ParsableByteArray b0Var, long j) {
        return mo8484b(b0Var) && mo8483c(b0Var, j);
    }

    /* renamed from: b */
    public abstract boolean mo8484b(ParsableByteArray b0Var);

    /* renamed from: c */
    public abstract boolean mo8483c(ParsableByteArray b0Var, long j);
}
