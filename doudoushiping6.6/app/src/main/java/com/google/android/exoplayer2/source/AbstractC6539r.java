package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.C5954ad;
import com.google.android.exoplayer2.source.AbstractC6589y;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.r */
/* loaded from: classes4.dex */
public interface AbstractC6539r extends AbstractC6589y {

    /* renamed from: com.google.android.exoplayer2.source.r$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6540a extends AbstractC6589y.AbstractC6590a<AbstractC6539r> {
        /* renamed from: a */
        void mo48849a(AbstractC6539r rVar);
    }

    /* renamed from: a */
    long mo48852a(long j, C5954ad adVar);

    /* renamed from: a */
    long mo48848a(AbstractC6687f[] fVarArr, boolean[] zArr, AbstractC6588x[] xVarArr, boolean[] zArr2, long j);

    @Override // com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: a */
    void mo48771a(long j);

    /* renamed from: a */
    void mo48851a(long j, boolean z);

    /* renamed from: a */
    void mo48850a(AbstractC6540a aVar, long j);

    /* renamed from: b */
    long mo48846b(long j);

    /* renamed from: b */
    TrackGroupArray mo48847b();

    /* renamed from: c */
    long mo48844c();

    @Override // com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: c */
    boolean mo48770c(long j);

    @Override // com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: d */
    long mo48769d();

    @Override // com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: e */
    long mo48768e();

    /* renamed from: w_ */
    void mo48843w_() throws IOException;
}
