package com.google.zxing;

import java.util.Map;

/* compiled from: Reader.java */
/* loaded from: classes.dex */
public interface j {
    k a(b bVar) throws NotFoundException, ChecksumException, FormatException;

    k a(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException;

    void a();
}
