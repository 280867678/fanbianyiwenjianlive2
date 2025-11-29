package com.google.android.gms.common.server.response;

import com.google.android.gms.common.server.response.FastParser;
import java.io.BufferedReader;
import java.io.IOException;

/* renamed from: com.google.android.gms.common.server.response.e */
/* loaded from: classes.dex */
final class C2923e implements FastParser.AbstractC2918a<Boolean> {
    @Override // com.google.android.gms.common.server.response.FastParser.AbstractC2918a
    /* renamed from: a */
    public final /* synthetic */ Boolean mo18547a(FastParser fastParser, BufferedReader bufferedReader) throws FastParser.ParseException, IOException {
        boolean a;
        a = fastParser.m18599a(bufferedReader, false);
        return Boolean.valueOf(a);
    }
}
