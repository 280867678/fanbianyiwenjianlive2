package com.google.android.gms.common.server.response;

import com.google.android.gms.common.server.response.FastParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigInteger;

/* renamed from: com.google.android.gms.common.server.response.g */
/* loaded from: classes.dex */
final class C2925g implements FastParser.AbstractC2918a<BigInteger> {
    @Override // com.google.android.gms.common.server.response.FastParser.AbstractC2918a
    /* renamed from: a */
    public final /* synthetic */ BigInteger mo18547a(FastParser fastParser, BufferedReader bufferedReader) throws FastParser.ParseException, IOException {
        BigInteger f;
        f = fastParser.m18584f(bufferedReader);
        return f;
    }
}
