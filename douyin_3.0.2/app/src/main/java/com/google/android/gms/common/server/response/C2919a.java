package com.google.android.gms.common.server.response;

import com.google.android.gms.common.server.response.FastParser;
import java.io.BufferedReader;
import java.io.IOException;

/* renamed from: com.google.android.gms.common.server.response.a */
/* loaded from: classes.dex */
final class C2919a implements FastParser.AbstractC2918a<Integer> {
    @Override // com.google.android.gms.common.server.response.FastParser.AbstractC2918a
    /* renamed from: a */
    public final /* synthetic */ Integer mo18547a(FastParser fastParser, BufferedReader bufferedReader) throws FastParser.ParseException, IOException {
        int d;
        d = fastParser.m18588d(bufferedReader);
        return Integer.valueOf(d);
    }
}
