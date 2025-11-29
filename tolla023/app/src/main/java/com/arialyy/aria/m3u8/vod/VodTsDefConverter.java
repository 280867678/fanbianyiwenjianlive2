package com.arialyy.aria.m3u8.vod;

import com.arialyy.aria.core.processor.IVodTsUrlConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
class VodTsDefConverter implements IVodTsUrlConverter {
    @Override // com.arialyy.aria.core.processor.IVodTsUrlConverter
    public List<String> convert(String str, List<String> list) {
        int lastIndexOf = str.lastIndexOf("/");
        ArrayList arrayList = new ArrayList();
        String substring = str.substring(0, lastIndexOf + 1);
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(substring + it.next());
        }
        return arrayList;
    }
}
