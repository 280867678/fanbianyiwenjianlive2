package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import com.autonavi.amap.mapcore.NativeConfigInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.amap.api.a.a.io */
/* loaded from: classes.dex */
public final class SoManagerCore {

    /* renamed from: a */
    private FileProvider f10214a;

    /* renamed from: c */
    private SoInfoEntity f10216c;

    /* renamed from: d */
    private SoFileCleaner f10217d;

    /* renamed from: e */
    private List<SoFileItem> f10218e = new ArrayList();

    /* renamed from: b */
    private IExecutor f10215b = new IExecutor();

    public SoManagerCore(Context context) {
        this.f10214a = new FileProvider(context);
        this.f10217d = new SoFileCleaner(this.f10215b, this.f10214a, context);
    }

    /* renamed from: a */
    public final void m14510a(final Context context, final SDKInfo glVar, String str, final boolean z, final boolean z2, String str2, String str3, boolean z3) {
        this.f10216c = SoFileManager.m14538a(context);
        final SoInfoEntity imVar = new SoInfoEntity(str, str2, str3, z2, z3);
        final SoInfoEntity b = SoFileManager.m14533b(context);
        this.f10215b.m14574a(new Runnable() { // from class: com.amap.api.a.a.io.1
            @Override // java.lang.Runnable
            public final void run() {
                if (!z) {
                    SoManagerCore.this.m14508a(context, glVar.m14913a());
                    return;
                }
                SoManagerCore.this.m14506a(context, glVar.m14913a(), z2);
                if (z2 && SoInfoEntity.m14526a(imVar)) {
                    SoManagerCore ioVar = SoManagerCore.this;
                    ioVar.m14512a(context, glVar, imVar, ioVar.f10216c, b);
                }
            }
        });
    }

