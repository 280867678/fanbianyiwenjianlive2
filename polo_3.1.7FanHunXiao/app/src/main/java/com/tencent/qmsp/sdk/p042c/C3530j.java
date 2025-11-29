package com.tencent.qmsp.sdk.p042c;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.header.internal.MaterialProgressDrawable;
import com.tencent.beacon.pack.JceStruct;
import com.tencent.qmsp.sdk.app.C3488b;
import com.tencent.qmsp.sdk.p040a.C3481c;
import com.tencent.qmsp.sdk.p040a.C3484f;
import com.tencent.qmsp.sdk.p040a.C3487g;
import com.tencent.qmsp.sdk.p042c.C3508a;
import com.tencent.qmsp.sdk.p042c.C3513e;
import com.tencent.qmsp.sdk.p042c.C3528i;
import com.tencent.qmsp.sdk.p043d.AbstractC3551d;
import com.tencent.qmsp.sdk.p043d.C3546b;
import com.tencent.qmsp.sdk.p043d.C3554e;
import com.tencent.qmsp.sdk.p045f.C3566d;
import com.tencent.qmsp.sdk.p045f.C3569g;
import com.tencent.qmsp.sdk.p045f.C3573k;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.json.JSONObject;
import p067e.p452u.p467d.p468a.p469a.AbstractC6080a;

/* renamed from: com.tencent.qmsp.sdk.c.j */
/* loaded from: classes2.dex */
public class C3530j {

    /* renamed from: i */
    public static final byte[][] f10519i = {new byte[]{44, 116}, new byte[]{49, 105, -93, 69}, new byte[]{35, 124, -78, 71}, new byte[]{MaterialProgressDrawable.CIRCLE_DIAMETER, Byte.MAX_VALUE, -73, 69}, new byte[]{51, 117, -95}, new byte[]{20, 65, -125, 82, PublicSuffixDatabase.EXCEPTION_MARKER, 47, 114, -2, 49, 62, -126, 125, -96, 80}, new byte[]{20, 125, -96, 80, 29, JceStruct.STRUCT_END}};

    /* renamed from: j */
    public static C3530j f10520j;

    /* renamed from: d */
    public C3513e f10524d;

    /* renamed from: f */
    public boolean f10526f = false;

    /* renamed from: g */
    public boolean f10527g = false;

    /* renamed from: h */
    public CopyOnWriteArrayList<AbstractC3535e> f10528h = new CopyOnWriteArrayList<>();

    /* renamed from: b */
    public CopyOnWriteArrayList<C3536f> f10522b = new CopyOnWriteArrayList<>();

    /* renamed from: c */
    public C3528i f10523c = new C3528i();

    /* renamed from: a */
    public ConcurrentHashMap<Integer, C3536f> f10521a = new ConcurrentHashMap<>();

    /* renamed from: e */
    public Handler f10525e = new HandlerC3537g(C3488b.m12362e().m12364c());

    /* renamed from: com.tencent.qmsp.sdk.c.j$a */
    /* loaded from: classes2.dex */
    public class C3531a implements C3513e.AbstractC3516c {
        public C3531a() {
        }

