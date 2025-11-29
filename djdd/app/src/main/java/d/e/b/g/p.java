package d.e.b.g;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import com.duoduo.dj.App;
import com.duoduo.util.n0;
import com.github.mjdev.libaums.e.e;
import com.github.mjdev.libaums.e.f;
import com.yalantis.ucrop.view.CropImageView;
import d.e.a.a.c;
import d.e.b.f.v;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* compiled from: USBMgr.java */
/* loaded from: classes.dex */
public class p {

    /* renamed from: f  reason: collision with root package name */
    private static final String f8037f = "USBMgr";

    /* renamed from: g  reason: collision with root package name */
    private static p f8038g = null;

    /* renamed from: h  reason: collision with root package name */
    private static final String f8039h = "com.android.example.USB_PERMISSION";

    /* renamed from: i  reason: collision with root package name */
    private static UsbManager f8040i = null;

    /* renamed from: j  reason: collision with root package name */
    private static final int f8041j = 8192;

    /* renamed from: a  reason: collision with root package name */
    private com.github.mjdev.libaums.c[] f8042a;

    /* renamed from: b  reason: collision with root package name */
    private com.github.mjdev.libaums.c f8043b;

    /* renamed from: c  reason: collision with root package name */
    private com.github.mjdev.libaums.e.b f8044c;

    /* renamed from: d  reason: collision with root package name */
    private BroadcastReceiver f8045d;

    /* renamed from: e  reason: collision with root package name */
    public float f8046e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: USBMgr.java */
    /* loaded from: classes.dex */
    public class a extends c.d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ b f8047e;

        a(b bVar) {
            this.f8047e = bVar;
        }

