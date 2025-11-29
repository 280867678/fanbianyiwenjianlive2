package com;

import arm.l2;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: ۖۖۢۖۢۖۖۖۖۖۢۖۢۢۢۢۢۖۢۖۖۖۖۢۢۢۖۢۖۢ */
/* renamed from: com.mi */
/* loaded from: classes6.dex */
public class C8278mi extends AbstractC8077lu {

    /* renamed from: a */
    public final AbstractC4529dj f26556a;

    /* renamed from: b */
    public final C8117mh f26557b;

    public C8278mi(AbstractC4529dj djVar, C8005kb kbVar) {
        this.f26556a = djVar;
        AbstractC7961jk jkVar = C8117mh.f26405b;
        String canonicalName = C8117mh.class.getCanonicalName();
        if (canonicalName != null) {
            String a = C7565hQ.m44560a("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
            l2 l2Var = (AbstractC7703iw) kbVar.f26125a.get(a);
            if (!C8117mh.class.isInstance(l2Var)) {
                C8116mg mgVar = (C8116mg) jkVar;
                l2Var = new C8117mh();
                AbstractC7703iw put = kbVar.f26125a.put(a, l2Var);
                if (put != null) {
                    put.mo43424a();
                }
            }
            this.f26557b = (C8117mh) l2Var;
            return;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // com.AbstractC8077lu
    @Deprecated
    /* renamed from: a */
    public void mo43258a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        C8117mh mhVar = this.f26557b;
        if (mhVar.f26406a.m43680b() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            if (mhVar.f26406a.m43680b() > 0) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(mhVar.f26406a.m43679b(0));
                printWriter.print(": ");
                printWriter.println(((C8114me) mhVar.f26406a.m43677d(0)).toString());
                printWriter.print(str2);
                printWriter.print("mId=");
                printWriter.print(0);
                printWriter.print(" mArgs=");
                printWriter.println((Object) null);
                printWriter.print(str2);
                printWriter.print("mLoader=");
                printWriter.println((Object) null);
                throw null;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        C11458rl.m33502a(this.f26556a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
