package com.ss.android.socialbase.downloader.downloader;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.SparseArray;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.f.d;
import java.lang.ref.WeakReference;

/* compiled from: AbsDownloadServiceHandler.java */
/* loaded from: classes.dex */
public abstract class a implements p {

    /* renamed from: d  reason: collision with root package name */
    private static final String f5859d = "a";

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<Service> f5860a;

    /* renamed from: b  reason: collision with root package name */
    protected final SparseArray<d> f5861b = new SparseArray<>();

    /* renamed from: c  reason: collision with root package name */
    protected volatile boolean f5862c = false;

    /* renamed from: ًًًًٌٍٍٍَُِِّّّْٜٖٕٟٜٕٜٔ٘ٙٙٛ٘ٗٛٞٛٛٝٔٚٛٚٙ  reason: not valid java name and contains not printable characters */
    private static int m5000(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-246431904);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٍَُُُُِِّْْْٕٕٕٕٕٝٗٔٛٓٔٗٗٙٔٞٓٔٝٛٗٞٓ  reason: not valid java name and contains not printable characters */
    private static String m5001(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 53967));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 52326));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 18142));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    protected void a(Context context, ServiceConnection serviceConnection) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public void a(Intent intent, int i2, int i3) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public void a(o oVar) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public void a(WeakReference weakReference) {
        this.f5860a = weakReference;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b() {
        String str = f5859d;
        d.k.a.d.a.e.a.b(str, m5001("튽찃䚭ﾊ튢찃䚎ﾚ튡찂䚷ﾑ튨찲䚿ﾌ튤챆䚮ﾚ튡찂䚷ﾑ튨찲䚿ﾌ튤찕䛰ﾌ튦찜䚻ￅ").intern() + this.f5861b.size());
        synchronized (this.f5861b) {
            SparseArray<d> clone = this.f5861b.clone();
            this.f5861b.clear();
            com.ss.android.socialbase.downloader.impls.a t = b.t();
            if (t != null) {
                for (int i2 = 0; i2 < clone.size(); i2++) {
                    d dVar = clone.get(clone.keyAt(i2));
                    if (dVar != null) {
                        t.a(dVar);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public void b(d dVar) {
    }

    public void c(d dVar) {
        if (dVar != null) {
            String str = f5859d;
            d.k.a.d.a.e.a.b(str, m5001("튿찃䚰ﾛ튋찉䚩ﾑ튣찉䚿ﾛ튛찇䚭ﾔ틯찖䚻ﾑ튫찏䚰ﾘ튛찇䚭ﾔ튼챈䚭ﾖ튵찃䛤").intern() + this.f5861b.size() + m5001("틯찂䚱ﾈ튡찊䚱ﾞ튫찲䚿ﾌ튤챈䚹ﾚ튻찢䚱ﾈ튡찊䚱ﾞ튫찯䚺ￗ틦챜").intern() + dVar.o());
            if (this.f5861b.get(dVar.o()) == null) {
                synchronized (this.f5861b) {
                    if (this.f5861b.get(dVar.o()) == null) {
                        this.f5861b.put(dVar.o(), dVar);
                    }
                }
            }
            String str2 = f5859d;
            d.k.a.d.a.e.a.b(str2, m5001("튮찀䚪ﾚ튽챆䚮ﾚ튡찂䚚ﾐ트찈䚲ﾐ튮찂䚊ﾞ튼찍䛾ﾏ튪찈䚺ﾖ튡찁䚊ﾞ튼찍䚭\uffd1튼찏䚤ﾚ틵").intern() + this.f5861b.size());
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public IBinder a(Intent intent) {
        d.k.a.d.a.e.a.b(f5859d, m5001("튠찈䚜ﾖ튡찂䛾ﾾ튭찕").intern());
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public void a(int i2, Notification notification) {
        if (this.f5862c) {
            WeakReference<Service> weakReference = this.f5860a;
            if (weakReference != null && weakReference.get() != null) {
                this.f5860a.get().startForeground(i2, notification);
            }
        } else if (d.k.a.d.a.e.a.a()) {
            d.k.a.d.a.e.a.b(f5859d, m5001("튼찒䚿ﾍ튻찠䚱ﾍ튪찁䚬ﾐ튺찈䚺\uffdf튭찓䚪\uffdf튼찃䚬ﾖ특찃䛾ﾖ튼챆䚰ﾐ튻챆䚿ﾓ튦찐䚻").intern());
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public void a(boolean z) {
        if (this.f5862c) {
            WeakReference<Service> weakReference = this.f5860a;
            if (weakReference != null && weakReference.get() != null) {
                this.f5860a.get().stopForeground(z);
            }
        } else if (d.k.a.d.a.e.a.a()) {
            d.k.a.d.a.e.a.b(f5859d, m5001("튼찒䚱ﾏ튉찉䚬ﾚ튨찔䚱ﾊ튡찂䛾ﾝ튺찒䛾ﾌ튪찔䚷ﾉ튪챆䚷ﾌ틯찈䚱ﾋ틯찇䚲ﾖ특찃").intern());
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public void c() {
        if (!this.f5862c) {
            if (d.k.a.d.a.e.a.a()) {
                d.k.a.d.a.e.a.b(f5859d, m5001("튼찒䚿ﾍ튻찵䚻ﾍ특찏䚽ﾚ").intern());
            }
            a(b.y(), (ServiceConnection) null);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public void a() {
        this.f5862c = false;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public void a(d dVar) {
        if (dVar != null) {
            if (!this.f5862c) {
                if (d.k.a.d.a.e.a.a()) {
                    d.k.a.d.a.e.a.b(f5859d, m5001("튻찔䚧ﾻ튠찑䚰ﾓ튠찇䚺\uffdf튭찓䚪\uffdf튼찃䚬ﾉ튦찅䚻\uffdf튦찕䛾ﾑ튠찒䛾ﾞ튣찏䚨ﾚ").intern());
                }
                c(dVar);
                a(b.y(), (ServiceConnection) null);
                return;
            }
            if (this.f5861b.get(dVar.o()) != null) {
                synchronized (this.f5861b) {
                    if (this.f5861b.get(dVar.o()) != null) {
                        this.f5861b.remove(dVar.o());
                    }
                }
            }
            com.ss.android.socialbase.downloader.impls.a t = b.t();
            if (t != null) {
                t.a(dVar);
            }
            b();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public void a(int i2) {
        d.k.a.d.a.e.a.a(i2);
    }
}