        @Override // com.tencent.qmsp.sdk.p042c.C3513e.AbstractC3516c
        /* renamed from: a */
        public void mo12213a(List<Pair<Integer, Integer>> list) {
            Message obtainMessage = C3530j.this.f10525e.obtainMessage(2);
            obtainMessage.obj = list;
            C3530j.this.f10525e.sendMessage(obtainMessage);
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.c.j$b */
    /* loaded from: classes2.dex */
    public final class C3532b implements C3508a.AbstractC3509a {

        /* renamed from: a */
        public C3536f f10530a;

        public C3532b(C3530j jVar) {
        }

        @Override // com.tencent.qmsp.sdk.p042c.C3508a.AbstractC3509a
        /* renamed from: a */
        public void mo12212a() {
            this.f10530a.f10536d = 26;
        }

        @Override // com.tencent.qmsp.sdk.p042c.C3508a.AbstractC3509a
        public void run() {
            int i;
            C3536f fVar;
            String str = this.f10530a.f10540h;
            if (str == null || str.contains("..")) {
                fVar = this.f10530a;
                i = 15;
            } else {
                File file = new File(this.f10530a.f10540h);
                if (!file.exists()) {
                    fVar = this.f10530a;
                    i = 12;
                } else {
                    this.f10530a.f10541i = new C3544n();
                    int i2 = this.f10530a.f10534b;
                    if (!(i2 == 2 || i2 == 1) || C3554e.m12138b(file, null)) {
                        Object[] objArr = new Object[1];
                        C3536f fVar2 = this.f10530a;
                        fVar2.f10536d = C3517f.m12295a(2L, fVar2.f10534b, fVar2.f10533a, 0L, fVar2.f10540h, null, null, objArr);
                        if (objArr[0] != null && (objArr[0] instanceof Integer)) {
                            this.f10530a.f10538f = ((Integer) objArr[0]).intValue();
                            return;
                        }
                        return;
                    }
                    this.f10530a.f10536d = 10;
                    return;
                }
            }
            fVar.f10536d = i;
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.c.j$c */
    /* loaded from: classes2.dex */
    public class C3533c extends C3539i {
        public C3533c() {
            super(C3530j.this, null);
        }

        @Override // com.tencent.qmsp.sdk.p042c.C3530j.C3539i
        /* renamed from: a */
        public void mo12209a() {
            if (this.f10544a) {
                C3530j.this.f10523c.m12268a();
            }
        }

        @Override // com.tencent.qmsp.sdk.p042c.C3530j.C3539i
        /* renamed from: a */
        public void mo12208a(String str, String str2, int i, int i2, int i3, int i4) {
            C3569g.m12123a("Qp.QLM", 1, String.format("visitQSecSFUItem libPath = %s libVer = %s libId = %d", str, str2, Integer.valueOf(i)));
            if (!TextUtils.isEmpty(str2)) {
                if (i4 == 1 || i4 == 2) {
                    C3528i.C3529a a = C3530j.this.f10523c.m12267a(i);
                    if (a != null) {
                        C3530j.this.f10523c.m12265a(a.f10514a, false);
                    } else {
                        a = new C3528i.C3529a();
                    }
                    a.f10514a = i;
                    a.f10515b = i2;
                    a.f10516c = i3;
                    a.f10518e = str;
                    a.f10517d = str2;
                    C3530j.this.f10523c.m12264a(a, false);
                    this.f10544a = true;
                    C3569g.m12123a("Qp.QLM", 1, String.format("visitQSecSFUItem libId = %d", Integer.valueOf(i)));
                    if (i4 == 1 && C3530j.this.f10524d.m12320a(i) == 1) {
                        C3536f fVar = (C3536f) C3530j.this.f10521a.get(Integer.valueOf(i));
                        if (fVar != null) {
                            C3530j.this.m12244a(fVar, str2, str);
                            if (fVar.f10536d != 0) {
                                C3530j.this.f10521a.remove(Integer.valueOf(fVar.f10533a));
                                return;
                            }
                            return;
                        }
                        C3530j.this.m12228c(C3530j.this.m12247a(a));
                        return;
                    }
                    return;
                }
                C3569g.m12123a("Qp.QLM", 1, String.format("Invalid mode: %d", Integer.valueOf(i4)));
            }
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.c.j$d */
    /* loaded from: classes2.dex */
    public class RunnableC3534d implements Runnable {
        public RunnableC3534d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3530j.this.m12215i();
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.c.j$e */
    /* loaded from: classes2.dex */
    public interface AbstractC3535e {
        /* renamed from: a */
        void mo12211a(int i, int i2);
    }

    /* renamed from: com.tencent.qmsp.sdk.c.j$f */
    /* loaded from: classes2.dex */
    public static class C3536f {

        /* renamed from: a */
        public int f10533a;

        /* renamed from: b */
        public int f10534b;

        /* renamed from: c */
        public int f10535c;

        /* renamed from: d */
        public int f10536d;

        /* renamed from: e */
        public int f10537e;

        /* renamed from: f */
        public int f10538f;

        /* renamed from: g */
        public String f10539g;

        /* renamed from: h */
        public String f10540h;

        /* renamed from: i */
        public C3544n f10541i;

        public C3536f() {
            this.f10536d = -1;
            this.f10539g = "";
            this.f10540h = "";
        }

        public /* synthetic */ C3536f(C3531a aVar) {
            this();
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.c.j$g */
    /* loaded from: classes2.dex */
    public class HandlerC3537g extends Handler {
        public HandlerC3537g(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object obj;
            int i = message.what;
            if (i == 1) {
                C3530j.this.m12218g();
            } else if (i == 2) {
                Object obj2 = message.obj;
                if (obj2 != null) {
                    C3530j.this.m12231b((List) obj2);
                }
            } else if (i == 3) {
                C3530j.this.m12216h();
            } else if (i == 4) {
                C3530j.this.m12215i();
            } else if (i == 5 && (obj = message.obj) != null) {
                C3530j.this.m12229c((AbstractC3535e) obj);
            }
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.c.j$h */
    /* loaded from: classes2.dex */
    public static class C3538h {

        /* renamed from: a */
        public C3539i f10543a;

        public C3538h(C3539i iVar) {
            this.f10543a = iVar;
        }

        /* renamed from: a */
        public void m12210a(int i) {
            C3539i iVar;
            C3569g.m12123a("Qp.QLM", 1, String.format("QSecSFUReader read, bid = %d ", Integer.valueOf(i)));
            try {
                try {
                    List<AbstractC3551d.C3553b> a = new C3546b().m12194a(1L);
                    if (a != null) {
                        C3569g.m12123a("Qp.QLM", 1, String.format("QSecSFUReader read updateSections count = %d ", Integer.valueOf(a.size())));
                        for (AbstractC3551d.C3553b bVar : a) {
                            if (bVar.f10594b == i && bVar.f10607o != null) {
                                for (AbstractC3551d.C3552a aVar : bVar.f10607o) {
                                    if (!TextUtils.isEmpty(aVar.f10591i)) {
                                        String str = aVar.f10588f;
                                        if (!TextUtils.isEmpty(aVar.f10589g)) {
                                            str = aVar.f10589g;
                                        }
                                        if (str != null) {
                                            C3569g.m12123a("Qp.QLM", 1, String.format("ExtraInfo: %s path: %s", aVar.f10591i, str));
                                            JSONObject jSONObject = new JSONObject(aVar.f10591i);
                                            int i2 = jSONObject.getInt(C3530j.m12235b(0));
                                            int i3 = jSONObject.getInt(C3530j.m12235b(1));
                                            int i4 = jSONObject.getInt(C3530j.m12235b(2));
                                            int i5 = jSONObject.getInt(C3530j.m12235b(3));
                                            String string = jSONObject.getString(C3530j.m12235b(4));
                                            if (this.f10543a != null) {
                                                this.f10543a.mo12208a(str, string, i2, i3, i4, i5);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    iVar = this.f10543a;
                    if (iVar == null) {
                        return;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    iVar = this.f10543a;
                    if (iVar == null) {
                        return;
                    }
                }
                iVar.mo12209a();
            } catch (Throwable th) {
                C3539i iVar2 = this.f10543a;
                if (iVar2 != null) {
                    iVar2.mo12209a();
                }
                throw th;
            }
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.c.j$i */
    /* loaded from: classes2.dex */
    public class C3539i {

        /* renamed from: a */
        public boolean f10544a;

        public C3539i() {
            this.f10544a = false;
        }

        public /* synthetic */ C3539i(C3530j jVar, C3531a aVar) {
            this();
        }

        /* renamed from: a */
        public void mo12209a() {
            if (this.f10544a) {
                C3530j.this.f10523c.m12268a();
            }
        }

        /* renamed from: a */
        public void mo12208a(String str, String str2, int i, int i2, int i3, int i4) {
            C3569g.m12123a("Qp.QLM", 1, String.format("visitQSecSFUItem libPath = %s libVer = %s libId = %d", str, str2, Integer.valueOf(i)));
            if (!TextUtils.isEmpty(str2)) {
                C3528i.C3529a a = C3530j.this.f10523c.m12267a(i);
                if (a == null || !str.equals(a.f10518e) || !str2.equals(a.f10517d) || i2 != a.f10515b || i3 != a.f10516c) {
                    if (a == null) {
                        a = new C3528i.C3529a();
                    } else {
                        C3530j.this.f10523c.m12265a(i, false);
                        C3569g.m12123a("Qp.QLM", 1, String.format("Database info mismatch for lib: %d", Integer.valueOf(i)));
                    }
                    a.f10514a = i;
                    a.f10515b = i2;
                    a.f10516c = i3;
                    a.f10518e = str;
                    a.f10517d = str2;
                    C3569g.m12123a("Qp.QLM", 1, String.format("Add lost lib: %d,%d,%d,%s", Integer.valueOf(a.f10514a), Integer.valueOf(a.f10515b), Integer.valueOf(a.f10516c), a.f10518e));
                    C3530j.this.f10523c.m12264a(a, false);
                    this.f10544a = true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C3536f m12247a(C3528i.C3529a aVar) {
        C3536f fVar = new C3536f(null);
        fVar.f10533a = aVar.f10514a;
        fVar.f10534b = aVar.f10515b;
        fVar.f10535c = aVar.f10516c;
        fVar.f10540h = aVar.f10518e;
        fVar.f10539g = aVar.f10517d;
        fVar.f10537e = 4;
        return fVar;
    }

    /* renamed from: a */
    private void m12250a(int i, int i2) {
        Iterator<AbstractC3535e> it = this.f10528h.iterator();
        while (it.hasNext()) {
            C3569g.m12123a("Qp.QLM", 1, String.format("Notify listener [%d:%d]", Integer.valueOf(i), Integer.valueOf(i2)));
            it.next().mo12211a(i, i2);
        }
    }

    /* renamed from: a */
    private void m12245a(C3536f fVar) {
        this.f10522b.add(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12244a(C3536f fVar, String str, String str2) {
        m12222e(fVar);
        if (fVar.f10537e == 4) {
            String str3 = fVar.f10540h;
            if (str3 != null && !str3.equals(str2)) {
                C3566d.m12127a(fVar.f10540h, false);
                fVar.f10540h = str2;
            }
            String str4 = fVar.f10539g;
            if (str4 != null && !str4.equals(str)) {
                fVar.f10539g = str;
            }
            fVar.f10538f = 0;
            m12225d(fVar);
            m12245a(fVar);
        }
    }

    /* renamed from: a */
    private void m12237a(List<C3528i.C3529a> list) {
        for (C3528i.C3529a aVar : list) {
            this.f10523c.m12265a(aVar.f10514a, false);
            String str = aVar.f10518e;
            if (str != null) {
                C3566d.m12127a(str, false);
            }
        }
        this.f10523c.m12268a();
    }

    /* renamed from: b */
    public static String m12235b(int i) {
        return C3573k.m12111a(f10519i[i]);
    }

    /* renamed from: b */
    private void m12233b(C3536f fVar) {
        try {
            C3487g gVar = new C3487g();
            gVar.m12372a(fVar.f10533a).m12371a(fVar.f10539g).m12372a(fVar.f10536d);
            C3484f.m12376a(gVar.toString(), 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m12231b(List<Pair<Integer, Integer>> list) {
        if (list != null && this.f10526f) {
            LinkedList linkedList = new LinkedList();
            for (Pair<Integer, Integer> pair : list) {
                C3569g.m12123a("Qp.QLM", 1, String.format("cb changed: id(%d), cb(%d)", pair.first, pair.second));
                C3536f fVar = this.f10521a.get(pair.first);
                if (fVar == null) {
                    C3528i.C3529a a = this.f10523c.m12267a(((Integer) pair.first).intValue());
                    if (a != null) {
                        if (((Integer) pair.second).intValue() == 1) {
                            m12228c(m12247a(a));
                        } else if (((Integer) pair.second).intValue() == 2) {
                            linkedList.add(a);
                        }
                    }
                } else if (((Integer) pair.second).intValue() == 1) {
                    if (fVar.f10537e == 4) {
                        m12225d(fVar);
                        if (fVar.f10536d != 0) {
                            this.f10521a.remove(Integer.valueOf(fVar.f10533a));
                        }
                        m12245a(fVar);
                    }
                } else if (((Integer) pair.second).intValue() == 2 && fVar.f10537e == 4) {
                    this.f10521a.remove(pair.first);
                    C3528i.C3529a a2 = this.f10523c.m12267a(((Integer) pair.first).intValue());
                    if (a2 != null) {
                        linkedList.add(a2);
                    }
                }
            }
            if (!linkedList.isEmpty()) {
                m12237a(linkedList);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m12229c(AbstractC3535e eVar) {
        for (Map.Entry<Integer, C3536f> entry : this.f10521a.entrySet()) {
            if (entry.getValue().f10537e == 1) {
                C3569g.m12123a("Qp.QLM", 1, String.format("Notify listener [%d:%d]", 1, entry.getKey()));
                eVar.mo12211a(1, entry.getKey().intValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m12228c(C3536f fVar) {
        m12225d(fVar);
        if (fVar.f10536d == 0) {
            this.f10521a.put(Integer.valueOf(fVar.f10533a), fVar);
            m12250a(1, fVar.f10533a);
        }
        m12245a(fVar);
    }

    /* renamed from: d */
    private void m12226d() {
        C3569g.m12123a("Qp.QLM", 1, "addLostUpgradeLibs");
        new C3538h(new C3539i(this, null)).m12210a(1);
    }

    /* renamed from: d */
    private void m12225d(C3536f fVar) {
        fVar.f10537e = 2;
        C3532b bVar = new C3532b(this);
        bVar.f10530a = fVar;
        int i = 1;
        new C3508a(String.format("Lib%d_%s", Integer.valueOf(fVar.f10533a), fVar.f10539g), 43200000L).m12324a(bVar);
        Object[] objArr = new Object[3];
        String str = fVar.f10540h;
        if (str == null) {
            str = "null";
        }
        objArr[0] = str;
        objArr[1] = C3481c.m12388a(fVar.f10538f);
        objArr[2] = Integer.valueOf(fVar.f10536d);
        C3569g.m12123a("Qp.QLM", 1, String.format("load: %s ver: %s error: %08X", objArr));
        if (fVar.f10536d != 0) {
            i = 4;
        }
        fVar.f10537e = i;
    }

    /* renamed from: e */
    public static C3530j m12223e() {
        if (f10520j == null) {
            synchronized (C3530j.class) {
                if (f10520j == null) {
                    f10520j = new C3530j();
                }
            }
        }
        return f10520j;
    }

    /* renamed from: e */
    private void m12222e(C3536f fVar) {
        C3569g.m12123a("Qp.QLM", 1, String.format("Prepare to unload: %d,%d,%d,%d,%s,%s", Integer.valueOf(fVar.f10533a), Integer.valueOf(fVar.f10534b), Integer.valueOf(fVar.f10535c), Integer.valueOf(fVar.f10537e), fVar.f10539g, fVar.f10540h));
        if ((fVar.f10535c & 1) != 0 && fVar.f10537e == 1) {
            fVar.f10537e = 3;
            fVar.f10541i.m12197c();
            int a = C3517f.m12295a(3L, fVar.f10533a, 0L, 0L, null, null, null, null);
            C3569g.m12123a("Qp.QLM", 1, String.format("Unload ret: %d", Integer.valueOf(a)));
            if (a == 0) {
                fVar.f10537e = 4;
                m12250a(2, fVar.f10533a);
                return;
            }
            fVar.f10537e = 5;
            fVar.f10536d = a;
        }
    }

    /* renamed from: f */
    private void m12220f() {
        List<C3528i.C3529a> b = this.f10523c.m12258b();
        if (!(b == null || b.isEmpty())) {
            LinkedList linkedList = new LinkedList();
            for (C3528i.C3529a aVar : b) {
                int a = this.f10524d.m12320a(aVar.f10514a);
                Object[] objArr = new Object[6];
                objArr[0] = Integer.valueOf(aVar.f10514a);
                objArr[1] = Integer.valueOf(aVar.f10515b);
                objArr[2] = Integer.valueOf(aVar.f10516c);
                objArr[3] = aVar.f10517d;
                String str = aVar.f10518e;
                if (str == null) {
                    str = "null";
                }
                objArr[4] = str;
                objArr[5] = Integer.valueOf(a);
                C3569g.m12123a("Qp.QLM", 1, String.format("%d,%d,%d,%s,%s,%d", objArr));
                if (!(a == 0 || -1 == a)) {
                    if (2 == a) {
                        linkedList.add(aVar);
                    } else if (1 == a) {
                        C3536f a2 = m12247a(aVar);
                        m12228c(a2);
                        m12245a(a2);
                    }
                    if (!linkedList.isEmpty()) {
                        m12237a(linkedList);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m12218g() {
        if (!this.f10526f) {
            this.f10527g = true;
            return;
        }
        this.f10527g = false;
        new C3538h(new C3533c()).m12210a(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m12216h() {
        C3569g.m12123a("Qp.QLM", 1, "onLoadLocalLibs");
        if (!this.f10526f) {
            this.f10526f = true;
            m12226d();
            m12220f();
            if (this.f10527g) {
                m12236b();
            }
            m12214j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m12215i() {
        Context context;
        long j;
        Exception e;
        String uid;
        String uid2;
        context = AbstractC6080a.getContext();
        SharedPreferences sharedPreferences = context.getSharedPreferences(m12235b(6), 0);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        try {
            Iterator<C3536f> it = this.f10522b.iterator();
            j = 28800000;
            while (it.hasNext()) {
                try {
                    C3536f next = it.next();
                    String str = next.f10539g;
                    if (next.f10538f != 0) {
                        str = C3481c.m12388a(next.f10538f);
                    }
                    uid = AbstractC6080a.getUid();
                    String format = String.format("Lib%d_%s_%s", Integer.valueOf(next.f10533a), uid, str);
                    uid2 = AbstractC6080a.getUid();
                    String format2 = String.format("Lib%d_%s_%s_lpt", Integer.valueOf(next.f10533a), uid2, str);
                    int i = sharedPreferences.getInt(format, -1);
                    long currentTimeMillis = System.currentTimeMillis() - sharedPreferences.getLong(format2, 0L);
                    if (currentTimeMillis >= 28800000 || next.f10536d != i) {
                        C3569g.m12123a("Qp.QLM", 1, String.format("Rp: %d,%d,%s", Integer.valueOf(next.f10533a), Integer.valueOf(next.f10536d), str));
                        edit.putInt(format, next.f10536d);
                        edit.putLong(format2, System.currentTimeMillis());
                        m12233b(next);
                        this.f10522b.remove(next);
                    } else {
                        C3569g.m12123a("Qp.QLM", 1, String.format("Ignore rp for: %d,%08X,%s", Integer.valueOf(next.f10533a), Integer.valueOf(next.f10536d), str));
                        long j2 = 28800000 - currentTimeMillis;
                        if (j > j2) {
                            j = j2;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    edit.commit();
                    C3569g.m12123a("Qp.QLM", 1, "next rp interval: " + j);
                    C3517f.m12275i().m12285c().postDelayed(new RunnableC3534d(), j);
                }
            }
        } catch (Exception e3) {
            e = e3;
            j = 28800000;
        }
        edit.commit();
        C3569g.m12123a("Qp.QLM", 1, "next rp interval: " + j);
        C3517f.m12275i().m12285c().postDelayed(new RunnableC3534d(), j);
    }

    /* renamed from: j */
    private void m12214j() {
        Handler handler = this.f10525e;
        handler.sendMessage(handler.obtainMessage(4));
    }

    /* renamed from: a */
    public int m12249a(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        int i4;
        C3536f fVar = this.f10521a.get(Integer.valueOf(i));
        if (fVar == null) {
            i4 = this.f10523c.m12267a(i) == null ? 4 : 17;
        } else if (i2 != 0 && i2 != fVar.f10538f) {
            i4 = 32;
        } else if (fVar.f10533a != i) {
            i4 = 5;
        } else {
            int a = this.f10524d.m12320a(i);
            if (1 != a && a != -1) {
                i4 = 6;
            } else if (fVar.f10537e == 1 && fVar.f10541i.m12199a()) {
                i4 = C3517f.m12295a(4L, fVar.f10533a, i2, i3, null, null, objArr, objArr2);
                fVar.f10541i.m12198b();
            } else {
                i4 = 7;
            }
        }
        C3569g.m12123a("Qp.QLM", 1, String.format("dispatch to id: %d, cmd: %d, err: %d", Integer.valueOf(i), Integer.valueOf(i3), Integer.valueOf(i4)));
        return i4;
    }

    /* renamed from: a */
    public void m12252a() {
        try {
            if (this.f10521a != null) {
                for (Map.Entry<Integer, C3536f> entry : this.f10521a.entrySet()) {
                    entry.getValue().f10535c = 1;
                    m12222e(entry.getValue());
                }
            }
            if (f10520j != null) {
                f10520j = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m12248a(C3513e eVar) {
        this.f10524d = eVar;
        this.f10524d.m12315a(new C3531a());
    }

    /* renamed from: a */
    public void m12246a(AbstractC3535e eVar) {
        this.f10528h.add(eVar);
        Handler handler = this.f10525e;
        handler.sendMessage(handler.obtainMessage(5, eVar));
    }

    /* renamed from: b */
    public void m12236b() {
        Handler handler = this.f10525e;
        handler.sendMessage(handler.obtainMessage(1));
    }

    /* renamed from: b */
    public void m12234b(AbstractC3535e eVar) {
        this.f10528h.remove(eVar);
    }

    /* renamed from: c */
    public void m12230c() {
        C3569g.m12123a("Qp.QLM", 1, String.format("OnEveryLogin mHasLoadLocal = %b", Boolean.valueOf(this.f10526f)));
        if (!this.f10526f) {
            Handler handler = this.f10525e;
            handler.sendMessage(handler.obtainMessage(3));
        }
    }
}
