package com.google.android.gms.common.server.response;

import com.google.android.gms.common.server.response.FastParser;
import java.io.BufferedReader;
import java.io.IOException;

/* renamed from: com.google.android.gms.common.server.response.a */
/* loaded from: classes.dex */
final class C3282a implements FastParser.AbstractC3281a<Integer> {
    @Override // com.google.android.gms.common.server.response.FastParser.AbstractC3281a
    /* renamed from: a */
    public final /* synthetic */ Integer mo21132a(FastParser fastParser, BufferedReader bufferedReader) throws FastParser.ParseException, IOException {
        int d;
        d = fastParser.m21173d(bufferedReader);
        return Integer.valueOf(d);
    }
}
