package com.google.common.p339io;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

@Beta
@GwtIncompatible
/* renamed from: com.google.common.io.PatternFilenameFilter */
/* loaded from: classes2.dex */
public final class PatternFilenameFilter implements FilenameFilter {

    /* renamed from: a */
    public final Pattern f26034a;

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return this.f26034a.matcher(str).matches();
    }
}
