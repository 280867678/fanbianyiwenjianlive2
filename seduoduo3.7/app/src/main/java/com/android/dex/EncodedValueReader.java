package com.android.dex;

import com.android.dex.util.ByteInput;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes.dex */
public final class EncodedValueReader {

    /* renamed from: a */
    public final ByteInput f9114a;

    /* renamed from: b */
    public int f9115b;

    /* renamed from: c */
    public int f9116c;

    /* renamed from: d */
    public int f9117d;

    public EncodedValueReader(ByteInput byteInput, int i) {
        this.f9115b = -1;
        this.f9114a = byteInput;
        this.f9115b = i;
    }

    /* renamed from: a */
    public int m35167a() {
        return this.f9116c;
    }

    /* renamed from: b */
    public int m35165b() {
        if (this.f9115b == -1) {
            int readByte = this.f9114a.readByte() & 255;
            this.f9115b = readByte & 31;
            this.f9117d = (readByte & TbsListener.ErrorCode.EXCEED_INCR_UPDATE) >> 5;
        }
        return this.f9115b;
    }

    /* renamed from: c */
    public int m35164c() {
        m35166a(29);
        this.f9115b = -1;
        this.f9116c = Leb128.m35161a(this.f9114a);
        return Leb128.m35161a(this.f9114a);
    }

    /* renamed from: a */
    public final void m35166a(int i) {
        if (m35165b() != i) {
            throw new IllegalStateException(String.format("Expected %x but was %x", Integer.valueOf(i), Integer.valueOf(m35165b())));
        }
    }

    public EncodedValueReader(EncodedValue encodedValue, int i) {
        this(encodedValue.m35172a(), i);
    }
}
