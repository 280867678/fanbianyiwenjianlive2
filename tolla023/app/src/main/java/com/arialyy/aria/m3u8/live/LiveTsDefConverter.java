package com.arialyy.aria.m3u8.live;

import com.arialyy.aria.core.processor.ILiveTsUrlConverter;

/* loaded from: classes.dex */
class LiveTsDefConverter implements ILiveTsUrlConverter {
    @Override // com.arialyy.aria.core.processor.ILiveTsUrlConverter
    public String convert(String str, String str2) {
        String substring = str.substring(0, str.lastIndexOf("/") + 1);
        return substring + str2;
    }
}
