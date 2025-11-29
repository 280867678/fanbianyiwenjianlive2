package com.p117c.p118a.p119a;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.List;

/* renamed from: com.c.a.a.j */
/* loaded from: classes2.dex */
public interface AbstractC3905j {
    /* renamed from: a */
    ByteBuffer mo45226a(long j, long j2) throws IOException;

    /* renamed from: a */
    <T extends AbstractC3879d> List<T> mo45090a(Class<T> cls);

    /* renamed from: a */
    <T extends AbstractC3879d> List<T> mo45223a(Class<T> cls, boolean z);

    /* renamed from: a */
    void mo45222a(List<AbstractC3879d> list);

    /* renamed from: b */
    void mo45221b(WritableByteChannel writableByteChannel) throws IOException;

    /* renamed from: c */
    List<AbstractC3879d> mo45220c();
}
