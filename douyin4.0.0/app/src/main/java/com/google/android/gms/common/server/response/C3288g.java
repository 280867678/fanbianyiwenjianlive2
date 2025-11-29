package com.google.android.gms.common.server.response;

import com.google.android.gms.common.server.response.FastParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigInteger;

/* renamed from: com.google.android.gms.common.server.response.g */
/* loaded from: classes.dex */
final class C3288g implements FastParser.AbstractC3281a<BigInteger> {
    @Override // com.google.android.gms.common.server.response.FastParser.AbstractC3281a
    /* renamed from: a */
    public final /* synthetic */ BigInteger mo21132a(FastParser fastParser, BufferedReader bufferedReader) throws FastParser.ParseException, IOException {
        BigInteger f;
        f = fastParser.m21169f(bufferedReader);
        return f;
    }
}