        @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
        public void a() {
            b bVar = this.f8047e;
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    /* compiled from: USBMgr.java */
    /* loaded from: classes.dex */
    public interface b {
        void a();
    }

    /* compiled from: USBMgr.java */
    /* loaded from: classes.dex */
    private class c extends BroadcastReceiver {
        private c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0062  */
        @Override // android.content.BroadcastReceiver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onReceive(android.content.Context r7, android.content.Intent r8) {
            /*
                r6 = this;
                java.lang.String r7 = r8.getAction()
                if (r7 != 0) goto L_0x0007
                return
            L_0x0007:
                int r0 = r7.hashCode()
                r1 = -2114103349(0xffffffff81fd57cb, float:-9.30635E-38)
                r2 = 2
                r3 = -1
                r4 = 0
                r5 = 1
                if (r0 == r1) goto L_0x0033
                r1 = -1608292967(0xffffffffa0236599, float:-1.3840253E-19)
                if (r0 == r1) goto L_0x0029
                r1 = 1609010426(0x5fe78cfa, float:3.3369971E19)
                if (r0 == r1) goto L_0x001f
                goto L_0x003d
            L_0x001f:
                java.lang.String r0 = "com.android.example.USB_PERMISSION"
                boolean r7 = r7.equals(r0)
                if (r7 == 0) goto L_0x003d
                r7 = 0
                goto L_0x003e
            L_0x0029:
                java.lang.String r0 = "android.hardware.usb.action.USB_DEVICE_DETACHED"
                boolean r7 = r7.equals(r0)
                if (r7 == 0) goto L_0x003d
                r7 = 2
                goto L_0x003e
            L_0x0033:
                java.lang.String r0 = "android.hardware.usb.action.USB_DEVICE_ATTACHED"
                boolean r7 = r7.equals(r0)
                if (r7 == 0) goto L_0x003d
                r7 = 1
                goto L_0x003e
            L_0x003d:
                r7 = -1
            L_0x003e:
                java.lang.String r0 = "device"
                if (r7 == 0) goto L_0x0062
                if (r7 == r5) goto L_0x0054
                if (r7 == r2) goto L_0x0047
                goto L_0x0081
            L_0x0047:
                i.b.a.c r7 = i.b.a.c.e()
                d.e.b.f.v r8 = new d.e.b.f.v
                r8.<init>(r3)
                r7.d(r8)
                goto L_0x0081
            L_0x0054:
                android.os.Parcelable r7 = r8.getParcelableExtra(r0)
                android.hardware.usb.UsbDevice r7 = (android.hardware.usb.UsbDevice) r7
                if (r7 == 0) goto L_0x0081
                d.e.b.g.p r7 = d.e.b.g.p.this
                d.e.b.g.p.a(r7, r4)
                goto L_0x0081
            L_0x0062:
                android.os.Parcelable r7 = r8.getParcelableExtra(r0)
                android.hardware.usb.UsbDevice r7 = (android.hardware.usb.UsbDevice) r7
                java.lang.String r0 = "permission"
                boolean r8 = r8.getBooleanExtra(r0, r4)
                java.lang.String r0 = "U盘读取失败"
                if (r8 == 0) goto L_0x007e
                if (r7 == 0) goto L_0x007a
                d.e.b.g.p r7 = d.e.b.g.p.this
                d.e.b.g.p.a(r7, r5)
                goto L_0x0081
            L_0x007a:
                com.duoduo.util.n0.a(r0)
                goto L_0x0081
            L_0x007e:
                com.duoduo.util.n0.a(r0)
            L_0x0081:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: d.e.b.g.p.c.onReceive(android.content.Context, android.content.Intent):void");
        }

        /* synthetic */ c(p pVar, a aVar) {
            this();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
    private p() {
        f8040i = (UsbManager) App.d().getSystemService("usb");
    }

    public static synchronized p d() {
        p pVar;
        synchronized (p.class) {
            if (f8038g == null) {
                f8038g = new p();
            }
            pVar = f8038g;
        }
        return pVar;
    }

    private e e() {
        List<com.github.mjdev.libaums.f.a> c2;
        com.github.mjdev.libaums.f.a aVar;
        com.github.mjdev.libaums.e.b b2;
        com.github.mjdev.libaums.c cVar = this.f8043b;
        if (cVar == null || (c2 = cVar.c()) == null || c2.size() <= 0 || (aVar = c2.get(0)) == null || (b2 = aVar.b()) == null) {
            return null;
        }
        return b2.d();
    }

    public static boolean f() {
        return f.b().a("Vip", "CopyUSB", 0) == 1;
    }

    public void b(Context context) {
        BroadcastReceiver broadcastReceiver = this.f8045d;
        if (broadcastReceiver != null) {
            context.unregisterReceiver(broadcastReceiver);
            this.f8045d = null;
        }
    }

    public boolean c() {
        return this.f8043b != null;
    }

    public void a(Context context) {
        if (this.f8045d == null) {
            this.f8045d = new c(this, null);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
        intentFilter.addAction(f8039h);
        context.registerReceiver(this.f8045d, intentFilter);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.duoduo.dj.App] */
    private void b(com.github.mjdev.libaums.c cVar) {
        if (f8040i != null) {
            f8040i.requestPermission(cVar.d(), PendingIntent.getBroadcast(App.d(), 0, new Intent(f8039h), 0));
        }
    }

    public float b() {
        com.github.mjdev.libaums.c cVar = this.f8043b;
        return cVar == null ? CropImageView.DEFAULT_ASPECT_RATIO : Math.round(((((((float) cVar.c().get(0).b().c()) * 1.0f) / 1024.0f) / 1024.0f) / 1024.0f) * 100.0f) / 100.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    public void a(boolean z) {
        com.github.mjdev.libaums.c[] cVarArr;
        this.f8042a = com.github.mjdev.libaums.c.a(App.d());
        for (com.github.mjdev.libaums.c cVar : this.f8042a) {
            this.f8043b = cVar;
            if (f8040i.hasPermission(cVar.d())) {
                a(cVar);
                n0.a("已授权，可以开始拷贝歌曲了");
                i.b.a.c.e().d(new v(0));
            } else if (!z) {
                b(cVar);
            } else {
                n0.a("U盘读取失败");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x016c A[Catch: IOException -> 0x0168, TRY_LEAVE, TryCatch #1 {IOException -> 0x0168, blocks: (B:44:0x0164, B:48:0x016c), top: B:56:0x0164 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0164 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(boolean r23, java.io.File r24, d.e.b.g.p.b r25) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.b.g.p.b(boolean, java.io.File, d.e.b.g.p$b):void");
    }

    private void a(com.github.mjdev.libaums.c cVar) {
        try {
            this.f8043b = cVar;
            cVar.e();
            this.f8044c = cVar.c().get(0).b();
            this.f8046e = Math.round(((((((float) this.f8044c.f()) * 1.0f) / 1024.0f) / 1024.0f) / 1024.0f) * 100.0f) / 100.0f;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a() {
        com.github.mjdev.libaums.c cVar = this.f8043b;
        if (cVar != null) {
            cVar.a();
            this.f8043b = null;
            n0.a("拷贝已结束,请从系统安全删除U盘");
            i.b.a.c.e().d(new v(-1));
        }
    }

    private void a(File file) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                a(file2);
            }
            file.delete();
        } else if (file.exists()) {
            file.delete();
        }
    }

    private void a(e eVar) {
        com.duoduo.util.v0.a.b(f8037f, "deleteUsbFile");
        if (eVar != null) {
            try {
                eVar.delete();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
    }

    private com.github.mjdev.libaums.c a(UsbDevice usbDevice) {
        com.github.mjdev.libaums.c[] cVarArr;
        for (com.github.mjdev.libaums.c cVar : this.f8042a) {
            if (usbDevice.equals(cVar.d())) {
                return cVar;
            }
        }
        return null;
    }

    public void a(boolean z, File file, b bVar) {
        b(z, file, bVar);
    }

    private static boolean a(File file, e eVar) {
        byte[] b2 = b(file);
        byte[] b3 = b(eVar);
        if (b2 == null || b3 == null || b2.length != b3.length) {
            return false;
        }
        for (int i2 = 0; i2 < b2.length; i2++) {
            if (b2[i2] != b3[i2]) {
                return false;
            }
        }
        return true;
    }

    private static byte[] a(InputStream inputStream, long j2) {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                if (j2 < 16384) {
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read <= 0) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                } else {
                    int i2 = 0;
                    while (true) {
                        int read2 = inputStream.read(bArr, i2, 8192 - i2);
                        if (read2 <= 0) {
                            break;
                        }
                        i2 += read2;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                    inputStream.skip((j2 - 8192) - i2);
                    int i3 = 0;
                    while (true) {
                        int read3 = inputStream.read(bArr, i3, 8192 - i3);
                        if (read3 <= 0) {
                            break;
                        }
                        i3 += read3;
                    }
                    byteArrayOutputStream.write(bArr, 0, i3);
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    inputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                return byteArray;
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                throw th;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
            try {
                inputStream.close();
            } catch (IOException e5) {
                e5.printStackTrace();
            }
            return null;
        }
    }

    private static byte[] b(File file) {
        try {
            return a(new FileInputStream(file), file.length());
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private static byte[] b(e eVar) {
        try {
            return a(new f(eVar), eVar.getLength());
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
