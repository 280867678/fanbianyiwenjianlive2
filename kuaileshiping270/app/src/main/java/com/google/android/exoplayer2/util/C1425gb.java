package com.google.android.exoplayer2.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.google.android.exoplayer2.util.gb */
/* loaded from: classes6.dex */
public class C1425gb<ObjectType> implements AbstractC1529jb<ObjectType> {
    public final AbstractC1529jb<ObjectType> OooO00o;

    public C1425gb(AbstractC1529jb<ObjectType> jbVar) {
        this.OooO00o = jbVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1529jb
    public ObjectType OooO00o(InputStream inputStream) throws IOException {
        AbstractC1529jb<ObjectType> jbVar = this.OooO00o;
        if (jbVar == null || inputStream == null) {
            return null;
        }
        return jbVar.OooO00o(inputStream);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1529jb
    public void OooO0O0(OutputStream outputStream, ObjectType objecttype) throws IOException {
        AbstractC1529jb<ObjectType> jbVar = this.OooO00o;
        if (jbVar != null && outputStream != null && objecttype != null) {
            jbVar.OooO0O0(outputStream, objecttype);
        }
    }
}
