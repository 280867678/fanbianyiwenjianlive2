package com.google.android.exoplayer2.metadata.dvbsi;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.SimpleMetadataDecoder;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.common.base.Charsets;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class AppInfoTableDecoder extends SimpleMetadataDecoder {
    @Override // com.google.android.exoplayer2.metadata.SimpleMetadataDecoder
    @Nullable
    /* renamed from: a */
    public Metadata mo28454a(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return m28492a(new ParsableBitArray(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }

    @Nullable
    /* renamed from: a */
    public static Metadata m28492a(ParsableBitArray parsableBitArray) {
        parsableBitArray.m25525d(12);
        int d = (parsableBitArray.m25526d() + parsableBitArray.m25538a(12)) - 4;
        parsableBitArray.m25525d(44);
        parsableBitArray.m25523e(parsableBitArray.m25538a(12));
        parsableBitArray.m25525d(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String str = null;
            if (parsableBitArray.m25526d() >= d) {
                break;
            }
            parsableBitArray.m25525d(48);
            int a = parsableBitArray.m25538a(8);
            parsableBitArray.m25525d(4);
            int d2 = parsableBitArray.m25526d() + parsableBitArray.m25538a(12);
            String str2 = null;
            while (parsableBitArray.m25526d() < d2) {
                int a2 = parsableBitArray.m25538a(8);
                int a3 = parsableBitArray.m25538a(8);
                int d3 = parsableBitArray.m25526d() + a3;
                if (a2 == 2) {
                    int a4 = parsableBitArray.m25538a(16);
                    parsableBitArray.m25525d(8);
                    if (a4 != 3) {
                    }
                    while (parsableBitArray.m25526d() < d3) {
                        str = parsableBitArray.m25536a(parsableBitArray.m25538a(8), Charsets.f24388a);
                        int a5 = parsableBitArray.m25538a(8);
                        for (int i = 0; i < a5; i++) {
                            parsableBitArray.m25523e(parsableBitArray.m25538a(8));
                        }
                    }
                } else if (a2 == 21) {
                    str2 = parsableBitArray.m25536a(a3, Charsets.f24388a);
                }
                parsableBitArray.m25527c(d3 * 8);
            }
            parsableBitArray.m25527c(d2 * 8);
            if (!(str == null || str2 == null)) {
                String valueOf = String.valueOf(str);
                String valueOf2 = String.valueOf(str2);
                arrayList.add(new AppInfoTable(a, valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf)));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }
}
