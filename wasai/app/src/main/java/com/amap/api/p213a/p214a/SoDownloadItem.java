package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.amap.api.a.a.id */
/* loaded from: classes.dex */
public final class SoDownloadItem {

    /* renamed from: a */
    private SoInfoEntity f10159a;

    /* renamed from: b */
    private FileProvider f10160b;

    /* renamed from: c */
    private RandomAccessFile f10161c;

    public SoDownloadItem(SoInfoEntity imVar, FileProvider hzVar) {
        this.f10159a = imVar;
        this.f10160b = hzVar;
    }

    /* renamed from: a */
    public final String m14573a() {
        SoInfoEntity imVar = this.f10159a;
        return imVar == null ? "" : imVar.f10201c;
    }

    /* renamed from: a */
    public final void m14569a(byte[] bArr, long j) {
        try {
            if (this.f10161c == null) {
                File file = new File(this.f10160b.m14595b(this.f10159a.m14527a()));
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                try {
                    this.f10161c = new RandomAccessFile(file, "rw");
                } catch (FileNotFoundException unused) {
                }
            }
            try {
                this.f10161c.seek(j);
                this.f10161c.write(bArr);
            } catch (IOException unused2) {
            }
        } catch (Throwable unused3) {
        }
    }

    /* renamed from: a */
    public static void m14571a(Context context, FileProvider hzVar) {
        SoInfoEntity b;
        boolean z;
        if (!(context == null || (b = SoFileManager.m14533b(context)) == null || !SoInfoEntity.m14526a(b))) {
            if (!FileProvider.m14590c(b.f10202d, hzVar.m14595b(b.m14527a()))) {
                FileProvider.m14586f(hzVar.m14595b(b.m14527a()));
                SoFileManager.m14528d(context);
                return;
            }
            String b2 = hzVar.m14595b(b.m14527a());
            b.m14527a();
            FileProvider.m14594b(b2, hzVar.m14598b());
            if (!RSAUtil.m14564a(hzVar.m14591c(b.m14527a()))) {
                SoFileManager.m14528d(context);
                b.m14527a();
                FileProvider.m14587e(hzVar.m14598b());
                return;
            }
            String c = hzVar.m14591c(b.m14527a());
            b.m14527a();
            FileProvider.m14603a(context, c, hzVar.m14598b());
            b.m14527a();
            String b3 = hzVar.m14598b();
            if (TextUtils.isEmpty(b3)) {
                z = false;
            } else if (b.f10205g == null) {
                z = false;
            } else {
                Iterator<SoFileItem> it2 = b.f10205g.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = true;
                        break;
                    }
                    SoFileItem next = it2.next();
                    String f = next.m14540f();
                    String str = next.f10189a;
                    if (!TextUtils.isEmpty(f) && !TextUtils.isEmpty(str)) {
                        if (!FileProvider.m14590c(str, b3 + File.separator + FileProvider.m14604a(context, f))) {
                            z = false;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                z = false;
            }
            if (z) {
                SoInfoEntity a = SoFileManager.m14538a(context);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                m14570a(b, a, arrayList, arrayList2);
                b.m14520d().addAll(arrayList2);
                for (int i = 0; i < arrayList.size(); i++) {
                    SoFileItem ikVar = (SoFileItem) arrayList.get(i);
                    a.m14520d().remove(ikVar);
                    String f2 = ikVar.m14540f();
                    FileProvider.m14586f(hzVar.m14605a() + File.separator + FileProvider.m14604a(context, f2));
                }
                for (int i2 = 0; i2 < b.m14520d().size(); i2++) {
                    String f3 = b.m14520d().get(i2).m14540f();
                    StringBuilder sb = new StringBuilder();
                    b.m14527a();
                    sb.append(hzVar.m14598b());
                    sb.append(File.separator);
                    sb.append(FileProvider.m14604a(context, f3));
                    String sb2 = sb.toString();
                    FileProvider.m14599a(sb2, hzVar.m14605a() + File.separator + FileProvider.m14604a(context, f3));
                }
                SoFileManager.m14536a(context, b);
                SoFileManager.m14528d(context);
                b.m14527a();
                FileProvider.m14587e(hzVar.m14598b());
                FileProvider.m14586f(hzVar.m14595b(b.m14527a()));
                return;
            }
            SoFileManager.m14528d(context);
            FileProvider.m14587e(hzVar.m14605a());
            FileProvider.m14587e(hzVar.m14600a(b.m14527a()));
        }
    }

    /* renamed from: a */
    private static void m14570a(SoInfoEntity imVar, SoInfoEntity imVar2, List<SoFileItem> list, List<SoFileItem> list2) {
        List<SoFileItem> d = imVar2.m14520d();
        List<SoFileItem> d2 = imVar.m14520d();
        HashSet hashSet = new HashSet();
        for (int i = 0; i < d.size(); i++) {
            SoFileItem ikVar = d.get(i);
            for (int i2 = 0; i2 < d2.size(); i2++) {
                if (d2.get(i2).m14540f().equals(ikVar.m14540f())) {
                    hashSet.add(ikVar.m14547b());
                }
            }
        }
        for (int i3 = 0; i3 < d.size(); i3++) {
            if (hashSet.contains(d.get(i3).m14547b())) {
                list.add(d.get(i3));
            } else {
                list2.add(d.get(i3));
            }
        }
    }

    /* renamed from: a */
    public final void m14572a(Context context) {
        try {
            if (this.f10161c != null) {
                try {
                    this.f10161c.close();
                } catch (IOException unused) {
                }
                if (!FileProvider.m14590c(this.f10159a.f10202d, this.f10160b.m14595b(this.f10159a.m14527a()))) {
                    FileProvider.m14586f(this.f10160b.m14595b(this.f10159a.m14527a()));
                    SoFileManager.m14528d(context);
                    return;
                }
                SoFileManager.m14531b(context, this.f10159a);
            }
        } catch (Throwable unused2) {
            FileProvider.m14587e(this.f10160b.m14605a());
            FileProvider.m14587e(this.f10160b.m14600a(this.f10159a.m14527a()));
        }
    }

    /* renamed from: b */
    public final void m14568b() {
        try {
            if (this.f10161c != null) {
                try {
                    this.f10161c.close();
                } catch (IOException unused) {
                }
            }
        } catch (Throwable unused2) {
        }
    }
}
