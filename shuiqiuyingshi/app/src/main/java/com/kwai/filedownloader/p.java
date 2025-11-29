package com.kwai.filedownloader;

import android.os.IBinder;
import android.os.RemoteException;
import com.kwai.filedownloader.b.a;
import com.kwai.filedownloader.b.b;
import com.kwai.filedownloader.message.MessageSnapshot;

/* loaded from: classes6.dex */
final class p extends com.kwai.filedownloader.services.a<a, com.kwai.filedownloader.b.b> {

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes6.dex */
    public static class a extends a.AbstractBinderC0329a {
        protected a() {
        }

        @Override // com.kwai.filedownloader.b.a
        public final void a(MessageSnapshot messageSnapshot) {
            com.kwai.filedownloader.message.e.a().a(messageSnapshot);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(Class<?> cls) {
        super(cls);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(com.kwai.filedownloader.b.b bVar, a aVar) {
        bVar.a(aVar);
    }

    private static com.kwai.filedownloader.b.b b(IBinder iBinder) {
        return b.a.a(iBinder);
    }

    private static a d() {
        return new a();
    }

    @Override // com.kwai.filedownloader.services.a
    public final /* synthetic */ a a() {
        return d();
    }

    @Override // com.kwai.filedownloader.services.a
    public final /* synthetic */ com.kwai.filedownloader.b.b a(IBinder iBinder) {
        return b(iBinder);
    }

    @Override // com.kwai.filedownloader.services.a
    public final /* bridge */ /* synthetic */ void a(com.kwai.filedownloader.b.b bVar, a aVar) {
        a2(bVar, aVar);
    }

    @Override // com.kwai.filedownloader.u
    public final boolean a(int i) {
        if (!c()) {
            return com.kwai.filedownloader.e.a.a(i);
        }
        try {
            return b().a(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.kwai.filedownloader.u
    public final boolean a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, com.kwai.filedownloader.c.b bVar, boolean z3) {
        if (!c()) {
            return com.kwai.filedownloader.e.a.a(str, str2, z);
        }
        try {
            b().a(str, str2, z, i, i2, i3, z2, bVar, z3);
            return true;
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.kwai.filedownloader.u
    public final byte b(int i) {
        if (!c()) {
            return com.kwai.filedownloader.e.a.b(i);
        }
        try {
            return b().e(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return (byte) 0;
        }
    }

    @Override // com.kwai.filedownloader.u
    public final boolean c(int i) {
        if (!c()) {
            return com.kwai.filedownloader.e.a.c(i);
        }
        try {
            return b().f(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }
}
