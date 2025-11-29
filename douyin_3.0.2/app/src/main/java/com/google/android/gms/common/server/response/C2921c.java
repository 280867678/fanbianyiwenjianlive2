package com.google.android.gms.common.server.response;

import com.google.android.gms.common.server.response.FastParser;
import java.io.BufferedReader;
import java.io.IOException;

/* renamed from: com.google.android.gms.common.server.response.c */
/* loaded from: classes.dex */
final class C2921c implements FastParser.AbstractC2918a<Float> {
    @Override // com.google.android.gms.common.server.response.FastParser.AbstractC2918a
    /* renamed from: a */
    public final /* synthetic */ Float mo18547a(FastParser fastParser, BufferedReader bufferedReader) throws FastParser.ParseException, IOException {
        float g;
        g = fastParser.m18582g(bufferedReader);
        return Float.valueOf(g);
    }
}
