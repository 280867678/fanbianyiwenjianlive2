package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.ParserException;

/* loaded from: classes.dex */
public class UnrecognizedInputFormatException extends ParserException {

    /* renamed from: a */
    public final Uri f16884a;

    public UnrecognizedInputFormatException(String str, Uri uri) {
        super(str);
        this.f16884a = uri;
    }
}
