package com.amazonaws.internal;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.io.FileInputStream;
import java.io.InputStream;

/* loaded from: classes2.dex */
public class ReleasableInputStream extends SdkFilterInputStream implements Releasable {

    /* renamed from: a */
    private static final Log f6345a = LogFactory.m65837a(ReleasableInputStream.class);

    /* renamed from: b */
    private boolean f6346b;

    /* JADX INFO: Access modifiers changed from: protected */
    public ReleasableInputStream(InputStream inputStream) {
        super(inputStream);
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (!this.f6346b) {
            m65909e();
        }
    }

    @Override // com.amazonaws.internal.Releasable
    /* renamed from: a */
    public final void mo65913a() {
        m65909e();
    }

    /* renamed from: e */
    private void m65909e() {
        try {
            this.in.close();
        } catch (Exception e) {
            if (f6345a.mo65855a()) {
                f6345a.mo65849b("FYI", e);
            }
        }
        if (this.in instanceof Releasable) {
            ((Releasable) this.in).mo65913a();
        }
        m65899f();
    }

    /* renamed from: b */
    public final boolean m65911b() {
        return this.f6346b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final <T extends ReleasableInputStream> T m65910c() {
        this.f6346b = true;
        return this;
    }

    /* renamed from: a */
    public static ReleasableInputStream m65912a(InputStream inputStream) {
        if (inputStream instanceof ReleasableInputStream) {
            return (ReleasableInputStream) inputStream;
        }
        if (inputStream instanceof FileInputStream) {
            return ResettableInputStream.m65906a((FileInputStream) inputStream);
        }
        return new ReleasableInputStream(inputStream);
    }
}
