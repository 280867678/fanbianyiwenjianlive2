package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.b60;
import java.io.IOException;
import javax.annotation.Nullable;
import okio.Sink;
import okio.Source;

/* loaded from: classes6.dex */
public interface e70 {
    void OooO00o() throws IOException;

    w60 OooO0O0();

    void OooO0OO(z50 z50Var) throws IOException;

    Source OooO0Oo(b60 b60Var) throws IOException;

    void OooO0o() throws IOException;

    @Nullable
    b60.OooO00o OooO0o0(boolean z) throws IOException;

    long OooO0oO(b60 b60Var) throws IOException;

    Sink OooO0oo(z50 z50Var, long j) throws IOException;

    void cancel();
}
