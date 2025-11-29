package com.yanzhenjie.permission.bridge;

import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.bridge.b;
import java.util.concurrent.BlockingQueue;

/* compiled from: RequestExecutor.java */
/* loaded from: classes.dex */
final class c extends Thread implements b.a {

    /* renamed from: a  reason: collision with root package name */
    private final BlockingQueue<a> f6124a;

    /* renamed from: b  reason: collision with root package name */
    private a f6125b;

    /* renamed from: c  reason: collision with root package name */
    private b f6126c;

    public c(BlockingQueue<a> blockingQueue) {
        this.f6124a = blockingQueue;
    }

    private void b() {
        switch (this.f6125b.d()) {
            case 1:
                BridgeActivity.b(this.f6125b.c());
                return;
            case 2:
                BridgeActivity.a(this.f6125b.c(), this.f6125b.b());
                return;
            case 3:
                BridgeActivity.c(this.f6125b.c());
                return;
            case 4:
                BridgeActivity.f(this.f6125b.c());
                return;
            case 5:
                BridgeActivity.a(this.f6125b.c());
                return;
            case 6:
                BridgeActivity.e(this.f6125b.c());
                return;
            case 7:
                BridgeActivity.d(this.f6125b.c());
                return;
            case 8:
                BridgeActivity.g(this.f6125b.c());
                return;
            default:
                return;
        }
    }

    /* renamed from: ًًٌٌٌٌٌٍَََُُُُِّّْْٟٟٟٟٟٜٜٗٞٙٚٙٞٗٙ٘ٛٞٙٗ  reason: not valid java name and contains not printable characters */
    private static String m5380(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49989));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 39873));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 26212));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌَُّّّْْٟٟٜٜٜٟٕٕٟٕٞ٘ٚٝٝٓٞٚٗٞٞٚٔٓٗ٘ٛٗ  reason: not valid java name and contains not printable characters */
    private static int m5381(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1156494366;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.bridge.b.a
    public void a() {
        synchronized (this) {
            this.f6126c.b();
            this.f6125b.a().a();
            notify();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        while (true) {
            synchronized (this) {
                try {
                    try {
                        this.f6125b = this.f6124a.take();
                        this.f6126c = new b(this.f6125b.c().f(), this);
                        this.f6126c.a();
                        b();
                        try {
                            wait();
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        }
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