    /* renamed from: a */
    public final void m14512a(Context context, SDKInfo glVar, SoInfoEntity imVar, SoInfoEntity imVar2, SoInfoEntity imVar3) {
        SoDownloadItem idVar = new SoDownloadItem(imVar, this.f10214a);
        if (imVar != null && SoInfoEntity.m14526a(imVar)) {
            if (imVar2 != null && SoInfoEntity.m14526a(imVar2)) {
                List<SoFileItem> d = imVar.m14520d();
                List<SoFileItem> d2 = imVar2.m14520d();
                if (d != null && d2 != null) {
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    for (int i = 0; i < d.size(); i++) {
                        SoFileItem ikVar = d.get(i);
                        for (int i2 = 0; i2 < d2.size(); i2++) {
                            SoFileItem ikVar2 = d2.get(i2);
                            if (ikVar2.m14553a().equals(imVar.m14527a()) && SoFileItem.m14551a(ikVar2, ikVar) && ikVar.f10190b && !ikVar2.f10190b) {
                                hashSet2.add(ikVar2.m14547b());
                                hashSet.add(ikVar2.m14540f());
                            }
                        }
                    }
                    Iterator it2 = hashSet2.iterator();
                    boolean z = false;
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        boolean z2 = z;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= d2.size()) {
                                z = z2;
                                break;
                            }
                            SoFileItem ikVar3 = d2.get(i3);
                            if (!hashSet.contains(ikVar3.m14540f())) {
                                z = false;
                                break;
                            }
                            if (ikVar3.m14547b().equals(str)) {
                                ikVar3.f10190b = true;
                                z2 = true;
                            }
                            i3++;
                        }
                    }
                    if (z) {
                        SoFileManager.m14536a(context, imVar2);
                    }
                }
            }
        }
        new SoDownloadThread(context, idVar, glVar, imVar, imVar2, imVar3, this.f10214a).m14559a();
    }

    /* renamed from: a */
    public final boolean m14511a(Context context, SDKInfo glVar, String str, boolean z) {
        if (glVar == null) {
            return false;
        }
        try {
            return m14495b(context, glVar, str, z);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static String m14497a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (!str.startsWith("lib")) {
            str = "lib" + str;
        }
        if (str.endsWith(".so")) {
            return str;
        }
        return str + ".so";
    }

    /* renamed from: a */
    private int m14507a(Context context, String str, SDKInfo glVar) {
        FileProvider hzVar;
        String str2;
        C2109gm.m14888a(context);
        String a = m14497a(str);
        if (this.f10214a == null || TextUtils.isEmpty(str)) {
            str2 = "";
        } else {
            str2 = hzVar.m14605a() + File.separator + FileProvider.m14604a(context, m14497a(str));
        }
        this.f10216c = SoFileManager.m14538a(context);
        SoFileItem a2 = this.f10216c.m14525a(a);
        if (a2 == null || !a2.m14539g()) {
            return 2;
        }
        if (a2 != null && a2.m14539g() && !m14493b(str2)) {
            return 6;
        }
        if (!m14493b(str2)) {
            return 2;
        }
        if (SoFileManager.m14532b(context, a2)) {
            return 10;
        }
        String a3 = FileProvider.m14604a(context, a);
        if (!a2.f10190b || !m14509a(context, a2, a3, glVar)) {
            return !m14509a(context, a2, a3, glVar) ? 6 : 2;
        }
        this.f10218e.add(a2);
        System.load(str2);
        try {
            m14513a();
            return 3;
        } catch (Throwable unused) {
            return 3;
        }
    }

    /* renamed from: a */
    public final void m14513a() {
        List<SoFileItem> list = this.f10218e;
        if (list != null && list.size() != 0 && SoManager.f10210a) {
            NativeConfigInfo.setConfigInfo(m14504a(SoManager.f10211b, this.f10218e, SoManager.f10212c));
        }
    }

    /* renamed from: a */
    private String m14504a(SDKInfo glVar, List<SoFileItem> list, List<String> list2) {
        JSONObject jSONObject = new JSONObject();
        String a = SoFileItem.m14548a(list);
        String a2 = m14496a(list2);
        String a3 = m14505a(glVar);
        try {
            jSONObject.put("ik", a);
            jSONObject.put("jk", a2);
            jSONObject.put("lk", a3);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: a */
    private static String m14505a(SDKInfo glVar) {
        if (glVar == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sn", glVar.m14913a());
            jSONObject.put("sv", glVar.m14909b());
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static String m14496a(List<String> list) {
        if (list == null || list.size() == 0) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : list) {
            if (!TextUtils.isEmpty(str)) {
                stringBuffer.append(str);
                stringBuffer.append(",");
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: b */
    private static boolean m14493b(String str) {
        File file = new File(str);
        return file.exists() && !file.isDirectory();
    }

    /* renamed from: a */
    private static List<SoFileItem> m14503a(SoInfoEntity imVar, String str) {
        if (imVar == null || imVar.m14520d() == null || TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        List<SoFileItem> d = imVar.m14520d();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < d.size(); i++) {
            SoFileItem ikVar = d.get(i);
            if (str.equals(ikVar.m14553a())) {
                arrayList.add(ikVar);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m14506a(Context context, String str, boolean z) {
        try {
            SoInfoEntity a = SoFileManager.m14538a(context);
            List<SoFileItem> a2 = m14503a(a, str);
            boolean z2 = false;
            for (int i = 0; i < a2.size(); i++) {
                SoFileItem ikVar = a2.get(i);
                if (ikVar.f10190b != z) {
                    ikVar.f10190b = z;
                    z2 = true;
                }
            }
            if (z2) {
                SoFileManager.m14536a(context, a);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public final void m14508a(Context context, String str) {
        List<SoFileItem> a = m14503a(SoFileManager.m14538a(context), str);
        for (int i = 0; i < a.size(); i++) {
            SoFileManager.m14537a(context, a.get(i));
        }
    }

    /* renamed from: b */
    private boolean m14495b(final Context context, final SDKInfo glVar, final String str, boolean z) {
        try {
            C2109gm.m14888a(context);
            int a = m14507a(context, str, glVar);
            if (this.f10215b != null) {
                this.f10215b.m14575a();
            }
            if ((a & 4) > 0) {
                this.f10215b.m14574a(new Runnable() { // from class: com.amap.api.a.a.io.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context2 = context;
                        if (context2 != null) {
                            SoFileManager.m14529c(context2);
                        }
                        FileProvider.m14587e(SoManagerCore.this.f10214a.m14605a());
                    }
                });
            }
            if ((a & 8) > 0) {
                this.f10215b.m14574a(new Runnable() { // from class: com.amap.api.a.a.io.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        SoManagerCore ioVar = SoManagerCore.this;
                        String a2 = SoManagerCore.m14497a(str);
                        SoManagerCore.this.f10216c = SoFileManager.m14538a(context);
                        SoFileItem a3 = SoManagerCore.this.f10216c.m14525a(a2);
                        if (a3 != null && a3.m14539g()) {
                            String b = a3.m14547b();
                            ArrayList arrayList = new ArrayList();
                            ArrayList<SoFileItem> arrayList2 = new ArrayList();
                            for (SoFileItem ikVar : SoManagerCore.this.f10216c.m14520d()) {
                                if (ikVar.m14547b().equals(b)) {
                                    FileProvider.m14586f(SoManagerCore.this.f10214a.m14605a() + File.separator + FileProvider.m14604a(context, a2));
                                } else {
                                    arrayList.add(ikVar);
                                }
                            }
                            SoManagerCore.this.f10216c.f10205g = arrayList;
                            SoFileManager.m14536a(context, SoManagerCore.this.f10216c);
                            for (SoFileItem ikVar2 : arrayList2) {
                                SoFileManager.m14537a(context, ikVar2);
                            }
                        }
                    }
                });
            }
            if ((a & 2) > 0) {
                this.f10215b.m14574a(new Runnable() { // from class: com.amap.api.a.a.io.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        SoInfoEntity b = SoFileManager.m14533b(context);
                        if (glVar.m14913a().equals(b.m14527a())) {
                            if (!SoManagerCore.m14501a(SoManagerCore.this, context, b, glVar)) {
                                SoManagerCore.this.f10217d.m14556a(glVar.m14913a());
                                return;
                            }
                            if (!SoManagerCore.m14499a(SoManagerCore.this, SoFileManager.m14538a(context), b)) {
                                SoManagerCore.this.f10217d.m14556a(b.m14527a());
                            } else {
                                SoDownloadItem.m14571a(context, SoManagerCore.this.f10214a);
                            }
                        }
                    }
                });
            }
            if ((a & 1) > 0) {
                return true;
            }
        } catch (Throwable unused) {
        }
        try {
            System.loadLibrary(str);
            return !z;
        } catch (Throwable unused2) {
            return false;
        }
    }

    /* renamed from: a */
    private boolean m14509a(Context context, SoFileItem ikVar, String str, SDKInfo glVar) {
        boolean z;
        boolean z2;
        if (ikVar == null) {
            z = false;
        } else {
            z = !TextUtils.isEmpty(ikVar.m14545c()) && !TextUtils.isEmpty(ikVar.m14543d());
        }
        if (!z) {
            z2 = false;
        } else if (!glVar.m14913a().equals(ikVar.m14545c()) || !glVar.m14909b().equals(ikVar.m14543d()) || VersionUtil.m14560a(glVar.m14909b(), ikVar.m14541e()) >= 0) {
            z2 = false;
        } else {
            z2 = !SoFileManager.m14532b(context, ikVar);
        }
        if (z2) {
            if (FileProvider.m14590c(ikVar.f10189a, this.f10214a.m14605a() + File.separator + str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    static /* synthetic */ boolean m14501a(SoManagerCore ioVar, Context context, SoInfoEntity imVar, SDKInfo glVar) {
        if (imVar == null || TextUtils.isEmpty(imVar.m14527a()) || TextUtils.isEmpty(imVar.m14523b()) || !glVar.m14913a().equals(imVar.m14527a()) || !glVar.m14909b().equals(imVar.m14523b()) || VersionUtil.m14560a(glVar.m14909b(), imVar.m14521c()) >= 0 || imVar.m14520d() == null) {
            return false;
        }
        for (SoFileItem ikVar : imVar.m14520d()) {
            if (SoFileManager.m14532b(context, ikVar)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    static /* synthetic */ boolean m14499a(SoManagerCore ioVar, SoInfoEntity imVar, SoInfoEntity imVar2) {
        if (imVar2 == null || TextUtils.isEmpty(imVar2.m14521c())) {
            return false;
        }
        return imVar == null || TextUtils.isEmpty(imVar.m14521c()) || VersionUtil.m14560a(imVar.m14521c(), imVar2.m14521c()) <= 0;
    }
}
